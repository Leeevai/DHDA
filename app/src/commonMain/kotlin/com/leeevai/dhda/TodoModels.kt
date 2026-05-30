package com.leeevai.dhda

data class TodoItem(
    val id: Long,
    val title: String,
    val completed: Boolean = false,
)

class TodoListStore(
    initialItems: List<TodoItem> = emptyList(),
    nextIdSeed: Long? = null,
) {
    private var nextId = nextIdSeed ?: ((initialItems.maxOfOrNull { it.id } ?: 0L) + 1L)
    private val items = initialItems.toMutableList()

    fun items(): List<TodoItem> = items.toList()

    fun add(title: String): TodoItem? {
        val normalizedTitle = title.trim()
        if (normalizedTitle.isEmpty()) {
            return null
        }

        val item = TodoItem(id = nextId++, title = normalizedTitle)
        items += item
        return item
    }

    fun toggle(id: Long): Boolean {
        val index = items.indexOfFirst { it.id == id }
        if (index == -1) {
            return false
        }

        val item = items[index]
        items[index] = item.copy(completed = !item.completed)
        return true
    }

    fun remove(id: Long): Boolean {
        return items.removeAll { it.id == id }
    }
}
