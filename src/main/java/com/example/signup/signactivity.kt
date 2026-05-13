package com.example.signup

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class signactivity : AppCompatActivity() {

    private val handler = Handler(Looper.getMainLooper())
    private var selectedWord = StringBuilder()
    private var storyLetters: List<Char> = listOf()
    private var currentIndex = 0

    // Example story database
    private val stories = mapOf(
        "apple" to "Once upon a time, an apple fell from a tree and started an adventure!",
        "ball" to "A little ball rolled down the hill and met a friendly puppy!",
        "cat" to "The cat climbed the roof and saw the shining stars!",
        "dog" to "A happy dog wagged its tail and ran across the field!",
        "sun" to "The sun smiled brightly and warmed the morning sky!",
        "moon" to "The moon peeked through the clouds and lit the night!",
        "star" to "A tiny star twinkled and told a story to the night sky!",
        "tree" to "A tall tree whispered secrets to the gentle wind!",
        "river" to "The river flowed swiftly, carrying tales of old adventures!",
        "mountain" to "The mountain stood proudly, watching over the valley below!",
        "rain" to "Raindrops danced on the roof and sang a joyful melody!",
        "flower" to "A colorful flower bloomed, spreading happiness all around!",
        "bird" to "A little bird sang a beautiful tune at sunrise!",
        "butterfly" to "A butterfly fluttered from flower to flower, exploring the garden!",
        "train" to "A train chugged along the tracks, carrying happy travelers!",
        "car" to "A shiny car zoomed past, leaving a trail of excitement!",
        "boat" to "A small boat sailed peacefully across the calm lake!",
        "fish" to "A playful fish leaped out of the water and splashed around!",
        "doghouse" to "The doghouse was cozy and smelled like fresh hay!",
        "home" to "A warm home welcomed everyone with love and laughter!",
        "school" to "The school was buzzing with children and exciting lessons!",
        "book" to "A magical book opened, revealing hidden worlds and adventures!",
        "pencil" to "A pencil danced across the paper, drawing a magnificent picture!",
        "desk" to "A wooden desk held secrets of many stories written before!",
        "chair" to "The chair creaked gently as someone sat to read a book!",
        "lamp" to "The lamp glowed warmly, lighting up a quiet room!",
        "phone" to "The phone rang and brought news from afar!",
        "computer" to "The computer whirred and displayed a world of knowledge!",
        "key" to "A tiny key unlocked a door to a mysterious treasure!",
        "door" to "The door opened slowly, revealing a hidden garden!",
        "window" to "The window showed a beautiful sunset outside!",
        "rainbow" to "A rainbow appeared, painting the sky with vibrant colors!",
        "cloud" to "Clouds floated lazily, shaping animals and stories!",
        "snow" to "Snowflakes fell gently, covering the ground in white!",
        "ice" to "A piece of ice sparkled under the winter sun!",
        "fire" to "The campfire crackled, telling stories in the night!",
        "starfish" to "A starfish rested on the shore, waving at the sea!",
        "ocean" to "The ocean whispered secrets of the deep!",
        "shell" to "A seashell held a tiny melody from the ocean!",
        "sand" to "The sand was warm under bare feet, perfect for castles!",
        "cake" to "A delicious cake was decorated with colorful icing!",
        "cookie" to "A cookie smelled sweet and tempted everyone nearby!",
        "chocolate" to "Chocolate melted in the mouth, bringing instant joy!",
        "milk" to "A glass of milk cooled the hot summer afternoon!",
        "cheese" to "A piece of cheese was shared among friends happily!",
        "bread" to "Fresh bread filled the kitchen with a delightful aroma!",
        "egg" to "An egg hatched, revealing a tiny chick!",
        "chicken" to "A chicken clucked around the farm looking for food!",
        "cow" to "A cow grazed peacefully in the green pasture!",
        "sheep" to "Sheep wandered together, keeping each other safe!",
        "goat" to "A goat climbed the hill, fearless and curious!",
        "horse" to "A horse galloped freely across the field!",
        "donkey" to "A donkey brayed loudly, greeting everyone nearby!",
        "frog" to "A frog leaped from lily pad to lily pad!",
        "snake" to "A snake slithered quietly through the grass!",
        "lion" to "The lion roared majestically in the jungle!",
        "tiger" to "A tiger prowled silently among the trees!",
        "elephant" to "An elephant trumpeted joyfully near the river!",
        "monkey" to "A monkey swung from branch to branch playfully!",
        "bear" to "A bear hibernated, dreaming of honey and berries!",
        "fox" to "A fox sneaked silently, hunting for dinner!",
        "wolf" to "The wolf howled at the moon in the dark night!",
        "owl" to "An owl hooted softly, watching the forest below!",
        "eagle" to "An eagle soared high, seeing everything from above!",
        "penguin" to "A penguin waddled across the icy shore!",
        "seal" to "A seal clapped its fins and barked happily!",
        "dolphin" to "A dolphin jumped joyfully in the waves!",
        "shark" to "A shark swam silently, eyeing its next adventure!",
        "whale" to "A whale sang songs deep in the ocean!",
        "crab" to "A crab scuttled across the sand quickly!",
        "lobster" to "A lobster waved its claws in greeting!",
        "octopus" to "An octopus hid cleverly among the rocks!",
        "jellyfish" to "A jellyfish glowed softly in the dark waters!",
        "starry" to "The starry night twinkled mysteriously above!",
        "forest" to "A forest whispered secrets with every breeze!",
        "riverbank" to "The riverbank was alive with small creatures!",
        "meadow" to "A meadow bloomed with colorful wildflowers!",
        "hill" to "A hill stood tall, offering a beautiful view!",
        "valley" to "The valley was calm and peaceful at sunset!",
        "bridge" to "The bridge connected two lands and many stories!",
        "castle" to "A castle stood proudly on the hilltop!",
        "king" to "A king ruled with kindness and wisdom!",
        "queen" to "A queen smiled warmly at her kingdom!",
        "prince" to "A young prince played happily in the garden!",
        "princess" to "The princess loved to read fairy tales!",
        "dragon" to "A dragon slept quietly in the cave!",
        "unicorn" to "A unicorn danced across the rainbow meadow!",
        "fairy" to "A fairy sprinkled magic dust on everything!",
        "wizard" to "A wizard mixed a potion carefully!",
        "witch" to "A witch brewed a funny potion in the moonlight!",
        "robot" to "A small robot learned to help humans happily!",
        "alien" to "An alien landed softly and explored the garden!",
        "spaceship" to "A spaceship zoomed across the starry sky!",
        "planet" to "A planet shone brightly in the galaxy!",
        "rocket" to "A rocket blasted off with a loud roar!",
        "starship" to "A starship glided through the endless universe!",
        "meteor" to "A meteor streaked across the night sky!",
        "comet" to "A comet left a glittering trail behind!"
    )

    // Map letters to drawable resources
    private val letterToDrawable = mapOf(
        'a' to R.drawable.sign_a,
        'b' to R.drawable.sign_b,
        'c' to R.drawable.sign_c,
        'd' to R.drawable.sign_d,
        'e' to R.drawable.sign_e,
        'f' to R.drawable.sign_f,
        'g' to R.drawable.sign_g,
        'h' to R.drawable.sign_h,
        'i' to R.drawable.sign_i,
        'j' to R.drawable.sign_j,
        'k' to R.drawable.sign_k,
        'l' to R.drawable.sign_l,
        'm' to R.drawable.sign_m,
        'n' to R.drawable.sign_n,
        'o' to R.drawable.sign_o,
        'p' to R.drawable.sign_p,
        'q' to R.drawable.sign_q,
        'r' to R.drawable.sign_r,
        's' to R.drawable.sign_s,
        't' to R.drawable.sign_t,
        'u' to R.drawable.sign_u,
        'v' to R.drawable.sign_v,
        'w' to R.drawable.sign_w,
        'x' to R.drawable.sign_x,
        'y' to R.drawable.sign_y,
        'z' to R.drawable.sign_z,
        ' ' to R.drawable.blank
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign)

        val gridLayoutLetters = findViewById<GridLayout>(R.id.gridLayoutLetters)
        val btnDoneSign = findViewById<Button>(R.id.btnDoneSign)
        val btnBackStory = findViewById<Button>(R.id.btnBackStory) // Back button
        val signImageView= findViewById<ImageView>(R.id.signImageView)

        // Letter click listener
        for (i in 0 until gridLayoutLetters.childCount) {
            val child = gridLayoutLetters.getChildAt(i)
            if (child is ImageView) {
                child.setOnClickListener {
                    val letterId = resources.getResourceEntryName(child.id)
                    val letter = letterId.last().toString()
                    selectedWord.append(letter)
                    Toast.makeText(this, "Added: ${letter.uppercase()}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Done button
        btnDoneSign.setOnClickListener {
            val word = selectedWord.toString().lowercase()
            // Get story if exists, else create generic story
            val story = stories[word] ?: "Once upon a time, a '$word' went on an amazing adventure! " +
            "Along the way, it met friends, discovered new places, and learned something incredible about the world."

            selectedWord.clear()
            storyLetters = story.lowercase().toList()
            currentIndex = 0
            playStorySigns(signImageView)
        }


        // Back button
        btnBackStory.setOnClickListener {
            val intent = Intent(this, storytellingact::class.java) // Replace with your Storytelling Activity
            startActivity(intent)
            finish()
        }
    }

    private fun playStorySigns(signImageView: ImageView) {
        if (currentIndex < storyLetters.size) {
            val letter = storyLetters[currentIndex]
            val drawableId = letterToDrawable[letter] ?: R.drawable.blank
            signImageView.setImageResource(drawableId)
            currentIndex++
            handler.postDelayed({ playStorySigns(signImageView) }, 500) // 500ms per letter
        }
    }
}
