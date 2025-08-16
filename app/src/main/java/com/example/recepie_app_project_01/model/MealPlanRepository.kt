package com.example.recepie_app_project_01.model

import android.util.Log
import coil.compose.AsyncImagePainter
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.toObject

class MealPlanRepository {
    private val db=FirebaseFirestore.getInstance()
    private val auth= FirebaseAuth.getInstance()

    fun addMeal(meal:Meal,onSuccess: ()->Unit,onFailure: (Exception) -> Unit){
        val userId = auth.currentUser?.uid
        if (userId == null) {
            Log.e("MealRepository", "User not logged in")
            return
        }
        db.collection("users").document(userId)
            .collection("mealPlans")
            .add(meal.copy(userId=userId))
            .addOnSuccessListener{ onSuccess()}
            .addOnFailureListener{onFailure(it)}
    }
    fun getMeals(onResult:(List<Meal>)-> Unit){
        val userId = auth.currentUser?.uid
        if (userId == null) {
            Log.e("MealRepository", "User not logged in")
            return
        }
        db.collection("users").document(userId)
            .collection("mealPlans")
            .get()
            .addOnSuccessListener {
                snapshot ->
                val meals=snapshot.toObjects((Meal::class.java))
                onResult(meals)
            }
    }

    fun saveGeneratedMealPlan(plan:MealPlanResponse,onSuccess: () -> Unit,onFailure: (Exception) -> Unit){
        val userId = auth.currentUser?.uid
        if (userId == null) {
            Log.e("MealRepository", "User not logged in")
            return
        }
        db.collection("users").document(userId)
            .collection("generatedMealPlan").document("latestPlan")
            .set(plan)
            .addOnSuccessListener{onSuccess()}
            .addOnFailureListener{onFailure(it)}
    }

    fun loadGeneratedMealPlan(onResult: (MealPlanResponse?) -> Unit){
        val userId = auth.currentUser?.uid
        if (userId == null) {
            Log.e("MealRepository", "User not logged in")
            return
        }
        db.collection("users").document(userId)
            .collection("generatedMealPlan").document("latestPlan")
            .get()
            .addOnSuccessListener { snapshot ->
                val plan=snapshot.toObject(MealPlanResponse::class.java)
                onResult(plan)
            }
    }


    private fun userMealPlanRef()=
        db.collection(("meal_plans")).document(auth.currentUser?.uid?:"").collection(("plans"))

    fun updateMeal(meal: Meal, onSuccess: () -> Unit, onFailure: (Exception) -> Unit) {
        val userId = auth.currentUser?.uid ?: run {
            Log.e("MealRepository", "User not logged in")
            return
        }
        if (meal.id.isEmpty()) {
            Log.e("MealRepository", "Meal id is empty, cannot update")
            return
        }
        db.collection("users").document(userId)
            .collection("mealPlans")
            .document(meal.id)
            .set(meal)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }
    fun addMeal(item: MealPlanItem, onSuccess: () -> Unit, onFailure: (Exception) -> Unit) {
        val userId = auth.currentUser?.uid
        if (userId == null) {
            Log.e("MealRepository", "User not logged in")
            return
        }

        db.collection("users").document(userId)
            .collection("customMealPlans")  // Or use another collection name if preferred
            .add(item.copy(userId = userId))
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }
    fun deleteMeal(mealId: String, onSuccess: () -> Unit, onFailure: (Exception) -> Unit) {
        val userId = auth.currentUser?.uid ?: run {
            Log.e("MealRepository", "User not logged in")
            return
        }
        db.collection("users").document(userId)
            .collection("mealPlans")
            .document(mealId)
            .delete()
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }
}


