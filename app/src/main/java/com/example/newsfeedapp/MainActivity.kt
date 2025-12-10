package com.example.newsfeedapp

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.newsfeedapp.model.Post
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

// Menghilangkan peringatan eksperimental untuk TopAppBar/Scaffold
@OptIn(ExperimentalMaterial3Api::class)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Ganti dengan nama tema Anda, jika berbeda
            MaterialTheme { // Menggunakan MaterialTheme dasar
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    PostScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostScreen() {
    val context = LocalContext.current
    // State untuk menampung data
    var posts by remember { mutableStateOf<List<Post>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    // Pemanggilan API (Executed only once)
    LaunchedEffect(Unit) {
        RetrofitClient.instance.getPosts().enqueue(object : Callback<List<Post>> {
            override fun onResponse(call: Call<List<Post>>, response: Response<List<Post>>) {
                isLoading = false
                if (response.isSuccessful) {
                    // Kriteria: Respon server sukses
                    posts = response.body() ?: emptyList()
                    Toast.makeText(context, "Data berhasil dimuat.", Toast.LENGTH_SHORT).show()
                } else {
                    // Kriteria: Penanganan respons server gagal
                    Toast.makeText(context, "Gagal mendapatkan data: ${response.code()}", Toast.LENGTH_LONG).show()
                }
            }

            override fun onFailure(call: Call<List<Post>>, t: Throwable) {
                isLoading = false
                // Kriteria: Error Handling & Stabilitas (Fail-safe saat internet mati)
                Log.e("API_CALL", "Gagal Koneksi: ${t.message}")
                // Kriteria: Menampilkan pesan kegagalan (Toast/Snackbar)
                Toast.makeText(
                    context,
                    "Kesalahan Jaringan. Cek koneksi internet Anda.",
                    Toast.LENGTH_LONG
                ).show()
            }
        })
    }

    Scaffold(topBar = { TopAppBar(title = { Text("News Feed") }) }) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues).fillMaxSize()) {
            if (isLoading) {
                // Tampilkan loading indicator
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            } else {
                // Kriteria: LazyColumn (Scrolable List) pengganti RecyclerView
                LazyColumn(contentPadding = PaddingValues(8.dp)) {
                    items(posts) { post ->
                        PostItem(post = post)
                    }
                }
            }
        }
    }
}

// Komposabel untuk Item List
@Composable
fun PostItem(post: Post) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Kriteria: Tampilkan Judul
            Text(
                text = post.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            // Kriteria: Tampilkan Body
            Text(
                text = post.body,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}