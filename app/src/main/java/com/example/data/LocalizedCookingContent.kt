package com.example.data

import com.example.model.AppLanguage
import com.example.model.CookStep
import com.example.model.HeatLevel
import com.example.model.MealType
import com.example.model.Recipe

data class LocalizedStepText(
    val title: String,
    val instruction: String,
    val sensoryCue: String
)

data class LocalizedRecipeText(
    val title: String,
    val subtitle: String,
    val steps: Map<Int, LocalizedStepText>
)

data class AppUiStrings(
    val navStart: String,
    val navRecipes: String,
    val navBasics: String,
    val navHelper: String,
    val heroBadge: String,
    val heroHeadline: String,
    val heroCta: String,
    val homeSearchHint: String,
    val recipesTitle: String,
    val recipesSubtitle: String,
    val searchPlaceholder: String,
    val allFilter: String,
    val savedFilter: String,
    val startGuidedCook: String,
    val readStepAloud: String,
    val stopVoice: String,
    val voiceCommandLabel: String,
    val listeningLabel: String,
    val backButton: String,
    val nextStepButton: String,
    val finishButton: String,
    val lookListenHeader: String,
    val whyMattersHeader: String,
    val rescuePrompt: String,
    val voiceHintAutoOn: String,
    val voiceHintMuted: String,
    val timerDoneSpeechPrefix: String,
    val languageLabel: String
)

object LocalizedCookingContent {

    fun uiStrings(lang: AppLanguage): AppUiStrings = when (lang) {
        AppLanguage.ENGLISH -> AppUiStrings(
            navStart = "Start",
            navRecipes = "Recipes",
            navBasics = "Basics",
            navHelper = "Helper",
            heroBadge = "BEGINNER COOKING GUIDE",
            heroHeadline = "Cook with calm,\none pan at a time.",
            heroCta = "Start First Dish (8 min)",
            homeSearchHint = "Search ingredients (eggs, garlic) or meal (breakfast, dinner)...",
            recipesTitle = "Guided Recipes",
            recipesSubtitle = "Search by ingredient or meal type — with step timers & voice",
            searchPlaceholder = "Search eggs, pasta, chicken, breakfast, dinner...",
            allFilter = "All",
            savedFilter = "Saved",
            startGuidedCook = "Start Guided Cook",
            readStepAloud = "Read Step Aloud",
            stopVoice = "Stop Voice",
            voiceCommandLabel = "Voice Cmd",
            listeningLabel = "Listening...",
            backButton = "Back",
            nextStepButton = "Next Step",
            finishButton = "Finish & Plate!",
            lookListenHeader = "What to Look & Listen For",
            whyMattersHeader = "Why This Matters",
            rescuePrompt = "Oops! Something look off? Tap for Rescue Help",
            voiceHintAutoOn = "Auto-voice is ON — say \"Next\", \"Back\", \"Repeat\", \"Timer\", or \"Help\".",
            voiceHintMuted = "Auto-voice is muted — tap Read Step Aloud anytime.",
            timerDoneSpeechPrefix = "Time is up for",
            languageLabel = "Language"
        )
        AppLanguage.HINDI -> AppUiStrings(
            navStart = "शुरू",
            navRecipes = "रेसिपी",
            navBasics = "बेसिक्स",
            navHelper = "हेल्पर",
            heroBadge = "शुरुआती कुकिंग गाइड",
            heroHeadline = "आराम से पकाएं,\nएक समय में एक पैन।",
            heroCta = "पहली डिश शुरू करें (8 मिनट)",
            homeSearchHint = "सामग्री (अंडे, लहसुन) या मील (नाश्ता, डिनर) खोजें...",
            recipesTitle = "गाइडेड रेसिपी",
            recipesSubtitle = "सामग्री या मील टाइप से खोजें — टाइमर और वॉइस गाइड के साथ",
            searchPlaceholder = "अंडे, पास्ता, चिकन, नाश्ता, लंच, डिनर खोजें...",
            allFilter = "सभी",
            savedFilter = "सेव्ड",
            startGuidedCook = "गाइडेड कुकिंग शुरू करें",
            readStepAloud = "स्टेप सुनें",
            stopVoice = "वॉइस रोकें",
            voiceCommandLabel = "वॉइस कमांड",
            listeningLabel = "सुन रहा हूँ...",
            backButton = "पिछला",
            nextStepButton = "अगला स्टेप",
            finishButton = "परोसने के लिए तैयार!",
            lookListenHeader = "क्या देखें और सुनें",
            whyMattersHeader = "यह क्यों ज़रूरी है",
            rescuePrompt = "कुछ गड़बड़ लग रही है? मदद के लिए टैप करें",
            voiceHintAutoOn = "ऑटो-वॉइस चालू है — बोलें \"आगे\", \"पीछे\", \"दोहराएं\", \"टाइमर\", या \"मदद\"।",
            voiceHintMuted = "ऑटो-वॉइस बंद है — सुनने के लिए स्टेप सुनें दबाएं।",
            timerDoneSpeechPrefix = "समय पूरा हुआ:",
            languageLabel = "भाषा"
        )
        AppLanguage.MARATHI -> AppUiStrings(
            navStart = "सुरुवात",
            navRecipes = "रेसिपी",
            navBasics = "मूलभूत",
            navHelper = "मदतनीस",
            heroBadge = "नवशिक्यांसाठी कुकिंग गाईड",
            heroHeadline = "शांतपणे शिजवा,\nएका वेळी एकच पॅन.",
            heroCta = "पहिली डिश सुरू करा (८ मिनिटे)",
            homeSearchHint = "साहित्य (अंडी, लसूण) किंवा जेवण (नाश्ता, डिनर) शोधा...",
            recipesTitle = "मार्गदर्शित रेसिपी",
            recipesSubtitle = "साहित्य किंवा जेवणाच्या प्रकारानुसार शोधा — टायमर आणि आवाजासह",
            searchPlaceholder = "अंडी, पास्ता, चिकन, नाश्ता, लंच, डिनर शोधा...",
            allFilter = "सर्व",
            savedFilter = "जतन केलेले",
            startGuidedCook = "मार्गदर्शित कुकिंग सुरू करा",
            readStepAloud = "पायरी ऐका",
            stopVoice = "आवाज थांबवा",
            voiceCommandLabel = "वॉइस कमांड",
            listeningLabel = "ऐकत आहे...",
            backButton = "मागे",
            nextStepButton = "पुढील पायरी",
            finishButton = "वाढण्यासाठी तयार!",
            lookListenHeader = "काय पहावे आणि ऐकावे",
            whyMattersHeader = "हे का महत्त्वाचे आहे",
            rescuePrompt = "काही चुकले असे वाटते का? मदतीसाठी टॅप करा",
            voiceHintAutoOn = "ऑटो-आवाज सुरू आहे — बोला \"पुढे\", \"मागे\", \"पुन्हा\", \"टायमर\", किंवा \"मदत\".",
            voiceHintMuted = "ऑटो-आवाज बंद आहे — ऐकण्यासाठी पायरी ऐका दाबा.",
            timerDoneSpeechPrefix = "वेळ संपली आहे:",
            languageLabel = "भाषा"
        )
        AppLanguage.SPANISH -> AppUiStrings(
            navStart = "Inicio",
            navRecipes = "Recetas",
            navBasics = "Básicos",
            navHelper = "Ayuda",
            heroBadge = "GUÍA DE COCINA PARA PRINCIPIANTES",
            heroHeadline = "Cocina con calma,\nuna sartén a la vez.",
            heroCta = "Empezar primer plato (8 min)",
            homeSearchHint = "Busca ingredientes (huevos, ajo) o comida (desayuno, cena)...",
            recipesTitle = "Recetas Guiadas",
            recipesSubtitle = "Busca por ingrediente o tipo de comida — con voz y temporizador",
            searchPlaceholder = "Buscar huevos, pasta, pollo, desayuno, almuerzo, cena...",
            allFilter = "Todas",
            savedFilter = "Guardadas",
            startGuidedCook = "Iniciar Cocina Guiada",
            readStepAloud = "Escuchar Paso",
            stopVoice = "Detener Voz",
            voiceCommandLabel = "Comando Voz",
            listeningLabel = "Escuchando...",
            backButton = "Atrás",
            nextStepButton = "Siguiente",
            finishButton = "¡Servir Plato!",
            lookListenHeader = "Qué Observar y Escuchar",
            whyMattersHeader = "Por Qué Importa",
            rescuePrompt = "¿Algo se ve raro? Toca para Ayuda",
            voiceHintAutoOn = "Voz automática activada — di \"Siguiente\", \"Atrás\", \"Repetir\", \"Temporizador\" o \"Ayuda\".",
            voiceHintMuted = "Voz automática silenciada — toca Escuchar Paso cuando quieras.",
            timerDoneSpeechPrefix = "Se acabó el tiempo para",
            languageLabel = "Idioma"
        )
        AppLanguage.FRENCH -> AppUiStrings(
            navStart = "Accueil",
            navRecipes = "Recettes",
            navBasics = "Bases",
            navHelper = "Outils",
            heroBadge = "GUIDE CULINAIRE DÉBUTANT",
            heroHeadline = "Cuisinez sereinement,\nune poêle à la fois.",
            heroCta = "Premier plat (8 min)",
            homeSearchHint = "Cherchez un ingrédient (œufs, ail) ou un repas (dîner)...",
            recipesTitle = "Recettes Guidées",
            recipesSubtitle = "Recherche par ingrédient ou repas — avec minuteur et voix",
            searchPlaceholder = "Chercher œufs, pâtes, poulet, déjeuner, dîner...",
            allFilter = "Toutes",
            savedFilter = "Favoris",
            startGuidedCook = "Lancer la Cuisine Guidée",
            readStepAloud = "Lire l'étape",
            stopVoice = "Arrêter",
            voiceCommandLabel = "Cmd Vocale",
            listeningLabel = "À l'écoute...",
            backButton = "Retour",
            nextStepButton = "Étape suivante",
            finishButton = "Servir le plat !",
            lookListenHeader = "À observer et écouter",
            whyMattersHeader = "Pourquoi c'est important",
            rescuePrompt = "Un souci ? Appuyez pour l'aide",
            voiceHintAutoOn = "Voix auto activée — dites « Suivant », « Retour », « Répéter », « Minuteur » ou « Aide ».",
            voiceHintMuted = "Voix auto coupée — appuyez sur Lire l'étape à tout moment.",
            timerDoneSpeechPrefix = "Le temps est écoulé pour",
            languageLabel = "Langue"
        )
    }

    fun mealTypeLabel(mealType: MealType, lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> mealType.label
        AppLanguage.HINDI -> when (mealType) {
            MealType.BREAKFAST -> "नाश्ता"
            MealType.LUNCH -> "दोपहर का खाना"
            MealType.DINNER -> "डिनर"
        }
        AppLanguage.MARATHI -> when (mealType) {
            MealType.BREAKFAST -> "नाश्ता"
            MealType.LUNCH -> "दुपारचे जेवण"
            MealType.DINNER -> "रात्रीचे जेवण"
        }
        AppLanguage.SPANISH -> when (mealType) {
            MealType.BREAKFAST -> "Desayuno"
            MealType.LUNCH -> "Almuerzo"
            MealType.DINNER -> "Cena"
        }
        AppLanguage.FRENCH -> when (mealType) {
            MealType.BREAKFAST -> "Petit-déj"
            MealType.LUNCH -> "Déjeuner"
            MealType.DINNER -> "Dîner"
        }
    }

    fun heatLabel(heat: HeatLevel, lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> heat.label
        AppLanguage.HINDI -> when (heat) {
            HeatLevel.NONE -> "बिना आंच"
            HeatLevel.LOW -> "धीमी आंच"
            HeatLevel.MEDIUM_LOW -> "हल्की-मध्यम आंच"
            HeatLevel.MEDIUM -> "मध्यम आंच"
            HeatLevel.MEDIUM_HIGH -> "मध्यम-तेज़ आंच"
            HeatLevel.HIGH -> "तेज़ आंच"
            HeatLevel.OVEN_400 -> "ओवन 400°F"
        }
        AppLanguage.MARATHI -> when (heat) {
            HeatLevel.NONE -> "गॅसशिवाय"
            HeatLevel.LOW -> "मंद आच"
            HeatLevel.MEDIUM_LOW -> "हलकी-मध्यम आच"
            HeatLevel.MEDIUM -> "मध्यम आच"
            HeatLevel.MEDIUM_HIGH -> "मध्यम-मोठी आच"
            HeatLevel.HIGH -> "मोठी आच"
            HeatLevel.OVEN_400 -> "ओव्हन 400°F"
        }
        AppLanguage.SPANISH -> when (heat) {
            HeatLevel.NONE -> "Sin fuego"
            HeatLevel.LOW -> "Fuego bajo"
            HeatLevel.MEDIUM_LOW -> "Fuego medio-bajo"
            HeatLevel.MEDIUM -> "Fuego medio"
            HeatLevel.MEDIUM_HIGH -> "Fuego medio-alto"
            HeatLevel.HIGH -> "Fuego alto"
            HeatLevel.OVEN_400 -> "Horno 205°C"
        }
        AppLanguage.FRENCH -> when (heat) {
            HeatLevel.NONE -> "Hors feu"
            HeatLevel.LOW -> "Feu doux"
            HeatLevel.MEDIUM_LOW -> "Feu moyen-doux"
            HeatLevel.MEDIUM -> "Feu moyen"
            HeatLevel.MEDIUM_HIGH -> "Feu moyen-vif"
            HeatLevel.HIGH -> "Feu vif"
            HeatLevel.OVEN_400 -> "Four 205°C"
        }
    }

    fun localizedTitle(recipe: Recipe, lang: AppLanguage): String =
        translations[recipe.id]?.get(lang)?.title ?: recipe.title

    fun localizedSubtitle(recipe: Recipe, lang: AppLanguage): String =
        translations[recipe.id]?.get(lang)?.subtitle ?: recipe.subtitle

    fun localizedStep(recipeId: String, step: CookStep, lang: AppLanguage): LocalizedStepText {
        val t = translations[recipeId]?.get(lang)?.steps?.get(step.stepNumber)
        return t ?: LocalizedStepText(
            title = step.title,
            instruction = step.instruction,
            sensoryCue = step.sensoryCue
        )
    }

    private val translations: Map<String, Map<AppLanguage, LocalizedRecipeText>> = mapOf(
        "fluffy_eggs" to mapOf(
            AppLanguage.HINDI to LocalizedRecipeText(
                title = "क्रीमी सॉफ्ट स्क्रैम्बल्ड एग्स",
                subtitle = "गरम टोस्ट पर मखमली अंडे — पहला आसान व्यंजन",
                steps = mapOf(
                    1 to LocalizedStepText(
                        "अंडों को एकसार फेंटें",
                        "एक कटोरी में अंडे और चुटकी भर नमक डालें। कांटे से 20 सेकंड तक अच्छी तरह फेंटें जब तक सफेदी अलग न दिखे।",
                        "चमकदार पीला घोल, जिसमें सफेद धारियां न हों।"
                    ),
                    2 to LocalizedStepText(
                        "धीमी आंच पर मक्खन पिघलाएं",
                        "पैन को धीमी आंच पर रखें। मक्खन डालें और घुमाते हुए पिघलाएं। इसे भूरा न होने दें।",
                        "हल्की झाग के साथ मीठी खुशबू।"
                    ),
                    3 to LocalizedStepText(
                        "धीरे-धीरे नरम परतें बनाएं",
                        "अंडे डालें। 15 सेकंड रुकें, फिर स्पैचुला से धीरे-धीरे तले से समेटें ताकि नरम परतें बनें।",
                        "धीमी और शांत आंच में नरम दही जैसी परतें।"
                    ),
                    4 to LocalizedStepText(
                        "हल्का गीला रहते ही आंच बंद करें",
                        "जब अंडे 85% पक जाएं और चमकदार दिखें, तब गैस बंद करें। 20 सेकंड पैन में रखें और टोस्ट पर परोसें।",
                        "नरम, चमकदार अंडे जो सूखे न लगें।"
                    )
                )
            ),
            AppLanguage.MARATHI to LocalizedRecipeText(
                title = "मऊ क्रीमी स्क्रॅम्बल्ड अंडी",
                subtitle = "गरम टोस्टवर मऊ अंडी — शिकण्यासाठी उत्तम पहिली डिश",
                steps = mapOf(
                    1 to LocalizedStepText(
                        "अंडी एकसंध फेटून घ्या",
                        "एका वाटीत अंडी आणि चिमूटभर मीठ घ्या. २० सेकंद काट्याने छान फेटून घ्या.",
                        "पांढरे थर न दिसता एकसारखे पिवळे मिश्रण."
                    ),
                    2 to LocalizedStepText(
                        "मंद आचेवर बटर वितळवा",
                        "पॅन मंद आचेवर ठेवा. बटर घालून हळूवार पसरवा, करपू देऊ नका.",
                        "शांत फेस आणि गोडसर सुगंध."
                    ),
                    3 to LocalizedStepText(
                        "हळुवार मऊ घड्या घाला",
                        "अंडी ओता. १५ सेकंद थांबा आणि स्पॅच्युलाने हळूहळू तळापासून दुमडा.",
                        "मोठा आवाज न होता मऊ रेशमी थर तयार होतील."
                    ),
                    4 to LocalizedStepText(
                        "थोडे ओलसर असतानाच गॅस बंद करा",
                        "अंडी ८५% शिजल्यावर गॅस बंद करा. २० सेकंद पॅनमध्ये ठेवून टोस्टवर वाढा.",
                        "मऊ आणि चमकदार अंडी."
                    )
                )
            ),
            AppLanguage.SPANISH to LocalizedRecipeText(
                title = "Huevos Revueltos Cremosos",
                subtitle = "Huevos suaves sobre pan tostado — ideal para empezar",
                steps = mapOf(
                    1 to LocalizedStepText(
                        "Bate hasta lograr un amarillo uniforme",
                        "Rompe los huevos en un tazón con una pizca de sal. Bate 20 segundos con tenedor hasta que no queden claras sueltas.",
                        "Líquido amarillo liso sin hilos blancos."
                    ),
                    2 to LocalizedStepText(
                        "Derrite la mantequilla a fuego bajo",
                        "Pon la sartén a fuego BAJO. Agrega la mantequilla y muévela hasta derretir sin que se dore.",
                        "Espuma suave y aroma dulce, sin chisporroteo fuerte."
                    ),
                    3 to LocalizedStepText(
                        "Forma pliegues suaves lentamente",
                        "Vierte los huevos. Espera 15 segundos y desliza la espátula suavemente formando ondas cremosas.",
                        "Cuajos tiernos y silenciosos."
                    ),
                    4 to LocalizedStepText(
                        "Retira del fuego cuando brillen",
                        "Apaga la estufa al 85% de cocción, deja reposar 20 segundos y sirve sobre pan tostado.",
                        "Textura brillante y húmeda sin resecarse."
                    )
                )
            ),
            AppLanguage.FRENCH to LocalizedRecipeText(
                title = "Œufs Brouillés Crémeux",
                subtitle = "Œufs veloutés sur pain grillé — idéal pour débuter",
                steps = mapOf(
                    1 to LocalizedStepText(
                        "Fouettez jusqu'à obtenir un mélange lisse",
                        "Cassez les œufs dans un bol avec une pincée de sel. Battez 20 secondes jusqu'à homogénéité.",
                        "Mélange jaune uniforme sans traces de blanc."
                    ),
                    2 to LocalizedStepText(
                        "Faites fondre le beurre à feu doux",
                        "Chauffez la poêle à feu DOUX et faites fondre le beurre sans le laisser brunir.",
                        "Mousse légère et douce odeur lactée."
                    ),
                    3 to LocalizedStepText(
                        "Ramenez doucement vers le centre",
                        "Versez les œufs, attendez 15 secondes puis pliez doucement à la spatule.",
                        "Formation lente de rubans moelleux sans grésillement."
                    ),
                    4 to LocalizedStepText(
                        "Retirez du feu encore brillants",
                        "Coupez le feu à 85% de cuisson, patientez 20 secondes et servez sur le toast.",
                        "Œufs brillants, souples et jamais secs."
                    )
                )
            )
        ),
        "aglio_olio" to mapOf(
            AppLanguage.HINDI to LocalizedRecipeText(
                title = "गार्लिक और ऑलिव ऑयल स्पेगेटी",
                subtitle = "सिर्फ 5 चीज़ों से सिल्की रेस्टोरेंट जैसा पास्ता",
                steps = mapOf(
                    1 to LocalizedStepText("नमकीन पानी उबालें और लहसुन काटें", "पतीले में पानी और 1 बड़ा चम्मच नमक डालकर तेज़ आंच पर ढक दें। तब तक लहसुन की पतली स्लाइस काटें।", "एक जैसी पतली लहसुन की स्लाइस।"),
                    2 to LocalizedStepText("पास्ता अल-देंते पकाएं", "पानी उबलने पर स्पेगेटी डालें और पैकेट के समय से 1 मिनट कम पकाएं।", "तेज़ उबाल; पास्ता बाहर से नरम और बीच में हल्का सख्त।"),
                    3 to LocalizedStepText("तेल में लहसुन हल्का सुनहरा करें", "पैन में हल्की आंच पर ऑलिव ऑयल और लहसुन को हल्का सुनहरा होने तक पकाएं, भूरा न करें।", "लहसुन के किनारों पर छोटे बुलबुले और मीठी खुशबू।"),
                    4 to LocalizedStepText("पास्ता का पानी मिलाकर चमकदार सॉस बनाएं", "आधा कप पास्ता का पानी बचाएं और पैन में पास्ता के साथ धीमी आंच पर 1 मिनट टॉस करें।", "तेल और पानी मिलकर क्रीमी सॉस बन जाएगी।")
                )
            ),
            AppLanguage.MARATHI to LocalizedRecipeText(
                title = "लसूण आणि ऑलिव्ह ऑईल स्पॅगेटी",
                subtitle = "फक्त ५ साहित्यांपासून सिल्की पास्ता",
                steps = mapOf(
                    1 to LocalizedStepText("मीठ घालून पाणी उकळा आणि लसूण चिरा", "पातेल्यात पाणी व १ चमचा मीठ घालून मोठ्या आचेवर झाकून ठेवा. लसणाचे पातळ काप करा.", "लसणाचे एकसारखे पातळ काप."),
                    2 to LocalizedStepText("पास्ता शिजवून घ्या", "पाणी उकळल्यावर पास्ता घाला आणि पॅकेटवरील वेळेपेक्षा १ मिनिट कमी शिजवा.", "पास्ता मऊ पण मध्यभागी थोडा घट्ट हवा."),
                    3 to LocalizedStepText("तेलात लसूण हलका सोनेरी करा", "पॅनमध्ये मंद-मध्यम आचेवर ऑलिव्ह ऑईल आणि लसूण हलका सोनेरी होईपर्यंत परतवा.", "लसणाभोवती बारीक बुडबुडे आणि छान सुगंध."),
                    4 to LocalizedStepText("पास्त्याचे पाणी घालून टॉस करा", "अर्धा कप पास्त्याचे पाणी काढून ठेवा आणि पॅनमध्ये पास्त्यासोबत १ मिनिट मंद आचेवर मिसळा.", "चमकदार आणि क्रीमी कोटिंग तयार होईल.")
                )
            ),
            AppLanguage.SPANISH to LocalizedRecipeText(
                title = "Espaguetis con Ajo y Aceite",
                subtitle = "Pasta sedosa con 5 ingredientes de despensa",
                steps = mapOf(
                    1 to LocalizedStepText("Hierve agua con sal y corta el ajo", "Hierve agua con sal tapada a fuego alto y corta el ajo en láminas finas.", "Láminas de ajo finas y parejas."),
                    2 to LocalizedStepText("Cuece la pasta al dente", "Agrega los espaguetis al agua hirviendo y cocina 1 minuto menos del tiempo indicado.", "Agua burbujeando y pasta firme en el centro."),
                    3 to LocalizedStepText("Perfuma el aceite con ajo", "Calienta aceite de oliva y ajo a fuego medio-bajo hasta que quede dorado pálido.", "Burbujas suaves alrededor del ajo, nunca marrón oscuro."),
                    4 to LocalizedStepText("Emulsiona con agua de cocción", "Añade ¼ de taza de agua de la pasta y mezcla a fuego bajo 60 segundos.", "Salsa brillante que envuelve cada hebra.")
                )
            ),
            AppLanguage.FRENCH to LocalizedRecipeText(
                title = "Spaghetti à l'Ail et Huile d'Olive",
                subtitle = "Pâtes soyeuses avec 5 ingrédients simples",
                steps = mapOf(
                    1 to LocalizedStepText("Faites bouillir l'eau salée et émincez l'ail", "Portez l'eau salée à ébullition à feu vif et coupez l'ail en fines lamelles.", "Lamelles d'ail régulières."),
                    2 to LocalizedStepText("Cuisez les pâtes al dente", "Plongez les spaghettis et cuisez 1 minute de moins que le paquet.", "Eau en ébullition et pâte souple à cœur ferme."),
                    3 to LocalizedStepText("Dorez doucement l'ail", "Faites infuser l'ail dans l'huile d'olive à feu moyen-doux sans le brûler.", "Petites bulles calmes autour de l'ail doré clair."),
                    4 to LocalizedStepText("Émulsionnez avec l'eau de cuisson", "Ajoutez un peu d'eau des pâtes et mélangez 60 secondes à feu doux.", "Sauce brillante qui nappe les pâtes.")
                )
            )
        ),
        "honey_soy_chicken" to mapOf(
            AppLanguage.HINDI to LocalizedRecipeText(
                title = "हनी-सोया चिकन और ब्रोकली बाउल",
                subtitle = "एक पैन में चमकदार ग्लेज़ चिकन और चावल",
                steps = mapOf(
                    1 to LocalizedStepText("सॉस मिलाएं और चिकन सुखाएं", "कटोरी में सोया सॉस, शहद और लहसुन मिलाएं। चिकन के टुकड़ों को कागज़ से सुखा लें।", "सूखी सतह से चिकन सुनहरा भुनता है।"),
                    2 to LocalizedStepText("चिकन को बिना हिलाए सेकें", "मध्यम-तेज़ आंच पर गर्म तेल में चिकन को दूरी पर रखें और 3 मिनट बिना हिलाए सेकें।", "तेज़ छनछनाहट और नीचे से सुनहरा रंग।"),
                    3 to LocalizedStepText("पलटें और ब्रोकली भाप में पकाएं", "चिकन पलटें, ब्रोकली और 2 चम्मच पानी डालें, 3 मिनट पकाएं।", "चमकदार हरी नरम-कुरकुरी ब्रोकली।"),
                    4 to LocalizedStepText("ग्लेज़ डालकर गाढ़ा होने तक पकाएं", "हनी-सोया सॉस डालें और 75 सेकंड तक उबालें जब तक चमकदार कोटिंग न बन जाए।", "चमचमाते बड़े बुलबुले और चिपचिपा ग्लेज़।")
                )
            ),
            AppLanguage.MARATHI to LocalizedRecipeText(
                title = "हनी-सोया चिकन आणि ब्रोकोली बाउल",
                subtitle = "एकाच पॅनमध्ये झटपट चविष्ट चिकन राईस बाउल",
                steps = mapOf(
                    1 to LocalizedStepText("सॉस मिसळा आणि चिकन कोरडे करा", "वाटीत सोया सॉस, मध आणि लसूण मिसळा. चिकन टिश्यूने टिपून कोरडे करा.", "कोरडे चिकन छान सोनेरी भाजते."),
                    2 to LocalizedStepText("चिकन न हलवता भाजून घ्या", "गरम तेलात चिकनचे तुकडे अंतर ठेवून मांडा आणि ३ मिनिटे हलवू नका.", "खालची बाजू छान सोनेरी होईल."),
                    3 to LocalizedStepText("चिकन उलटा आणि ब्रोकोली वाफवा", "चिकन उलटून बाजूला ब्रोकोली व २ चमचे पाणी घाला आणि ३ मिनिटे शिजवा.", "हिरवीगार कुरकुरीत ब्रोकोली."),
                    4 to LocalizedStepText("ग्लेझ घालून घट्ट होऊ द्या", "हनी-सोया सॉस ओता आणि ७५ सेकंद शिजवून भातावर वाढा.", "चमकदार घट्ट सॉस कोटिंग.")
                )
            ),
            AppLanguage.SPANISH to LocalizedRecipeText(
                title = "Pollo Miel-Soja con Brócoli",
                subtitle = "Pollo glaseado en una sartén sobre arroz",
                steps = mapOf(
                    1 to LocalizedStepText("Mezcla la salsa y seca el pollo", "Bate salsa de soja, miel y ajo. Seca el pollo con papel de cocina.", "Superficie seca para dorar bien."),
                    2 to LocalizedStepText("Sella el pollo sin moverlo", "Coloca el pollo separado en aceite caliente y déjalo quieto 3 minutos.", "Chisporroteo firme y base dorada."),
                    3 to LocalizedStepText("Voltea y cocina el brócoli", "Voltea el pollo, añade brócoli con 2 cucharadas de agua y cocina 3 minutos.", "Brócoli verde brillante y tierno."),
                    4 to LocalizedStepText("Glasea hasta espesar", "Vierte la salsa y cocina 75 segundos hasta que espese brillante.", "Burbujas densas y salsa brillante.")
                )
            ),
            AppLanguage.FRENCH to LocalizedRecipeText(
                title = "Poulet Miel-Soja et Brocoli",
                subtitle = "Poulet laqué en une poêle sur riz chaud",
                steps = mapOf(
                    1 to LocalizedStepText("Préparez la sauce et séchez le poulet", "Mélangez sauce soja, miel et ail. Épongez le poulet.", "Surface sèche pour une belle coloration."),
                    2 to LocalizedStepText("Saisissez sans remuer", "Déposez le poulet espacé dans l'huile chaude 3 minutes sans toucher.", "Grésillement franc et dessous doré."),
                    3 to LocalizedStepText("Retournez et cuisez le brocoli", "Ajoutez le brocoli avec 2 cuillères d'eau et cuisez 3 minutes.", "Brocoli vert éclatant et croquant."),
                    4 to LocalizedStepText("Nappez avec le glaçage", "Versez la sauce et laissez épaissir 75 secondes.", "Glaçage brillant qui enrobe le plat.")
                )
            )
        ),
        "crispy_rice_egg" to mapOf(
            AppLanguage.HINDI to LocalizedRecipeText(
                title = "क्रिस्पी फ्राइड एग और राइस",
                subtitle = "10 मिनट में बचे हुए चावल के साथ कुरकुरा अंडा",
                steps = mapOf(
                    1 to LocalizedStepText("पहले चावल गर्म करें", "चावल पर हल्का पानी छिड़ककर 60 सेकंड गर्म करें और बाउल में निकालें।", "भाप निकलते खिले-खिले चावल।"),
                    2 to LocalizedStepText("तेल के चमकने की जांच करें", "मध्यम-तेज़ आंच पर 45 सेकंड तेल गर्म करें जब तक पानी जैसा हल्का बहने लगे।", "धुआं बिना उठे तेल में हल्की लहरें।"),
                    3 to LocalizedStepText("अंडा फोड़ें और किनारे कुरकुरे करें", "गर्म तेल में अंडा डालें और 2 मिनट तक बिना हिलाए तलें।", "सुनहरे जालीदार किनारे और नरम पीली ज़र्दी।"),
                    4 to LocalizedStepText("चावल पर रखकर परोसें", "अंडे को गर्म चावल पर रखें और सोया सॉस डालें।", "चावल पर मलाईदार सुनहरी ज़र्दी।")
                )
            ),
            AppLanguage.MARATHI to LocalizedRecipeText(
                title = "कुरकुरीत तळलेले अंडे आणि भात",
                subtitle = "१० मिनिटांत शिल्लक भातासोबत खमंग अंडे",
                steps = mapOf(
                    1 to LocalizedStepText("भात गरम करून घ्या", "भातावर थोडे पाणी शिंपडून ६० सेकंद गरम करा आणि वाडग्यात काढा.", "वाफाळलेला मोकळा भात."),
                    2 to LocalizedStepText("तेल गरम झाल्याची तपासणी करा", "मध्यम-मोठ्या आचेवर ४५ सेकंद तेल तापवा.", "धूर न येता तेलावर हलक्या लाटा दिसतील."),
                    3 to LocalizedStepText("अंडे तळून कडा कुरकुरीत करा", "गरम तेलात अंडे सोडा आणि २ मिनिटे न हलवता तळा.", "सोनेरी कुरकुरीत कडा आणि मऊ पिवळा बलक."),
                    4 to LocalizedStepText("भातावर ठेवून वाढा", "गरम भातावर अंडे ठेवा आणि सोया सॉस घाला.", "भातासोबत मऊ बलकाची चविष्ट चव.")
                )
            ),
            AppLanguage.SPANISH to LocalizedRecipeText(
                title = "Arroz Tibio y Huevo Crujiente",
                subtitle = "Bordes dorados crujientes sobre arroz en 10 minutos",
                steps = mapOf(
                    1 to LocalizedStepText("Calienta el arroz primero", "Calienta el arroz 60 segundos con un chorrito de agua y pásalo al tazón.", "Granos sueltos y humeantes."),
                    2 to LocalizedStepText("Prueba el brillo del aceite", "Calienta el aceite 45 segundos a fuego medio-alto hasta que brille.", "El aceite fluye rápido sin humear."),
                    3 to LocalizedStepText("Fríe hasta dorar los bordes", "Desliza los huevos en el aceite caliente y cocina 2 minutos sin mover.", "Bordes dorados y yema jugosa."),
                    4 to LocalizedStepText("Sirve sobre el arroz", "Coloca los huevos sobre el arroz tibio y rocía salsa de soja.", "Yema cremosa como salsa instantánea.")
                )
            ),
            AppLanguage.FRENCH to LocalizedRecipeText(
                title = "Riz Chaud & Œuf Croustillant",
                subtitle = "Bords dorés et dentelés sur riz en 10 minutes",
                steps = mapOf(
                    1 to LocalizedStepText("Réchauffez d'abord le riz", "Chauffez le riz 60 secondes avec une goutte d'eau.", "Grains chauds et aériens."),
                    2 to LocalizedStepText("Testez le scintillement de l'huile", "Chauffez l'huile 45 secondes à feu moyen-vif sans fumer.", "L'huile glisse vite comme de l'eau."),
                    3 to LocalizedStepText("Faites dorer les bords", "Glissez les œufs dans l'huile chaude et laissez cuire 2 minutes.", "Blanc croustillant et jaune coulant."),
                    4 to LocalizedStepText("Servez sur le riz", "Déposez sur le riz chaud avec un filet de sauce soja.", "Jaune fondant sur le riz.")
                )
            )
        ),
        "sheet_pan_salmon" to mapOf(
            AppLanguage.HINDI to LocalizedRecipeText(
                title = "शीट-पैन लेमन हर्ब सैल्मन",
                subtitle = "ओवन में भुनी हुई जूसी मछली और बेबी आलू",
                steps = mapOf(
                    1 to LocalizedStepText("ओवन प्रीहीट करें और आलू शुरू करें", "400°F पर ओवन गर्म करें। कटे आलू में तेल व नमक लगाकर 10 मिनट भूनें।", "आलू के कटे किनारे सुनहरे होंगे।"),
                    2 to LocalizedStepText("सैल्मन तैयार करें", "सैल्मन को सुखाकर तेल, नमक और नींबू के स्लाइस लगाएं।", "बराबर तेल की परत।"),
                    3 to LocalizedStepText("आलू और सैल्मन साथ पकाएं", "ट्रे के बीच में सैल्मन रखकर 10-12 मिनट और बेक करें।", "कांटे से दबाने पर मछली आसानी से अलग हो।")
                )
            ),
            AppLanguage.MARATHI to LocalizedRecipeText(
                title = "ओव्हन लेमन हर्ब सॅल्मन",
                subtitle = "ओव्हनमध्ये भाजलेले मऊ सॅल्मन आणि छोटे बटाटे",
                steps = mapOf(
                    1 to LocalizedStepText("ओव्हन गरम करून बटाटे भाजा", "४००°F वर अर्धे कापलेले बटाटे तेल लावून १० मिनिटे भाजा.", "बटाट्याच्या कडा सोनेरी होतील."),
                    2 to LocalizedStepText("सॅल्मन तयार करा", "सॅल्मन कोरडे करून तेल, मीठ व लिंबाचे काप ठेवा.", "सगळीकडे एकसमान तेल."),
                    3 to LocalizedStepText("दोन्ही एकत्र बेक करा", "ट्रेच्या मध्यभागी सॅल्मन ठेवून १०-१२ मिनिटे बेक करा.", "काट्याने मासे सहज वेगळे होतील.")
                )
            ),
            AppLanguage.SPANISH to LocalizedRecipeText(
                title = "Salmón al Horno con Limón y Papas",
                subtitle = "Salmón jugoso y papas tiernas en una bandeja",
                steps = mapOf(
                    1 to LocalizedStepText("Precalienta y empieza las papas", "Hornea las papas partidas con aceite y sal durante 10 minutos a 205°C.", "Lados cortados dorándose."),
                    2 to LocalizedStepText("Prepara el salmón", "Seca el salmón, frota con aceite, sal y rodajas de limón.", "Capa pareja de aceite y hierbas."),
                    3 to LocalizedStepText("Hornea todo junto", "Coloca el salmón al centro y hornea 10–12 minutos más.", "Se desmenuza suave al tocar con tenedor.")
                )
            ),
            AppLanguage.FRENCH to LocalizedRecipeText(
                title = "Saumon Rôti au Citron et Pommes de Terre",
                subtitle = "Saumon fondant et pommes de terre dorées au four",
                steps = mapOf(
                    1 to LocalizedStepText("Préchauffez et lancez les pommes de terre", "Enfournez les pommes de terre huilées 10 minutes à 205°C.", "Faces coupées bien dorées."),
                    2 to LocalizedStepText("Préparez le saumon", "Séchez les filets, huilez, salez et ajoutez les rondelles de citron.", "Assaisonnement uniforme."),
                    3 to LocalizedStepText("Rôtissez ensemble", "Placez le saumon au centre et cuisez 10 à 12 minutes.", "La chair s'effeuille facilement à la fourchette.")
                )
            )
        ),
        "tomato_basil_soup" to mapOf(
            AppLanguage.HINDI to LocalizedRecipeText(
                title = "10-मिनट टोमैटो बेसिल सूप और टोस्ट",
                subtitle = "गर्मागर्म टमाटर का सूप और कुरकुरा चीज़ सैंडविच",
                steps = mapOf(
                    1 to LocalizedStepText("टमाटर सूप को धीमी आंच पर उबालें", "मक्खन और लहसुन के साथ टमाटर प्यूरी और पानी डालकर हल्की आंच पर 7 मिनट पकाएं।", "शांत छोटे बुलबुले, छींटे नहीं।"),
                    2 to LocalizedStepText("सुनहरा ग्रिल्ड चीज़ टोस्ट बनाएं", "ब्रेड पर मक्खन और चीज़ लगाकर तवे पर दोनों तरफ 3 मिनट सुनहरा सेकें।", "कुरकुरी ब्रेड और पिघलता चीज़।"),
                    3 to LocalizedStepText("ताज़ी तुलसी डालकर परोसें", "गैस बंद करके तुलसी के पत्ते डालें और सूप के साथ परोसें।", "ताज़ी तुलसी की मीठी खुशबू।")
                )
            ),
            AppLanguage.MARATHI to LocalizedRecipeText(
                title = "१०-मिनिट टोमॅटो बेसिल सूप आणि टोस्ट",
                subtitle = "गरमागरम टोमॅटो सूप आणि कुरकुरीत चीझ टोस्ट",
                steps = mapOf(
                    1 to LocalizedStepText("टोमॅटो सूप मंद आचेवर शिजवा", "बटर आणि लसणासोबत टोमॅटो प्युरी ७ मिनिटे मंद आचेवर उकळा.", "शांत बुडबुडे, उडू देऊ नका."),
                    2 to LocalizedStepText("सोनेरी ग्रिल्ड चीझ टोस्ट करा", "ब्रेडला बटर व चीझ लावून तव्यावर दोन्ही बाजूंनी ३ मिनिटे भाजा.", "कुरकुरीत ब्रेड आणि वितळलेले चीझ."),
                    3 to LocalizedStepText("तुळशीची पाने घालून वाढा", "गॅस बंद करून ताजी पाने घाला आणि गरम सूप वाढा.", "ताज्या पानांचा छान सुगंध.")
                )
            ),
            AppLanguage.SPANISH to LocalizedRecipeText(
                title = "Sopa de Tomate y Sándwich Fundido",
                subtitle = "Sopa suave en 10 minutos con pan dorado con queso",
                steps = mapOf(
                    1 to LocalizedStepText("Hierve suave el tomate", "Derrite mantequilla con ajo, añade tomate triturado y cocina lento 7 minutos.", "Burbujas lentas sin salpicar."),
                    2 to LocalizedStepText("Tuesta el sándwich de queso", "Unta mantequilla por fuera y dora 3 minutos por lado a fuego medio-bajo.", "Pan crujiente y queso derretido."),
                    3 to LocalizedStepText("Termina con albahaca fresca", "Apaga el fuego, agrega albahaca y sirve caliente.", "Aroma fresco de albahaca.")
                )
            ),
            AppLanguage.FRENCH to LocalizedRecipeText(
                title = "Soupe Tomate-Basilic & Croque Doré",
                subtitle = "Velouté express avec pain grillé au fromage fondant",
                steps = mapOf(
                    1 to LocalizedStepText("Laissez mijoter les tomates", "Faites fondre beurre et ail, ajoutez les tomates et mijotez 7 minutes.", "Frémissement doux sans éclaboussures."),
                    2 to LocalizedStepText("Dorez le croque au fromage", "Beurrez l'extérieur du pain et dorez 3 minutes par face.", "Pain doré et fromage fondant."),
                    3 to LocalizedStepText("Ajoutez le basilic et servez", "Hors du feu, ajoutez le basilic déchiré et servez chaud.", "Parfum frais de basilic.")
                )
            )
        )
    )
}
