//1) Hayvanlar için temel trait özelliklerini belirledik
trait Animal {
  def name: String

  def introduce(): Unit =
    println("Hello, I am " + name)
}

//2) Yüzme yeteneği olanlar için trait
trait CanSwim {
  def swim(): Unit =
    println("Swimming...")
}

//3) Tırmanabilenler için trait
trait CanClimb {
  def climb(): Unit =
    println("Climbing...")
}

//4) Fish sınıfı
class Fish extends Animal with CanSwim {
  override val name: String = "Fish"
}

//5) Monkey sınıfı
class Monkey extends Animal with CanClimb {
  override val name: String = "Monkey"
}

//6) Otter sınıfı
class Otter extends Animal with CanSwim with CanClimb {
  override val name: String = "Otter"
}

object TestAnimals:
  def main(args: Array[String]): Unit =
    //Exercise 1 Kodların Aynısı
    val fish = new Fish
    val swimmingMonkey = new Monkey with CanSwim
    val otter = new Otter

    fish.introduce()
    fish.swim()

    swimmingMonkey.introduce()
    swimmingMonkey.climb()
    swimmingMonkey.swim()

    otter.introduce()
    otter.swim()
    otter.climb()



    //exercise 2

    println("\nEXERCISE 2")

    //Farklı kombinasyonlarda örnekler
    val monkeyNormal = new Monkey
    val monkeyBoth = new Monkey with CanSwim
    val otter2 = new Otter

    //list oluşturuluyor (Animal türünden)
    val animals: List[Animal] = List(fish, swimmingMonkey, otter, monkeyNormal, monkeyBoth, otter2)

    //1. tur: introduce() çağır
    println("\nIntroductions")
    animals.foreach(a => a.introduce()) //burda her hayvanı çağırır

    //2. tur: trait yeteneklerine göre işlem kontrol ediyor
    println("\nTrait Abilities")
    animals.foreach {
      case a: CanSwim =>
        print(a.name + ": ")
        a.swim()
      case _ =>
        println("no abilities.")
    }

    println("\nTrait Abilities")
    animals.foreach {
      case a: CanClimb =>
        print(a.name + ": ")
        a.climb()
      case _ =>
        println("no abilities.")
    }


