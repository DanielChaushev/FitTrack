package bg.sofia.uni.fmi.mjt.fittrack.workout.filter;

import bg.sofia.uni.fmi.mjt.fittrack.exception.InvalidWorkoutException;
import bg.sofia.uni.fmi.mjt.fittrack.workout.Workout;

public final class NameWorkoutFilter implements WorkoutFilter{

    private String keyword;
    boolean caseSensitive;

    public NameWorkoutFilter(String keyword, boolean caseSensitive){
        if(keyword==null || keyword.isBlank()){
            throw new IllegalArgumentException("Keyword cannot be null or blank!");
        }
        this.keyword=keyword;
        this.caseSensitive=caseSensitive;
    }

    @Override
    public boolean matches(Workout workout) {
        if(caseSensitive){
            return workout.getName().contains(keyword);

        }
        else{
            String workoutName=workout.getName().toLowerCase();
            return workoutName.contains(keyword.toLowerCase());
        }
    }
}
