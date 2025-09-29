package vcmsa.projects.tholagig

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import vcmsa.projects.tholagig.R

class HomeActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var rvCategories: RecyclerView
    private lateinit var rvPopular: RecyclerView
    private lateinit var rvApplications: RecyclerView
    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        tvWelcome = findViewById(R.id.tvWelcome)
        rvCategories = findViewById(R.id.rvCategories)
        rvPopular = findViewById(R.id.rvPopularServices)
        rvApplications = findViewById(R.id.rvApplications)
        bottomNav = findViewById(R.id.bottomNav)

        // Get username from shared prefs or login
        val username = intent.getStringExtra("USERNAME") ?: "New User"
        tvWelcome.text = "Welcome back, $username!"

        // TODO: Setup Adapters for RecyclerViews (categories, services, applications)

        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> true
                R.id.nav_search -> {
                    // open search activity
                    true
                }
                R.id.nav_messages -> {
                    // open messages
                    true
                }
                R.id.nav_applications -> {
                    // open applications/orders
                    true
                }
                R.id.nav_new_jobs -> {
                    // open new jobs
                    true
                }
                R.id.nav_profile -> {
                    // open profile
                    true
                }
                R.id.nav_settings -> {
                    // open settings
                    true
                }
                else -> false
            }
        }
    }
}
