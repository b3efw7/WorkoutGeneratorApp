package com.example.workoutgenerator

enum class MuscleGroup(val key: String) {
    CHEST("chest"),
    BACK("back"),
    LEGS("legs"),
    SHOULDERS("shoulders"),
    ARMS("arms"),
    CORE("core")
}

enum class Equipment(val key: String) {
    BODYWEIGHT("bodyweight"),
    DUMBBELL("dumbbell"),
    BARBELL("barbell"),
    KETTLEBELL("kettlebell"),
    MACHINE("machine"),
    BAND("band")
}

enum class MovementPattern {
    PUSH,
    PRESS,
    PULL,
    ROW,
    SQUAT,
    LUNGE,
    HINGE,
    CURL,
    TRICEPS,
    CARRY,
    CORE_STABILITY,
    CORE_FLEXION,
    CORE_ROTATION,
    ISOLATION
}

data class Exercise(
    val id: String,
    val nameEn: String,
    val nameHu: String,
    val muscleGroup: MuscleGroup,
    val secondaryMuscles: List<MuscleGroup> = emptyList(),
    val equipment: Equipment,
    val movementPattern: MovementPattern,
    val descriptionEn: String,
    val descriptionHu: String,
    val setsRange: IntRange,
    val repsText: String
)
