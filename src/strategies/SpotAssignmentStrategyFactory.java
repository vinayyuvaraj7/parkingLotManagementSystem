package strategies;

import models.SpotAssignmentStrategyType;

public class SpotAssignmentStrategyFactory {
    public static SpotAssignmentStrategy getStrategy(SpotAssignmentStrategyType strategyType) {
        if (strategyType == null) {
            return null;
        } else if (strategyType.equals(SpotAssignmentStrategyType.RANDOM)) {
            return new RandomSpotAssignmentStrategy();
        } // TODO: Implement other strategies like NearestEntrance, FarthestEntrance, etc.
        return null;
    }
}
