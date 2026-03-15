package projeto.mobile.trabalhoprogramaomobile

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "posts.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL(
            "CREATE TABLE posts (id INTEGER PRIMARY KEY, title TEXT, body TEXT)"
        )

    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {

        db.execSQL("DROP TABLE IF EXISTS posts")
        onCreate(db)

    }

    fun insertPost(post: Post) {

        val db = writableDatabase

        val values = ContentValues().apply {
            put("id", post.id)
            put("title", post.title)
            put("body", post.body)
        }

        db.insertWithOnConflict(
            "posts",
            null,
            values,
            android.database.sqlite.SQLiteDatabase.CONFLICT_REPLACE
        )
        db.close()

    }
}