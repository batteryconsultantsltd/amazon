package com.Sushefa7.Nugpiz.presentation.app

import androidx.lifecycle.ViewModel
import com.Sushefa7.Nugpiz.core.navigation.Screen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AppViewModel : ViewModel() {

    private val _screen = MutableStateFlow<Screen>(Screen.Splash)
    val screen: StateFlow<Screen> = _screen.asStateFlow()

    private val backStack = ArrayDeque<Screen>()
    private var attemptCounter = 0

    fun navigate(target: Screen) {
        val current = _screen.value
        if (current !is Screen.Splash) backStack.addLast(current)
        _screen.value = target
    }

    fun replaceWith(target: Screen) {
        _screen.value = target
    }

    fun openMenu() {
        backStack.clear()
        _screen.value = Screen.Menu
    }

    fun openStage(stageIndex: Int) {
        attemptCounter += 1
        backStack.removeAll { it is Screen.Game || it is Screen.GameOver }
        val target = Screen.Game(stageIndex, attemptCounter)
        if (_screen.value is Screen.GameOver || _screen.value is Screen.Game) {
            if (backStack.isEmpty()) backStack.addLast(Screen.Menu)
            _screen.value = target
        } else {
            navigate(target)
        }
    }

    fun finishStage(target: Screen.GameOver) {
        backStack.removeAll { it is Screen.Game }
        if (backStack.isEmpty()) backStack.addLast(Screen.Menu)
        _screen.value = target
    }

    fun back(): Boolean {
        val previous = backStack.removeLastOrNull() ?: return false
        _screen.value = previous
        return true
    }
}
