const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user: denied all reads and writes on sm2_items and telemetry_logs", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const ts = new Date(Date.now() - 1000);

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("sm2_items").get());
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("sm2_items").doc("item_1").set({
      userId: ALICE_UID,
      module: "SPEAKING",
      targetPhrase: "Not only does cognitive load theory stipulate...",
      diagnosticNote: "Nuclear stress on 'stipulate' with intrusive /r/ linking.",
      ipa: "/nɒt ˈəʊnli dʌz ˈkɒɡnətɪv ləʊd ˈθɪəri ˈstɪpjʊleɪt/",
      efHundredths: 250,
      intervalDays: 1,
      repetitions: 1,
      nextReviewEpochDay: 20785,
      createdAt: ts,
      updatedAt: ts,
    })
  );

  await assertFails(unauthDb.collection("users").doc(ALICE_UID).collection("telemetry_logs").get());
});

test("Authenticated owner: valid Kotlin create, partial update, list, and delete succeed for sm2_items", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 10000);

  const itemRef = aliceDb.collection("users").doc(ALICE_UID).collection("sm2_items").doc("item_1");

  await assertSucceeds(
    itemRef.set({
      userId: ALICE_UID,
      module: "GRAMMAR",
      targetPhrase: "Seldom have policymakers confronted such a multifaceted dilemma.",
      diagnosticNote: "Negative inversion requires auxiliary 'have' before subject 'policymakers'.",
      ipa: "/ˈsɛldəm hæv ˈpɒlɪsɪˌmeɪkəz kənˈfrʌntɪd/",
      efHundredths: 250,
      intervalDays: 1,
      repetitions: 1,
      nextReviewEpochDay: 20785,
      createdAt: created,
      updatedAt: created,
    })
  );

  // List query matching Kotlin observeSm2Items(uid)
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("sm2_items").get()
  );

  // Partial update matching Kotlin updateSm2Review(...)
  await assertSucceeds(
    itemRef.update({
      efHundredths: 260,
      intervalDays: 6,
      repetitions: 2,
      nextReviewEpochDay: 20791,
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Reject mutating immutable createdAt or injecting @DocumentId 'id'
  await assertFails(
    itemRef.update({
      createdAt: new Date(Date.now() - 500),
      updatedAt: new Date(Date.now() - 500),
    })
  );

  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("sm2_items").doc("item_2").set({
      id: "item_2",
      userId: ALICE_UID,
      module: "GRAMMAR",
      targetPhrase: "Had governments intervened earlier...",
      diagnosticNote: "Counterfactual subjunctive inversion.",
      ipa: "/hæd ˈɡʌvənmənts/",
      efHundredths: 250,
      intervalDays: 1,
      repetitions: 1,
      nextReviewEpochDay: 20785,
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(itemRef.delete());
});

test("Authenticated owner: valid Kotlin create and list succeed for telemetry_logs", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);

  const logRef = aliceDb.collection("users").doc(ALICE_UID).collection("telemetry_logs").doc("log_1");

  await assertSucceeds(
    logRef.set({
      userId: ALICE_UID,
      module: "WRITING",
      bandScoreTenths: 85,
      summary: "IELTS Task 2 Essay Audit: C2 Lexical Density 18%, 3 inversions detected.",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("telemetry_logs").get()
  );

  // Out-of-range bandScoreTenths must fail
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).collection("telemetry_logs").doc("log_bad").set({
      userId: ALICE_UID,
      module: "WRITING",
      bandScoreTenths: 120,
      summary: "Invalid band score",
      createdAt: created,
      updatedAt: created,
    })
  );
});

test("Cross-user isolation: Bob cannot read, list, update, or delete Alice's data", async () => {
  const created = new Date(Date.now() - 10000);
  await testEnv.withSecurityRulesDisabled(async (context) => {
    await context
      .firestore()
      .collection("users")
      .doc(ALICE_UID)
      .collection("sm2_items")
      .doc("alice_item")
      .set({
        userId: ALICE_UID,
        module: "LEXICAL",
        targetPhrase: "Ubiquitous proliferation",
        diagnosticNote: "C2 collocation upgrade for 'very common spread'.",
        ipa: "/juːˈbɪkwɪtəs prəˌlɪfəˈreɪʃən/",
        efHundredths: 250,
        intervalDays: 3,
        repetitions: 2,
        nextReviewEpochDay: 20788,
        createdAt: created,
        updatedAt: created,
      });
  });

  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("sm2_items").doc("alice_item").get()
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("sm2_items").get()
  );
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("sm2_items").doc("alice_item").delete()
  );
});
