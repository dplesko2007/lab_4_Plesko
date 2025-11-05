fun main() {
    showGameLogo("===ZADANIE 1===")
    showGameLogo("===ZADANIE 1===")
    showEnemy("Danil", 2)
    spawnEnemy("Ororo", 300, false)
    spawnEnemy("Король ночи", 500, true)
    calculateXP(5)
    checkInventory("Sword")
    checkInventory("")
    castSpell("fireball", 5)
    createWeapon("Wand", 100, true)
}
//1
fun showGameLogo(gameName: String) {
    println()
}
//2
fun showEnemy(name: String, level: Int) {
    println("Враг: $name (Уровень: $level)")
}
//3
fun spawnEnemy(name: String, health: Int = 100, isBoss: Boolean = false) {
    if (isBoss == false) print("Враг: $name (Здоровье: $health HP\${if (isBoss) ") else print("Босс! $name")
}
//4
//5
fun calculateXP(level: Int) {
    print("XP = ${level * 1000}")
}
//6
fun checkInventory(item: String): Boolean {
    if (item == "") return false else return true
}
//7
fun castSpell(Spell: String? = null, power: Int? = null) {
    if (Spell != null) {
        println("Каст заклинания $Spell")
    }
    else if (Spell != null && power != null) {
        println("Каст $Spell с силой $power")
    }
    else {
        println("Создаю случайное заклинание")
    }
}
//8
fun createWeapon(name: String, damage: Int? = null, isMagic: Boolean? = null) {
    if (name != null) {
        println("оружие: $name")
    }
    else if (name != null && damage != null) {
        println("оружие: $name (Урон: $damage)")
    }
    else {
        if (isMagic == true) print("(Магическое оружие: $name (Урон: $damage))") else print(("Обычное оружие: $name (Урон: $damage)"))
    }
}
//9
fun heal(amount: Int? = null, isPotion: Boolean? = null) {
    if (amount != null) {
        print("$amount HP восстановлено")
    } else if (amount != null && isPotion != null) {
        if (isPotion == true) print("Выпито зелье (+$amount HP)") else print("Заклинание лечения (+$amount HP)")
    }
}