package my.edu.umt.simplecousebrowser

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CourseViewModel : ViewModel() {
    private val _selected = MutableLiveData<Course?>()
    val selected: LiveData<Course?> = _selected

    fun select(course: Course) {
        _selected.value = course
    }

    fun clear() {
        _selected.value = null
    }
}
