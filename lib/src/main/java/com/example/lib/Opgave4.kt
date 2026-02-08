package com.example.lib
/*
Get an LLM (ChatGPT, Deepseek, etc) to solve the following exercise two times. One as a junior developer, one as a senior developer.
Describe the differences in the the two solutions. What solution do you prefer? Are there concepts you dont understand. If so learn them and explain them.
Create 2 classes Circle & Triangle with a parent class: Shape.
Every shape has two attributes
color
isTransparent
Furthermore every class has private attributes to calculate perimeter and area for each shape.
E.g. a Rectangle has the attributes: height, width, color & isTransparent
The attributes are set in the constructor
The 2 classes all overrides the following abstract methods from their parent class:
calculatePermeter
calculateArea
The functions will return the permeter or area of the shape.
*/

/* --------- Senior Version --------- */

sealed class Shape(
    val color: String,
    val isTransparent: Boolean
) {
    abstract fun calculatePerimeter(): Double
    abstract fun calculateArea(): Double
}


class Circle(
    private val radius: Double,
    color: String,
    isTransparent: Boolean
) : Shape(color, isTransparent) {

    override fun calculatePerimeter(): Double =
        2 * PI * radius

    override fun calculateArea(): Double =
        PI * radius * radius
}


class Triangle(
    private val base: Double,
    private val height: Double,
    private val sideB: Double,
    private val sideC: Double,
    color: String,
    isTransparent: Boolean
) : Shape(color, isTransparent) {

    override fun calculatePerimeter(): Double =
        base + sideB + sideC

    override fun calculateArea(): Double =
        (base * height) / 2
}



/* --------- Code (Junior Version) --------- */

abstract class Shape(val color: String, val isTransparent: Boolean) {
    abstract fun calculatePerimeter(): Double

    abstract fun calculateArea(): Double
}

class Circle(private val radius: Double, color: String, isTransparent: Boolean) : Shape(color, isTransparent) {

    override fun calculatePerimeter(): Double {
        return 2 * Math.PI * radius
    }

    override fun calculateArea(): Double {
        return Math.PI * radius * radius
    }
}

class Triangle(
    private val sideA: Double,
    private val sideB: Double,
    private val sideC: Double,
    private val height: Double,
    color: String,
    isTransparent: Boolean
) : Shape(color, isTransparent) {

    override fun calculatePerimeter(): Double {
        return sideA + sideB + sideC
    }

    override fun calculateArea(): Double {
        return (sideA * height) / 2
    }
}

/*
Den største forskel på junior- og senior-koden er, at senior-koden bruger sealed class i stedet for
abstract class. En sealed class gør, at alle underklasser skal ligge i samme fil, hvilket giver bedre
overblik og mere kontrol over strukturen. En abstract class er mere fleksibel, men kan hurtigt blive
uoverskuelig i større projekter.

Senior-koden bruger også expression bodies i stedet for almindelige kodeblokke med {}, hvilket gør
koden kortere og lettere at læse. Derudover bruges kotlin.math.PI i stedet for Math.PI, som er mere
passende i Kotlin.

Der er også forskel på navngivningen. I Triangle-klassen bruges base i stedet for sideA, hvilket gør
det tydeligere, hvilken side der bruges sammen med højden i beregningen af arealet.

Senior-koden er mere overskuelig, fordi den er kortere og har bedre navngivning. Sealed class giver
mere kontrol over klasserne, og expression bodies gør koden mere læsbar.
*/