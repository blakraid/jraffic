package module;

public class Config {
    // Road Configuration
    public static final double ROAD_WIDTH = 100.0;
    public static final double INTERSECTION_SIZE = ROAD_WIDTH / 2.0;
    
    // Vehicle Configuration
    public static final double CAR_SPEED = 2.5;
    public static final double CAR_SCALE_FACTOR = 0.8;
    public static final double MIN_GAP = INTERSECTION_SIZE * 1.75;
    public static final double MIN_SPAWN_DELAY = 0.3;
    
    // Traffic Light Configuration
    public static final double MIN_GREEN_DURATION = 3.0;
    public static final double MAX_GREEN_DURATION = 8.0;
    public static final double ALL_RED_DURATION = 0.5;
    public static final int[] LIGHT_ORDER = {2, 0, 3, 1};
}