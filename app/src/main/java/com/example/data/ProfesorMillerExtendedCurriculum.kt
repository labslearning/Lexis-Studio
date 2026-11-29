package com.example.data

/**
 * Currículo Extendido y Enciclopedia Teórica del Profesor Miller (Grados 1° a 11° • MCER A1 a C1 + Exámenes de Estado).
 * Diseñado con Ingeniería Educativa Avanzada, Neuro-Educación adaptada por edad,
 * Semiótica Gramatical (Palabras Ancla de Examen), Semántica Contrastiva y Cero Ambigüedad.
 */
data class GradePedagogyProfile(
    val level: CefrLevel,
    val gradesTitleEs: String,
    val ageRangeEs: String,
    val pedagogyNameEs: String,
    val neuroScienceBasisEs: String,
    val stateExamFocusEs: String,
    val profesorMillerTipEs: String
)

data class ModuleSyllabusDescriptor(
    val globalModuleNumber: Int,
    val gradeBandEs: String,
    val topicsCoveredEs: List<String>,
    val semioticExamTriggersEs: String,
    val semanticCoreMeaningEs: String,
    val spanishVsEnglishContrastEs: String
)

object ProfesorMillerExtendedCurriculum {

    val pedagogyProfiles: Map<CefrLevel, GradePedagogyProfile> = mapOf(
        CefrLevel.A1 to GradePedagogyProfile(
            level = CefrLevel.A1,
            gradesTitleEs = "Grados 1°, 2° y 3° de Primaria",
            ageRangeEs = "6 a 9 años (y Principiantes Desde Cero)",
            pedagogyNameEs = "Neuro-Pedagogía Sensorial-Asociativa y Anclaje Fonético",
            neuroScienceBasisEs = "Memoria episódica visual-auditiva + Total Physical Response (TPR). Elimina la traducción abstracta asociando sujeto, sonido y acción concreta.",
            stateExamFocusEs = "Vocabulario categorizado, Avisos Públicos (Parte 1 Examen de Estado) y concordancia Sujeto-Verbo.",
            profesorMillerTipEs = "👨‍🏫 Profesor Miller: En A1 nunca memorices listas sueltas. Escucha el bloque completo, míralo en color y repítelo en voz alta con el botón de Shadowing."
        ),
        CefrLevel.A2 to GradePedagogyProfile(
            level = CefrLevel.A2,
            gradesTitleEs = "Grados 4°, 5° y 6° de Primaria / Transición Secundaria",
            ageRangeEs = "9 a 12 años",
            pedagogyNameEs = "Pedagogía Narrativa y Descubrimiento de Patrones Temporales",
            neuroScienceBasisEs = "Andamiaje Cognitivo (Scaffolding de Bruner). Contraste visual entre Ayer (Pasado), Hoy (Presente) y Mañana (Futuro).",
            stateExamFocusEs = "Descripciones funcionales, Conversaciones Cortas (Parte 2 y 3 Examen de Estado) y uso exacto de auxiliares Did / Will.",
            profesorMillerTipEs = "👨‍🏫 Profesor Miller: Cuando aparece el auxiliar 'DID' en pasado, él absorbe todo el tiempo pasado y el verbo principal vuelve a su forma original."
        ),
        CefrLevel.B1 to GradePedagogyProfile(
            level = CefrLevel.B1,
            gradesTitleEs = "Grados 7° y 8° de Bachillerato",
            ageRangeEs = "12 a 14 años",
            pedagogyNameEs = "Pedagogía Comunicativa-Funcional y Lógica Causa-Efecto",
            neuroScienceBasisEs = "Corteza prefrontal en desarrollo: aprendizaje basado en retos sociales, hipótesis (Condicionales) y conexión pasado-presente (Present Perfect).",
            stateExamFocusEs = "Textos Cloze Gramaticales (Parte 4 Examen de Estado) y Comprensión Literal de Textos (Parte 5).",
            profesorMillerTipEs = "👨‍🏫 Profesor Miller: Distingue tiempo cerrado ('yesterday' → Past Simple) de experiencia abierta ('for 3 years / since 2020' → Present Perfect)."
        ),
        CefrLevel.B2 to GradePedagogyProfile(
            level = CefrLevel.B2,
            gradesTitleEs = "Grados 9° y 10° de Bachillerato",
            ageRangeEs = "14 a 16 años",
            pedagogyNameEs = "Pedagogía Analítica-Contrastiva y Dominio Sintáctico",
            neuroScienceBasisEs = "Metacognición sintáctica: transformación de voz activa a pasiva, reporte de discurso (Reported Speech) y deducción modal en pasado.",
            stateExamFocusEs = "Lectura Inferencial (Parte 6 Examen de Estado) y Gramática Léxica Avanzada (Parte 7).",
            profesorMillerTipEs = "👨‍🏫 Profesor Miller: En Reported Speech siempre damos 'un paso atrás en el tiempo' (Present → Past; Past → Past Perfect; Will → Would)."
        ),
        CefrLevel.C1 to GradePedagogyProfile(
            level = CefrLevel.C1,
            gradesTitleEs = "Grado 11°, Exámenes de Estado (Saber 11 / ICFES) & IELTS / TOEFL",
            ageRangeEs = "16+ años, Pre-Universitario y Profesional",
            pedagogyNameEs = "Pedagogía Socrática-Académica e Ingeniería Retórica",
            neuroScienceBasisEs = "Automatización bajo presión cronometrada (Sistema 1 + Sistema 2), inversiones negativas, hedging epistemológico y lectura crítica.",
            stateExamFocusEs = "Puntaje Superior (B+ / C1) en Examen de Estado Nacional, Cambridge C1 Advanced, IELTS Band 8.0–9.0 y TOEFL iBT 110+.",
            profesorMillerTipEs = "👨‍🏫 Profesor Miller: Para dominar el Examen de Estado y el IELTS, busca siempre el conector lógico ('However', 'Not only', 'Albeit') y mide tu tiempo de reacción por debajo de 4.5 segundos."
        )
    )

    /**
     * Descriptores Oficiales de Malla Curricular para Profesores y Alumnos (Módulos 1 al 22):
     * Permite que el docente indique en clase: "Muchachos, vamos al Módulo X"
     * y vea inmediatamente los temas, la semántica, la semiótica (señales de examen) y el contraste L1/L2.
     */
    private val descriptorsByUnitId: Map<String, ModuleSyllabusDescriptor> = mapOf(
        "a1_m1" to ModuleSyllabusDescriptor(
            globalModuleNumber = 1,
            gradeBandEs = "Grado 1° Primaria • MCER A1.1",
            topicsCoveredEs = listOf(
                "Pronombres Personales Sujeto (I, You, He, She, It, We, They)",
                "Ley del Sujeto Obligatorio en Inglés (Prohibido omitir 'It')",
                "Saludos Formales e Informales por Hora del Día"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA:1 mujer = She | 1 hombre = He | 1 objeto/animal/clima = It | 2+ personas o cosas = They | 'X and I' = We.",
            semanticCoreMeaningEs = "Identifica quién realiza la acción antes de conjugar cualquier verbo.",
            spanishVsEnglishContrastEs = "En español el sujeto es tácito ('Llueve', 'Es un libro'). En inglés el casillero del sujeto JAMÁS queda vacío ('It rains', 'It is a book')."
        ),
        "a1_m2" to ModuleSyllabusDescriptor(
            globalModuleNumber = 2,
            gradeBandEs = "Grado 1°–2° Primaria • MCER A1.2",
            topicsCoveredEs = listOf(
                "Verbo TO BE en Presente (AM, IS, ARE) = Ser o Estar",
                "Negación Directa (am not, isn't, aren't)",
                "Inversión Interrogativa (Am I...? / Is she...? / Are you...?)",
                "Expresión de la Edad con To Be (I am 15 years old)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: I → am | He/She/It/Singular → is | You/We/They/Plural → are | 'years old' → exige AM/IS/ARE (jamás have).",
            semanticCoreMeaningEs = "Expresa identidad, profesión, edad, estado de ánimo y ubicación actual.",
            spanishVsEnglishContrastEs = "En español decimos 'Tengo 15 años' (verbo tener). En inglés la edad es parte de tu estado: 'I am 15 years old' (Soy 15 años viejo)."
        ),
        "a1_m3" to ModuleSyllabusDescriptor(
            globalModuleNumber = 3,
            gradeBandEs = "Grado 2° Primaria • MCER A1.3",
            topicsCoveredEs = listOf(
                "Artículos Indefinidos por Sonido Fonético (A vs. AN) y Definido (THE)",
                "Sustantivos Plurales Regulares (-s/-es/-ies) e Irregulares (children, people, men, women)",
                "Existencia en Presente: There is (Hay 1) vs. There are (Hay 2+)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Sonido consonante → A (a book, a university /ju:/) | Sonido vocal → AN (an apple, an hour) | Singular → There is | Plural → There are.",
            semanticCoreMeaningEs = "Cuantifica y presenta personas u objetos que existen en un lugar.",
            spanishVsEnglishContrastEs = "En español 'Hay' es invariable ('Hay un libro' / 'Hay dos libros'). En inglés 'Hay' cambia según sea singular ('There is') o plural ('There are')."
        ),
        "a1_m4" to ModuleSyllabusDescriptor(
            globalModuleNumber = 4,
            gradeBandEs = "Grado 2°–3° Primaria • MCER A1.4",
            topicsCoveredEs = listOf(
                "Presente Continuo / Progresivo (Am / Is / Are + Verbo-ING)",
                "Reglas Ortográficas del Gerundio (-ing: drop -e, double consonant)",
                "Marcadores de Tiempo en Progreso (Right now, At the moment, Look!, Listen!)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Si la oración contiene 'right now', 'at the moment', 'Look!' o 'Listen!', elige obligatoriamente [ AM / IS / ARE + VERBO-ING ].",
            semanticCoreMeaningEs = "Describe acciones que están ocurriendo exactamente en este instante frente a nuestros ojos.",
            spanishVsEnglishContrastEs = "En español a veces usamos presente simple para lo que hacemos ahora ('¿Qué haces? Leo'). En inglés es obligatorio el Presente Continuo ('What are you doing? I am reading')."
        ),
        "a1_m5" to ModuleSyllabusDescriptor(
            globalModuleNumber = 5,
            gradeBandEs = "Grado 3° Primaria • MCER A1.5",
            topicsCoveredEs = listOf(
                "Presente Simple Afirmativo y Regla de la 3ra Persona (He/She/It + -S / -ES / -IES)",
                "Auxiliares Negativos (Don't vs. Doesn't + Verbo en Forma Base)",
                "Preguntas con Auxiliar (Do I/you/we/they...? vs. Does he/she/it...?)",
                "Adverbios de Frecuencia (Always, Usually, Often, Sometimes, Never)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: 'Every day / usually / always / on Mondays' → Presente Simple. Si está escrito 'DOES' o 'DOESN'T', el verbo principal VA SIN -S.",
            semanticCoreMeaningEs = "Expresa rutinas diarias, hábitos, hechos científicos y verdades permanentes.",
            spanishVsEnglishContrastEs = "En español no existen auxiliares para negar o preguntar ('No trabajo'). En inglés los verbos normales necesitan el escudo auxiliar 'Do/Does' ('I do not work', 'Does she work?')."
        ),
        "a1_m6" to ModuleSyllabusDescriptor(
            globalModuleNumber = 6,
            gradeBandEs = "Grado 3° Primaria • MCER A1.6",
            topicsCoveredEs = listOf(
                "Adjetivos Posesivos (My, Your, His, Her, Its, Our, Their)",
                "Pronombres Demostrativos por Distancia y Número (This, That, These, Those)",
                "Genitivo Sajón de Posesión ('s: David's book)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Dueño hombre (Carlos) → HIS | Dueña mujer (Laura) → HER | 1 cerca (here) → THIS | 2+ cerca (here) → THESE | 1 lejos (there) → THAT | 2+ lejos → THOSE.",
            semanticCoreMeaningEs = "Elimina toda ambigüedad sobre quién es el propietario de algo y a qué distancia está.",
            spanishVsEnglishContrastEs = "En español 'su' es ambiguo (de él, de ella, de ellos). En inglés el posesivo concuerda con el POSEEDOR (His = de él, Her = de ella, Their = de ellos)."
        ),
        "a1_m7" to ModuleSyllabusDescriptor(
            globalModuleNumber = 7,
            gradeBandEs = "Grado 3°–4° Primaria • MCER A1.7",
            topicsCoveredEs = listOf(
                "Triángulo de Preposiciones de Tiempo y Lugar: IN (Meses/Años/Países), ON (Días/Fechas/Superficies), AT (Horas/Puntos)",
                "Palabras Interrogativas WH- (Where, When, What, Who, Why, How, How old, How often)",
                "Estructura de Preguntas WH- con To Be y con Do/Does"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Horas del reloj (7:00) y 'night' → AT | Días (Monday) y fechas (May 5th) → ON | Meses (July), años (2026), ciudades y países → IN.",
            semanticCoreMeaningEs = "Ubica eventos en el tiempo y el espacio con precisión matemática y solicita información específica.",
            spanishVsEnglishContrastEs = "En español usamos 'en' para casi todo ('en lunes / el lunes', 'en julio', 'en la mesa'). En inglés se divide por tamaño: IN (grande) → ON (día/superficie) → AT (punto/hora)."
        ),
        "a2_m1" to ModuleSyllabusDescriptor(
            globalModuleNumber = 8,
            gradeBandEs = "Grado 4° Primaria • MCER A2.1",
            topicsCoveredEs = listOf(
                "Sustantivos Contables (books, apples) vs. Incontables (water, money, information, advice, time)",
                "Uso de SOME (Afirmativas y Ofrecimientos) vs. ANY (Negativas y Preguntas)",
                "Cuantificadores: How much / Much / A little (Incontables) vs. How many / Many / A few (Contables)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Money / Time / Water / Information / Traffic (Incontables) → HOW MUCH / A LITTLE. Plurales con -s (Books, Friends, Dollars) → HOW MANY / A FEW.",
            semanticCoreMeaningEs = "Mide cantidades exactas o aproximadas diferenciando unidades individuales de masas o conceptos abstractos.",
            spanishVsEnglishContrastEs = "Palabras como 'dinero' (money), 'información' (information) o 'consejo' (advice) son incontables en inglés: jamás llevan plural ni 'a/an' (decimos 'some advice', nunca 'an advice')."
        ),
        "a2_m2" to ModuleSyllabusDescriptor(
            globalModuleNumber = 9,
            gradeBandEs = "Grado 4°–5° Primaria • MCER A2.2",
            topicsCoveredEs = listOf(
                "Adjetivos Comparativos Cortos (-er than: faster than) y Largos (more... than: more expensive than)",
                "Superlativos Cortos (the -est: the tallest) y Largos (the most...: the most important)",
                "Comparativos y Superlativos Irregulares (good → better → the best | bad → worse → the worst | far → farther → the farthest)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Si ves la palabra 'THAN' después del espacio → elige COMPARATIVO (-er / more / better). Si ves 'THE' antes del espacio y 'in the world / of all' → elige SUPERLATIVO (-est / most / best).",
            semanticCoreMeaningEs = "Compara dos elementos entre sí o destaca al número uno dentro de un grupo.",
            spanishVsEnglishContrastEs = "En español siempre ponemos 'más' antes del adjetivo ('más alto'). En inglés los adjetivos cortos de 1 sílaba no usan 'more', sino la terminación '-er' ('taller', nunca 'more tall')."
        ),
        "a2_m3" to ModuleSyllabusDescriptor(
            globalModuleNumber = 10,
            gradeBandEs = "Grado 5° Primaria • MCER A2.3",
            topicsCoveredEs = listOf(
                "Pasado Simple del Verbo To Be (WAS para I/He/She/It vs. WERE para You/We/They)",
                "Pasado Simple Afirmativo: Verbos Regulares (-ed) e Irregulares de Alta Frecuencia (went, saw, bought, had, made, wrote)",
                "Auxiliar Único de Pasado (DID / DIDN'T) y Regreso del Verbo a Forma Base",
                "Marcadores Temporales de Pasado Cerrado (Yesterday, Last night/week/year, Two days ago, In 2019)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: 'Yesterday / last... / ...ago / in 2018' → Pasado Simple. Si la oración tiene 'DID' o 'DIDN'T', el verbo principal VA EN FORMA BASE (Did you go? / She didn't see).",
            semanticCoreMeaningEs = "Narra acciones y eventos que comenzaron y terminaron en un momento específico del pasado.",
            spanishVsEnglishContrastEs = "En inglés cuando usamos 'Did' o 'Didn't', el auxiliar ya lleva la carga del pasado; poner el verbo también en pasado ('didn't went') es un doble pasado prohibido."
        ),
        "a2_m4" to ModuleSyllabusDescriptor(
            globalModuleNumber = 11,
            gradeBandEs = "Grado 5°–6° Primaria • MCER A2.4",
            topicsCoveredEs = listOf(
                "Futuro Planificado con BE GOING TO + Verbo Base (Planes decididos e intenciones con evidencia)",
                "Futuro con WILL / WON'T + Verbo Base (Decisiones instantáneas, promesas, ofrecimientos y predicciones con 'I think')",
                "Marcadores de Futuro (Tomorrow, Next week/month/year, Soon, In the future)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Plan previo o evidencia física ('Look at those black clouds!') → AM/IS/ARE GOING TO. Decisión en el acto, promesa ('I promise') o 'I think / probably' → WILL.",
            semanticCoreMeaningEs = "Proyecta planes organizados, predicciones fundamentadas y compromisos hacia el futuro.",
            spanishVsEnglishContrastEs = "'Be going to' equivale a nuestro 'Voy a + verbo' (plan). 'Will' equivale al futuro simple ('Llamaré') para decisiones tomadas en el momento de hablar."
        ),
        "a2_m5" to ModuleSyllabusDescriptor(
            globalModuleNumber = 12,
            gradeBandEs = "Grado 6° Secundaria • MCER A2.5",
            topicsCoveredEs = listOf(
                "Pasado Continuo (Was / Were + Verbo-ING): Acciones en progreso en un punto del pasado",
                "Contraste Pasado Continuo (Acción Larga de Fondo) vs. Pasado Simple (Acción Corta que Interrumpe)",
                "Conectores Temporales de Narrativa: WHILE (Mientras + Was/Were -ing) vs. WHEN (Cuando + Past Simple)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Después de 'WHILE' (Mientras) → elige WAS/WERE + -ING. Después de 'WHEN' (interrupción repentina) → elige PASADO SIMPLE.",
            semanticCoreMeaningEs = "Construye escenas narrativas mostrando qué estaba ocurriendo de fondo cuando sucedió otro evento.",
            spanishVsEnglishContrastEs = "Equivale exactamente a 'Yo estaba estudiando (was studying) cuando tú llamaste (when you called)'."
        ),
        "a2_m6" to ModuleSyllabusDescriptor(
            globalModuleNumber = 13,
            gradeBandEs = "Grado 6° Secundaria • MCER A2.6",
            topicsCoveredEs = listOf(
                "Pronombres Objeto después de Verbo o Preposición (Me, You, Him, Her, It, Us, Them)",
                "Adverbios de Modo Regulares (Adjetivo + -LY: quickly, carefully, clearly)",
                "Adverbios Irregulares Clave de Examen (Good → WELL | Fast → FAST | Hard → HARD)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Después de un verbo o preposición (with, for, to) → usa PRONOMBRE OBJETO (him/her/us/them). Para calificar un verbo de acción ('speaks, drives, sings') → usa ADVERBIO (-ly o well).",
            semanticCoreMeaningEs = "Distingue quién recibe la acción y describe de qué manera o con qué calidad se ejecuta una habilidad.",
            spanishVsEnglishContrastEs = "Jamás digas 'She speaks English good'; 'good' califica sustantivos ('good English'), mientras que 'well' califica al verbo ('speaks well')."
        ),
        "b1_m1" to ModuleSyllabusDescriptor(
            globalModuleNumber = 14,
            gradeBandEs = "Grado 7° Bachillerato • MCER B1.1",
            topicsCoveredEs = listOf(
                "Verbos Modales de Consejo (Should / Shouldn't), Obligación Fuerte (Must / Have to) y Habilidad/Permiso (Can / Could / May)",
                "Diferencia Crítica de Examen: MUSTN'T (Prohibición estricta) vs. DON'T HAVE TO (Ausencia de necesidad: 'No es necesario')",
                "Regla Sintáctica Universal de los Modales: Siempre seguidos de Verbo Base SIN 'to'"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Después de can/could/should/must → VERBO BASE PURO (sin 'to' y sin '-s'). Prohibido por ley/regla → MUSTN'T. Opcional/gratis → DON'T HAVE TO.",
            semanticCoreMeaningEs = "Modula la actitud del hablante expresando consejo, reglamento, prohibición o posibilidad.",
            spanishVsEnglishContrastEs = "En español decimos 'No tienes que pagar' para decir que es opcional. En inglés 'Don't have to' es opcional, mientras que 'Mustn't' significa que está prohibido hacerlo."
        ),
        "b1_m2" to ModuleSyllabusDescriptor(
            globalModuleNumber = 15,
            gradeBandEs = "Grado 7°–8° Bachillerato • MCER B1.2",
            topicsCoveredEs = listOf(
                "Present Perfect Simple (HAVE / HAS + Pasado Participio: worked, gone, seen, been)",
                "Duración vs. Punto de Inicio: FOR (+ cantidad de tiempo: for 5 years) vs. SINCE (+ fecha/inicio: since 2020)",
                "Adverbios de Aspecto Perfecto: ALREADY (ya - afirmativa), YET (aún/ya - final de negativa y pregunta), JUST (acabar de), EVER / NEVER"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: 'Since / For / Already / Yet / Just / Recently / So far' → exige HAVE/HAS + PARTICIPIO. Punto de calendario (2019, Monday) → SINCE. Cantidad contada (3 hours, 10 years) → FOR.",
            semanticCoreMeaningEs = "Conecta acciones iniciadas en el pasado que continúan en el presente o cuyas consecuencias son visibles hoy.",
            spanishVsEnglishContrastEs = "En español usamos presente ('Vivo aquí desde 2020'). En inglés es un error decir 'I live here since 2020'; es obligatorio el Present Perfect: 'I HAVE LIVED here since 2020'."
        ),
        "b1_m3" to ModuleSyllabusDescriptor(
            globalModuleNumber = 16,
            gradeBandEs = "Grado 8° Bachillerato • MCER B1.3",
            topicsCoveredEs = listOf(
                "Condicional Cero (If + Present → Present: leyes científicas)",
                "Primer Condicional Real/Posible (If + Present Simple → WILL + Verbo Base)",
                "Segundo Condicional Hipotético/Imaginario (If + Past Simple → WOULD / COULD + Verbo Base)",
                "Subjuntivo 'If I were you' para dar consejos en Segundo Condicional"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Si la cláusula 'If' tiene PRESENTE → el otro lado lleva WILL. Si la cláusula 'If' tiene PASADO (knew, had, were) → el otro lado lleva WOULD + verbo base. Prohibido poner 'will/would' justo después de 'If'.",
            semanticCoreMeaningEs = "Modela causas y consecuencias reales en el futuro (1er Condicional) o escenarios hipotéticos en el presente (2do Condicional).",
            spanishVsEnglishContrastEs = "Equivale a: 1° 'Si estudias (presente), aprobarás (will pass)' y 2° 'Si yo tuviera (had) tiempo, viajaría (would travel)'."
        ),
        "b1_m4" to ModuleSyllabusDescriptor(
            globalModuleNumber = 17,
            gradeBandEs = "Grado 8° Bachillerato • MCER B1.4",
            topicsCoveredEs = listOf(
                "Hábitos y Estados del Pasado que Terminaron: USED TO + Verbo Base (Solía...)",
                "Negación e Interrogación de Used to con Auxiliar Did (Didn't use to / Did you use to...? sin -d)",
                "Contraste Definitivo de Examen: Past Simple (Fecha cerrada) vs. Present Perfect (Tiempo abierto o experiencia)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: 'When I was a child...' + hábito que ya cambió → USED TO + base. Con 'didn't' → USE TO (sin -d). Fecha muerta ('in 1999, yesterday') → PAST SIMPLE.",
            semanticCoreMeaningEs = "Contrasta cómo era el mundo o la vida antes frente a cómo es ahora.",
            spanishVsEnglishContrastEs = "No confundas 'I used to play' (Yo solía jugar - pasado) con 'I am used to playing' (Estoy acostumbrado a jugar - presente)."
        ),
        "b1_m5" to ModuleSyllabusDescriptor(
            globalModuleNumber = 18,
            gradeBandEs = "Grado 8°–9° Bachillerato • MCER B1.5",
            topicsCoveredEs = listOf(
                "Cláusulas Relativas Especificativas y Explicativas: WHO (Personas), WHICH (Cosas), THAT (Ambos), WHERE (Lugares), WHOSE (Posesión: cuyo/a)",
                "Patrones Verbales (Verb Patterns): Verbos que exigen Gerundio (-ING: enjoy, avoid, finish, mind, suggest, keep)",
                "Verbos que exigen Infinitivo con TO (want, decide, hope, plan, promise, offer, refuse, agree)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Persona + Verbo → WHO | Cosa → WHICH | Lugar + Sujeto → WHERE | Poseedor + Sustantivo (___ car) → WHOSE | Tras 'enjoy/avoid/finish/mind' → -ING | Tras 'decide/want/hope/plan' → TO + Verbo.",
            semanticCoreMeaningEs = "Encadena cláusulas complejas sin repetir sujetos y enlaza dos verbos consecutivos con la morfología correcta.",
            spanishVsEnglishContrastEs = "En español usamos 'que' para personas y cosas, y siempre usamos infinitivo ('Disfruto leer'). En inglés las personas usan 'Who', las cosas 'Which', y 'enjoy' exige gerundio ('I enjoy reading')."
        ),
        "b1_m6" to ModuleSyllabusDescriptor(
            globalModuleNumber = 19,
            gradeBandEs = "Grado 8°–9° Bachillerato • MCER B1.6",
            topicsCoveredEs = listOf(
                "Question Tags en todos los tiempos verbales (isn't it?, don't you?, didn't she?, haven't they?)",
                "Expresiones de Acuerdo Afirmativo y Negativo (So do I / So am I vs. Neither do I / Neither can I)",
                "Pronombres Reflexivos y de Énfasis (Myself, Yourself, Himself, Herself, Ourselves, Themselves)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Oración Afirmativa (+) → Question Tag Negativa (-) con el mismo auxiliar. Oración Negativa (-) → Question Tag Afirmativa (+). Para decir 'Yo tampoco' → NEITHER + Auxiliar + I.",
            semanticCoreMeaningEs = "Confirma información en conversación real, expresa empatía o acuerdo inmediato y señala acciones reflexivas.",
            spanishVsEnglishContrastEs = "En español usamos '¿verdad?' o '¿no?' para todo. En inglés la Question Tag cambia según el tiempo verbal y el sujeto de la oración ('don't you?', 'isn't she?', 'didn't they?')."
        ),
        "b2_m1" to ModuleSyllabusDescriptor(
            globalModuleNumber = 20,
            gradeBandEs = "Grado 9° Bachillerato • MCER B2.1",
            topicsCoveredEs = listOf(
                "Voz Pasiva en Presente, Pasado, Perfecto y Futuro (Be conjugado + Pasado Participio + by agente)",
                "Tercer Condicional Contrafactual del Pasado (If + HAD + Participio → WOULD HAVE + Participio)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Si el sujeto NO hace la acción sino que la recibe ('The bridge ___ built in 1990 by...') → VOZ PASIVA (was/were/is/has been + participio). Si ves 'If + had + participio' → elige WOULD HAVE + participio.",
            semanticCoreMeaningEs = "Enfoca la atención objetiva en el resultado o receptor de la acción (Pasiva) y analiza escenarios pasados que no ocurrieron (3er Condicional).",
            spanishVsEnglishContrastEs = "En el 3er Condicional ('Si me hubieras llamado, te habría ayudado'), la cláusula 'If' lleva 'had + participio' y el resultado lleva 'would have + participio'."
        ),
        "b2_m2" to ModuleSyllabusDescriptor(
            globalModuleNumber = 21,
            gradeBandEs = "Grado 9°–10° Bachillerato • MCER B2.2",
            topicsCoveredEs = listOf(
                "Reported Speech (Estilo Indirecto): Ley del Retroceso Temporal (Backshift: Present → Past, Past → Past Perfect, Will → Would, Can → Could)",
                "Diferencia Sintáctica entre SAY (said that...) y TELL (told + persona: told me that...)",
                "Preguntas Reportadas con 'Asked if/whether' o 'Asked WH-' (Orden Afirmativo Sujeto + Verbo sin auxiliar do/did)",
                "Órdenes y Peticiones Reportadas (Told / Asked + persona + TO / NOT TO + Verbo Base)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Con receptor directo ('___ me/us/him') → TOLD. Sin receptor ('___ that') → SAID. En preguntas reportadas ('asked where ___') → elige [ SUJETO + VERBO EN PASADO ] (jamás 'did I').",
            semanticCoreMeaningEs = "Retransmite conversaciones, entrevistas, declaraciones y noticias ocurridas previamente.",
            spanishVsEnglishContrastEs = "En preguntas indirectas como 'Me preguntó dónde vivía', en inglés deja de ser pregunta directa y recupera el orden Sujeto + Verbo: 'She asked me where I lived'."
        ),
        "b2_m3" to ModuleSyllabusDescriptor(
            globalModuleNumber = 22,
            gradeBandEs = "Grado 10° Bachillerato • MCER B2.3",
            topicsCoveredEs = listOf(
                "Modales Perfectos de Deducción en el Pasado: MUST HAVE + Participio (99% seguro sí) vs. CAN'T HAVE + Participio (99% seguro no) vs. MIGHT/COULD HAVE (Posibilidad)",
                "Crítica y Arrepentimiento en Pasado: SHOULD HAVE / SHOULDN'T HAVE + Participio (Debería haber...)",
                "Deseos y Lamentos con WISH / IF ONLY: + Past Simple (Deseo sobre el presente) vs. + Past Perfect (Arrepentimiento sobre el pasado)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Deducción lógica sobre algo ya ocurrido → MODAL + HAVE + PARTICIPIO. 'I wish' sobre HOY ('now/today') → PAST SIMPLE ('I wish I knew'). 'I wish' sobre AYER ('yesterday/last year') → HAD + PARTICIPIO.",
            semanticCoreMeaningEs = "Evalúa evidencias pasadas con rigor deductivo y expresa arrepentimientos o deseos contrafactuales.",
            spanishVsEnglishContrastEs = "'Must have rained' traduce 'Debe haber llovido'. 'Should have studied' traduce 'Debería haber estudiado'."
        ),
        "b2_m4" to ModuleSyllabusDescriptor(
            globalModuleNumber = 23,
            gradeBandEs = "Grado 10° Bachillerato • MCER B2.4",
            topicsCoveredEs = listOf(
                "Pasado Perfecto Simple y Continuo (HAD + Participio / HAD BEEN + -ING: el pasado anterior a otro pasado)",
                "Estructura Causativa de Servicios (HAVE / GET + Objeto + Pasado Participio: I had my car repaired)",
                "Futuro Continuo (Will be doing) y Futuro Perfecto (Will have done: metas cumplidas antes de 'By + fecha')"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: 'By the time + Past Simple' o 'already before I arrived' → HAD + PARTICIPIO. 'Have/Get + my car/hair + ___' → PARTICIPIO (cut, fixed, repaired). 'By next year / By 2028' → WILL HAVE + PARTICIPIO.",
            semanticCoreMeaningEs = "Ordena cronológicamente eventos anteriores a otros en el pasado, expresa servicios encargados a terceros y proyecta metas concluidas en el futuro.",
            spanishVsEnglishContrastEs = "En español decimos 'Me corté el cabello' aunque lo haya hecho el peluquero. En inglés usamos el causativo: 'I had my hair cut' (Mandé a cortarme el cabello)."
        ),
        "b2_m5" to ModuleSyllabusDescriptor(
            globalModuleNumber = 24,
            gradeBandEs = "Grado 10°–11° Bachillerato • MCER B2.5",
            topicsCoveredEs = listOf(
                "Sintaxis de Phrasal Verbs Separables (Turn it off / Pick them up) vs. Inseparables (Look after / Run out of)",
                "Regla Universal de Preposición + Gerundio (-ING tras in, on, at, of, for, about, without, before, after)",
                "Casos Especiales de Examen con 'TO' Preposicional: Look forward to + -ING, Be used to + -ING, Object to + -ING"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Con Phrasal Verb separable + pronombre (it/them), el pronombre va SIEMPRE AL MEDIO ('turn it off'). Tras cualquier preposición o tras 'look forward to / be used to' → elige VERBO CON -ING.",
            semanticCoreMeaningEs = "Domina la mecánica real de los verbos compuestos del inglés cotidiano y de las combinaciones verbo + preposición en exámenes internacionales.",
            spanishVsEnglishContrastEs = "En español después de preposición usamos infinitivo ('sin decir', 'antes de salir', 'gracias por venir'). En inglés después de toda preposición va -ING ('without saying', 'before leaving', 'thank you for coming')."
        ),
        "c1_m1" to ModuleSyllabusDescriptor(
            globalModuleNumber = 25,
            gradeBandEs = "Grado 11° & IELTS/TOEFL • MCER C1.1",
            topicsCoveredEs = listOf(
                "Inversiones Negativas y Restrictivas de Alto Registro (Not only... but also, Seldom, Rarely, Never before, Little did they know)",
                "Inversiones Temporales Inmediatas (Hardly / Scarcely had... when | No sooner had... than)",
                "Inversión Condicional Formal sin 'If' (Had it not been for... / Were we to... / Should you need...)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Si la oración EMPIEZA con un adverbio negativo ('Not only / Seldom / Rarely / Never / Hardly / No sooner'), el AUXILIAR va ANTES del sujeto como en una pregunta ('Not only DOES it...', 'Seldom HAVE we...').",
            semanticCoreMeaningEs = "Eleva la fuerza retórica y persuasiva en ensayos académicos C1, discursos y preguntas de alta complejidad.",
            spanishVsEnglishContrastEs = "En español no invertimos auxiliar tras 'No solo'; en inglés iniciar con 'Not only' activa inversión obligatoria: 'Not only does this save time...'."
        ),
        "c1_m2" to ModuleSyllabusDescriptor(
            globalModuleNumber = 26,
            gradeBandEs = "Grado 11° & Certificación C1 • MCER C1.2",
            topicsCoveredEs = listOf(
                "Subjuntivo Mandativo Formal tras Verbos y Adjetivos de Exigencia (insist, recommend, suggest, demand, vital/essential/imperative that + Sujeto + Verbo Base Puro)",
                "Condicionales Mixtos (Pasado → Presente: If + Had + Participio → Would + Verbo Base NOW)",
                "Oraciones Hendidas de Enfoque Retórico (Wh- Clefts: 'What... is...' e It-Clefts: 'It is... that...')"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Tras 'insist/suggest/recommend/essential/vital THAT + he/she/it' → VERBO BASE PURO SIN -S (approve, be, take). Si ves 'If + had + participio' pero al final dice 'NOW / TODAY' → elige WOULD + VERBO BASE.",
            semanticCoreMeaningEs = "Expresa mandatos institucionales formales, conecta causas pasadas con efectos presentes y focaliza argumentos.",
            spanishVsEnglishContrastEs = "Mientras el subjuntivo español cambia la vocal ('que él apruebe / que ella esté'), el subjuntivo formal inglés usa la forma base invariable ('that he approve / that she be')."
        ),
        "c1_m3" to ModuleSyllabusDescriptor(
            globalModuleNumber = 27,
            gradeBandEs = "Grado 11° • Simulacro Examen de Estado (Saber 11 / ICFES, Cambridge & IELTS)",
            topicsCoveredEs = listOf(
                "Matriz de Conectores de Examen de Estado: Concesión con Sustantivo (DESPITE / IN SPITE OF) vs. Concesión con Cláusula (ALTHOUGH / EVEN THOUGH / WHEREAS)",
                "Conectores de Consecuencia y Contraste Académico (CONSEQUENTLY, THEREFORE, NEVERTHELESS, NONETHELESS, FURTHERMORE)",
                "Cláusulas de Participio Perfecto (Having + Participio) y Lectura Crítica Inferencial"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA DE EXAMEN DE ESTADO: Si tras el espacio hay solo un SUSTANTIVO o -ING ('___ the rain') → DESPITE o IN SPITE OF (¡'Despite' jamás lleva 'of'!). Si hay SUJETO + VERBO ('___ it rained') → ALTHOUGH / EVEN THOUGH.",
            semanticCoreMeaningEs = "Articula relaciones lógicas de oposición, concesión y causa-efecto evaluadas en las Partes 4, 6 y 7 de los Exámenes de Estado y pruebas internacionales.",
            spanishVsEnglishContrastEs = "Tanto 'Despite' como 'Although' traducen 'A pesar de / Aunque', pero su sintaxis es estrictamente opuesta: Despite + Sustantivo vs. Although + Sujeto + Verbo."
        ),
        "c1_m4" to ModuleSyllabusDescriptor(
            globalModuleNumber = 28,
            gradeBandEs = "Grado 11° & C1 Avanzado • Precisión Académica y Nativa",
            topicsCoveredEs = listOf(
                "Elipsis y Sustitución Formal para Cohesión C1 (Do so / Did so / Done so / One / Ones)",
                "Modificadores de Grado Avanzados en Comparativos y Superlativos (Far more / Much better / By far the best / Nowhere near as)",
                "Hedging Epistemológico Académico (It is widely acknowledged that... / The evidence suggests that...)"
            ),
            semioticExamTriggersEs = "SEÑAL SEMIÓTICA: Antes de un comparativo ('better / more...') → MUCH o FAR (jamás 'very'). Antes de un superlativo ('the best / the most...') → BY FAR. Para sustituir un verbo ya mencionado → DO SO.",
            semanticCoreMeaningEs = "Evita la redundancia léxica en textos de nivel C1 y gradúa con exactitud afirmaciones científicas o comparativas.",
            spanishVsEnglishContrastEs = "En español decimos 'muy mejor' como error o 'mucho mejor'. En inglés jamás se usa 'very' con comparativos; se usa 'much better' o 'far more effective'."
        )
    )

    fun getDescriptorForUnit(unit: CefrUnitLesson): ModuleSyllabusDescriptor {
        return descriptorsByUnitId[unit.id] ?: ModuleSyllabusDescriptor(
            globalModuleNumber = unit.moduleOrder,
            gradeBandEs = "${unit.level.schoolGradesEs} • ${unit.level.code}",
            topicsCoveredEs = listOf(unit.titleEs, unit.goalEs),
            semioticExamTriggersEs = "Observa el sujeto, el marcador de tiempo y el auxiliar antes de responder.",
            semanticCoreMeaningEs = unit.goalEs,
            spanishVsEnglishContrastEs = unit.commonMistakeWarningEs
        )
    }

    val extendedUnits: List<CefrUnitLesson> = listOf(
        // =========================================================================
        // A1 EXTENDIDO (GRADOS 1° A 3° PRIMARIA • MÓDULOS 6 Y 7)
        // =========================================================================
        CefrUnitLesson(
            id = "a1_m6",
            level = CefrLevel.A1,
            moduleOrder = 6,
            schoolPeriodTag = "Módulo 6 • Grado 3° Primaria",
            titleEs = "Posesivos (My, Your, His, Her) y Demostrativos (This, That, These, Those)",
            titleEn = "Possessive Adjectives, Demonstratives & Saxon Genitive ('s)",
            goalEs = "Indica de quién es cada objeto sin confundir 'His' (de él) con 'Her' (de ella) ni singular con plural.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: Posesivos y Distancia",
            teacherBoardExplanationEs = "En español 'su' sirve para él, ella o ellos. ¡En inglés cada dueño tiene su propia palabra para que no exista ninguna ambigüedad!\n• MY (mi), YOUR (tu), HIS (su - de un hombre), HER (su - de una mujer), OUR (nuestro), THEIR (su - de ellos).\n• Para señalar objetos usamos:\n  - THIS (este/esta • 1 cerca) vs. THAT (ese/aquel • 1 lejos)\n  - THESE (estos/estas • 2+ cerca) vs. THOSE (esos/aquellos • 2+ lejos).",
            formulaTable = listOf(
                GrammarFormulaRow("+ This is MY book", "- That is HIS car (de él)", "? Is this HER bag (de ella)?", "His = de él | Her = de ella"),
                GrammarFormulaRow("+ THESE are my keys (cerca)", "- THOSE are their shoes (lejos)", "? Are these OUR seats?", "This/That (1) | These/Those (2+)")
            ),
            commonMistakeWarningEs = "Trampa semántica: 'María ama a su hermano' → como la dueña es María (mujer), en inglés es 'Maria loves HER brother' (nunca 'his brother').",
            vocabulary = listOf(
                VocabCard("This is my new notebook", "Este es mi cuaderno nuevo", "DIS is mai NIU NOUT-buk", "/ðɪs ˈɪz maɪ ˈnjuː ˈnəʊtbʊk/", "Look! This is my new notebook for English class.", "¡Mira! Este es mi cuaderno nuevo para la clase de inglés."),
                VocabCard("Carlos is with his sister", "Carlos está con su hermana", "KAR-los is uiz JIS SIS-ter", "/ˈkɑːlɒs ɪz wɪð hɪz ˈsɪstə/", "Carlos is happy. He is with his sister.", "Carlos está feliz. Él está con su hermana."),
                VocabCard("These apples are very sweet", "Estas manzanas son muy dulces", "DIIS A-pols ar VE-ri suit", "/ðiːz ˈæpəlz ɑː ˈvɛri swiːt/", "These apples are very sweet and fresh.", "Estas manzanas son muy dulces y frescas.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "Sofia, is this your English dictionary?", "Sofía, ¿es este tu diccionario de inglés?", "so-FI-a, is dis yor IN-glish DIK-sho-ne-ri?"),
                DialogueLine("Sofia", "No, Profesor Miller. That is David's dictionary. His name is on the cover!", "No, Profesor Miller. Ese es el diccionario de David. ¡Su nombre está en la portada!", "nou, pro-FE-sor MI-ler. dat is DEI-vids DIK-sho-ne-ri. jis NEIM is on da KO-ver!")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a1_m6_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Laura es mujer. ¿Cómo decimos 'Laura está buscando SU teléfono (el de ella)'?",
                    audioTextEn = "Laura is looking for her phone",
                    promptEn = "Laura is looking for ___ phone.",
                    promptEs = "Laura está buscando su teléfono (de ella).",
                    options = listOf("her", "his", "their", "my"),
                    correctAnswer = "her",
                    explanationEs = "Como la dueña del teléfono es Laura (She - mujer), el posesivo único y exacto es 'her'."
                ),
                InteractiveExercise(
                    id = "a1_m6_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • Pedro es hombre. ¿Cómo decimos 'Pedro ama a SU mamá (la de él)'?",
                    audioTextEn = "Pedro loves his mother",
                    promptEn = "Pedro loves ___ mother.",
                    promptEs = "Pedro ama a su mamá (de él).",
                    options = listOf("his", "her", "our", "your"),
                    correctAnswer = "his",
                    explanationEs = "En inglés el posesivo depende del POSEEDOR (Pedro = hombre), por eso usamos 'his', aunque 'mother' sea mujer."
                ),
                InteractiveExercise(
                    id = "a1_m6_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Señalas VARIOS libros que tienes CERCA en tu mano: '___ libros son interesantes'",
                    audioTextEn = "These books are interesting",
                    promptEn = "___ books here in my hand are interesting.",
                    promptEs = "Estos libros aquí en mi mano son interesantes (Plural + Cerca).",
                    options = listOf("These", "This", "That", "Those"),
                    correctAnswer = "These",
                    explanationEs = "'These' se usa para plural (books) cuando están cerca ('here'). 'This' es solo para 1 objeto."
                ),
                InteractiveExercise(
                    id = "a1_m6_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Ordena la frase con Genitivo Sajón ('s): 'Ese es el carro de mi papá'",
                    audioTextEn = "That is my father's car",
                    promptEn = "Construye la oración:",
                    promptEs = "Ese es el carro de mi papá.",
                    options = listOf("That is", "my", "father's", "car"),
                    correctAnswer = "That is my father's car",
                    explanationEs = "En inglés ponemos primero al dueño + 's y luego el objeto: 'my father's car' (el carro de mi papá)."
                )
            )
        ),

        CefrUnitLesson(
            id = "a1_m7",
            level = CefrLevel.A1,
            moduleOrder = 7,
            schoolPeriodTag = "Módulo 7 • Grado 3° Primaria",
            titleEs = "Preposiciones (IN, ON, AT) y Preguntas WH- (Where, When, What, Who, Why)",
            titleEn = "Prepositions of Time & Place (IN, ON, AT) and WH- Questions",
            goalEs = "Usa el Triángulo del Profesor Miller (IN → ON → AT) y formula cualquier pregunta informativa.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: La Regla del Embudo IN → ON → AT",
            teacherBoardExplanationEs = "Para no dudar jamás entre IN, ON y AT, usa el embudo de precisión:\n1. IN (Grande / Cerrado): Meses, Años, Siglos, Ciudades y Países (`in July`, `in 2026`, `in Colombia`, `in the morning`).\n2. ON (Mediano / Superficies y Días): Días de la semana, fechas específicas y superficies (`on Monday`, `on May 5th`, `on the table`).\n3. AT (Punto Exacto): Horas del reloj y lugares exactos (`at 7:00 AM`, `at night`, `at home`, `at school`).",
            formulaTable = listOf(
                GrammarFormulaRow("IN + Meses / Años / Países", "in May | in 2025 | in Bogotá", "Tiempo grande o espacio cerrado", "IN = Dentro / Periodo amplio"),
                GrammarFormulaRow("ON + Días / Fechas / Mesas", "on Friday | on the desk", "Días y superficies", "ON = Sobre / Día específico"),
                GrammarFormulaRow("AT + Horas exactas / Puntos", "at 8:00 AM | at night | at home", "Hora exacta o punto fijo", "AT = Punto exacto en el reloj")
            ),
            commonMistakeWarningEs = "Nunca digas 'in Monday' ni 'on 7:00 o'clock'. Días siempre llevan ON ('on Monday') y horas del reloj siempre llevan AT ('at 7:00 o'clock').",
            vocabulary = listOf(
                VocabCard("The class starts at eight o'clock on Monday", "La clase empieza a las ocho en punto el lunes", "da KLAS starts at EIT o-KLOK on MON-dei", "/ðə ˈklɑːs stɑːts ət ˈeɪt əˈklɒk ɒn ˈmʌndeɪ/", "Remember! The class starts at eight o'clock on Monday.", "¡Recuerda! La clase empieza a las ocho en punto el lunes."),
                VocabCard("Where do you live?", "¿Dónde vives?", "UER du yu LIV?", "/weə duː juː ˈlɪv/", "Where do you live? I live in Medellin.", "¿Dónde vives? Vivo en Medellín."),
                VocabCard("Why are you studying English?", "¿Por qué estás estudiando inglés?", "UAI ar yu STA-di-ing IN-glish?", "/waɪ ɑː juː ˈstʌdiɪŋ ˈɪŋɡlɪʃ/", "Why are you studying English? Because I want to travel.", "¿Por qué estás estudiando inglés? Porque quiero viajar.")
            ),
            dialogueLines = listOf(
                DialogueLine("Student Mateo", "Profesor Miller, when is our English exam?", "Profesor Miller, ¿cuándo es nuestro examen de inglés?", "pro-FE-sor MI-ler, uen is aur IN-glish eg-ZAM?"),
                DialogueLine("Profesor Miller", "It is on Friday at nine o'clock in the morning, Mateo!", "¡Es el viernes a las nueve en punto de la mañana, Mateo!", "it is on FRAI-dei at NAIN o-KLOK in da MOR-ning, ma-TE-o!")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a1_m7_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • ¿Qué preposición va siempre antes de una HORA exacta del reloj (7:30 AM)?",
                    audioTextEn = "The train leaves at seven thirty",
                    promptEn = "The train leaves ___ 7:30 AM.",
                    promptEs = "El tren sale a las 7:30 AM (Hora exacta).",
                    options = listOf("at", "on", "in", "to"),
                    correctAnswer = "at",
                    explanationEs = "Las horas exactas del reloj siempre usan la preposición de punto exacto 'AT' ('at 7:30 AM')."
                ),
                InteractiveExercise(
                    id = "a1_m7_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • ¿Qué preposición va siempre antes de un DÍA de la semana (Friday)?",
                    audioTextEn = "We have sports class on Friday",
                    promptEn = "We have sports class ___ Friday.",
                    promptEs = "Tenemos clase de deportes el viernes (Día de la semana).",
                    options = listOf("on", "in", "at", "by"),
                    correctAnswer = "on",
                    explanationEs = "Todos los días de la semana llevan 'ON' ('on Monday', 'on Friday', 'on Sunday')."
                ),
                InteractiveExercise(
                    id = "a1_m7_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Si la respuesta es un LUGAR ('In the library'), ¿qué palabra WH- usamos para preguntar?",
                    audioTextEn = "Where are the students?",
                    promptEn = "___ are the students? — They are in the library.",
                    promptEs = "¿Dónde están los estudiantes? — Están en la biblioteca.",
                    options = listOf("Where", "When", "Who", "Why"),
                    correctAnswer = "Where",
                    explanationEs = "'Where' significa '¿Dónde?' (para lugares). 'When' es cuándo, 'Who' es quién y 'Why' es por qué."
                ),
                InteractiveExercise(
                    id = "a1_m7_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Ordena la pregunta: '¿Cuándo es tu cumpleaños?'",
                    audioTextEn = "When is your birthday?",
                    promptEn = "Arma la pregunta:",
                    promptEs = "¿Cuándo es tu cumpleaños?",
                    options = listOf("When", "is", "your", "birthday?"),
                    correctAnswer = "When is your birthday?",
                    explanationEs = "Fórmula WH-: [ Palabra WH- (When) + Verbo To Be (is) + Sujeto (your birthday)? ]."
                )
            )
        ),

        // =========================================================================
        // A2 EXTENDIDO (GRADOS 4° A 6° PRIMARIA • MÓDULOS 12 Y 13)
        // =========================================================================
        CefrUnitLesson(
            id = "a2_m5",
            level = CefrLevel.A2,
            moduleOrder = 5,
            schoolPeriodTag = "Módulo 12 • Grado 5°–6° Primaria",
            titleEs = "Pasado Continuo (Was/Were + -ing) vs. Pasado Simple (When & While)",
            titleEn = "Past Continuous vs. Past Simple (Interrupted Actions)",
            goalEs = "Narra historias combinando una acción larga en progreso (while + was/were -ing) y una acción corta que la interrumpió (when + past simple).",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: La Película (Acción Larga) y la Foto (Interrupción)",
            teacherBoardExplanationEs = "Cuando contamos una historia en pasado usamos dos tiempos juntos:\n1. LA ACCIÓN LARGA DE FONDO (Past Continuous: WAS / WERE + verbo-ING): 'I was studying' (Yo estaba estudiando). Va frecuentemente después de WHILE (Mientras).\n2. LA INTERRUPCIÓN CORTA (Past Simple): 'when the phone rang' (cuando el teléfono sonó). Va frecuentemente después de WHEN (Cuando).",
            formulaTable = listOf(
                GrammarFormulaRow("+ I was sleeping (Acción larga)", "when you called (Interrupción)", "Was/Were + -ING → WHEN + Pasado", "I/He/She/It WAS | You/We/They WERE"),
                GrammarFormulaRow("+ WHILE they were playing,", "it started to rain", "WHILE + Was/Were -ING", "While = Mientras (acción en progreso)")
            ),
            commonMistakeWarningEs = "Con 'They / We / You' nunca uses 'was'; usa siempre 'were': 'They were working' (Ellos estaban trabajando).",
            vocabulary = listOf(
                VocabCard("I was reading a book when you arrived", "Yo estaba leyendo un libro cuando llegaste", "ai uas RI-ding a BUK uen yu a-RAIVD", "/aɪ wəz ˈriːdɪŋ ə ˈbʊk wɛn juː əˈraɪvd/", "I was reading a book when you arrived at home.", "Estaba leyendo un libro cuando llegaste a casa."),
                VocabCard("While we were walking, it started to rain", "Mientras estábamos caminando, empezó a llover", "uail ui uer UO-king, it STAR-ted tu REIN", "/waɪl wiː wɜː ˈwɔːkɪŋ | ɪt ˈstɑːtɪd tə ˈreɪn/", "While we were walking in the park, it started to rain.", "Mientras caminábamos en el parque, empezó a llover.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "What were you doing yesterday at five o'clock, Valentina?", "¿Qué estabas haciendo ayer a las cinco en punto, Valentina?", "uat uer yu DU-ing YES-ter-dei at FAIV o-KLOK, va-len-TI-na?"),
                DialogueLine("Valentina", "I was practicing my English pronunciation when my mother arrived!", "¡Estaba practicando mi pronunciación de inglés cuando llegó mi mamá!", "ai uas PRAK-ti-sing mai IN-glish pro-nan-si-EI-shon uen mai MA-der a-RAIVD!")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a2_m5_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Completa la acción en progreso: 'Yo estaba cenando cuando llamaste'",
                    audioTextEn = "I was having dinner when you called",
                    promptEn = "I ___ dinner when you called.",
                    promptEs = "Yo estaba cenando cuando llamaste.",
                    options = listOf("was having", "were having", "had", "am having"),
                    correctAnswer = "was having",
                    explanationEs = "Para una acción en progreso en el pasado con 'I' usamos 'was + verbo-ing' ('was having')."
                ),
                InteractiveExercise(
                    id = "a2_m5_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • Elige la forma para sujeto plural 'They': 'Mientras ellos estaban jugando fútbol...'",
                    audioTextEn = "While they were playing soccer, it started to rain",
                    promptEn = "While they ___ soccer, it started to rain.",
                    promptEs = "Mientras ellos estaban jugando fútbol, empezó a llover.",
                    options = listOf("were playing", "was playing", "are playing", "played"),
                    correctAnswer = "were playing",
                    explanationEs = "Con 'They' (Ellos) el pasado continuo se forma obligatoriamente con 'were + verbo-ing' ('were playing')."
                ),
                InteractiveExercise(
                    id = "a2_m5_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Completa la acción corta que interrumpió después de WHEN: 'Ella estaba conduciendo cuando ___ el accidente'",
                    audioTextEn = "She was driving when she saw the accident",
                    promptEn = "She was driving when she ___ the accident.",
                    promptEs = "Ella estaba conduciendo cuando vio el accidente.",
                    options = listOf("saw", "was seeing", "see", "sees"),
                    correctAnswer = "saw",
                    explanationEs = "La acción puntual que ocurre de repente después de 'when' va en Pasado Simple ('saw' = vio)."
                ),
                InteractiveExercise(
                    id = "a2_m5_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Ordena la oración completa: 'Estábamos estudiando cuando sonó la campana'",
                    audioTextEn = "We were studying when the bell rang",
                    promptEn = "Construye la oración:",
                    promptEs = "Estábamos estudiando cuando sonó la campana.",
                    options = listOf("We were", "studying", "when", "the bell rang"),
                    correctAnswer = "We were studying when the bell rang",
                    explanationEs = "'We were studying' (acción larga en progreso) + 'when the bell rang' (interrupción en pasado simple)."
                )
            )
        ),

        CefrUnitLesson(
            id = "a2_m6",
            level = CefrLevel.A2,
            moduleOrder = 6,
            schoolPeriodTag = "Módulo 13 • Grado 6° Primaria",
            titleEs = "Pronombres Objeto (Me, Him, Her, Us, Them) y Adverbios de Modo (-ly / Well)",
            titleEn = "Object Pronouns & Adverbs of Manner (-ly vs. Irregulars)",
            goalEs = "Diferencia quién hace la acción (Sujeto: He/She/They) de quién recibe la acción (Objeto: Him/Her/Them) y describe cómo se hace algo.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: Sujeto (Antes del Verbo) vs. Objeto (Después del Verbo)",
            teacherBoardExplanationEs = "1. PRONOMBRES OBJETO: Van DESPUÉS del verbo o de una preposición (with, for, to):\n• I → ME | You → YOU | He → HIM | She → HER | It → IT | We → US | They → THEM.\n  Ejemplo: 'She called HIM' (Ella lo llamó a él). 'Come with US' (Ven con nosotros).\n2. ADVERBIOS DE MODO: Describen CÓMO ocurre un verbo y suelen terminar en -LY:\n• slow → slowly (lentamente) | clear → clearly (claramente)\n• ¡Irregulares clave de examen!: good → WELL (bien) | fast → FAST (rápido) | hard → HARD (duro).",
            formulaTable = listOf(
                GrammarFormulaRow("Sujeto + Verbo + OBJETO", "I know HER (a ella)", "She knows HIM (a él)", "They helped US (a nosotros)"),
                GrammarFormulaRow("Adjetivo vs. Adverbio", "He is a good driver", "He drives WELL (bien)", "She speaks English CLEARLY")
            ),
            commonMistakeWarningEs = "Nunca digas 'She speaks English good'. 'Good' es adjetivo (para cosas/personas); para describir el verbo 'speaks' usamos el adverbio 'WELL': 'She speaks English well'.",
            vocabulary = listOf(
                VocabCard("Can you help us with this exercise?", "¿Puedes ayudarnos con este ejercicio?", "kan yu JELP as uiz dis EK-ser-sais?", "/kæn juː ˈhɛlp ʌs wɪð ðɪs ˈɛksəsaɪz/", "Profesor Miller, can you help us with this exercise?", "Profesor Miller, ¿puede ayudarnos con este ejercicio?"),
                VocabCard("She speaks English very fluently and clearly", "Ella habla inglés muy fluida y claramente", "shi SPIKS IN-glish VE-ri FLU-ent-li and KLIR-li", "/ʃiː ˈspiːks ˈɪŋɡlɪʃ ˈvɛri ˈfluːəntli ənd ˈklɪəli/", "She practiced every day. Now she speaks English very fluently.", "Ella practicó todos los días. Ahora habla inglés con mucha fluidez.")
            ),
            dialogueLines = listOf(
                DialogueLine("Lucas", "Do you know Carlos and Andrea?", "¿Conoces a Carlos y Andrea?", "du yu NOU KAR-los and an-DRE-a?"),
                DialogueLine("Camila", "Yes! I work with them, and they speak English very well.", "¡Sí! Trabajo con ellos, y hablan inglés muy bien.", "yes! ai UORK uiz dem, and dei SPIK IN-glish VE-ri uel.")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "a2_m6_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Elige el pronombre objeto que va DESPUÉS del verbo para referirse a 'David' (él):",
                    audioTextEn = "Maria called him yesterday",
                    promptEn = "David is my friend. Maria called ___ yesterday.",
                    promptEs = "David es mi amigo. María lo llamó (a él) ayer.",
                    options = listOf("him", "he", "his", "her"),
                    correctAnswer = "him",
                    explanationEs = "Después del verbo ('called') nunca usamos el sujeto 'he'; usamos el pronombre objeto 'him' (a él)."
                ),
                InteractiveExercise(
                    id = "a2_m6_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • ¿Cómo decimos 'Ella canta muy BIEN' (modificando al verbo 'sings')?",
                    audioTextEn = "She sings very well",
                    promptEn = "She is a great artist. She sings very ___.",
                    promptEs = "Ella es una gran artista. Ella canta muy bien.",
                    options = listOf("well", "good", "goodly", "best"),
                    correctAnswer = "well",
                    explanationEs = "'Well' es el adverbio irregular de 'good'. Siempre que describimos CÓMO se hace un verbo ('sings'), usamos 'well'."
                ),
                InteractiveExercise(
                    id = "a2_m6_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Completa con el pronombre objeto para 'Nosotros' (We → Us):",
                    audioTextEn = "The teacher explained the lesson to us",
                    promptEn = "The teacher explained the lesson to ___.",
                    promptEs = "El profesor nos explicó la lección (a nosotros).",
                    options = listOf("us", "we", "our", "them"),
                    correctAnswer = "us",
                    explanationEs = "Después de la preposición 'to', el pronombre para 'nosotros' siempre es 'us' ('to us')."
                ),
                InteractiveExercise(
                    id = "a2_m6_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Ordena la oración: 'Por favor escucha cuidadosamente al profesor'",
                    audioTextEn = "Please listen carefully to the teacher",
                    promptEn = "Construye la oración:",
                    promptEs = "Por favor escucha cuidadosamente al profesor.",
                    options = listOf("Please", "listen", "carefully", "to the teacher"),
                    correctAnswer = "Please listen carefully to the teacher",
                    explanationEs = "'Carefully' (cuidadosamente) es el adverbio de modo formado a partir de 'careful + ly'."
                )
            )
        ),

        // =========================================================================
        // B1 EXTENDIDO (GRADOS 7° Y 8° BACHILLERATO • MÓDULOS 17 Y 18)
        // =========================================================================
        CefrUnitLesson(
            id = "b1_m4",
            level = CefrLevel.B1,
            moduleOrder = 4,
            schoolPeriodTag = "Módulo 17 • Grado 8° Bachillerato",
            titleEs = "Hábitos en el Pasado (Used to) y Present Perfect vs. Past Simple",
            titleEn = "Used To (Past Habits) & Present Perfect vs. Past Simple",
            goalEs = "Expresa lo que solías hacer antes ('I used to...') y distingue cuándo usar 'I went' vs. 'I have been'.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: 'Used to' y la Frontera del Tiempo",
            teacherBoardExplanationEs = "1. USED TO + VERBO BASE (Solía...): Se usa para hábitos o estados del pasado que YA NO ocurren hoy:\n• Afirmativo: 'I used to play video games every day' (Yo solía jugar...).\n• Negativo y Pregunta (con DID, pierde la -d): 'I didn't use to like coffee' / 'Did you use to live here?'.\n2. PAST SIMPLE vs. PRESENT PERFECT:\n• Si mencionas CUÁNDO ocurrió en un tiempo ya terminado (yesterday, in 2019, last week) → PAST SIMPLE ('I visited Paris in 2019').\n• Si hablas de experiencia de vida sin fecha o algo que sigue vigente (ever, never, already, yet, for, since) → PRESENT PERFECT ('I have visited Paris twice').",
            formulaTable = listOf(
                GrammarFormulaRow("+ I used to live here", "- I didn't use to eat fish", "? Did you use to play?", "Con Did/Didn't se escribe USE TO"),
                GrammarFormulaRow("Past Simple (Fecha cerrada)", "I saw him YESTERDAY", "Present Perfect (Abierto)", "I HAVE SEEN him three times")
            ),
            commonMistakeWarningEs = "En Examen de Estado: Si ves una fecha cerrada como 'in 2020' o 'last night', queda PROHIBIDO usar 'have/has'; debes elegir Pasado Simple.",
            vocabulary = listOf(
                VocabCard("I used to be afraid of speaking in public", "Yo solía tener miedo de hablar en público", "ai IUST tu bi a-FREID ov SPI-king in PA-blik", "/aɪ ˈjuːst tə biː əˈfreɪd əv ˈspiːkɪŋ ɪn ˈpʌblɪk/", "I used to be afraid of speaking in public, but now I enjoy it.", "Solía tener miedo de hablar en público, pero ahora lo disfruto."),
                VocabCard("Have you ever traveled abroad?", "¿Alguna vez has viajado al extranjero?", "jav yu E-ver TRA-veld a-BROD?", "/hæv juː ˈɛvə ˈtrævəld əˈbrɔːd/", "Have you ever traveled abroad? Yes, I went to Mexico last year.", "¿Alguna vez has viajado al extranjero? Sí, fui a México el año pasado.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "Did you use to study English when you were in primary school?", "¿Solías estudiar inglés cuando estabas en primaria?", "did yu IUS tu STA-di IN-glish uen yu uer in PRAI-ma-ri skul?"),
                DialogueLine("Sebastian", "I didn't use to practice much, but this year I have learned a lot!", "¡No solía practicar mucho, pero este año he aprendido muchísimo!", "ai DI-dent IUS tu PRAK-tis mach, bat dis YIR ai jav LERND a lot!")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b1_m4_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Hábito del pasado que ya cambió: 'Yo solía vivir en una ciudad pequeña'",
                    audioTextEn = "I used to live in a small town",
                    promptEn = "When I was a child, I ___ in a small town.",
                    promptEs = "Cuando era niño, yo solía vivir en un pueblo pequeño.",
                    options = listOf("used to live", "use to lived", "was used to living", "am used to live"),
                    correctAnswer = "used to live",
                    explanationEs = "Para un estado o hábito del pasado que terminó usamos 'used to + verbo base' ('used to live')."
                ),
                InteractiveExercise(
                    id = "b1_m4_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • Observa la fecha cerrada 'in 2021'. ¿Cuál es el único tiempo verbal válido?",
                    audioTextEn = "My sister graduated from university in twenty twenty-one",
                    promptEn = "My sister ___ from university in 2021.",
                    promptEs = "Mi hermana se graduó de la universidad en 2021 (Fecha terminada).",
                    options = listOf("graduated", "has graduated", "have graduated", "is graduating"),
                    correctAnswer = "graduated",
                    explanationEs = "Como 'in 2021' es un año terminado en el pasado, es obligatorio usar Pasado Simple ('graduated'), nunca Present Perfect."
                ),
                InteractiveExercise(
                    id = "b1_m4_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Negación con 'used to': 'A él no solía gustarle el brócoli'",
                    audioTextEn = "He didn't use to like broccoli",
                    promptEn = "He didn't ___ like broccoli when he was young.",
                    promptEs = "A él no solía gustarle el brócoli cuando era joven.",
                    options = listOf("use to", "used to", "using to", "uses to"),
                    correctAnswer = "use to",
                    explanationEs = "Como ya está el auxiliar negativo 'didn't', 'use to' va sin la '-d' final ('didn't use to')."
                ),
                InteractiveExercise(
                    id = "b1_m4_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Ordena la pregunta de experiencia de vida: '¿Alguna vez has visto nieve?'",
                    audioTextEn = "Have you ever seen snow?",
                    promptEn = "Construye la pregunta en Present Perfect:",
                    promptEs = "¿Alguna vez has visto nieve?",
                    options = listOf("Have you", "ever", "seen", "snow?"),
                    correctAnswer = "Have you ever seen snow?",
                    explanationEs = "En preguntas de experiencia en la vida usamos: [ Have/Has + Sujeto + EVER + Participio (seen) ]."
                )
            )
        ),

        CefrUnitLesson(
            id = "b1_m5",
            level = CefrLevel.B1,
            moduleOrder = 5,
            schoolPeriodTag = "Módulo 18 • Grado 8° Bachillerato",
            titleEs = "Cláusulas Relativas (Who, Which, Where, Whose) y Gerundio (-ing) vs. Infinitivo (to)",
            titleEn = "Relative Clauses & Verb Patterns (Gerund vs. Infinitive)",
            goalEs = "Une oraciones con precisión usando Who/Which/Whose y domina qué verbos exigen '-ing' y cuáles exigen 'to + verbo'.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: Conectores Relativos y Parejas Verbales",
            teacherBoardExplanationEs = "1. PRONOMBRES RELATIVOS (Clásico de la Parte 4 del Examen de Estado):\n• WHO → Solo para PERSONAS ('The doctor WHO helped me').\n• WHICH → Solo para COSAS o ANIMALES ('The computer WHICH I bought').\n• WHERE → Para LUGARES ('The school WHERE I study').\n• WHOSE → Para POSESIÓN ('cuyo/cuya': 'The student WHOSE project won').\n2. GERUNDIO (-ING) vs. INFINITIVO (TO + VERBO):\n• Verbos seguidos de -ING: enjoy, avoid, finish, mind, suggest, keep ('I enjoy reading').\n• Verbos seguidos de TO + VERBO: want, decide, hope, plan, promise, need ('She decided to study').",
            formulaTable = listOf(
                GrammarFormulaRow("WHO (Personas) | WHICH (Cosas)", "The girl WHO sings", "The book WHICH I read", "WHOSE = Cuyo/a (Posesión)"),
                GrammarFormulaRow("Verbo + -ING (enjoy / finish)", "I enjoy learning English", "Verbo + TO (decide / want)", "We decided to travel")
            ),
            commonMistakeWarningEs = "Después de 'enjoy', 'finish' o 'avoid', jamás uses 'to': decimos 'I enjoy playing' (Nunca 'I enjoy to play').",
            vocabulary = listOf(
                VocabCard("The engineer who designed this bridge is brilliant", "El ingeniero que diseñó este puente es brillante", "di en-yi-NIR ju di-ZAIND dis BRAYCH is BRI-liant", "/ði ˌɛndʒɪˈnɪə huː dɪˈzaɪnd ðɪs ˈbrɪdʒ ɪz ˈbrɪljənt/", "The engineer who designed this bridge won an award.", "El ingeniero que diseñó este puente ganó un premio."),
                VocabCard("She enjoys practicing English every morning", "Ella disfruta practicar inglés todas las mañanas", "shi en-YOIS PRAK-ti-sing IN-glish E-vri MOR-ning", "/ʃiː ɪnˈdʒɔɪz ˈpræktɪsɪŋ ˈɪŋɡlɪʃ ˈɛvri ˈmɔːnɪŋ/", "She enjoys practicing English every morning with audio.", "Ella disfruta practicar inglés todas las mañanas con audio.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "Daniela, who is the writer whose book you are reading?", "Daniela, ¿quién es el escritor cuyo libro estás leyendo?", "da-NIE-la, ju is da RAI-ter juz BUK yu ar RI-ding?"),
                DialogueLine("Daniela", "It is Gabriel Garcia Marquez, who wrote One Hundred Years of Solitude!", "¡Es Gabriel García Márquez, quien escribió Cien Años de Soledad!", "it is ga-BRIEL gar-SI-a MAR-kez, ju ROUT uan JAN-dred yirs ov SO-li-tud!")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b1_m5_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • El antecedente es una PERSONA ('The teacher'). ¿Qué pronombre relativo corresponde?",
                    audioTextEn = "The teacher who taught us English is Profesor Miller",
                    promptEn = "The teacher ___ taught us English is Profesor Miller.",
                    promptEs = "El profesor que nos enseñó inglés es el Profesor Miller.",
                    options = listOf("who", "which", "where", "whose"),
                    correctAnswer = "who",
                    explanationEs = "'The teacher' es una persona y realiza la acción ('taught'), por lo que el pronombre relativo exacto es 'who'."
                ),
                InteractiveExercise(
                    id = "b1_m5_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • El verbo 'enjoy' (disfrutar) exige siempre la siguiente forma verbal:",
                    audioTextEn = "Many students enjoy learning with interactive games",
                    promptEn = "Many students enjoy ___ with interactive games.",
                    promptEs = "Muchos estudiantes disfrutan aprender con juegos interactivos.",
                    options = listOf("learning", "to learn", "learn", "learned"),
                    correctAnswer = "learning",
                    explanationEs = "Los verbos 'enjoy', 'finish', 'avoid' y 'mind' van siempre seguidos de Gerundio (-ing): 'enjoy learning'."
                ),
                InteractiveExercise(
                    id = "b1_m5_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Indica POSESIÓN ('cuyo/cuya'): 'La mujer ___ carro fue robado llamó a la policía'",
                    audioTextEn = "The woman whose car was stolen called the police",
                    promptEn = "The woman ___ car was stolen called the police.",
                    promptEs = "La mujer cuyo carro fue robado llamó a la policía.",
                    options = listOf("whose", "who", "which", "whom"),
                    correctAnswer = "whose",
                    explanationEs = "Cuando después del espacio hay un sustantivo poseído ('car'), usamos siempre el relativo posesivo 'whose' (cuyo/cuya)."
                ),
                InteractiveExercise(
                    id = "b1_m5_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Ordena la oración con 'decide + to': 'Ellos decidieron estudiar para el examen'",
                    audioTextEn = "They decided to study for the exam",
                    promptEn = "Construye la oración:",
                    promptEs = "Ellos decidieron estudiar para el examen.",
                    options = listOf("They", "decided", "to study", "for the exam"),
                    correctAnswer = "They decided to study for the exam",
                    explanationEs = "El verbo 'decide' exige siempre infinitivo con 'to': 'decided to study'."
                )
            )
        ),

        // =========================================================================
        // B2 EXTENDIDO (GRADOS 9° Y 10° BACHILLERATO • MÓDULOS 20 Y 21)
        // =========================================================================
        CefrUnitLesson(
            id = "b2_m2",
            level = CefrLevel.B2,
            moduleOrder = 2,
            schoolPeriodTag = "Módulo 20 • Grado 9°–10° Bachillerato",
            titleEs = "Reported Speech: Cómo Reportar Declaraciones, Preguntas y Órdenes",
            titleEn = "Reported Speech (Backshift of Tenses, Questions & Commands)",
            goalEs = "Domina la regla del retroceso temporal (Backshift) al contar lo que otra persona dijo.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: La Máquina del Tiempo del Reported Speech",
            teacherBoardExplanationEs = "Cuando reportamos en pasado ('She said that...' / 'He told me that...'), todos los verbos retroceden un escalón hacia el pasado:\n• Present Simple ('I work') → Past Simple ('She said she WORKED').\n• Present Continuous ('I am working') → Past Continuous ('She said she WAS WORKING').\n• Past Simple / Present Perfect → Past Perfect ('HAD + participio').\n• Will → WOULD | Can → COULD.\n• En PREGUNTAS REPORTADAS con 'asked if', el orden vuelve a ser AFIRMATIVO (Sujeto + Verbo, sin auxiliar do/did): 'He asked me where I lived' (Nunca 'where did I live').",
            formulaTable = listOf(
                GrammarFormulaRow("\"I am ready\" →", "She said (that) she WAS ready", "Am/Is → Was | Are → Were", "Retroceso a pasado"),
                GrammarFormulaRow("\"I will call you\" →", "He told me he WOULD call me", "Will → Would | Can → Could", "Told + persona (told me)"),
                GrammarFormulaRow("\"Where do you live?\" →", "She asked where I LIVED", "Orden de oración normal (Sujeto+Verbo)", "Sin signo ? ni auxiliar do/did")
            ),
            commonMistakeWarningEs = "Diferencia entre SAY y TELL: 'Said' no lleva persona directa ('She said that...'), mientras que 'Told' SIEMPRE exige la persona ('She told ME that...').",
            vocabulary = listOf(
                VocabCard("She told me that she had already finished the report", "Ella me dijo que ya había terminado el reporte", "shi TOLD mi dat shi jad ol-RE-di FI-nisht da ri-PORT", "/ʃiː ˈtəʊld miː ðæt ʃiː hæd ɔːlˈrɛdi ˈfɪnɪʃt ðə rɪˈpɔːt/", "She told me that she had already finished the financial report.", "Ella me dijo que ya había terminado el reporte financiero."),
                VocabCard("He asked me if I would attend the conference", "Él me preguntó si yo asistiría a la conferencia", "ji ASKT mi if ai uud a-TEND da KON-fe-rens", "/hiː ˈɑːskt miː ɪf aɪ wʊd əˈtɛnd ðə ˈkɒnfərəns/", "The director asked me if I would attend the conference.", "El director me preguntó si asistiría a la conferencia.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "What did the coordinator tell you about the state exam?", "¿Qué te dijo el coordinador sobre el examen de estado?", "uat did da kou-or-di-NEI-tor TEL yu a-BAUT da STEIT eg-ZAM?"),
                DialogueLine("Natalia", "He told us that the exam would be in August and asked if we were ready!", "¡Nos dijo que el examen sería en agosto y preguntó si estábamos listos!", "ji TOLD as dat di eg-ZAM uud bi in O-gast and ASKT if ui uer RE-di!")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b2_m2_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Cita directa: \"I will help you\". ¿Cómo queda en Reported Speech ('He said that...')?",
                    audioTextEn = "He said that he would help me",
                    promptEn = "Direct: \"I will help you.\" → He said that he ___ me.",
                    promptEs = "Él dijo que él me ayudaría (Will retrocede a Would).",
                    options = listOf("would help", "will help", "can help", "helped"),
                    correctAnswer = "would help",
                    explanationEs = "En Reported Speech, el auxiliar de futuro 'will' siempre retrocede a 'would' ('would help')."
                ),
                InteractiveExercise(
                    id = "b2_m2_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • Pregunta reportada: \"Where do you work?\" → 'She asked me where ___'",
                    audioTextEn = "She asked me where I worked",
                    promptEn = "Direct: \"Where do you work?\" → She asked me where ___.",
                    promptEs = "Ella me preguntó dónde trabajaba yo.",
                    options = listOf("I worked", "did I work", "do I work", "I work"),
                    correctAnswer = "I worked",
                    explanationEs = "En preguntas reportadas eliminamos el auxiliar 'do/did' y usamos orden Sujeto + Verbo en pasado: 'where I worked'."
                ),
                InteractiveExercise(
                    id = "b2_m2_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Hay una persona objeto ('us' = a nosotros) después del verbo. ¿Usamos 'said' o 'told'?",
                    audioTextEn = "The teacher told us that the class was important",
                    promptEn = "The teacher ___ us that the class was important.",
                    promptEs = "El profesor nos dijo (a nosotros) que la clase era importante.",
                    options = listOf("told", "said", "spoke", "talked"),
                    correctAnswer = "told",
                    explanationEs = "Siempre que aparece el receptor directo ('me, us, him, her') inmediatamente después del verbo, usamos 'told' ('told us')."
                ),
                InteractiveExercise(
                    id = "b2_m2_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Ordena el reporte de una orden con 'told + to': 'El médico me dijo que descansara'",
                    audioTextEn = "The doctor told me to rest",
                    promptEn = "Construye la oración:",
                    promptEs = "El médico me dijo que descansara.",
                    options = listOf("The doctor", "told", "me", "to rest"),
                    correctAnswer = "The doctor told me to rest",
                    explanationEs = "Las órdenes o consejos se reportan con la fórmula: [ told / asked + persona + TO + verbo base ]."
                )
            )
        ),

        CefrUnitLesson(
            id = "b2_m3",
            level = CefrLevel.B2,
            moduleOrder = 3,
            schoolPeriodTag = "Módulo 21 • Grado 10° Bachillerato",
            titleEs = "Modales Perfectos (Must have / Should have / Might have) y Wish / If Only",
            titleEn = "Past Modals of Deduction, Regret & Wish / If Only",
            goalEs = "Haz deducciones lógicas sobre el pasado ('Debe haber llovido'), expresa arrepentimientos ('Debería haber estudiado') y deseos ('Ojalá supiera').",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: Deducción y Arrepentimiento en el Pasado",
            teacherBoardExplanationEs = "1. MODALES EN EL PASADO [ MODAL + HAVE + PASADO PARTICIPIO ]:\n• MUST HAVE + participio = Certeza lógica positiva ('The street is wet; it MUST HAVE rained' = Debe haber llovido).\n• CAN'T HAVE + participio = Certeza lógica negativa ('He CAN'T HAVE seen me' = Es imposible que me haya visto).\n• SHOULD HAVE + participio = Consejo o arrepentimiento ('I SHOULD HAVE studied harder' = Debería haber estudiado más).\n2. ESTRUCTURA WISH / IF ONLY (Ojalá):\n• Deseo sobre el PRESENTE → Wish + PAST SIMPLE ('I wish I KNEW the answer' = Ojalá supiera la respuesta ahora).\n• Arrepentimiento sobre el PASADO → Wish + PAST PERFECT ('I wish I HAD COME earlier' = Ojalá hubiera venido antes).",
            formulaTable = listOf(
                GrammarFormulaRow("MUST HAVE + Participio", "99% seguro de que ocurrió", "CAN'T HAVE + Participio", "99% seguro de que NO ocurrió"),
                GrammarFormulaRow("SHOULD HAVE + Participio", "Debería haberlo hecho (crítica)", "MIGHT HAVE + Participio", "Quizás ocurrió (50% duda)"),
                GrammarFormulaRow("I wish + Past Simple (Hoy)", "I wish I spoke French now", "I wish + Had + Participio (Ayer)", "I wish I had studied yesterday")
            ),
            commonMistakeWarningEs = "Después de 'must have / should have / could have', el verbo SIEMPRE va en Pasado Participio ('should have GONE', nunca 'should have went').",
            vocabulary = listOf(
                VocabCard("You should have backed up your files before the update", "Deberías haber respaldado tus archivos antes de la actualización", "yu SHUD jav BAKT ap yor FAILZ bi-FOR di ap-DEIT", "/juː ˈʃʊd həv ˈbækt ʌp jɔː ˈfaɪlz bɪˈfɔː ði ʌpˈdeɪt/", "You should have backed up your files before the system update.", "Deberías haber respaldado tus archivos antes de la actualización del sistema."),
                VocabCard("I wish I had started learning with Profesor Miller earlier", "Ojalá hubiera empezado a aprender con el Profesor Miller antes", "ai UISH ai jad STAR-ted LER-ning uiz pro-FE-sor MI-ler ER-li-er", "/aɪ ˈwɪʃ aɪ hæd ˈstɑːtɪd ˈlɜːnɪŋ wɪð prəˈfɛsə ˈmɪlə ˈɜːlɪə/", "I wish I had started learning with Profesor Miller earlier!", "¡Ojalá hubiera empezado a aprender con el Profesor Miller antes!")
            ),
            dialogueLines = listOf(
                DialogueLine("Santiago", "I failed the test because I didn't review the formulas.", "Perdí el examen porque no repasé las fórmulas.", "ai FEILD da test bi-KOZ ai DI-dent ri-VIU da FOR-miu-las."),
                DialogueLine("Profesor Miller", "You should have reviewed the formula table, Santiago! Now let's master it together.", "¡Deberías haber repasado la tabla de fórmulas, Santiago! Ahora dominémosla juntos.", "yu SHUD jav ri-VIUD da FOR-miu-la TEI-bol, san-TIA-go!")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "b2_m3_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Deducción 99% segura en pasado: 'Las luces están apagadas; ellos deben haberse ido a casa'",
                    audioTextEn = "The lights are off; they must have gone home",
                    promptEn = "The lights are off and the door is locked. They ___ home.",
                    promptEs = "Las luces están apagadas. Ellos deben haberse ido a casa.",
                    options = listOf("must have gone", "should go", "must go", "can't have go"),
                    correctAnswer = "must have gone",
                    explanationEs = "Para una deducción lógica casi segura sobre algo que ya pasó usamos 'must have + participio' ('must have gone')."
                ),
                InteractiveExercise(
                    id = "b2_m3_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • Arrepentimiento sobre ayer: 'Debería haberte llamado anoche, lo siento'",
                    audioTextEn = "I should have called you last night",
                    promptEn = "I am sorry. I ___ you last night.",
                    promptEs = "Lo siento. Debería haberte llamado anoche.",
                    options = listOf("should have called", "must call", "should call", "would call"),
                    correctAnswer = "should have called",
                    explanationEs = "'Should have + participio' expresa algo que era lo correcto hacer en el pasado pero no se hizo."
                ),
                InteractiveExercise(
                    id = "b2_m3_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Deseo sobre el PRESENTE: 'Ojalá yo tuviera más tiempo libre hoy'",
                    audioTextEn = "I wish I had more free time today",
                    promptEn = "I am very busy right now. I wish I ___ more free time today.",
                    promptEs = "Estoy muy ocupado ahora. Ojalá tuviera más tiempo libre hoy.",
                    options = listOf("had", "have", "will have", "would have"),
                    correctAnswer = "had",
                    explanationEs = "Para desear que el PRESENTE fuera distinto, después de 'I wish' usamos Pasado Simple ('I wish I had')."
                ),
                InteractiveExercise(
                    id = "b2_m3_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Ordena el arrepentimiento sobre el pasado: 'Ojalá hubiera escuchado tu consejo'",
                    audioTextEn = "I wish I had listened to your advice",
                    promptEn = "Construye la oración:",
                    promptEs = "Ojalá hubiera escuchado tu consejo.",
                    options = listOf("I wish", "I had", "listened", "to your advice"),
                    correctAnswer = "I wish I had listened to your advice",
                    explanationEs = "Para arrepentimientos del pasado usamos: [ I wish + Sujeto + HAD + Participio ]."
                )
            )
        ),

        // =========================================================================
        // C1 EXTENDIDO (GRADO 11°, EXAMEN DE ESTADO SABER 11 / ICFES, CAMBRIDGE & IELTS • MÓDULOS 23 Y 24)
        // =========================================================================
        CefrUnitLesson(
            id = "c1_m2",
            level = CefrLevel.C1,
            moduleOrder = 2,
            schoolPeriodTag = "Módulo 23 • Grado 11° & Certificación C1",
            titleEs = "Oraciones Hendidas (What... is / It is... that), Subjuntivo y Condicionales Mixtos",
            titleEn = "Cleft Sentences, Mandative Subjunctive & Mixed Conditionals",
            goalEs = "Domina las 3 estructuras sintácticas de mayor puntaje en ensayos académicos C1 y exámenes internacionales.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: Sintaxis de Élite C1",
            teacherBoardExplanationEs = "1. SUBJUNTIVO MANDATIVO FORMAL: Después de verbos o adjetivos de exigencia (`suggest, recommend, insist, demand, it is essential / vital that...`), el verbo siguiente va SIEMPRE en FORMA BASE pura para todos los sujetos (incluso He/She/It, sin -s, o usando 'be'):\n• 'The committee recommended that she BE appointed' / 'It is vital that he ATTEND the briefing'.\n2. CONDIDENTAL MIXTO (Pasado → Presente): Cuando una decisión del pasado (`If + had + participio`) tiene una consecuencia hoy (`would + verbo base NOW`):\n• 'If I had accepted that scholarship in 2022, I WOULD BE studying in London right now'.\n3. ORACIONES HENDIDAS (Clefts): 'What distinguishes top performers is their disciplined consistency'.",
            formulaTable = listOf(
                GrammarFormulaRow("Subjuntivo: It is vital that...", "she BE informed immediately", "he ATTEND (sin -s)", "Verbo base puro tras demand/insist/vital"),
                GrammarFormulaRow("Condicional Mixto (Ayer → Hoy)", "If I HAD SAVED money (ayer),", "I WOULD BE rich now (hoy)", "If + Had Participio → Would + Base Now")
            ),
            commonMistakeWarningEs = "En el Subjuntivo C1 de exámenes TOEFL/IELTS: 'The doctor insisted that he TAKE the medicine' (Nunca 'takes' ni 'took').",
            vocabulary = listOf(
                VocabCard("It is imperative that every candidate master these syntactic structures", "Es imperativo que cada candidato domine estas estructuras sintácticas", "it is im-PE-ra-tiv dat E-vri KAN-di-deit MAS-ter diis sin-TAK-tik STRAK-churs", "/ɪt ɪz ɪmˈpɛrətɪv ðæt ˈɛvri ˈkændɪdeɪt ˈmɑːstə ðiːz sɪnˈtæktɪk ˈstrʌktʃəz/", "It is imperative that every candidate master these structures before the exam.", "Es imperativo que cada candidato domine estas estructuras antes del examen."),
                VocabCard("What ultimately determines academic excellence is deliberate daily practice", "Lo que en última instancia determina la excelencia académica es la práctica diaria deliberada", "uat AL-ti-mat-li di-TER-mins a-ka-DE-mik EK-se-lens is di-LI-be-rat DEI-li PRAK-tis", "/wɒt ˈʌltɪmətli dɪˈtɜːmɪnz ˌækəˈdɛmɪk ˈɛksələns ɪz dɪˈlɪbərət ˈdeɪli ˈpræktɪs/", "What ultimately determines academic excellence is deliberate daily practice.", "Lo que determina la excelencia académica es la práctica diaria deliberada.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "If you had not trained your reaction time, how would you feel facing the state exam today?", "Si no hubieras entrenado tu tiempo de reacción, ¿cómo te sentirías enfrentando hoy el examen de estado?", "if yu jad not TREIND yor ri-AK-shon taim, jau uud yu FIL FEI-sing da STEIT eg-ZAM tu-DEI?"),
                DialogueLine("Valeria (Grado 11°)", "Had I not practiced with your method, Profesor Miller, I would not feel this confident right now!", "¡De no haber practicado con su método, Profesor Miller, no me sentiría tan segura ahora mismo!", "jad ai not PRAK-tist uiz yor ME-zod, pro-FE-sor MI-ler, ai uud not FIL dis KON-fi-dent rait nau!")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "c1_m2_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Subjuntivo Formal tras 'It is essential that...': Elige la forma para 'the director' (3ra persona):",
                    audioTextEn = "It is essential that the director approve the budget today",
                    promptEn = "It is essential that the director ___ the budget today.",
                    promptEs = "Es esencial que el director apruebe el presupuesto hoy.",
                    options = listOf("approve", "approves", "approved", "approving"),
                    correctAnswer = "approve",
                    explanationEs = "En el Subjuntivo Mandativo ('It is essential/vital that...'), el verbo va en forma base pura SIN '-s' ('approve'), incluso con 'he/she/the director'."
                ),
                InteractiveExercise(
                    id = "c1_m2_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • Condicional Mixto (Causa en el pasado → Resultado HOY 'right now'):",
                    audioTextEn = "If she had taken the flight last night, she would be in Madrid right now",
                    promptEn = "If she had taken the flight last night, she ___ in Madrid right now.",
                    promptEs = "Si ella hubiera tomado el vuelo anoche, estaría en Madrid ahora mismo.",
                    options = listOf("would be", "would have been", "will be", "was"),
                    correctAnswer = "would be",
                    explanationEs = "Como el resultado ocurre AHORA MISMO ('right now'), combinamos la condición pasada ('If she had taken') con resultado presente ('would be')."
                ),
                InteractiveExercise(
                    id = "c1_m2_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Oración Hendida (Wh- Cleft) para enfatizar en un ensayo C1:",
                    audioTextEn = "What we need to reform is the assessment methodology",
                    promptEn = "___ we need to reform is the assessment methodology.",
                    promptEs = "Lo que necesitamos reformar es la metodología de evaluación.",
                    options = listOf("What", "That", "Which", "Who"),
                    correctAnswer = "What",
                    explanationEs = "Las oraciones hendidas de enfoque se inician con 'What + Sujeto + Verbo + is/was...' ('What we need... is...')."
                ),
                InteractiveExercise(
                    id = "c1_m2_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Construye la cláusula de subjuntivo: 'La junta insistió en que él estuviera presente'",
                    audioTextEn = "The board insisted that he be present",
                    promptEn = "Arma la oración C1:",
                    promptEs = "La junta insistió en que él estuviera presente.",
                    options = listOf("The board", "insisted", "that he", "be present"),
                    correctAnswer = "The board insisted that he be present",
                    explanationEs = "Tras 'insisted that', el verbo To Be se mantiene en su forma base pura 'be' ('that he be present')."
                )
            )
        ),

        CefrUnitLesson(
            id = "c1_m3",
            level = CefrLevel.C1,
            moduleOrder = 3,
            schoolPeriodTag = "Módulo 24 • Grado 11° & Examen de Estado",
            titleEs = "Simulacro Examen de Estado (Saber 11 / ICFES, Cambridge & IELTS): Conectores e Inferencia",
            titleEn = "State Exam Mastery: Discourse Markers, Critical Reading & Cloze Accuracy",
            goalEs = "Resuelve las preguntas de alto puntaje de los Exámenes de Estado usando conectores de contraste, concesión y consecuencia.",
            teacherBoardTitleEs = "Pizarrón del Profesor Miller: La Matriz de Conectores de Examen de Estado",
            teacherBoardExplanationEs = "El 40% del éxito en la prueba de lectura crítica y gramática de los Exámenes de Estado (Saber 11, Cambridge, IELTS) depende de distinguir la sintaxis exacta de los conectores:\n1. CONCESIÓN + SUSTANTIVO / -ING: `DESPITE` / `IN SPITE OF` / `NOTWITHSTANDING` van seguidos de un SUSTANTIVO o verbo en -ING (Nunca de Sujeto + Verbo conjugado): 'Despite the rain...' (¡'Despite' NUNCA lleva 'of'!).\n2. CONCESIÓN + CLÁUSULA (Sujeto + Verbo): `ALTHOUGH` / `EVEN THOUGH` / `WHEREAS` van seguidos de Sujeto + Verbo: 'Although it was raining...'.\n3. CONSECUENCIA FORMAL: `THEREFORE` / `CONSEQUENTLY` / `THUS` (Por consiguiente / Por lo tanto).",
            formulaTable = listOf(
                GrammarFormulaRow("DESPITE / IN SPITE OF + Sustantivo/-ing", "Despite the difficulty, he won", "Nunca digas 'Despite of'", "Seguido de nombre o -ing"),
                GrammarFormulaRow("ALTHOUGH / EVEN THOUGH + Sujeto+Verbo", "Although it was raining, he won", "Seguido de oración completa", "Conector de cláusula"),
                GrammarFormulaRow("HOWEVER / CONSEQUENTLY + ,", "Sin embargo, / Por consiguiente,", "Siempre seguidos de coma", "Transición académica")
            ),
            commonMistakeWarningEs = "Pregunta fija de Examen de Estado: Si después del espacio hay solo un sustantivo ('___ the heavy traffic'), elige 'Despite' o 'In spite of'. Si hay Sujeto + Verbo ('___ the traffic was heavy'), elige 'Although'.",
            vocabulary = listOf(
                VocabCard("Despite the economic challenges, the initiative succeeded", "A pesar de los desafíos económicos, la iniciativa tuvo éxito", "dis-PAIT di i-ko-NO-mik CHA-len-yes, di i-NI-sha-tiv sak-SI-ded", "/dɪˈspaɪt ði ˌiːkəˈnɒmɪk ˈtʃælɪndʒɪz | ði ɪˈnɪʃətɪv səkˈsiːdɪd/", "Despite the economic challenges, the educational initiative succeeded.", "A pesar de los desafíos económicos, la iniciativa educativa tuvo éxito."),
                VocabCard("Although the exam was demanding, our students achieved top scores", "Aunque el examen fue exigente, nuestros estudiantes lograron puntajes máximos", "ol-DOU di eg-ZAM uas di-MAN-ding, aur STU-dents a-CHIVD top SKORS", "/ɔːlˈðəʊ ði ɪɡˈzæm wəz dɪˈmɑːndɪŋ | ˈaʊə ˈstjuːdənts əˈtʃiːvd ˈtɒp skɔːz/", "Although the exam was demanding, our students achieved top scores.", "Aunque el examen fue exigente, nuestros estudiantes lograron los mejores puntajes.")
            ),
            dialogueLines = listOf(
                DialogueLine("Profesor Miller", "Class, look at the phrase 'the complexity of the text'. Is it a noun phrase or a full clause with a conjugated verb?", "Clase, miren la frase 'la complejidad del texto'. ¿Es una frase nominal o una oración con verbo conjugado?", "klas, luk at da freiz 'da kom-PLEK-si-ti ov da tekst'..."),
                DialogueLine("Andres (Grado 11°)", "It is a noun phrase, Profesor Miller! Therefore, we must use 'Despite' and never 'Although'.", "¡Es una frase nominal, Profesor Miller! Por consiguiente, debemos usar 'Despite' y nunca 'Although'.", "it is a NAUN freiz, pro-FE-sor MI-ler! DER-for, ui mast ius DIS-pait...")
            ),
            exercises = listOf(
                InteractiveExercise(
                    id = "c1_m3_e1",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "1/4 • Pregunta de Examen de Estado: Después del espacio solo hay un sustantivo ('the heavy rain'). ¿Cuál es correcto?",
                    audioTextEn = "Despite the heavy rain, the match continued",
                    promptEn = "___ the heavy rain, the match continued as scheduled.",
                    promptEs = "A pesar de la fuerte lluvia, el partido continuó según lo programado.",
                    options = listOf("Despite", "Although", "Even though", "However"),
                    correctAnswer = "Despite",
                    explanationEs = "Como 'the heavy rain' es un sustantivo (no tiene verbo conjugado), la única opción gramaticalmente válida es la preposición 'Despite'."
                ),
                InteractiveExercise(
                    id = "c1_m3_e2",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "2/4 • Ahora después del espacio hay Sujeto + Verbo ('it was raining heavily'). ¿Cuál conector aplica?",
                    audioTextEn = "Although it was raining heavily, the match continued",
                    promptEn = "___ it was raining heavily, the match continued.",
                    promptEs = "Aunque estaba lloviendo fuertemente, el partido continuó.",
                    options = listOf("Although", "Despite", "In spite of", "Because of"),
                    correctAnswer = "Although",
                    explanationEs = "Como sigue una cláusula completa con Sujeto ('it') + Verbo ('was raining'), debemos usar la conjunción 'Although'."
                ),
                InteractiveExercise(
                    id = "c1_m3_e3",
                    kind = ExerciseKind.MULTIPLE_CHOICE,
                    questionEs = "3/4 • Conector de CONSECUENCIA lógica ('Por consiguiente'): 'Los datos eran incompletos; ___, el estudio fue pospuesto'",
                    audioTextEn = "The data were incomplete; consequently, the study was postponed",
                    promptEn = "The data were incomplete; ___, the study was postponed.",
                    promptEs = "Los datos estaban incompletos; por consiguiente, el estudio fue pospuesto.",
                    options = listOf("consequently", "nevertheless", "whereas", "despite"),
                    correctAnswer = "consequently",
                    explanationEs = "'Consequently' (Por consiguiente / Como resultado) introduce el efecto directo de que los datos estuvieran incompletos."
                ),
                InteractiveExercise(
                    id = "c1_m3_e4",
                    kind = ExerciseKind.WORD_BLOCKS,
                    questionEs = "4/4 • Construye la cláusula de participio C1: 'Habiendo completado el curso, ella aprobó el examen de estado'",
                    audioTextEn = "Having completed the course she passed the state exam",
                    promptEn = "Arma la oración de nivel C1:",
                    promptEs = "Habiendo completado el curso, ella aprobó el examen de estado.",
                    options = listOf("Having completed", "the course", "she passed", "the state exam"),
                    correctAnswer = "Having completed the course she passed the state exam",
                    explanationEs = "'Having + pasado participio' ('Having completed') expresa con elegancia C1 una acción que ocurrió antes de la acción principal."
                )
            )
        )
    )
}
