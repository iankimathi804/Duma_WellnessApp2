package com.example.duma_wellnessapp2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

//    variable to store the interstitial ads and we set it to be null
    private var mInterstitialAd: InterstitialAd? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        MobileAds.initialize(this)
        val adview = findViewById<AdView>(R.id.adview)
        val adRequest = AdRequest.Builder().build()
        adview.loadAd(adRequest)
        loadInterstitialAd()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

//        Adding functionality to the healthy recipes button
        val healthy_recipes = findViewById<Button>(R.id.recipes)
        healthy_recipes.setOnClickListener {
            val intent = Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(intent)
        }


        val nutrition_advice = findViewById<Button>(R.id.advice)
        nutrition_advice.setOnClickListener {
            val intent = Intent(applicationContext, NutritionAdvice:: class.java)
            startActivity(intent)

            showInterstitialAd()
        }

        val meditation = findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val intent = Intent(applicationContext, Meditation::class.java)
            startActivity(intent)
        }

        val Hydration_alert = findViewById<Button>(R.id.alert)
        Hydration_alert.setOnClickListener {
            val intent = Intent(applicationContext,HydrationAlert::class.java)
            startActivity(intent)
        }

        val Start_exercise = findViewById<Button>(R.id.exercise)
        Start_exercise.setOnClickListener {
            val intent = Intent(applicationContext, StartExercise::class.java)
            startActivity(intent)
        }
        val Daily_Motivation =  findViewById<Button>(R.id.motivation)
        Daily_Motivation.setOnClickListener {
            val intent = Intent(applicationContext,DailyMotivation::class.java)
            startActivity(intent)
        }

        val Weekly_Goals = findViewById<Button>(R.id.goals)
        Weekly_Goals.setOnClickListener {
            val intent = Intent(applicationContext,WeeklyGoals::class.java)
            startActivity(intent)
        }

        val Check_Progress = findViewById<Button>(R.id.progress)
        Check_Progress.setOnClickListener {
            val intent = Intent(applicationContext,CheckProgress::class.java)
            startActivity(intent)
        }
    }

//    function to load interstitial ads from Google
fun loadInterstitialAd() {
    val adRequest = AdRequest.Builder().build()
    InterstitialAd.load(
        this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object: InterstitialAdLoadCallback() {
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd =ad
            }

            override fun onAdFailedToLoad(error: LoadAdError) {
                mInterstitialAd = null
            }
        }
    )
}

//    function checks if the ads is loaded and ensures the ad does not load again
fun showInterstitialAd() {
    if(mInterstitialAd !=null) {
        mInterstitialAd?.show(this)
    }
}
}