package com.example.data

enum class SpeakingDomain(val label: String) {
    CONNECTED_SPEECH("Connected Speech & Linking"),
    PHONOLOGICAL_TRAPS("Phonological Traps"),
    TOEFL_ACADEMIC("TOEFL Academic Synthesis"),
    IELTS_PART3("IELTS Part 3 Abstract")
}

data class SpeakingDrill(
    val id: String,
    val domain: SpeakingDomain,
    val targetSentence: String,
    val prosodicChunks: String,
    val ipa: String,
    val coachFocus: String,
    val l1TrapDiagnostic: String,
    val targetKeywords: List<String>
)

data class WritingPrompt(
    val id: String,
    val examType: String,
    val domain: String,
    val promptText: String,
    val targetStructures: List<String>,
    val keyCollocations: List<String>,
    val band9ModelParagraph: String
)

enum class GrammarCategory(val label: String) {
    NEGATIVE_INVERSION("Negative & Restrictive Inversions"),
    COUNTERFACTUAL("Counterfactual Subjunctives"),
    CLEFT_EMPHASIS("Cleft & Pseudo-Cleft Emphasis"),
    PARTICIPLE_NOMINAL("Participle Clauses & Nominalization"),
    EPISTEMIC_HEDGING("Epistemic Hedging & Concession")
}

data class GrammarDrill(
    val id: String,
    val category: GrammarCategory,
    val b2BaseSentence: String,
    val instruction: String,
    val targetC2Sentence: String,
    val acceptableVariants: List<String>,
    val requiredTrigger: String,
    val socraticDiagnostic: String,
    val ipaChunk: String,
    val isProcedural: Boolean = false
)

data class ListeningDecoderItem(
    val id: String,
    val domain: String,
    val fullSentence: String,
    val clozeTemplate: String,
    val missingPhrase: String,
    val connectedSpeechIpa: String,
    val blendingExplanation: String
)

data class LexicalUpgradeItem(
    val id: String,
    val domain: String,
    val b2Sentence: String,
    val b2WeakTarget: String,
    val c1AcademicUpgrade: String,
    val c2NuancedUpgrade: String,
    val c2FullModelSentence: String,
    val ipa: String,
    val collocationNote: String
)

object CuratedCorpus {

    val speakingDrills: List<SpeakingDrill> = listOf(
        SpeakingDrill(
            id = "spk_01",
            domain = SpeakingDomain.CONNECTED_SPEECH,
            targetSentence = "Not only does cognitive load theory stipulate that working memory is finite, but it also necessitates progressive disclosure.",
            prosodicChunks = "Not_only | does ˈcognitive ˈload theory ˈstipulate | that ˈworking ˈmemory is ˈfinite, | but_it_also neˈcessitates | proˈgressive disˈclosure.",
            ipa = "/nɒt‿ˈəʊnli dəz ˈkɒɡnətɪv ˈləʊd ˌθɪəri ˈstɪpjʊleɪt ðət ˈwɜːkɪŋ ˈmɛməri ɪz ˈfaɪnaɪt | bət‿ɪt‿ˈɔːlsəʊ nɪˈsɛsɪteɪts prəˈɡrɛsɪv dɪsˈkləʊʒə/",
            coachFocus = "Catenation across 'Not_only' and 'but_it_also'; reduce 'does' and 'that' to weak schwa forms /dəz/ and /ðət/.",
            l1TrapDiagnostic = "Watch for epenthetic /e/ before 'stipulate' (/e/stipulate) and avoid full vowel /ɒ/ in 'progressive' (/prə/).",
            targetKeywords = listOf("cognitive", "stipulate", "finite", "necessitates", "progressive", "disclosure")
        ),
        SpeakingDrill(
            id = "spk_02",
            domain = SpeakingDomain.CONNECTED_SPEECH,
            targetSentence = "Had policymakers intervened earlier, the systemic repercussions might have been substantially mitigated.",
            prosodicChunks = "Had ˈpolicymakers | interˈvened_ˈearlier, | the sysˈtemic reperˈcussions | ˈmight_əv_bɪn subˈstantially ˈmitigated.",
            ipa = "/hæd ˈpɒlɪsɪˌmeɪkəz ˌɪntəˈviːnd‿ˈɜːliə | ðə sɪsˈtɛmɪk ˌriːpəˈkʌʃənz ˈmaɪt‿əv bɪn səbˈstænʃəli ˈmɪtɪɡeɪtɪd/",
            coachFocus = "Contract modal perfect 'might have been' to rapid /ˈmaɪt‿əv bɪn/ with nuclear stress falling on 'mitigated'.",
            l1TrapDiagnostic = "Do not pronounce 'have' with a strong /æ/ in modal perfects; keep 'been' lax /bɪn/.",
            targetKeywords = listOf("policymakers", "intervened", "systemic", "repercussions", "substantially", "mitigated")
        ),
        SpeakingDrill(
            id = "spk_03",
            domain = SpeakingDomain.CONNECTED_SPEECH,
            targetSentence = "Far from eradicating socioeconomic disparities, unregulated automation often exacerbates structural inequality.",
            prosodicChunks = "ˈFar from eˈradicating | ˌsocioecoˈnomic disˈparities, | unˈregulated autoˈmation | ˈoften egˈzacerbates | ˈstructural_ineˈquality.",
            ipa = "/ˈfɑː frəm ɪˈrædɪkeɪtɪŋ ˌsəʊsɪəʊˌiːkəˈnɒmɪk dɪsˈpærɪtiz | ʌnˈrɛɡjʊleɪtɪd ˌɔːtəˈmeɪʃən ˈɒfən ɪɡˈzæsəbeɪts ˈstrʌktʃərəl ˌɪnɪˈkwɒlɪti/",
            coachFocus = "Voice the /ɡz/ cluster in 'exacerbates' (/ɪɡˈzæsəbeɪts/) and link dark /l/ in 'structural_inequality'.",
            l1TrapDiagnostic = "Avoid unvoiced /ks/ in 'exacerbates' and keep primary stress on the antepenultimate syllable.",
            targetKeywords = listOf("eradicating", "socioeconomic", "disparities", "unregulated", "exacerbates", "inequality")
        ),
        SpeakingDrill(
            id = "spk_04",
            domain = SpeakingDomain.CONNECTED_SPEECH,
            targetSentence = "It is precisely this convergence of biotech and algorithmic governance that warrants stringent oversight.",
            prosodicChunks = "It_is preˈcisely | this conˈvergence_əv ˈbiotech | and_algoˈrithmic ˈgovernance | that ˈwarrants ˈstringent ˈoversight.",
            ipa = "/ɪt‿ɪz prɪˈsaɪsli ðɪs kənˈvɜːdʒəns‿əv ˈbaɪəʊtɛk ənd‿ˌælɡəˈrɪðmɪk ˈɡʌvənəns ðət ˈwɒrənts ˈstrɪndʒənt ˈəʊvəsaɪt/",
            coachFocus = "Cleft sentence emphasis: elevate pitch on 'precisely' and 'convergence', reducing 'of' and 'and' to /əv/ and /ən/.",
            l1TrapDiagnostic = "Avoid epenthetic vowel before 'stringent' (/strɪndʒənt/) and use voiced dental fricative /ð/ in 'algorithmic'.",
            targetKeywords = listOf("precisely", "convergence", "algorithmic", "governance", "warrants", "stringent", "oversight")
        ),
        SpeakingDrill(
            id = "spk_05",
            domain = SpeakingDomain.CONNECTED_SPEECH,
            targetSentence = "Seldom have macroeconomists witnessed such an unprecedented decoupling of productivity and wage growth.",
            prosodicChunks = "ˈSeldom have ˌmacroeˈconomists | ˈwitnessed such_an_unˈprecedented | deˈcoupling_əv producˈtivity | and ˈwage ˈgrowth.",
            ipa = "/ˈsɛldəm həv ˌmækrəʊɪˈkɒnəmɪsts ˈwɪtnəst sʌtʃ‿ən‿ʌnˈprɛsɪdɛntɪd diːˈkʌplɪŋ‿əv ˌprɒdʌkˈtɪvɪti ənd ˈweɪdʒ ˈɡrəʊθ/",
            coachFocus = "Chain the triple C-V linkage in 'such_an_unprecedented' (/sʌtʃ‿ən‿ʌn/) without glottal stops.",
            l1TrapDiagnostic = "Watch word stress shift: 'economy' (/ɪˈkɒnəmi/) vs. 'macroeconomists' (/ˌmækrəʊɪˈkɒnəmɪsts/).",
            targetKeywords = listOf("seldom", "macroeconomists", "witnessed", "unprecedented", "decoupling", "productivity")
        ),
        SpeakingDrill(
            id = "spk_06",
            domain = SpeakingDomain.PHONOLOGICAL_TRAPS,
            targetSentence = "Although the empirical hypothesis appears superficially plausible, its methodological premises remain tenuous.",
            prosodicChunks = "Alˈthough the_emˈpirical hyˈpothesis | apˈpears ˌsuperˈficially ˈplausible, | its ˌmethodoˈlogical ˈpremises | reˈmain ˈtenuous.",
            ipa = "/ɔːlˈðəʊ ðɪ‿ɪmˈpɪrɪkəl haɪˈpɒθəsɪs əˈpɪəz ˌsuːpəˈfɪʃəli ˈplɔːzəbəl | ɪts ˌmɛθədəˈlɒdʒɪkəl ˈprɛmɪsɪz rɪˈmeɪn ˈtɛnjʊəs/",
            coachFocus = "Contrast lax /ɪ/ in 'empirical' and 'premises' against diphthong /aɪ/ in 'hypothesis'.",
            l1TrapDiagnostic = "Do not stress the second syllable of 'methodological'; primary stress lands on '-log-' (/ˌmɛθədəˈlɒdʒɪkəl/).",
            targetKeywords = listOf("empirical", "hypothesis", "superficially", "plausible", "methodological", "premises", "tenuous")
        ),
        SpeakingDrill(
            id = "spk_07",
            domain = SpeakingDomain.PHONOLOGICAL_TRAPS,
            targetSentence = "The ubiquitous proliferation of synthetic media poses an existential threat to epistemic consensus.",
            prosodicChunks = "The uˈbiquitous proˌlifeˈration | of synˈthetic ˈmedia | ˈposes_an ˌexisˈtential ˈthreat | to ˌepiˈstemic conˈsensus.",
            ipa = "/ðə juːˈbɪkwɪtəs prəˌlɪfəˈreɪʃən əv sɪnˈθɛtɪk ˈmiːdiə ˈpəʊzɪz‿ən ˌɛɡzɪsˈtɛnʃəl ˈθrɛt tə ˌɛpɪˈstɛmɪk kənˈsɛnsəs/",
            coachFocus = "Initial palatal approximant /j/ in 'ubiquitous' (/juːˈbɪkwɪtəs/) and unvoiced /θ/ in 'synthetic' and 'threat'.",
            l1TrapDiagnostic = "Avoid substituting /s/ or /t/ for /θ/ in 'synthetic threat'; maintain lax /ɪ/ in 'ubiquitous'.",
            targetKeywords = listOf("ubiquitous", "proliferation", "synthetic", "existential", "epistemic", "consensus")
        ),
        SpeakingDrill(
            id = "spk_08",
            domain = SpeakingDomain.PHONOLOGICAL_TRAPS,
            targetSentence = "Notwithstanding the ostensibly benevolent rhetoric, the fiscal stimulus disproportionately favored conglomerates.",
            prosodicChunks = "ˌNotwithˈstanding | the_osˈtensibly beˈnevolent ˈrhetoric, | the ˈfiscal ˈstimulus | ˌdisproˈportionately ˈfavored | conˈglomerates.",
            ipa = "/ˌnɒtwɪθˈstændɪŋ ðɪ‿ɒsˈtɛnsəbli bəˈnɛvələnt ˈrɛtərɪk | ðə ˈfɪskəl ˈstɪmjʊləs ˌdɪsprəˈpɔːʃənətli ˈfeɪvəd kənˈɡlɒmərɪts/",
            coachFocus = "Reduce the three unstressed syllables in 'disproportionately' (/ˌdɪsprəˈpɔːʃənətli/) and 'conglomerates' (/kənˈɡlɒmərɪts/).",
            l1TrapDiagnostic = "Prevent epenthetic /e/ on 'stimulus' (/ˈstɪmjʊləs/, never /esˈtimulus/).",
            targetKeywords = listOf("notwithstanding", "ostensibly", "benevolent", "rhetoric", "stimulus", "disproportionately", "conglomerates")
        ),
        SpeakingDrill(
            id = "spk_09",
            domain = SpeakingDomain.PHONOLOGICAL_TRAPS,
            targetSentence = "To conflate correlation with causation is to fundamentally misconstrue the epidemiological trajectory.",
            prosodicChunks = "To conˈflate ˌcorreˈlation | with cauˈsation | is to ˌfundaˈmentally ˌmisconˈstrue | the ˌepidemioˈlogical traˈjectory.",
            ipa = "/tə kənˈfleɪt ˌkɒrəˈleɪʃən wɪð kɔːˈzeɪʃən ɪz tə ˌfʌndəˈmɛntəli ˌmɪskənˈstruː ðɪ ˌɛpɪˌdiːmiəˈlɒdʒɪkəl trəˈdʒɛktəri/",
            coachFocus = "Master the 7-syllable rhythm of 'epidemiological' (/ˌɛpɪˌdiːmiəˈlɒdʒɪkəl/) with primary stress on '-log-'.",
            l1TrapDiagnostic = "Ensure /dʒ/ in 'trajectory' (/trəˈdʒɛktəri/) is an affricate, not a velar fricative /x/ or glide /j/.",
            targetKeywords = listOf("conflate", "correlation", "causation", "misconstrue", "epidemiological", "trajectory")
        ),
        SpeakingDrill(
            id = "spk_10",
            domain = SpeakingDomain.PHONOLOGICAL_TRAPS,
            targetSentence = "Scrutinizing institutional bureaucracy reveals an entrenched hierarchy resistant to paradigm shifts.",
            prosodicChunks = "ˈScrutinizing ˌinstiˈtutional buˈreaucracy | reˈveals_an enˈtrenched ˈhierarchy | reˈsistant to ˈparadigm ˈshifts.",
            ipa = "/ˈskruːtɪnaɪzɪŋ ˌɪnstɪˈtjuːʃənəl bjʊəˈrɒkrəsi rɪˈviːlz‿ən ɪnˈtrɛntʃt ˈhaɪərɑːki rɪˈzɪstənt tə ˈpærədaɪm ˈʃɪfts/",
            coachFocus = "Clean initial 3-consonant cluster /skr/ in 'scrutinizing' and silent 'g' in 'paradigm' (/ˈpærədaɪm/).",
            l1TrapDiagnostic = "Never pronounce the 'g' in 'paradigm' or insert a vowel before /skr/ in 'scrutinizing'.",
            targetKeywords = listOf("scrutinizing", "institutional", "bureaucracy", "entrenched", "hierarchy", "paradigm")
        ),
        SpeakingDrill(
            id = "spk_11",
            domain = SpeakingDomain.TOEFL_ACADEMIC,
            targetSentence = "Whereas the reading passage posits that Pleistocene megafauna succumbed to climatic oscillations, the lecturer attributes their extinction to anthropogenic overkill.",
            prosodicChunks = "Whereˈas the ˈreading passage ˈposits | that ˈPleistocene ˌmegaˈfauna | sucˈcumbed to cliˈmatic ˌoscilˈlations, | the ˈlecturer atˈtributes their_exˈtinction | to ˌanthropoˈgenic ˈoverkill.",
            ipa = "/weərˈæz ðə ˈriːdɪŋ ˈpæsɪdʒ ˈpɒzɪts ðət ˈplaɪstəsiːn ˌmɛɡəˈfɔːnə səˈkʌmd tə klaɪˈmætɪk ˌɒsɪˈleɪʃənz | ðə ˈlɛktʃərər əˈtrɪbjuːts ðeər‿ɪkˈstɪŋkʃən tə ˌænθrəpəˈdʒɛnɪk ˈəʊvəkɪl/",
            coachFocus = "Silent 'b' in 'succumbed' (/səˈkʌmd/) and verb stress on the second syllable of 'attributes' (/əˈtrɪbjuːts/).",
            l1TrapDiagnostic = "Distinguish verb 'atTRIBute' (/əˈtrɪbjuːt/) from noun 'ATtribute' (/ˈætrɪbjuːt/).",
            targetKeywords = listOf("posits", "megafauna", "succumbed", "oscillations", "attributes", "anthropogenic")
        ),
        SpeakingDrill(
            id = "spk_12",
            domain = SpeakingDomain.TOEFL_ACADEMIC,
            targetSentence = "The professor elucidates cognitive dissonance by illustrating how consumers rationalize post-purchase regret.",
            prosodicChunks = "The proˈfessor eˈlucidates | ˈcognitive ˈdissonance | by ˈillustrating how conˈsumers | ˈrationalize ˈpost-purchase reˈgret.",
            ipa = "/ðə prəˈfɛsər ɪˈluːsɪdeɪts ˈkɒɡnətɪv ˈdɪsənəns baɪ ˈɪləstreɪtɪŋ haʊ kənˈsjuːməz ˈræʃənəlaɪz ˈpəʊstˌpɜːtʃəs rɪˈɡrɛt/",
            coachFocus = "Linking R in 'professor_elucidates' (/prəˈfɛsər‿ɪˈluːsɪdeɪts/) with crisp sibilant contrast.",
            l1TrapDiagnostic = "Stress the first syllable of 'illustrating' (/ˈɪləstreɪtɪŋ/) and 'rationalize' (/ˈræʃənəlaɪz/).",
            targetKeywords = listOf("elucidates", "cognitive", "dissonance", "illustrating", "rationalize", "regret")
        ),
        SpeakingDrill(
            id = "spk_13",
            domain = SpeakingDomain.TOEFL_ACADEMIC,
            targetSentence = "Contrary to conventional ecological models, mycorrhizal networks facilitate subterranean nutrient reciprocity among disparate tree species.",
            prosodicChunks = "ˈContrary to conˈventional ˌecoˈlogical ˈmodels, | ˌmycorˈrhizal ˈnetworks | faˈcilitate ˌsubterˈranean ˈnutrient reciˈprocity | aˈmong ˈdisparate ˈtree species.",
            ipa = "/ˈkɒntrəri tə kənˈvɛnʃənəl ˌiːkəˈlɒdʒɪkəl ˈmɒdəlz | ˌmaɪkəˈraɪzəl ˈnɛtwɜːks fəˈsɪlɪteɪt ˌsʌbtəˈreɪniən ˈnjuːtriənt ˌrɛsɪˈprɒsɪti əˈmʌŋ ˈdɪspərət ˈtriː ˈspiːʃiːz/",
            coachFocus = "Reduce 'disparate' to 3 rapid syllables (/ˈdɪspərət/) and stress '-proc-' in 'reciprocity' (/ˌrɛsɪˈprɒsɪti/).",
            l1TrapDiagnostic = "Do not confuse 'disparate' (/ˈdɪspərət/) with 'desperate' (/ˈdɛspərət/).",
            targetKeywords = listOf("contrary", "ecological", "facilitate", "subterranean", "reciprocity", "disparate")
        ),
        SpeakingDrill(
            id = "spk_14",
            domain = SpeakingDomain.TOEFL_ACADEMIC,
            targetSentence = "Were central banks to prematurely tighten monetary policy, capital liquidity would contract precipitously.",
            prosodicChunks = "Were ˈcentral ˈbanks | to ˌpremaˈturely ˈtighten ˈmonetary ˈpolicy, | ˈcapital liˈquidity | would conˈtract preˈcipitously.",
            ipa = "/wɜː ˈsɛntrəl ˈbæŋks tə ˌprɛməˈtʃʊəli ˈtaɪtən ˈmʌnɪtəri ˈpɒlɪsi | ˈkæpɪtəl lɪˈkwɪdɪti wəd kənˈtrækt prɪˈsɪpɪtəsli/",
            coachFocus = "Verb stress on 'conTRACT' (/kənˈtrækt/) vs. noun 'CONtract'; use /ʌ/ in first syllable of 'monetary' (/ˈmʌnɪtəri/).",
            l1TrapDiagnostic = "Avoid pronouncing 'monetary' with /ɒ/ or /əʊ/; use /ʌ/ like 'money'.",
            targetKeywords = listOf("prematurely", "monetary", "liquidity", "contract", "precipitously")
        ),
        SpeakingDrill(
            id = "spk_15",
            domain = SpeakingDomain.TOEFL_ACADEMIC,
            targetSentence = "By leveraging neuroplasticity, immersive bilingual environments reconfigure executive functioning in the prefrontal cortex.",
            prosodicChunks = "By ˈleveraging ˌneuroplasˈticity, | imˈmersive biˈlingual enˈvironments | ˌreconˈfigure egˈzecutive ˈfunctioning | in the preˈfrontal ˈcortex.",
            ipa = "/baɪ ˈlɛvərɪdʒɪŋ ˌnjʊərəʊplæsˈtɪsɪti | ɪˈmɜːsɪv baɪˈlɪŋɡwəl ɪnˈvaɪrənmənts ˌriːkənˈfɪɡər ɪɡˈzɛkjʊtɪv ˈfʌŋkʃənɪŋ ɪn ðə ˌpriːˈfrʌntəl ˈkɔːtɛks/",
            coachFocus = "Voice /ɡz/ in 'executive' (/ɪɡˈzɛkjʊtɪv/) and stress '-tic-' in 'neuroplasticity'.",
            l1TrapDiagnostic = "Do not drop the velar nasal /ŋ/ in 'bilingual' or 'functioning'.",
            targetKeywords = listOf("leveraging", "neuroplasticity", "immersive", "bilingual", "reconfigure", "executive", "prefrontal")
        ),
        SpeakingDrill(
            id = "spk_16",
            domain = SpeakingDomain.IELTS_PART3,
            targetSentence = "Insofar as urbanization fosters cultural cosmopolitanism, it simultaneously engenders profound social atomization.",
            prosodicChunks = "ˌInsoˈfar_as ˌurbaniˈzation | ˈfosters ˈcultural ˌcosmopoliˈtanism, | it ˌsimulˈtaneously enˈgenders | proˈfound ˈsocial ˌatomiˈzation.",
            ipa = "/ˌɪnsəʊˈfɑːr‿əz ˌɜːbənaɪˈzeɪʃən ˈfɒstəz ˈkʌltʃərəl ˌkɒzməˈpɒlɪtənɪzəm | ɪt ˌsɪməlˈteɪniəsli ɪnˈdʒɛndəz prəˈfaʊnd ˈsəʊʃəl ˌætəmaɪˈzeɪʃən/",
            coachFocus = "Linking R in 'Insofar_as' (/ˌɪnsəʊˈfɑːr‿əz/) and balanced antithetical cadence between the two clauses.",
            l1TrapDiagnostic = "Place primary stress on '-pol-' in 'cosmopolitanism' (/ˌkɒzməˈpɒlɪtənɪzəm/).",
            targetKeywords = listOf("insofar", "urbanization", "cosmopolitanism", "simultaneously", "engenders", "atomization")
        ),
        SpeakingDrill(
            id = "spk_17",
            domain = SpeakingDomain.IELTS_PART3,
            targetSentence = "Little did early proponents of hyper-connectivity anticipate the commodification of human attention.",
            prosodicChunks = "ˈLittle did ˈearly proˈponents | of ˈhyper-connecˈtivity | anˈticipate the comˌmodifiˈcation | of ˈhuman atˈtention.",
            ipa = "/ˈlɪtəl dɪd ˈɜːli prəˈpəʊnənts əv ˈhaɪpəkɒnɛkˈtɪvɪti ænˈtɪsɪpeɪt ðə kəˌmɒdɪfɪˈkeɪʃən əv ˈhjuːmən əˈtɛnʃən/",
            coachFocus = "Negative inversion opening ('Little did...') demands high initial pitch on 'Little' followed by rapid auxiliary 'did'.",
            l1TrapDiagnostic = "Reduce the first syllable of 'proponents' and 'commodification' to schwa /ə/.",
            targetKeywords = listOf("little", "proponents", "connectivity", "anticipate", "commodification", "attention")
        ),
        SpeakingDrill(
            id = "spk_18",
            domain = SpeakingDomain.IELTS_PART3,
            targetSentence = "Albeit incrementally, Sovereign Wealth Funds are divesting from carbon-intensive extractive industries.",
            prosodicChunks = "Alˈbeit ˌincreˈmentally, | ˈSovereign ˈWealth Funds | are diˈvesting from ˈcarbon-inˈtensive | exˈtractive ˈindustries.",
            ipa = "/ɔːlˈbiːɪt ˌɪŋkrəˈmɛntəli | ˈsɒvrɪn ˈwɛlθ fʌndz ɑː daɪˈvɛstɪŋ frəm ˈkɑːbən‿ɪnˈtɛnsɪv ɪkˈstræktɪv ˈɪndəstriz/",
            coachFocus = "Pronounce 'albeit' as three distinct syllables (/ɔːlˈbiːɪt/) and elide the middle vowel in 'sovereign' (/ˈsɒvrɪn/).",
            l1TrapDiagnostic = "Never pronounce 'albeit' as /ˈɔːlbaɪt/ or stress 'industries' on the second syllable (/ˈɪndəstriz/).",
            targetKeywords = listOf("albeit", "incrementally", "sovereign", "divesting", "extractive", "industries")
        ),
        SpeakingDrill(
            id = "spk_19",
            domain = SpeakingDomain.IELTS_PART3,
            targetSentence = "What underpins sustainable pedagogical reform is not technological novelty, but rather teacher autonomy.",
            prosodicChunks = "What ˌunderˈpins susˈtainable | ˌpedaˈgogical reˈform | is ˈnot ˌtechnoˈlogical ˈnovelty, | but ˈrather ˈteacher auˈtonomy.",
            ipa = "/wɒt ˌʌndəˈpɪnz səsˈteɪnəbəl ˌpɛdəˈɡɒdʒɪkəl rɪˈfɔːm ɪz ˈnɒt ˌtɛknəˈlɒdʒɪkəl ˈnɒvəlti | bət ˈrɑːðə ˈtiːtʃər ɔːˈtɒnəmi/",
            coachFocus = "Pseudo-cleft contrast: use contrastive stress on 'not' and 'autonomy', with /dʒ/ in the second 'g' of 'pedagogical'.",
            l1TrapDiagnostic = "First 'g' in 'pedagogical' is hard /ɡ/, second 'g' is soft /dʒ/ (/ˌpɛdəˈɡɒdʒɪkəl/).",
            targetKeywords = listOf("underpins", "sustainable", "pedagogical", "reform", "novelty", "autonomy")
        ),
        SpeakingDrill(
            id = "spk_20",
            domain = SpeakingDomain.IELTS_PART3,
            targetSentence = "Only by reconciling meritocratic ideals with redistributive justice can democracies avert civic polarization.",
            prosodicChunks = "ˈOnly by ˈreconciling | ˌmeritoˈcratic iˈdeals | with ˌredisˈtributive ˈjustice | can deˈmocracies aˈvert | ˈcivic ˌpolariˈzation.",
            ipa = "/ˈəʊnli baɪ ˈrɛkənsaɪlɪŋ ˌmɛrɪtəˈkrætɪk aɪˈdɪəlz wɪð ˌriːdɪˈstrɪbjʊtɪv ˈdʒʌstɪs kən dɪˈmɒkrəsiz əˈvɜːt ˈsɪvɪk ˌpəʊləraɪˈzeɪʃən/",
            coachFocus = "Restrictive inversion in main clause ('...can democracies avert'): keep 'can' reduced to /kən/.",
            l1TrapDiagnostic = "Ensure 'ideals' has a diphthong+schwa (/aɪˈdɪəlz/) and 'democracies' stresses '-moc-' (/dɪˈmɒkrəsiz/).",
            targetKeywords = listOf("reconciling", "meritocratic", "redistributive", "democracies", "avert", "polarization")
        )
    )

    val writingPrompts: List<WritingPrompt> = listOf(
        WritingPrompt(
            id = "wrt_01",
            examType = "IELTS Task 2",
            domain = "AI Ethics & Algorithmic Governance",
            promptText = "Some argue that autonomous predictive algorithms in criminal justice and hiring enhance objectivity, whereas others contend they codify historical prejudices. Discuss both views and give your own opinion.",
            targetStructures = listOf("Negative Inversion (Not only / Seldom)", "Counterfactual Subjunctive (Were... to)", "Epistemic Hedging (Ostensibly / Insofar as)", "Nominalization"),
            keyCollocations = listOf("algorithmic opacity", "codify systemic bias", "epistemic objectivity", "regulatory oversight", "disparate impact"),
            band9ModelParagraph = "Ostensibly, the deployment of predictive algorithms in high-stakes adjudication promises to eradicate human caprice; yet, seldom do such models operate in a socio-historical vacuum. Because neural networks are trained on retrospective datasets, they inevitably codify systemic bias behind a veneer of mathematical neutrality. Were policymakers to delegate judicial or hiring discretion entirely to proprietary black-box architectures without stringent algorithmic auditing, they would not merely perpetuate structural disparities, but actively legitimize them."
        ),
        WritingPrompt(
            id = "wrt_02",
            examType = "IELTS Task 2",
            domain = "Urbanization & Civic Architecture",
            promptText = "Rapid megacity densification is often celebrated as an engine of economic agglomeration, yet critics warn of acute social atomization and ecological strain. To what extent do the benefits outweigh the drawbacks?",
            targetStructures = listOf("Cleft Emphasis (It is precisely... that)", "Concessive Clause (Notwithstanding / Albeit)", "Participle Clause"),
            keyCollocations = listOf("economic agglomeration", "social atomization", "infrastructural obsolescence", "spatial segregation", "ecological footprint"),
            band9ModelParagraph = "Notwithstanding the undeniable productivity gains generated by urban agglomeration, unbridled densification frequently engenders acute spatial segregation. While metropolitan hubs concentrate intellectual capital and minimize per-capita carbon footprints through transit efficiency, it is precisely the commodification of residential housing that displaces essential service workers to the urban periphery. Consequently, unless municipal authorities mandate inclusionary zoning, megacities risk devolving into atomized enclaves of extreme affluence and precarity."
        ),
        WritingPrompt(
            id = "wrt_03",
            examType = "TOEFL Academic Discussion",
            domain = "Bioethics & CRISPR Gene Editing",
            promptText = "Professor: As somatic and germline genomic editing become clinically viable, should governments restrict genetic interventions strictly to therapeutic pathology, or permit heritable cognitive and physical enhancement?",
            targetStructures = listOf("Restrictive Inversion (Only by... can)", "Subjunctive Condition (Had... / Were...)", "Pseudo-Cleft (What warrants...)"),
            keyCollocations = listOf("germline modification", "therapeutic imperative", "eugenic stratification", "bioethical moratorium", "heritable asymmetry"),
            band9ModelParagraph = "What warrants an unequivocal bioethical moratorium is the prospect of non-therapeutic germline enhancement. Whereas somatic gene therapy fulfills a profound therapeutic imperative by eradicating monogenic pathologies such as sickle-cell anemia, commercializing heritable cognitive augmentation would calcify socioeconomic inequality into biological caste stratification. Only by enforcing an international regulatory demarcation between clinical remediation and elective enhancement can we preserve egalitarian moral standing."
        ),
        WritingPrompt(
            id = "wrt_04",
            examType = "IELTS Task 2",
            domain = "Macroeconomics & Universal Basic Income",
            promptText = "In response to technological displacement, economists increasingly debate Universal Basic Income (UBI) versus targeted job-guarantee programs. Evaluate the fiscal and social viability of both approaches.",
            targetStructures = listOf("Negative Inversion (Little do / Under no circumstances)", "Participial Phrase", "Contrastive Discourse Marker (Conversely / Whereas)"),
            keyCollocations = listOf("technological displacement", "fiscal sustainability", "inflationary spiral", "labor market attachment", "social safety net"),
            band9ModelParagraph = "Proponents of Universal Basic Income posit that an unconditional cash floor eliminates bureaucratic means-testing while cushioning workers against automation-induced precarity. Conversely, critics contend that divorcing subsistence from productive contribution erodes civic reciprocity and risks triggering an inflationary spiral. Ultimately, a hybrid paradigm—combining a modest negative income tax with public investment in green-infrastructure apprenticeships—reconciles macroeconomic stability with human dignity."
        ),
        WritingPrompt(
            id = "wrt_05",
            examType = "TOEFL Academic Discussion",
            domain = "Higher Education Policy & Epistemology",
            promptText = "Professor: Universities face mounting pressure to defund theoretical humanities in favor of vocational STEM curricula aligned with immediate corporate labor demands. Do you support this realignment?",
            targetStructures = listOf("Pseudo-Cleft (What underpins...)", "Negative Inversion (Far from...)", "Epistemic Hedging"),
            keyCollocations = listOf("instrumental utilitarianism", "pedagogical myopia", "critical epistemology", "civic literacy", "intellectual agility"),
            band9ModelParagraph = "Far from cultivating a future-proof workforce, reducing higher education to narrow vocational training exemplifies profound pedagogical myopia. In an era where technical syntax becomes obsolete within half a decade, what underpins enduring professional adaptability is the critical epistemology and ethical reasoning forged in the humanities. Stripping universities of philosophical inquiry would reduce institutions of knowledge creation to subsidized corporate training camps."
        ),
        WritingPrompt(
            id = "wrt_06",
            examType = "IELTS Task 2",
            domain = "Climate Geoengineering & Moral Hazard",
            promptText = "Some scientists advocate stratospheric aerosol injection and solar geoengineering as indispensable stopgaps against climate tipping points, while others view them as a dangerous moral hazard. Discuss both perspectives.",
            targetStructures = listOf("Counterfactual Subjunctive (Were nations to...)", "Concession (Albeit / Notwithstanding)", "Nominalization"),
            keyCollocations = listOf("stratospheric aerosol injection", "moral hazard", "decarbonization inertia", "planetary hydrological cycle", "unilateral deployment"),
            band9ModelParagraph = "Were industrialized nations to normalize solar radiation management as a primary substitute for emissions abatement, the resulting moral hazard would fatally undermine global decarbonization commitments. Albeit theoretically capable of arresting short-term thermal escalation, stratospheric aerosol injection fails to mitigate ocean acidification and risks destabilizing monsoonal hydrological cycles. Therefore, geoengineering research should proceed strictly within multilateral governance frameworks as a last-resort contingency."
        ),
        WritingPrompt(
            id = "wrt_07",
            examType = "TOEFL Academic Discussion",
            domain = "Linguistic Imperialism & Endangered Languages",
            promptText = "Professor: With English consolidating its status as the global lingua franca of commerce and science, is state funding for indigenous minority language preservation a sentimental luxury or an epistemological necessity?",
            targetStructures = listOf("Negative Inversion (Not until / Never is)", "Cleft Sentence", "Participial Clause"),
            keyCollocations = listOf("linguistic homogenization", "epistemological taxonomy", "cultural hegemony", "intangible heritage", "intergenerational transmission"),
            band9ModelParagraph = "To dismiss indigenous language revitalization as mere nostalgic sentimentality is to ignore the deep interdependence between linguistic morphology and ecological knowledge. Every endangered tongue encodes an irreplaceable epistemological taxonomy of local biodiversity and philosophical worldview. While a shared global lingua franca undeniably lowers transactional friction in scientific commerce, subsidizing bilingual intergenerational transmission ensures that global integration does not culminate in cognitive homogenization."
        ),
        WritingPrompt(
            id = "wrt_08",
            examType = "IELTS Task 2",
            domain = "Sovereign Data Privacy & Digital Surveillance",
            promptText = "Pervasive biometric surveillance and behavioral telemetry are increasingly justified in the name of public security and personalized convenience. Does this trade-off erode the foundations of democratic autonomy?",
            targetStructures = listOf("Restrictive Inversion (Scarcely had / No sooner)", "Epistemic Hedging (Insofar as)", "Cleft Emphasis"),
            keyCollocations = listOf("panoptic surveillance", "behavioral surplus", "chilling effect", "informational self-determination", "asymmetric power"),
            band9ModelParagraph = "Insofar as ubiquitous biometric telemetry streamlines urban logistics and preempts criminal syndicates, citizens readily surrender their informational self-determination for frictionless convenience. Yet, it is precisely this normalization of panoptic surveillance that induces an insidious chilling effect on political dissent. When state and corporate actors monopolize behavioral data without cryptographic accountability, democratic accountability gives way to algorithmic paternalism."
        ),
        WritingPrompt(
            id = "wrt_09",
            examType = "TOEFL Academic Discussion",
            domain = "Space Commercialization & Resource Extraction",
            promptText = "Professor: Private aerospace consortia are investing billions into lunar and asteroid mineral extraction. Should extraterrestrial resources be governed as common heritage of humankind or private property?",
            targetStructures = listOf("Subjunctive Inversion (Should international treaties...)", "Nominalization", "Concessive Clause"),
            keyCollocations = listOf("extraterrestrial commons", "neocolonial enclosure", "capital mobilization", "multilateral royalty regime", "orbital debris"),
            band9ModelParagraph = "Should international law permit unconstrained first-come property claims over celestial bodies, commercial spacefaring will replicate the predatory resource enclosures of nineteenth-century colonialism. While private capital mobilization is undeniably prerequisite for lowering launch costs, orbital and lunar minerals must remain governed under an international seabed-style authority that levies equitable royalties for planetary sustainability."
        ),
        WritingPrompt(
            id = "wrt_10",
            examType = "IELTS Task 2",
            domain = "Longevity Science & Demographic Inversion",
            promptText = "Breakthroughs in cellular senescence and gerontology may soon extend healthy human lifespans past 110 years. Examine the socioeconomic and intergenerational consequences of radical life extension.",
            targetStructures = listOf("Negative Inversion (Not only... but also)", "Counterfactual Subjunctive", "Participle Clause"),
            keyCollocations = listOf("cellular senescence", "demographic inversion", "intergenerational wealth concentration", "actuarial solvency", "gerontocratic stagnation"),
            band9ModelParagraph = "Not only would radical life extension compress morbidity and unlock decades of productive cognitive contribution, but it would also precipitate a profound demographic inversion. Absent comprehensive reforms to pension actuarial solvency and inheritance taxation, prolonging longevity risks calcifying intergenerational wealth concentration and entrenching gerontocratic stagnation across political institutions."
        )
    )

    val grammarDrills: List<GrammarDrill> = listOf(
        GrammarDrill(
            id = "grm_01",
            category = GrammarCategory.NEGATIVE_INVERSION,
            b2BaseSentence = "Policymakers have seldom confronted such an intricate macroeconomic trilemma.",
            instruction = "Transform using a fronting negative adverbial inversion starting with 'Seldom...'",
            targetC2Sentence = "Seldom have policymakers confronted such an intricate macroeconomic trilemma.",
            acceptableVariants = listOf(
                "Seldom have policymakers confronted such an intricate macroeconomic trilemma",
                "Seldom have policy makers confronted such an intricate macroeconomic trilemma"
            ),
            requiredTrigger = "seldom have",
            socraticDiagnostic = "Rule: Fronting a negative or restrictive adverbial ('Seldom', 'Rarely', 'Never') triggers subject-auxiliary inversion: [Negative Adverbial] + [Auxiliary 'have'] + [Subject 'policymakers'] + [Past Participle].",
            ipaChunk = "/ˈsɛldəm hæv ˈpɒlɪsɪˌmeɪkəz kənˈfrʌntɪd/"
        ),
        GrammarDrill(
            id = "grm_02",
            category = GrammarCategory.NEGATIVE_INVERSION,
            b2BaseSentence = "Unregulated automation not only displaces routine labor, but it also depresses median wage elasticity.",
            instruction = "Rewrite using 'Not only...' at the start of the sentence with subject-operator inversion.",
            targetC2Sentence = "Not only does unregulated automation displace routine labor, but it also depresses median wage elasticity.",
            acceptableVariants = listOf(
                "Not only does unregulated automation displace routine labor, but it also depresses median wage elasticity",
                "Not only does unregulated automation displace routine labour, but it also depresses median wage elasticity"
            ),
            requiredTrigger = "not only does",
            socraticDiagnostic = "Rule: When 'Not only' is fronted in a present-simple clause without an auxiliary, insert dummy operator 'does' and revert the lexical verb 'displaces' to bare infinitive 'displace'.",
            ipaChunk = "/nɒt‿ˈəʊnli dʌz ʌnˈrɛɡjʊleɪtɪd ˌɔːtəˈmeɪʃən dɪsˈpleɪs/"
        ),
        GrammarDrill(
            id = "grm_03",
            category = GrammarCategory.NEGATIVE_INVERSION,
            b2BaseSentence = "The early architects of social media knew very little about its deleterious impact on adolescent neurodevelopment.",
            instruction = "Transform into a C2 negative inversion opening with 'Little did...'",
            targetC2Sentence = "Little did the early architects of social media know about its deleterious impact on adolescent neurodevelopment.",
            acceptableVariants = listOf(
                "Little did the early architects of social media know about its deleterious impact on adolescent neurodevelopment"
            ),
            requiredTrigger = "little did",
            socraticDiagnostic = "Rule: Fronted restrictive 'Little' with a cognitive verb ('know', 'realize', 'anticipate') requires past operator 'did' + subject + bare infinitive 'know' (never past tense 'knew').",
            ipaChunk = "/ˈlɪtəl dɪd ðɪ ˈɜːli ˈɑːkɪtɛkts ... nəʊ/"
        ),
        GrammarDrill(
            id = "grm_04",
            category = GrammarCategory.NEGATIVE_INVERSION,
            b2BaseSentence = "Public trust was restored only after the central bank instituted transparent stress tests.",
            instruction = "Front the restrictive temporal clause using 'Not until...' with main-clause inversion.",
            targetC2Sentence = "Not until the central bank instituted transparent stress tests was public trust restored.",
            acceptableVariants = listOf(
                "Not until the central bank instituted transparent stress tests was public trust restored"
            ),
            requiredTrigger = "was public trust",
            socraticDiagnostic = "Rule: In 'Not until [Subordinate Clause] + [Inverted Main Clause]', NEVER invert the subordinate clause ('the central bank instituted'); invert ONLY the main clause ('was public trust restored').",
            ipaChunk = "/nɒt ʌnˈtɪl ... wɒz ˈpʌblɪk trʌst rɪˈstɔːd/"
        ),
        GrammarDrill(
            id = "grm_05",
            category = GrammarCategory.COUNTERFACTUAL,
            b2BaseSentence = "If governments were to subsidize preventative healthcare, chronic hospital admissions would plummet.",
            instruction = "Eliminate 'If' by deploying a formal C2 counterfactual subjunctive inversion ('Were...').",
            targetC2Sentence = "Were governments to subsidize preventative healthcare, chronic hospital admissions would plummet.",
            acceptableVariants = listOf(
                "Were governments to subsidize preventative healthcare, chronic hospital admissions would plummet",
                "Were governments to subsidise preventative healthcare, chronic hospital admissions would plummet"
            ),
            requiredTrigger = "were governments to",
            socraticDiagnostic = "Rule: Hypothetical Second Conditional inversion drops 'if' and fronts subjunctive 'Were' + [Subject] + [to-infinitive], signaling remote academic speculation.",
            ipaChunk = "/wɜː ˈɡʌvənmənts tə ˈsʌbsɪdaɪz/"
        ),
        GrammarDrill(
            id = "grm_06",
            category = GrammarCategory.COUNTERFACTUAL,
            b2BaseSentence = "If the regulatory agency had enforced antitrust statutes earlier, monopolistic consolidation would have been averted.",
            instruction = "Rewrite as an inverted Third Conditional counterfactual starting with 'Had...'",
            targetC2Sentence = "Had the regulatory agency enforced antitrust statutes earlier, monopolistic consolidation would have been averted.",
            acceptableVariants = listOf(
                "Had the regulatory agency enforced antitrust statutes earlier, monopolistic consolidation would have been averted"
            ),
            requiredTrigger = "had the regulatory agency enforced",
            socraticDiagnostic = "Rule: Past counterfactual inversion omits 'if' and fronts 'Had' + [Subject] + [Past Participle], elevating IELTS GRA to Band 9.0.",
            ipaChunk = "/hæd ðə ˈrɛɡjʊlətəri ˈeɪdʒənsi ɪnˈfɔːst/"
        ),
        GrammarDrill(
            id = "grm_07",
            category = GrammarCategory.CLEFT_EMPHASIS,
            b2BaseSentence = "The commodification of residential real estate exacerbates urban spatial segregation.",
            instruction = "Reframe as an emphatic It-cleft sentence starting with 'It is precisely...'",
            targetC2Sentence = "It is precisely the commodification of residential real estate that exacerbates urban spatial segregation.",
            acceptableVariants = listOf(
                "It is precisely the commodification of residential real estate that exacerbates urban spatial segregation"
            ),
            requiredTrigger = "it is precisely",
            socraticDiagnostic = "Rule: It-clefts ('It is precisely [X] that [Verb]') isolate the causal agent at the rhetorical peak of a thesis statement.",
            ipaChunk = "/ɪt‿ɪz prɪˈsaɪsli ðə kəˌmɒdɪfɪˈkeɪʃən ... ðət ɪɡˈzæsəbeɪts/"
        ),
        GrammarDrill(
            id = "grm_08",
            category = GrammarCategory.CLEFT_EMPHASIS,
            b2BaseSentence = "Algorithmic opacity undermines democratic accountability in automated sentencing.",
            instruction = "Transform into a Wh-Pseudo-Cleft sentence starting with 'What undermines...'",
            targetC2Sentence = "What undermines democratic accountability in automated sentencing is algorithmic opacity.",
            acceptableVariants = listOf(
                "What undermines democratic accountability in automated sentencing is algorithmic opacity"
            ),
            requiredTrigger = "what undermines",
            socraticDiagnostic = "Rule: Pseudo-clefts ('What [Verb Phrase] is [Noun Phrase]') shift the focal noun phrase to the end-weight position for maximum nuclear stress.",
            ipaChunk = "/wɒt ˌʌndəˈmaɪnz ... ɪz ˌælɡəˈrɪðmɪk əʊˈpæsɪti/"
        ),
        GrammarDrill(
            id = "grm_09",
            category = GrammarCategory.PARTICIPLE_NOMINAL,
            b2BaseSentence = "Because the municipality lacked adequate fiscal reserves, it postponed the transit expansion.",
            instruction = "Compress the causal clause into a fronted present participle clause ('Lacking...').",
            targetC2Sentence = "Lacking adequate fiscal reserves, the municipality postponed the transit expansion.",
            acceptableVariants = listOf(
                "Lacking adequate fiscal reserves, the municipality postponed the transit expansion"
            ),
            requiredTrigger = "lacking adequate fiscal reserves",
            socraticDiagnostic = "Rule: Fronted participial clauses ('Lacking...', 'Driven by...') pack causal subordination without repetitive conjunctions ('because', 'since'), provided the participle shares the main-clause subject.",
            ipaChunk = "/ˈlækɪŋ ˈædɪkwət ˈfɪskəl rɪˈzɜːvz/"
        ),
        GrammarDrill(
            id = "grm_10",
            category = GrammarCategory.PARTICIPLE_NOMINAL,
            b2BaseSentence = "When people consume ultra-processed foods excessively, non-communicable diseases increase rapidly.",
            instruction = "Nominalize both clauses into an academic C2 noun-phrase sentence starting with 'The excessive consumption of...'",
            targetC2Sentence = "The excessive consumption of ultra-processed foods precipitates a rapid proliferation of non-communicable diseases.",
            acceptableVariants = listOf(
                "The excessive consumption of ultra-processed foods precipitates a rapid proliferation of non-communicable diseases",
                "The excessive consumption of ultra-processed foods accelerates the proliferation of non-communicable diseases"
            ),
            requiredTrigger = "the excessive consumption of",
            socraticDiagnostic = "Rule: Academic nominalization converts human-actor clauses ('When people consume...') into abstract noun phrases ('The excessive consumption of...') linked by a high-register causal verb ('precipitates').",
            ipaChunk = "/ðɪ ɪkˈsɛsɪv kənˈsʌmpʃən əv/"
        ),
        GrammarDrill(
            id = "grm_11",
            category = GrammarCategory.EPISTEMIC_HEDGING,
            b2BaseSentence = "Although the fiscal stimulus was well-intentioned, it triggered acute supply-chain bottlenecks.",
            instruction = "Rewrite using the prepositional concessive 'Notwithstanding...' + nominalized noun phrase.",
            targetC2Sentence = "Notwithstanding its benevolent intentions, the fiscal stimulus triggered acute supply-chain bottlenecks.",
            acceptableVariants = listOf(
                "Notwithstanding its benevolent intentions, the fiscal stimulus triggered acute supply-chain bottlenecks",
                "Notwithstanding its ostensibly benevolent intentions, the fiscal stimulus triggered acute supply-chain bottlenecks"
            ),
            requiredTrigger = "notwithstanding",
            socraticDiagnostic = "Rule: 'Notwithstanding' takes a noun phrase ('Notwithstanding its benevolent intentions'), unlike 'Although' which requires a finite verb clause.",
            ipaChunk = "/ˌnɒtwɪθˈstændɪŋ ɪts bəˈnɛvələnt ɪnˈtɛnʃənz/"
        ),
        GrammarDrill(
            id = "grm_12",
            category = GrammarCategory.EPISTEMIC_HEDGING,
            b2BaseSentence = "Renewable microgrids are cost-effective, even though their deployment remains geographically uneven.",
            instruction = "Compress the concessive clause into an adverbial phrase using 'albeit...'",
            targetC2Sentence = "Renewable microgrids are cost-effective, albeit geographically uneven in their deployment.",
            acceptableVariants = listOf(
                "Renewable microgrids are cost-effective, albeit geographically uneven in their deployment",
                "Renewable microgrids are cost-effective, albeit unevenly deployed geographically"
            ),
            requiredTrigger = "albeit",
            socraticDiagnostic = "Rule: 'Albeit' (/ɔːlˈbiːɪt/) directly introduces an adjectival or adverbial modifier without a finite verb ('albeit geographically uneven'), NEVER 'albeit it is'.",
            ipaChunk = "/ɔːlˈbiːɪt ˌdʒiːəˈɡræfɪkəli ʌnˈiːvən/"
        )
    )

    val listeningItems: List<ListeningDecoderItem> = listOf(
        ListeningDecoderItem(
            id = "lst_01",
            domain = "Macroeconomics & Monetary Policy",
            fullSentence = "Had the central bank not intervened, the liquidity crisis might have snowballed into systemic insolvency.",
            clozeTemplate = "Had the central bank not intervened, the liquidity crisis ___ into systemic insolvency.",
            missingPhrase = "might have snowballed",
            connectedSpeechIpa = "/ˈmaɪt‿əv ˈsnəʊbɔːld/",
            blendingExplanation = "In rapid C1/C2 speech, 'might have' undergoes h-dropping and vowel reduction to /ˈmaɪt‿əv/, sounding identical to 'might of'."
        ),
        ListeningDecoderItem(
            id = "lst_02",
            domain = "Cognitive Psychology",
            fullSentence = "Not only does confirmation bias distort empirical inquiry, but it also entrenches ideological echo chambers.",
            clozeTemplate = "___ confirmation bias distort empirical inquiry, but it also entrenches ideological echo chambers.",
            missingPhrase = "Not only does",
            connectedSpeechIpa = "/nɒt‿ˈəʊnli dəz/",
            blendingExplanation = "Catenation links final /t/ of 'Not' directly into 'only', while auxiliary 'does' reduces its vowel to schwa /dəz/."
        ),
        ListeningDecoderItem(
            id = "lst_03",
            domain = "Climate Science",
            fullSentence = "Insofar as permafrost thawing releases methane, it triggers a self-reinforcing feedback loop.",
            clozeTemplate = "___ permafrost thawing releases methane, it triggers a self-reinforcing feedback loop.",
            missingPhrase = "Insofar as",
            connectedSpeechIpa = "/ˌɪnsəʊˈfɑːr‿əz/",
            blendingExplanation = "Non-rhotic and rhotic accents alike insert a linking /r/ between 'insofar' and 'as' (/fɑːr‿əz/), fusing the two words into a single prosodic unit."
        ),
        ListeningDecoderItem(
            id = "lst_04",
            domain = "Bioethics",
            fullSentence = "Were germline editing to be deregulated, socioeconomic disparities would calcify into biological stratification.",
            clozeTemplate = "___ to be deregulated, socioeconomic disparities would calcify into biological stratification.",
            missingPhrase = "Were germline editing",
            connectedSpeechIpa = "/wə ˈdʒɜːmlaɪn ˈɛdɪtɪŋ/",
            blendingExplanation = "Subjunctive 'Were' at the start of an inverted conditional reduces to unstressed /wə/ before the primary stress on 'germline'."
        ),
        ListeningDecoderItem(
            id = "lst_05",
            domain = "Urban Sociology",
            fullSentence = "Notwithstanding the influx of venture capital, municipal infrastructure has deteriorated precipitously.",
            clozeTemplate = "___ of venture capital, municipal infrastructure has deteriorated precipitously.",
            missingPhrase = "Notwithstanding the influx",
            connectedSpeechIpa = "/ˌnɒtwɪθˈstændɪŋ ðɪ‿ˈɪnflʌks/",
            blendingExplanation = "Before vowel-initial 'influx', 'the' uses strong form /ðɪ/ with a subtle palatal glide /j/ connecting into /ˈɪnflʌks/."
        ),
        ListeningDecoderItem(
            id = "lst_06",
            domain = "Epistemology & AI",
            fullSentence = "It is precisely this conflation of fluent syntax with semantic comprehension that misleads lay observers.",
            clozeTemplate = "___ this conflation of fluent syntax with semantic comprehension that misleads lay observers.",
            missingPhrase = "It is precisely",
            connectedSpeechIpa = "/ɪt‿ɪz prɪˈsaɪsli/",
            blendingExplanation = "Unstressed 'It is' links across the alveolar tap/plosive (/ɪt‿ɪz/) while the first syllable of 'precisely' reduces to /prɪ/."
        ),
        ListeningDecoderItem(
            id = "lst_07",
            domain = "Public Health",
            fullSentence = "Scarcely had the epidemiological containment protocol been enacted when asymptomatic transmission accelerated.",
            clozeTemplate = "___ the epidemiological containment protocol been enacted when asymptomatic transmission accelerated.",
            missingPhrase = "Scarcely had",
            connectedSpeechIpa = "/ˈskeəsli həd/",
            blendingExplanation = "Auxiliary 'had' loses its initial /h/ and reduces to /əd/ or /həd/ immediately after 'Scarcely'."
        ),
        ListeningDecoderItem(
            id = "lst_08",
            domain = "Educational Policy",
            fullSentence = "Albeit superficially egalitarian, standardized testing disproportionately penalizes under-resourced districts.",
            clozeTemplate = "___, standardized testing disproportionately penalizes under-resourced districts.",
            missingPhrase = "Albeit superficially egalitarian",
            connectedSpeechIpa = "/ɔːlˈbiːɪt ˌsuːpəˈfɪʃəli ɪˌɡælɪˈteəriən/",
            blendingExplanation = "'Albeit' is pronounced /ɔːlˈbiːɪt/ (3 syllables), and 'egalitarian' begins with a weak /ɪ/ before stress on '-teər-'."
        ),
        ListeningDecoderItem(
            id = "lst_09",
            domain = "International Law",
            fullSentence = "Only by instituting binding carbon border adjustments can multilateral treaties deter free-riding.",
            clozeTemplate = "___ binding carbon border adjustments can multilateral treaties deter free-riding.",
            missingPhrase = "Only by instituting",
            connectedSpeechIpa = "/ˈəʊnli baɪ‿ˈɪnstɪtjuːtɪŋ/",
            blendingExplanation = "Diphthong /aɪ/ in 'by' glides smoothly via an intrusive /j/ into 'instituting'."
        ),
        ListeningDecoderItem(
            id = "lst_10",
            domain = "Neuroscience",
            fullSentence = "What distinguishes adult neuroplasticity from developmental synaptogenesis is the necessity of focused attentional engagement.",
            clozeTemplate = "___ adult neuroplasticity from developmental synaptogenesis is the necessity of focused attentional engagement.",
            missingPhrase = "What distinguishes",
            connectedSpeechIpa = "/wɒt dɪˈstɪŋɡwɪʃɪz/",
            blendingExplanation = "Final /t/ in 'What' assimilates or glottalizes before initial /d/ in 'distinguishes' (/wɒʔ dɪˈstɪŋɡwɪʃɪz/)."
        )
    )

    val lexicalUpgrades: List<LexicalUpgradeItem> = listOf(
        LexicalUpgradeItem(
            id = "lex_01",
            domain = "Socioeconomics",
            b2Sentence = "This policy makes the gap between rich and poor people much bigger.",
            b2WeakTarget = "makes the gap ... much bigger",
            c1AcademicUpgrade = "widens socioeconomic disparities",
            c2NuancedUpgrade = "exacerbates structural socioeconomic polarization",
            c2FullModelSentence = "This fiscal policy exacerbates structural socioeconomic polarization.",
            ipa = "/ɪɡˈzæsəbeɪts ˈstrʌktʃərəl ˌsəʊsɪəʊˌiːkəˈnɒmɪk ˌpəʊləraɪˈzeɪʃən/",
            collocationNote = "Collocation: 'exacerbate / compound + disparities / polarization / inequality' (never 'make bigger')."
        ),
        LexicalUpgradeItem(
            id = "lex_02",
            domain = "Technology & Society",
            b2Sentence = "Smartphones and AI tools are everywhere in modern life today.",
            b2WeakTarget = "are everywhere in modern life",
            c1AcademicUpgrade = "have become pervasive in contemporary society",
            c2NuancedUpgrade = "exhibit a ubiquitous proliferation across contemporary life",
            c2FullModelSentence = "Algorithmic interfaces exhibit a ubiquitous proliferation across contemporary civic life.",
            ipa = "/juːˈbɪkwɪtəs prəˌlɪfəˈreɪʃən/",
            collocationNote = "Collocation: 'ubiquitous proliferation / pervasive integration' replaces B2 'everywhere'."
        ),
        LexicalUpgradeItem(
            id = "lex_03",
            domain = "Public Policy",
            b2Sentence = "The government's new rule had a very bad effect on small businesses.",
            b2WeakTarget = "had a very bad effect on",
            c1AcademicUpgrade = "exerted a detrimental impact on",
            c2NuancedUpgrade = "inflicted deleterious repercussions upon",
            c2FullModelSentence = "The regulatory mandate inflicted deleterious repercussions upon small-scale enterprises.",
            ipa = "/ˌdɛlɪˈtɪəriəs ˌriːpəˈkʌʃənz/",
            collocationNote = "Collocation: 'deleterious repercussions / adverse ramifications' replaces 'very bad effect'."
        ),
        LexicalUpgradeItem(
            id = "lex_04",
            domain = "Academic Argumentation",
            b2Sentence = "Many experts think that climate change is connected to mass migration.",
            b2WeakTarget = "Many experts think ... is connected to",
            c1AcademicUpgrade = "A growing consensus posits an interdependence between",
            c2NuancedUpgrade = "Empirical scholarship corroborates an inextricable nexus between",
            c2FullModelSentence = "Empirical scholarship corroborates an inextricable nexus between climatic destabilization and demographic displacement.",
            ipa = "/ˌɪnɪkˈstrɪkəbəl ˈnɛksəs/",
            collocationNote = "Collocation: 'corroborate / posit + an inextricable nexus / correlation' replaces 'think is connected'."
        ),
        LexicalUpgradeItem(
            id = "lex_05",
            domain = "Governance & Law",
            b2Sentence = "We need strict rules to stop big tech companies from misusing private data.",
            b2WeakTarget = "strict rules to stop",
            c1AcademicUpgrade = "stringent regulatory frameworks to deter",
            c2NuancedUpgrade = "robust statutory safeguards to circumscribe",
            c2FullModelSentence = "Legislators must enact robust statutory safeguards to circumscribe the predatory monetization of personal telemetry.",
            ipa = "/rəʊˈbʌst ˈstætʃʊtəri ˈseɪfɡɑːdz tə ˈsɜːkəmskraɪb/",
            collocationNote = "Collocation: 'statutory safeguards / stringent oversight + circumscribe / curb'."
        ),
        LexicalUpgradeItem(
            id = "lex_06",
            domain = "Education & Cognition",
            b2Sentence = "Memorizing facts for tests stops students from thinking deeply.",
            b2WeakTarget = "stops students from thinking deeply",
            c1AcademicUpgrade = "inhibits critical analytical inquiry",
            c2NuancedUpgrade = "stifles metacognitive autonomy and epistemological curiosity",
            c2FullModelSentence = "Rote pedagogical assessment stifles metacognitive autonomy and epistemological curiosity.",
            ipa = "/ˈstaɪfəlz ˌmɛtəˈkɒɡnətɪv ɔːˈtɒnəmi/",
            collocationNote = "Collocation: 'stifle / impede + metacognitive autonomy / critical inquiry'."
        ),
        LexicalUpgradeItem(
            id = "lex_07",
            domain = "Scientific Research",
            b2Sentence = "At first the idea looks true, but the evidence is actually very weak.",
            b2WeakTarget = "At first ... looks true ... very weak",
            c1AcademicUpgrade = "Superficially plausible, yet empirically fragile",
            c2NuancedUpgrade = "Ostensibly compelling, yet predicated upon tenuous empirical premises",
            c2FullModelSentence = "While ostensibly compelling, the hypothesis remains predicated upon tenuous empirical premises.",
            ipa = "/ɒsˈtɛnsəbli kəmˈpɛlɪŋ ... ˈtɛnjʊəs ɪmˈpɪrɪkəl ˈprɛmɪsɪz/",
            collocationNote = "Collocation: 'ostensibly compelling / superficially plausible' + 'predicated upon tenuous premises'."
        ),
        LexicalUpgradeItem(
            id = "lex_08",
            domain = "Environment & Ecology",
            b2Sentence = "Cutting down forests destroys animal homes and cannot be undone.",
            b2WeakTarget = "destroys ... and cannot be undone",
            c1AcademicUpgrade = "inflicts irreversible habitat degradation",
            c2NuancedUpgrade = "precipitates irrevocable ecological attrition",
            c2FullModelSentence = "Unchecked deforestation precipitates irrevocable ecological attrition across tropical biomes.",
            ipa = "/prɪˈsɪpɪteɪts ɪˈrɛvəkəbəl ˌiːkəˈlɒdʒɪkəl əˈtrɪʃən/",
            collocationNote = "Collocation: 'precipitate + irrevocable attrition / irreversible degradation'."
        ),
        LexicalUpgradeItem(
            id = "lex_09",
            domain = "Urban Planning",
            b2Sentence = "Living in huge cities often makes people feel lonely and disconnected.",
            b2WeakTarget = "makes people feel lonely and disconnected",
            c1AcademicUpgrade = "fosters social alienation and isolation",
            c2NuancedUpgrade = "engenders profound civic atomization and anomie",
            c2FullModelSentence = "Hyper-dense metropolitan environments frequently engender profound civic atomization and anomie.",
            ipa = "/ɪnˈdʒɛndəz prəˈfaʊnd ˈsɪvɪk ˌætəmaɪˈzeɪʃən/",
            collocationNote = "Collocation: 'engender / induce + civic atomization / social alienation'."
        ),
        LexicalUpgradeItem(
            id = "lex_10",
            domain = "Macroeconomics",
            b2Sentence = "Giving out too much free money can cause prices to go up very fast.",
            b2WeakTarget = "cause prices to go up very fast",
            c1AcademicUpgrade = "trigger rapid inflationary pressures",
            c2NuancedUpgrade = "catalyze a precipitous inflationary spiral",
            c2FullModelSentence = "Unanchored monetary expansion can catalyze a precipitous inflationary spiral.",
            ipa = "/ˈkætəlaɪz ə prɪˈsɪpɪtəs ɪnˈfleɪʃənəri ˈspaɪrəl/",
            collocationNote = "Collocation: 'catalyze / precipitate + a precipitous inflationary spiral'."
        ),
        LexicalUpgradeItem(
            id = "lex_11",
            domain = "Healthcare Policy",
            b2Sentence = "It is much better to stop diseases before they start than to pay for expensive hospital treatments later.",
            b2WeakTarget = "stop diseases before they start",
            c1AcademicUpgrade = "prioritize preventative public health interventions",
            c2NuancedUpgrade = "institutionalize prophylactic epidemiological interventions",
            c2FullModelSentence = "From a fiscal standpoint, states must institutionalize prophylactic epidemiological interventions over acute tertiary care.",
            ipa = "/ˌprɒfɪˈlæktɪk ˌɛpɪˌdiːmiəˈlɒdʒɪkəl ˌɪntəˈvɛnʃənz/",
            collocationNote = "Collocation: 'prophylactic / preventative interventions' vs. 'acute tertiary care'."
        ),
        LexicalUpgradeItem(
            id = "lex_12",
            domain = "Media & Democracy",
            b2Sentence = "Social media algorithms show people only things they already agree with.",
            b2WeakTarget = "show people only things they already agree with",
            c1AcademicUpgrade = "reinforce pre-existing ideological biases",
            c2NuancedUpgrade = "calcify epistemic echo chambers through algorithmic curation",
            c2FullModelSentence = "Engagement-maximizing feeds calcify epistemic echo chambers through algorithmic curation.",
            ipa = "/ˈkælsɪfaɪ ˌɛpɪˈstɛmɪk ˈɛkəʊ ˌtʃeɪmbəz/",
            collocationNote = "Collocation: 'calcify / entrench + epistemic echo chambers / partisan polarization'."
        ),
        LexicalUpgradeItem(
            id = "lex_13",
            domain = "Labor Economics",
            b2Sentence = "Gig economy jobs give workers freedom, but they have no job security.",
            b2WeakTarget = "give workers freedom, but they have no job security",
            c1AcademicUpgrade = "afford scheduling flexibility at the expense of employment stability",
            c2NuancedUpgrade = "confer nominal temporal autonomy while institutionalizing economic precarity",
            c2FullModelSentence = "Platform-mediated labor markets confer nominal temporal autonomy while institutionalizing economic precarity.",
            ipa = "/kənˈfɜː ˈnɒmɪnəl ˈtɛmpərəl ɔːˈtɒnəmi ... prɪˈkeərɪti/",
            collocationNote = "Collocation: 'confer temporal autonomy' + 'institutionalize economic precarity'."
        ),
        LexicalUpgradeItem(
            id = "lex_14",
            domain = "Cultural Globalization",
            b2Sentence = "Global brands are making every city in the world look the same.",
            b2WeakTarget = "making every city ... look the same",
            c1AcademicUpgrade = "driving global cultural homogenization",
            c2NuancedUpgrade = "eroding vernacular heritage through aesthetic homogenization",
            c2FullModelSentence = "Multinational retail conglomerates are eroding vernacular heritage through aesthetic homogenization.",
            ipa = "/ɪˈrəʊdɪŋ vəˈnækjʊlə ˈhɛrɪtɪdʒ θruː iːsˈθɛtɪk həˌmɒdʒənaɪˈzeɪʃən/",
            collocationNote = "Collocation: 'erode vernacular heritage' + 'cultural/aesthetic homogenization'."
        ),
        LexicalUpgradeItem(
            id = "lex_15",
            domain = "Criminal Justice",
            b2Sentence = "Putting people in prison for a long time does not stop them from doing crimes again.",
            b2WeakTarget = "Putting people in prison ... does not stop them from doing crimes again",
            c1AcademicUpgrade = "Punitive incarceration fails to reduce recidivism rates",
            c2NuancedUpgrade = "Retributive custodial sentencing proves ineffectual at curbing criminal recidivism",
            c2FullModelSentence = "Absent rehabilitative reintegration, retributive custodial sentencing proves ineffectual at curbing criminal recidivism.",
            ipa = "/rɪˈtrɪbjʊtɪv kʌˈstəʊdiəl ˈsɛntənsɪŋ ... rɪˈsɪdɪvɪzəm/",
            collocationNote = "Collocation: 'retributive custodial sentencing' + 'curb criminal recidivism'."
        )
    )
}
