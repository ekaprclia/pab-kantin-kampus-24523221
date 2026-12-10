package id.uii.pab.kantinkampus.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.uii.pab.kantinkampus.data.MenuRepository
import id.uii.pab.kantinkampus.model.Menu
import kotlinx.coroutines.launch

class MenuViewModel(
    private val repository: MenuRepository = MenuRepository()
) : ViewModel() {

    var isLoading by mutableStateOf(false)
        private set

    var menus by mutableStateOf<List<Menu>>(emptyList())
        private set

    fun loadMenus() {
        isLoading = true
        viewModelScope.launch {
            menus = repository.getMenus()
            isLoading = false
        }
    }

    fun getMenuById(id: Int): Menu? {
        return menus.firstOrNull { it.id == id }
    }
}
