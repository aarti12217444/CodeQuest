package com.example.codequest

import com.google.firebase.firestore.FirebaseFirestore

class QuestionRepository {

    private val db = FirebaseFirestore.getInstance()

    fun getQuestions(callback: (List<Question>) -> Unit) {

        db.collection("questions")
            .get()
            .addOnSuccessListener { result ->

                val list = result.documents.map {
                    it.toObject(Question::class.java)!!
                }

                callback(list)
            }
    }
}