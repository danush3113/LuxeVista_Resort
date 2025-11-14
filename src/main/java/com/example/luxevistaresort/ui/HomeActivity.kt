package com.example.luxevistaresort.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.example.luxevistaresort.R
import com.example.luxevistaresort.data.DatabaseSeeder
import com.example.luxevistaresort.ui.info.InfoFragment
import com.example.luxevistaresort.ui.profile.ProfileFragment
import com.example.luxevistaresort.ui.rooms.RoomsFragment
import com.example.luxevistaresort.ui.services.ServicesFragment

class HomeActivity : AppCompatActivity() {

    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        DatabaseSeeder.seedRooms(this)
        DatabaseSeeder.seedServices(this)

        bottomNav = findViewById(R.id.bottom_nav)
        loadFragment(RoomsFragment()) // Default

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_rooms -> loadFragment(RoomsFragment())
                R.id.nav_services -> loadFragment(ServicesFragment())
                R.id.nav_profile -> loadFragment(ProfileFragment())
                R.id.nav_info -> loadFragment(InfoFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
