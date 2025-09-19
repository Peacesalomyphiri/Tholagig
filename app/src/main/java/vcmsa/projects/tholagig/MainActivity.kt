package vcmsa.projects.tholagig

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import android.widget.ImageView
import android.widget.TextView
import com.google.firebase.auth.FirebaseAuth

class MainActivity : AppCompatActivity() {


    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize Firebase Auth
        auth = FirebaseAuth.getInstance()

        val btnLogin = findViewById<MaterialButton>(R.id.btnLogin)
        val btnRegister = findViewById<MaterialButton>(R.id.btnRegister)

        val imgLogo = findViewById<ImageView>(R.id.imgLogo)
        val tvWelcome = findViewById<TextView>(R.id.tvWelcome)
        val tvSubtitle = findViewById<TextView>(R.id.tvSubtitle)

        // Fade-in animation for logo and text
        imgLogo.alpha = 0f
        tvWelcome.alpha = 0f
        tvSubtitle.alpha = 0f

        imgLogo.animate().alpha(1f).setDuration(1000).start()
        tvWelcome.animate().alpha(1f).setDuration(1500).start()
        tvSubtitle.animate().alpha(1f).setDuration(1800).start()

        // Button navigation
        btnLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }

        btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
