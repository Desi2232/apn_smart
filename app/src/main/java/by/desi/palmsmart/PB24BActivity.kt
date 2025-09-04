package by.desi.palmsmart

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class PB24BActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var tabLayout: TabLayout
    private lateinit var backButton: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pb24b)

        viewPager = findViewById(R.id.view_pager)
        tabLayout = findViewById(R.id.tab_layout)
        backButton = findViewById(R.id.back_button)

        val adapter = PB24BAdapter(this)
        viewPager.adapter = adapter

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Input PB.24-B"
                1 -> "Data PB.24-B"
                else -> ""
            }
        }.attach()

        // tombol kembali
        backButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed() // cara baru (lebih aman)
            // atau bisa juga pakai finish()
        }
    }
}
