package com.example.data

import com.example.R
import java.util.Calendar
import java.util.TimeZone

object KeepsakeContent {

    val INDIA_TIME_ZONE: TimeZone = TimeZone.getTimeZone("Asia/Kolkata")

    fun nextNewYearEpochMillis(nowMillis: Long = System.currentTimeMillis()): Long {
        val cal = Calendar.getInstance(INDIA_TIME_ZONE).apply {
            timeInMillis = nowMillis
            val currentYear = get(Calendar.YEAR)
            clear()
            timeZone = INDIA_TIME_ZONE
            set(currentYear + 1, Calendar.JANUARY, 1, 0, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return cal.timeInMillis
    }

    fun nextNewYearNumber(nowMillis: Long = System.currentTimeMillis()): Int {
        val cal = Calendar.getInstance(INDIA_TIME_ZONE).apply { timeInMillis = nowMillis }
        return cal.get(Calendar.YEAR) + 1
    }

    fun defaultTimers(nowMillis: Long = System.currentTimeMillis()): List<CountdownTimerItem> {
        val nextYear = nextNewYearNumber(nowMillis)
        val calCozy = Calendar.getInstance(INDIA_TIME_ZONE).apply {
            timeInMillis = nowMillis
            add(Calendar.DAY_OF_YEAR, 45)
            set(Calendar.HOUR_OF_DAY, 20)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return listOf(
            CountdownTimerItem(
                id = "builtin_stargazing",
                title = "$nextYear Memory Check-In",
                note = "A reminder to pause, look at the stars, and appreciate how far we've come.",
                targetEpochMillis = calCozy.timeInMillis,
                mood = TimerMood.STARLIGHT,
                isBuiltIn = true,
            ),
        )
    }

    val greetingCards: List<GreetingCardItem> = listOf(
        GreetingCardItem(
            id = "card_thick_and_thin",
            title = "Through Thick & Thin",
            subtitle = "My safest corner in the whole world",
            salutation = "Dearest Pilya,",
            body = "Thank you for being my best friend through thick and thin. On the loud, happy days you laugh the brightest with me, and on the quiet, heavy days you make everything feel lighter just by being there. I don't think you even realize how deeply grateful I am for every single moment we've shared.",
            signOff = "Forever grateful for you",
            badgeTag = "CARD I",
            accentKind = TimerMood.GOLD,
            imageRes = R.drawable.img_card_lanterns_1798730559058,
        ),
        GreetingCardItem(
            id = "card_absolute_world",
            title = "My Absolute World",
            subtitle = "Read whenever you forget how loved you are",
            salutation = "Hey Pilya,",
            body = "I just want to remind you that you mean the absolute world to me. You turn ordinary afternoons into favorite memories and simple conversations into highlights of my week. Never doubt for a single second how important, irreplaceable, and cherished you are in my life.",
            signOff = "You mean everything",
            badgeTag = "CARD II",
            accentKind = TimerMood.ROSE,
            imageRes = R.drawable.img_hero_pilya_1798730556069,
        ),
        GreetingCardItem(
            id = "card_best_thing",
            title = "Best Thing of This Year",
            subtitle = "My favorite chapter by far",
            salutation = "Sweet Pilya,",
            body = "Thank you for coming into my life this year. Out of every surprise, twist, and memory this year brought, meeting and knowing you has easily been the very best thing that happened to me. Starting the new year with you as my best friend is the greatest gift I could ever ask for.",
            signOff = "My favorite plot twist",
            badgeTag = "CARD III",
            accentKind = TimerMood.AMBER,
            imageRes = R.drawable.img_card_fireworks_1798730557198,
        ),
        GreetingCardItem(
            id = "card_little_huge_heart",
            title = "Tiny Height, Huge Heart",
            subtitle = "A very scientific love note for Pilya",
            salutation = "My favorite tiny legend, Pilya,",
            body = "Okay, let's be honest for a second — you might be short in height, but your heart is honestly huge enough to light up an entire galaxy. You bring so much warmth, giggles, and pure joy into my life. I wouldn't trade my favorite pocket-sized bestie for anyone in the universe!",
            signOff = "Short in height, infinite in heart",
            badgeTag = "CARD IV",
            accentKind = TimerMood.STARLIGHT,
            imageRes = R.drawable.img_card_starlight_1798730559946,
        ),
        GreetingCardItem(
            id = "card_always_stay",
            title = "No Matter What Happens",
            subtitle = "My promise for every storm & sunshine",
            salutation = "Dear Pilya,",
            body = "Always stay with me in any situation, no matter what it is. Whether life gets messy, confusing, overwhelming, or wonderfully wild, I want us to walk through every single chapter side by side. You never have to carry anything alone — my hand is always here for you.",
            signOff = "Right here beside you",
            badgeTag = "CARD V",
            accentKind = TimerMood.GOLD,
            imageRes = null,
        ),
        GreetingCardItem(
            id = "card_forever_support",
            title = "Forever & Always",
            subtitle = "Cheering loudest in your corner",
            salutation = "To my dearest Pilya,",
            body = "I will always love you forever and I will always support you in every dream you chase. When you win, I'll be clapping the loudest; when you stumble, I'll be the first to lift you back up and remind you how brilliant you are. Here's to this year, the next year, and all the years after.",
            signOff = "Always yours to count on",
            badgeTag = "CARD VI",
            accentKind = TimerMood.ROSE,
            imageRes = null,
        ),
    )

    val joyNotes: List<JoyNote> = listOf(
        JoyNote("j1", "Why You're Magic", "You have this rare gift of turning a completely normal day into something I smile about all night."),
        JoyNote("j2", "Official Fact", "Scientists tried to measure Pilya's heart compared to her height and the meter broke immediately."),
        JoyNote("j3", "My Favorite Gift", "Thank you for walking into my life this year — you really are the best thing that happened to me."),
        JoyNote("j4", "Always Here", "No matter what situation shows up next year, you will always have me on your side."),
        JoyNote("j5", "Pure Joy", "Your laugh is honestly the fastest cure for any bad mood I have ever had."),
        JoyNote("j6", "My Promise", "I will always love you forever and support every single dream in that giant heart of yours."),
        JoyNote("j7", "Bestie Truth", "Through thick and thin, highs and lows, there is nobody I'd rather call my best friend than you, Pilya."),
        JoyNote("j8", "Gentle Reminder", "Drink some water, take a deep breath, and remember that you mean the absolute world to me."),
        JoyNote("j9", "Tiny Superpower", "Short enough to need the top shelf, strong enough to carry everyone's smiles effortlessly."),
        JoyNote("j10", "Midnight Wish", "Every firework this New Year is basically a tiny celebration that I get to have Pilya in my life."),
    )

    val promises: List<PromiseItem> = listOf(
        PromiseItem(
            id = "p1",
            title = "Stay by your side in every situation",
            description = "Good days, confusing days, or midnight overthinking — no matter what it is, I'm not going anywhere.",
            tag = "PROMISE 01",
            isKeptPinned = true,
        ),
        PromiseItem(
            id = "p2",
            title = "Support every dream you chase",
            description = "I'll be in the front row cheering for every small step and every huge victory ahead of you.",
            tag = "PROMISE 02",
        ),
        PromiseItem(
            id = "p3",
            title = "Love you forever, endlessly",
            description = "Seasons change and calendars flip, but how much you mean to me only grows stronger.",
            tag = "PROMISE 03",
        ),
        PromiseItem(
            id = "p4",
            title = "Celebrate every laugh through thick & thin",
            description = "More inside jokes, silly photos, spontaneous snacks, and memories that make us smile forever.",
            tag = "PROMISE 04",
        ),
        PromiseItem(
            id = "p5",
            title = "Remind you how huge your heart is",
            description = "Even if I tease you about being short, I'll never stop admiring the kindness and joy inside you.",
            tag = "PROMISE 05",
        ),
    )

    val defaultWishes: List<WishItem> = listOf(
        WishItem(id = "w1", text = "Make ten brand-new unforgettable memories together"),
        WishItem(id = "w2", text = "Stay together through every high and low of the new year"),
        WishItem(id = "w3", text = "Celebrate every single win Pilya achieves with treats"),
    )

    val fullLetterParagraphs: List<String> = listOf(
        "Happy New Year, my dearest Pilya!",
        "As this year wraps up and a brand new one begins, I wanted to give you something more special than just a midnight text — a little corner made only for you, so you can always come back and remember how deeply you are loved.",
        "Thank you for coming into my life this year. Truly, you are the best thing that happened to me. Thank you for being my best friend through thick and thin — for listening when my heart was heavy, laughing until we couldn't breathe, and bringing so much warmth and joy into my ordinary days.",
        "I know I love teasing you about being short in height, but the truth is your heart is bigger than anyone's I know. You make everyone around you feel seen, lucky, and happier just by being yourself. You mean the absolute world to me.",
        "So here is my New Year promise to you: please always stay with me in any situation, no matter what it is. I will always love you forever, and I will always support you through every dream, every challenge, and every new chapter waiting ahead.",
        "Here's to us, to our unbreakable bond, and to a bright, magical new year ahead of you, Pilya.",
    )
}
