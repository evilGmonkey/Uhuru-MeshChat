package com.meshchat.util

import kotlin.random.Random

object PseudonymGenerator {
    private val adjectives = listOf("Swift","Brave","Calm","Dark","Eager","Fair","Gentle","Happy","Keen","Lively","Merry","Noble","Proud","Quick","Bold","Cool","Epic","Fierce","Grand","Iron","Jolly","Kind","Lucky","Mighty","Pure","Royal","Sage","Wise","Zen","Agile","Bright","Deep","Free","Gold","Jade","Light","Moon","Night","Ocean","Pine","River","Silver","Storm","Thunder","Winter")
    private val animals = listOf("Fox","Wolf","Bear","Hawk","Eagle","Lion","Tiger","Deer","Owl","Raven","Falcon","Panther","Lynx","Otter","Badger","Crane","Swan","Dolphin","Whale","Shark","Turtle","Rabbit","Moose","Elk","Coyote","Jaguar","Leopard","Puma","Zebra","Koala","Panda","Penguin","Crow","Jay","Finch","Sparrow","Robin","Dove","Phoenix","Dragon","Griffin")
    
    fun generate(): String {
        val adj = adjectives.random()
        val animal = animals.random()
        val num = Random.nextInt(10, 100)
        return "$adj-$animal-$num"
    }
}
