package bg.sofia.uni.fmi.mjt.fittrack.workout.filter;

import bg.sofia.uni.fmi.mjt.fittrack.workout.Workout;

public final class CaloriesWorkoutFilter implements WorkoutFilter{
    private int min;
    private int max;

    public CaloriesWorkoutFilter(int min,int max){
        if(min > max || min < 0 || max<0){
            throw new IllegalArgumentException("Min and max cannot be nagative and min cannot be greater than max!");
        }
        this.min=min;
        this.max=max;
    }

    @Override
    public boolean matches(Workout workout) {
        return min<=workout.getCaloriesBurned() && workout.getCaloriesBurned()<=max;
    }
}
