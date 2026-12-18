package com.example.data

import com.example.R
import com.example.model.ConversionStaple
import com.example.model.CookStep
import com.example.model.HeatLevel
import com.example.model.Ingredient
import com.example.model.MealType
import com.example.model.Recipe
import com.example.model.RecipeVisualStyle
import com.example.model.RescueTip
import com.example.model.SkillDiagramType
import com.example.model.SkillLesson
import com.example.model.SkillLevel
import com.example.model.SkillStep
import com.example.model.StarterTool
import com.example.model.StepVisualType
import com.example.model.SubstitutionItem

object CookingCatalog {

    val dailyTips: List<String> = listOf(
        "Read the whole recipe once before turning on the stove — surprises disappear when everything is measured first.",
        "If a pan starts smoking before food goes in, slide it off the burner for 20 seconds to reset the heat.",
        "Cold food sticks less to a warm, oiled pan than to a cold pan. Always let oil shimmer for 30 seconds first.",
        "Food keeps cooking from leftover heat even after you turn off the burner. Take eggs and pasta off 30 seconds early.",
        "Taste your food before serving! If it tastes flat even after salting, a squeeze of lemon wakes everything up.",
        "Keep a damp towel under your cutting board so it never slides while you chop."
    )

    val starterTools: List<StarterTool> = listOf(
        StarterTool(
            id = "tool_skillet",
            name = "10-inch Nonstick or Stainless Skillet",
            whyYouNeedIt = "Handles 80% of beginner meals: eggs, stir-fries, pan-seared chicken, and crispy toast.",
            budgetTip = "A mid-weight nonstick skillet makes eggs and cleanup effortless on day one."
        ),
        StarterTool(
            id = "tool_knife",
            name = "8-inch Chef's Knife",
            whyYouNeedIt = "One sharp, comfortable knife is far safer and faster than five dull steak knives.",
            budgetTip = "Look for a stamped stainless chef's knife with a textured handle that feels balanced."
        ),
        StarterTool(
            id = "tool_board",
            name = "Large Wooden or Thick Plastic Board",
            whyYouNeedIt = "Gives ingredients room so veggies don't roll onto the floor while you chop.",
            budgetTip = "Put a damp paper towel underneath so it locks firmly to the counter."
        ),
        StarterTool(
            id = "tool_pot",
            name = "3-Quart Medium Saucepan with Lid",
            whyYouNeedIt = "Essential for boiling pasta, simmering soup, and steaming fluffy rice.",
            budgetTip = "A clear glass lid lets you see simmering bubbles without lifting it."
        ),
        StarterTool(
            id = "tool_spatula",
            name = "Silicone Spatula & Wooden Spoon",
            whyYouNeedIt = "Won't scratch pans, scrapes every drop of sauce, and handles gentle egg folding.",
            budgetTip = "Heat-resistant silicone (up to 450°F) replaces three single-use tools."
        ),
        StarterTool(
            id = "tool_sheet",
            name = "Rimmed Baking Sheet (Half Sheet)",
            whyYouNeedIt = "Roasts veggies, salmon, and chicken together with almost zero hands-on effort.",
            budgetTip = "Line with parchment paper or foil for 10-second cleanup."
        )
    )

    val recipes: List<Recipe> = listOf(
        Recipe(
            id = "fluffy_eggs",
            title = "Creamy Soft Scrambled Eggs",
            subtitle = "Velvety curds on warm toast — the #1 confidence builder",
            mealType = MealType.BREAKFAST,
            level = SkillLevel.LEVEL_1_FIRST_STEPS,
            totalMinutes = 8,
            baseServings = 1,
            skillTags = listOf("No Knife Needed", "Low Heat", "8 min"),
            equipmentNeeded = listOf("8–10\" Nonstick Skillet", "Mixing Bowl", "Fork or Whisk", "Silicone Spatula"),
            whyStartHere = "Eggs react visibly to heat in seconds, making them the fastest way to learn stove temperature control.",
            imageResId = R.drawable.img_recipe_eggs,
            visualStyle = RecipeVisualStyle.EGGS,
            commonMistake = "Cooking on medium-high heat! High heat squeezes moisture out and turns eggs dry and rubbery.",
            ingredients = listOf(
                Ingredient("egg_eggs", "Large eggs", 3.0, "whole", "cracked into a bowl"),
                Ingredient("egg_butter", "Unsalted butter", 1.0, "tbsp", "cut into 2 pieces"),
                Ingredient("egg_salt", "Kosher or table salt", 0.25, "tsp", "a small pinch"),
                Ingredient("egg_pepper", "Black pepper", 0.0, "", "freshly cracked"),
                Ingredient("egg_bread", "Thick toast", 1.0, "slice", "optional for serving"),
                Ingredient("egg_chives", "Fresh chives or green onion", 1.0, "tbsp", "snipped with scissors")
            ),
            steps = listOf(
                CookStep(
                    stepNumber = 1,
                    title = "Whisk until uniformly golden",
                    instruction = "Crack the eggs into a bowl with a pinch of salt. Beat briskly with a fork for 20 seconds until no clear egg-white streaks remain.",
                    sensoryCue = "Smooth, bright yellow liquid with tiny surface bubbles — no stringy whites.",
                    heatLevel = HeatLevel.NONE,
                    visualType = StepVisualType.WHISK_EGGS,
                    timerSeconds = 20,
                    timerLabel = "Whisk eggs",
                    whyItMatters = "Salt added before cooking relaxes egg proteins so they stay tender instead of weeping water.",
                    rescueTips = listOf(
                        RescueTip("Dropped a bit of eggshell in?", "Use the larger half of the broken shell to scoop it out — shell attracts shell cleanly!")
                    )
                ),
                CookStep(
                    stepNumber = 2,
                    title = "Melt butter gently on Low",
                    instruction = "Set your skillet over LOW heat. Add the butter and swirl the pan as it melts. Don't let it brown or crackle loudly.",
                    sensoryCue = "Quiet, gentle foaming butter with a sweet milky smell.",
                    heatLevel = HeatLevel.LOW,
                    visualType = StepVisualType.MELT_BUTTER,
                    timerSeconds = 45,
                    timerLabel = "Melt butter",
                    whyItMatters = "Gentle butter coats the pan without scorching, giving the eggs a rich, silky base.",
                    rescueTips = listOf(
                        RescueTip("Butter is sizzling and turning brown!", "Lift the pan off the burner for 15 seconds and lower the dial to 2/10.")
                    )
                ),
                CookStep(
                    stepNumber = 3,
                    title = "Sweep slowly into soft curds",
                    instruction = "Pour in the eggs. Wait 15 seconds until the edges turn opaque, then slowly push the silicone spatula across the pan bottom, forming soft folds.",
                    sensoryCue = "Quiet soft curds setting lazily — zero loud sizzling.",
                    heatLevel = HeatLevel.LOW,
                    visualType = StepVisualType.FOLD_CURDS,
                    timerSeconds = 120,
                    timerLabel = "Gentle scramble",
                    whyItMatters = "Slow sweeping folds create pillowy ribbons instead of tiny broken crumbs.",
                    rescueTips = listOf(
                        RescueTip("Setting way too fast?", "Move the pan off the burner for 10 seconds while stirring, then return to low heat.")
                    )
                ),
                CookStep(
                    stepNumber = 4,
                    title = "Take off heat while slightly glossy",
                    instruction = "Turn off the stove when eggs are 85% set and still look glossy. Let them rest in the warm pan for 20 seconds, then slide onto toast and top with pepper and chives.",
                    sensoryCue = "Soft, shiny curds that hold their shape without any runny puddle.",
                    heatLevel = HeatLevel.NONE,
                    visualType = StepVisualType.CARRYOVER_REST,
                    timerSeconds = 20,
                    timerLabel = "Carryover rest",
                    whyItMatters = "Residual heat finishes that last 15% on the plate — if they look 'fully done' in the pan, they'll overcook by the time you sit down."
                )
            )
        ),
        Recipe(
            id = "aglio_olio",
            title = "Garlic & Olive Oil Spaghetti",
            subtitle = "Silky restaurant pasta using 5 pantry staples",
            mealType = MealType.DINNER,
            level = SkillLevel.LEVEL_2_PAN_BASICS,
            totalMinutes = 15,
            baseServings = 2,
            skillTags = listOf("Knife Basics", "Timing", "15 min"),
            equipmentNeeded = listOf("Medium/Large Pot", "10\" Skillet", "Chef's Knife & Board", "Tongs or Fork", "Mug (for pasta water)"),
            whyStartHere = "Teaches two magic skills: salting boiling water and turning starchy pasta water into a glossy sauce.",
            imageResId = R.drawable.img_recipe_pasta,
            visualStyle = RecipeVisualStyle.PASTA,
            commonMistake = "Dumping all the pasta water down the sink! Half a mug of that cloudy water is the secret to a silky sauce.",
            ingredients = listOf(
                Ingredient("pasta_spaghetti", "Spaghetti", 200.0, "g", "about half a standard box"),
                Ingredient("pasta_oil", "Extra-virgin olive oil", 3.0, "tbsp", ""),
                Ingredient("pasta_garlic", "Garlic cloves", 4.0, "cloves", "peeled & thinly sliced"),
                Ingredient("pasta_chili", "Red pepper flakes", 0.25, "tsp", "optional for warmth"),
                Ingredient("pasta_parsley", "Fresh parsley", 0.25, "cup", "finely chopped"),
                Ingredient("pasta_salt", "Salt for water", 1.0, "tbsp", "plus a pinch for finishing"),
                Ingredient("pasta_parm", "Grated Parmesan", 0.25, "cup", "optional")
            ),
            steps = listOf(
                CookStep(
                    stepNumber = 1,
                    title = "Boil salted water & slice garlic",
                    instruction = "Fill a pot with water, add 1 tbsp salt, cover, and heat on HIGH. While waiting, use the claw grip to thinly slice the garlic cloves.",
                    sensoryCue = "Even thin slices of garlic — avoid tiny minced bits which burn faster.",
                    heatLevel = HeatLevel.HIGH,
                    visualType = StepVisualType.BOIL_WATER_SLICE,
                    whyItMatters = "Covering the pot traps steam so it boils twice as fast. Salted water seasons the pasta from the inside out."
                ),
                CookStep(
                    stepNumber = 2,
                    title = "Cook pasta until just al dente",
                    instruction = "Once water is at a rolling boil, add spaghetti. Stir for the first 30 seconds so strands don't stick, then cook 1 minute LESS than package time.",
                    sensoryCue = "Water bubbling steadily; bite a strand at timer end — tender outside with a tiny firm dot at center.",
                    heatLevel = HeatLevel.HIGH,
                    visualType = StepVisualType.BOIL_PASTA,
                    timerSeconds = 480,
                    timerLabel = "Boil spaghetti",
                    whyItMatters = "Finishing the final minute in the skillet lets the pasta drink up the garlicky oil.",
                    rescueTips = listOf(
                        RescueTip("Pot is foaming over!", "Lower heat one notch to Med-High and lay a wooden spoon across the top.")
                    )
                ),
                CookStep(
                    stepNumber = 3,
                    title = "Toast garlic gently in oil",
                    instruction = "In the final 3 minutes of pasta boiling, warm olive oil, sliced garlic, and chili flakes in a skillet on MEDIUM-LOW until garlic turns pale golden.",
                    sensoryCue = "Tiny quiet bubbles around garlic edges and a sweet nutty aroma — NEVER dark brown.",
                    heatLevel = HeatLevel.MEDIUM_LOW,
                    visualType = StepVisualType.TOAST_GARLIC,
                    timerSeconds = 120,
                    timerLabel = "Infuse garlic oil",
                    whyItMatters = "Slowly warming garlic perfumes the whole oil without turning bitter.",
                    rescueTips = listOf(
                        RescueTip("Garlic turned dark brown!", "Dark garlic turns bitter. Scoop it out, wipe the pan, and restart with fresh oil — takes 2 minutes and saves the whole dish!")
                    )
                ),
                CookStep(
                    stepNumber = 4,
                    title = "Scoop water & toss into glossy sauce",
                    instruction = "Scoop ½ cup of cloudy pasta water into a mug before draining. Transfer spaghetti into the garlic pan with ¼ cup pasta water. Toss briskly on LOW for 60 seconds, then stir in parsley and Parmesan off heat.",
                    sensoryCue = "Oil and cloudy water emulsify into a creamy glaze that clings to every strand.",
                    heatLevel = HeatLevel.LOW,
                    visualType = StepVisualType.EMULSIFY_SAUCE,
                    timerSeconds = 60,
                    timerLabel = "Emulsify sauce",
                    whyItMatters = "Starch in the cooking water binds oil and water together like magic."
                )
            )
        ),
        Recipe(
            id = "honey_soy_chicken",
            title = "Honey-Soy Chicken & Broccoli Bowl",
            subtitle = "Sweet-savory glazed chicken over fluffy rice in one pan",
            mealType = MealType.DINNER,
            level = SkillLevel.LEVEL_2_PAN_BASICS,
            totalMinutes = 20,
            baseServings = 2,
            skillTags = listOf("Pan Searing", "20 min", "High Protein"),
            equipmentNeeded = listOf("10–12\" Skillet", "Small Sauce Bowl", "Chef's Knife & Board", "Pot (for rice)"),
            whyStartHere = "Teaches the #1 skillet rule: give meat breathing room and let it sear untouched before stirring.",
            imageResId = R.drawable.img_recipe_stirfry,
            visualStyle = RecipeVisualStyle.STIRFRY,
            commonMistake = "Stirring chicken non-stop! Leaving pieces still for 2 minutes creates golden caramelized flavor instead of gray steamed meat.",
            ingredients = listOf(
                Ingredient("chx_chicken", "Boneless chicken thighs or breast", 300.0, "g", "cut into bite-size 1\" cubes"),
                Ingredient("chx_broccoli", "Broccoli florets", 2.0, "cups", "cut into small bite-size pieces"),
                Ingredient("chx_soy", "Soy sauce", 2.5, "tbsp", ""),
                Ingredient("chx_honey", "Honey", 1.5, "tbsp", ""),
                Ingredient("chx_garlic", "Garlic", 2.0, "cloves", "minced"),
                Ingredient("chx_oil", "Neutral cooking oil", 1.5, "tbsp", "canola, avocado, or vegetable"),
                Ingredient("chx_rice", "Cooked jasmine rice", 2.0, "cups", "warm for serving"),
                Ingredient("chx_sesame", "Sesame seeds & scallions", 1.0, "tbsp", "optional garnish")
            ),
            steps = listOf(
                CookStep(
                    stepNumber = 1,
                    title = "Mix glaze & pat chicken dry",
                    instruction = "Whisk soy sauce, honey, 2 tbsp water, and minced garlic in a small bowl. Pat chicken cubes dry with a paper towel and season with a pinch of pepper.",
                    sensoryCue = "Dry chicken surface — moisture is the enemy of golden browning.",
                    heatLevel = HeatLevel.NONE,
                    visualType = StepVisualType.PREP_CHICKEN_SAUCE,
                    whyItMatters = "Pre-mixing the sauce means you won't scramble to measure bottles while the pan is hot."
                ),
                CookStep(
                    stepNumber = 2,
                    title = "Sear chicken undisturbed",
                    instruction = "Heat oil in skillet on MEDIUM-HIGH until shimmering. Lay chicken in a single layer with space between pieces. Don't move it for 3 minutes!",
                    sensoryCue = "Steady crisp sizzle; edges turn opaque white while undersides turn golden brown.",
                    heatLevel = HeatLevel.MEDIUM_HIGH,
                    visualType = StepVisualType.SEAR_CHICKEN,
                    timerSeconds = 180,
                    timerLabel = "Sear side 1",
                    whyItMatters = "Direct contact with hot oil creates crispy brown flavor (the Maillard reaction).",
                    rescueTips = listOf(
                        RescueTip("Lots of white liquid pooled in the pan?", "Too much moisture or heat too low. Turn heat up slightly and let liquid evaporate before flipping.")
                    )
                ),
                CookStep(
                    stepNumber = 3,
                    title = "Flip chicken & crisp-steam broccoli",
                    instruction = "Flip chicken pieces, push to one side, and add broccoli florets with 2 tbsp water. Cover or toss for 3 minutes until broccoli turns bright emerald green.",
                    sensoryCue = "Bright green tender-crisp broccoli and zero pink inside largest chicken piece.",
                    heatLevel = HeatLevel.MEDIUM,
                    visualType = StepVisualType.STEAM_BROCCOLI,
                    timerSeconds = 180,
                    timerLabel = "Cook & steam",
                    whyItMatters = "A splash of water creates instant steam that cooks dense broccoli stalks quickly without burning."
                ),
                CookStep(
                    stepNumber = 4,
                    title = "Pour glaze & bubble until sticky",
                    instruction = "Pour in the honey-soy sauce. Stir and simmer for 60–90 seconds until the sauce thickens into a shiny glaze coating the chicken and broccoli. Serve over warm rice.",
                    sensoryCue = "Big glossy bubbles that leave a trail when you drag the spatula across the pan.",
                    heatLevel = HeatLevel.MEDIUM,
                    visualType = StepVisualType.GLAZE_BUBBLE,
                    timerSeconds = 75,
                    timerLabel = "Thicken glaze",
                    whyItMatters = "Honey caramelizes fast — pull off heat as soon as it coats the spoon."
                )
            )
        ),
        Recipe(
            id = "crispy_rice_egg",
            title = "Crispy-Edged Fried Egg & Rice",
            subtitle = "Lacy golden edges over warm leftover rice in 10 minutes",
            mealType = MealType.BREAKFAST,
            level = SkillLevel.LEVEL_1_FIRST_STEPS,
            totalMinutes = 10,
            baseServings = 1,
            skillTags = listOf("No Knife Needed", "10 min", "Budget Friendly"),
            equipmentNeeded = listOf("8–10\" Skillet", "Spatula", "Serving Bowl"),
            whyStartHere = "Shows how the same egg behaves totally differently at Medium-High heat vs Low heat.",
            imageResId = null,
            visualStyle = RecipeVisualStyle.CRISPY_RICE,
            commonMistake = "Cracking a cold egg straight into lukewarm oil — it sticks and spreads everywhere instead of puffing crisply.",
            ingredients = listOf(
                Ingredient("cre_rice", "Cooked rice (warm or leftover)", 1.5, "cups", ""),
                Ingredient("cre_egg", "Large eggs", 2.0, "whole", ""),
                Ingredient("cre_oil", "Neutral or olive oil", 1.5, "tbsp", ""),
                Ingredient("cre_soy", "Soy sauce or chili crisp", 1.0, "tbsp", "for drizzling"),
                Ingredient("cre_salt", "Salt & black pepper", 0.25, "tsp", "")
            ),
            steps = listOf(
                CookStep(
                    stepNumber = 1,
                    title = "Warm the rice first",
                    instruction = "Microwave leftover rice with a sprinkle of water for 60 seconds (or warm in the skillet first), then transfer to your serving bowl.",
                    sensoryCue = "Steaming, fluffy separate grains.",
                    heatLevel = HeatLevel.NONE,
                    visualType = StepVisualType.WARM_RICE,
                    timerSeconds = 60,
                    timerLabel = "Warm rice",
                    whyItMatters = "Hot rice keeps the egg yolk warm and creamy when you break it over top."
                ),
                CookStep(
                    stepNumber = 2,
                    title = "Do the oil shimmer test",
                    instruction = "Heat oil in your skillet on MEDIUM-HIGH for 45 seconds until it moves like water and shows faint ripples.",
                    sensoryCue = "Oil glides quickly when you tilt the pan, without smoking.",
                    heatLevel = HeatLevel.MEDIUM_HIGH,
                    visualType = StepVisualType.OIL_SHIMMER_TEST,
                    timerSeconds = 45,
                    timerLabel = "Preheat oil",
                    whyItMatters = "Hot oil creates those delicious lacy, crunchy brown egg edges immediately on contact.",
                    rescueTips = listOf(
                        RescueTip("Wisps of white smoke rising?", "Oil is past medium-high. Lift off burner 15 seconds and drop dial to Medium.")
                    )
                ),
                CookStep(
                    stepNumber = 3,
                    title = "Crack & crisp the edges",
                    instruction = "Crack eggs gently into a small cup first, then slide into the hot oil. Sprinkle salt and pepper. Cook undisturbed for 2 minutes until edges lace golden brown.",
                    sensoryCue = "Lively crackle, firm opaque whites, golden crispy rim, jiggly bright yolk.",
                    heatLevel = HeatLevel.MEDIUM,
                    visualType = StepVisualType.LACY_FRIED_EGG,
                    timerSeconds = 120,
                    timerLabel = "Fry until lacy",
                    whyItMatters = "Cracking into a cup first prevents broken yolks and lets you catch any shell before it hits hot oil."
                ),
                CookStep(
                    stepNumber = 4,
                    title = "Slide over rice & drizzle",
                    instruction = "Slide the crispy eggs directly onto your warm rice bowl. Drizzle with soy sauce or chili crisp and break the yolk at the table.",
                    sensoryCue = "Rich golden yolk creating an instant sauce over rice.",
                    heatLevel = HeatLevel.NONE,
                    visualType = StepVisualType.CARRYOVER_REST,
                    whyItMatters = "A runny yolk acts as an instant silky sauce that brings the whole bowl together."
                )
            )
        ),
        Recipe(
            id = "sheet_pan_salmon",
            title = "Sheet-Pan Lemon Herb Salmon",
            subtitle = "Foolproof oven-roasted salmon & tender baby potatoes",
            mealType = MealType.DINNER,
            level = SkillLevel.LEVEL_3_ONE_PAN_MEALS,
            totalMinutes = 25,
            baseServings = 2,
            skillTags = listOf("Hands-Off Oven", "25 min", "Easy Cleanup"),
            equipmentNeeded = listOf("Rimmed Baking Sheet", "Parchment Paper or Foil", "Chef's Knife & Board"),
            whyStartHere = "Mastering sheet-pan roasting gives you complete weeknight dinners while you relax for 15 minutes.",
            imageResId = null,
            visualStyle = RecipeVisualStyle.SALMON,
            commonMistake = "Putting fast-cooking salmon on the pan at the same time as raw potatoes! Give potatoes a 10-minute head start.",
            ingredients = listOf(
                Ingredient("sal_potatoes", "Baby potatoes", 250.0, "g", "halved into equal bite-size pieces"),
                Ingredient("sal_salmon", "Salmon fillets", 2.0, "fillets", "about 150g each, patted dry"),
                Ingredient("sal_oil", "Olive oil", 2.0, "tbsp", "divided"),
                Ingredient("sal_lemon", "Lemon", 1.0, "whole", "half sliced, half for juice"),
                Ingredient("sal_garlic", "Garlic powder or dried herbs", 1.0, "tsp", "Italian seasoning or oregano"),
                Ingredient("sal_salt", "Salt & black pepper", 0.75, "tsp", "")
            ),
            steps = listOf(
                CookStep(
                    stepNumber = 1,
                    title = "Preheat oven & start potatoes",
                    instruction = "Preheat oven to 400°F (205°C). Line a baking sheet with parchment. Toss halved potatoes with 1 tbsp oil, half the salt, and herbs. Spread cut-side down and roast 10 minutes.",
                    sensoryCue = "Cut potato sides touching hot pan turn golden and crisp.",
                    heatLevel = HeatLevel.OVEN_400,
                    visualType = StepVisualType.ROAST_POTATOES,
                    timerSeconds = 600,
                    timerLabel = "Roast potatoes first",
                    whyItMatters = "Dense potatoes need ~22 minutes while tender salmon only needs ~11 minutes."
                ),
                CookStep(
                    stepNumber = 2,
                    title = "Prep salmon on the counter",
                    instruction = "While potatoes roast, pat salmon dry with paper towels. Rub with remaining 1 tbsp oil, salt, pepper, and place thin lemon slices on top.",
                    sensoryCue = "Even oil coat so herbs stick and fish stays juicy.",
                    heatLevel = HeatLevel.NONE,
                    visualType = StepVisualType.PREP_SALMON,
                    whyItMatters = "Patting fish dry prevents soggy skin and helps seasonings cling."
                ),
                CookStep(
                    stepNumber = 3,
                    title = "Roast salmon & potatoes together",
                    instruction = "Slide the sheet pan out, push potatoes to the edges, and lay salmon fillets in the center. Return to oven and bake 10–12 minutes until salmon flakes easily with a fork.",
                    sensoryCue = "Salmon turns opaque coral-pink and gently flakes apart when pressed with a fork.",
                    heatLevel = HeatLevel.OVEN_400,
                    visualType = StepVisualType.ROAST_TOGETHER,
                    timerSeconds = 660,
                    timerLabel = "Roast together",
                    whyItMatters = "Roasting at 400°F cooks the outside lightly while keeping the inside moist and tender.",
                    rescueTips = listOf(
                        RescueTip("Potatoes still feel firm when poked?", "Move salmon to plates and pop just the potatoes back in for 4 more minutes.")
                    )
                )
            )
        ),
        Recipe(
            id = "tomato_basil_soup",
            title = "10-Minute Tomato Basil Soup & Melt",
            subtitle = "Cozy simmering tomato soup + crispy golden grilled cheese",
            mealType = MealType.LUNCH,
            level = SkillLevel.LEVEL_3_ONE_PAN_MEALS,
            totalMinutes = 15,
            baseServings = 2,
            skillTags = listOf("Simmering", "15 min", "Comfort Food"),
            equipmentNeeded = listOf("Medium Saucepan", "Skillet", "Wooden Spoon", "Spatula"),
            whyStartHere = "Teaches how to simmer sauces without splattering and balance tomato acidity with butter.",
            imageResId = null,
            visualStyle = RecipeVisualStyle.SOUP,
            commonMistake = "Boiling tomato soup on High — it splatters everywhere and tastes sharp instead of velvety.",
            ingredients = listOf(
                Ingredient("soup_tomatoes", "Crushed tomatoes (canned)", 400.0, "g", "1 standard 14oz can"),
                Ingredient("soup_broth", "Chicken or veggie broth (or water)", 0.5, "cup", ""),
                Ingredient("soup_butter", "Butter", 2.0, "tbsp", "1 for soup, 1 for toast"),
                Ingredient("soup_garlic", "Garlic powder (or 1 crushed clove)", 0.5, "tsp", ""),
                Ingredient("soup_sugar", "Pinch of sugar or honey", 0.5, "tsp", "balances tomato tang"),
                Ingredient("soup_bread", "Bread slices", 4.0, "slices", ""),
                Ingredient("soup_cheese", "Cheddar or mozzarella slices", 4.0, "slices", ""),
                Ingredient("soup_basil", "Fresh basil leaves", 4.0, "leaves", "torn at the end")
            ),
            steps = listOf(
                CookStep(
                    stepNumber = 1,
                    title = "Simmer crushed tomatoes gently",
                    instruction = "In a saucepan on MEDIUM-LOW, melt 1 tbsp butter with garlic. Pour in crushed tomatoes, broth, sugar, and a pinch of salt. Stir and cover partially.",
                    sensoryCue = "Lazy gentle blips, not angry bubbling splatters.",
                    heatLevel = HeatLevel.MEDIUM_LOW,
                    visualType = StepVisualType.SIMMER_SOUP,
                    timerSeconds = 420,
                    timerLabel = "Simmer soup",
                    whyItMatters = "A pinch of sugar and butter rounds out canned tomato sharpness into rich café flavor.",
                    rescueTips = listOf(
                        RescueTip("Soup tastes too sour or sharp?", "Stir in another ¼ tsp sugar and a tiny knob of butter or splash of milk.")
                    )
                ),
                CookStep(
                    stepNumber = 2,
                    title = "Toast golden grilled cheese",
                    instruction = "While soup simmers, butter the outsides of bread slices and sandwich the cheese inside. Toast in a skillet on MEDIUM-LOW for 3 minutes per side until deep golden brown.",
                    sensoryCue = "Gentle crisp sizzle and melted cheese peeking from the edges.",
                    heatLevel = HeatLevel.MEDIUM_LOW,
                    visualType = StepVisualType.TOAST_GRILLED_CHEESE,
                    timerSeconds = 180,
                    timerLabel = "Toast side 1",
                    whyItMatters = "Medium-Low heat gives the cheese time to melt completely before the bread gets too dark."
                ),
                CookStep(
                    stepNumber = 3,
                    title = "Finish with torn basil & serve",
                    instruction = "Turn off the soup heat, stir in torn basil leaves, taste for salt, and ladle into warm bowls alongside your sliced grilled cheese.",
                    sensoryCue = "Sweet fresh basil aroma rising from steamy, velvety red soup.",
                    heatLevel = HeatLevel.NONE,
                    visualType = StepVisualType.GARNISH_SERVE,
                    whyItMatters = "Adding fresh basil off the heat preserves its bright green color and sweet aroma."
                )
            )
        )
    )

    val skillLessons: List<SkillLesson> = listOf(
        SkillLesson(
            id = "skill_claw_grip",
            title = "Safe Knife Grip & The Claw",
            tagline = "Cut faster and protect your fingertips every time",
            readMinutes = 2,
            diagramType = SkillDiagramType.CLAW_GRIP,
            keyTakeaway = "Tuck your fingertips backward like a gentle claw so the flat side of the blade rests against your knuckles — never your fingertips.",
            steps = listOf(
                SkillStep(
                    title = "1. Pinch the blade, don't hold only the handle",
                    detail = "Pinch the heel of the blade gently between your thumb and index finger, wrapping the other three fingers around the handle.",
                    cue = "Gives you rock-solid control so the knife won't wobble sideways."
                ),
                SkillStep(
                    title = "2. Curl your non-knife hand into a 'Claw'",
                    detail = "Curl your fingertips inward and rest your flat middle knuckles lightly against the ingredient.",
                    cue = "The knife blade glides safely along your middle knuckle — your fingertips stay tucked out of harm's way."
                ),
                SkillStep(
                    title = "3. Rock forward, don't chop straight down",
                    detail = "Keep the tip near the board and glide the blade forward and down in a smooth rocking motion.",
                    cue = "Quiet tap on the board instead of loud slamming."
                )
            ),
            proTip = "If an onion or tomato is round and wobbly, cut it in half first and lay the flat side down on the board before slicing!"
        ),
        SkillLesson(
            id = "skill_heat_levels",
            title = "Decoding Stove Heat Levels",
            tagline = "What Low, Medium, and High actually look like in a pan",
            readMinutes = 2,
            diagramType = SkillDiagramType.HEAT_SPECTRUM,
            keyTakeaway = "Dial numbers lie across different stoves! Always watch how butter, oil, and bubbles behave rather than trusting the knob.",
            steps = listOf(
                SkillStep(
                    title = "Low (Dial 2–3): Soft & Gentle",
                    detail = "Use for scrambled eggs, melting butter, and warming sauces.",
                    cue = "Butter foams quietly; zero smoke or loud crackling."
                ),
                SkillStep(
                    title = "Medium-Low (Dial 3–4): Lazy Simmer",
                    detail = "Use for toasting garlic, grilled cheese, and simmering tomato soup.",
                    cue = "Small lazy bubbles pop slowly across the surface."
                ),
                SkillStep(
                    title = "Medium / Med-High (Dial 5–7): Sear & Crisp",
                    detail = "Use for browning chicken, crispy fried eggs, and stir-fries.",
                    cue = "Oil ripples quickly when tilted; food sizzles confidently as soon as it touches."
                ),
                SkillStep(
                    title = "High (Dial 9–10): Boil Water Only",
                    detail = "Almost exclusively for bringing a pot of water to a boil quickly.",
                    cue = "Big rolling bubbles — turn down immediately once frying starts."
                )
            ),
            proTip = "Your burner knob isn't locked! Cooking is dynamic: turn down whenever food browns too fast, turn up if liquid pools."
        ),
        SkillLesson(
            id = "skill_pan_ready",
            title = "Is My Pan Hot Enough?",
            tagline = "Two 5-second visual tests before adding food",
            readMinutes = 1,
            diagramType = SkillDiagramType.OIL_SHIMMER,
            keyTakeaway = "Adding food to a cold pan makes it stick and turn soggy. Wait 45–60 seconds for the shimmer.",
            steps = listOf(
                SkillStep(
                    title = "The Oil Shimmer Test (Nonstick & Stainless)",
                    detail = "Pour 1 tbsp oil into a warm pan and tilt gently.",
                    cue = "Cold oil moves slowly like syrup. Ready oil flows smoothly like water and shows tiny shimmer ripples."
                ),
                SkillStep(
                    title = "The Water Drop Test (Stainless Steel)",
                    detail = "Before adding oil to stainless steel, flick one drop of water into the dry pan.",
                    cue = "If it hisses and vanishes, wait 20s. When it beads up and dances like mercury, the pan is ready for oil!"
                )
            ),
            proTip = "If you see wisps of white smoke, the pan went too hot — slide it off the burner for 15 seconds to cool down."
        ),
        SkillLesson(
            id = "skill_flavor_balance",
            title = "Fixing Food That Tastes 'Flat'",
            tagline = "Salt, Acid, Fat & Heat — the 4-knob rescue wheel",
            readMinutes = 2,
            diagramType = SkillDiagramType.FLAVOR_BALANCE,
            keyTakeaway = "If you taste your food and think 'something is missing,' it almost always needs either a pinch of salt OR a squeeze of lemon/vinegar.",
            steps = listOf(
                SkillStep(
                    title = "Tastes bland or muted?",
                    detail = "Add a small pinch of salt, stir, wait 15 seconds, and taste again.",
                    cue = "Salt doesn't make food taste 'salty' — it unlocks the natural flavor already there."
                ),
                SkillStep(
                    title = "Tastes heavy or 'dull' even after salting?",
                    detail = "Add 1 tsp of acid: fresh lemon juice, lime juice, or a splash of vinegar.",
                    cue = "Instantly brightens rich pastas, soups, and roasted veggies."
                ),
                SkillStep(
                    title = "Accidentally made it too salty or spicy?",
                    detail = "Add creaminess/fat (butter, olive oil, yogurt) or a splash of water/broth to dilute.",
                    cue = "Fat coats your tongue and softens sharp salt or chili heat."
                )
            ),
            proTip = "Always taste with a clean spoon RIGHT before plating — never serve a dish you haven't tasted!"
        ),
        SkillLesson(
            id = "skill_doneness",
            title = "Food Safety & Doneness Cues",
            tagline = "Cook chicken, eggs, and fish with zero guesswork",
            readMinutes = 2,
            diagramType = SkillDiagramType.DONENESS_SAFE,
            keyTakeaway = "Keep raw meat boards separate from veggies, and check the thickest part of meat before serving.",
            steps = listOf(
                SkillStep(
                    title = "Chicken Doneness (165°F / 74°C)",
                    detail = "Slice open the thickest piece in the pan.",
                    cue = "Meat is completely opaque white/tan all the way through and juices run clear, never pink."
                ),
                SkillStep(
                    title = "Salmon & Fish (145°F / 63°C)",
                    detail = "Press gently on top with a fork.",
                    cue = "Layers separate cleanly into moist flakes; center turns from glassy translucent to soft opaque."
                ),
                SkillStep(
                    title = "Two-Board Rule",
                    detail = "Chop raw veggies first, move them to a bowl, THEN cut raw chicken on the board — and wash board/knife with hot soapy water right away.",
                    cue = "Zero cross-contamination and half the dishwashing."
                )
            ),
            proTip = "Wash your hands with warm soap for 20 seconds right after handling raw chicken or cracking raw eggs."
        ),
        SkillLesson(
            id = "skill_pantry_swaps",
            title = "Smart Beginner Pantry Swaps",
            tagline = "Don't cancel dinner just because you're missing 1 item",
            readMinutes = 2,
            diagramType = SkillDiagramType.PANTRY_SWAPS,
            keyTakeaway = "Most recipes are flexible! Knowing 5 basic swaps saves endless last-minute grocery trips.",
            steps = listOf(
                SkillStep(
                    title = "Out of Fresh Garlic? Use Garlic Powder",
                    detail = "1 clove fresh garlic ≈ ⅛ tsp garlic powder.",
                    cue = "Stir powder in later with sauces so it doesn't scorch in hot oil."
                ),
                SkillStep(
                    title = "Out of Broth? Water + Extra Seasoning",
                    detail = "Use warm water plus a tiny pinch more salt and ½ tsp butter or soy sauce.",
                    cue = "Works wonderfully in soups, pan glazes, and rice."
                ),
                SkillStep(
                    title = "Out of Fresh Herbs?",
                    detail = "1 tbsp fresh herbs ≈ 1 tsp dried herbs (add dried herbs earlier while cooking).",
                    cue = "Dried herbs need warmth and moisture to wake up their aroma."
                )
            ),
            proTip = "Check the Helper tab anytime for instant 1-to-1 ingredient swaps and unit conversions."
        )
    )

    val substitutions: List<SubstitutionItem> = listOf(
        SubstitutionItem("sub_butter", "Unsalted Butter (1 tbsp)", "Olive oil (¾ tbsp) or Neutral oil", "1 : 0.75", "Sautéing, frying eggs, roasting", "Fats & Oils"),
        SubstitutionItem("sub_garlic", "Fresh Garlic (1 clove)", "Garlic powder", "⅛ tsp powder", "Soups, glazes, marinades", "Aromatics"),
        SubstitutionItem("sub_lemon", "Lemon Juice (1 tbsp)", "Apple cider or white wine vinegar", "1 : 1", "Brightening soups, sauces, salads", "Acid"),
        SubstitutionItem("sub_buttermilk", "Buttermilk (1 cup)", "Milk + 1 tbsp lemon juice (rest 5 min)", "1 cup + 1 tbsp", "Pancakes, marinades, baking", "Dairy"),
        SubstitutionItem("sub_heavy_cream", "Heavy Cream (1 cup)", "¾ cup whole milk + ¼ cup melted butter", "1 : 1", "Creamy pasta sauces & soups", "Dairy"),
        SubstitutionItem("sub_honey", "Honey (1 tbsp)", "Maple syrup or brown sugar", "1 : 1", "Glazes, stir-fries, dressings", "Sweeteners"),
        SubstitutionItem("sub_fresh_herb", "Fresh Herbs (1 tbsp)", "Dried herbs", "1 tsp dried", "Roasting, soups, pasta sauces", "Herbs"),
        SubstitutionItem("sub_broth", "Chicken/Veggie Broth (1 cup)", "1 cup water + ½ tsp soy sauce + pinch salt", "1 : 1", "Soups, rice, pan sauces", "Liquids"),
        SubstitutionItem("sub_egg_bind", "1 Egg (for baking/binding)", "¼ cup mashed banana or applesauce", "1 egg = ¼ cup", "Pancakes, muffins, quick breads", "Baking"),
        SubstitutionItem("sub_scallion", "Green Onion / Scallion", "Finely minced shallot or chives", "1 : 1", "Garnish, eggs, rice bowls", "Aromatics")
    )

    val conversionStaples: List<ConversionStaple> = listOf(
        ConversionStaple("water_milk", "Water / Milk", 240.0),
        ConversionStaple("olive_oil", "Olive / Cooking Oil", 216.0),
        ConversionStaple("butter", "Butter", 227.0),
        ConversionStaple("all_purpose_flour", "All-Purpose Flour", 120.0),
        ConversionStaple("sugar", "Granulated Sugar", 200.0),
        ConversionStaple("rice", "Uncooked White Rice", 185.0)
    )
}
