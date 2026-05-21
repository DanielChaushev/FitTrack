package bg.sofia.uni.fmi.mjt.fittrack.workout;

import bg.sofia.uni.fmi.mjt.fittrack.exception.InvalidWorkoutException;

public final class StrengthWorkout implements Workout{

    private String name;
    private int duration;
    private int caloriesBurned;
    private int difficulty;

    public StrengthWorkout(String name, int duration, int caloriesBurned, int difficulty){
        if(name == null || name.isBlank()){
            throw new InvalidWorkoutException("Name cannot be null or blank!");
        }
        if(duration <= 0){
            throw new InvalidWorkoutException("Duration must be positive!");
        }
        if(caloriesBurned <= 0){
            throw new InvalidWorkoutException("Calories burned must be positive!");
        }
        if(difficulty < 1 || difficulty > 5){
            throw new InvalidWorkoutException("Difficulty must be between 1 and 5!");
        }
        this.name=name;
        this.duration=duration;
        this.caloriesBurned=caloriesBurned;
        this.difficulty=difficulty;

    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getDuration() {
        return duration;
    }

    @Override
    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    @Override
    public int getDifficulty() {
        return difficulty;
    }

    @Override
    public WorkoutType getType() {
        return WorkoutType.STRENGTH;
    }

    @Override
    public String toString() {
        return String.format("StrengthWorkout[name=%s, duration=%d, caloriesBurned=%d, difficulty=%d]",
                name, duration, caloriesBurned, difficulty);
    }
}
