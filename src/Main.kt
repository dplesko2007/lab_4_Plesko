fun main() {
    val hello: () -> Unit = { println("hello") }
    hello()
//    attack("Goblin")
//    GreetPlayer()
//    showChatMessage("Hi!")
//    showPlyaerStats("Danny",250)
//    createCharacter("Daniel", 15, "Mage")
//    val damage = calculateDamage(10, 1.0)
//    println(sum(10,15))
//    val sword = mutableListOf("Sword")
//    upgradeWeapon(sword)
//    println(sword)
//    showWarning("low hp!")
//    println(isPlayerAlive(10))
//    println(isPlayerAlive(0))
//    attack()
//    attack("Goblin")
//    attack("Dragon", 50)
//    usePotion("Healing", 50)
//    usePotion(50, "Healing")
//    val sum = fun(x: Int, y: Int): Int = x + y
//    println(sum(10,15))
//    println(
//        fun(a: Int, b: Int): Int {
//            return a+b
//        }
//            (10,15))
//    val Hello = {println("Hello Kotlin")}
//    hello()
//    hello()
//    val hello: ()->Unit = {println("Hello Kotlin")}
//    val attack = {enemy: String -> println("$enemy attacked")}
//    val numbers = listOf(1,2,3)
//    val doubled = numbers.map {it * 2}
//    println(doubled)
//    val numbers2 = listOf(1,2,3,4,34,56,67,89,10,23)
//    val doubled2 = numbers.filter{it % 2 == 0}
//    println(doubled2)
//    applyEffect { it + 20 }
//    applyEffect { it - 50 }
//    onEvent("rain") {
//        println("Player is wet")
//    }
//    val kills = createCounter()
//    println(kills())
//    println(kills())
}
//fun createCounter(): () -> Int {
//    var count = 0
//    return { ++ count }
//}
//fun onEvent(eventType: String, action: (String) -> Unit) {
//    println("Event: $eventType")
//    action(eventType)
//}
//fun applyEffect(effect: (Int) -> Int) {
//    val health = 100
//    println("New health: ${effect(health)}")
//}
//fun attack() = println("air attack!")
//fun attack(enemy: String) = println("$enemy was attacked.")
//fun attack(enemy: String, damage: Int) = println("$enemy was attacked with $damage HP!")
//fun attack(target: String) = println("$target was attacked.")
//fun attack(targetID: Int) = println("enemy $targetID was attacked")
//fun usePotion(name: String, power: Int) = println("Potion $name was used. (+$power HP)")
//fun usePotion(power: Int, name: String) = println("Potion $name was used. (+$power HP)")

//fun isPlayerAlive(health: Int): Boolean = health > 0
//fun showWarning(message: String):  {
//    println("attention: $message")
//}
//fun upgradeWeapon(weapon: MutableList<String>) {
//    weapon.add("Upgrade +1")
//}
//fun buffAttack(attack: Int) {
//    attack = attack * 2
//}
//val sum1 = fun(x: Int, y: Int): Int = x+y
//val sum3 = {x: Int, y: Int -> x+y}
//val attack = {enemy: String -> println("Attacked $enemy")}
//val greet = fun (name: String) {
//    println("$name")
//}
//
//fun GreetPlayer() = println("Hello player!")
//fun showChatMessage(text: String) = println(text)
//fun showPlyaerStats(name: String, health: Int) {
//    println("Player: $name, Health: $health")
//}
//fun createCharacter(name: String, level: Int = 1, classType: String = "newbie") {
//    println("Player: $name; Level = $level; Class = $classType")
//}
//fun calculateDamage(basedmg: Int, multipl: Double):Int {
//    return(basedmg * multipl).toInt()
//}
//fun ShowMessage(text: String) {
//    println(text)
//}
//fun sum(a: Int, b: Int):Int {
//    return(a+b)
//}
//fun sum(a: Double, b: Double):Double {
//    return(a+b)
//}
