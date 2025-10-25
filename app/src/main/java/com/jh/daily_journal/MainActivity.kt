package com.jh.daily_journal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.jh.daily_journal.ui.MainViewModel
import com.jh.daily_journal.ui.navigation.NavGraph
import com.jh.daily_journal.ui.theme.DailyJournalTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            DailyJournalTheme {
                val viewModel: MainViewModel = viewModel()
                NavGraph(viewModel = viewModel)
            }
        }
    }
}