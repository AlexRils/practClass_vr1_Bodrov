class Auto constructor(val _bensin: Int, val _name: String, val _age: Int) {

var bensin: Int
var name: String
var age: Int

init {
    bensin = _bensin
    name = _name
    age = _age
}
    fun Info() {
        println("бензин ${bensin} имя ${name} год ${age}")
    }


    fun Rash(): Int {
        var rash = (bensin /8)*100
        println("средний расход ${rash}")
        return rash;
    }


    fun Money(): Int {
        var money = bensin*90
        println("цена за бензин ${money}")
        return money;
    }
}