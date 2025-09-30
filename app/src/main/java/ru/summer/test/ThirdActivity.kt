package ru.summer.test

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import ru.summer.test.databinding.ActivityThirdBinding

class ThirdActivity : AppCompatActivity() {

    companion object {
        const val TOTAL_COUNT = "total_count"
    }

    private lateinit var binding: ActivityThirdBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityThirdBinding.inflate(layoutInflater)
        setContentView(binding.root)

        applyVisibilityForUser(intent.getIntExtra(TOTAL_COUNT, 0))
    }

    private fun applyVisibilityForUser(level: Int) {
        // level 1 -> show all
        // level 2 -> hide two images
        // level 3 -> hide all
        when (level) {
            2 -> {
                binding.img3.visibility = View.GONE
                binding.img4.visibility = View.GONE
                binding.tv3.visibility = View.GONE
                binding.tv4.visibility = View.GONE
            }
            3 -> {
                listOf(
                    binding.img1, binding.img2, binding.img3, binding.img4,
                    binding.tv1, binding.tv2, binding.tv3, binding.tv4
                ).forEach { it.visibility = View.GONE }
            }
        }
    }
}