package id.uii.pab.kantinkampus.data

import id.uii.pab.kantinkampus.model.Menu
import kotlinx.coroutines.delay

class MenuRepository {

    suspend fun getMenus(): List<Menu> {
        delay(1000L)
        return dummyMenus
    }
}
