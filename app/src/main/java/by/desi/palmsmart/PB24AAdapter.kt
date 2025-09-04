package by.desi.palmsmart

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class PB24AAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> InputPB24AFragment()
            1 -> DataPB24AFragment()
            2 -> DataLulusanPB24AFragment()
            else -> InputPB24AFragment()
        }
    }
}
