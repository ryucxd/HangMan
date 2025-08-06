/*
* the only ever highscore is
* plorfftisimus (tim)
* 215/220 words remaining
* */
class HangMan() {
    private var secretWord: String = ""
    private var status: Status = Status.Idle
    private lateinit var player: Player

    fun start() {
        status = Status.Running
        getName()
        println()
        println("Welcome to Corey's Kotlin hangman!")
        println("The goal is to guess all ${player.totalWords} words without dying!")
        println()
        println("Okay then ${player.name}, if you make 6 mistakes in a row your life is forfeit. Good luck!")
        while (status == Status.Running) {
            println()
            println("${player.wordList.count()}/${player.totalWords} words remaining")
            guessWord()

        }


    }

    private fun guessWord() {
        status = Status.Guessing
        //pick a random word
        val word = player.wordList.random().uppercase()
        val wordAsList: List<Char> = word.toList()
        val guessList = List(wordAsList.size) { "_" }.toMutableList()
        val totalGuesses: MutableList<String> = mutableListOf()
        player.mistakes = 0

        while (status == Status.Guessing) {
            print("Remaining letters: $guessList")
            printStage(player.mistakes)
            println("Guesses so far: $totalGuesses")
            println()
//            println(word)

            //run the guess here
            run makeGuess@{
                val result = readlnOrNull()
                var move = try {
                    require(value = result != null)
                    //make sure the length is 1
                    require(value = result.length == 1)
                    require(value = result.toIntOrNull() == null)
                    result.uppercase().single()
                } catch (e: Throwable) {
                    println("Please enter a SINGLE letter ...")
                    return@makeGuess
                }
                //attempt to place the word
                if (move.toString() in totalGuesses ) {
                    //check if this already exists in the guess list
                    println("You have already guessed this!")
                    return@makeGuess
                }
                //place this guess
                totalGuesses.add(move.toString())
                //check if this is a letter in the word
                if (wordAsList.contains(move)) {
                    for((index, letter) in wordAsList.withIndex()) {
                        //guessList[wordAsList.indexOf(move)] = move.toString()
                        if (letter == move) {
                            guessList[index] = move.toString()
                        }
                    }
                    println("$move was a good guess... ")

                    //check if this is all of the letters!
                    if (!("_" in guessList)) {
                        println("Congratulations! you've guessed $word correctly")
                        player.wordList.remove(word)
                        println("${player.wordList.count()}")
                        status = Status.Running
                    }

                } else {
                    player.mistakes++
                    println("uh oh... $move isn't in the word! ")

                    //check if the player has used up all their lives
                    if (player.mistakes == 6) {
                        status = Status.GameOver
                        player.mistakes
                        println("The word was $word")
                        println("gg no re")
                    }
                }
            }


        }
    }


    private fun placeMove(move: String) {
        println("placed $move")

    }

    private fun printStage(mistakes: Int) {
        println()
        when (mistakes) {
            0 -> {
                println("0/6 mistakes")
                println("  |-----")
                println("  |     ")
                println("  |     ")
                println("  |     ")
                println("  |     ")
                println("  |     ")
                println(" /|\\     ")
                println("/ | \\     ")
            }

            1 -> {
                println("1/6 mistakes")
                println("  |-----|")
                println("  |     ")
                println("  |     ")
                println("  |     ")
                println("  |     ")
                println("  |     ")
                println(" /|\\     ")
                println("/ | \\     ")
            }

            2 -> {
                println("2/6 mistakes")
                println("  |-----|")
                println("  |     |")
                println("  |     ")
                println("  |     ")
                println("  |     ")
                println("  |     ")
                println(" /|\\     ")
                println("/ | \\     ")
            }

            3 -> {
                println("3/6 mistakes")
                println("  |-----|")
                println("  |     |")
                println("  |     o")
                println("  |     ")
                println("  |     ")
                println("  |     ")
                println(" /|\\     ")
                println("/ | \\     ")
            }

            4 -> {
                println("4/6 mistakes")
                println("  |-----|")
                println("  |     |")
                println("  |     o")
                println("  |    /|\\")
                println("  |     ")
                println("  |     ")
                println(" /|\\     ")
                println("/ | \\     ")
            }

            5 -> {
                println("5/6 mistakes")
                println("  |-----|")
                println("  |     |")
                println("  |     o")
                println("  |    /|\\")
                println("  |     |")
                println("  |     ")
                println(" /|\\     ")
                println("/ | \\     ")
            }

            6 -> {
                println("6/6 mistakes")
                println("  |-----|")
                println("  |     |")
                println("  |     o")
                println("  |    /|\\")
                println("  |     |")
                println("  |    / \\")
                println(" /|\\     ")
                println("/ | \\     ")

                println()

                println("オメエも死んでいる！！！")
                status = Status.GameOver
            }
        }

    }

    private fun getName() {
        print("Please enter your name... ")
        var result = readlnOrNull()
        try {
            require(value = result != null)
            player = Player(name = result)
        } catch (e: Throwable) {
            println("")
        }
    }


}

data class Player(val name: String) {
    var wins: Int = 0
    var losses: Int = 0
    var mistakes = 0
    var wordList = mutableListOf(
        "APPLE", "BANANA", "ORANGE", "MONKEY", "TIGER", "GIRAFFE", "ZEBRA", "ELEPHANT", "PARROT", "DOLPHIN",
        "SCHOOL", "PENCIL", "ERASER", "TEACHER", "STUDENT", "CHALKBOARD", "RECESS", "HOMEWORK", "MARKER", "FOLDER",
        "WINDOW", "CURTAIN", "BLANKET", "PILLOW", "MATTRESS", "CHAIR", "DRAWER", "MIRROR", "CLOSET", "CARPET",
        "PLANET", "GALAXY", "ROCKET", "ASTRONAUT", "ORBIT", "COMET", "METEOR", "CRATER", "TELESCOPE", "GRAVITY",
        "COOKIE", "MUFFIN", "PIZZA", "SANDWICH", "BURGER", "SALAD", "LETTUCE", "BACON", "SAUSAGE", "CEREAL",
        "SUMMER", "WINTER", "AUTUMN", "SPRING", "THUNDER", "LIGHTNING", "RAINBOW", "STORM", "SUNSHINE", "BLIZZARD",
        "PIANO", "GUITAR", "VIOLIN", "TRUMPET", "DRUM", "SINGER", "MELODY", "CONCERT", "ALBUM", "LYRIC",
        "BRIDGE", "TUNNEL", "HIGHWAY", "AIRPORT", "STATION", "TRAFFIC", "VEHICLE", "HELMET", "SUBWAY", "FERRY",
        "BUTTON", "ZIPPER", "WALLET", "SHOELACE", "GLOVE", "JACKET", "SWEATER", "HOODIE", "JEANS", "SANDALS",
        "SHADOW", "CANDLE", "LANTERN", "MIRROR", "GHOST", "SCREAM", "WHISPER", "RIDDLE", "PUZZLE", "MYSTERY",
        "FOREST", "JUNGLE", "DESERT", "CANYON", "VALLEY", "MOUNTAIN", "RIVER", "GLACIER", "VOLCANO", "CAVE",
        "WIZARD", "DRAGON", "POTION", "SPELL", "CRYSTAL", "SWORD", "KNIGHT", "KINGDOM", "DUNGEON", "QUEST",
        "ROBOT", "LASER", "CIRCUIT", "ANDROID", "SENSOR", "DATA", "CODE", "MODULE", "SERVER", "NETWORK",
        "GARDEN", "SHOVEL", "SEEDLING", "COMPOST", "GREENHOUSE", "TRACTOR", "HARVEST", "PRUNING", "WATERING", "MULCH",
        "ISLAND", "HARBOR", "COMPASS", "ANCHOR", "SAILBOAT", "PIRATE", "TREASURE", "MAP", "REEF", "LIGHTHOUSE",
        "CAMERA", "TRIPOD", "LENS", "FILTER", "EXPOSURE", "SHUTTER", "FRAME", "SNAPSHOT", "GALLERY", "PORTRAIT",
        "PLANET", "OXYGEN", "CARBON", "CLIMATE", "BACTERIA", "FUNGUS", "VIRUS", "GENOME", "ATOM", "ELEMENT",
        "CASTLE", "TOWER", "MOAT", "CROWN", "ARMOR", "BANNER", "SCROLL", "THRONE", "SCEPTER", "HERALD",
        "MARKET", "BASKET", "RECEIPT", "COUPON", "CASHIER", "CHECKOUT", "TROLLEY", "SCANNER", "AISLE", "BARCODE",
        "RABBIT", "SQUIRREL", "RACCOON", "MOOSE", "BEAVER", "OTTER", "LYNX", "FOX", "COYOTE", "BOBCAT",
        "BUBBLE", "SPARKLE", "GLITTER", "SHIMMER", "RIPPLE", "SWIRL", "BREEZE", "BREEZE", "ECHO", "FLICKER",
        "STREAM", "PEBBLE", "MOSS", "FERN", "ACORN", "BRANCH", "TWIG", "BARK", "ROOT", "SOIL"
    )

        set(value) = TODO()
    val totalWords: Int = wordList.count()
}


sealed class Status {
    object Idle : Status()
    object Running : Status()
    object Guessing : Status()
    object GameOver : Status()
}


