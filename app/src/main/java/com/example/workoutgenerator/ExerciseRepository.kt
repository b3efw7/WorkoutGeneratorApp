package com.example.workoutgenerator

object ExerciseRepository {
    val exercises = listOf(
        // Chest
        Exercise("push_up", "Push-Up", "Fekvőtámasz", MuscleGroup.CHEST, listOf(MuscleGroup.ARMS, MuscleGroup.SHOULDERS), Equipment.BODYWEIGHT, MovementPattern.PUSH, "Classic bodyweight chest press with triceps support.", "Klasszikus saját testsúlyos nyomógyakorlat mellre, tricepsz rásegítéssel.", 3..5, "10-20"),
        Exercise("db_bench", "Dumbbell Bench Press", "Kézisúlyzós fekvenyomás", MuscleGroup.CHEST, listOf(MuscleGroup.ARMS, MuscleGroup.SHOULDERS), Equipment.DUMBBELL, MovementPattern.PRESS, "Chest-dominant horizontal press with dumbbells.", "Mell-domináns vízszintes nyomás kézisúlyzóval.", 3..4, "8-12"),
        Exercise("bb_bench", "Barbell Bench Press", "Rudas fekvenyomás", MuscleGroup.CHEST, listOf(MuscleGroup.ARMS, MuscleGroup.SHOULDERS), Equipment.BARBELL, MovementPattern.PRESS, "Heavy compound chest press.", "Összetett, nehezebb mellnyomó gyakorlat.", 4..5, "5-8"),
        Exercise("chest_press", "Chest Press Machine", "Mellnyomó gép", MuscleGroup.CHEST, listOf(MuscleGroup.ARMS), Equipment.MACHINE, MovementPattern.PRESS, "Stable machine press for chest.", "Stabil gépes nyomás mellre.", 3..4, "10-15"),
        Exercise("band_fly", "Band Chest Fly", "Gumiszalagos tárogatás", MuscleGroup.CHEST, listOf(MuscleGroup.SHOULDERS), Equipment.BAND, MovementPattern.ISOLATION, "Chest fly variation with a resistance band.", "Mellre fókuszáló tárogatás gumiszalaggal.", 3..4, "12-18"),

        // Back
        Exercise("pull_up", "Pull-Up", "Húzódzkodás", MuscleGroup.BACK, listOf(MuscleGroup.ARMS), Equipment.BODYWEIGHT, MovementPattern.PULL, "Vertical pull for upper back and lats.", "Függőleges húzás hátra és széles hátizomra.", 3..5, "6-12"),
        Exercise("db_row", "Dumbbell Row", "Evezés kézisúlyzóval", MuscleGroup.BACK, listOf(MuscleGroup.ARMS), Equipment.DUMBBELL, MovementPattern.ROW, "Single-arm rowing movement.", "Egykezes evező gyakorlat.", 3..4, "8-12"),
        Exercise("bb_row", "Barbell Row", "Rudas evezés", MuscleGroup.BACK, listOf(MuscleGroup.ARMS), Equipment.BARBELL, MovementPattern.ROW, "Bent-over row for the entire back.", "Döntött törzsű rudas evezés teljes hátra.", 4..4, "6-10"),
        Exercise("lat_pulldown", "Lat Pulldown", "Lehúzás mellhez", MuscleGroup.BACK, listOf(MuscleGroup.ARMS), Equipment.MACHINE, MovementPattern.PULL, "Machine-based vertical pulling exercise.", "Gépes függőleges húzó gyakorlat.", 3..4, "10-15"),
        Exercise("band_face_pull", "Band Face Pull", "Gumiszalagos face pull", MuscleGroup.SHOULDERS, listOf(MuscleGroup.BACK), Equipment.BAND, MovementPattern.PULL, "Upper-back and rear-delt movement with band.", "Felsőháti és hátsóváll gyakorlat gumiszalaggal.", 3..4, "12-20"),

        // Legs
        Exercise("squat", "Squat", "Guggolás", MuscleGroup.LEGS, listOf(MuscleGroup.CORE), Equipment.BODYWEIGHT, MovementPattern.SQUAT, "Foundational lower-body movement.", "Alap alsótest gyakorlat.", 3..5, "12-20"),
        Exercise("db_lunge", "Dumbbell Lunge", "Kitörés kézisúlyzóval", MuscleGroup.LEGS, listOf(MuscleGroup.CORE), Equipment.DUMBBELL, MovementPattern.LUNGE, "Unilateral lower-body strength exercise.", "Egyoldalas láberősítő gyakorlat.", 3..4, "8-12 / láb"),
        Exercise("bb_squat", "Barbell Back Squat", "Rudas hátsó guggolás", MuscleGroup.LEGS, listOf(MuscleGroup.CORE), Equipment.BARBELL, MovementPattern.SQUAT, "Heavy squat for quads and glutes.", "Nehéz guggolás combra és farizomra.", 4..5, "5-8"),
        Exercise("goblet_squat", "Goblet Squat", "Serleg guggolás", MuscleGroup.LEGS, listOf(MuscleGroup.CORE), Equipment.KETTLEBELL, MovementPattern.SQUAT, "Front-loaded squat variation.", "Elöl tartott súllyal végzett guggolás.", 3..4, "10-15"),
        Exercise("leg_press", "Leg Press", "Lábtoló", MuscleGroup.LEGS, listOf(MuscleGroup.CORE), Equipment.MACHINE, MovementPattern.PRESS, "Machine exercise for quads and glutes.", "Gépes gyakorlat combra és farizomra.", 3..4, "10-15"),
        Exercise("band_side_walk", "Band Side Walk", "Gumiszalagos oldalazás", MuscleGroup.LEGS, listOf(MuscleGroup.CORE), Equipment.BAND, MovementPattern.ISOLATION, "Glute-focused activation exercise.", "Farizom fókuszú aktiváló gyakorlat.", 3..4, "12-20 / oldal"),

        // Shoulders
        Exercise("pike_pushup", "Pike Push-Up", "Csípőemeléses fekvőtámasz", MuscleGroup.SHOULDERS, listOf(MuscleGroup.CHEST, MuscleGroup.ARMS), Equipment.BODYWEIGHT, MovementPattern.PRESS, "Bodyweight shoulder press pattern.", "Saját testsúlyos vállnyomó mozgásminta.", 3..4, "8-15"),
        Exercise("db_press", "Dumbbell Shoulder Press", "Kézisúlyzós vállból nyomás", MuscleGroup.SHOULDERS, listOf(MuscleGroup.ARMS), Equipment.DUMBBELL, MovementPattern.PRESS, "Overhead press for shoulders.", "Fej fölé nyomás vállra.", 3..4, "8-12"),
        Exercise("bb_ohp", "Barbell Overhead Press", "Rudas vállból nyomás", MuscleGroup.SHOULDERS, listOf(MuscleGroup.ARMS), Equipment.BARBELL, MovementPattern.PRESS, "Classic overhead press movement.", "Klasszikus fej fölé nyomás rúddal.", 4..4, "5-8"),
        Exercise("kb_press", "Kettlebell Press", "Kettlebell nyomás", MuscleGroup.SHOULDERS, listOf(MuscleGroup.ARMS), Equipment.KETTLEBELL, MovementPattern.PRESS, "Single-arm overhead kettlebell press.", "Egykezes fej fölé nyomás kettlebellel.", 3..4, "6-10 / kar"),
        Exercise("lateral_raise", "Lateral Raise", "Oldalemelés", MuscleGroup.SHOULDERS, emptyList(), Equipment.DUMBBELL, MovementPattern.ISOLATION, "Isolation work for side delts.", "Izolációs gyakorlat oldalsó vállra.", 3..4, "12-15"),
        Exercise("band_raise", "Band Lateral Raise", "Gumiszalagos oldalemelés", MuscleGroup.SHOULDERS, emptyList(), Equipment.BAND, MovementPattern.ISOLATION, "Shoulder isolation with resistance band.", "Váll izoláció gumiszalaggal.", 3..4, "12-20"),

        // Arms
        Exercise("dip", "Bench Dip", "Tolódzkodás padról", MuscleGroup.ARMS, listOf(MuscleGroup.CHEST, MuscleGroup.SHOULDERS), Equipment.BODYWEIGHT, MovementPattern.TRICEPS, "Triceps-dominant bodyweight press.", "Tricepsz-domináns saját testsúlyos nyomógyakorlat.", 3..4, "10-20"),
        Exercise("db_curl", "Dumbbell Curl", "Bicepsz hajlítás kézisúlyzóval", MuscleGroup.ARMS, emptyList(), Equipment.DUMBBELL, MovementPattern.CURL, "Biceps isolation exercise.", "Bicepsz izolációs gyakorlat.", 3..4, "10-15"),
        Exercise("bb_curl", "Barbell Curl", "Rudas bicepsz", MuscleGroup.ARMS, emptyList(), Equipment.BARBELL, MovementPattern.CURL, "Classic barbell curl for biceps.", "Klasszikus rudas bicepsz gyakorlat.", 3..4, "8-12"),
        Exercise("kb_carry", "Kettlebell Bottom-Up Carry", "Alsó-fordított kettlebell cipelés", MuscleGroup.ARMS, listOf(MuscleGroup.CORE, MuscleGroup.SHOULDERS), Equipment.KETTLEBELL, MovementPattern.CARRY, "Grip and arm stability movement.", "Fogáserő- és karstabilitás fejlesztő gyakorlat.", 3..4, "20-40 m"),
        Exercise("triceps_pushdown", "Triceps Pushdown", "Tricepsz letolás", MuscleGroup.ARMS, emptyList(), Equipment.MACHINE, MovementPattern.TRICEPS, "Cable or machine triceps movement.", "Kábeles vagy gépes tricepsz gyakorlat.", 3..4, "10-15"),
        Exercise("band_curl", "Band Curl", "Gumiszalagos bicepsz", MuscleGroup.ARMS, emptyList(), Equipment.BAND, MovementPattern.CURL, "Biceps work with resistance band.", "Bicepsz gyakorlat gumiszalaggal.", 3..4, "12-20"),

        // Core
        Exercise("plank", "Plank", "Plank", MuscleGroup.CORE, listOf(MuscleGroup.SHOULDERS), Equipment.BODYWEIGHT, MovementPattern.CORE_STABILITY, "Core stabilization hold.", "Törzsstabilizáló kitartás.", 3..4, "30-60 mp"),
        Exercise("dead_bug", "Dead Bug", "Dead bug", MuscleGroup.CORE, emptyList(), Equipment.BODYWEIGHT, MovementPattern.CORE_STABILITY, "Controlled core coordination exercise.", "Kontrollált törzsstabilizáló koordinációs gyakorlat.", 3..4, "10-16"),
        Exercise("db_side_bend", "Dumbbell Side Bend", "Oldalra döntés kézisúlyzóval", MuscleGroup.CORE, emptyList(), Equipment.DUMBBELL, MovementPattern.CORE_ROTATION, "Loaded lateral core exercise.", "Terhelt oldalirányú törzsgyakorlat.", 3..4, "10-16 / oldal"),
        Exercise("bb_rollout", "Barbell Rollout", "Rudas rollout", MuscleGroup.CORE, listOf(MuscleGroup.SHOULDERS), Equipment.BARBELL, MovementPattern.CORE_STABILITY, "Advanced anti-extension core movement.", "Haladó anti-extenziós törzsgyakorlat.", 3..4, "6-12"),
        Exercise("russian_twist", "Russian Twist", "Orosz twist", MuscleGroup.CORE, emptyList(), Equipment.KETTLEBELL, MovementPattern.CORE_ROTATION, "Rotational core movement.", "Rotációs törzsmunka.", 3..4, "16-24"),
        Exercise("machine_crunch", "Machine Crunch", "Hasprés gépen", MuscleGroup.CORE, emptyList(), Equipment.MACHINE, MovementPattern.CORE_FLEXION, "Machine-based abdominal flexion.", "Gépes hasprés.", 3..4, "10-15"),
        Exercise("pallof_press", "Pallof Press", "Pallof nyomás", MuscleGroup.CORE, listOf(MuscleGroup.SHOULDERS), Equipment.BAND, MovementPattern.CORE_STABILITY, "Anti-rotation core exercise with band.", "Antirotációs törzsgyakorlat gumiszalaggal.", 3..4, "10-16 / oldal")
    )

    fun compatibleEquipmentForMuscles(selectedMuscles: Set<MuscleGroup>): Set<Equipment> {
        if (selectedMuscles.isEmpty()) return Equipment.entries.toSet()
        return exercises.filter { it.muscleGroup in selectedMuscles }.map { it.equipment }.toSet()
    }

    fun compatibleMusclesForEquipment(selectedEquipment: Set<Equipment>): Set<MuscleGroup> {
        if (selectedEquipment.isEmpty()) return MuscleGroup.entries.toSet()
        return exercises.filter { it.equipment in selectedEquipment }.map { it.muscleGroup }.toSet()
    }
}
