package bg.sofia.uni.fmi.mjt.fittrack;

import bg.sofia.uni.fmi.mjt.fittrack.exception.OptimalPlanImpossibleException;
import bg.sofia.uni.fmi.mjt.fittrack.workout.Workout;
import bg.sofia.uni.fmi.mjt.fittrack.workout.WorkoutType;
import bg.sofia.uni.fmi.mjt.fittrack.workout.filter.WorkoutFilter;

import java.security.Key;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class FitPlanner implements FitPlannerAPI{
    private Collection<Workout> availableWorkouts;

    public FitPlanner(Collection<Workout> availableWorkouts){
        if(availableWorkouts==null){
            throw new IllegalArgumentException("Available workouts cannot be null!");
        }
        this.availableWorkouts=new ArrayList<>(availableWorkouts);
    }

    @Override
    public List<Workout> findWorkoutsByFilters(List<WorkoutFilter> filters) {
        List<Workout> result=new ArrayList<>();

        for(Workout workout:availableWorkouts){
            boolean matchesAllFilters=true;
            for (WorkoutFilter filter:filters){
                if (!filter.matches(workout)){
                    matchesAllFilters=false;
                    break;
                }
            }
            if(matchesAllFilters){
                result.add(workout);
            }
        }
        return result;
    }

    @Override
    public List<Workout> generateOptimalWeeklyPlan(int totalMinutes) throws OptimalPlanImpossibleException {
        if(totalMinutes<0){
            throw new IllegalArgumentException("Total minutes must be positive!");
        }
        List<Workout> workouts=new ArrayList<>(availableWorkouts);
        if (totalMinutes == 0) return Collections.emptyList();
        int[][] table=new int[workouts.size()+1][totalMinutes+1];
        for (int i = 1; i <=workouts.size() ; i++) {
            Workout currentWorkout=workouts.get(i-1);
            for (int j = 0; j <=totalMinutes ; j++) {
                if(currentWorkout.getDuration()>j){
                    table[i][j]=table[i-1][j];
                }
                else {
                    table[i][j]=Math.max(table[i-1][j],table[i-1][j-currentWorkout.getDuration()]
                            +currentWorkout.getCaloriesBurned());
                }
            }
        }
        List<Workout> result=new ArrayList<>();
        int t=totalMinutes;
        for (int i = workouts.size(); i>0 ; i--) {
            if(table[i][t]!=table[i-1][t]){
                result.add(workouts.get(i-1));
                t-=workouts.get(i-1).getDuration();
            }
        }
        if(result.isEmpty()){
            throw new OptimalPlanImpossibleException("No optimal plan possible!");
        }
        result.sort(Comparator.comparingInt(Workout::getCaloriesBurned)
                .thenComparingInt(Workout::getDifficulty)
                .reversed());
        return result;
    }

    @Override
    public Map<WorkoutType, List<Workout>> getWorkoutsGroupedByType() {
        Map<WorkoutType,List<Workout>> result=new HashMap<>();
        for(Workout workout:availableWorkouts){
         result.putIfAbsent(workout.getType(),new ArrayList<>());
         result.get(workout.getType()).add(workout);
        }
        return Collections.unmodifiableMap(result);
    }

    @Override
    public List<Workout> getWorkoutsSortedByCalories() {
        List<Workout> result=new ArrayList<>(availableWorkouts);
        result.sort(Comparator.comparingInt(Workout::getCaloriesBurned).reversed());
        return Collections.unmodifiableList(result);
    }

    @Override
    public List<Workout> getWorkoutsSortedByDifficulty() {
        List<Workout> result=new ArrayList<>(availableWorkouts);
        result.sort(Comparator.comparingInt(Workout::getDifficulty));
        return Collections.unmodifiableList(result);
    }

    @Override
    public Set<Workout> getUnmodifiableWorkoutSet() {
        Set<Workout> allWorkouts=new HashSet<>(availableWorkouts);
        return Collections.unmodifiableSet(allWorkouts);
    }
}
