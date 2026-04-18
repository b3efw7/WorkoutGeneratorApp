package com.example.workoutgenerator

import kotlin.random.Random

data class GeneratedExercise(
    val exercise: Exercise,
    val sets: Int,
    val reps: String
)

object WorkoutGenerator {
    fun generateWorkout(
        selectedMuscles: Set<MuscleGroup>,
        selectedEquipment: Set<Equipment>,
        random: Random = Random.Default
    ): List<GeneratedExercise> {
        if (selectedMuscles.isEmpty() || selectedEquipment.isEmpty()) return emptyList()

        return selectedMuscles.mapNotNull { muscle ->
            val candidates = ExerciseRepository.exercises
                .filter { it.muscleGroup == muscle && it.equipment in selectedEquipment }
                .shuffled(random)

            candidates.firstOrNull()?.let { exercise ->
                GeneratedExercise(
                    exercise = exercise,
                    sets = random.nextInt(exercise.setsRange.first, exercise.setsRange.last + 1),
                    reps = exercise.repsText
                )
            }
        }.shuffled(random)
    }
}
