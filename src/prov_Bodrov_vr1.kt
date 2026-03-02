fun main() {

    try {

var arrays = Array(3) {i -> Auto(0, "", 0 )}
        for (i in 0..2) {

            println("введите бензин ${i}")
            arrays[i].bensin= readLine()!!.toInt()
            println("введите название ${i}")
            arrays[i].name = readLine()!!.toString()
            println("введите год ${i}")
            arrays[i].name = readLine()!!.toString()

        }

       // var fun1: auto = auto(arrays[0].bensin, arrays[0].name, arrays[0].age)

       // var fun2: auto = auto(arrays[1].bensin, arrays[1].name, arrays[1].age)

       //var fun3: auto = auto(arrays[2].bensin, arrays[2].name, arrays[2].age)

        for (i in 0..2) {

            arrays[i].Info()
            arrays[i].Rash()
            arrays[i].Money()

        }




    }
    catch (e:NumberFormatException) {

    }


}