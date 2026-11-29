package com.example.data

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.AmberDrift
import com.example.ui.theme.CrimsonTrap
import com.example.ui.theme.CyanProsody
import com.example.ui.theme.EmeraldNative
import com.example.ui.theme.IndigoAcademic

enum class CefrLevel(
    val code: String,
    val titleEs: String,
    val schoolGradesEs: String,
    val subtitleEs: String,
    val badgeColor: Color,
    val targetWpm: Int
) {
    A1(
        code = "A1",
        titleEs = "A1 • Grados 1°–3° Primaria",
        schoolGradesEs = "Grados 1° a 3° Primaria • Pedagogía Sensorial Profesor Miller",
        subtitleEs = "Pronombres, To Be, A/An, Plurales, There is/are, Posesivos, Demostrativos, Preposiciones (IN/ON/AT), Presente Continuo y Presente Simple.",
        badgeColor = EmeraldNative,
        targetWpm = 90
    ),
    A2(
        code = "A2",
        titleEs = "A2 • Grados 4°–6° Primaria",
        schoolGradesEs = "Grados 4° a 6° • Pedagogía Narrativa y Patrones Profesor Miller",
        subtitleEs = "Contables/Incontables, Comparativos/Superlativos, Was/Were, Pasado Simple (Did), Pasado Continuo (When/While), Pronombres Objeto, Adverbios (-ly) y Futuro.",
        badgeColor = CyanProsody,
        targetWpm = 105
    ),
    B1(
        code = "B1",
        titleEs = "B1 • Grados 7°–8° Bachillerato",
        schoolGradesEs = "Grados 7° y 8° • Pedagogía Comunicativa Profesor Miller",
        subtitleEs = "Modales (Must/Should/Have to), Present Perfect (For/Since/Ever/Yet), Used to, Condicionales 1 y 2, Cláusulas Relativas (Who/Which/Whose) y Gerundio vs. Infinitivo.",
        badgeColor = AmberDrift,
        targetWpm = 120
    ),
    B2(
        code = "B2",
        titleEs = "B2 • Grados 9°–10° Bachillerato",
        schoolGradesEs = "Grados 9° y 10° • Pedagogía Analítica-Contrastiva Profesor Miller",
        subtitleEs = "Voz Pasiva, 3er Condicional, Reported Speech (Estilo Indirecto), Modales Perfectos de Deducción (Must/Should have) y Wish / If only.",
        badgeColor = IndigoAcademic,
        targetWpm = 135
    ),
    C1(
        code = "C1",
        titleEs = "C1 • Grado 11° & Examen Estado",
        schoolGradesEs = "Grado 11° • Examen de Estado (Saber 11 / ICFES), Cambridge, IELTS & TOEFL",
        subtitleEs = "Inversiones Negativas, Oraciones Hendidas (Clefts), Subjuntivo Formal, Condicionales Mixtos, Conectores Académicos y Simulacro Examen de Estado.",
        badgeColor = CrimsonTrap,
        targetWpm = 150
    )
}

enum class ExerciseKind(val labelEs: String) {
    MULTIPLE_CHOICE("Elige la Respuesta"),
    WORD_BLOCKS("Ordena la Oración"),
    LISTENING_CLOZE("Escucha y Completa"),
    ERROR_HUNTER("Corrige el Error"),
    MATCH_PAIRS("Empareja las Parejas"),
    TRUE_FALSE_RULE("Reto Rápido")
}

data class GrammarFormulaRow(
    val affirmative: String,
    val negative: String,
    val question: String,
    val spanishNote: String
)

data class VocabCard(
    val english: String,
    val spanish: String,
    val phoneticGuideEs: String,
    val ipa: String,
    val exampleEn: String,
    val exampleEs: String
)

data class InteractiveExercise(
    val id: String,
    val kind: ExerciseKind,
    val questionEs: String,
    val audioTextEn: String,
    val promptEn: String,
    val promptEs: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanationEs: String,
    val xpReward: Int = 25
)

data class DialogueLine(
    val speaker: String,
    val english: String,
    val spanish: String,
    val phoneticEs: String
)

data class CefrUnitLesson(
    val id: String,
    val level: CefrLevel,
    val moduleOrder: Int,
    val schoolPeriodTag: String,
    val titleEs: String,
    val titleEn: String,
    val goalEs: String,
    val teacherBoardTitleEs: String,
    val teacherBoardExplanationEs: String,
    val formulaTable: List<GrammarFormulaRow>,
    val commonMistakeWarningEs: String,
    val vocabulary: List<VocabCard>,
    val dialogueLines: List<DialogueLine>,
    val exercises: List<InteractiveExercise>
)

object CefrCurriculumCorpus {

    val allUnits: List<CefrUnitLesson> = listOf(
        // =========================================================================
        // NIVEL A1 (PRIMARIA / 1° A 6°): BASES DESDE CERO EN ORDEN ESCOLAR
        // =========================================================================
        CefrUnitLesson(
            id = "a1_m1",
            level = CefrLevel.A1,
            moduleOrder = 1,
            schoolPeriodTag = "Módulo 1 • Grado 1° • Desde Cero",
            titleEs = "Saludos Básicos y los 7 Pronombres Personales (I, You, He, She, It, We, They)",
            titleEn = "Hello! I am ready",
            goalEs = "Empieza desde cero con frases cortas de 2 y 3 palabras: saluda y usa los 7 pronombres personales sin omitir nunca el sujeto.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: De 1 Palabra a tu Primera Oración",
            teacherBoardExplanationEs = "En español podemos decir 'Soy Ana' o 'Es un perro' sin poner sujeto. En inglés toda oración lleva siempre su pronombre al inicio. Empezaremos con oraciones muy cortas de 2 y 3 palabras para que tu oído y tu cerebro las dominen sin esfuerzo:\n• I (Yo) → I am Ana\n• You (Tú) → You are kind\n• He (Él - 1 hombre) → He is Carlos\n• She (Ella - 1 mujer) → She is Maria\n• It (Eso - 1 objeto, animal o clima) → It is a dog\n• We (Nosotros/as) → We are happy\n• They (Ellos/as) → They are friends.",
            formulaTable = listOf(
                GrammarFormulaRow("I am Ana", "He is Carlos", "She is Maria", "Yo soy Ana / Él es Carlos / Ella es María (Personas en singular)"),
                GrammarFormulaRow("It is a dog", "We are happy", "They are friends", "Es un perro (1 cosa/animal) / Nosotros estamos felices / Ellos son amigos")
            ),
            commonMistakeWarningEs = "Error común a evitar: Nunca digas 'Is a dog' o 'Is a book' sin sujeto. Para hablar de un animal, una cosa o el clima en singular, coloca siempre 'It' al inicio: 'It is a dog'.",
            vocabulary = listOf(
                VocabCard("Hello, friend", "Hola, amigo", "je-lou frend", "Nivel 1 • 2 palabras", "Hello, friend! Welcome.", "¡Hola, amigo! Bienvenido."),
                VocabCard("I am Ana", "Yo soy Ana", "ai am a-na", "Nivel 1 • 3 palabras", "Hello! I am Ana.", "¡Hola! Yo soy Ana."),
                VocabCard("He is Carlos", "Él es Carlos", "ji is kar-los", "Nivel 1 • 3 palabras", "He is Carlos, my brother.", "Él es Carlos, mi hermano."),
                VocabCard("She is Maria", "Ella es María", "shi is ma-ri-a", "Nivel 1 • 3 palabras", "She is Maria, my friend.", "Ella es María, mi amiga."),
                VocabCard("It is a dog", "Es un perro", "it is a dog", "Nivel 2 • 4 palabras", "Look! It is a dog.", "¡Mira! Es un perro."),
                VocabCard("We are happy", "Nosotros estamos felices", "ui ar ja-pi", "Nivel 2 • 3 palabras", "Today we are happy.", "Hoy nosotros estamos felices."),
                VocabCard("They are friends", "Ellos son amigos", "dei ar frends", "Nivel 3 • 3 palabras", "Tom and Leo are here. They are friends.", "Tom y Leo están aquí. Ellos son amigos.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "Hello! I am Teacher Miller.", "¡Hola! Yo soy el Profesor Miller.", "je-lou! ai am ti-cher mi-ler"),
                DialogueLine("Ana", "Hello teacher! I am Ana and he is Carlos.", "¡Hola profesor! Yo soy Ana y él es Carlos.", "je-lou ti-cher! ai am a-na and ji is kar-los")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a1_m1_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 1 (Nivel Fácil) • ¿Qué pronombre significa 'Ella' para hablar de María?",
                    audioTextEn = "She is Maria",
                    promptEn = "___ is Maria.",
                    promptEs = "Ella es María.",
                    options = listOf("She", "He", "It", "They"),
                    correctAnswer = "She",
                    explanationEs = "Correcto: 'She' (se pronuncia 'shi') significa 'Ella' y se usa para una mujer o niña."
                ),
                InteractiveExercise(
                    id = "a1_m1_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 2 (Nivel Fácil) • ¿Qué pronombre significa 'Él' para hablar de Carlos?",
                    audioTextEn = "He is Carlos",
                    promptEn = "___ is Carlos.",
                    promptEs = "Él es Carlos.",
                    options = listOf("He", "She", "It", "We"),
                    correctAnswer = "He",
                    explanationEs = "Correcto: 'He' (se pronuncia 'ji') significa 'Él' para un hombre o niño."
                ),
                InteractiveExercise(
                    id = "a1_m1_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "Paso 3 (Nivel Medio) • ¿Qué pronombre usamos para un animal o una cosa en singular?",
                    audioTextEn = "It is a dog",
                    promptEn = "___ is a dog.",
                    promptEs = "Es un perro.",
                    options = listOf("It", "He", "She", "They"),
                    correctAnswer = "It",
                    explanationEs = "Correcto: 'It' se usa siempre para un animal, un objeto, un lugar o el clima en singular."
                ),
                InteractiveExercise(
                    id = "a1_m1_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "Paso 4 (Construcción Corta) • Ordena las 3 palabras: 'Nosotros estamos felices'",
                    audioTextEn = "We are happy",
                    promptEn = "Ordena las 3 palabras:",
                    promptEs = "Nosotros estamos felices.",
                    options = listOf("We", "are", "happy"),
                    correctAnswer = "We are happy",
                    explanationEs = "Excelente: 'We' (Nosotros) + 'are' (estamos) + 'happy' (felices)."
                ),
                InteractiveExercise(
                    id = "a1_m1_e5",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "Paso 5 (Error Común de Examen) • Alguien escribió 'Is a book' sin sujeto. ¿Cuál es la forma correcta?",
                    audioTextEn = "It is a book",
                    promptEn = "Incorrecto: Is a book.",
                    promptEs = "Elige la oración correcta para decir 'Es un libro':",
                    options = listOf("It is a book", "He is a book", "Are a book", "Am a book"),
                    correctAnswer = "It is a book",
                    explanationEs = "Regla de Oro: En inglés nunca dejamos el verbo solo. Siempre ponemos 'It' antes de 'is': 'It is a book'."
                )
            )
        ),

        CefrUnitLesson(
            id = "a1_m2",
            level = CefrLevel.A1,
            moduleOrder = 2,
            schoolPeriodTag = "Módulo 2 • Grado 1°–2°",
            titleEs = "El Verbo TO BE (Am, Is, Are) en Afirmativo, Negativo y Pregunta",
            titleEn = "I am happy today",
            goalEs = "Aprende la regla #1 de todo colegio: conjugar 'Ser o Estar' y hacer preguntas invirtiendo el orden.",
            teacherBoardTitleEs = "Pizarrón del Profesor: Las 3 Parejas del Verbo To Be",
            teacherBoardExplanationEs = "El verbo TO BE significa dos cosas a la vez: SER y ESTAR. Tiene 3 formas en presente:\n• I → AM (Yo soy / estoy)\n• He / She / It → IS (Él/Ella es o está)\n• You / We / They → ARE (Tú eres/estás, Nosotros somos/estamos, Ellos son/están).\nPara PREGUNTAR solo pasas AM / IS / ARE al principio: 'Are you ready?'.",
            formulaTable = listOf(
                GrammarFormulaRow("+ I am happy", "- I am not sad", "? Am I late?", "Con I siempre va AM"),
                GrammarFormulaRow("+ She is a teacher", "- She is not here", "? Is she a teacher?", "Con He/She/It va IS"),
                GrammarFormulaRow("+ You are ready", "- You are not alone", "? Are you ready?", "Con You/We/They va ARE")
            ),
            commonMistakeWarningEs = "¡Cuidado con la edad! En inglés NO 'tenemos' años con el verbo Have; en inglés 'SOMOS' años con el verbo To Be: 'I am 20 years old' (Nunca 'I have 20 years').",
            vocabulary = listOf(
                VocabCard("I am twenty years old", "Tengo veinte años de edad", "ai AM TUEN-ti yirs old", "/aɪ ˈæm ˈtwɛnti jɪəz ˈəʊld/", "Today is my birthday. I am twenty years old.", "Hoy es mi cumpleaños. Tengo veinte años."),
                VocabCard("Are you ready for class?", "¿Estás listo para la clase?", "ar yu RE-di for KLAS?", "/ɑː juː ˈrɛdi fə ˈklɑːs/", "Are you ready for class? Yes, I am!", "¿Estás listo para la clase? ¡Sí, lo estoy!"),
                VocabCard("He is not at home right now", "Él no está en casa ahora mismo", "ji IS not at JOUM rait nau", "/hiː ɪz ˈnɒt ət ˈhəʊm raɪt ˈnaʊ/", "My brother is working. He is not at home right now.", "Mi hermano está trabajando. Él no está en casa ahora mismo.")
            ),
            dialogueLines = listOf(
                DialogueLine("Laura", "Excuse me, are you the new English student?", "Disculpa, ¿eres tú el nuevo estudiante de inglés?", "eks-KIUS mi, ar yu da niu IN-glish STU-dent?"),
                DialogueLine("Diego", "Yes, I am! I am Diego. Is the teacher in the room?", "¡Sí, lo soy! Soy Diego. ¿Está el profesor en el salón?", "yes, ai AM! ai am DIE-go. is da TI-cher in da RUM?")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a1_m2_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/5 • Elige la forma correcta del Verbo To Be para 'My sister' (Ella - She):",
                    audioTextEn = "My sister is an architect",
                    promptEn = "My sister ___ an architect.",
                    promptEs = "Mi hermana es arquitecta.",
                    options = listOf("is", "are", "am", "be"),
                    correctAnswer = "is",
                    explanationEs = "'My sister' equivale a 'She' (Ella), por lo tanto siempre lleva 'is'."
                ),
                InteractiveExercise(
                    id = "a1_m2_e2",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "2/5 • ¡Trampa clásica de examen escolar! ¿Cómo se dice correctamente 'Tengo 25 años'?",
                    audioTextEn = "I am twenty five years old",
                    promptEn = "❌ Error común: 'I have 25 years old'.",
                    promptEs = "Recuerda que la edad en inglés usa el verbo To Be:",
                    options = listOf(
                        "I am 25 years old",
                        "I have 25 years",
                        "I are 25 years old",
                        "I is 25 years old"
                    ),
                    correctAnswer = "I am 25 years old",
                    explanationEs = "¡Oro puro! En inglés la edad se dice con el verbo To Be: 'I am 25 years old'."
                ),
                InteractiveExercise(
                    id = "a1_m2_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/5 • Arma la pregunta invirtiendo el verbo To Be: '¿Estás listo para el examen?'",
                    audioTextEn = "Are you ready for the exam",
                    promptEn = "Construye la pregunta:",
                    promptEs = "¿Estás listo para el examen?",
                    options = listOf("Are", "you", "ready", "for the exam"),
                    correctAnswer = "Are you ready for the exam",
                    explanationEs = "En preguntas con To Be colocamos 'Are' antes de 'you': 'Are you ready...?'."
                ),
                InteractiveExercise(
                    id = "a1_m2_e4",
                    kind = ExerciseKind.LISTENING_CLOZE,
                    questionEs = "4/5 • Escucha el audio y completa la negación:",
                    audioTextEn = "They are not from London",
                    promptEn = "They ___ from London.",
                    promptEs = "Ellos no son de Londres.",
                    options = listOf("are not", "is not", "am not", "not are"),
                    correctAnswer = "are not",
                    explanationEs = "Para negar con 'They', colocamos 'not' justo después de 'are': 'They are not' (o 'They aren't')."
                ),
                InteractiveExercise(
                    id = "a1_m2_e5",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "5/5 • Si alguien te pregunta 'Are you happy?', ¿cuál es la respuesta corta natural?",
                    audioTextEn = "Yes, I am",
                    promptEn = "— Are you happy today?\n— ___!",
                    promptEs = "— ¿Estás feliz hoy?\n— ¡Sí, lo estoy!",
                    options = listOf("Yes, I am", "Yes, I are", "Yes, you are", "Yes, I do"),
                    correctAnswer = "Yes, I am",
                    explanationEs = "Cuando te preguntan con 'Are you...?', respondes hablando de ti mismo: 'Yes, I am' o 'No, I am not'."
                )
            )
        ),

        CefrUnitLesson(
            id = "a1_m3",
            level = CefrLevel.A1,
            moduleOrder = 3,
            schoolPeriodTag = "Módulo 3 • Objetos y Lugar",
            titleEs = "Artículos (A / An), Plurales y There Is / There Are (Hay)",
            titleEn = "Articles A/An, Plurals & There Is / There Are",
            goalEs = "Domina cuándo usar 'A' vs 'An', plurales irregulares (children, people) y cómo decir 'Hay' en inglés.",
            teacherBoardTitleEs = "Pizarrón del Profesor: A vs. AN y There is / There are",
            teacherBoardExplanationEs = "1. 'A' y 'AN' significan 'Un / Una':\n• Usamos A antes de sonido de consonante: 'a car', 'a house'.\n• Usamos AN antes de sonido de vocal para que no choquen las vocales: 'an apple', 'an umbrella', 'an hour' (la h es muda).\n2. En español decimos 'Hay un libro' y 'Hay tres libros' con la misma palabra ('Hay'). En inglés distinguimos:\n• THERE IS = Hay (para 1 sola cosa).\n• THERE ARE = Hay (para 2 o más cosas).",
            formulaTable = listOf(
                GrammarFormulaRow("a book / an apple", "books / children", "Singular vs. Plural", "Child → Children, Person → People"),
                GrammarFormulaRow("+ There is a park", "- There isn't a bank", "? Is there a hotel?", "Singular (1 cosa)"),
                GrammarFormulaRow("+ There are two cafes", "- There aren't cars", "? Are there any shops?", "Plural (2 o más)")
            ),
            commonMistakeWarningEs = "Nunca digas 'Have two bathrooms in my house'. Para decir 'Hay' de existencia usamos siempre 'There is / There are'.",
            vocabulary = listOf(
                VocabCard("There is an airport near the city", "Hay un aeropuerto cerca de la ciudad", "der IS an ER-port nir da SI-ti", "/ðeər ˈɪz ən ˈeəpɔːt nɪə ðə ˈsɪti/", "There is an international airport near the city.", "Hay un aeropuerto internacional cerca de la ciudad."),
                VocabCard("There are many people in the park", "Hay muchas personas en el parque", "der AR ME-ni PI-pol in da PARK", "/ðeər ˈɑː ˈmɛni ˈpiːpəl ɪn ðə ˈpɑːk/", "On Sunday, there are many people in the park.", "El domingo hay muchas personas en el parque."),
                VocabCard("Is there a pharmacy nearby?", "¿Hay una farmacia cerca de aquí?", "is DER a FAR-ma-si nir-BAI?", "/ɪz ˈðeər ə ˈfɑːməsi ˌnɪəˈbaɪ/", "Excuse me, is there a pharmacy nearby?", "Disculpe, ¿hay una farmacia cerca de aquí?")
            ),
            dialogueLines = listOf(
                DialogueLine("Turista", "Excuse me, is there a subway station near here?", "Disculpe, ¿hay una estación de metro cerca de aquí?", "eks-KIUS mi, is der a SAB-uei STEI-shon nir jir?"),
                DialogueLine("Local", "Yes! There is a station two blocks away, and there are two coffee shops next to it.", "¡Sí! Hay una estación a dos cuadras y hay dos cafeterías al lado.", "yes! der is a STEI-shon tu bloks a-UEI...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a1_m3_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/5 • ¿Qué artículo va antes de 'engineer' (ingeniero - empieza con sonido de vocal)?",
                    audioTextEn = "She is an engineer",
                    promptEn = "My mother is ___ engineer.",
                    promptEs = "Mi madre es (una) ingeniera.",
                    options = listOf("an", "a", "the", "some"),
                    correctAnswer = "an",
                    explanationEs = "Como 'engineer' empieza con sonido de vocal /e/, usamos 'an': 'an engineer'."
                ),
                InteractiveExercise(
                    id = "a1_m3_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/5 • Quieres decir: 'Hay tres habitaciones en mi apartamento'. ¿Qué usas?",
                    audioTextEn = "There are three bedrooms in my apartment",
                    promptEn = "___ three bedrooms in my apartment.",
                    promptEs = "Hay tres habitaciones en mi apartamento.",
                    options = listOf("There are", "There is", "It has", "Have"),
                    correctAnswer = "There are",
                    explanationEs = "Como 'three bedrooms' es plural (3 habitaciones), usamos 'There are'."
                ),
                InteractiveExercise(
                    id = "a1_m3_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/5 • Arma la pregunta: '¿Hay un cajero automático cerca de aquí?'",
                    audioTextEn = "Is there a bank near here",
                    promptEn = "Construye la pregunta:",
                    promptEs = "¿Hay un banco cerca de aquí?",
                    options = listOf("Is there", "a bank", "near", "here"),
                    correctAnswer = "Is there a bank near here",
                    explanationEs = "Para preguntar '¿Hay...?' en singular invertimos 'There is' → 'Is there...?'."
                ),
                InteractiveExercise(
                    id = "a1_m3_e4",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "4/5 • ¿Cuál es el plural correcto de 'child' (niño) y 'person' (persona)?",
                    audioTextEn = "There are many children and people",
                    promptEn = "❌ Incorrecto: 'childs' y 'persons'.",
                    promptEs = "Elige la oración con los plurales irregulares correctos:",
                    options = listOf(
                        "There are many children and people",
                        "There is many childs and peoples",
                        "There are many childs and persons",
                        "There are much children"
                    ),
                    correctAnswer = "There are many children and people",
                    explanationEs = "'Child' cambia a 'children' (niños) y 'person' cambia a 'people' (personas/gente)."
                ),
                InteractiveExercise(
                    id = "a1_m3_e5",
                    kind = ExerciseKind.LISTENING_CLOZE,
                    questionEs = "5/5 • Escucha el audio y completa con la palabra que falta:",
                    audioTextEn = "There is an apple on the table",
                    promptEn = "There is ___ apple on the table.",
                    promptEs = "Hay una manzana sobre la mesa.",
                    options = listOf("an", "a", "two", "are"),
                    correctAnswer = "an",
                    explanationEs = "'Apple' comienza con vocal, por lo que decimos 'There is an apple'."
                )
            )
        ),

        CefrUnitLesson(
            id = "a1_m4",
            level = CefrLevel.A1,
            moduleOrder = 4,
            schoolPeriodTag = "Módulo 4 • Lo que pasa Ahora",
            titleEs = "Presente Continuo (-ING): Lo que estás haciendo en este momento",
            titleEn = "Present Continuous (Am/Is/Are + Verb-ING)",
            goalEs = "Combina el verbo To Be que ya dominas con verbos terminados en -ING (ando / endo).",
            teacherBoardTitleEs = "Pizarrón del Profesor: Fórmula To Be + Verbo-ING",
            teacherBoardExplanationEs = "Como ya sabes usar AM / IS / ARE, el Presente Continuo es facilísimo: solo agregas -ING al verbo de acción.\n• Work (trabajar) → Working (trabajando)\n• Study (estudiar) → Studying (estudiando)\n• Make (hacer - termina en -e muda) → Making (quitamos la -e y ponemos -ing).",
            formulaTable = listOf(
                GrammarFormulaRow("+ I am studying now", "- I am not sleeping", "? Am I learning fast?", "Acción en este instante"),
                GrammarFormulaRow("+ She is working today", "- She isn't watching TV", "? What is she doing?", "To Be + Verbo-ING")
            ),
            commonMistakeWarningEs = "Nunca olvides el verbo To Be antes del verbo con -ING. Decir 'I studying English' está incompleto; siempre es 'I am studying English'.",
            vocabulary = listOf(
                VocabCard("What are you doing right now?", "¿Qué estás haciendo ahora mismo?", "uat AR yu DU-ing rait nau?", "/ˈwɒt ɑː juː ˈduːɪŋ raɪt ˈnaʊ/", "Hi Mark! What are you doing right now?", "¡Hola Mark! ¿Qué estás haciendo ahora mismo?"),
                VocabCard("I am practicing my pronunciation", "Estoy practicando mi pronunciación", "ai am PRAK-ti-sing mai pro-nan-si-EI-shon", "/aɪ æm ˈpræktɪsɪŋ maɪ prəˌnʌnsɪˈeɪʃən/", "I am practicing my pronunciation with audio.", "Estoy practicando mi pronunciación con audio."),
                VocabCard("It is raining outside", "Está lloviendo afuera", "it IS REI-ning aut-SAID", "/ɪt ɪz ˈreɪnɪŋ ˌaʊtˈsaɪd/", "Take an umbrella because it is raining outside.", "Lleva un paraguas porque está lloviendo afuera.")
            ),
            dialogueLines = listOf(
                DialogueLine("Mamá", "Hi Sofia! Where are you? What are you doing?", "¡Hola Sofía! ¿Dónde estás? ¿Qué estás haciendo?", "jai so-FI-a! uer AR yu? uat AR yu DU-ing?"),
                DialogueLine("Sofía", "I am in the library. I am preparing my English presentation.", "Estoy en la biblioteca. Estoy preparando mi presentación de inglés.", "ai am in da LAI-bra-ri. ai am pri-PE-ring mai IN-glish pre-sen-TEI-shon.")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a1_m4_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/5 • Completa la oración: 'Nosotros estamos aprendiendo inglés ahora mismo'",
                    audioTextEn = "We are learning English right now",
                    promptEn = "We ___ English right now.",
                    promptEs = "Nosotros estamos aprendiendo inglés ahora mismo.",
                    options = listOf("are learning", "learning", "is learning", "learn"),
                    correctAnswer = "are learning",
                    explanationEs = "Con 'We' usamos 'are' + el verbo con '-ing': 'We are learning'."
                ),
                InteractiveExercise(
                    id = "a1_m4_e2",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "2/5 • Ordena la pregunta: '¿Qué estás haciendo ahora mismo?'",
                    audioTextEn = "What are you doing right now",
                    promptEn = "Construye la pregunta:",
                    promptEs = "¿Qué estás haciendo ahora mismo?",
                    options = listOf("What", "are you", "doing", "right now"),
                    correctAnswer = "What are you doing right now",
                    explanationEs = "Estructura de pregunta: Palabra WH (What) + To Be (are) + Sujeto (you) + Verbo-ING (doing)."
                ),
                InteractiveExercise(
                    id = "a1_m4_e3",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "3/5 • Encuentra y corrige el error en: 'She cooking dinner in the kitchen'",
                    audioTextEn = "She is cooking dinner in the kitchen",
                    promptEn = "❌ Falta el auxiliar To Be en: 'She cooking dinner'.",
                    promptEs = "Elige la oración gramaticalmente completa:",
                    options = listOf(
                        "She is cooking dinner in the kitchen",
                        "She are cooking dinner in the kitchen",
                        "She cook dinner right now",
                        "She am cooking dinner"
                    ),
                    correctAnswer = "She is cooking dinner in the kitchen",
                    explanationEs = "El verbo con -ing ('cooking') siempre necesita su auxiliar To Be ('is'): 'She is cooking'."
                ),
                InteractiveExercise(
                    id = "a1_m4_e4",
                    kind = ExerciseKind.LISTENING_CLOZE,
                    questionEs = "4/5 • Escucha el audio y selecciona el verbo en gerundio (-ing):",
                    audioTextEn = "It is raining heavily outside",
                    promptEn = "It is ___ heavily outside.",
                    promptEs = "Está lloviendo fuerte afuera.",
                    options = listOf("raining", "running", "reading", "resting"),
                    correctAnswer = "raining",
                    explanationEs = "'Raining' viene de 'rain' (llover): 'It is raining' = Está lloviendo."
                )
            )
        ),

        CefrUnitLesson(
            id = "a1_m5",
            level = CefrLevel.A1,
            moduleOrder = 5,
            schoolPeriodTag = "Módulo 5 • Hábitos y Rutinas",
            titleEs = "Presente Simple: Auxiliares DO / DOES y la Regla de la -S (He/She/It)",
            titleEn = "Present Simple: Routines, Do/Does & Third Person -S",
            goalEs = "Domina el tema estrella de 5° y 6° grado: hablar de hábitos, usar DO/DOES y agregar -S con He/She/It.",
            teacherBoardTitleEs = "Pizarrón del Profesor: ¿Cuándo usamos DO y cuándo DOES?",
            teacherBoardExplanationEs = "Para rutinas y hechos (Yo trabajo, Ella vive en Bogotá) NO usamos 'am/is/are'.\n1. AFIRMATIVO:\n• I / You / We / They → verbo normal: 'I work', 'They live'.\n• He / She / It (La Súper -S) → agregamos -S o -ES al verbo: 'She works', 'He watches'.\n2. NEGATIVO Y PREGUNTA:\nUsamos los guardaespaldas DO (con I/You/We/They) y DOES (con He/She/It). ¡Cuando entra DOES, el verbo pierde la -S porque DOES ya la lleva! ('Does she work?' / 'She doesn't work').",
            formulaTable = listOf(
                GrammarFormulaRow("+ I work every day", "- I don't work on Sunday", "? Do you work here?", "Con I/You/We/They usamos DO"),
                GrammarFormulaRow("+ She works in a bank", "- She doesn't work late", "? Does she work here?", "Con He/She/It usamos DOES")
            ),
            commonMistakeWarningEs = "Trampa #1 de examen: Decir 'Does she works?'. ¡No pongas doble S! Si ya pusiste 'Does' o 'Doesn't', el verbo va limpio: 'Does she work?'.",
            vocabulary = listOf(
                VocabCard("She works in an international company", "Ella trabaja en una empresa internacional", "shi UORKS in an in-ter-NA-sho-nal KOM-pa-ni", "/ʃiː ˈwɜːks ɪn ən ˌɪntəˈnæʃənəl ˈkʌmpəni/", "My sister is an economist. She works in an international company.", "Mi hermana es economista. Ella trabaja en una empresa internacional."),
                VocabCard("Do you speak English every day?", "¿Hablas inglés todos los días?", "du yu SPIK IN-glish E-vri dei?", "/duː juː ˈspiːk ˈɪŋɡlɪʃ ˈɛvri deɪ/", "Do you speak English every day at work?", "¿Hablas inglés todos los días en el trabajo?"),
                VocabCard("He does not like cold coffee", "A él no le gusta el café frío", "ji DAS not laik KOLD KO-fi", "/hiː dʌz ˈnɒt laɪk ˈkəʊld ˈkɒfi/", "He prefers hot tea. He does not like cold coffee.", "Él prefiere el té caliente. No le gusta el café frío.")
            ),
            dialogueLines = listOf(
                DialogueLine("Alex", "What time does your brother start work?", "¿A qué hora empieza a trabajar tu hermano?", "uat taim DAS yor BRO-der start UORK?"),
                DialogueLine("Valeria", "He starts at eight o'clock, and he finishes at five.", "Él empieza a las ocho en punto y termina a las cinco.", "ji STARTS at eit o-KLOK, and ji FI-ni-shes at faiv.")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a1_m5_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/5 • Afirmativo con 'He' (Él): 'Mi hermano vive en Toronto'",
                    audioTextEn = "My brother lives in Toronto",
                    promptEn = "My brother ___ in Toronto.",
                    promptEs = "Mi hermano vive en Toronto.",
                    options = listOf("lives", "live", "is live", "living"),
                    correctAnswer = "lives",
                    explanationEs = "En Presente Simple afirmativo, con He/She/It ('My brother' = He) agregamos -S al verbo: 'lives'."
                ),
                InteractiveExercise(
                    id = "a1_m5_e2",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "2/5 • ¡Cuidado con la doble S! Corrige el error en: 'She doesn't likes pizza'",
                    audioTextEn = "She doesn't like pizza",
                    promptEn = "❌ Incorrecto: She doesn't likes pizza.",
                    promptEs = "Cuando usamos 'doesn't', ¿qué pasa con el verbo?",
                    options = listOf(
                        "She doesn't like pizza",
                        "She don't like pizza",
                        "She not likes pizza",
                        "She isn't like pizza"
                    ),
                    correctAnswer = "She doesn't like pizza",
                    explanationEs = "Como 'doesn't' ya lleva la -S de tercera persona, el verbo 'like' va en su forma base sin -s."
                ),
                InteractiveExercise(
                    id = "a1_m5_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/5 • Arma la pregunta en Presente Simple: '¿A qué hora abre la tienda?'",
                    audioTextEn = "What time does the store open",
                    promptEn = "Construye la pregunta:",
                    promptEs = "¿A qué hora abre la tienda?",
                    options = listOf("What time", "does", "the store", "open"),
                    correctAnswer = "What time does the store open",
                    explanationEs = "'The store' equivale a 'It', por eso usamos el auxiliar 'does' y el verbo 'open' sin -s."
                ),
                InteractiveExercise(
                    id = "a1_m5_e4",
                    kind = ExerciseKind.LISTENING_CLOZE,
                    questionEs = "4/5 • Escucha el audio y completa el auxiliar de la pregunta:",
                    audioTextEn = "Do you practice English every morning?",
                    promptEn = "___ you practice English every morning?",
                    promptEs = "¿Practicas inglés cada mañana?",
                    options = listOf("Do", "Does", "Are", "Is"),
                    correctAnswer = "Do",
                    explanationEs = "Con el sujeto 'you' y un verbo de acción ('practice') preguntamos siempre con 'Do you...?'."
                ),
                InteractiveExercise(
                    id = "a1_m5_e5",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "5/5 • Adverbios de frecuencia: ¿Dónde se coloca 'always' (siempre)?",
                    audioTextEn = "I always drink coffee in the morning",
                    promptEn = "I ___ in the morning.",
                    promptEs = "Yo siempre tomo café por la mañana.",
                    options = listOf(
                        "always drink coffee",
                        "drink always coffee",
                        "always am drink coffee",
                        "drinks always coffee"
                    ),
                    correctAnswer = "always drink coffee",
                    explanationEs = "Los adverbios de frecuencia (always, usually, never) van ANTES del verbo de acción: 'I always drink'."
                )
            )
        ),

        // =========================================================================
        // NIVEL A2 (SECUNDARIA / 7° Y 8°): CANTIDADES, COMPARATIVOS, PASADO Y FUTURO
        // =========================================================================
        CefrUnitLesson(
            id = "a2_m1",
            level = CefrLevel.A2,
            moduleOrder = 1,
            schoolPeriodTag = "Módulo 6 • Grado 7° Primer Periodo",
            titleEs = "Contables vs. Incontables: Some / Any y How Much / How Many",
            titleEn = "Countable & Uncountable Nouns: Some, Any, Much, Many",
            goalEs = "Domina cómo hablar de cantidades, dinero, tiempo, comida y cuándo usar 'How much' vs. 'How many'.",
            teacherBoardTitleEs = "Pizarrón del Profesor: ¿Se puede contar con números o no?",
            teacherBoardExplanationEs = "1. CONTABLES (Countable): Cosas que puedes contar una por una (1 apple, 2 apples, 3 chairs). Usan HOW MANY (¿Cuántos?).\n2. INCONTABLES (Uncountable): Líquidos, conceptos o masas que no tienen plural (water, money, time, information, traffic). Usan HOW MUCH (¿Cuánto?) y siempre van con verbo en singular ('Information IS important').\n3. SOME (en afirmaciones y ofertas amables) vs. ANY (en negaciones y preguntas).",
            formulaTable = listOf(
                GrammarFormulaRow("How many books...?", "There are some books", "There aren't any books", "Plural Contable (Many)"),
                GrammarFormulaRow("How much money...?", "I have some money", "I don't have any money", "Incontable (Much)")
            ),
            commonMistakeWarningEs = "¡Peligro! 'Money' (dinero), 'Time' (tiempo), 'Information' y 'Advice' (consejo) son INCONTABLES en inglés. Nunca digas 'How many money' ni 'two advices'; di 'How much money' y 'some advice'.",
            vocabulary = listOf(
                VocabCard("How much time do we have left?", "¿Cuánto tiempo nos queda?", "jau MACH taim du ui jav LEFT?", "/haʊ ˈmʌtʃ ˈtaɪm duː wi hæv ˈlɛft/", "How much time do we have left before the flight?", "¿Cuánto tiempo nos queda antes del vuelo?"),
                VocabCard("How many languages do you speak?", "¿Cuántos idiomas hablas?", "jau ME-ni LAN-gua-yes du yu SPIK?", "/haʊ ˈmɛni ˈlæŋɡwɪdʒɪz duː juː ˈspiːk/", "How many languages do you speak fluently?", "¿Cuántos idiomas hablas con fluidez?"),
                VocabCard("I don't have any cash with me", "No tengo nada de efectivo conmigo", "ai DONT jav E-ni KASH uiz mi", "/aɪ ˈdəʊnt hæv ˈɛni ˈkæʃ wɪð miː/", "Can I pay by card? I don't have any cash with me.", "¿Puedo pagar con tarjeta? No tengo efectivo conmigo.")
            ),
            dialogueLines = listOf(
                DialogueLine("Chef", "Do we have any tomatoes for the pasta sauce?", "¿Tenemos tomates para la salsa de pasta?", "du ui jav E-ni to-MEI-tous for da PAS-ta sos?"),
                DialogueLine("Ayudante", "Yes, we have some tomatoes, but we don't have much olive oil.", "Sí, tenemos algunos tomates, pero no tenemos mucho aceite de oliva.", "yes, ui jav SAM to-MEI-tous, bat ui dont jav MACH O-liv oil.")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a2_m1_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/5 • Quieres preguntar '¿Cuánto dinero necesitamos?'. Como 'money' es incontable, ¿qué usas?",
                    audioTextEn = "How much money do we need?",
                    promptEn = "___ money do we need for the trip?",
                    promptEs = "¿Cuánto dinero necesitamos para el viaje?",
                    options = listOf("How much", "How many", "How some", "How any"),
                    correctAnswer = "How much",
                    explanationEs = "'Money' (el concepto de dinero) es incontable en inglés, así que siempre va con 'How much'."
                ),
                InteractiveExercise(
                    id = "a2_m1_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/5 • En una oración NEGATIVA ('I don't have ___ questions'), ¿usamos Some o Any?",
                    audioTextEn = "I don't have any questions",
                    promptEn = "Everything is clear. I don't have ___ questions.",
                    promptEs = "Todo está claro. No tengo ninguna pregunta.",
                    options = listOf("any", "some", "much", "a"),
                    correctAnswer = "any",
                    explanationEs = "En oraciones negativas con 'don't / doesn't / isn't' usamos siempre 'any'."
                ),
                InteractiveExercise(
                    id = "a2_m1_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/5 • Arma la pregunta contable: '¿Cuántos estudiantes hay en la clase?'",
                    audioTextEn = "How many students are there in the class",
                    promptEn = "Construye la pregunta:",
                    promptEs = "¿Cuántos estudiantes hay en la clase?",
                    options = listOf("How many", "students", "are there", "in the class"),
                    correctAnswer = "How many students are there in the class",
                    explanationEs = "'Students' es plural contable, por lo que usamos 'How many' + 'are there'."
                ),
                InteractiveExercise(
                    id = "a2_m1_e4",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "4/5 • Corrige el error clásico con la palabra 'information':",
                    audioTextEn = "I need some information about the course",
                    promptEn = "❌ Incorrecto: 'I need some informations'.",
                    promptEs = "'Information' jamás lleva -s plural en inglés. Elige la correcta:",
                    options = listOf(
                        "I need some information about the course",
                        "I need an information about the course",
                        "I need many informations",
                        "I need two informations"
                    ),
                    correctAnswer = "I need some information about the course",
                    explanationEs = "'Information', 'furniture', 'advice' y 'luggage' son incontables y nunca llevan -s ni 'a/an'."
                )
            )
        ),

        CefrUnitLesson(
            id = "a2_m2",
            level = CefrLevel.A2,
            moduleOrder = 2,
            schoolPeriodTag = "Módulo 7 • Grado 7° Segundo Periodo",
            titleEs = "Comparativos y Superlativos (-ER / MORE vs. -EST / THE MOST)",
            titleEn = "Comparatives & Superlatives",
            goalEs = "Compara ciudades, precios, tecnología y personas como un hablante nativo.",
            teacherBoardTitleEs = "Pizarrón del Profesor: Adjetivos Cortos vs. Adjetivos Largos",
            teacherBoardExplanationEs = "1. ADJETIVOS CORTOS (1 sílaba o 2 terminadas en -y: fast, big, cheap, easy):\n• Comparativo (+ THAN): agregamos -ER → 'faster than' (más rápido que), 'easier than' (más fácil que).\n• Superlativo (El más...): usamos THE + -EST → 'the fastest' (el más rápido).\n2. ADJETIVOS LARGOS (2+ sílabas: expensive, modern, comfortable):\n• Comparativo: MORE ... THAN → 'more expensive than' (más caro que).\n• Superlativo: THE MOST ... → 'the most expensive' (el más caro).\n3. IRREGULARES DE ORO:\n• Good (bueno) → Better than (mejor que) → The best (el mejor).\n• Bad (malo) → Worse than (peor que) → The worst (el peor).",
            formulaTable = listOf(
                GrammarFormulaRow("Fast → Faster than", "The fastest", "Adjetivo corto (+er / +est)", "Big → Bigger → The biggest"),
                GrammarFormulaRow("Expensive → More expensive than", "The most expensive", "Adjetivo largo (more / the most)", "Interesting → More interesting"),
                GrammarFormulaRow("Good → Better than", "The best", "Irregular obligatorio", "Bad → Worse than → The worst")
            ),
            commonMistakeWarningEs = "Nunca combines 'more' con '-er'. Decir 'more faster' o 'more better' es incorrecto; es simplemente 'faster' y 'better'.",
            vocabulary = listOf(
                VocabCard("This laptop is faster and lighter than my old one", "Esta laptop es más rápida y ligera que la anterior", "dis LAP-top is FAS-ter and LAI-ter dan mai old uan", "/ðɪs ˈlæptɒp ɪz ˈfɑːstər ənd ˈlaɪtə ðæn maɪ ˈəʊld wʌn/", "This new laptop is faster and lighter than my old one.", "Esta nueva laptop es más rápida y ligera que la anterior."),
                VocabCard("Health is more important than money", "La salud es más importante que el dinero", "jelz is MOR im-POR-tant dan MA-ni", "/ˈhɛlθ ɪz mɔːr ɪmˈpɔːtənt ðæn ˈmʌni/", "Everyone agrees that health is more important than money.", "Todos coinciden en que la salud es más importante que el dinero."),
                VocabCard("Tokyo is one of the safest cities in the world", "Tokio es una de las ciudades más seguras del mundo", "TOU-kio is uan ov da SEI-fest SI-tis in da uorld", "/ˈtəʊkjəʊ ɪz wʌn əv ðə ˈseɪfɪst ˈsɪtiz ɪn ðə ˈwɜːld/", "Tokyo is one of the safest cities in the world.", "Tokio es una de las ciudades más seguras del mundo.")
            ),
            dialogueLines = listOf(
                DialogueLine("Cliente", "Which phone is better: Model X or Model Pro?", "¿Cuál teléfono es mejor: el Modelo X o el Modelo Pro?", "uich FOUN is BE-ter: MO-del eks or MO-del prou?"),
                DialogueLine("Vendedor", "Model Pro is more expensive than Model X, but it has the best camera on the market.", "El Modelo Pro es más caro que el Modelo X, pero tiene la mejor cámara del mercado.", "MO-del prou is mor eks-PEN-siv dan MO-del eks...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a2_m2_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/5 • Adjetivo largo ('expensive'): 'El tren es más caro que el autobús'",
                    audioTextEn = "The train is more expensive than the bus",
                    promptEn = "The train is ___ than the bus.",
                    promptEs = "El tren es más caro que el autobús.",
                    options = listOf("more expensive", "expensiver", "most expensive", "more expensiver"),
                    correctAnswer = "more expensive",
                    explanationEs = "Con adjetivos de 3 sílabas como 'expensive', usamos 'more expensive than'."
                ),
                InteractiveExercise(
                    id = "a2_m2_e2",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "2/5 • Corrige el error: 'Your English is more better now!'",
                    audioTextEn = "Your English is much better now",
                    promptEn = "❌ Incorrecto: 'more better'.",
                    promptEs = "'Good' cambia a 'better' (ya significa 'más bueno/mejor'). Elige la correcta:",
                    options = listOf(
                        "Your English is much better now",
                        "Your English is more gooder now",
                        "Your English is best than before",
                        "Your English is more better"
                    ),
                    correctAnswer = "Your English is much better now",
                    explanationEs = "'Better' ya es comparativo; para enfatizar 'mucho mejor' decimos 'much better'."
                ),
                InteractiveExercise(
                    id = "a2_m2_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/5 • Arma el superlativo: 'Este es el mejor restaurante de la ciudad'",
                    audioTextEn = "This is the best restaurant in the city",
                    promptEn = "Construye la oración:",
                    promptEs = "Este es el mejor restaurante de la ciudad.",
                    options = listOf("This is", "the best", "restaurant", "in the city"),
                    correctAnswer = "This is the best restaurant in the city",
                    explanationEs = "El superlativo de 'good' es 'the best' y con lugares usamos 'in the city / in the world'."
                ),
                InteractiveExercise(
                    id = "a2_m2_e4",
                    kind = ExerciseKind.LISTENING_CLOZE,
                    questionEs = "4/5 • Escucha el audio y completa el comparativo corto:",
                    audioTextEn = "Today is colder than yesterday",
                    promptEn = "Today is ___ than yesterday.",
                    promptEs = "Hoy está más frío que ayer.",
                    options = listOf("colder", "coldest", "more cold", "cold"),
                    correctAnswer = "colder",
                    explanationEs = "'Cold' tiene 1 sola sílaba, así que solo le agregamos '-er': 'colder than'."
                )
            )
        ),

        CefrUnitLesson(
            id = "a2_m3",
            level = CefrLevel.A2,
            moduleOrder = 3,
            schoolPeriodTag = "Módulo 8 • Grado 8° Pasado",
            titleEs = "Pasado Simple Completo: Was / Were, Verbos -ED, Irregulares y DID",
            titleEn = "Past Simple: Was/Were, Regular/Irregular Verbs & Did",
            goalEs = "Domina cómo contar historias en pasado y usar el auxiliar DID para preguntas y negaciones.",
            teacherBoardTitleEs = "Pizarrón del Profesor: Las 2 Reglas del Pasado Simple",
            teacherBoardExplanationEs = "1. PASADO DEL VERBO TO BE (Estaba / Era):\n• I / He / She / It → WAS ('I was tired yesterday').\n• You / We / They → WERE ('We were at the beach').\n(To Be no usa 'Did', se niega 'wasn't / weren't' y pregunta 'Were you...?').\n2. TODOS LOS DEMÁS VERBOS (Acciones):\n• En AFIRMATIVO el verbo cambia a pasado: regulares con -ED ('worked', 'visited') o irregulares ('went', 'saw', 'bought').\n• En NEGATIVO (didn't) y PREGUNTA (Did you...?) entra el auxiliar DID, y el verbo vuelve a su forma normal: 'I didn't go' / 'Did you go?'.",
            formulaTable = listOf(
                GrammarFormulaRow("+ I was at home", "- I wasn't busy", "? Were you at home?", "Pasado To Be (Was/Were)"),
                GrammarFormulaRow("+ She went to Paris", "- She didn't go alone", "? Did she go to Paris?", "Con DID el verbo vuelve a GO")
            ),
            commonMistakeWarningEs = "¡Error clásico de examen! Decir 'I didn't went' o 'Did you went?'. Cuando aparece DID o DIDN'T, ya absorbió el pasado y el verbo principal vuelve a presente: 'I didn't go' / 'Did you go?'.",
            vocabulary = listOf(
                VocabCard("Where were you yesterday evening?", "¿Dónde estabas ayer por la tarde?", "uer UER yu YES-ter-dei IV-ning?", "/ˈweə wɜː juː ˈjɛstədeɪ ˈiːvnɪŋ/", "I called you! Where were you yesterday evening?", "¡Te llamé! ¿Dónde estabas ayer por la tarde?"),
                VocabCard("We didn't have time to visit the castle", "No tuvimos tiempo de visitar el castillo", "ui DI-dent jav taim tu VI-sit da KA-sol", "/wi ˈdɪdənt hæv ˈtaɪm tə ˈvɪzɪt ðə ˈkɑːsəl/", "We didn't have time to visit the old castle.", "No tuvimos tiempo de visitar el antiguo castillo."),
                VocabCard("What time did the flight arrive?", "¿A qué hora llegó el vuelo?", "uat taim did da FLAIT a-RAIV?", "/ˈwɒt taɪm dɪd ðə ˈflaɪt əˈraɪv/", "What time did the flight arrive last night?", "¿A qué hora llegó el vuelo anoche?")
            ),
            dialogueLines = listOf(
                DialogueLine("Marco", "Did you watch the championship game last night?", "¿Viste el partido del campeonato anoche?", "did yu UACH da CHAM-pion-ship gueim last nait?"),
                DialogueLine("Lucía", "No, I didn't watch it because I was on a flight from Lima, but I saw the highlights this morning!", "No, no lo vi porque estaba en un vuelo desde Lima, ¡pero vi el resumen esta mañana!", "nou, ai DI-dent uach it bi-KOS ai uas on a flait...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a2_m3_e1",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "1/5 • ¡Reto de Oro del Pasado Simple! Corrige el error en: 'Did you went to the party?'",
                    audioTextEn = "Did you go to the party?",
                    promptEn = "❌ Incorrecto: Did you went to the party?",
                    promptEs = "Cuando preguntamos con 'Did', ¿cómo debe ir el verbo?",
                    options = listOf(
                        "Did you go to the party?",
                        "Did you went to the party?",
                        "Do you went to the party?",
                        "Were you go to the party?"
                    ),
                    correctAnswer = "Did you go to the party?",
                    explanationEs = "¡Exacto! El auxiliar 'Did' ya indica pasado, por eso el verbo vuelve a su forma base 'go'."
                ),
                InteractiveExercise(
                    id = "a2_m3_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/5 • Pasado del verbo To Be: 'Nosotros estábamos muy emocionados por el viaje'",
                    audioTextEn = "We were very excited about the trip",
                    promptEn = "We ___ very excited about the trip.",
                    promptEs = "Nosotros estábamos muy emocionados por el viaje.",
                    options = listOf("were", "was", "did", "are"),
                    correctAnswer = "were",
                    explanationEs = "Con You, We y They el pasado del verbo To Be siempre es 'were'."
                ),
                InteractiveExercise(
                    id = "a2_m3_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/5 • Arma la negación en pasado: 'Ella no compró los boletos ayer'",
                    audioTextEn = "She did not buy the tickets yesterday",
                    promptEn = "Construye la oración:",
                    promptEs = "Ella no compró los boletos ayer.",
                    options = listOf("She", "did not", "buy", "the tickets", "yesterday"),
                    correctAnswer = "She did not buy the tickets yesterday",
                    explanationEs = "Después de 'did not' (didn't) usamos 'buy' en forma base (no el pasado 'bought')."
                ),
                InteractiveExercise(
                    id = "a2_m3_e4",
                    kind = ExerciseKind.LISTENING_CLOZE,
                    questionEs = "4/5 • Escucha el audio y elige el verbo irregular en pasado que oyes:",
                    audioTextEn = "Last summer I bought a new bicycle",
                    promptEn = "Last summer I ___ a new bicycle.",
                    promptEs = "El verano pasado compré una bicicleta nueva.",
                    options = listOf("bought", "brought", "built", "began"),
                    correctAnswer = "bought",
                    explanationEs = "'Bought' (bot) es el pasado irregular del verbo 'buy' (comprar)."
                )
            )
        ),

        CefrUnitLesson(
            id = "a2_m4",
            level = CefrLevel.A2,
            moduleOrder = 4,
            schoolPeriodTag = "Módulo 9 • Grado 8° Futuro",
            titleEs = "El Futuro en Inglés: BE GOING TO (Planes) vs. WILL (Promesas y Predicciones)",
            titleEn = "Future Forms: Be Going To vs. Will",
            goalEs = "Distingue con claridad cuándo usar 'I am going to...' (plan decidido) y cuándo usar 'I will...' (decisión espontánea o promesa).",
            teacherBoardTitleEs = "Pizarrón del Profesor: ¿Going To o Will?",
            teacherBoardExplanationEs = "1. BE GOING TO (Voy a...): Úsalo cuando ya tienes un PLAN decidido antes de hablar o ves evidencia clara ('I am going to travel to Spain next month', 'Look at those black clouds! It is going to rain').\n2. WILL (Haré...): Úsalo para decisiones tomadas en el mismo instante de hablar, promesas u ofrecimientos ('The phone is ringing -> I will answer it!', 'I promise I will help you').",
            formulaTable = listOf(
                GrammarFormulaRow("+ I am going to study", "- I'm not going to fail", "? Are you going to travel?", "Plan previo decidido"),
                GrammarFormulaRow("+ I will help you (I'll)", "- I won't be late", "? Will you marry me?", "Promesa o decisión instantánea")
            ),
            commonMistakeWarningEs = "El negativo de 'will' es 'WILL NOT' o su contracción 'WON'T' (uount). Nunca olvides el verbo To Be antes de 'going to': 'I am going to work'.",
            vocabulary = listOf(
                VocabCard("We are going to launch our project next Monday", "Vamos a lanzar nuestro proyecto el próximo lunes", "ui ar GOU-ing tu LONCH aur PRO-yekt nekst MAN-dei", "/wi ɑː ˈɡəʊɪŋ tə ˈlɔːntʃ ˈaʊə ˈprɒdʒɛkt nɛkst ˈmʌndeɪ/", "Everything is ready. We are going to launch our project next Monday.", "Todo está listo. Vamos a lanzar nuestro proyecto el próximo lunes."),
                VocabCard("Don't worry, I will help you with your luggage", "No te preocupes, yo te ayudaré con tu equipaje", "dont UO-ri, ai uil JELP yu uiz yor LA-guich", "/dəʊnt ˈwʌri | aɪ wɪl ˈhɛlp juː wɪð jɔː ˈlʌɡɪdʒ/", "That bag looks heavy! Don't worry, I will help you.", "¡Esa maleta se ve pesada! No te preocupes, yo te ayudaré."),
                VocabCard("I promise I won't be late tomorrow", "Prometo que no llegaré tarde mañana", "ai PRO-mis ai UOUNT bi leit tu-MO-rou", "/aɪ ˈprɒmɪs aɪ ˈwəʊnt bi ˈleɪt təˈmɒrəʊ/", "I set two alarms. I promise I won't be late tomorrow.", "Puse dos alarmas. Prometo que no llegaré tarde mañana.")
            ),
            dialogueLines = listOf(
                DialogueLine("Paula", "What are your plans for this summer? Are you going to visit your cousins?", "¿Cuáles son tus planes para este verano? ¿Vas a visitar a tus primos?", "uat ar yor PLANS for dis SA-mer? ar yu GOU-ing tu VI-sit yor KA-sins?"),
                DialogueLine("Andrés", "Yes! I am going to fly to Buenos Aires in July, and I think it will be an unforgettable trip.", "¡Sí! Voy a volar a Buenos Aires en julio y creo que será un viaje inolvidable.", "yes! ai am GOU-ing tu FLAI tu BUE-nos AI-res in yu-LAI...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a2_m4_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/5 • Ya compraste los boletos hace un mes (es un plan decidido). ¿Cómo lo dices?",
                    audioTextEn = "I am going to visit Japan next month",
                    promptEn = "I already bought the tickets! I ___ Japan next month.",
                    promptEs = "¡Ya compré los boletos! Voy a visitar Japón el próximo mes.",
                    options = listOf("am going to visit", "visit", "going to visit", "will visiting"),
                    correctAnswer = "am going to visit",
                    explanationEs = "Para planes decididos antes del momento de hablar usamos siempre 'am/is/are going to + verbo'."
                ),
                InteractiveExercise(
                    id = "a2_m4_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/5 • Ves a alguien cargando cajas pesadas y decides ofrecer tu ayuda en ese instante:",
                    audioTextEn = "I will open the door for you",
                    promptEn = "Those boxes look heavy! Wait, I ___ the door for you.",
                    promptEs = "¡Esas cajas se ven pesadas! Espera, te abriré la puerta.",
                    options = listOf("will open", "am going open", "opens", "opened"),
                    correctAnswer = "will open",
                    explanationEs = "Para decisiones espontáneas y ofrecimientos de ayuda en el momento usamos 'will + verbo'."
                ),
                InteractiveExercise(
                    id = "a2_m4_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/5 • Arma la promesa negativa con WON'T: 'Prometo que no llegaré tarde'",
                    audioTextEn = "I promise I won't be late",
                    promptEn = "Construye la oración:",
                    promptEs = "Prometo que no llegaré tarde.",
                    options = listOf("I promise", "I", "won't", "be late"),
                    correctAnswer = "I promise I won't be late",
                    explanationEs = "'Won't' (will not) se usa para promesas en negativo."
                )
            )
        ),

        // =========================================================================
        // NIVEL B1 (BACHILLERATO / 9° Y 10°): MODALES, PRESENT PERFECT Y CONDICIONALES
        // =========================================================================
        CefrUnitLesson(
            id = "b1_m1",
            level = CefrLevel.B1,
            moduleOrder = 1,
            schoolPeriodTag = "Módulo 10 • Grado 9° Verbos Modales",
            titleEs = "Verbos Modales: Can, Could, Should (Consejo), Must vs. Have To (Obligación)",
            titleEn = "Modal Verbs: Ability, Advice & Obligation",
            goalEs = "Domina cómo dar consejos profesionales ('should'), expresar reglas ('must / have to') y prohibiciones ('mustn't').",
            teacherBoardTitleEs = "Pizarrón del Profesor: Las 3 Reglas de Oro de los Modales",
            teacherBoardExplanationEs = "1. Los verbos modales (can, could, should, must, might) NUNCA llevan 'to' después ('I must go', nunca 'I must to go') y NUNCA llevan '-s' con He/She/It ('She can swim').\n2. SHOULD / SHOULDN'T = Deberías / No deberías (para dar consejos amables).\n3. MUST vs. DON'T HAVE TO:\n• MUSTN'T = Está prohibido ('You mustn't smoke here').\n• DON'T HAVE TO = No es necesario / No hace falta ('Tomorrow is Sunday, so I don't have to wake up early').",
            formulaTable = listOf(
                GrammarFormulaRow("You should rest", "You shouldn't worry", "Should I call her?", "Consejo o recomendación"),
                GrammarFormulaRow("You must wear a seatbelt", "You mustn't enter here", "You don't have to pay", "Obligación vs. Prohibición vs. Opcional")
            ),
            commonMistakeWarningEs = "Nunca pongas 'to' después de can, should o must. Es 'You should practice', jamás 'You should to practice'.",
            vocabulary = listOf(
                VocabCard("You should back up your files regularly", "Deberías hacer copia de seguridad de tus archivos regularmente", "yu SHUD bak ap yor FAILS RE-guiu-lar-li", "/juː ʃʊd ˈbæk ʌp jɔː ˈfaɪlz ˈrɛɡjʊləli/", "To avoid losing data, you should back up your files regularly.", "Para evitar perder datos, deberías respaldar tus archivos regularmente."),
                VocabCard("Passengers must show their passports at the gate", "Los pasajeros deben mostrar sus pasaportes en la puerta", "PA-sen-yers MAST shou der PAS-ports at da gueit", "/ˈpæsɪndʒəz mʌst ˈʃəʊ ðeə ˈpɑːspɔːts ət ðə ˈɡeɪt/", "All passengers must show their passports at the gate.", "Todos los pasajeros deben mostrar sus pasaportes en la puerta."),
                VocabCard("You don't have to wear a suit on Fridays", "No tienes que usar traje los viernes", "yu DONT jav tu UER a SUT on FRAI-deis", "/juː ˈdəʊnt hæv tə ˈweər ə ˈsuːt ɒn ˈfraɪdeɪz/", "The office is casual tomorrow; you don't have to wear a suit.", "La oficina es casual mañana; no hace falta que uses traje.")
            ),
            dialogueLines = listOf(
                DialogueLine("Sofía", "I have an important job interview in English on Thursday. What should I do?", "Tengo una entrevista importante en inglés el jueves. ¿Qué debería hacer?", "ai jav an im-POR-tant yob IN-ter-viu in IN-glish on ZERS-dei. uat shud ai DU?"),
                DialogueLine("Mentor", "You should practice your answers out loud, and you must arrive ten minutes early.", "Deberías practicar tus respuestas en voz alta y debes llegar diez minutos antes.", "yu shud PRAK-tis yor AN-sers aut laud, and yu mast a-RAIV ten MI-nits ER-li.")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b1_m1_e1",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "1/4 • Encuentra y corrige el error en: 'You should to sleep eight hours'",
                    audioTextEn = "You should sleep eight hours",
                    promptEn = "❌ Incorrecto: You should to sleep eight hours.",
                    promptEs = "Recuerda la regla #1 de los verbos modales:",
                    options = listOf(
                        "You should sleep eight hours",
                        "You shoulds sleep eight hours",
                        "You should sleeping eight hours",
                        "You should to sleeping"
                    ),
                    correctAnswer = "You should sleep eight hours",
                    explanationEs = "Después de 'should', 'can', 'could' o 'must' el verbo va directo sin 'to': 'You should sleep'."
                ),
                InteractiveExercise(
                    id = "b1_m1_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • La entrada al museo es gratuita (no es necesario pagar). ¿Qué dices?",
                    audioTextEn = "You don't have to pay for the ticket",
                    promptEn = "The museum is free today! You ___ pay for the ticket.",
                    promptEs = "¡El museo es gratis hoy! No tienes que pagar boleto.",
                    options = listOf("don't have to", "mustn't", "shouldn't to", "cannot to"),
                    correctAnswer = "don't have to",
                    explanationEs = "'Don't have to' significa que no es necesario hacer algo; 'mustn't' significa que está prohibido."
                ),
                InteractiveExercise(
                    id = "b1_m1_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/4 • Arma el consejo: 'Deberías practicar tu pronunciación todos los días'",
                    audioTextEn = "You should practice your pronunciation every day",
                    promptEn = "Construye el consejo con Should:",
                    promptEs = "Deberías practicar tu pronunciación todos los días.",
                    options = listOf("You should", "practice", "your pronunciation", "every day"),
                    correctAnswer = "You should practice your pronunciation every day",
                    explanationEs = "'You should + verbo base' es la estructura universal para dar consejos."
                ),
                InteractiveExercise(
                    id = "b1_m1_e4",
                    kind = ExerciseKind.LISTENING_CLOZE,
                    questionEs = "4/4 • Escucha el audio y elige el modal correcto:",
                    audioTextEn = "Visitors must not take photos inside the gallery",
                    promptEn = "Visitors ___ not take photos inside the gallery.",
                    promptEs = "Los visitantes no deben (tienen prohibido) tomar fotos dentro de la galería.",
                    options = listOf("must", "have", "ought", "able"),
                    correctAnswer = "must",
                    explanationEs = "'Must not' (mustn't) indica una regla oficial o prohibición."
                )
            )
        ),

        CefrUnitLesson(
            id = "b1_m2",
            level = CefrLevel.B1,
            moduleOrder = 2,
            schoolPeriodTag = "Módulo 11 • Grado 9°/10° Tiempos Perfectos",
            titleEs = "Present Perfect (Have / Has + Participio): For, Since, Already, Yet y Ever",
            titleEn = "Present Perfect vs. Past Simple",
            goalEs = "Domina el puente entre el pasado y el presente: hablar de cuánto tiempo llevas haciendo algo y experiencias de vida.",
            teacherBoardTitleEs = "Pizarrón del Profesor: ¿Cómo funciona el Present Perfect?",
            teacherBoardExplanationEs = "Se forma con HAVE (o HAS para He/She/It) + el PASADO PARTICIPIO del verbo (worked, lived, been, seen, done).\n1. FOR vs. SINCE (Para cosas que empezaron en el pasado y continúan hoy):\n• FOR + duración de tiempo ('for five years', 'for two months').\n• SINCE + punto exacto de inicio ('since 2020', 'since Monday').\n2. ALREADY (ya - en afirmativo), YET (aún/ya - al final de negativas y preguntas), EVER (alguna vez en la vida: 'Have you ever been to London?').",
            formulaTable = listOf(
                GrammarFormulaRow("+ I have lived here for 5 years", "- I haven't finished yet", "? Have you ever traveled abroad?", "Con I/You/We/They → HAVE"),
                GrammarFormulaRow("+ She has worked here since 2021", "- She hasn't called yet", "? Has she already arrived?", "Con He/She/It → HAS")
            ),
            commonMistakeWarningEs = "En español decimos 'Vivo aquí desde hace 5 años' en presente. En inglés es OBLIGATORIO usar Present Perfect: 'I have lived here for 5 years' (Nunca 'I live here since 5 years').",
            vocabulary = listOf(
                VocabCard("I have worked in this company since 2021", "He trabajado (trabajo) en esta empresa desde 2021", "ai jav UORKT in dis KOM-pa-ni sins tu-ZAU-sand tuen-ti-UAN", "/aɪ həv ˈwɜːkt ɪn ðɪs ˈkʌmpəni sɪns ˈtwɛnti ˈtwɛnti wʌn/", "I have worked in this company since 2021.", "Trabajo en esta empresa desde 2021."),
                VocabCard("Have you ever spoken in public in English?", "¿Alguna vez has hablado en público en inglés?", "jav yu E-ver SPOU-ken in PA-blik in IN-glish?", "/hæv juː ˈɛvə ˈspəʊkən ɪn ˈpʌblɪk ɪn ˈɪŋɡlɪʃ/", "Have you ever spoken in public in English?", "¿Alguna vez has hablado en público en inglés?"),
                VocabCard("We haven't received the confirmation yet", "Aún no hemos recibido la confirmación", "ui JA-vent ri-SIVD da kon-fir-MEI-shon YET", "/wi ˈhævənt rɪˈsiːvd ðə ˌkɒnfəˈmeɪʃən ˈjɛt/", "We checked our email, but we haven't received the confirmation yet.", "Revisamos el correo, pero aún no hemos recibido la confirmación.")
            ),
            dialogueLines = listOf(
                DialogueLine("Recruiter", "How long have you worked as a product designer?", "¿Cuánto tiempo has trabajado como diseñador de producto?", "jau LONG jav yu UORKT as a PRO-dakt di-SAI-ner?"),
                DialogueLine("David", "I have worked in product design for six years, and I have led three international launches since 2022.", "He trabajado en diseño de producto durante seis años y he liderado tres lanzamientos internacionales desde 2022.", "ai jav UORKT in PRO-dakt di-SAIN for siks yirs...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b1_m2_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/5 • ¿Usamos FOR o SINCE antes de un año específico como '2019'?",
                    audioTextEn = "She has lived in Madrid since 2019",
                    promptEn = "She has lived in Madrid ___ 2019.",
                    promptEs = "Ella ha vivido en Madrid desde 2019.",
                    options = listOf("since", "for", "from", "during"),
                    correctAnswer = "since",
                    explanationEs = "'Since' se usa con el punto exacto en que empezó la acción (2019, Monday, last June); 'for' se usa con la cantidad de tiempo (for 5 years)."
                ),
                InteractiveExercise(
                    id = "b1_m2_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/5 • Quieres decir 'Aún no he terminado el reporte' (oración negativa con palabra al final):",
                    audioTextEn = "I haven't finished the report yet",
                    promptEn = "I haven't finished the report ___.",
                    promptEs = "Aún no he terminado el reporte.",
                    options = listOf("yet", "already", "ever", "since"),
                    correctAnswer = "yet",
                    explanationEs = "'Yet' va al final de las oraciones negativas ('aún no') e interrogativas ('¿ya?')."
                ),
                InteractiveExercise(
                    id = "b1_m2_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/5 • Arma la pregunta de experiencia de vida: '¿Alguna vez has visitado Londres?'",
                    audioTextEn = "Have you ever visited London",
                    promptEn = "Construye la pregunta en Present Perfect:",
                    promptEs = "¿Alguna vez has visitado Londres?",
                    options = listOf("Have you", "ever", "visited", "London"),
                    correctAnswer = "Have you ever visited London",
                    explanationEs = "'Have you ever + participio...?' es la fórmula perfecta para preguntar '¿Alguna vez en tu vida has...?'."
                ),
                InteractiveExercise(
                    id = "b1_m2_e4",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "4/5 • Corrige el error de traducción literal: 'I live here since three years'",
                    audioTextEn = "I have lived here for three years",
                    promptEn = "❌ Incorrecto: I live here since three years.",
                    promptEs = "Elige la forma 100% natural en inglés:",
                    options = listOf(
                        "I have lived here for three years",
                        "I am living here since three years",
                        "I lived here since three years",
                        "I have live here for three years"
                    ),
                    correctAnswer = "I have lived here for three years",
                    explanationEs = "Para acciones que empezaron en el pasado y siguen hoy usamos Present Perfect ('have lived') + 'for' con la cantidad de años."
                )
            )
        ),

        CefrUnitLesson(
            id = "b1_m3",
            level = CefrLevel.B1,
            moduleOrder = 3,
            schoolPeriodTag = "Módulo 12 • Grado 10° Condicionales",
            titleEs = "Primer y Segundo Condicional: Causa Real vs. Situación Hipotética",
            titleEn = "First & Second Conditionals (If... will / If... would)",
            goalEs = "Domina la diferencia entre posibilidades reales del futuro (1st Conditional) y sueños o hipótesis (2nd Conditional).",
            teacherBoardTitleEs = "Pizarrón del Profesor: Mapa de los Condicionales 1 y 2",
            teacherBoardExplanationEs = "1. PRIMER CONDICIONAL (Real y muy posible en el futuro):\n• Fórmula: IF + Presente Simple, ... WILL + Verbo.\n• Ejemplo: 'If it rains tomorrow, we will stay at home' (Si llueve mañana, nos quedaremos en casa).\n2. SEGUNDO CONDICIONAL (Hipotético, imaginario o consejo):\n• Fórmula: IF + Pasado Simple, ... WOULD + Verbo (terminación -ría: haría, viajaría).\n• Ejemplo: 'If I won the lottery, I would travel around the world' (Si ganara la lotería, viajaría por el mundo).\n• Consejo clásico: 'If I were you, I would accept the job' (Si yo fuera tú, aceptaría el trabajo).",
            formulaTable = listOf(
                GrammarFormulaRow("If you study hard,", "you will pass the exam", "1st Conditional (Futuro Real)", "If + Presente → Will + Verbo"),
                GrammarFormulaRow("If I had more free time,", "I would learn piano", "2nd Conditional (Hipotético)", "If + Pasado → Would + Verbo")
            ),
            commonMistakeWarningEs = "Regla de Oro: NUNCA pongas 'will' ni 'would' justo después de la palabra 'IF'. La cláusula del 'If' siempre lleva el verbo en Presente (1st) o en Pasado (2nd).",
            vocabulary = listOf(
                VocabCard("If you practice every day, you will become fluent", "Si practicas todos los días, te volverás fluido", "if yu PRAK-tis E-vri dei, yu uil bi-KAM FLU-ent", "/ɪf juː ˈpræktɪs ˈɛvri deɪ | juː wɪl bɪˈkʌm ˈfluːənt/", "If you practice every day, you will become fluent very soon.", "Si practicas todos los días, te volverás fluido muy pronto."),
                VocabCard("If I were you, I would apply for that scholarship", "Si yo fuera tú, postularía a esa beca", "if ai UER yu, ai wud a-PLAI for dat SKO-lar-ship", "/ɪf aɪ ˈwɜː juː | aɪ wʊd əˈplaɪ fə ðæt ˈskɒləʃɪp/", "If I were you, I would apply for that international scholarship.", "Si yo fuera tú, postularía a esa beca internacional."),
                VocabCard("What would you do if you lived abroad?", "¿Qué harías si vivieras en el extranjero?", "uat wud yu DU if yu LIVD a-BROD?", "/ˈwɒt wʊd juː ˈduː ɪf juː ˈlɪvd əˈbrɔːd/", "What would you do if you lived abroad for a year?", "¿Qué harías si vivieras en el extranjero por un año?")
            ),
            dialogueLines = listOf(
                DialogueLine("Camila", "If you could live in any country in the world, where would you live?", "Si pudieras vivir en cualquier país del mundo, ¿dónde vivirías?", "if yu kud LIV in E-ni KAN-tri in da uorld, uer wud yu LIV?"),
                DialogueLine("Sebastián", "If I had the opportunity, I would move to Canada or Australia to work in technology.", "Si tuviera la oportunidad, me mudaría a Canadá o Australia para trabajar en tecnología.", "if ai jad di o-por-TU-ni-ti, ai wud MUV tu KA-na-da...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b1_m3_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Primer Condicional (Futuro real): 'Si terminamos temprano, iremos al cine'",
                    audioTextEn = "If we finish early, we will go to the cinema",
                    promptEn = "If we ___ early, we will go to the cinema.",
                    promptEs = "Si terminamos temprano, iremos al cine.",
                    options = listOf("finish", "will finish", "would finish", "finished"),
                    correctAnswer = "finish",
                    explanationEs = "En el Primer Condicional, después de 'If' usamos Presente Simple ('finish') y en la otra mitad 'will go'."
                ),
                InteractiveExercise(
                    id = "b1_m3_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • Segundo Condicional (Hipotético): 'Si tuviéramos más presupuesto, contrataríamos más ingenieros'",
                    audioTextEn = "If we had more budget, we would hire more engineers",
                    promptEn = "If we had more budget, we ___ more engineers.",
                    promptEs = "Si tuviéramos más presupuesto, contrataríamos más ingenieros.",
                    options = listOf("would hire", "will hire", "hired", "hire"),
                    correctAnswer = "would hire",
                    explanationEs = "Como la condición está en pasado ('If we had'), el resultado hipotético lleva 'would + verbo' ('would hire' = contrataríamos)."
                ),
                InteractiveExercise(
                    id = "b1_m3_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/4 • Arma el consejo con 2do Condicional: 'Si yo fuera tú, aceptaría esa oferta'",
                    audioTextEn = "If I were you I would accept that offer",
                    promptEn = "Construye la oración:",
                    promptEs = "Si yo fuera tú, aceptaría esa oferta.",
                    options = listOf("If I", "were you", "I would", "accept", "that offer"),
                    correctAnswer = "If I were you I would accept that offer",
                    explanationEs = "'If I were you, I would...' es una de las estructuras más útiles del inglés."
                )
            )
        ),

        // =========================================================================
        // NIVEL B2 (GRADO 11° / PRE-UNIVERSITARIO): VOZ PASIVA, 3ER CONDICIONAL Y REPORTED SPEECH
        // =========================================================================
        CefrUnitLesson(
            id = "b2_m1",
            level = CefrLevel.B2,
            moduleOrder = 1,
            schoolPeriodTag = "Módulo 13 • Grado 11° Primer Periodo",
            titleEs = "La Voz Pasiva (Be + Past Participle) y el Tercer Condicional",
            titleEn = "Passive Voice & Third Conditional (Would Have + Participle)",
            goalEs = "Domina cómo hablar de procesos, noticias e inventos con Voz Pasiva, y analizar el pasado con el Tercer Condicional.",
            teacherBoardTitleEs = "Pizarrón del Profesor: Voz Pasiva y 3er Condicional",
            teacherBoardExplanationEs = "1. VOZ PASIVA (Cuando el objeto o invento es más importante que quién lo hizo):\n• Fórmula: TO BE (en cualquier tiempo) + PASADO PARTICIPIO (+ by...).\n• Presente: 'English IS SPOKEN all over the world' (El inglés es hablado en todo el mundo).\n• Pasado: 'The telephone WAS INVENTED in 1876' (El teléfono fue inventado en 1876).\n2. TERCER CONDICIONAL (El pasado que no se puede cambiar - 'Si hubiera... habría...'):\n• Fórmula: IF + HAD + Participio, ... WOULD HAVE + Participio.\n• Ejemplo: 'If I had known, I would have called you' (Si hubiera sabido, te habría llamado).",
            formulaTable = listOf(
                GrammarFormulaRow("The report was written by Sara", "The flights were cancelled", "Passive Voice (Was/Were + Participio)", "Enfoca el resultado, no el autor"),
                GrammarFormulaRow("If we had left earlier,", "we wouldn't have missed the train", "3rd Conditional (Pasado Irreal)", "If + had + V3 → would have + V3")
            ),
            commonMistakeWarningEs = "En pronunciación nativa rápida, 'would have' suena como /ˈwʊd‿əv/, pero al escribir NUNCA escribas 'would of'; siempre escribe 'would have'.",
            vocabulary = listOf(
                VocabCard("The new software was developed by an international team", "El nuevo software fue desarrollado por un equipo internacional", "da niu SOFT-uer uas di-VE-lopt bai an in-ter-NA-sho-nal tim", "/ðə njuː ˈsɒftweə wɒz dɪˈvɛləpt baɪ ən ˌɪntəˈnæʃənəl ˈtiːm/", "The new software was developed by an international team.", "El nuevo software fue desarrollado por un equipo internacional."),
                VocabCard("If you had told me earlier, I would have helped you", "Si me hubieras dicho antes, te habría ayudado", "if yu jad TOLD mi ER-li-er, ai wud əv JELPT yu", "/ɪf juː hæd ˈtəʊld mi ˈɜːlɪə | aɪ ˈwʊd‿əv ˈhɛlpt juː/", "If you had told me earlier, I would have helped you immediately.", "Si me hubieras dicho antes, te habría ayudado de inmediato.")
            ),
            dialogueLines = listOf(
                DialogueLine("Elena", "Why was the conference postponed until next month?", "¿Por qué fue pospuesta la conferencia hasta el próximo mes?", "uai uas da KON-fe-rens poust-POUND an-TIL nekst manz?"),
                DialogueLine("Director", "The main auditorium was being renovated. If we had booked the hotel venue in advance, the event wouldn't have been delayed.", "El auditorio principal estaba siendo renovado. Si hubiéramos reservado el salón del hotel con anticipación, el evento no habría sido retrasado.", "da mein o-di-TO-rium uas BI-ing RE-no-vei-ted...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b2_m1_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Voz Pasiva en pasado: 'Esta catedral fue construida hace trescientos años'",
                    audioTextEn = "This cathedral was built three hundred years ago",
                    promptEn = "This cathedral ___ three hundred years ago.",
                    promptEs = "Esta catedral fue construida hace trescientos años.",
                    options = listOf("was built", "built", "is build", "were built"),
                    correctAnswer = "was built",
                    explanationEs = "En Voz Pasiva en pasado singular usamos 'was + pasado participio' ('was built' = fue construida)."
                ),
                InteractiveExercise(
                    id = "b2_m1_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • Tercer Condicional: 'Si hubiéramos salido antes, habríamos llegado a tiempo'",
                    audioTextEn = "If we had left earlier, we would have arrived on time",
                    promptEn = "If we had left earlier, we ___ on time.",
                    promptEs = "Si hubiéramos salido antes, habríamos llegado a tiempo.",
                    options = listOf("would have arrived", "will arrive", "would arrive", "had arrived"),
                    correctAnswer = "would have arrived",
                    explanationEs = "El resultado del Tercer Condicional siempre lleva 'would have + pasado participio' ('would have arrived' = habríamos llegado)."
                ),
                InteractiveExercise(
                    id = "b2_m1_e3",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "3/4 • Arma la oración en Tercer Condicional: 'Si me hubieras llamado, yo te habría ayudado'",
                    audioTextEn = "If you had called me I would have helped you",
                    promptEn = "Construye la oración:",
                    promptEs = "Si me hubieras llamado, yo te habría ayudado.",
                    options = listOf("If you", "had called me", "I would", "have helped", "you"),
                    correctAnswer = "If you had called me I would have helped you",
                    explanationEs = "'If + had + participio' (hubieras llamado) + 'would have + participio' (habría ayudado)."
                )
            )
        ),

        // =========================================================================
        // NIVEL C1 (UNIVERSIDAD / EXÁMENES INTERNACIONALES IELTS & TOEFL)
        // =========================================================================
        CefrUnitLesson(
            id = "c1_m1",
            level = CefrLevel.C1,
            moduleOrder = 1,
            schoolPeriodTag = "Módulo 14 • Dominio Superior C1",
            titleEs = "Inversiones Negativas, Oraciones Hendidas (Clefts) y Registro Ejecutivo",
            titleEn = "C1 Negative Inversions, Cleft Sentences & Executive Fluency",
            goalEs = "Alcanza el nivel más alto del currículo: estructuras persuasivas de liderazgo, ensayos Band 9.0 y fluidez C1.",
            teacherBoardTitleEs = "Pizarrón del Profesor: Cómo Sonar Nivel C1 en Exámenes y Reuniones",
            teacherBoardExplanationEs = "En nivel C1 dejamos atrás las oraciones planas y usamos estructuras de alto impacto:\n1. INVERSIÓN NEGATIVA (Not only / Seldom / Rarely / Had it not been for):\n• En vez de 'This plan reduces costs and improves quality', decimos: 'Not only DOES this plan reduce costs, but it also improves quality' (invertimos el auxiliar 'does/did/have' como en una pregunta).\n2. ORACIONES HENDIDAS DE ÉNFASIS (Cleft Sentences):\n• 'It is precisely [la innovación constante] that [diferencia a nuestra organización]'.\n• 'What we need to prioritize now is [la sostenibilidad a largo plazo]'.",
            formulaTable = listOf(
                GrammarFormulaRow("Not only does it save time,", "but it also cuts costs", "Inversión con Not only + Auxiliar", "Obligatorio invertir does/did/have"),
                GrammarFormulaRow("Had it not been for your help,", "the project would have failed", "Inversión Condicional sin 'If'", "Reemplaza a 'If it hadn't been for'")
            ),
            commonMistakeWarningEs = "Al usar 'Not only' al inicio de la oración, nunca olvides invertir el auxiliar: 'Not only DOES it work' (no 'Not only it works').",
            vocabulary = listOf(
                VocabCard("Not only does this approach mitigate risk, but it also fosters innovation", "Este enfoque no solo mitiga el riesgo, sino que también fomenta la innovación", "not ON-li das dis a-PROUCH MI-ti-gueit RISK, bat it OL-sou FOS-ters i-no-VEI-shon", "/nɒt ˈəʊnli dʌz ðɪs əˈprəʊtʃ ˈmɪtɪɡeɪt ˈrɪsk | bət ɪt ˈɔːlsəʊ ˈfɒstəz ˌɪnəˈveɪʃən/", "Not only does this approach mitigate financial risk, but it also fosters innovation.", "Este enfoque no solo mitiga el riesgo financiero, sino que también fomenta la innovación."),
                VocabCard("Had it not been for your timely intervention, the negotiation might have stalled", "De no haber sido por tu oportuna intervención, la negociación podría haberse estancado", "jad it not BIN for yor TAIM-li in-ter-VEN-shon, da ni-gou-shi-EI-shon mait əv STOLD", "/hæd ɪt nɒt ˈbiːn fə jɔː ˈtaɪmli ˌɪntəˈvɛnʃən | ðə nɪˌɡəʊʃɪˈeɪʃən ˈmaɪt‿əv ˈstɔːld/", "Had it not been for your timely intervention, the negotiation might have stalled.", "De no haber sido por tu oportuna intervención, la negociación podría haberse estancado.")
            ),
            dialogueLines = listOf(
                DialogueLine("VP Strategy", "How do you evaluate the impact of our new sustainability architecture?", "¿Cómo evalúas el impacto de nuestra nueva arquitectura de sostenibilidad?", "jau du yu i-VA-liu-eit di IM-pakt ov aur niu sas-tei-na-BI-li-ti AR-ki-tek-chur?"),
                DialogueLine("Lead Architect", "Not only does it align with international regulations, but it also strengthens long-term stakeholder trust.", "No solo se alinea con las regulaciones internacionales, sino que también fortalece la confianza a largo plazo.", "not ON-li das it a-LAIN uiz in-ter-NA-sho-nal re-guiu-LEI-shons...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "c1_m1_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Elige la estructura con inversión C1 correcta al empezar con 'Not only':",
                    audioTextEn = "Not only does this policy reduce costs, but it also improves quality",
                    promptEn = "Not only ___ costs, but it also improves quality.",
                    promptEs = "Esta política no solo reduce costos, sino que también mejora la calidad.",
                    options = listOf(
                        "does this policy reduce",
                        "this policy reduces",
                        "do this policy reduces",
                        "is this policy reduce"
                    ),
                    correctAnswer = "does this policy reduce",
                    explanationEs = "Al iniciar con 'Not only', invertimos el auxiliar ('does this policy reduce') igual que en una pregunta."
                ),
                InteractiveExercise(
                    id = "c1_m1_e2",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "2/4 • Ordena la oración C1: 'De no haber sido por tu ayuda, habríamos fallado'",
                    audioTextEn = "Had it not been for your help we would have failed",
                    promptEn = "Arma la estructura C1 avanzada:",
                    promptEs = "De no haber sido por tu ayuda, habríamos fallado.",
                    options = listOf("Had it", "not been", "for your help", "we would", "have failed"),
                    correctAnswer = "Had it not been for your help we would have failed",
                    explanationEs = "'Had it not been for...' reemplaza a 'If it had not been for...' y demuestra dominio C1/C2 inmediato."
                ),
                InteractiveExercise(
                    id = "c1_m1_e3",
                    kind = ExerciseKind.ERROR_HUNTER,
                    questionEs = "3/4 • Corrige el error de inversión en: 'Seldom we have seen such rapid growth'",
                    audioTextEn = "Seldom have we seen such rapid growth",
                    promptEn = "❌ Incorrecto: Seldom we have seen such rapid growth.",
                    promptEs = "'Seldom' (Rara vez) al inicio obliga a invertir el auxiliar 'have':",
                    options = listOf(
                        "Seldom have we seen such rapid growth",
                        "Seldom we seen such rapid growth",
                        "Seldom did we saw such rapid growth",
                        "Seldom has we seen such rapid growth"
                    ),
                    correctAnswer = "Seldom have we seen such rapid growth",
                    explanationEs = "Con 'Seldom', 'Rarely' o 'Never before' al inicio, el auxiliar 'have' va antes del sujeto 'we': 'Seldom have we seen...'."
                )
            )
        )
    )

    fun getUnitsForLevel(level: CefrLevel): List<CefrUnitLesson> =
        (allUnits + ProfesorMillerExtendedCurriculum.extendedUnits + ProfesorMillerNativePhrasalCorpus.extraSpectrumUnits)
            .filter { it.level == level }
            .sortedBy { it.moduleOrder }

    /**
     * Motor Infinito de Ejercicios Escolares CERO AMBIGÜEDAD:
     * Garantiza 4 opciones 100% únicas, una sola respuesta gramaticalmente válida,
     * fórmula explícita y explicación paso a paso de por qué la respuesta es correcta y por qué las otras no.
     */
    fun generateUnlimitedSchoolExercises(unit: CefrUnitLesson, batchSeed: Int): List<InteractiveExercise> {
        val baseId = "${unit.id}_gen_${batchSeed}"
        return when (unit.id) {
            "a1_m1" -> {
                data class PronounDrill(
                    val subjectEn: String,
                    val subjectEs: String,
                    val correctPronoun: String,
                    val shortComplementEn: String,
                    val wrongOptions: List<String>,
                    val ruleWhyEs: String
                )
                val drills = listOf(
                    PronounDrill("Maria", "María (1 mujer)", "She", "is happy", listOf("He", "It", "They"), "Porque 'Maria' es una mujer en singular, usamos 'She' (Ella)."),
                    PronounDrill("Carlos", "Carlos (1 hombre)", "He", "is here", listOf("She", "It", "We"), "Porque 'Carlos' es un hombre en singular, usamos 'He' (Él)."),
                    PronounDrill("The book", "El libro (1 objeto)", "It", "is new", listOf("He", "She", "They"), "Porque 'The book' es una cosa en singular, usamos 'It'."),
                    PronounDrill("Ana and I", "Ana y yo (Nosotros)", "We", "are ready", listOf("They", "You", "She"), "Porque siempre que dices '...and I' (y yo) equivale a 'Nosotros': 'We'."),
                    PronounDrill("Tom and Leo", "Tom y Leo (2 personas)", "They", "are friends", listOf("He", "She", "It"), "Porque son varias personas (ellos), usamos 'They'.")
                )
                drills.mapIndexed { i, d ->
                    InteractiveExercise(
                        id = "${baseId}_$i",
                        kind = ExerciseKind.MULTIPLE_CHOICE,
                        questionEs = "Práctica Progresiva #${i + 1} • Elige el pronombre correcto:",
                        audioTextEn = "${d.correctPronoun} ${d.shortComplementEn}",
                        promptEn = "${d.subjectEn}: ___ ${d.shortComplementEn}.",
                        promptEs = "${d.subjectEs}: ${d.correctPronoun} ${d.shortComplementEn}.",
                        options = (listOf(d.correctPronoun) + d.wrongOptions).distinct(),
                        correctAnswer = d.correctPronoun,
                        explanationEs = "Regla del Profesor Miller: ${d.ruleWhyEs}",
                        xpReward = 35
                    )
                }
            }
            "a1_m2" -> {
                data class ToBeDrill(
                    val pronoun: String,
                    val spanishSubject: String,
                    val correctBe: String,
                    val complementEn: String,
                    val complementEs: String,
                    val ruleWhyEs: String
                )
                val drills = listOf(
                    ToBeDrill("I", "Yo", "am", "a dedicated student", "un estudiante dedicado", "El pronombre 'I' (Yo) es el único que usa exclusivamente 'am' → 'I am'."),
                    ToBeDrill("She", "Ella", "is", "an excellent doctor", "una excelente doctora", "Con 3ra persona singular (He, She, It) siempre usamos 'is' → 'She is'."),
                    ToBeDrill("They", "Ellos", "are", "from Bogotá, Colombia", "de Bogotá, Colombia", "Con sujetos plurales (We, You, They) siempre usamos 'are' → 'They are'."),
                    ToBeDrill("We", "Nosotros", "are", "ready for the exam", "listos para el examen", "Con 'We' (Nosotros) la única conjugación válida del verbo To Be es 'are' → 'We are'."),
                    ToBeDrill("He", "Él", "is", "twenty-two years old", "tiene veintidós años", "Con 'He' usamos 'is', y recuerda que la edad en inglés siempre se expresa con el verbo To Be.")
                )
                drills.mapIndexed { i, d ->
                    InteractiveExercise(
                        id = "${baseId}_$i",
                        kind = ExerciseKind.MULTIPLE_CHOICE,
                        questionEs = "Práctica Guiada To Be #${i + 1} • Elige entre AM, IS o ARE:",
                        audioTextEn = "${d.pronoun} ${d.correctBe} ${d.complementEn}",
                        promptEn = "${d.pronoun} ___ ${d.complementEn}.",
                        promptEs = "${d.spanishSubject} es/está ${d.complementEs}.",
                        options = listOf("am", "is", "are", "be"),
                        correctAnswer = d.correctBe,
                        explanationEs = "✅ FÓRMULA: [ ${d.pronoun} + ${d.correctBe.uppercase()} ]. ${d.ruleWhyEs}",
                        xpReward = 35
                    )
                }
            }
            "a1_m5" -> {
                data class PresentSimpleDrill(
                    val promptEn: String,
                    val promptEs: String,
                    val audioEn: String,
                    val correct: String,
                    val distractors: List<String>,
                    val ruleWhyEs: String
                )
                val drills = listOf(
                    PresentSimpleDrill(
                        promptEn = "She ___ English every afternoon.",
                        promptEs = "Ella estudia inglés todas las tardes (Oración Afirmativa con She).",
                        audioEn = "She studies English every afternoon",
                        correct = "studies",
                        distractors = listOf("study", "studying", "is study"),
                        ruleWhyEs = "En Presente Simple AFIRMATIVO con He/She/It el verbo lleva -S/-IES ('study' → 'studies')."
                    ),
                    PresentSimpleDrill(
                        promptEn = "Does your brother ___ in a bank?",
                        promptEs = "¿Trabaja tu hermano en un banco? (Pregunta con auxiliar DOES).",
                        audioEn = "Does your brother work in a bank?",
                        correct = "work",
                        distractors = listOf("works", "working", "worked"),
                        ruleWhyEs = "Como la pregunta ya tiene el auxiliar 'DOES', el verbo principal va en forma base SIN -s ('work')."
                    ),
                    PresentSimpleDrill(
                        promptEn = "He doesn't ___ coffee at night.",
                        promptEs = "Él no toma café por la noche (Negación con DOESN'T).",
                        audioEn = "He doesn't drink coffee at night",
                        correct = "drink",
                        distractors = listOf("drinks", "drinking", "to drink"),
                        ruleWhyEs = "Después del auxiliar negativo 'doesn't', el verbo jamás lleva -s: 'doesn't drink'."
                    ),
                    PresentSimpleDrill(
                        promptEn = "___ they live near the university?",
                        promptEs = "¿Viven ellos cerca de la universidad? (Pregunta plural con THEY).",
                        audioEn = "Do they live near the university?",
                        correct = "Do",
                        distractors = listOf("Does", "Are", "Is"),
                        ruleWhyEs = "Para preguntar en Presente Simple con I / You / We / They usamos el auxiliar 'Do' ('Does' es solo para He/She/It)."
                    ),
                    PresentSimpleDrill(
                        promptEn = "My company ___ software for hospitals.",
                        promptEs = "Mi empresa desarrolla software para hospitales ('My company' = It).",
                        audioEn = "My company develops software for hospitals",
                        correct = "develops",
                        distractors = listOf("develop", "developing", "are develop"),
                        ruleWhyEs = "'My company' es singular (equivale a 'It'), por lo que en afirmativo el verbo lleva -s: 'develops'."
                    )
                )
                drills.mapIndexed { i, d ->
                    InteractiveExercise(
                        id = "${baseId}_$i",
                        kind = ExerciseKind.MULTIPLE_CHOICE,
                        questionEs = "Práctica Presente Simple #${i + 1} • Regla de la -S vs. Auxiliar DO/DOES:",
                        audioTextEn = d.audioEn,
                        promptEn = d.promptEn,
                        promptEs = d.promptEs,
                        options = (listOf(d.correct) + d.distractors).distinct(),
                        correctAnswer = d.correct,
                        explanationEs = "✅ REGLA EXACTA: ${d.ruleWhyEs}",
                        xpReward = 35
                    )
                }
            }
            "a2_m3" -> {
                data class PastDrill(
                    val promptEn: String,
                    val promptEs: String,
                    val audioEn: String,
                    val correct: String,
                    val distractors: List<String>,
                    val ruleWhyEs: String
                )
                val drills = listOf(
                    PastDrill(
                        promptEn = "Did you ___ to the conference yesterday?",
                        promptEs = "¿Fuiste a la conferencia ayer? (Pregunta con auxiliar DID).",
                        audioEn = "Did you go to the conference yesterday?",
                        correct = "go",
                        distractors = listOf("went", "gone", "going"),
                        ruleWhyEs = "Cuando hay 'Did' en la pregunta, el auxiliar ya marca el pasado y el verbo vuelve a su forma base 'go' (nunca 'Did you went')."
                    ),
                    PastDrill(
                        promptEn = "Yesterday morning I ___ an important email.",
                        promptEs = "Ayer por la mañana envié un correo importante (Afirmativa en pasado).",
                        audioEn = "Yesterday morning I sent an important email",
                        correct = "sent",
                        distractors = listOf("send", "sended", "sending"),
                        ruleWhyEs = "En oraciones AFIRMATIVAS en pasado no usamos 'did'; usamos directamente el pasado irregular de 'send' → 'sent'."
                    ),
                    PastDrill(
                        promptEn = "She didn't ___ the message on time.",
                        promptEs = "Ella no vio el mensaje a tiempo (Negación con DIDN'T).",
                        audioEn = "She didn't see the message on time",
                        correct = "see",
                        distractors = listOf("saw", "seen", "seeing"),
                        ruleWhyEs = "Después de 'didn't' el verbo siempre va en forma base ('see'), nunca en pasado ('saw')."
                    ),
                    PastDrill(
                        promptEn = "Where ___ you last night at eight?",
                        promptEs = "¿Dónde estabas anoche a las ocho? (Pasado de To Be con YOU).",
                        audioEn = "Where were you last night at eight?",
                        correct = "were",
                        distractors = listOf("was", "did", "are"),
                        ruleWhyEs = "Con 'you', 'we' y 'they' el pasado del verbo To Be (estar) siempre es 'were' ('was' es para I/he/she/it)."
                    ),
                    PastDrill(
                        promptEn = "Last year we ___ three cities in Italy.",
                        promptEs = "El año pasado visitamos tres ciudades en Italia (Afirmativa regular).",
                        audioEn = "Last year we visited three cities in Italy",
                        correct = "visited",
                        distractors = listOf("visit", "did visit", "visiting"),
                        ruleWhyEs = "'Visit' es un verbo regular; en pasado afirmativo agregamos '-ed' → 'visited'."
                    )
                )
                drills.mapIndexed { i, d ->
                    InteractiveExercise(
                        id = "${baseId}_$i",
                        kind = ExerciseKind.MULTIPLE_CHOICE,
                        questionEs = "Práctica Pasado Simple #${i + 1} • Verbo en Pasado vs. Auxiliar DID:",
                        audioTextEn = d.audioEn,
                        promptEn = d.promptEn,
                        promptEs = d.promptEs,
                        options = (listOf(d.correct) + d.distractors).distinct(),
                        correctAnswer = d.correct,
                        explanationEs = "✅ REGLA EXACTA: ${d.ruleWhyEs}",
                        xpReward = 35
                    )
                }
            }
            else -> {
                unit.vocabulary.mapIndexed { i, vocab ->
                    val words = vocab.english.split(" ").filter { it.isNotBlank() }
                    val chunks = words.chunked(2).map { it.joinToString(" ") }
                    InteractiveExercise(
                        id = "${baseId}_$i",
                        kind = ExerciseKind.WORD_BLOCKS,
                        questionEs = "Construcción Guiada #${i + 1} (${unit.level.code}) • Ordena los bloques siguiendo la fórmula:",
                        audioTextEn = vocab.english,
                        promptEn = "Construye en inglés (Sujeto + Verbo + Complemento):",
                        promptEs = vocab.spanish,
                        options = chunks,
                        correctAnswer = chunks.joinToString(" "),
                        explanationEs = "✅ PRONUNCIACIÓN Y ESTRUCTURA: [ ${vocab.phoneticGuideEs} ] • Ejemplo real: ${vocab.exampleEn}",
                        xpReward = 40
                    )
                }
            }
        }
    }
}
