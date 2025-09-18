package org.example.app

import org.example.utils.Printer


fun main()
{
    val listOfFuncsSameSignaYo: List<(Float, Float) -> Float> = listOf(::sum, ::sub, ::mul, ::div)

    for(func in listOfFuncsSameSignaYo) println(func(42.0f, 4.20f))
    println()

    val listOfFuncsDiffSignaYo: List<Any> = listOf(::signa1, ::signa2, ::signa3, ::signa4)

    println((listOfFuncsDiffSignaYo[0] as (Int) -> Int)(42))
    println((listOfFuncsDiffSignaYo[1] as (String) -> String)("42 bratuha yo yo yo"))
    println((listOfFuncsDiffSignaYo[2] as (Float) -> Boolean)(42.4242f))
    println((listOfFuncsDiffSignaYo[3] as (Int) -> Unit)(42))

    val listOfFuncsParamsYo: List<Any> = listOf(::params1, ::params2, ::params3, ::params4)
    println()

    println((listOfFuncsParamsYo[0] as () -> Float)())
    println((listOfFuncsParamsYo[1] as (Float) -> Float)(4.20f))
    println((listOfFuncsParamsYo[2] as (Float, Float) -> Float)(4.20f, 0.42f))
    println((listOfFuncsParamsYo[3] as (Float, Float, Float) -> Float)(4.20f, 0.42f, 0.042f))
    println()

    val num: Int = 2
    println(num.bratuha())
    println(num.neBratuha())
    println(num.cheboksar())
    println(num.bratuha().neBratuha().cheboksar())
    println()

    val num2: Int = 0
    println(num2.howTimesBratuha(10))
}

fun sum(num1: Float, num2: Float): Float = num1 + num2
fun sub(num1: Float, num2: Float): Float = num1 - num2
fun mul(num1: Float, num2: Float): Float = num1 * num2
fun div(num1: Float, num2: Float): Float = num1 / num2

fun signa1(num: Int): Int = num * num
fun signa2(sentence: String): String = "$sentence yo, yo, yo"
fun signa3(num: Float): Boolean = num > 1.2345f
fun signa4(num: Int): Unit = println("yo, yo, yo\n$num")

fun params1(): Float = 42.0f
fun params2(num1: Float): Float = 42.0f * num1
fun params3(num1: Float, num2: Float): Float = 42.0f * num1 / num2
fun params4(num1: Float, num2: Float, num3: Float): Float = 42.0f * num1 / num2 / 42.0f

fun Int.bratuha(): Int = this + 42
fun Int.neBratuha(): Int = this - 42
fun Int.cheboksar(): Int
{
    println("Poshel Nafig Naher, Cheboks")
    return this - 42000
}

fun Int.howTimesBratuha(times: Int): Int = this + (times * 42)