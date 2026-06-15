package com.example.data

data class Question(
    val id: Int,
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

enum class Subject(
    val displayName: String,
    val icon: String,
    val description: String,
    val colorHex: Long // Used for colorful visual styling
) {
    MATHEMATICS("Mathematics", "📐", "Fractions, decimals, powers, equations, and geometry", 0xFF2196F3),
    NATURAL_SCIENCES("Natural Sciences", "🌱", "Photosynthesis, water, electricity, and chemical elements", 0xFF4CAF50),
    ENGLISH("English", "📖", "Parts of speech, metaphors, sentences, and vocabulary", 0xFFFF9800),
    SOCIAL_SCIENCES("Social Sciences", "🌍", "History of Mapungubwe, trade, maps, and climate", 0xFF9C27B0),
    TECHNOLOGY("Technology", "⚙️", "Design process, gears, levers, and structures", 0xFFE91E63)
}

object QuestionBank {
    val questions: Map<Subject, List<Question>> = mapOf(
        Subject.MATHEMATICS to listOf(
            Question(
                id = 1,
                text = "Simplify the fraction sum: 3/4 + 1/8",
                options = listOf("4/12", "1/2", "7/8", "5/8"),
                correctAnswerIndex = 2,
                explanation = "To add fractions, find the common denominator, which is 8. So, 3/4 becomes 6/8. Then 6/8 + 1/8 = 7/8."
            ),
            Question(
                id = 2,
                text = "What is the value of 5 cubed (5³)?",
                options = listOf("15", "25", "75", "125"),
                correctAnswerIndex = 3,
                explanation = "5 cubed is 5 multiplied by itself three times (5 * 5 * 5), which equals 125."
            ),
            Question(
                id = 3,
                text = "Solve for x: 2x - 5 = 11",
                options = listOf("3", "6", "8", "11"),
                correctAnswerIndex = 2,
                explanation = "Add 5 to both sides: 2x = 16. Then divide both sides by 2: x = 8."
            ),
            Question(
                id = 4,
                text = "Calculate 15% of 200.",
                options = listOf("15", "30", "40", "200"),
                correctAnswerIndex = 1,
                explanation = "15% means 15 out of 100. So (15/100) * 200 = 15 * 2 = 30."
            ),
            Question(
                id = 5,
                text = "In a right-angled triangle, one angle is 90° and another is 35°. What is the size of the third angle?",
                options = listOf("35°", "45°", "55°", "90°"),
                correctAnswerIndex = 2,
                explanation = "The sum of angles in any triangle is 180°. So 180° - 90° - 35° = 55°."
            ),
            Question(
                id = 6,
                text = "Find the median of this data set: 3, 7, 5, 12, 9",
                options = listOf("5", "7", "9", "12"),
                correctAnswerIndex = 1,
                explanation = "First sort the numbers: 3, 5, 7, 9, 12. The middle number (median) is 7."
            ),
            Question(
                id = 7,
                text = "If a bicycle travels 180 km in 3 hours, what is its average speed?",
                options = listOf("50 km/h", "60 km/h", "70 km/h", "540 km/h"),
                correctAnswerIndex = 1,
                explanation = "Speed = Distance divided by Time. So, 180 km / 3 hours = 60 km/h."
            ),
            Question(
                id = 8,
                text = "What is the ratio 4:12 written in its simplest form?",
                options = listOf("1:2", "1:3", "3:1", "2:3"),
                correctAnswerIndex = 1,
                explanation = "Both numbers can be divided by their highest common factor, 4, resulting in 1:3."
            ),
            Question(
                id = 9,
                text = "What is the perimeter of a rectangle with length 8 cm and width 5 cm?",
                options = listOf("13 cm", "26 cm", "30 cm", "40 cm"),
                correctAnswerIndex = 1,
                explanation = "Perimeter = 2 * (length + width) = 2 * (8 + 5) = 2 * 13 = 26 cm."
            ),
            Question(
                id = 10,
                text = "Which of the following is a prime number?",
                options = listOf("9", "15", "17", "21"),
                correctAnswerIndex = 2,
                explanation = "A prime number has exactly two factors: 1 and itself. Only 17 fits this definition because it is not divisible by any other integers."
            ),
            Question(
                id = 11,
                text = "What is the area of a triangle with a base of 6 cm and height of 4 cm?",
                options = listOf("10 cm²", "12 cm²", "24 cm²", "48 cm²"),
                correctAnswerIndex = 1,
                explanation = "Area of a triangle = (base * height) / 2 = (6 * 4) / 2 = 12 cm²."
            ),
            Question(
                id = 12,
                text = "Solve: (-8) + (+12) - (-3)",
                options = listOf("-1", "1", "7", "23"),
                correctAnswerIndex = 2,
                explanation = "(-8) + 12 = 4. Then subtracting a negative is like adding: 4 - (-3) = 4 + 3 = 7."
            ),
            Question(
                id = 13,
                text = "If you roll a standard six-sided die, what is the probability of rolling an even number?",
                options = listOf("1/6", "1/3", "1/2", "2/3"),
                correctAnswerIndex = 2,
                explanation = "The even numbers on a die are 2, 4, and 6 (3 outcomes). The total outcomes are 6. So probability is 3/6, which simplifies to 1/2."
            ),
            Question(
                id = 14,
                text = "What is the highest common factor (HCF) of 12 and 18?",
                options = listOf("2", "3", "6", "36"),
                correctAnswerIndex = 2,
                explanation = "Factors of 12 are {1,2,3,4,6,12}. Factors of 18 are {1,2,3,6,9,18}. The greatest common factor they share is 6."
            ),
            Question(
                id = 15,
                text = "What is the lowest common multiple (LCM) of 4 and 6?",
                options = listOf("2", "8", "12", "24"),
                correctAnswerIndex = 2,
                explanation = "Multiples of 4: 4, 8, 12, 16... Multiples of 6: 6, 12, 18, 24... The smallest multiple they share is 12."
            ),
            Question(
                id = 16,
                text = "Convert 0.45 into a simplified fraction.",
                options = listOf("9/20", "45/100", "4/5", "9/10"),
                correctAnswerIndex = 0,
                explanation = "0.45 equals 45/100. If we divide numerator and denominator by 5, we get 9/20."
            ),
            Question(
                id = 17,
                text = "Find the value of x if 3x/4 = 9",
                options = listOf("6", "12", "27", "36"),
                correctAnswerIndex = 1,
                explanation = "Multiply both sides by 4: 3x = 36. Divide by 3: x = 12."
            ),
            Question(
                id = 18,
                text = "A collection of points extending infinitely in both directions is called a:",
                options = listOf("Line Segment", "Ray", "Angle", "Line"),
                correctAnswerIndex = 3,
                explanation = "A line continues infinitely in both directions. A ray has one fixed endpoint, and a line segment has two."
            ),
            Question(
                id = 19,
                text = "Convert 2.5 liters to milliliters (ml).",
                options = listOf("25 ml", "250 ml", "2500 ml", "25000 ml"),
                correctAnswerIndex = 2,
                explanation = "There are 1000 milliliters in 1 liter. Therefore, 2.5 * 1000 = 2500 ml."
            ),
            Question(
                id = 20,
                text = "Solve for y: 4y + 7 = 31",
                options = listOf("6", "7", "8", "9"),
                correctAnswerIndex = 0,
                explanation = "Subtract 7 from both sides: 4y = 24. Divide by 4: y = 6."
            )
        ),
        Subject.NATURAL_SCIENCES to listOf(
            Question(
                id = 1,
                text = "Which process do green plants use to make glucose and oxygen from sunlight?",
                options = listOf("Respiration", "Transpiration", "Photosynthesis", "Germination"),
                correctAnswerIndex = 2,
                explanation = "Photosynthesis is the process plants use to convert carbon dioxide, water, and sunlight into glucose and oxygen."
            ),
            Question(
                id = 2,
                text = "In which cell organelle does cellular respiration mostly take place?",
                options = listOf("Chloroplast", "Mitochondria", "Nucleus", "Cell Wall"),
                correctAnswerIndex = 1,
                explanation = "The mitochondria are known as the powerhouses of the cell because that is where glucose is broken down to release energy during respiration."
            ),
            Question(
                id = 3,
                text = "Which of the following is a renewable source of energy?",
                options = listOf("Coal", "Natural Gas", "Wind Energy", "Uranium"),
                correctAnswerIndex = 2,
                explanation = "Wind energy is renewable because it is naturally replenished and will never run out, unlike fossil fuels like coal and gas."
            ),
            Question(
                id = 4,
                text = "What is the standard boiling point of pure water at sea level?",
                options = listOf("0°C", "50°C", "100°C", "200°C"),
                correctAnswerIndex = 2,
                explanation = "At standard sea-level atmospheric pressure, water boils and turns into steam at exactly 100°C."
            ),
            Question(
                id = 5,
                text = "What is the primary function of a resistor in an electrical circuit?",
                options = listOf("Store electrical energy", "Limit or oppose flow of current", "Generate voltage", "Increase current"),
                correctAnswerIndex = 1,
                explanation = "A resistor opposes and limits the flow of electric current to prevent damage to sensitive components like LEDs."
            ),
            Question(
                id = 6,
                text = "Which layer of the Earth is located at the absolute center and is the hottest?",
                options = listOf("Crust", "Mantle", "Outer Core", "Inner Core"),
                correctAnswerIndex = 3,
                explanation = "The Inner Core is a solid ball of metal (iron and nickel) that is extremely hot (about 5400°C) located at the center of the Earth."
            ),
            Question(
                id = 7,
                text = "An animal that obtains energy exclusively by eating plants is called a:",
                options = listOf("Herbivore", "Carnivore", "Omnivore", "Decomposer"),
                correctAnswerIndex = 0,
                explanation = "Herbivores (e.g., cows, sheep, caterpillars) feed on plant tissues only."
            ),
            Question(
                id = 8,
                text = "What physical change of state describes gas turning into a liquid?",
                options = listOf("Evaporation", "Melting", "Condensation", "Freezing"),
                correctAnswerIndex = 2,
                explanation = "Condensation is when warm water vapor cooling down loses thermal energy and transforms back into liquid water droplets."
            ),
            Question(
                id = 9,
                text = "Which gaseous element is most abundant in Earth's atmosphere?",
                options = listOf("Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"),
                correctAnswerIndex = 1,
                explanation = "Nitrogen makes up approximately 78% of Earth's atmosphere, while oxygen accounts for only about 21%."
            ),
            Question(
                id = 10,
                text = "Acid rain is primarily caused by chemical reactions involving which gases?",
                options = listOf("Oxygen and Hydrogen", "Sulfur dioxide and Nitrogen oxides", "Carbon dioxide and Helium", "Ozone and Neon"),
                correctAnswerIndex = 1,
                explanation = "Polluting gases like sulfur dioxide (SO₂) and nitrogen oxides (NOx) react with rain water vapor to form strong acids."
            ),
            Question(
                id = 11,
                text = "What is the unit used to measure electric current?",
                options = listOf("Volt", "Ohm", "Watt", "Ampere"),
                correctAnswerIndex = 3,
                explanation = "Electric current is measured in Amperes (often shortened to Amps) using an instrument called an ammeter."
            ),
            Question(
                id = 12,
                text = "Which structures in human lungs are tiny air sacs responsible for the exchange of oxygen and carbon dioxide?",
                options = listOf("Trachea", "Bronchi", "Alveoli", "Diaphragm"),
                correctAnswerIndex = 2,
                explanation = "Alveoli are microscopic sacs with ultra-thin walls that allow oxygen to diffuse into the bloodstream and carbon dioxide to diffuse out."
            ),
            Question(
                id = 13,
                text = "Which of the following is a non-metal that is a good conductor of electricity?",
                options = listOf("Copper", "Graphite", "Sulfur", "Plastic"),
                correctAnswerIndex = 1,
                explanation = "Graphite is a form of carbon that has delocalized electrons, making it highly conductive even though it is a non-metal."
            ),
            Question(
                id = 14,
                text = "In biological organization, a group of similar cells working together to perform a specific function is a:",
                options = listOf("Organ", "Tissue", "Organ System", "Organism"),
                correctAnswerIndex = 1,
                explanation = "Similar cells group together to form Tissues (e.g., muscle tissue, epidermal tissue)."
            ),
            Question(
                id = 15,
                text = "What name is given to the force that pulls all physical matter toward the center of the Earth?",
                options = listOf("Friction", "Magnetism", "Air Resistance", "Gravity"),
                correctAnswerIndex = 3,
                explanation = "Gravity is an attractive force that exists between all physical masses. Earth's massive gravity pulls everything downwards."
            ),
            Question(
                id = 16,
                text = "What is the pH level of solid neutral substances, such as pure water?",
                options = listOf("0", "5", "7", "14"),
                correctAnswerIndex = 2,
                explanation = "The pH scale goes from 0 (very acidic) to 14 (very alkaline). A neutral substance has a pH value of exactly 7."
            ),
            Question(
                id = 17,
                text = "What are the microscopic pores on the underside of a leaf that regulate gas and water exchange?",
                options = listOf("Stomata", "Chloroplasts", "Xylem", "Cuticles"),
                correctAnswerIndex = 0,
                explanation = "Stomata are small openings guarded by guard cells that open and close to allow carbon dioxide inside, and let oxygen and water vapor escape."
            ),
            Question(
                id = 18,
                text = "The bodily process of breaking down complex food molecules into smaller soluble nutrients is called:",
                options = listOf("Respiration", "Excretion", "Digestion", "Circulation"),
                correctAnswerIndex = 2,
                explanation = "Digestion involves mechanical breaking and chemical enzyme action to convert large molecules into forms cells can absorb."
            ),
            Question(
                id = 19,
                text = "Which planet in our solar system is nicknamed the 'Red Planet' due to rich iron-oxide dust?",
                options = listOf("Venus", "Mars", "Jupiter", "Saturn"),
                correctAnswerIndex = 1,
                explanation = "Mars is covered in rust-colored iron oxide dust on its surface, giving it a bright red appearance in the night sky."
            ),
            Question(
                id = 20,
                text = "Which metallic chemical element is a liquid at normal room temperature?",
                options = listOf("Lead", "Iron", "Mercury", "Aluminum"),
                correctAnswerIndex = 2,
                explanation = "Mercury is the only metal that is in a liquid state at standard room temperature."
            )
        ),
        Subject.ENGLISH to listOf(
            Question(
                id = 1,
                text = "Identify the correct part of speech for the capitalized word: She ran QUICKLY to the classroom.",
                options = listOf("Noun", "Adjective", "Adverb", "Verb"),
                correctAnswerIndex = 2,
                explanation = "'Quickly' is an adverb because it modifies the verb 'ran', describing *how* she completed the action."
            ),
            Question(
                id = 2,
                text = "Which figure of speech is used here: 'The classroom was a restless zoo after recess'?",
                options = listOf("Simile", "Metaphor", "Personification", "Punning"),
                correctAnswerIndex = 1,
                explanation = "This is a metaphor because it states directly that the classroom *was* a zoo, rather than using 'like' or 'as'."
            ),
            Question(
                id = 3,
                text = "Choose the form of the verb that completes the sentence: Neither of the boys ______ ready for the spelling test.",
                options = listOf("is", "are", "were", "are being"),
                correctAnswerIndex = 0,
                explanation = "'Neither of' is a singular subject construction, which requires a singular verb ('is')."
            ),
            Question(
                id = 4,
                text = "Which word behaves as an antonym (opposite meaning) for 'brave'?",
                options = listOf("Bold", "Courageous", "Fearless", "Cowardly"),
                correctAnswerIndex = 3,
                explanation = "'Cowardly' means lacking courage, which is the exact opposite of 'brave'."
            ),
            Question(
                id = 5,
                text = "Identify the coordinating conjunction: 'I wanted to study, but I fell asleep.'",
                options = listOf("wanted", "to", "but", "asleep"),
                correctAnswerIndex = 2,
                explanation = "'But' is a coordinating conjunction used to connect two independent clauses with contrasting ideas."
            ),
            Question(
                id = 6,
                text = "Find the pronoun in the sentence: 'He pointed out several unusual birds.'",
                options = listOf("He", "pointed", "birds", "unusual"),
                correctAnswerIndex = 0,
                explanation = "'He' is a personal pronoun used to replace a specific male person's name as the subject."
            ),
            Question(
                id = 7,
                text = "Which option shows the correct spelling?",
                options = listOf("Recieve", "Receive", "Recive", "Riceive"),
                correctAnswerIndex = 1,
                explanation = "The spelling rule is 'I before E except after C'. Thus, R-E-C-E-I-V-E is correct."
            ),
            Question(
                id = 8,
                text = "Which figure of speech attributes human characteristics or responses to inanimate objects?",
                options = listOf("Hyperbole", "Simile", "Personification", "Onomatopoeia"),
                correctAnswerIndex = 2,
                explanation = "Personification treats non-human characters or objects as if they have human thoughts, speech, or traits."
            ),
            Question(
                id = 9,
                text = "Rewrite in passive voice: 'The master chef cooked a delicious meal.'",
                options = listOf(
                    "A delicious meal was cooked by the master chef.",
                    "A delicious meal is cooked by the master chef.",
                    "The chef was cooking a delicious meal.",
                    "A meal had been cooked delicious by the chef."
                ),
                correctAnswerIndex = 0,
                explanation = "In the passive voice, the object ('A delicious meal') becomes the subject, combined with 'was cooked' because the original is in past tense."
            ),
            Question(
                id = 10,
                text = "Identify the full subject of this sentence: 'The clever detective solved the case.'",
                options = listOf("detective", "solved the case", "The clever detective", "clever"),
                correctAnswerIndex = 2,
                explanation = "The subject is the entire phrase performing the verb, which is 'The clever detective'."
            ),
            Question(
                id = 11,
                text = "What is the suffix in the word 'beautifully'?",
                options = listOf("beau", "tiful", "fully", "ly"),
                correctAnswerIndex = 3,
                explanation = "The root word is 'beauty', the adjective suffix is '-ful', and the adverbial suffix is '-ly'. Together, 'ly' is the final suffix added to make it an adverb."
            ),
            Question(
                id = 12,
                text = "Which choice is a synonym for 'generous'?",
                options = listOf("Selfish", "Kind", "Stingy", "Greedy"),
                correctAnswerIndex = 1,
                explanation = "'Kind' is closest in meaning to 'generous', whereas 'selfish' and 'stingy' are opposites."
            ),
            Question(
                id = 13,
                text = "Fill in the blank: The textbooks on the library shelf ______ to the school.",
                options = listOf("belong", "belongs", "is belonging", "belonging"),
                correctAnswerIndex = 0,
                explanation = "The subject is plural ('The textbooks'), which takes the plural verb 'belong'."
            ),
            Question(
                id = 14,
                text = "What is the term for a word that sounds like another but has a completely different spelling and meaning?",
                options = listOf("Synonym", "Antonym", "Homophone", "Acronym"),
                correctAnswerIndex = 2,
                explanation = "Homophones sound the same (e.g., 'there' and 'their', 'see' and 'sea') but have different meanings and spellings."
            ),
            Question(
                id = 15,
                text = "Identify the adjective in this sentence: 'We saw three colorful butterflies.'",
                options = listOf("colorful", "butterflies", "saw", "three"),
                correctAnswerIndex = 0,
                explanation = "'Colorful' is a descriptive adjective modifying 'butterflies'. (While 'three' is a numeric adjective, 'colorful' is the primary descriptive choice here)."
            ),
            Question(
                id = 16,
                text = "What is the type of the following sentence: 'Please wrap up your books quickly.'",
                options = listOf("Declarative", "Imperative", "Interrogative", "Exclamatory"),
                correctAnswerIndex = 1,
                explanation = "An imperative sentence gives a request, direction, or command. It often begins with a verb or polite request."
            ),
            Question(
                id = 17,
                text = "What is the correct noun form of the action verb 'decide'?",
                options = listOf("Deciding", "Decided", "Decision", "Decisive"),
                correctAnswerIndex = 2,
                explanation = "'Decision' is the noun entity representing the act of making up one's mind."
            ),
            Question(
                id = 18,
                text = "Identify the prepositions in the sentence: 'He walked through the door into the hall.'",
                options = listOf("walked and door", "into and the", "through and into", "door and hall"),
                correctAnswerIndex = 2,
                explanation = "'Through' and 'into' are both prepositions showing positional direction in relation to the nouns."
            ),
            Question(
                id = 19,
                text = "Which of these sentences uses punctuation and quotation marks correctly?",
                options = listOf(
                    "\"I love English,\" said John.",
                    "\"I love English\" said John.",
                    "I love English \"said John\".",
                    "\"I love English said John.\""
                ),
                correctAnswerIndex = 0,
                explanation = "Quoted dialogue must be enclosed in quotation marks, with commas or periods placed *inside* the closing quote marks if followed by a speech tag."
            ),
            Question(
                id = 20,
                text = "What literary term describes the repetition of matching consonant sounds at the start of adjacent words?",
                options = listOf("Alliteration", "Assonance", "Onomatopoeia", "Personification"),
                correctAnswerIndex = 0,
                explanation = "Alliteration is the repetition of initial consonant sounds (e.g., 'bouncing baby boys')."
            )
        ),
        Subject.SOCIAL_SCIENCES to listOf(
            Question(
                id = 1,
                text = "Which famous early kingdom in Southern Africa existed around 1220–1290 AD near the Limpopo River?",
                options = listOf("Great Zimbabwe", "Mapungubwe", "Empire of Ghana", "Songhai Empire"),
                correctAnswerIndex = 1,
                explanation = "The Kingdom of Mapungubwe was a highly developed, socially stratified early state that traded in gold and ivory with Asia."
            ),
            Question(
                id = 2,
                text = "What are the horizontal lines drawn on a map that measure angular distance north or south of the Equator?",
                options = listOf("Lines of Longitude", "Lines of Latitude", "Prime Meridians", "Time Zones"),
                correctAnswerIndex = 1,
                explanation = "Latitude lines run east-west around the globe parallel to the Equator and are used to measure positions North or South."
            ),
            Question(
                id = 3,
                text = "Which major ocean lies off the eastern coast of South Africa?",
                options = listOf("Atlantic Ocean", "Pacific Ocean", "Indian Ocean", "Southern Ocean"),
                correctAnswerIndex = 2,
                explanation = "The warm Indian Ocean flows along South Africa's eastern coast, while the cold Atlantic Ocean defines the western coastline."
            ),
            Question(
                id = 4,
                text = "Trans-Saharan trade exchange in West Africa primarily centered around which two prized commodities?",
                options = listOf("Gold and Salt", "Spices and Silks", "Iron and Timber", "Coal and Oil"),
                correctAnswerIndex = 0,
                explanation = "Gold from West African mines was traded for essential salt mined in the Saharan desert block."
            ),
            Question(
                id = 5,
                text = "What geographical term defines the average long-term weather patterns of an area over 30 years?",
                options = listOf("Weather", "Climate", "Atmospheric Pressure", "Precipitation"),
                correctAnswerIndex = 1,
                explanation = "Climate refers to the average, expected atmospheric conditions over decades, while weather describes short-term daily observations."
            ),
            Question(
                id = 6,
                text = "What is the name of the prime meridian of longitude (0 degrees) situated in London?",
                options = listOf("Equator", "Greenwich Meridian", "Tropic of Cancer", "International Date Line"),
                correctAnswerIndex = 1,
                explanation = "The Greenwich Meridian represents 0° Longitude and marks the starting reference for global time zones."
            ),
            Question(
                id = 7,
                text = "Which wealthy West African empire was ruled by Mansa Musa in the 14th century?",
                options = listOf("Kingdom of Benin", "Mali Empire", "Kingdom of Mapungubwe", "Belgian Congo"),
                correctAnswerIndex = 1,
                explanation = "Mansa Musa ruled the vast Mali Empire, leading a famous pilgrimage to Mecca that showcased Mali's enormous gold wealth."
            ),
            Question(
                id = 8,
                text = "What demographic term is defined as the moving of people from one region to another to settle there permanently?",
                options = listOf("Migration", "Ecotourism", "Urbanization", "Deportation"),
                correctAnswerIndex = 0,
                explanation = "Migration is the geographical movement of human populations to seek better lives, work, or safety, permanently or semi-permanently."
            ),
            Question(
                id = 9,
                text = "What primary mechanism causes lithospheric plates on Earth's crust to slowly drift?",
                options = listOf("Oceanic tides", "Atmospheric wind storms", "Convection currents in the mantle", "Lunar magnetic fields"),
                correctAnswerIndex = 2,
                explanation = "Convection currents of hot, fluid magma in Earth's mantle drag the overlying tectonic plates along with them."
            ),
            Question(
                id = 10,
                text = "The transatlantic slave trade was highly structured into which system connecting Europe, Africa, and the Americas?",
                options = listOf("Linear Trade", "Circular Silk Road", "Triangular Trade Route", "Monopoly Exchange"),
                correctAnswerIndex = 2,
                explanation = "It was a triangular path where manufactured weapons went to Africa, captured humans to the Americas, and agricultural goods to Europe."
            ),
            Question(
                id = 11,
                text = "On a geographical map, what type of scale is represented as a ratio like '1:50 000'?",
                options = listOf("Word Scale", "Representative Fraction (RF) Scale", "Bar Scale", "Linear Scale"),
                correctAnswerIndex = 1,
                explanation = "A Representative Fraction (RF) scale expresses the proportion as a ratio. 1 unit on the map represents 50,000 of those same units on the ground."
            ),
            Question(
                id = 12,
                text = "What system of government divides authority between a centralized state and individual provincial/regional governments?",
                options = listOf("Monarchy", "Federalism", "Dictatorship", "Direct Democracy"),
                correctAnswerIndex = 1,
                explanation = "Federalism is a constitutional division of power (like in South Africa, USA, or Germany) between a national command and relative provinces/states."
            ),
            Question(
                id = 13,
                text = "What is the name of the ancient geologic supercontinent that existed about 335 million years ago?",
                options = listOf("Gondwanaland", "Pangaea", "Laurasia", "Rodinia"),
                correctAnswerIndex = 1,
                explanation = "Pangaea was a massive, single landmass that eventually split apart due to continental drift to form our current continents."
            ),
            Question(
                id = 14,
                text = "Which historic document was signed in England in 1215, legally preventing the King from acting completely above the law?",
                options = listOf("Magna Carta", "The Bill of Rights", "Treaty of Versailles", "The Rights of Man"),
                correctAnswerIndex = 0,
                explanation = "The Magna Carta (Great Charter) established for the first time that everyone, including the king, was subject to the rule of law."
            ),
            Question(
                id = 15,
                text = "What kind of map is designed specifically to display national borders, regional boundaries, and capital cities?",
                options = listOf("Topographic Map", "Physical Map", "Political Map", "Climate Map"),
                correctAnswerIndex = 2,
                explanation = "Political maps focus entirely on administrative boundaries and local governance locations, rather than natural features."
            ),
            Question(
                id = 16,
                text = "In which year did South Africa famously conduct its first fully democratic, representative general election?",
                options = listOf("1990", "1994", "1996", "1999"),
                correctAnswerIndex = 1,
                explanation = "On April 27, 1994, South Africans of all races voted together for the first time, ending decades of apartheid rule."
            ),
            Question(
                id = 17,
                text = "The study of statistics reflecting human populations, such as birth rates, age groups, and density is:",
                options = listOf("Demography", "Anthropology", "Meteorology", "Cartography"),
                correctAnswerIndex = 0,
                explanation = "Demography is the scientific study of statistical characteristics of active human populations."
            ),
            Question(
                id = 18,
                text = "Who was inaugurated as the first President of a fully democratic South Africa in 1994?",
                options = listOf("F.W. de Klerk", "Thabo Mbeki", "Nelson Mandela", "Desmond Tutu"),
                correctAnswerIndex = 2,
                explanation = "Nelson Mandela, the leader of the struggle against apartheid who spent 27 years in prison, became South Africa's first democratic achievements president."
            ),
            Question(
                id = 19,
                text = "What is the primary driver of rapid modern global warming?",
                options = listOf("Volcanic activity", "Increased solar radiation", "Greenhouse gas emissions from human activity", "Changes in Earth’s orbit"),
                correctAnswerIndex = 2,
                explanation = "Carbon dioxide and methane emissions from burning fossil fuels trap solar heat in the atmosphere, warming the planet."
            ),
            Question(
                id = 20,
                text = "Which river flows north through East Africa and is celebrated as the longest river on Earth?",
                options = listOf("Congo River", "Nile River", "Niger River", "Zambezi River"),
                correctAnswerIndex = 1,
                explanation = "The Nile River runs over 6650 km before draining into the Mediterranean, serving as the longest river system on Earth."
            )
        ),
        Subject.TECHNOLOGY to listOf(
            Question(
                id = 1,
                text = "What are the core steps of the technology Design Process, in correct order?",
                options = listOf(
                    "Draw, Paint, Build, Sell",
                    "Think, Act, Review, Repair",
                    "Investigate, Design, Make, Evaluate",
                    "Examine, Materialize, Package, Profit"
                ),
                correctAnswerIndex = 2,
                explanation = "The technical design process always begins with Investigate, then Design, then Make, and ends with Evaluate (IDME)."
            ),
            Question(
                id = 2,
                text = "In a simple lever, where is the fulcrum placed in a 'First-Class' lever setup?",
                options = listOf(
                    "In the middle, between load and effort",
                    "At one end, with effort in the middle",
                    "At one end, with load in the middle",
                    "No fulcrum is required"
                ),
                correctAnswerIndex = 0,
                explanation = "A First-Class lever has the pivot point (fulcrum) in the center (like a seesaw). Second-class has the load in the middle (wheelbarrow)."
            ),
            Question(
                id = 3,
                text = "If two spur gears mesh directly, and the driver gear turns clockwise, in which direction does the driven gear spin?",
                options = listOf("Clockwise", "Anti-clockwise", "It slips and does not turn", "Alternates direction"),
                correctAnswerIndex = 1,
                explanation = "Adjacent meshing gears always rotate in opposite directions. Thus, clockwise drives anti-clockwise."
            ),
            Question(
                id = 4,
                text = "What structural category does a typical bridge belong to, designed with interconnected beams to span distance?",
                options = listOf("Shell Structure", "Frame Structure", "Solid Structure", "Inflatable Structure"),
                correctAnswerIndex = 1,
                explanation = "A bridge is a frame structure because it is built from a skeleton of interconnected rigid beams and columns that distribute loads safely."
            ),
            Question(
                id = 5,
                text = "What property of a material refers to its capacity to withstand scratching, wearing, or indentation?",
                options = listOf("Tensile strength", "Flexibility", "Hardness", "Malleability"),
                correctAnswerIndex = 2,
                explanation = "Hardness resists surface alteration. Diamond has high hardness; steel also has high hardness but is also strong."
            ),
            Question(
                id = 6,
                text = "Why is heavy concrete structural beams often reinforced internally with steel mesh or bars?",
                options = listOf(
                    "To make the concrete set faster",
                    "To increase its tensile (stretching) strength",
                    "To reduce its density and make it lighter",
                    "To prevent rust from forming"
                ),
                correctAnswerIndex = 1,
                explanation = "Concrete is very strong in compression (squeezing) but weak in tension (stretching). Steel adds superior tensile strength."
            ),
            Question(
                id = 7,
                text = "Which electrical component is designed specifically to open or break a conductor path in a circuit?",
                options = listOf("Resistor", "Switch", "Fuse", "Capacitor"),
                correctAnswerIndex = 1,
                explanation = "A switch stops the flow of current safely by creating an open gap in the conductive wiring."
            ),
            Question(
                id = 8,
                text = "What engineering drawing method represents a 3D object by drawing separate 2D views from the Front, Top, and Side?",
                options = listOf("Orthographic Projection", "Isometric Projection", "Oblique Drawing", "Perspective Sketch"),
                correctAnswerIndex = 0,
                explanation = "Orthographic projection draws individual parallel 2D profiles aligned sequentially to detail exact structural measurements."
            ),
            Question(
                id = 9,
                text = "What is the term for a static, structural load that comprises the permanent self-weight of a bridge's own parts?",
                options = listOf("Live Load", "Dynamic Load", "Dead Load", "Wind Load"),
                correctAnswerIndex = 2,
                explanation = "Dead loads are the static, unchanging weights of the building materials themselves. Live loads are temporary occupants or moving vehicles."
            ),
            Question(
                id = 10,
                text = "What physical property allows a polymer or metal to return to its original shape after stretching forces are removed?",
                options = listOf("Plasticity", "Brittleness", "Elasticity", "Ductility"),
                correctAnswerIndex = 2,
                explanation = "Elasticity is the capacity to withstand force-induced deformation and snap back to the start structure (like a rubber band)."
            ),
            Question(
                id = 11,
                text = "Which simple mechanical machine is composed of a grooved wheel and an cable to redirect lift force?",
                options = listOf("Wedge", "Screw", "Inclined Plane", "Pulley"),
                correctAnswerIndex = 3,
                explanation = "A pulley has a grooved rim that holds a rope, enabling convenient lifting of heavy buckets with downwards force."
            ),
            Question(
                id = 12,
                text = "The technological process of breakdown and transformation of discarded rubbish into brand new raw materials is:",
                options = listOf("Landfilling", "Recycling", "Incinerating", "Composting"),
                correctAnswerIndex = 1,
                explanation = "Recycling extracts and processes raw materials (like plastic bottles or soda cans) to create new products."
            ),
            Question(
                id = 13,
                text = "What type of stress force behaves to stretch or pull a structural column apart?",
                options = listOf("Compression", "Tension", "Shear", "Torsion"),
                correctAnswerIndex = 1,
                explanation = "Tension pulls apart, compression squeezes together, torsion twists, and shear slides overlapping segments."
            ),
            Question(
                id = 14,
                text = "An engineering schematic drawn in 3D where horizontal projection lines recede at exactly 30 degrees is an:",
                options = listOf("Isometric Drawing", "Oblique drawing", "Perspective drawing", "Cross-section sketch"),
                correctAnswerIndex = 0,
                explanation = "An Isometric sketch uses 30-degree baseline angles for accurate proportional size depiction in 3D space."
            ),
            Question(
                id = 15,
                text = "Which power transmission system employs pressurized liquid (like oil) to actuate mechanical movements?",
                options = listOf("Pneumatic System", "Hydraulic System", "Electrical Relay", "Pulley Block"),
                correctAnswerIndex = 1,
                explanation = "Hydraulics utilizes non-compressible fluids to generate immense lifting or pressing power, like a car jack."
            ),
            Question(
                id = 16,
                text = "Which power transmission system utilizes compressed atmospheric air to run pistons or tools?",
                options = listOf("Pneumatic System", "Hydraulic System", "Crankshaft drivetrain", "Convection drive"),
                correctAnswerIndex = 0,
                explanation = "Pneumatics uses compressed air or gases to power mechanics, like a dentist's drill or jackhammer."
            ),
            Question(
                id = 17,
                text = "What horizontal structural member is specifically designed to resist bending loads spanning vertical posts?",
                options = listOf("Column", "Pillar", "Beam", "Strut"),
                correctAnswerIndex = 2,
                explanation = "Beams are flat horizontal elements designed to receive overhead weights and lay them outwards onto vertical columns."
            ),
            Question(
                id = 18,
                text = "Why are cycling protective helmets created with dense expanded polystyrene foam liners?",
                options = listOf(
                    "To reflect solar heat",
                    "To crush and absorb impact forces during a crash",
                    "To prevent rain water leaks",
                    "To keep the helmet aerodynamic"
                ),
                correctAnswerIndex = 1,
                explanation = "Polystyrene is lightweight and contains tiny air cells that collapse under stress, transferring collision forces away from the rider's skull."
            ),
            Question(
                id = 19,
                text = "Which gear system converts rotational motion of an input gear into a linear sliding movement?",
                options = listOf("Spur gears", "Bevel gears", "Rack and Pinion", "Worm gears"),
                correctAnswerIndex = 2,
                explanation = "The pinion is a circular gear that rotates to drive a flat, linear toothed track (rack), making the assembly move in a straight line."
            ),
            Question(
                id = 20,
                text = "What electrical measurement instrument must be wired in parallel to read voltage across a load?",
                options = listOf("Ammeter", "Voltmeter", "Ohmmeter", "Oscilloscope"),
                correctAnswerIndex = 1,
                explanation = "A voltmeter reads potential difference between two distinct points, requiring a parallel connection across the component."
            )
        )
    )
}
