fun main() {
    // задание 1

    val sword = Weapon()
    sword.name = "Сан-страйк"
    sword.damage = 15
    sword.type = "Ожог"
    sword.showInfo()
    sword.use()
    sword.upgrade(5)
    sword.showInfo()
    println()

    // задание 2

    val student1 = Student()
    student1.name = "Данил"
    student1.age = 18
    student1.introduce()
    student1.haveBirthday()
    println()

    // задание 3

    val group = Group()
    group.groupName = "ИСП-232"

    val ivan = Student()
    ivan.name = "Данил"
    ivan.age = 18

    val denis = Student()
    denis.name = "Паша"
    denis.age = 18

    group.addStudent(ivan)
    group.addStudent(denis)
    println()

    group.listStudents()
    println()

    group.celebrateBirthdays()
    println()

    group.listStudents()
    println()

    // задание 4

    val calculator = GeometryCalculator()

    println("== ПРЯМОУГОЛЬНИКИ ==")
    calculator.rectangleInfo(4, 5)
    calculator.rectangleInfo(3, 6)

    println("== ОКРУЖНОСТИ ==")
    calculator.circleInfo(5)
    calculator.circleInfo(10)

    println("== ТРЕУГОЛЬНИКИ ==")
    calculator.triangleInfo(3, 4, 5)
    calculator.triangleInfo(5, 5, 5)
    calculator.triangleInfo(2, 3, 4)
}