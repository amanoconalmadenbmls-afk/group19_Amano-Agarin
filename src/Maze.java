public class Maze {

    int[][][] levels = {
        {
            {1,1,1,1,1},
            {1,0,0,2,1},
            {1,0,1,0,1},
            {1,3,0,0,1},
            {1,1,1,1,1}
        },
        {
            {1,1,1,1,1},
            {1,0,0,0,1},
            {1,2,1,0,1},
            {1,0,3,0,1},
            {1,1,1,1,1}
        }
    };

    int currentLevel = 0;
    int[][] map = levels[currentLevel];

    public void nextLevel() {
        if (currentLevel < levels.length - 1) {
            currentLevel++;
            map = levels[currentLevel];
        }
    }

    public boolean hasNextLevel() {
        return currentLevel < levels.length - 1;
    }
}