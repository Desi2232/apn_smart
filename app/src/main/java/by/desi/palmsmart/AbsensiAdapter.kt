package by.desi.palmsmart

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class AbsensiAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> AbsenPemanenFragment()
            1 -> DataAbsensiFragment()
            2 -> DaftarPemanenFragment()
            else -> AbsenPemanenFragment()
        }
    }
}
