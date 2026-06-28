package com.mdprojects.planto

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.SearchView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class second : AppCompatActivity() {

    private lateinit var searchView: SearchView
    private lateinit var recyclerView: RecyclerView
    private lateinit var plantList: ArrayList<plant>
    private lateinit var plantAdapter: PlantAdaptor
    lateinit var checkBTN: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)


        window.statusBarColor = ContextCompat.getColor(this, R.color.main)
        supportActionBar?.hide()
        searchView = findViewById(R.id.searchView)
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)
        plantList = ArrayList()



        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterList(newText)
                return true
            }
        })


        plantList.add(
            plant(
                R.drawable.apple,
                "Apple",
                "Apples are one of the most widely consumed fruits globally, and they come with a range of nutritional benefits. Here's important information about apples:\n" +
                        "\n" +
                        "1. Varieties: \n" +
                        "There are thousands of different apple varieties, each with its own unique flavor, texture, and color. Common varieties include Gala, Granny Smith, Fuji, Honeycrisp, and Red Delicious.\n" +
                        "\n" +
                        "2. Nutritional Value: \n" +
                        "Apples are low in calories and rich in important nutrients. They are a good source of dietary fiber, vitamin C, potassium, and various antioxidants, particularly flavonoids and polyphenols.\n" +
                        "\n" +
                        "3. Health Benefits: \n" +
                        "Consuming apples regularly has been associated with several health benefits, including improved heart health, better digestion due to their high fiber content, reduced risk of certain cancers, and enhanced weight management.\n" +
                        "\n" +
                        "4. Fiber Content: \n" +
                        "Apples are particularly high in soluble fiber, which can help lower cholesterol levels and regulate blood sugar levels. Eating the skin provides additional fiber and nutrients.\n" +
                        "\n" +
                        "5. Versatility: \n" +
                        "Apples can be enjoyed in numerous ways, including eaten raw as a convenient snack, sliced and added to salads or sandwiches, cooked into sauces, baked goods, or desserts, and even juiced or made into cider.\n" +
                        "\n" +
                        "6. Seasonality: \n" +
                        "Apples are typically harvested in the fall, although some varieties may be available year-round due to modern storage techniques. The peak season varies depending on the variety and location.\n" +
                        "\n" +
                        "7. Storage: \n" +
                        "Apples should be stored in a cool, dry place or in the refrigerator to extend their shelf life. Keep them away from other fruits, as they emit ethylene gas, which can cause premature ripening.\n" +
                        "\n" +
                        "8. Culinary Uses: \n" +
                        "Apples are incredibly versatile in cooking and baking. They can be used in sweet dishes like pies, crisps, and muffins, as well as savory dishes like salads, soups, and roasts.\n" +
                        "\n" +
                        "9. Cultural Significance: \n" +
                        "Apples hold cultural significance in many societies and are often associated with folklore, traditions, and celebrations. They are a symbol of health, wisdom, and temptation in various myths and stories.\n" +
                        "\n" +
                        "10. Growth and Cultivation: \n" +
                        "Apples grow on deciduous trees belonging to the Rosaceae family. They are cultivated in temperate climates around the world and require well-drained soil and sufficient sunlight to thrive.\n" +
                        "\n" +
                        "In summary, apples are not only delicious but also nutritious, versatile, and deeply ingrained in culinary traditions and cultural symbolism worldwide.\n"
            )
        )

        plantList.add(
            plant(
                R.drawable.tomato,
                "Tomato",
                "Tomatoes are a staple ingredient in cuisines around the world, prized for their versatility, rich flavor, and nutritional value. Here's some important information about tomatoes:\n" +
                        "\n" +
                        "1. Varieties: \n" +
                        "There are thousands of tomato varieties, ranging in size, shape, color, and flavor. Common types include beefsteak, cherry, grape, Roma (plum), and heirloom tomatoes, each with its own culinary uses.\n" +
                        "\n" +
                        "2. Nutritional Value: \n" +
                        "Tomatoes are low in calories and rich in essential nutrients. They are an excellent source of vitamin C, potassium, folate, and vitamin K. They also contain antioxidants such as lycopene, which is associated with various health benefits.\n" +
                        "\n" +
                        "3. Health Benefits: \n" +
                        "Consuming tomatoes has been linked to numerous health benefits, including reduced risk of heart disease, certain cancers (such as prostate and breast cancer), and chronic conditions like diabetes. The antioxidants in tomatoes help neutralize harmful free radicals in the body.\n" +
                        "\n" +
                        "4. Lycopene Content: \n" +
                        "Tomatoes are one of the richest sources of lycopene, a carotenoid pigment responsible for their red color. Lycopene is known for its potential role in reducing the risk of certain cancers and promoting skin health.\n" +
                        "\n" +
                        "5. Culinary Uses: \n" +
                        "Tomatoes are incredibly versatile in the kitchen and can be eaten raw or cooked in various dishes. They are used in salads, sauces, soups, stews, salsas, sandwiches, and pizzas, among other culinary applications.\n" +
                        "\n" +
                        "6. Processing: \n" +
                        "Tomatoes are often processed into products such as canned tomatoes, tomato paste, tomato sauce, and tomato juice, which are used as ingredients in cooking or consumed on their own.\n" +
                        "\n" +
                        "7. Growth and Cultivation: \n" +
                        "Tomatoes are members of the nightshade family (Solanaceae) and are typically grown as annual plants in temperate climates. They require full sun, well-drained soil, and regular watering to thrive.\n" +
                        "\n" +
                        "8. Harvesting: \n" +
                        "Tomatoes are typically harvested when they reach peak ripeness, as indicated by their vibrant color and firmness. They can continue to ripen after being picked if stored at room temperature.\n" +
                        "\n" +
                        "9. Storage: \n" +
                        "Tomatoes should be stored at room temperature, away from direct sunlight, until they reach the desired ripeness. Once ripe, they can be stored in the refrigerator for a few days to prolong freshness.\n" +
                        "\n" +
                        "10. Cultural Significance: \n" +
                        "Tomatoes hold cultural significance in many cuisines, including Italian, Mediterranean, Mexican, and American. They are celebrated in festivals, traditions, and culinary rituals around the world.\n" +
                        "\n" +
                        "In summary, tomatoes are not only delicious and versatile but also nutritious, with numerous health benefits associated with their consumption. They play a central role in global cuisines and are beloved by cooks and food enthusiasts alike.\n"
            )
        )
        plantList.add(
            plant(
                R.drawable.cherry,
                "Cherry",
                "It seems you might be referring to cherry fruit. Cherry is a small, round fruit with a sweet or tart flavor, depending on the variety. Here's some important information about cherries:\n" +
                        "\n" +
                        "1. Varieties: \n" +
                        "Cherries come in various types, including sweet cherries (Prunus avium) and sour or tart cherries (Prunus cerasus). Sweet cherries are typically eaten fresh and are often enjoyed as a snack or used in desserts, while sour cherries are commonly used in cooking and baking, as well as for making preserves and pies.\n" +
                        "\n" +
                        "2. Nutritional Value: \n" +
                        "Cherries are low in calories and packed with essential nutrients and antioxidants. They are a good source of vitamin C, potassium, fiber, and various phytonutrients, including anthocyanins, which give cherries their characteristic red color and have been linked to numerous health benefits.\n" +
                        "\n" +
                        "3. Health Benefits: \n" +
                        "Consuming cherries regularly may have several health benefits, including reduced inflammation, improved sleep quality, enhanced exercise recovery, and protection against chronic diseases such as heart disease, diabetes, and certain types of cancer.\n" +
                        "\n" +
                        "4. Culinary Uses: \n" +
                        "Cherries are used in both sweet and savory dishes. Sweet cherries can be eaten fresh, added to fruit salads, used as toppings for desserts, or incorporated into smoothies and yogurt. Sour cherries are often cooked or baked into pies, cobblers, jams, and sauces, or used to make juices and syrups.\n" +
                        "\n" +
                        "5. Seasonality: \n" +
                        "Cherries are typically in season during the late spring and early summer months, although the exact timing varies depending on the variety and growing region. They are harvested when fully ripe and have reached their peak flavor and sweetness.\n" +
                        "\n" +
                        "6. Storage: \n" +
                        "Fresh cherries should be stored in the refrigerator, where they can remain fresh for several days. To prolong their shelf life, remove any damaged or spoiled cherries and store them in a perforated plastic bag or container to allow for air circulation.\n" +
                        "\n" +
                        "7. Cultural Significance: \n" +
                        "Cherries have cultural significance in various traditions and celebrations around the world. In some cultures, cherry blossoms symbolize beauty, renewal, and the transient nature of life, while the fruit itself is associated with abundance, good fortune, and indulgence.\n" +
                        "\n" +
                        "8. Growth and Cultivation: \n" +
                        "Cherries are grown on deciduous trees that thrive in temperate climates with well-drained soil and sufficient sunlight. They require a period of cold dormancy during the winter months to produce fruit, making them well-suited to regions with distinct seasons.\n" +
                        "\n" +
                        "9. Harvesting: \n" +
                        "Cherries are handpicked when they are fully ripe to avoid damage to the delicate fruit. Commercial cherry orchards may use mechanical harvesters to speed up the process, but handpicking remains the preferred method for ensuring fruit quality.\n" +
                        "\n" +
                        "10. Economic Importance: \n" +
                        "Cherries are commercially cultivated in many countries around the world and are valued for both domestic consumption and export. The cherry industry contributes significantly to local economies, particularly in regions known for their cherry production.\n" +
                        "\n" +
                        "In summary, cherries are delicious and nutritious fruits with a wide range of culinary uses and potential health benefits. Whether enjoyed fresh or incorporated into various dishes, cherries are a delightful addition to any diet.\n"
            )
        )
        plantList.add(
            plant(
                R.drawable.corn,
                "Corn",
                "Corn, also known as maize, is a staple food crop with a rich history and widespread cultivation worldwide. Here are some important aspects about corn:\n" +
                        "\n" +
                        "1. Botanical Background: \n" +
                        "Corn is a cereal grain that belongs to the grass family Poaceae. It originated in Mesoamerica and has been cultivated by indigenous peoples for thousands of years.\n" +
                        "\n" +
                        "2. Varieties: \n" +
                        "There are many varieties of corn, each with its own characteristics suited for specific purposes. Common types include sweet corn (consumed as a vegetable), field corn (used for livestock feed, industrial purposes, and processed food products), popcorn (a special type that pops when heated), and flint corn (known for its hard outer shell).\n" +
                        "\n" +
                        "3. Nutritional Value: \n" +
                        "Corn is rich in carbohydrates and provides essential nutrients such as dietary fiber, vitamins (including B vitamins like thiamine and folate), minerals (such as magnesium and phosphorus), and antioxidants like lutein and zeaxanthin.\n" +
                        "\n" +
                        "4. Culinary Uses: \n" +
                        "Corn is used in a wide variety of culinary applications. Sweet corn is often boiled, steamed, grilled, or roasted and served as a side dish or used in salads, soups, and casseroles. Cornmeal, made by grinding dried corn kernels, is used to make cornbread, tortillas, polenta, and various baked goods. Popcorn is a popular snack enjoyed worldwide.\n" +
                        "\n" +
                        "5. Industrial Uses: \n" +
                        "Beyond food, corn has many industrial applications. It is used in the production of ethanol fuel, high-fructose corn syrup (a sweetener used in processed foods and beverages), cornstarch (a thickening agent), corn oil (for cooking and industrial purposes), and bioplastics.\n" +
                        "\n" +
                        "6. Growth and Cultivation: \n" +
                        "Corn is grown in diverse climates around the world, from tropical to temperate regions. It requires warm temperatures, ample sunlight, and well-drained soil. The growing season varies depending on the variety and location.\n" +
                        "\n" +
                        "7. Genetic Diversity: \n" +
                        "Corn exhibits remarkable genetic diversity, with thousands of distinct varieties adapted to different environments and uses. Traditional breeding and genetic engineering have been used to develop corn varieties with improved traits such as disease resistance, higher yields, and nutritional quality.\n" +
                        "\n" +
                        "8. Harvesting and Storage: \n" +
                        "Corn is typically harvested when the kernels are mature and fully developed. It can be stored for extended periods under proper conditions, such as drying the kernels to reduce moisture content and storing them in a cool, dry place.\n" +
                        "\n" +
                        "9. Cultural Significance: \n" +
                        "Corn holds cultural significance in many societies, particularly among indigenous peoples in the Americas, where it has been a dietary staple and symbol of sustenance, fertility, and cultural identity for millennia.\n" +
                        "\n" +
                        "10. Economic Importance: \n" +
                        "Corn is one of the most important crops globally, both economically and as a source of food and feed. It plays a crucial role in food security, livelihoods, and trade, with millions of hectares cultivated worldwide each year.\n" +
                        "\n" +
                        "In summary, corn is a versatile and nutritionally valuable crop with diverse culinary, industrial, and cultural significance, making it a cornerstone of global agriculture and cuisine.\n"
            )
        )
        plantList.add(
            plant(
                R.drawable.pepper,
                "Bell Pepper",
                "Bell peppers, also known as sweet peppers or capsicum, are popular vegetables in many cuisines around the world. Here's some important information about bell peppers:\n" +
                        "\n" +
                        "1. Varieties: \n" +
                        "Bell peppers come in various colors, including green, red, yellow, orange, and even purple. Each color represents a different stage of ripeness, with green being the least ripe and red being the fully ripe stage. \n" +
                        "\n" +
                        "2. Nutritional Value: \n" +
                        "Bell peppers are low in calories and high in vitamins and antioxidants. They are an excellent source of vitamin C, vitamin A, vitamin B6, and fiber. \n" +
                        "\n" +
                        "3. Health Benefits: \n" +
                        "Consuming bell peppers may have several health benefits, including improved eye health, reduced risk of chronic diseases such as heart disease and cancer, and support for healthy digestion due to their fiber content.\n" +
                        "\n" +
                        "4. Cooking and Culinary Uses: \n" +
                        "Bell peppers are versatile vegetables and can be eaten raw or cooked. They are commonly used in salads, stir-fries, soups, stews, and as toppings for pizzas and sandwiches. They can also be stuffed and baked.\n" +
                        "\n" +
                        "5. Selection and Storage: \n" +
                        "When selecting bell peppers, choose ones that are firm, glossy, and free from wrinkles or soft spots. Store them in the refrigerator in a plastic bag for up to a week. \n" +
                        "\n" +
                        "6. Preparation: \n" +
                        "To prepare bell peppers, wash them thoroughly under running water. Cut off the stem end, remove the seeds and white membrane, and then slice or dice as desired.\n" +
                        "\n" +
                        "7. Culinary Companions: \n" +
                        "Bell peppers pair well with a variety of other ingredients, including onions, garlic, tomatoes, mushrooms, meats, poultry, seafood, and herbs such as basil, parsley, and oregano.\n" +
                        "\n" +
                        "8. Cultural Significance: \n" +
                        "Bell peppers are used in cuisines around the world, from Mediterranean dishes to Mexican, Thai, and Indian cuisines. They add color, flavor, and texture to many recipes.\n" +
                        "\n" +
                        "9. Growth and Cultivation: \n" +
                        "Bell peppers are grown in warm climates and are usually planted in the spring and harvested in the summer and fall. They thrive in well-drained soil and require plenty of sunlight to grow.\n" +
                        "\n" +
                        "10. Pesticide Concerns: \n" +
                        "Bell peppers are among the vegetables known to retain pesticides, so consider buying organic or washing them thoroughly before consumption if you're concerned about pesticide residues.\n" +
                        "\n" +
                        "In summary, bell peppers are not only tasty but also nutritious, versatile, and widely used in various cuisines worldwide.\n"
            )
        )

        plantList.add(
            plant(
                R.drawable.blueberry,
                "Blueberry",
                "Blueberries are small, round, and bluish-purple berries that grow on shrubs belonging to the genus Vaccinium. They are renowned for their sweet flavor and numerous health benefits. Here's some important information about blueberries:\n" +
                        "\n" +
                        "1. Nutritional Value: \n" +
                        "Blueberries are low in calories but high in nutrients. They are an excellent source of vitamin C, vitamin K, and manganese. They are also rich in antioxidants, particularly anthocyanins, which give them their characteristic blue-purple color and contribute to their health-promoting properties.\n" +
                        "\n" +
                        "2. Health Benefits: \n" +
                        "Consuming blueberries regularly has been linked to various health benefits, including improved heart health, enhanced brain function, reduced inflammation, and better blood sugar control. The antioxidants in blueberries help protect cells from damage caused by harmful molecules called free radicals.\n" +
                        "\n" +
                        "3. Varieties: \n" +
                        "There are several varieties of blueberries, including highbush blueberries (Vaccinium corymbosum), which are the most commonly cultivated type, and lowbush or wild blueberries (Vaccinium angustifolium), which are smaller and more intensely flavored. Cultivated blueberries are available in both fresh and frozen forms, while wild blueberries are often used in processed foods like jams, juices, and baked goods.\n" +
                        "\n" +
                        "4. Culinary Uses: \n" +
                        "Blueberries are incredibly versatile in the kitchen and can be enjoyed in various ways. They are commonly eaten fresh as a snack or added to cereals, yogurt, salads, and smoothies. They can also be used in baking, such as in muffins, pancakes, pies, and cobblers, or cooked into sauces and syrups for savory dishes like poultry or fish.\n" +
                        "\n" +
                        "5. Seasonality: \n" +
                        "Blueberries are typically in season during the summer months, from late spring to early fall, depending on the region. Fresh blueberries are harvested when they are fully ripe and have reached their peak flavor and sweetness.\n" +
                        "\n" +
                        "6. Storage: \n" +
                        "Fresh blueberries should be stored in the refrigerator, where they can remain fresh for up to two weeks. They can also be frozen for longer-term storage by spreading them in a single layer on a baking sheet and then transferring them to a freezer bag or container once frozen.\n" +
                        "\n" +
                        "7. Growth and Cultivation: \n" +
                        "Blueberries are native to North America and are cultivated in regions with acidic soil and cool climates. They grow on shrubs that range in height from a few inches to several feet and produce clusters of berries that ripen over the course of the growing season.\n" +
                        "\n" +
                        "8. Harvesting: \n" +
                        "Blueberries are typically handpicked when they are fully ripe to ensure optimal flavor and quality. Commercial blueberry farms may use mechanical harvesters for efficiency, especially for larger-scale operations.\n" +
                        "\n" +
                        "9. Economic Importance: \n" +
                        "Blueberries are commercially cultivated in many countries around the world and are valued for both domestic consumption and export. The blueberry industry contributes significantly to local economies, particularly in regions known for their blueberry production, such as the United States, Canada, and Chile.\n" +
                        "\n" +
                        "10. Cultural Significance: \n" +
                        "Blueberries have cultural significance in various indigenous cultures in North America, where they have been used for food, medicine, and ceremonial purposes for centuries. They are also celebrated in festivals and events that showcase their culinary and cultural importance.\n" +
                        "\n" +
                        "In summary, blueberries are not only delicious but also nutritious, versatile, and culturally significant fruits with a wide range of culinary uses and potential health benefits. Whether enjoyed fresh, frozen, or cooked into various dishes, blueberries are a delightful addition to any diet.\n"
            )
        )
        plantList.add(
            plant(
                R.drawable.pottato,
                "potato",
                "Potatoes are one of the most widely consumed and versatile vegetables worldwide, cherished for their nutritional value and culinary versatility. Here's some important information about potatoes:\n" +
                        "\n" +
                        "1. Botanical Background: \n" +
                        "Potatoes, scientifically known as Solanum tuberosum, are starchy tubers that belong to the nightshade family (Solanaceae). They are native to the Andes region of South America and have been cultivated for thousands of years.\n" +
                        "\n" +
                        "2. Varieties: \n" +
                        "There are thousands of potato varieties, each with its own characteristics, including size, shape, skin color, flesh color, and starch content. Common varieties include Russet, Yukon Gold, Red Bliss, Fingerling, and Purple Potatoes.\n" +
                        "\n" +
                        "3. Nutritional Value: \n" +
                        "Potatoes are rich in carbohydrates and provide essential nutrients such as vitamin C, potassium, vitamin B6, and dietary fiber (especially if consumed with the skin). They are relatively low in calories when prepared without added fats or oils.\n" +
                        "\n" +
                        "4. Health Benefits: \n" +
                        "Despite their reputation as a \"starchy\" vegetable, potatoes offer numerous health benefits. They are a good source of energy, support digestive health due to their fiber content, and provide important vitamins and minerals necessary for overall well-being.\n" +
                        "\n" +
                        "5. Culinary Uses: \n" +
                        "Potatoes are incredibly versatile in cooking and can be prepared in numerous ways. They can be boiled, steamed, roasted, mashed, baked, fried, or grilled. They are used in a wide range of dishes, including soups, stews, salads, casseroles, and side dishes.\n" +
                        "\n" +
                        "6. Storage: \n" +
                        "Potatoes should be stored in a cool, dark, and well-ventilated place, such as a pantry or cellar, away from direct sunlight. Avoid storing them in the refrigerator, as the cold temperatures can cause the starches to convert to sugars, affecting their taste and texture.\n" +
                        "\n" +
                        "7. Growth and Cultivation: \n" +
                        "Potatoes are grown in a variety of climates around the world, from temperate to subtropical regions. They are typically planted in the spring and harvested in the late summer or fall. Potatoes require well-drained soil and regular watering for optimal growth.\n" +
                        "\n" +
                        "8. Harvesting: \n" +
                        "Potatoes are harvested when the plants have reached maturity and the tubers have developed to the desired size. Depending on the variety, potatoes may be harvested by hand or with machinery. After harvesting, they undergo a curing process to toughen their skins for storage.\n" +
                        "\n" +
                        "9. Economic Importance: \n" +
                        "Potatoes are one of the most important food crops globally and are consumed in large quantities in many countries. They are a staple food in numerous cuisines and provide a significant source of nutrition and sustenance for millions of people around the world.\n" +
                        "\n" +
                        "10. Cultural Significance: \n" +
                        "Potatoes hold cultural significance in various societies and have been a dietary staple for centuries. They are celebrated in festivals, traditions, and culinary rituals in regions where they are prominently grown and consumed.\n" +
                        "\n" +
                        "In summary, potatoes are not only a versatile and nutritious vegetable but also an essential component of global cuisine and agricultural economies. Whether enjoyed as a side dish, main course, or ingredient in various recipes, potatoes remain a beloved and indispensable food crop worldwide.\n"
            )
        )
        plantList.add(
            plant(
                R.drawable.grape,
                "Grapes",
                "Grapes are one of the oldest and most widely cultivated fruits, known for their sweet flavor, juiciness, and versatility. Here's some important information about grapes:\n" +
                        "\n" +
                        "1. Botanical Background: \n" +
                        "Grapes belong to the Vitaceae family and are the fruit of flowering vines in the genus Vitis. There are thousands of grape varieties, each with its own characteristics, including color, size, flavor, and intended use.\n" +
                        "\n" +
                        "2. Varieties: \n" +
                        "Grapes come in various colors, including green (or white), red, purple (or blue), and black. Common grape varieties include Thompson Seedless (green), Red Globe (red), Concord (purple), and Cabernet Sauvignon (black), among many others.\n" +
                        "\n" +
                        "3. Nutritional Value: \n" +
                        "Grapes are low in calories and packed with essential nutrients. They are a good source of vitamin C, vitamin K, potassium, and antioxidants such as resveratrol, flavonoids, and anthocyanins. These compounds are associated with numerous health benefits, including reduced inflammation and protection against chronic diseases.\n" +
                        "\n" +
                        "4. Health Benefits: \n" +
                        "Consuming grapes regularly may have several health benefits, including improved heart health, better blood sugar control, enhanced cognitive function, and reduced risk of certain cancers. The antioxidants in grapes help neutralize harmful free radicals in the body.\n" +
                        "\n" +
                        "5. Culinary Uses: \n" +
                        "Grapes can be eaten fresh as a snack or incorporated into a wide range of culinary dishes. They are commonly used in fruit salads, desserts (such as tarts, pies, and sorbets), and beverages (including wine, juice, and smoothies). Grapes can also be dried to make raisins or used in savory dishes like salads and sauces.\n" +
                        "\n" +
                        "6. Seasonality: \n" +
                        "Grapes are typically harvested in late summer to early fall, depending on the variety and growing region. They are harvested when fully ripe and have reached their peak sweetness and flavor.\n" +
                        "\n" +
                        "7. Storage: \n" +
                        "Fresh grapes should be stored unwashed in the refrigerator, where they can remain fresh for up to a week. Wash them just before eating to prevent premature spoilage. Grapes can also be frozen for longer-term storage or used to make preserves and jams.\n" +
                        "\n" +
                        "8. Cultivation: \n" +
                        "Grapes are cultivated in temperate regions around the world, with major producing countries including Italy, Spain, France, the United States, and China. They require well-drained soil, ample sunlight, and proper pruning and trellising for optimal growth.\n" +
                        "\n" +
                        "9. Harvesting: \n" +
                        "Grapes are typically harvested by hand to avoid damaging the delicate fruit. Commercial vineyards may use machinery for larger-scale operations, but handpicking remains common for high-quality grapes intended for fresh consumption or winemaking.\n" +
                        "\n" +
                        "10. Cultural Significance: \n" +
                        "Grapes have cultural significance in many societies and are associated with symbolism, traditions, and celebrations. They are often featured in religious rituals, festivals, and cultural events, symbolizing abundance, fertility, and prosperity.\n" +
                        "\n" +
                        "In summary, grapes are not only delicious and nutritious fruits but also versatile ingredients with a rich cultural heritage and a wide range of culinary and health benefits. Whether enjoyed fresh, dried, or processed into various products, grapes remain a beloved and iconic fruit worldwide.\n"
            )
        )
        plantList.add(
            plant(
                R.drawable.strawberry,
                "Strawberry",
                "Strawberries are juicy, sweet, and aromatic fruits known for their vibrant red color and distinctive flavor. Here's some important information about strawberries:\n" +
                        "\n" +
                        "1. Botanical Background: \n" +
                        "Strawberries belong to the genus Fragaria in the Rosaceae family. They are technically not true berries but rather aggregate fruits, with seeds embedded on the outer surface.\n" +
                        "\n" +
                        "2. Varieties: \n" +
                        "There are numerous cultivars of strawberries, each with its own flavor, size, shape, and texture. Common varieties include June-bearing, everbearing, and day-neutral strawberries. Varieties also differ in their resistance to disease and tolerance to environmental conditions.\n" +
                        "\n" +
                        "3. Nutritional Value: \n" +
                        "Strawberries are low in calories but high in essential nutrients. They are an excellent source of vitamin C, manganese, and dietary fiber. They also contain antioxidants, such as flavonoids and phenolic compounds, which contribute to their health-promoting properties.\n" +
                        "\n" +
                        "4. Health Benefits: \n" +
                        "Consuming strawberries regularly has been associated with several health benefits, including improved heart health, better blood sugar regulation, reduced inflammation, and enhanced immune function. The antioxidants in strawberries help protect cells from oxidative damage.\n" +
                        "\n" +
                        "5. Culinary Uses: \n" +
                        "Strawberries are incredibly versatile in the kitchen and can be enjoyed in various ways. They are commonly eaten fresh as a snack or added to fruit salads, desserts (such as cakes, pies, and ice cream), breakfast dishes (like cereal and yogurt), and beverages (such as smoothies and cocktails).\n" +
                        "\n" +
                        "6. Seasonality: \n" +
                        "Strawberries are typically in season during the late spring and early summer months, although some varieties may produce fruit throughout the year in certain regions. They are harvested when fully ripe and have reached their peak sweetness and flavor.\n" +
                        "\n" +
                        "7. Storage: \n" +
                        "Fresh strawberries should be stored unwashed in the refrigerator, preferably in a single layer to prevent bruising. Wash them just before eating to avoid premature spoilage. Strawberries can also be frozen for longer-term storage or used to make preserves and jams.\n" +
                        "\n" +
                        "8. Cultivation: \n" +
                        "Strawberries are cultivated in temperate regions around the world, with major producing countries including the United States, Spain, Mexico, Turkey, and Egypt. They require well-drained soil, ample sunlight, and regular irrigation for optimal growth.\n" +
                        "\n" +
                        "9. Harvesting: \n" +
                        "Strawberries are typically harvested by hand to avoid damaging the delicate fruit. Commercial strawberry farms may use machinery for larger-scale operations, but handpicking remains common for high-quality strawberries intended for fresh consumption or processing.\n" +
                        "\n" +
                        "10. Cultural Significance: \n" +
                        "Strawberries have cultural significance in many societies and are associated with symbolism, traditions, and celebrations. They are often featured in festivals, weddings, and romantic occasions, symbolizing love, purity, and the arrival of spring.\n" +
                        "\n" +
                        "In summary, strawberries are not only delicious and nutritious fruits but also versatile ingredients with a rich cultural heritage and a wide range of culinary and health benefits. Whether enjoyed fresh, cooked, or processed into various products, strawberries remain a beloved and iconic fruit worldwide.\n"
            )
        )
        plantList.add(
            plant(
                R.drawable.peach,
                "peach",
                "Peaches are juicy, sweet, and fragrant fruits known for their fuzzy skin and delicious flavor. Here's some important information about peaches:\n" +
                        "\n" +
                        "1. Botanical Background: \n" +
                        "Peaches belong to the Prunus genus in the Rosaceae family, along with other stone fruits like cherries, plums, and apricots. They are native to China but are now cultivated in many regions around the world.\n" +
                        "\n" +
                        "2. Varieties: \n" +
                        "There are hundreds of peach varieties, each with its own characteristics, including size, color, flavor, and texture. Common types include freestone peaches (where the flesh easily separates from the pit) and clingstone peaches (where the flesh clings to the pit). Peaches also vary in color, ranging from yellow to orange to red.\n" +
                        "\n" +
                        "3. Nutritional Value: \n" +
                        "Peaches are low in calories but rich in essential nutrients. They are a good source of vitamins A and C, potassium, and dietary fiber. They also contain antioxidants such as flavonoids and phenolic compounds, which contribute to their health benefits.\n" +
                        "\n" +
                        "4. Health Benefits: \n" +
                        "Consuming peaches regularly has been associated with several health benefits, including improved digestion, enhanced heart health, better skin health, and reduced risk of certain chronic diseases. The antioxidants in peaches help protect cells from oxidative damage.\n" +
                        "\n" +
                        "5. Culinary Uses: \n" +
                        "Peaches are incredibly versatile in the kitchen and can be enjoyed in various ways. They are commonly eaten fresh as a snack or added to fruit salads, desserts (such as pies, cobblers, and ice cream), breakfast dishes (like oatmeal and yogurt), and beverages (such as smoothies and cocktails). Peaches can also be grilled, baked, or cooked into jams and preserves.\n" +
                        "\n" +
                        "6. Seasonality: \n" +
                        "Peaches are typically in season during the summer months, from late spring to early fall, depending on the variety and growing region. They are harvested when fully ripe and have reached their peak sweetness and flavor.\n" +
                        "\n" +
                        "7. Storage: \n" +
                        "Fresh peaches should be stored at room temperature until they are fully ripe and fragrant. Once ripe, they can be stored in the refrigerator for a few days to prolong freshness. Avoid washing peaches until ready to eat to prevent premature spoilage.\n" +
                        "\n" +
                        "8. Cultivation: \n" +
                        "Peaches are cultivated in temperate regions around the world, with major producing countries including China, the United States, Italy, Spain, and Greece. They require well-drained soil, ample sunlight, and regular irrigation for optimal growth.\n" +
                        "\n" +
                        "9. Harvesting: \n" +
                        "Peaches are typically harvested by hand to avoid damaging the delicate fruit. They are harvested when fully ripe and have developed their characteristic flavor, aroma, and color. Commercial peach orchards may use machinery for larger-scale operations, but handpicking remains common for high-quality peaches intended for fresh consumption or processing.\n" +
                        "\n" +
                        "10. Cultural Significance: \n" +
                        "Peaches have cultural significance in many societies and are associated with symbolism, traditions, and celebrations. They are often featured in festivals, weddings, and culinary rituals, symbolizing abundance, prosperity, and good fortune.\n" +
                        "\n" +
                        "In summary, peaches are not only delicious and nutritious fruits but also versatile ingredients with a rich cultural heritage and a wide range of culinary and health benefits. Whether enjoyed fresh, cooked, or processed into various products, peaches remain a beloved and iconic fruit worldwide.\n"
            )
        )
        plantList.add(
            plant(
                R.drawable.orange,
                "Orange",
                "Oranges are round citrus fruits with a bright orange skin and a juicy, flavorful interior. Here's some important information about oranges:\n" +
                        "\n" +
                        "1. Botanical Background: \n" +
                        "Oranges belong to the Rutaceae family and the Citrus genus. They are believed to have originated in Southeast Asia, but are now cultivated in many parts of the world with warm climates.\n" +
                        "\n" +
                        "2. Varieties: \n" +
                        "There are several varieties of oranges, each with its own characteristics, including flavor, sweetness, and acidity. Common types include Navel oranges, Valencia oranges, Blood oranges, and Mandarin oranges (such as Clementines and Satsumas).\n" +
                        "\n" +
                        "3. Nutritional Value: \n" +
                        "Oranges are low in calories but high in essential nutrients. They are an excellent source of vitamin C, potassium, dietary fiber, and antioxidants such as flavonoids and carotenoids. Oranges also contain small amounts of other vitamins and minerals, including vitamin A, folate, and calcium.\n" +
                        "\n" +
                        "4. Health Benefits: \n" +
                        "Consuming oranges regularly has been associated with several health benefits, including improved immune function, enhanced heart health, better digestion, and reduced risk of certain chronic diseases. The antioxidants in oranges help protect cells from oxidative damage.\n" +
                        "\n" +
                        "5. Culinary Uses: \n" +
                        "Oranges are incredibly versatile in the kitchen and can be enjoyed in various ways. They are commonly eaten fresh as a snack or added to fruit salads, desserts (such as cakes, tarts, and sorbets), breakfast dishes (like juice, smoothies, and oatmeal), and savory dishes (such as salads, marinades, and sauces). Orange zest and juice are also used to flavor both sweet and savory dishes.\n" +
                        "\n" +
                        "6. Seasonality: \n" +
                        "Oranges are available year-round in many regions, although they are typically in season during the winter months. They are harvested when fully ripe and have reached their peak flavor and sweetness.\n" +
                        "\n" +
                        "7. Storage: \n" +
                        "Fresh oranges should be stored at room temperature or in the refrigerator, depending on preference. They can be stored in a cool, dry place for several days to a week, or in the refrigerator for longer-term storage. Once cut, oranges should be consumed within a few days to maintain freshness.\n" +
                        "\n" +
                        "8. Cultivation: \n" +
                        "Oranges are cultivated in subtropical and tropical regions around the world, with major producing countries including Brazil, the United States, China, India, and Spain. They require well-drained soil, ample sunlight, and regular watering for optimal growth.\n" +
                        "\n" +
                        "9. Harvesting: \n" +
                        "Oranges are typically harvested by hand to avoid damaging the delicate fruit. They are harvested when fully ripe and have developed their characteristic color, aroma, and sweetness. Commercial orange orchards may use machinery for larger-scale operations, but handpicking remains common for high-quality oranges intended for fresh consumption or processing.\n" +
                        "\n" +
                        "10. Cultural Significance: \n" +
                        "Oranges have cultural significance in many societies and are associated with symbolism, traditions, and celebrations. They are often featured in festivals, holidays, and religious rituals, symbolizing abundance, prosperity, and good luck.\n" +
                        "\n" +
                        "In summary, oranges are not only delicious and nutritious fruits but also versatile ingredients with a rich cultural heritage and a wide range of culinary and health benefits. Whether enjoyed fresh, squeezed into juice, or incorporated into various dishes, oranges remain a beloved and iconic fruit worldwide.\n"
            )
        )
        plantList.add(
            plant(
                R.drawable.soy,
                "Soybean",
                "Soybeans, also known as soya beans, are a type of legume native to East Asia. They are widely cultivated for their edible beans, which have numerous culinary and nutritional uses. Here's some important information about soybeans:\n" +
                        "\n" +
                        "1. Botanical Background: \n" +
                        "Soybeans belong to the Fabaceae family and the Glycine genus. They are annual plants that produce pods containing edible seeds.\n" +
                        "\n" +
                        "2. Nutritional Value: \n" +
                        "Soybeans are highly nutritious and are considered a complete protein, as they contain all essential amino acids necessary for human health. They are also rich in fiber, vitamins (such as folate and vitamin K), minerals (including iron, magnesium, and phosphorus), and phytochemicals (such as isoflavones).\n" +
                        "\n" +
                        "3. Health Benefits: \n" +
                        "Consuming soybeans and soy products has been associated with several health benefits, including improved heart health, better bone health, reduced risk of certain cancers (such as breast and prostate cancer), and better management of menopausal symptoms. The isoflavones in soybeans have estrogen-like effects and may help alleviate hot flashes and other menopausal symptoms in some individuals.\n" +
                        "\n" +
                        "4. Culinary Uses: \n" +
                        "Soybeans are incredibly versatile in the kitchen and can be used to make a wide variety of foods. Common soy-based products include tofu (bean curd), tempeh, soy milk, soy sauce, miso, edamame (immature soybeans), and soybean oil. These products are used in various cuisines around the world, particularly in East Asian and vegetarian cooking.\n" +
                        "\n" +
                        "5. Processing: \n" +
                        "Soybeans undergo various processing methods to create different soy products. For example, soybeans can be crushed and cooked to make soy milk, which can be further processed into tofu or fermented to make soy sauce and miso. Soybeans can also be fermented with a specific fungus to produce tempeh, a nutritious and protein-rich food.\n" +
                        "\n" +
                        "6. Growth and Cultivation: \n" +
                        "Soybeans are grown in many countries around the world, with major producers including the United States, Brazil, Argentina, China, and India. They are typically planted in the spring and harvested in the fall. Soybeans require well-drained soil, ample sunlight, and sufficient moisture for optimal growth.\n" +
                        "\n" +
                        "7. Harvesting: \n" +
                        "Soybeans are harvested when the pods have matured and the seeds have reached their full size and maturity. They are typically harvested using combine harvesters, which cut the plants and separate the beans from the pods.\n" +
                        "\n" +
                        "8. Economic Importance: \n" +
                        "Soybeans are one of the most important crops globally and are used extensively for both human consumption and animal feed. They are also processed into various industrial products, including biodiesel fuel, soy-based plastics, and soy protein isolate used in food and beverage manufacturing.\n" +
                        "\n" +
                        "9. Environmental Impact: \n" +
                        "Soybean cultivation can have environmental implications, including deforestation (particularly in regions like the Amazon rainforest for soybean farming), habitat loss, and potential soil degradation if not managed sustainably. However, soybeans can also be part of sustainable agricultural practices, such as crop rotation and organic farming methods.\n" +
                        "\n" +
                        "10. Genetic Modification: \n" +
                        "Soybeans are one of the most commonly genetically modified crops, with many varieties engineered to be herbicide-resistant or to produce specific traits desired by farmers or food manufacturers. This has led to debates over the safety and environmental impact of genetically modified organisms (GMOs) in food production.\n" +
                        "\n" +
                        "In summary, soybeans are highly nutritious legumes with a wide range of culinary uses and potential health benefits. Whether consumed in traditional forms like tofu and tempeh or in processed products like soy milk and soy sauce, soybeans play a significant role in global agriculture, nutrition, and food production.\n"
            )
        )
        plantAdapter = PlantAdaptor(plantList)
        recyclerView.adapter = plantAdapter

        plantAdapter.onItemClick = {
            val intent = Intent(this, DetailedActivity::class.java)
            intent.putExtra("plant", it)
            startActivity(intent)
            startActivity(intent)
        }


        val horizontalLayoutManagaer =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerView.layoutManager = horizontalLayoutManagaer

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        checkBTN = findViewById(R.id.imageCheck)
        checkBTN.setOnClickListener {
            val intent = Intent(this, check::class.java)
            startActivity(intent)
        }

    }

    private fun filterList(query: String?) {
        if(query !=null){
            val filteredList = ArrayList<plant>()
            for (i in plantList){
                if (i.name.lowercase(Locale.ROOT).contains(query))
                {
                    filteredList.add(i)
                }
            }
            if (filteredList.isEmpty()){
                Toast.makeText(this, "No Data Found", Toast.LENGTH_SHORT).show()
            }else{
                plantAdapter.setFilteredList(filteredList)
            }
        }
    }
}