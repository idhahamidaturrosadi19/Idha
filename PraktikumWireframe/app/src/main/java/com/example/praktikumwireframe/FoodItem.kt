package com.example.praktikumwireframe

data class FoodItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: String,
    val colorRes: Int
)

object FoodData {
    val foodList = listOf(
        FoodItem(
            1,
            "Espresso Double Shot",
            "Kopi espresso murni dengan intensitas tinggi dan aroma khas",
            "Rp 18.000",
            R.color.coffeeDeep
        ),
        FoodItem(
            2,
            "Caramel Macchiato",
            "Espresso dengan susu steamed dan saus karamel manis",
            "Rp 28.000",
            R.color.caramelGold
        ),
        FoodItem(
            3,
            "Tiramisu Classic",
            "Dessert Italia dengan ladyfinger, mascarpone, dan kopi",
            "Rp 35.000",
            R.color.coffeeMocha
        ),
        FoodItem(
            4,
            "Chocolate Lava Cake",
            "Kue cokelat hangat dengan lelehan cokelat di tengah",
            "Rp 32.000",
            R.color.chocolateDark
        ),
        FoodItem(
            5,
            "Matcha Cheesecake",
            "Cheesecake lembut dengan rasa matcha premium Jepang",
            "Rp 38.000",
            R.color.mintFresh
        ),
        FoodItem(
            6,
            "Affogato Premium",
            "Vanilla ice cream disiram espresso panas yang nikmat",
            "Rp 30.000",
            R.color.coffeeDeep
        ),
        FoodItem(
            7,
            "Red Velvet Cake",
            "Kue red velvet lembut dengan cream cheese frosting",
            "Rp 36.000",
            R.color.berryPink
        ),
        FoodItem(
            8,
            "Vanilla Latte",
            "Espresso dengan susu dan vanilla syrup yang creamy",
            "Rp 25.000",
            R.color.creamyWhite
        ),
        FoodItem(
            9,
            "Mocha Frappuccino",
            "Kopi dingin blended dengan cokelat dan whipped cream",
            "Rp 32.000",
            R.color.coffeeMocha
        ),
        FoodItem(
            10,
            "Panna Cotta Berry",
            "Dessert Italia lembut dengan berry sauce segar",
            "Rp 33.000",
            R.color.berryPink
        ),
        FoodItem(
            11,
            "Cappuccino Hazelnut",
            "Cappuccino klasik dengan sirup hazelnut premium",
            "Rp 27.000",
            R.color.coffeeMocha
        ),
        FoodItem(
            12,
            "Creme Brulee",
            "Custard creamy dengan karamel renyah di atasnya",
            "Rp 40.000",
            R.color.caramelGold
        )
    )
}
