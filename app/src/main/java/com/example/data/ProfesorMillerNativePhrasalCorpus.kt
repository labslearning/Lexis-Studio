package com.example.data

/**
 * Escalera Progresiva de Oraciones (De Fácil a Complejo), Errores Más Comunes,
 * Preguntas Típicas de Examen de Estado / Cambridge / IELTS, Módulos Avanzados hasta C1 (100% Espectro Gramatical)
 * y Laboratorio Completo de Phrasal Verbs + Expresiones Nativas del Día a Día (Profesor Miller).
 */
data class ProgressiveSentenceStep(
    val tierLabelEs: String,
    val englishClean: String,
    val spanishClean: String,
    val pronunciationCleanEs: String
)

data class CommonGrammarMistakePair(
    val wrongSentenceEn: String,
    val correctSentenceEn: String,
    val whyExplanationEs: String
)

data class TypicalExamQuestionAnalysis(
    val examSourceTagEs: String,
    val questionPromptEn: String,
    val trapOptionEn: String,
    val correctOptionEn: String,
    val fastResolutionRuleEs: String
)

data class ModuleDeepTheoryExpansion(
    val progressiveLadder: List<ProgressiveSentenceStep>,
    val commonMistakes: List<CommonGrammarMistakePair>,
    val typicalExamQuestions: List<TypicalExamQuestionAnalysis>
)

enum class NativeExpressionCategory(val labelEs: String) {
    PHRASAL_VERB("Phrasal Verb Esencial"),
    DAILY_NATIVE("Expresión Nativa del Día a Día"),
    EXAM_CONNECTOR("Expresión y Collocation de Examen")
}

data class NativePhrasalEntry(
    val id: String,
    val level: CefrLevel,
    val category: NativeExpressionCategory,
    val expressionEn: String,
    val meaningEs: String,
    val pronunciationCleanEs: String,
    val grammarUsageRuleEs: String,
    val easyExampleEn: String,
    val easyExampleEs: String,
    val realLifeExampleEn: String,
    val realLifeExampleEs: String,
    val passiveQuestionEn: String,
    val passiveOptionsEs: List<String>,
    val passiveCorrectEs: String,
    val activeSituationPromptEs: String,
    val activeSentencePromptEn: String,
    val activeOptionsEn: List<String>,
    val activeCorrectEn: String,
    val explanationEs: String
)

object ProfesorMillerNativePhrasalCorpus {

    /**
     * Limpia símbolos técnicos o signos (+, -, ?, /, |, [, ]) para que el estudiante vea texto 100% limpio y estético.
     */
    fun cleanDisplaySentence(raw: String): String {
        return raw
            .removePrefix("+ ")
            .removePrefix("- ")
            .removePrefix("? ")
            .replace("[", "")
            .replace("]", "")
            .replace("|", ",")
            .trim()
    }

    /**
     * Limpia guías fonéticas eliminando barras oblicuas IPA y caracteres extraños.
     */
    fun cleanPronunciationGuide(raw: String): String {
        return raw
            .replace("/", "")
            .replace("[", "")
            .replace("]", "")
            .replace("|", " - ")
            .lowercase()
            .trim()
    }

    /**
     * Retorna la ampliación teórica profunda (Progresión Fácil → Complejo, Errores Comunes y Preguntas de Examen)
     * para cada uno de los módulos desde A1 hasta C1.
     */
    fun getDeepTheoryForUnit(unit: CefrUnitLesson): ModuleDeepTheoryExpansion {
        return deepTheoryByUnitId[unit.id] ?: buildFallbackDeepTheory(unit)
    }

    private fun buildFallbackDeepTheory(unit: CefrUnitLesson): ModuleDeepTheoryExpansion {
        val v1 = unit.vocabulary.getOrNull(0)
        val v2 = unit.vocabulary.getOrNull(1) ?: v1
        val v3 = unit.vocabulary.lastOrNull() ?: v1
        return ModuleDeepTheoryExpansion(
            progressiveLadder = listOfNotNull(
                v1?.let {
                    ProgressiveSentenceStep(
                        tierLabelEs = "Nivel 1 • Frase Corta Base",
                        englishClean = it.english,
                        spanishClean = it.spanish,
                        pronunciationCleanEs = cleanPronunciationGuide(it.phoneticGuideEs)
                    )
                },
                v2?.let {
                    ProgressiveSentenceStep(
                        tierLabelEs = "Nivel 2 • Inglés Real del Día a Día",
                        englishClean = it.exampleEn,
                        spanishClean = it.exampleEs,
                        pronunciationCleanEs = cleanPronunciationGuide(it.phoneticGuideEs)
                    )
                },
                v3?.let {
                    ProgressiveSentenceStep(
                        tierLabelEs = "Nivel 3 • Oración Completa de Examen",
                        englishClean = it.exampleEn,
                        spanishClean = it.exampleEs,
                        pronunciationCleanEs = cleanPronunciationGuide(it.phoneticGuideEs)
                    )
                }
            ),
            commonMistakes = listOf(
                CommonGrammarMistakePair(
                    wrongSentenceEn = "Traducción literal palabra por palabra del español",
                    correctSentenceEn = cleanDisplaySentence(unit.formulaTable.firstOrNull()?.affirmative ?: unit.titleEn),
                    whyExplanationEs = unit.commonMistakeWarningEs
                )
            ),
            typicalExamQuestions = unit.exercises.take(2).map { ex ->
                TypicalExamQuestionAnalysis(
                    examSourceTagEs = "Pregunta Oficial MCER ${unit.level.code} • Examen de Estado",
                    questionPromptEn = ex.promptEn,
                    trapOptionEn = ex.options.firstOrNull { it != ex.correctAnswer } ?: "",
                    correctOptionEn = ex.correctAnswer,
                    fastResolutionRuleEs = ex.explanationEs
                )
            }
        )
    }

    private val deepTheoryByUnitId: Map<String, ModuleDeepTheoryExpansion> = mapOf(
        "a1_m1" to ModuleDeepTheoryExpansion(
            progressiveLadder = listOf(
                ProgressiveSentenceStep("Paso 1 (Fácil • 2 palabras)", "Hello, friend", "Hola, amigo", "je-lou frend"),
                ProgressiveSentenceStep("Paso 2 (Fácil • 3 palabras)", "I am Ana", "Yo soy Ana", "ai am a-na"),
                ProgressiveSentenceStep("Paso 3 (Medio • 3 palabras)", "He is Carlos", "Él es Carlos", "ji is kar-los"),
                ProgressiveSentenceStep("Paso 4 (Medio • 4 palabras)", "It is a dog", "Es un perro", "it is a dog"),
                ProgressiveSentenceStep("Paso 5 (Completo • 4 palabras)", "They are my friends", "Ellos son mis amigos", "dei ar mai frends")
            ),
            commonMistakes = listOf(
                CommonGrammarMistakePair(
                    wrongSentenceEn = "Is a dog / Is a good book",
                    correctSentenceEn = "It is a dog / It is a good book",
                    whyExplanationEs = "En inglés jamás se deja el verbo sin sujeto. Para una cosa, un animal o el clima siempre colocamos 'It' al inicio."
                ),
                CommonGrammarMistakePair(
                    wrongSentenceEn = "Am student",
                    correctSentenceEn = "I am a student",
                    whyExplanationEs = "Siempre debes colocar el pronombre 'I' (Yo) antes de 'am'."
                )
            ),
            typicalExamQuestions = listOf(
                TypicalExamQuestionAnalysis(
                    examSourceTagEs = "Examen Escolar Grado 1°–3° y Diagnóstico A1",
                    questionPromptEn = "Look at that table. ___ is very big.",
                    trapOptionEn = "He / She",
                    correctOptionEn = "It",
                    fastResolutionRuleEs = "Regla de 3 segundos: 'Table' (mesa) es un objeto en singular, por lo tanto el único pronombre posible es 'It'."
                ),
                TypicalExamQuestionAnalysis(
                    examSourceTagEs = "Examen Escolar Primaria • Sujeto Compuesto",
                    questionPromptEn = "Laura and I are in class. ___ are ready.",
                    trapOptionEn = "They",
                    correctOptionEn = "We",
                    fastResolutionRuleEs = "Siempre que aparezca '...and I' (y yo), te incluyes en el grupo, lo que equivale a 'Nosotros' (We)."
                )
            )
        ),
        "a1_m2" to ModuleDeepTheoryExpansion(
            progressiveLadder = listOf(
                ProgressiveSentenceStep("Paso 1 (Fácil • 3 palabras)", "I am happy", "Yo estoy feliz", "ai am ja-pi"),
                ProgressiveSentenceStep("Paso 2 (Medio • 4 palabras)", "She is a doctor", "Ella es doctora", "shi is a dok-tor"),
                ProgressiveSentenceStep("Paso 3 (Día a Día • 5 palabras)", "I am twenty years old", "Tengo veinte años de edad", "ai am tuen-ti yirs old"),
                ProgressiveSentenceStep("Paso 4 (Pregunta Real • 5 palabras)", "Are you ready for class?", "¿Estás listo para la clase?", "ar yu re-di for klas")
            ),
            commonMistakes = listOf(
                CommonGrammarMistakePair(
                    wrongSentenceEn = "I have 15 years old",
                    correctSentenceEn = "I am 15 years old",
                    whyExplanationEs = "En inglés la edad no se 'tiene' con Have; la edad se expresa con el verbo To Be (Am / Is / Are)."
                ),
                CommonGrammarMistakePair(
                    wrongSentenceEn = "You is my friend / They is here",
                    correctSentenceEn = "You are my friend / They are here",
                    whyExplanationEs = "Con You, We y They siempre usamos 'are'. 'Is' es exclusivo para He, She, It."
                )
            ),
            typicalExamQuestions = listOf(
                TypicalExamQuestionAnalysis(
                    examSourceTagEs = "Pregunta Clásica Examen de Estado Parte 3 y Colegio",
                    questionPromptEn = "How old is your brother? — He ___ sixteen years old.",
                    trapOptionEn = "has",
                    correctOptionEn = "is",
                    fastResolutionRuleEs = "Si ves 'years old' (edad), descarta inmediatamente 'have/has' y elige el verbo To Be ('is')."
                )
            )
        ),
        "a1_m3" to ModuleDeepTheoryExpansion(
            progressiveLadder = listOf(
                ProgressiveSentenceStep("Paso 1 (Fácil • 2 palabras)", "An apple", "Una manzana", "an a-pol"),
                ProgressiveSentenceStep("Paso 2 (Medio • 4 palabras)", "There is a park", "Hay un parque", "der is a park"),
                ProgressiveSentenceStep("Paso 3 (Plural • 5 palabras)", "There are two coffee shops", "Hay dos cafeterías", "der ar tu ko-fi shops"),
                ProgressiveSentenceStep("Paso 4 (Pregunta Cotidiana)", "Is there a bank near here?", "¿Hay un banco cerca de aquí?", "is der a bank nir jir")
            ),
            commonMistakes = listOf(
                CommonGrammarMistakePair(
                    wrongSentenceEn = "A apple / A hour / An university",
                    correctSentenceEn = "An apple / An hour / A university",
                    whyExplanationEs = "La regla depende del SONIDO inicial: 'hour' empieza con sonido vocal (an hour) y 'university' empieza con sonido 'yu' (a university)."
                ),
                CommonGrammarMistakePair(
                    wrongSentenceEn = "There is many childs in the park",
                    correctSentenceEn = "There are many children in the park",
                    whyExplanationEs = "El plural de 'child' es 'children' (sin -s) y por ser plural exige 'There are'."
                )
            ),
            typicalExamQuestions = listOf(
                TypicalExamQuestionAnalysis(
                    examSourceTagEs = "Examen de Estado Parte 4 (Cloze Gramatical)",
                    questionPromptEn = "___ any good restaurants near the hotel?",
                    trapOptionEn = "Is there / Have",
                    correctOptionEn = "Are there",
                    fastResolutionRuleEs = "Observa el sustantivo plural 'restaurants': al ser plural y pregunta, exige 'Are there'."
                )
            )
        ),
        "a1_m4" to ModuleDeepTheoryExpansion(
            progressiveLadder = listOf(
                ProgressiveSentenceStep("Paso 1 (Fácil • 3 palabras)", "I am working", "Estoy trabajando", "ai am uor-king"),
                ProgressiveSentenceStep("Paso 2 (Medio • 4 palabras)", "It is raining now", "Está lloviendo ahora", "it is rei-ning nau"),
                ProgressiveSentenceStep("Paso 3 (Pregunta Diaria • 5 palabras)", "What are you doing now?", "¿Qué estás haciendo ahora?", "uat ar yu du-ing nau")
            ),
            commonMistakes = listOf(
                CommonGrammarMistakePair(
                    wrongSentenceEn = "I studying English right now",
                    correctSentenceEn = "I am studying English right now",
                    whyExplanationEs = "El verbo con -ING nunca puede ir solo; necesita obligatoriamente am / is / are antes."
                )
            ),
            typicalExamQuestions = listOf(
                TypicalExamQuestionAnalysis(
                    examSourceTagEs = "Examen Escolar y Saber 11 • Marcador Temporal",
                    questionPromptEn = "Listen! Someone ___ the piano in the next room.",
                    trapOptionEn = "plays",
                    correctOptionEn = "is playing",
                    fastResolutionRuleEs = "Palabras como 'Listen!', 'Look!' o 'right now' indican que la acción ocurre en este instante: usa Am/Is/Are + -ING."
                )
            )
        ),
        "a1_m5" to ModuleDeepTheoryExpansion(
            progressiveLadder = listOf(
                ProgressiveSentenceStep("Paso 1 (Fácil • 3 palabras)", "I work here", "Yo trabajo aquí", "ai uork jir"),
                ProgressiveSentenceStep("Paso 2 (3ra Persona • 4 palabras)", "She works every day", "Ella trabaja todos los días", "shi uorks e-vri dei"),
                ProgressiveSentenceStep("Paso 3 (Negación • 5 palabras)", "He does not drink coffee", "Él no toma café", "ji das not drink ko-fi"),
                ProgressiveSentenceStep("Paso 4 (Pregunta • 5 palabras)", "Do you speak English well?", "¿Hablas bien inglés?", "du yu spik in-glish uel")
            ),
            commonMistakes = listOf(
                CommonGrammarMistakePair(
                    wrongSentenceEn = "She doesn't works here / Does he lives here?",
                    correctSentenceEn = "She doesn't work here / Does he live here?",
                    whyExplanationEs = "Cuando aparece el auxiliar 'Does' o 'Doesn't', él ya lleva la '-s', por lo que el verbo principal queda en forma base sin '-s'."
                )
            ),
            typicalExamQuestions = listOf(
                TypicalExamQuestionAnalysis(
                    examSourceTagEs = "Pregunta Fija de Examen Escolar y Saber 11",
                    questionPromptEn = "Where does your father ___?",
                    trapOptionEn = "works / working",
                    correctOptionEn = "work",
                    fastResolutionRuleEs = "Si la pregunta ya tiene 'does', elige siempre el verbo limpio sin '-s' ('work')."
                )
            )
        )
    )

    /**
     * 4 MÓDULOS AVANZADOS ADICIONALES (MÓDULOS 25 AL 28) PARA CUBRIR EL 100% DEL ESPECTRO GRAMATICAL HASTA C1.
     */
    val extraSpectrumUnits: List<CefrUnitLesson> = listOf(
        CefrUnitLesson(
            id = "b1_m6",
            level = CefrLevel.B1,
            moduleOrder = 6,
            schoolPeriodTag = "Módulo 19 • Grado 8°–9° Bachillerato",
            titleEs = "Question Tags (isn't it? / don't you?), Acuerdo (So do I / Neither do I) y Reflexivos",
            titleEn = "You speak English, don't you?",
            goalEs = "Confirma información como un hablante nativo con Question Tags y expresa acuerdo afirmativo o negativo sin errores.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: La Ley del Espejo en Question Tags",
            teacherBoardExplanationEs = "1. QUESTION TAGS (¿Verdad? / ¿No es así?): Funcionan como un espejo con signo contrario:\n• Si la oración es AFIRMATIVA (+), la etiqueta final es NEGATIVA (-): 'You are ready, aren't you?', 'She speaks English, doesn't she?'.\n• Si la oración es NEGATIVA (-), la etiqueta final es AFIRMATIVA (+): 'You don't smoke, do you?'.\n• Caso especial: 'I am on time, AREN'T I?'.\n2. ACUERDO RÁPIDO ('Yo también' / 'Yo tampoco'):\n• Afirmativo: 'So + Auxiliar + Sujeto' → 'I like music' → 'So do I' (Yo también).\n• Negativo: 'Neither + Auxiliar + Sujeto' → 'I don't like traffic' → 'Neither do I' (Yo tampoco).",
            formulaTable = listOf(
                GrammarFormulaRow("It is cold, isn't it?", "It isn't cold, is it?", "I am right, aren't I?", "Oración positiva lleva Tag negativa y viceversa"),
                GrammarFormulaRow("You work here, don't you?", "She went home, didn't she?", "They have arrived, haven't they?", "Usa siempre el mismo auxiliar del tiempo verbal"),
                GrammarFormulaRow("I love coffee -> So do I", "I am tired -> So am I", "I don't know -> Neither do I", "So = Yo también / Neither = Yo tampoco")
            ),
            commonMistakeWarningEs = "Nunca digas 'Me too' cuando responden a una oración negativa ('I don't like rain'). Para decir 'Yo tampoco' usa 'Neither do I' o 'Me neither'.",
            vocabulary = listOf(
                VocabCard("It is a beautiful day, isn't it?", "Es un día hermoso, ¿verdad?", "it is a biu-ti-ful dei, i-sent it", "Nivel 1 • Question Tag con To Be", "It is a beautiful day, isn't it? Yes, it is.", "Es un día hermoso, ¿verdad? Sí, lo es."),
                VocabCard("You live near the school, don't you?", "Tú vives cerca del colegio, ¿no es así?", "yu liv nir da skul, dont yu", "Nivel 2 • Question Tag en Presente", "You live near the school, don't you?", "Tú vives cerca del colegio, ¿no es así?"),
                VocabCard("Neither do I", "Yo tampoco", "ni-der du ai", "Nivel 3 • Acuerdo Negativo", "I don't like waking up late, and neither do I.", "No me gusta despertarme tarde, y a mí tampoco.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "You finished the practice on time, didn't you?", "Terminaste la práctica a tiempo, ¿verdad?", "yu fi-nisht da prak-tis on taim, di-dent yu"),
                DialogueLine("Camila", "Yes, I did! I enjoy learning fast, and so does my brother.", "¡Sí, lo hice! Disfruto aprender rápido, y mi hermano también.", "yes, ai did! ai en-yoi ler-ning fast, and sou das mai bro-der")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b1_m6_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 1 • Elige la Question Tag correcta para: 'She is from Medellín, ___?'",
                    audioTextEn = "She is from Medellin, isn't she?",
                    promptEn = "She is from Medellin, ___?",
                    promptEs = "Ella es de Medellín, ¿verdad?",
                    options = listOf("isn't she", "is she", "doesn't she", "aren't she"),
                    correctAnswer = "isn't she",
                    explanationEs = "Como la oración principal es afirmativa con 'She is', la etiqueta espejo debe ser negativa con el mismo auxiliar: 'isn't she?'."
                ),
                InteractiveExercise(
                    id = "b1_m6_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 2 • 'You spoke with the manager yesterday, ___?' (Observa que 'spoke' está en pasado):",
                    audioTextEn = "You spoke with the manager yesterday, didn't you?",
                    promptEn = "You spoke with the manager yesterday, ___?",
                    promptEs = "Hablaste con el gerente ayer, ¿no es así?",
                    options = listOf("didn't you", "don't you", "weren't you", "haven't you"),
                    correctAnswer = "didn't you",
                    explanationEs = "'Spoke' es Pasado Simple afirmativo, por lo que su auxiliar negativo en la Question Tag es 'didn't you?'."
                ),
                InteractiveExercise(
                    id = "b1_m6_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 3 • Tu amigo dice: 'I don't eat meat' (No como carne). ¿Cómo dices 'Yo tampoco'?",
                    audioTextEn = "Neither do I",
                    promptEn = "— I don't eat meat.\n— ___.",
                    promptEs = "— No como carne.\n— Yo tampoco.",
                    options = listOf("Neither do I", "So do I", "Neither am I", "So am I"),
                    correctAnswer = "Neither do I",
                    explanationEs = "Para responder 'Yo tampoco' a una oración en Presente Simple negativo ('don't eat'), usamos 'Neither do I'."
                ),
                InteractiveExercise(
                    id = "b1_m6_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "Paso 4 • Ordena la oración con pronombre reflexivo: 'Ellos prepararon la cena por sí mismos'",
                    audioTextEn = "They cooked dinner by themselves",
                    promptEn = "Construye la oración:",
                    promptEs = "Ellos prepararon la cena por sí mismos.",
                    options = listOf("They", "cooked dinner", "by", "themselves"),
                    correctAnswer = "They cooked dinner by themselves",
                    explanationEs = "El pronombre reflexivo para 'They' (Ellos) es siempre 'themselves' ('by themselves' = por sí mismos)."
                )
            )
        ),

        CefrUnitLesson(
            id = "b2_m4",
            level = CefrLevel.B2,
            moduleOrder = 4,
            schoolPeriodTag = "Módulo 23 • Grado 10° Bachillerato",
            titleEs = "Pasado Perfecto (Had done), Causativo (Have something done) y Futuro Perfecto",
            titleEn = "By the time I arrived, the train had left",
            goalEs = "Domina el pasado antes del pasado (Had + participio), encarga servicios (Have/Get + objeto + participio) y proyecta metas futuras.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: Línea Temporal Avanzada y Causativo",
            teacherBoardExplanationEs = "1. PASADO PERFECTO (`HAD + Participio`): Es 'el pasado del pasado'. Cuando ocurrieron 2 cosas en el pasado, la que ocurrió PRIMERO lleva `HAD + participio` y la segunda lleva Pasado Simple:\n• 'When I arrived at the station, the train HAD ALREADY LEFT' (Primero salió el tren, luego llegué yo).\n2. CAUSATIVO (`HAVE / GET + Objeto + Participio`): Se usa cuando pagas o encargas a un profesional para que haga algo por ti:\n• 'I had my car repaired' (Mandé a reparar mi auto • no lo reparé yo mismo).\n3. FUTURO PERFECTO (`WILL HAVE + Participio`): Acción que ya estará terminada antes de una fecha futura ('By 2027, I will have graduated').",
            formulaTable = listOf(
                GrammarFormulaRow("The train had left when I arrived", "She hadn't finished before 8", "Had you seen it before?", "Pasado Perfecto: ocurrió antes de otro pasado"),
                GrammarFormulaRow("I had my hair cut yesterday", "She got her laptop fixed", "Where do you have your car washed?", "Causativo: Have/Get + Objeto + Participio"),
                GrammarFormulaRow("By June, I will have finished", "At 5 PM, I will be flying", "Will you have graduated by then?", "By + fecha futura exige Will have + participio")
            ),
            commonMistakeWarningEs = "En examen, si ves 'By the time + Pasado Simple' ('By the time we arrived...'), elige 'HAD + Participio'. Si ves 'By next year / By 2028', elige 'WILL HAVE + Participio'.",
            vocabulary = listOf(
                VocabCard("The movie had already started", "La película ya había empezado", "da mu-vi jad ol-re-di star-ted", "Nivel 1 • Pasado Perfecto", "When we arrived, the movie had already started.", "Cuando llegamos, la película ya había empezado."),
                VocabCard("I had my computer repaired", "Mandé a reparar mi computador", "ai jad mai kom-piu-ter ri-perd", "Nivel 2 • Estructura Causativa", "I had my computer repaired at the store.", "Mandé a reparar mi computador en la tienda."),
                VocabCard("By next month, we will have completed the project", "Para el próximo mes habremos completado el proyecto", "bai nekst manz, ui uil jav kom-pli-ted da pro-yekt", "Nivel 3 • Futuro Perfecto", "By next month, we will have completed the project.", "Para el próximo mes habremos completado el proyecto.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "Did you fix the car engine yourself, Mateo?", "¿Reparaste el motor del auto tú mismo, Mateo?", "did yu fiks da kar en-yin yor-self, ma-te-o"),
                DialogueLine("Mateo", "No, Profesor Miller. I had the engine repaired by a mechanic because it had broken down before the trip.", "No, Profesor Miller. Mandé a reparar el motor con un mecánico porque se había averiado antes del viaje.", "nou, pro-fe-sor mi-ler. ai jad di en-yin ri-perd bai a me-ka-nik...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b2_m4_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 1 • Pasado Perfecto: 'Cuando llegué a la oficina, la reunión ya había comenzado'",
                    audioTextEn = "When I arrived at the office, the meeting had already started",
                    promptEn = "When I arrived at the office, the meeting ___ already started.",
                    promptEs = "Cuando llegué a la oficina, la reunión ya había comenzado.",
                    options = listOf("had", "has", "was", "did"),
                    correctAnswer = "had",
                    explanationEs = "Como la reunión empezó ANTES de que yo llegara en el pasado, usamos Past Perfect: 'had already started'."
                ),
                InteractiveExercise(
                    id = "b2_m4_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 2 • Causativo (Mandar a hacer algo): 'Ayer mandé a cortar mi cabello en la peluquería'",
                    audioTextEn = "Yesterday I had my hair cut at the salon",
                    promptEn = "Yesterday I had my hair ___ at the salon.",
                    promptEs = "Ayer mandé a cortar mi cabello en la peluquería.",
                    options = listOf("cut", "cutting", "to cut", "cuts"),
                    correctAnswer = "cut",
                    explanationEs = "La fórmula causativa es [ Have/Get + Objeto (my hair) + Pasado Participio ('cut') ]."
                ),
                InteractiveExercise(
                    id = "b2_m4_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 3 • Futuro Perfecto con 'By next year' (Para el próximo año):",
                    audioTextEn = "By next year, she will have graduated from university",
                    promptEn = "By next year, she ___ from university.",
                    promptEs = "Para el próximo año, ella se habrá graduado de la universidad.",
                    options = listOf("will have graduated", "has graduated", "had graduated", "will graduate"),
                    correctAnswer = "will have graduated",
                    explanationEs = "La señal 'By + fecha futura' ('By next year') indica que la acción ya estará concluida en ese punto: 'will have graduated'."
                )
            )
        ),

        CefrUnitLesson(
            id = "b2_m5",
            level = CefrLevel.B2,
            moduleOrder = 5,
            schoolPeriodTag = "Módulo 24 • Grado 10°–11° • Inglés Real",
            titleEs = "Sintaxis de Phrasal Verbs (Separables vs. Inseparables) y Preposición + Gerundio (-ING)",
            titleEn = "Please turn it off! I look forward to hearing from you",
            goalEs = "Domina cuándo colocar el pronombre en medio de un Phrasal Verb (turn it off) y por qué después de toda preposición el verbo va en -ING.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: Las 2 Reglas de Oro de los Phrasal Verbs",
            teacherBoardExplanationEs = "1. PHRASAL VERBS SEPARABLES (`turn off`, `pick up`, `put on`, `throw away`, `fill out`):\n• Si usas un sustantivo, puede ir al medio o al final: 'Turn off the light' = 'Turn the light off'.\n• ¡REGLA DE EXAMEN!: Si usas un PRONOMBRE OBJETO (`it`, `them`, `me`, `him`), es OBLIGATORIO ponerlo EN EL MEDIO: 'Turn IT off' (Jamás 'Turn off it').\n2. PHRASAL VERBS INSEPARABLES Y DE 3 PALABRAS (`look for`, `look after`, `run out of`, `look forward to`, `put up with`):\n• Nunca se separan: 'I am looking for it'.\n3. PREPOSICIÓN + GERUNDIO (-ING): En inglés, después de cualquier preposición (`in, on, at, of, for, about, without, before, after, look forward to`), el verbo SIEMPRE lleva `-ING`: 'I look forward to MEETING you' (Nunca 'to meet').",
            formulaTable = listOf(
                GrammarFormulaRow("Turn the light off / Turn it off", "Pick the kids up / Pick them up", "Nunca digas: Turn off it", "Con pronombre (it/them) va SIEMPRE al medio"),
                GrammarFormulaRow("Look after my dog", "Run out of time", "Put up with the noise", "Inseparables: el objeto va siempre al final"),
                GrammarFormulaRow("Look forward to seeing you", "Thank you for helping me", "She left without saying goodbye", "Preposición + Verbo terminado en -ING")
            ),
            commonMistakeWarningEs = "Trampa #1 de IELTS, Cambridge y Saber 11: En 'I look forward to ___ you', ese 'to' es una preposición, por lo que exige -ING: 'I look forward to seeing you' (jamás 'to see you').",
            vocabulary = listOf(
                VocabCard("Please turn it off", "Por favor apágalo", "plis tern it of", "Nivel 1 • Phrasal Verb Separable", "The TV is loud. Please turn it off.", "El televisor está alto. Por favor apágalo."),
                VocabCard("We ran out of coffee", "Se nos acabó el café", "ui ran aut ov ko-fi", "Nivel 2 • Phrasal Verb Cotidiano", "We ran out of coffee this morning.", "Se nos acabó el café esta mañana."),
                VocabCard("I look forward to hearing from you", "Espero con gusto tener noticias tuyas", "ai luk for-uard tu ji-ring from yu", "Nivel 3 • Preposición + Gerundio", "I look forward to hearing from you soon.", "Espero con gusto tener noticias tuyas pronto.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "Remember class: if you replace 'the television' with 'it', where does 'it' go in 'turn off'?", "Recuerden clase: si reemplazan 'el televisor' por 'it', ¿dónde va 'it' en 'turn off'?", "ri-mem-ber klas..."),
                DialogueLine("Valeria", "In the middle, Profesor Miller! We say 'Turn it off', never 'Turn off it'.", "¡En el medio, Profesor Miller! Decimos 'Turn it off', nunca 'Turn off it'.", "in da mi-dol, pro-fe-sor mi-ler! ui sei tern it of")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b2_m5_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 1 • Regla del Pronombre al Medio: 'Here are your shoes. Please ___!' (Póntelos):",
                    audioTextEn = "Here are your shoes. Please put them on",
                    promptEn = "Here are your shoes. Please ___!",
                    promptEs = "Aquí están tus zapatos. ¡Por favor póntelos!",
                    options = listOf("put them on", "put on them", "them put on", "putting on them"),
                    correctAnswer = "put them on",
                    explanationEs = "Con Phrasal Verbs separables ('put on'), el pronombre objeto ('them') va obligatoriamente en el medio: 'put them on'."
                ),
                InteractiveExercise(
                    id = "b2_m5_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 2 • Pregunta Clásica de Examen: 'I really look forward to ___ with your team next month'",
                    audioTextEn = "I really look forward to working with your team next month",
                    promptEn = "I really look forward to ___ with your team next month.",
                    promptEs = "Realmente espero con entusiasmo trabajar con tu equipo el próximo mes.",
                    options = listOf("working", "work", "worked", "be work"),
                    correctAnswer = "working",
                    explanationEs = "En 'look forward to', la palabra 'to' es una preposición, y después de toda preposición el verbo va en gerundio (-ING): 'working'."
                ),
                InteractiveExercise(
                    id = "b2_m5_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 3 • ¿Qué Phrasal Verb significa 'quedarse sin / acabarse algo' (por ejemplo, batería o tiempo)?",
                    audioTextEn = "My phone ran out of battery during the trip",
                    promptEn = "My phone ___ battery during the trip.",
                    promptEs = "Mi teléfono se quedó sin batería durante el viaje.",
                    options = listOf("ran out of", "gave up on", "looked after", "turned off"),
                    correctAnswer = "ran out of",
                    explanationEs = "'Run out of' (en pasado 'ran out of') significa quedarse sin algo o agotarse un recurso."
                )
            )
        ),

        CefrUnitLesson(
            id = "c1_m4",
            level = CefrLevel.C1,
            moduleOrder = 4,
            schoolPeriodTag = "Módulo 28 • Grado 11° & C1 Nativo",
            titleEs = "Elipsis, Sustitución (Do so / One), Modificadores C1 (By far / Far more) y Hedging Académico",
            titleEn = "This method is by far the most effective one",
            goalEs = "Domina las estructuras de precisión C1 para evitar repeticiones (do so), matizar afirmaciones científicas y potenciar comparaciones.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: Cohesión y Precisión C1",
            teacherBoardExplanationEs = "Para alcanzar el nivel C1 en IELTS, Cambridge y Exámenes de Estado, debes dominar 3 herramientas de cohesión:\n1. SUSTITUCIÓN VERBAL CON `DO SO`: Para no repetir un verbo y su complemento en registro formal, usamos `do so` / `did so` / `done so`:\n• 'He promised to send the report, and he DID SO this morning'.\n2. INTENSIFICADORES DE COMPARACIÓN C1:\n• Antes de comparativos usamos `FAR more / MUCH better / SIGNIFICANTLY higher` (nunca 'very better').\n• Antes de superlativos usamos `BY FAR the best / EASILY the most important`.\n3. HEDGING ACADÉMICO (Mitigación Científica): En lugar de generalizaciones absolutas, usa `It is widely acknowledged that...` (Se reconoce ampliamente que...) o `The data tend to suggest that...`.",
            formulaTable = listOf(
                GrammarFormulaRow("She asked me to wait, and I did so", "Those who have not yet done so", "Evita repetir la frase verbal", "Sustitución formal con Do so"),
                GrammarFormulaRow("Far more effective than before", "Much better results", "By far the most accurate method", "Intensificadores C1 de comparación"),
                GrammarFormulaRow("It is widely acknowledged that...", "The findings suggest that...", "There is growing evidence that...", "Hedging académico para ensayos C1")
            ),
            commonMistakeWarningEs = "Nunca uses 'very' antes de un comparativo ('very better' o 'very more expensive' es incorrecto). Usa siempre 'much better' o 'far more expensive'.",
            vocabulary = listOf(
                VocabCard("This approach is far more effective", "Este enfoque es muchísimo más efectivo", "dis a-prouch is far mor i-fek-tiv", "Nivel 1 • Intensificador Comparativo C1", "This approach is far more effective than traditional memorization.", "Este enfoque es muchísimo más efectivo que la memorización tradicional."),
                VocabCard("She promised to help, and she did so", "Ella prometió ayudar, y así lo hizo", "shi pro-mist tu jelp, and shi did sou", "Nivel 2 • Sustitución Formal C1", "She promised to help the students, and she did so.", "Ella prometió ayudar a los estudiantes, y así lo hizo."),
                VocabCard("It is widely acknowledged that practice builds fluency", "Se reconoce ampliamente que la práctica construye fluidez", "it is uaid-li ak-no-leyd dat prak-tis bilds flu-en-si", "Nivel 3 • Hedging Académico C1", "It is widely acknowledged that daily practice builds fluency.", "Se reconoce ampliamente que la práctica diaria construye fluidez.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "How do we intensify a comparative adjective like 'more efficient' in a C1 essay?", "¿Cómo intensificamos un adjetivo comparativo como 'más eficiente' en un ensayo C1?", "jau du ui in-ten-si-fai..."),
                DialogueLine("Santiago (C1)", "We use 'far more efficient' or 'significantly more efficient', Profesor Miller!", "¡Usamos 'far more efficient' o 'significantly more efficient', Profesor Miller!", "ui ius far mor i-fi-shent...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "c1_m4_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 1 • Intensificador de Comparativo: ¿Qué palabra intensifica correctamente a 'better' (mejor)?",
                    audioTextEn = "Her pronunciation is much better now",
                    promptEn = "Her pronunciation is ___ better now.",
                    promptEs = "Su pronunciación es mucho mejor ahora.",
                    options = listOf("much", "very", "more", "too"),
                    correctAnswer = "much",
                    explanationEs = "Antes de un comparativo ('better', 'faster', 'more...') usamos 'much' o 'far' ('much better'), jamás 'very'."
                ),
                InteractiveExercise(
                    id = "c1_m4_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 2 • Sustitución C1 para no repetir 'submit the application': 'Applicants must submit the form today; those who fail to ___ will be excluded'",
                    audioTextEn = "Those who fail to do so will be excluded",
                    promptEn = "Applicants must submit the form today; those who fail to ___ will be excluded.",
                    promptEs = "Los aspirantes deben enviar el formulario hoy; quienes no lo hagan así serán excluidos.",
                    options = listOf("do so", "make it", "doing so", "do that it"),
                    correctAnswer = "do so",
                    explanationEs = "'Do so' sustituye con elegancia académica toda la frase verbal 'submit the form'."
                ),
                InteractiveExercise(
                    id = "c1_m4_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 3 • Intensificador de Superlativo C1: 'This is ___ the most comprehensive English curriculum'",
                    audioTextEn = "This is by far the most comprehensive English curriculum",
                    promptEn = "This is ___ the most comprehensive English curriculum.",
                    promptEs = "Este es, por mucho, el currículo de inglés más completo.",
                    options = listOf("by far", "far more", "very much", "so far as"),
                    correctAnswer = "by far",
                    explanationEs = "Antes de un superlativo ('the most...', 'the best') el intensificador estándar C1 es 'by far' (por mucho / con creces)."
                )
            )
        )
    )

    /**
     * CORPUS COMPLETO DE EXPRESIONES NATIVAS DEL DÍA A DÍA Y PHRASAL VERBS (A1 -> C1)
     * Con pronunciación limpia, ejemplos progresivos y Evaluación Pasiva (Comprensión) + Evaluación Activa (Producción).
     */
    val allNativePhrasalEntries: List<NativePhrasalEntry> = listOf(
        // ======================== A1 (DÍA A DÍA DESDE CERO) ========================
        NativePhrasalEntry(
            id = "np_a1_1",
            level = CefrLevel.A1,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Wake up / Get up",
            meaningEs = "Despertarse (abrir los ojos) / Levantarse (salir de la cama)",
            pronunciationCleanEs = "ueik ap / get ap",
            grammarUsageRuleEs = "Inseparable en rutina diaria. 'Wake up' ocurre primero (abres los ojos) y 'Get up' después (te pones de pie).",
            easyExampleEn = "I wake up at six.",
            easyExampleEs = "Me despierto a las seis.",
            realLifeExampleEn = "I wake up at 6:00 AM, but I get up at 6:15 AM.",
            realLifeExampleEs = "Me despierto a las 6:00 AM, pero me levanto de la cama a las 6:15 AM.",
            passiveQuestionEn = "When someone says: 'I wake up at seven every morning', what does it mean?",
            passiveOptionsEs = listOf("Que abre los ojos y se despierta a las 7", "Que se va a dormir a las 7", "Que desayuna a las 7", "Que llega al colegio a las 7"),
            passiveCorrectEs = "Que abre los ojos y se despierta a las 7",
            activeSituationPromptEs = "Situación real: Quieres decir en inglés 'Yo me despierto temprano todos los días'.",
            activeSentencePromptEn = "I ___ early every day.",
            activeOptionsEn = listOf("wake up", "turn off", "look for", "give up"),
            activeCorrectEn = "wake up",
            explanationEs = "'Wake up' (ueik ap) significa despertarse."
        ),
        NativePhrasalEntry(
            id = "np_a1_2",
            level = CefrLevel.A1,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Turn on / Turn off",
            meaningEs = "Encender / Apagar (luces, celular, televisor, computador)",
            pronunciationCleanEs = "tern on / tern of",
            grammarUsageRuleEs = "Separable: si usas el pronombre 'it', va siempre en el medio: 'Turn it on' (Enciéndelo) / 'Turn it off' (Apágalo).",
            easyExampleEn = "Turn on the light.",
            easyExampleEs = "Enciende la luz.",
            realLifeExampleEn = "Please turn off your phone before the exam starts.",
            realLifeExampleEs = "Por favor apaga tu celular antes de que empiece el examen.",
            passiveQuestionEn = "Your teacher says: 'Please turn off your microphone'. What should you do?",
            passiveOptionsEs = listOf("Apagar o silenciar el micrófono", "Subir el volumen del micrófono", "Hablar más fuerte", "Conectar los audífonos"),
            passiveCorrectEs = "Apagar o silenciar el micrófono",
            activeSituationPromptEs = "Situación real: El televisor está encendido y quieres decir 'Por favor apágalo' usando 'it'.",
            activeSentencePromptEn = "The TV is on. Please ___!",
            activeOptionsEn = listOf("turn it off", "turn off it", "wake it up", "look it for"),
            activeCorrectEn = "turn it off",
            explanationEs = "'Turn off' es separable: con el pronombre 'it' siempre decimos 'turn it off'."
        ),
        NativePhrasalEntry(
            id = "np_a1_3",
            level = CefrLevel.A1,
            category = NativeExpressionCategory.DAILY_NATIVE,
            expressionEn = "How is it going?",
            meaningEs = "¿Cómo va todo? / ¿Qué tal? (Saludo natural del día a día)",
            pronunciationCleanEs = "jau is it gou-ing",
            grammarUsageRuleEs = "Expresión nativa cotidiana que los hablantes reales usan mucho más que el tradicional 'How are you?'. Se responde: 'Pretty good!' (¡Muy bien!).",
            easyExampleEn = "Hi! How is it going?",
            easyExampleEs = "¡Hola! ¿Cómo va todo?",
            realLifeExampleEn = "Hey Carlos, how is it going? — Pretty good, thanks!",
            realLifeExampleEs = "¡Hola Carlos! ¿Cómo va todo? — ¡Muy bien, gracias!",
            passiveQuestionEn = "A native speaker greets you with: 'Hey! How's it going?'. What are they asking?",
            passiveOptionsEs = listOf("¿Cómo estás / cómo te va?", "¿Adónde estás yendo?", "¿A qué hora te vas?", "¿Cómo vas al trabajo?"),
            passiveCorrectEs = "¿Cómo estás / cómo te va?",
            activeSituationPromptEs = "Situación real: Saludas a un amigo en la mañana de forma natural para preguntarle '¿Cómo va todo?'.",
            activeSentencePromptEn = "Hey Laura! ___?",
            activeOptionsEn = listOf("How is it going", "Where is it going", "What is it doing", "How old are you"),
            activeCorrectEn = "How is it going",
            explanationEs = "'How is it going?' (o 'How's it going?') es la forma más natural de preguntar '¿Cómo va todo?'."
        ),
        NativePhrasalEntry(
            id = "np_a1_4",
            level = CefrLevel.A1,
            category = NativeExpressionCategory.DAILY_NATIVE,
            expressionEn = "I am on my way",
            meaningEs = "Ya voy en camino / Estoy de camino",
            pronunciationCleanEs = "ai am on mai uei",
            grammarUsageRuleEs = "Frase indispensable para mensajes y llamadas diarias cuando ya saliste hacia un lugar.",
            easyExampleEn = "I am on my way.",
            easyExampleEs = "Ya voy en camino.",
            realLifeExampleEn = "Don't worry, I am on my way to the school right now.",
            realLifeExampleEs = "No te preocupes, ya voy en camino al colegio ahora mismo.",
            passiveQuestionEn = "Your friend texts you: 'I'm on my way!'. Where is your friend?",
            passiveOptionsEs = listOf("Ya salió y viene en camino hacia donde estás", "Todavía no se ha despertado", "Se perdió en la calle", "Canceló la cita"),
            passiveCorrectEs = "Ya salió y viene en camino hacia donde estás",
            activeSituationPromptEs = "Situación real: Tu mamá te pregunta dónde estás y quieres responderle: 'Ya voy en camino a casa'.",
            activeSentencePromptEn = "Mom, ___ home!",
            activeOptionsEn = listOf("I am on my way", "I am in my street", "I go in the road", "I have my way"),
            activeCorrectEn = "I am on my way",
            explanationEs = "'I am on my way' es la expresión nativa exacta para decir 'Ya voy en camino'."
        ),

        // ======================== A2 (CONVERSACIÓN COTIDIANA Y COLEGIO) ========================
        NativePhrasalEntry(
            id = "np_a2_1",
            level = CefrLevel.A2,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Look for",
            meaningEs = "Buscar algo o a alguien",
            pronunciationCleanEs = "luk for",
            grammarUsageRuleEs = "Inseparable. En inglés 'search' suena formal; en la vida diaria siempre usamos 'look for'.",
            easyExampleEn = "I am looking for my keys.",
            easyExampleEs = "Estoy buscando mis llaves.",
            realLifeExampleEn = "What are you looking for? — I am looking for my English notebook.",
            realLifeExampleEs = "¿Qué estás buscando? — Estoy buscando mi cuaderno de inglés.",
            passiveQuestionEn = "In the sentence 'She is looking for a new apartment', what is she doing?",
            passiveOptionsEs = listOf("Está buscando un apartamento nuevo", "Está mirando un apartamento desde afuera", "Está cuidando un apartamento", "Está limpiando su apartamento"),
            passiveCorrectEs = "Está buscando un apartamento nuevo",
            activeSituationPromptEs = "Situación real: Perdiste tus gafas y quieres decir 'Estoy buscando mis gafas'.",
            activeSentencePromptEn = "I am ___ my glasses.",
            activeOptionsEn = listOf("looking for", "looking at", "looking after", "turning on"),
            activeCorrectEn = "looking for",
            explanationEs = "'Look for' significa buscar ('Look at' es mirar fijo y 'Look after' es cuidar)."
        ),
        NativePhrasalEntry(
            id = "np_a2_2",
            level = CefrLevel.A2,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Find out",
            meaningEs = "Descubrir / Enterarse de un dato o verdad",
            pronunciationCleanEs = "faind aut",
            grammarUsageRuleEs = "Pasado: 'found out'. Se usa cuando averiguas una información que no sabías.",
            easyExampleEn = "I found out the truth.",
            easyExampleEs = "Me enteré de la verdad.",
            realLifeExampleEn = "Let me find out what time the flight leaves.",
            realLifeExampleEs = "Déjame averiguar a qué hora sale el vuelo.",
            passiveQuestionEn = "What does 'We need to find out what happened' mean?",
            passiveOptionsEs = listOf("Necesitamos averiguar o descubrir qué pasó", "Necesitamos salir a buscar un objeto perdido", "Necesitamos olvidar lo que pasó", "Necesitamos terminar rápido"),
            passiveCorrectEs = "Necesitamos averiguar o descubrir qué pasó",
            activeSituationPromptEs = "Situación real: Quieres decir 'Ayer me enteré de que aprobé el examen'.",
            activeSentencePromptEn = "Yesterday I ___ that I passed the exam.",
            activeOptionsEn = listOf("found out", "looked for", "woke up", "turned on"),
            activeCorrectEn = "found out",
            explanationEs = "'Found out' (pasado de 'find out') significa enterarse o descubrir información."
        ),
        NativePhrasalEntry(
            id = "np_a2_3",
            level = CefrLevel.A2,
            category = NativeExpressionCategory.DAILY_NATIVE,
            expressionEn = "Never mind / No worries",
            meaningEs = "No importa, olvídalo / No te preocupes, todo bien",
            pronunciationCleanEs = "ne-ver maind / nou uo-ris",
            grammarUsageRuleEs = "'Never mind' se usa cuando ya no hace falta explicar o pedir algo. 'No worries' equivale a 'De nada / No hay problema'.",
            easyExampleEn = "No worries! It is okay.",
            easyExampleEs = "¡No te preocupes! Está bien.",
            realLifeExampleEn = "Sorry I am five minutes late! — No worries, we just started.",
            realLifeExampleEs = "¡Disculpa que llego cinco minutos tarde! — No te preocupes, acabamos de empezar.",
            passiveQuestionEn = "Someone says 'Sorry for the delay' and you answer 'No worries!'. What are you communicating?",
            passiveOptionsEs = listOf("Que no hay problema y no se preocupe", "Que estás muy preocupado", "Que llegó demasiado tarde", "Que no entendiste la pregunta"),
            passiveCorrectEs = "Que no hay problema y no se preocupe",
            activeSituationPromptEs = "Situación real: Un compañero se disculpa por tropezar contigo y quieres responderle amablemente '¡No hay problema / No te preocupes!'.",
            activeSentencePromptEn = "— Oh, excuse me! — ___! Everything is fine.",
            activeOptionsEn = listOf("No worries", "In my way", "By the way", "Take place"),
            activeCorrectEn = "No worries",
            explanationEs = "'No worries!' es la respuesta nativa más cálida y natural para decir 'No te preocupes / No pasa nada'."
        ),
        NativePhrasalEntry(
            id = "np_a2_4",
            level = CefrLevel.A2,
            category = NativeExpressionCategory.DAILY_NATIVE,
            expressionEn = "Just in case",
            meaningEs = "Por si acaso",
            pronunciationCleanEs = "yast in keis",
            grammarUsageRuleEs = "Va al inicio o al final de la oración para indicar precaución inteligente.",
            easyExampleEn = "Take an umbrella just in case.",
            easyExampleEs = "Lleva un paraguas por si acaso.",
            realLifeExampleEn = "I saved a copy of the document just in case we need it.",
            realLifeExampleEs = "Guardé una copia del documento por si acaso la necesitamos.",
            passiveQuestionEn = "Why did Sofia bring a jacket if it's sunny? — 'Just in case it gets cold at night'. What does 'just in case' mean?",
            passiveOptionsEs = listOf("Por si acaso (como prevención)", "Porque ya tiene frío ahora", "En ningún caso", "Solo por hoy"),
            passiveCorrectEs = "Por si acaso (como prevención)",
            activeSituationPromptEs = "Situación real: Quieres aconsejar 'Lleva algo de efectivo por si acaso'.",
            activeSentencePromptEn = "Bring some cash ___.",
            activeOptionsEn = listOf("just in case", "on the way", "never mind", "all at once"),
            activeCorrectEn = "just in case",
            explanationEs = "'Just in case' traduce exactamente 'por si acaso'."
        ),

        // ======================== B1 (FLUIDEZ CONVERSACIONAL Y EXÁMENES) ========================
        NativePhrasalEntry(
            id = "np_b1_1",
            level = CefrLevel.B1,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Give up",
            meaningEs = "Rendirse / Dejar un hábito",
            pronunciationCleanEs = "guiv ap",
            grammarUsageRuleEs = "Si le sigue un verbo, ese verbo va obligatoriamente en -ING: 'Never give up trying!' (¡Nunca dejes de intentarlo!).",
            easyExampleEn = "Never give up!",
            easyExampleEs = "¡Nunca te rindas!",
            realLifeExampleEn = "The exam was difficult, but she refused to give up.",
            realLifeExampleEs = "El examen estaba difícil, pero ella se negó a rendirse.",
            passiveQuestionEn = "If a doctor tells a patient to 'give up smoking', what is the doctor recommending?",
            passiveOptionsEs = listOf("Dejar de fumar definitivamente", "Empezar a descansar más", "Reducir el estrés en el trabajo", "Hacer ejercicio en la mañana"),
            passiveCorrectEs = "Dejar de fumar definitivamente",
            activeSituationPromptEs = "Situación real: Quieres motivar a tus compañeros diciendo '¡Nunca se rindan con su sueño!'.",
            activeSentencePromptEn = "Never ___ on your dream!",
            activeOptionsEn = listOf("give up", "turn off", "run out", "break down"),
            activeCorrectEn = "give up",
            explanationEs = "'Give up' significa rendirse o abandonar un hábito."
        ),
        NativePhrasalEntry(
            id = "np_b1_2",
            level = CefrLevel.B1,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Run out of",
            meaningEs = "Quedarse sin algo / Agotarse (tiempo, batería, dinero, gasolina)",
            pronunciationCleanEs = "ran aut ov",
            grammarUsageRuleEs = "Phrasal verb de 3 palabras inseparable. Pasado: 'ran out of'. Present Perfect: 'have run out of'.",
            easyExampleEn = "We ran out of time.",
            easyExampleEs = "Nos quedamos sin tiempo.",
            realLifeExampleEn = "Hurry up! We are running out of time to finish the test.",
            realLifeExampleEs = "¡Date prisa! Nos estamos quedando sin tiempo para terminar la prueba.",
            passiveQuestionEn = "What does 'The car stopped because we ran out of gas' mean?",
            passiveOptionsEs = listOf("Que al auto se le acabó la gasolina", "Que el auto iba demasiado rápido", "Que compraron gasolina nueva", "Que salieron del auto corriendo"),
            passiveCorrectEs = "Que al auto se le acabó la gasolina",
            activeSituationPromptEs = "Situación real: Quieres decir 'Se nos acabó la leche esta mañana'.",
            activeSentencePromptEn = "We ___ milk this morning.",
            activeOptionsEn = listOf("ran out of", "looked forward to", "got along with", "came up with"),
            activeCorrectEn = "ran out of",
            explanationEs = "'Run out of' (en pasado 'ran out of') significa quedarse sin un recurso."
        ),
        NativePhrasalEntry(
            id = "np_b1_3",
            level = CefrLevel.B1,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Figure out",
            meaningEs = "Resolver / Entender cómo funciona algo tras pensarlo",
            pronunciationCleanEs = "fi-guiur aut",
            grammarUsageRuleEs = "Muy usado en tecnología, matemáticas y vida diaria cuando encuentras la solución a un problema.",
            easyExampleEn = "I will figure it out.",
            easyExampleEs = "Yo lo resolveré / Ya veré cómo solucionarlo.",
            realLifeExampleEn = "Can you help me figure out how to solve this equation?",
            realLifeExampleEs = "¿Puedes ayudarme a entender cómo resolver esta ecuación?",
            passiveQuestionEn = "When an engineer says 'We finally figured out the software bug', what happened?",
            passiveOptionsEs = listOf("Descubrieron y entendieron cómo solucionar el fallo", "Borraron todo el programa por error", "Ignoraron el problema", "Instalaron una pantalla nueva"),
            passiveCorrectEs = "Descubrieron y entendieron cómo solucionar el fallo",
            activeSituationPromptEs = "Situación real: Quieres tranquilizar a tu equipo diciendo 'No se preocupen, lo resolveremos juntos'.",
            activeSentencePromptEn = "Don't worry, we will ___ together!",
            activeOptionsEn = listOf("figure it out", "give it up", "run it out", "call it off"),
            activeCorrectEn = "figure it out",
            explanationEs = "'Figure it out' significa descifrar o encontrar la solución a un problema."
        ),
        NativePhrasalEntry(
            id = "np_b1_4",
            level = CefrLevel.B1,
            category = NativeExpressionCategory.DAILY_NATIVE,
            expressionEn = "It makes sense / By the way",
            meaningEs = "Tiene sentido (es lógico) / Por cierto (a propósito)",
            pronunciationCleanEs = "it meiks sens / bai da uei",
            grammarUsageRuleEs = "En inglés NO decimos 'It has sense' (error de traducción literal); siempre decimos 'It makes sense'.",
            easyExampleEn = "That makes sense!",
            easyExampleEs = "¡Eso tiene todo el sentido!",
            realLifeExampleEn = "Your explanation makes total sense. By the way, when is the next class?",
            realLifeExampleEs = "Tu explicación tiene todo el sentido. Por cierto, ¿cuándo es la próxima clase?",
            passiveQuestionEn = "Why is 'It has sense' wrong in English, and what do native speakers say instead?",
            passiveOptionsEs = listOf("Porque en inglés el sentido se 'hace': se dice 'It makes sense'", "Porque debe decirse 'It is sense'", "Porque 'sense' solo se usa en plural", "Porque debe usarse el verbo 'do'"),
            passiveCorrectEs = "Porque en inglés el sentido se 'hace': se dice 'It makes sense'",
            activeSituationPromptEs = "Situación real: El Profesor Miller te explica una fórmula y quieres decir '¡Ahora tiene mucho sentido!'.",
            activeSentencePromptEn = "Now it really ___!",
            activeOptionsEn = listOf("makes sense", "has sense", "does sense", "is sense"),
            activeCorrectEn = "makes sense",
            explanationEs = "Collocation obligatoria: 'make sense' (tener sentido)."
        ),

        // ======================== B2 (TRABAJO, DEBATES Y PRUEBAS DE ESTADO) ========================
        NativePhrasalEntry(
            id = "np_b2_1",
            level = CefrLevel.B2,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Look forward to (+ -ING)",
            meaningEs = "Esperar con mucha ilusión o entusiasmo algo futuro",
            pronunciationCleanEs = "luk for-uard tu",
            grammarUsageRuleEs = "REGLA DE ORO DE EXAMEN: El 'to' final es una preposición, por lo que cualquier verbo después DEBE terminar en -ING ('look forward to seeing you').",
            easyExampleEn = "I look forward to the trip.",
            easyExampleEs = "Espero el viaje con mucha ilusión.",
            realLifeExampleEn = "We look forward to meeting your team at the conference.",
            realLifeExampleEs = "Esperamos con mucho entusiasmo conocer a tu equipo en la conferencia.",
            passiveQuestionEn = "In an official exam: 'I look forward to ___ from you soon'. Which word is grammatically required?",
            passiveOptionsEs = listOf("'hearing' (con -ING, porque 'to' aquí es preposición)", "'hear' (en infinitivo simple)", "'heard' (en pasado)", "'to hear' (con doble to)"),
            passiveCorrectEs = "'hearing' (con -ING, porque 'to' aquí es preposición)",
            activeSituationPromptEs = "Situación real: Cierras un correo profesional diciendo 'Espero con entusiasmo trabajar con ustedes'.",
            activeSentencePromptEn = "I look forward to ___ with you.",
            activeOptionsEn = listOf("working", "work", "worked", "be working"),
            activeCorrectEn = "working",
            explanationEs = "Tras 'look forward to' el verbo siempre lleva '-ing': 'working'."
        ),
        NativePhrasalEntry(
            id = "np_b2_2",
            level = CefrLevel.B2,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Come up with / Put up with",
            meaningEs = "Idear o proponer una solución ('come up with') / Tolerar o aguantar ('put up with')",
            pronunciationCleanEs = "kom ap uiz / put ap uiz",
            grammarUsageRuleEs = "Ambos son Phrasal Verbs de 3 palabras muy frecuentes en lecturas B2 y C1.",
            easyExampleEn = "She came up with a great idea.",
            easyExampleEs = "A ella se le ocurrió una gran idea.",
            realLifeExampleEn = "We need to come up with a better plan because I can't put up with these delays.",
            realLifeExampleEs = "Necesitamos idear un plan mejor porque no puedo tolerar estos retrasos.",
            passiveQuestionEn = "If a text says 'The scientists came up with an innovative method', what did they do?",
            passiveOptionsEs = listOf("Idearon o diseñaron un método innovador", "Cancelaron el método anterior", "Toleraron un método difícil", "Copiaron un método antiguo"),
            passiveCorrectEs = "Idearon o diseñaron un método innovador",
            activeSituationPromptEs = "Situación real: Quieres decir 'A nuestro equipo se le ocurrió una solución brillante'.",
            activeSentencePromptEn = "Our team ___ a brilliant solution.",
            activeOptionsEn = listOf("came up with", "put up with", "ran out of", "called off"),
            activeCorrectEn = "came up with",
            explanationEs = "'Come up with' (pasado 'came up with') significa idear o proponer una idea/solución."
        ),
        NativePhrasalEntry(
            id = "np_b2_3",
            level = CefrLevel.B2,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Call off / Carry out",
            meaningEs = "Cancelar un evento ('call off') / Llevar a cabo un estudio o proyecto ('carry out')",
            pronunciationCleanEs = "kol of / ka-ri aut",
            grammarUsageRuleEs = "En los Exámenes de Estado, 'call off' reemplaza a 'cancel' y 'carry out' reemplaza a 'perform / conduct (an experiment)'.",
            easyExampleEn = "They called off the match.",
            easyExampleEs = "Cancelaron el partido.",
            realLifeExampleEn = "The researchers carried out a national study on education.",
            realLifeExampleEs = "Los investigadores llevaron a cabo un estudio nacional sobre educación.",
            passiveQuestionEn = "What does 'The outdoor concert was called off due to the storm' mean?",
            passiveOptionsEs = listOf("El concierto al aire libre fue cancelado por la tormenta", "El concierto fue transmitido por teléfono", "El concierto empezó más temprano", "El concierto tuvo mucho éxito"),
            passiveCorrectEs = "El concierto al aire libre fue cancelado por la tormenta",
            activeSituationPromptEs = "Situación real: Quieres expresar en un ensayo que 'La universidad llevó a cabo una investigación importante'.",
            activeSentencePromptEn = "The university ___ an important research project.",
            activeOptionsEn = listOf("carried out", "called off", "gave up", "broke down"),
            activeCorrectEn = "carried out",
            explanationEs = "'Carry out' (en pasado 'carried out') significa ejecutar o llevar a cabo un estudio, experimento o plan."
        ),
        NativePhrasalEntry(
            id = "np_b2_4",
            level = CefrLevel.B2,
            category = NativeExpressionCategory.DAILY_NATIVE,
            expressionEn = "Take it for granted / In the long run",
            meaningEs = "Darlo por sentado (no valorarlo) / A largo plazo (al final)",
            pronunciationCleanEs = "teik it for gran-ted / in da long ran",
            grammarUsageRuleEs = "'Take for granted' aparece constantemente en textos reflexivos de Saber 11, Cambridge B2/C1 y TOEFL.",
            easyExampleEn = "Don't take your health for granted.",
            easyExampleEs = "No des tu salud por sentada.",
            realLifeExampleEn = "Studying every day requires effort, but it pays off in the long run.",
            realLifeExampleEs = "Estudiar cada día requiere esfuerzo, pero vale la pena a largo plazo.",
            passiveQuestionEn = "What does 'Many people take clean water for granted' mean?",
            passiveOptionsEs = listOf("Que dan por sentado que siempre habrá agua limpia sin valorar su importancia", "Que pagan mucho dinero por el agua limpia", "Que ahorran agua todos los días", "Que investigan sobre el agua"),
            passiveCorrectEs = "Que dan por sentado que siempre habrá agua limpia sin valorar su importancia",
            activeSituationPromptEs = "Situación real: Quieres decir que aprender inglés requiere práctica, pero 'a largo plazo' abre puertas en todo el mundo.",
            activeSentencePromptEn = "Learning English takes practice, but ___ it opens doors worldwide.",
            activeOptionsEn = listOf("in the long run", "by the way", "just in case", "out of the blue"),
            activeCorrectEn = "in the long run",
            explanationEs = "'In the long run' significa 'a largo plazo' o 'a la larga'."
        ),

        // ======================== C1 (INGLÉS ACADÉMICO, EJECUTIVO Y EXAMEN DE ESTADO) ========================
        NativePhrasalEntry(
            id = "np_c1_1",
            level = CefrLevel.C1,
            category = NativeExpressionCategory.PHRASAL_VERB,
            expressionEn = "Bring about / Account for",
            meaningEs = "Provocar o generar un cambio ('bring about') / Representar un porcentaje o explicar la causa ('account for')",
            pronunciationCleanEs = "bring a-baut / a-kaunt for",
            grammarUsageRuleEs = "Imprescindibles en IELTS Academic Task 1 & 2 y Lectura Crítica C1: 'Renewable energy accounts for 40% of total production'.",
            easyExampleEn = "Technology brought about major changes.",
            easyExampleEs = "La tecnología trajo consigo grandes cambios.",
            realLifeExampleEn = "Exports account for over thirty percent of the national economy.",
            realLifeExampleEs = "Las exportaciones representan más del treinta por ciento de la economía nacional.",
            passiveQuestionEn = "In an IELTS/State Exam graph report: 'Solar power accounts for 35% of energy generation'. What does 'accounts for' mean?",
            passiveOptionsEs = listOf("Representa o constituye el 35% del total", "Cuesta un 35% más en el banco", "Disminuyó en un 35%", "No tiene relación con la energía"),
            passiveCorrectEs = "Representa o constituye el 35% del total",
            activeSituationPromptEs = "Situación real: En un ensayo C1 quieres escribir 'Esta reforma educativa generará un progreso duradero'.",
            activeSentencePromptEn = "This educational reform will ___ lasting progress.",
            activeOptionsEn = listOf("bring about", "call off", "run out of", "give in"),
            activeCorrectEn = "bring about",
            explanationEs = "'Bring about' significa causar, provocar o traer consigo una transformación positiva."
        ),
        NativePhrasalEntry(
            id = "np_c1_2",
            level = CefrLevel.C1,
            category = NativeExpressionCategory.EXAM_CONNECTOR,
            expressionEn = "Read between the lines / Hit the nail on the head",
            meaningEs = "Leer entre líneas (inferir el mensaje implícito) / Dar justo en el clavo (acertar con exactitud)",
            pronunciationCleanEs = "rid bi-tuin da lains / jit da neil on da jed",
            grammarUsageRuleEs = "Expresiones idiomáticas de nivel C1 utilizadas en argumentación, liderazgo y comprensión inferencial.",
            easyExampleEn = "You hit the nail on the head!",
            easyExampleEs = "¡Diste justo en el clavo!",
            realLifeExampleEn = "In critical reading exams, students must read between the lines to infer the author's tone.",
            realLifeExampleEs = "En los exámenes de lectura crítica, los estudiantes deben leer entre líneas para inferir el tono del autor.",
            passiveQuestionEn = "When a colleague says: 'Profesor Miller really hit the nail on the head with his diagnosis', what do they mean?",
            passiveOptionsEs = listOf("Que acertó con total precisión en la causa del problema", "Que cometió un error de cálculo", "Que habló durante mucho tiempo", "Que cambió de opinión"),
            passiveCorrectEs = "Que acertó con total precisión en la causa del problema",
            activeSituationPromptEs = "Situación real: Quieres felicitar a un estudiante porque su análisis dio exactamente en el punto clave.",
            activeSentencePromptEn = "Brilliant analysis! You really ___.",
            activeOptionsEn = listOf("hit the nail on the head", "beat around the bush", "ran out of time", "took it for granted"),
            activeCorrectEn = "hit the nail on the head",
            explanationEs = "'Hit the nail on the head' significa dar justo en el clavo o describir la causa exacta."
        )
    )
}
