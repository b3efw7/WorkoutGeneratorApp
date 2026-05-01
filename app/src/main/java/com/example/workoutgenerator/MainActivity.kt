package com.example.workoutgenerator

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingFlat
import androidx.compose.material.icons.automirrored.filled.ViewList
import androidx.compose.material.icons.filled.AccessibilityNew
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.automirrored.filled.DirectionsWalk
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Loop
import androidx.compose.material.icons.filled.North
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.UnfoldMore
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.workoutgenerator.ui.theme.WorkoutGeneratorTheme

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        LocaleManager.applySavedLanguage()
        super.onCreate(savedInstanceState)
        setContent {
            WorkoutGeneratorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WorkoutApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun WorkoutApp() {
    var selectedMuscles by rememberSaveable { mutableStateOf(setOf<MuscleGroup>()) }
    var selectedEquipment by rememberSaveable { mutableStateOf(setOf<Equipment>()) }
    var generatedWorkout by remember { mutableStateOf(listOf<GeneratedExercise>()) }
    val currentLanguage = LocaleManager.currentLanguage
    val context = LocalContext.current
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val recommendedEquipment = remember(selectedMuscles) {
        ExerciseRepository.compatibleEquipmentForMuscles(selectedMuscles)
    }

    val canGenerate = selectedMuscles.isNotEmpty() && selectedEquipment.isNotEmpty()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(stringResource(R.string.app_name), fontWeight = FontWeight.Bold)
                        Text(
                            text = stringResource(R.string.subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                actions = {
                    Button(
                        onClick = { LocaleManager.toggleLanguage(context) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp)
                    ) {
                        Text(if (currentLanguage == "hu") "🇭🇺 HU" else "🇬🇧 EN")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HeaderCard(
                    selectedMuscleCount = selectedMuscles.size,
                    selectedEquipmentCount = selectedEquipment.size,
                    canGenerate = canGenerate,
                    onGenerate = {
                        generatedWorkout = WorkoutGenerator.generateWorkout(
                            selectedMuscles = selectedMuscles,
                            selectedEquipment = selectedEquipment
                        )

                        coroutineScope.launch {
                            listState.animateScrollToItem(4)
                        }
                    }
                )
            }

            item {
                SelectionSection(title = stringResource(R.string.muscle_groups)) {
                    Text(
                        text = stringResource(R.string.pick_muscles_first),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        MuscleGroup.entries.forEach { muscle ->
                            val selected = muscle in selectedMuscles
                            FilterChip(
                                selected = selected,
                                onClick = {
                                    selectedMuscles = selectedMuscles.toggle(muscle)
                                    val refreshedEquipment = ExerciseRepository.compatibleEquipmentForMuscles(selectedMuscles)
                                    selectedEquipment = selectedEquipment.intersect(refreshedEquipment)
                                    generatedWorkout = emptyList()
                                },
                                label = { Text(muscle.label()) },
                                leadingIcon = if (selected) {
                                    { Icon(Icons.Default.FitnessCenter, contentDescription = null, modifier = Modifier.size(FilterChipDefaults.IconSize)) }
                                } else null,
                                colors = appChipColors()
                            )
                        }
                    }
                }
            }

            item {
                SelectionSection(title = stringResource(R.string.available_equipment)) {
                    Text(
                        text = if (selectedMuscles.isEmpty()) {
                            stringResource(R.string.select_muscle_to_see_equipment)
                        } else {
                            stringResource(R.string.recommended_equipment_only)
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (selectedMuscles.isEmpty()) {
                        EmptyInlineHint(text = stringResource(R.string.no_muscle_selected_hint))
                    } else {
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            recommendedEquipment.toList().sortedBy { it.ordinal }.forEach { equipment ->
                                val selected = equipment in selectedEquipment
                                FilterChip(
                                    selected = selected,
                                    onClick = {
                                        selectedEquipment = selectedEquipment.toggle(equipment)
                                        generatedWorkout = emptyList()
                                    },
                                    label = { Text(equipment.label()) },
                                    leadingIcon = if (selected) {
                                        { Icon(Icons.Default.FitnessCenter, contentDescription = null, modifier = Modifier.size(FilterChipDefaults.IconSize)) }
                                    } else null,
                                    colors = appChipColors()
                                )
                            }
                        }
                    }
                }
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        enabled = selectedMuscles.isNotEmpty(),
                        onClick = {
                            selectedEquipment = recommendedEquipment
                            generatedWorkout = emptyList()
                        }
                    ) {
                        Text(stringResource(R.string.select_all_recommended))
                    }

                    OutlinedButton(onClick = {
                        selectedMuscles = emptySet()
                        selectedEquipment = emptySet()
                        generatedWorkout = emptyList()
                    }) {
                        Text(stringResource(R.string.clear_all))
                    }
                }
            }

            item {
                Text(
                    text = stringResource(R.string.generated_workout),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }

            if (generatedWorkout.isEmpty()) {
                item { EmptyStateCard() }
            } else {
                items(generatedWorkout, key = { it.exercise.id }) { item ->
                    WorkoutExerciseCard(item)
                }
            }
        }
    }
}

@Composable
private fun appChipColors() = FilterChipDefaults.filterChipColors(
    containerColor = MaterialTheme.colorScheme.surfaceVariant,
    labelColor = MaterialTheme.colorScheme.onSurface,
    iconColor = MaterialTheme.colorScheme.onSurface,
    selectedContainerColor = MaterialTheme.colorScheme.primary,
    selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
    selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary,
    disabledContainerColor = MaterialTheme.colorScheme.surface,
    disabledLabelColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f)
)

@Composable
fun HeaderCard(
    selectedMuscleCount: Int,
    selectedEquipmentCount: Int,
    canGenerate: Boolean,
    onGenerate: () -> Unit
) {
    ElevatedCard(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text(
                text = stringResource(R.string.header_title),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = stringResource(R.string.header_description),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = {},
                    label = { Text(stringResource(R.string.selected_muscles_count, selectedMuscleCount)) },
                    leadingIcon = { Icon(Icons.Default.FitnessCenter, contentDescription = null) }
                )
                AssistChip(
                    onClick = {},
                    label = { Text(stringResource(R.string.selected_equipment_count, selectedEquipmentCount)) },
                    leadingIcon = { Icon(Icons.Default.ShoppingBag, contentDescription = null) }
                )
            }
            Button(
                onClick = onGenerate,
                enabled = canGenerate,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant,
                    disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            ) {
                Icon(Icons.Default.Loop, contentDescription = null)
                Spacer(modifier = Modifier.size(8.dp))
                Text(stringResource(R.string.generate_workout), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun SelectionSection(title: String, content: @Composable () -> Unit) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
            content()
        }
    }
}

@Composable
fun EmptyInlineHint(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(14.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun EmptyStateCard() {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ViewList,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
            }
            Text(stringResource(R.string.no_workout_yet), fontWeight = FontWeight.Bold)
            Text(
                text = stringResource(R.string.no_workout_description),
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun WorkoutExerciseCard(item: GeneratedExercise) {
    val isHu = LocaleManager.currentLanguage == "hu"
    val exercise = item.exercise
    val title = if (isHu) exercise.nameHu else exercise.nameEn
    val description = if (isHu) exercise.descriptionHu else exercise.descriptionEn

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = exercise.icon(),
                        contentDescription = title,
                        modifier = Modifier.size(38.dp),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = exercise.movementPattern.label(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = muscleAndEquipmentLabel(exercise),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                AssistChip(
                    onClick = {},
                    label = { Text(stringResource(R.string.sets_value, item.sets)) },
                    leadingIcon = { Icon(Icons.Default.FitnessCenter, contentDescription = null) }
                )
                AssistChip(
                    onClick = {},
                    label = { Text(stringResource(R.string.reps_value, item.reps)) },
                    leadingIcon = { Icon(Icons.Default.Timer, contentDescription = null) }
                )
            }
        }
    }
}

@Composable
fun muscleAndEquipmentLabel(exercise: Exercise): String {
    val muscles = buildList {
        add(exercise.muscleGroup.label())
        addAll(exercise.secondaryMuscles.take(2).map { it.label() })
    }
    return muscles.joinToString(" • ") + " • " + exercise.equipment.label()
}

@Composable
fun MuscleGroup.label(): String = when (this) {
    MuscleGroup.CHEST -> stringResource(R.string.chest)
    MuscleGroup.BACK -> stringResource(R.string.back)
    MuscleGroup.LEGS -> stringResource(R.string.legs)
    MuscleGroup.SHOULDERS -> stringResource(R.string.shoulders)
    MuscleGroup.ARMS -> stringResource(R.string.arms)
    MuscleGroup.CORE -> stringResource(R.string.core)
}

@Composable
fun Equipment.label(): String = when (this) {
    Equipment.BODYWEIGHT -> stringResource(R.string.bodyweight)
    Equipment.DUMBBELL -> stringResource(R.string.dumbbell)
    Equipment.BARBELL -> stringResource(R.string.barbell)
    Equipment.KETTLEBELL -> stringResource(R.string.kettlebell)
    Equipment.MACHINE -> stringResource(R.string.machine)
    Equipment.BAND -> stringResource(R.string.band)
}

@Composable
fun MovementPattern.label(): String = when (this) {
    MovementPattern.PUSH -> stringResource(R.string.pattern_push)
    MovementPattern.PRESS -> stringResource(R.string.pattern_press)
    MovementPattern.PULL -> stringResource(R.string.pattern_pull)
    MovementPattern.ROW -> stringResource(R.string.pattern_row)
    MovementPattern.SQUAT -> stringResource(R.string.pattern_squat)
    MovementPattern.LUNGE -> stringResource(R.string.pattern_lunge)
    MovementPattern.HINGE -> stringResource(R.string.pattern_hinge)
    MovementPattern.CURL -> stringResource(R.string.pattern_curl)
    MovementPattern.TRICEPS -> stringResource(R.string.pattern_triceps)
    MovementPattern.CARRY -> stringResource(R.string.pattern_carry)
    MovementPattern.CORE_STABILITY -> stringResource(R.string.pattern_core_stability)
    MovementPattern.CORE_FLEXION -> stringResource(R.string.pattern_core_flexion)
    MovementPattern.CORE_ROTATION -> stringResource(R.string.pattern_core_rotation)
    MovementPattern.ISOLATION -> stringResource(R.string.pattern_isolation)
}

fun Exercise.icon(): ImageVector = when (movementPattern) {
    MovementPattern.PUSH -> Icons.Default.AccessibilityNew
    MovementPattern.PRESS -> Icons.Default.FitnessCenter
    MovementPattern.PULL -> Icons.Default.North
    MovementPattern.ROW -> Icons.AutoMirrored.Filled.TrendingFlat
    MovementPattern.SQUAT -> Icons.Default.ArrowDownward
    MovementPattern.LUNGE -> Icons.AutoMirrored.Filled.DirectionsWalk
    MovementPattern.HINGE -> Icons.Default.UnfoldMore
    MovementPattern.CURL -> Icons.Default.Replay
    MovementPattern.TRICEPS -> Icons.Default.ExpandMore
    MovementPattern.CARRY -> Icons.Default.ShoppingBag
    MovementPattern.CORE_STABILITY -> Icons.Default.RadioButtonUnchecked
    MovementPattern.CORE_FLEXION -> Icons.Default.KeyboardArrowUp
    MovementPattern.CORE_ROTATION -> Icons.Default.Sync
    MovementPattern.ISOLATION -> Icons.Default.Tune
}

private fun <T> Set<T>.toggle(value: T): Set<T> = if (contains(value)) this - value else this + value
