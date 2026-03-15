package projeto.mobile.trabalhoprogramaomobile

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val textView = TextView(this)
        textView.text = "Buscando posts da API..."
        setContentView(textView)

        buscarPosts(textView)
    }

    private fun buscarPosts(textView: TextView) {

        lifecycleScope.launch {

            try {

                val posts = RetrofitInstance.api.getPosts()

                val dbHelper = DatabaseHelper(this@MainActivity)

                for (post in posts) {
                    dbHelper.insertPost(post)
                }

                textView.text = "Posts salvos no banco SQLite!"

                Log.d("API_SUCESSO", "Posts salvos no banco SQLite")

            } catch (e: Exception) {

                textView.text = "Erro ao buscar API"

                Log.e("API_ERRO", "Erro: ${e.message}")

            }

        }
    }
}