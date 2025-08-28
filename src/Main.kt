fun main(args: Array<String>) {
    val temperature = Temperature()
    //temperature.currentTemperature = 45.0
    print ("The current temperature in Cel is ${temperature.getTemp(type = TempType.CEL)}")
}