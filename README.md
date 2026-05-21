# FitTrack – Optimal Weekly Workout Planner

A Java application for planning an optimal weekly workout schedule built as a university assignment.
Implements OOP principles including sealed interfaces, collections, custom comparators, and dynamic programming.

## Structure

- `Workout` — sealed interface representing a workout session
  - `CardioWorkout` — cardio-based workout
  - `StrengthWorkout` — strength-based workout
  - `YogaSession` — yoga-based workout
- `WorkoutType` — enum with three workout categories: CARDIO, STRENGTH, YOGA
- `WorkoutFilter` — interface for filtering workouts by various criteria
  - `NameWorkoutFilter` — filters by name substring (case sensitive or insensitive)
  - `DurationWorkoutFilter` — filters by duration range
  - `CaloriesWorkoutFilter` — filters by calories burned range
  - `TypeWorkoutFilter` — filters by workout type
- `FitPlanner` — core planner implementing search, grouping, sorting and optimal plan generation

## How the optimal plan works

The planner uses the **0/1 Knapsack algorithm** (dynamic programming) to select a combination
of workouts that maximizes calories burned within a given time limit. Each workout can be selected
at most once. The result is sorted by calories burned, then by difficulty — both in descending order.

## Notes

- Custom exceptions: `InvalidWorkoutException`, `OptimalPlanImpossibleException`
- All collections returned by the planner are unmodifiable
- Java Stream API and lambdas are not used — solved with standard loops and comparators
