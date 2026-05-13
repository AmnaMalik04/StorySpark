package com.example.signup

import android.content.Intent
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class textaudioactivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_text_audio) // your XML file

        // Find views using val
        val etInputWord= findViewById<EditText>(R.id.etInputWord)
        val btnGenerateStory= findViewById<Button>(R.id.btnGenerateStory)
        val tvGeneratedStory= findViewById<TextView>(R.id.tvGeneratedStory)
        val btnBack= findViewById<Button>(R.id.btnBackStory) // Back button if added

        // Initialize TTS
        tts = TextToSpeech(this, this)

        // Generate story on button click
        btnGenerateStory.setOnClickListener {
            val word = etInputWord.text.toString().trim()
            if (word.isNotEmpty()) {
                val story = generateStory(word)
                tvGeneratedStory.text = story   // Show story
                speakText(story)                // Speak story
            } else {
                Toast.makeText(this, "Please enter a word!", Toast.LENGTH_SHORT).show()
            }
        }

        // Back button listener (optional)
        btnBack?.setOnClickListener {
            val intent = Intent(this, storytellingact::class.java) // Replace with your storytelling activity
            startActivity(intent)
            finish()
        }
    }

    // Function to get story based on input word
    private fun generateStory(word: String): String {
        val stories = mapOf(
            // Animals
            "cat" to "The cat climbed the roof with grace, its eyes sparkling under the moonlight. From up there, it saw the quiet streets below, the shimmering stars above, and felt a sense of adventure calling it to explore the world beyond its cozy home.",
            "dog" to "A happy dog wagged its tail furiously as it ran across the golden field, chasing butterflies and rolling in the soft grass. Its joyful bark echoed through the valley, bringing smiles to everyone who heard it.",
            "lion" to "The lion roared powerfully, shaking the nearby trees, and declared itself the king of the jungle. Its golden mane shone in the sunlight as it led the pride with courage, protecting its territory from intruders.",
            "tiger" to "A stealthy tiger prowled the dense forest, its striped coat blending perfectly with the shadows. Every step was calculated as it moved silently, eyes sharp, hunting with patience and precision.",
            "elephant" to "The elephant trumpeted loudly, splashing water from the river onto its massive back. It wandered through the lush jungle, enjoying the cool breeze, and gently nudged its playful calf to teach it the ways of the herd.",

            // Fruits
            "apple" to "Once upon a time, a bright red apple fell from a tree and rolled down the hill, discovering a magical meadow. Along the way, it met curious insects and birds, who shared stories of distant lands and hidden treasures.",
            "banana" to "A banana slipped out of the basket and embarked on a grand journey through the kitchen, encountering curious mice and mischievous kittens. It imagined becoming a hero of its own fruity adventure.",
            "orange" to "An orange rolled gently down the hill, bouncing past colorful flowers and sparkling streams. Along its journey, it made friends with a group of playful squirrels and even helped a lost butterfly find its way home.",

            // Objects
            "ball" to "A little ball rolled down the hill, picking up speed and bouncing joyfully. It met a friendly puppy who chased it tirelessly, and together they discovered a secret meadow filled with daisies and sunshine.",
            "book" to "A magical book opened itself, its pages fluttering like wings. As it revealed tales of faraway kingdoms, dragons, and brave heroes, anyone who read it felt as if they were stepping inside the story itself.",
            "car" to "A shiny red car raced through winding streets, the wind blowing through its imaginary hair. Its tires left trails of excitement as it passed parks, rivers, and busy marketplaces, dreaming of adventures on open highways.",

            // Nature / Weather
            "sun" to "The sun rose slowly above the horizon, painting the sky in shades of gold and pink. Birds sang their morning songs as the warmth touched every leaf, and the world seemed to awaken with hope and promise.",
            "moon" to "The moon peeked softly through scattered clouds, casting a silver glow on the quiet town below. Its gentle light reflected in windows and streams, guiding night travelers and dreamers alike.",
            "star" to "A tiny star twinkled in the vast night sky, winking at distant planets and whispering stories of ancient galaxies. Each flicker seemed to tell a secret, inviting imagination to soar.",
            "rain" to "Raindrops danced rhythmically on rooftops and leaves, creating a soothing melody. Children splashed in puddles, umbrellas twirled, and the fresh scent of wet earth filled the air, bringing life to the garden.",
            "snow" to "Snowflakes drifted silently from the sky, each one unique, covering the town in a sparkling blanket of white. People built snowmen, footprints traced winding paths, and the world felt serene and magical.",

            // Fantasy / Adventure
            "dragon" to "A mighty dragon soared high above the mountains, wings slicing through the clouds. Its fiery breath lit up the valleys below, and villagers told tales of its courage and wisdom, earning respect and awe from all.",
            "wizard" to "The wise wizard raised his staff, and in an instant, flowers bloomed in the desert, rivers flowed where none existed, and stars shimmered brighter. His knowledge of ancient spells brought magic to every corner of the kingdom.",
            "castle" to "A grand castle stood atop a hill, its towers reaching for the clouds. Behind its massive walls were hidden chambers, secret passages, and treasures of untold value, waiting for brave souls to explore.",

            // Emotions / People
            "happy" to "A happy child laughed as sunlight bathed the garden, chasing butterflies and playing hide-and-seek among the flowers. The joy radiated, touching everyone nearby and filling the air with warmth.",
            "sad" to "A sad little bird perched quietly on a bare branch, feathers ruffled by the wind. It gazed at the gray sky, hoping for sunshine and comfort, and dreamed of brighter days filled with songs and laughter.",
            "friend" to "A loyal friend stood beside another, offering support and laughter through storms and sunny days alike. Together, they shared secrets, adventures, and memories that would last a lifetime.",

            // Miscellaneous
            "river" to "A sparkling river flowed gently through the forest, singing soft melodies as it passed rocks and fallen leaves. Deer drank from its banks, fish leaped joyfully, and the water carried stories of distant mountains.",
            "mountain" to "A tall mountain towered into the clouds, its peaks kissed by sunlight and snow. Climbers challenged its slopes, adventurers explored hidden caves, and the winds carried echoes of ages past.",
            "tree" to "A giant tree stood proudly in the meadow, its branches stretching wide to shelter animals beneath. Birds nested in its leaves, squirrels scurried along its limbs, and children often played at its roots, imagining magical worlds."
        )
        return stories[word.lowercase()] ?: "Imagine a $word in a magical world, doing something extraordinary. What story would you tell about it?"

    }


    // Function to speak text using TTS
    private fun speakText(text: String) {
        if (::tts.isInitialized) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }

    // TTS initialization callback
    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts.language = Locale.US
        } else {
            Toast.makeText(this, "Text-to-Speech not available", Toast.LENGTH_SHORT).show()
        }
    }

    // Shutdown TTS on destroy
    override fun onDestroy() {
        if (::tts.isInitialized) {
            tts.stop()
            tts.shutdown()
        }
        super.onDestroy()
    }
}
