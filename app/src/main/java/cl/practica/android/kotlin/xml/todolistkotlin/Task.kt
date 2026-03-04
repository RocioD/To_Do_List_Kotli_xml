package cl.practica.android.kotlin.xml.todolistkotlin

data class Task(val name: String){

    companion object {
        internal val tasks = mutableListOf<Task>()
        internal lateinit var adapter: TaskAdapter
    }


}

