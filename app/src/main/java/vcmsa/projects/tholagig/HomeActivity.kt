package vcmsa.projects.tholagig

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import vcmsa.projects.tholagig.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set welcome text (can dynamically use Firebase user)
        binding.welcomeText.text = "Welcome, User!"

        // Setup RecyclerView
        binding.recentRecycler.layoutManager = LinearLayoutManager(this)
        binding.recentRecycler.adapter = RecentAdapter(getSampleUpdates())

        // Bottom navigation setup
        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> true
                R.id.nav_jobs -> {
                    // Navigate to jobs screen
                    true
                }
                R.id.nav_profile -> {
                    // Navigate to profile screen
                    true
                }
                else -> false
            }
        }
    }

    private fun getSampleUpdates(): List<String> {
        return listOf(
            "Job posted: Android Developer",
            "Application status updated",
            "New message from employer"
        )
    }
}
