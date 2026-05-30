package com.leeevai.dhda

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class TodoLogicTest {
    @Test
    fun add_ignoresBlankTitles() {
        val store = TodoListStore()

        val added = store.add("   ")

        assertEquals(null, added)
        assertTrue(store.items().isEmpty())
    }

    @Test
    fun add_trimsTitleAndAssignsIds() {
        val store = TodoListStore()

        val first = store.add("  First task  ")
        val second = store.add("Second task")

        assertNotNull(first)
        assertNotNull(second)
        assertEquals(1, first.id)
        assertEquals("First task", first.title)
        assertEquals(2, second.id)
    }

    @Test
    fun toggle_updatesCompletion() {
        val store = TodoListStore()
        val item = store.add("Task")!!

        val toggled = store.toggle(item.id)

        assertTrue(toggled)
        assertTrue(store.items().single().completed)
    }

    @Test
    fun remove_deletesExistingItemOnly() {
        val store = TodoListStore()
        val keep = store.add("Keep")!!
        val remove = store.add("Remove")!!

        val removed = store.remove(remove.id)
        val removedMissing = store.remove(999)

        assertTrue(removed)
        assertFalse(removedMissing)
        assertEquals(listOf(keep), store.items())
    }
}
