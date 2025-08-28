class Temperature {
    private var currentTemperature: Double = 0.00

    fun getTempInCel() = currentTemperature - 273.15

    fun getTempInFar(): Double {
        return (getTempInCel() - 32) * 5.0/9.0
    }

    fun getTempInKel() = currentTemperature

    //or

    /*fun getTemp(type: TempType): Double {
        return if (type == TempType.Celsius) {
             currentTemperature - 273.15
        }
        else if (type == TempType.Fahrenheit) {
             ((currentTemperature - 273.15) - 32) * 5.0/9.0
        }
        else
             currentTemperature
    }*/

    //or

    fun getTemp(type: TempType) = when (type) {
        TempType.Celsius -> {
            getTempInCel()
        }
        TempType.Fahrenheit -> {
            getTempInFar()
        }
        else -> getTempInKel()
    }
}