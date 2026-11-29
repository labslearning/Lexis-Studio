package com.example.data

import android.content.Context
import androidx.annotation.Keep
import com.example.R
import com.example.firebase.OperationType
import com.example.firebase.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.Timestamp
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

@Keep
@IgnoreExtraProperties
data class Sm2Item(
    @DocumentId val id: String = "",
    val userId: String = "",
    val module: String = "SPEAKING",
    val targetPhrase: String = "",
    val diagnosticNote: String = "",
    val ipa: String = "",
    val efHundredths: Long = 250L,
    val intervalDays: Long = 1L,
    val repetitions: Long = 0L,
    val nextReviewEpochDay: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class TelemetryLog(
    @DocumentId val id: String = "",
    val userId: String = "",
    val module: String = "SPEAKING",
    val bandScoreTenths: Long = 75L,
    val summary: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

class LexisCloudRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    fun observeSm2Items(userId: String): Flow<List<Sm2Item>> = flow {
        require(userId.isNotBlank()) { "userId must not be blank" }
        val path = "users/$userId/sm2_items"
        emitAll(
            db.collection("users").document(userId).collection("sm2_items")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        Sm2Item::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedBy { it.nextReviewEpochDay }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeTelemetryLogs(userId: String): Flow<List<TelemetryLog>> = flow {
        require(userId.isNotBlank()) { "userId must not be blank" }
        val path = "users/$userId/telemetry_logs"
        emitAll(
            db.collection("users").document(userId).collection("telemetry_logs")
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        TelemetryLog::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt ?: Timestamp(0, 0) }
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun addSm2Item(
        module: String,
        targetPhrase: String,
        diagnosticNote: String,
        ipa: String,
        currentEpochDay: Long
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/sm2_items"
        return try {
            val uid = requireUserId()
            val validModule = if (module in listOf("SPEAKING", "WRITING", "GRAMMAR", "LISTENING", "LEXICAL")) {
                module
            } else {
                "SPEAKING"
            }
            val safeTarget = targetPhrase.trim().take(400).ifEmpty { "C1/C2 Academic Structure" }
            val safeDiag = diagnosticNote.trim().take(600).ifEmpty { "Review C1/C2 prosody and register constraints." }
            val safeIpa = ipa.trim().take(400)
            val safeEpochDay = currentEpochDay.coerceIn(0L, 100000L)

            val docRef = db.collection("users").document(uid).collection("sm2_items").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "module" to validModule,
                "targetPhrase" to safeTarget,
                "diagnosticNote" to safeDiag,
                "ipa" to safeIpa,
                "efHundredths" to 250L,
                "intervalDays" to 1L,
                "repetitions" to 0L,
                "nextReviewEpochDay" to safeEpochDay,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateSm2Review(
        itemId: String,
        efHundredths: Long,
        intervalDays: Long,
        repetitions: Long,
        nextReviewEpochDay: Long
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/sm2_items/$itemId"
        return try {
            val uid = requireUserId()
            require(itemId.isNotBlank()) { "Item ID must not be blank" }
            val docRef = db.collection("users").document(uid).collection("sm2_items").document(itemId)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "efHundredths" to efHundredths.coerceIn(130L, 350L),
                    "intervalDays" to intervalDays.coerceIn(0L, 3650L),
                    "repetitions" to repetitions.coerceIn(0L, 1000L),
                    "nextReviewEpochDay" to nextReviewEpochDay.coerceIn(0L, 100000L),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteSm2Item(itemId: String): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/sm2_items/$itemId"
        return try {
            val uid = requireUserId()
            require(itemId.isNotBlank()) { "Item ID must not be blank" }
            val docRef = db.collection("users").document(uid).collection("sm2_items").document(itemId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun logTelemetry(
        module: String,
        bandScoreTenths: Long,
        summary: String
    ): Result<Unit> {
        var docPath = "users/${auth.currentUser?.uid ?: "unauthenticated"}/telemetry_logs"
        return try {
            val uid = requireUserId()
            val validModule = if (module in listOf("SPEAKING", "WRITING", "GRAMMAR", "LISTENING", "LEXICAL")) {
                module
            } else {
                "SPEAKING"
            }
            val safeBand = bandScoreTenths.coerceIn(40L, 90L)
            val safeSummary = summary.trim().take(500).ifEmpty { "Completed C1/C2 drill assessment." }

            val docRef = db.collection("users").document(uid).collection("telemetry_logs").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "module" to validModule,
                "bandScoreTenths" to safeBand,
                "summary" to safeSummary,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }
}
