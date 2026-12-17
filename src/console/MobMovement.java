package console;

import java.util.LinkedList;
import java.util.Queue;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.Iterator;
public class MobMovement {
    private static final int[] dx = {1, -1, 0, 0}; // Right, Left, Up, Down movements
    private static final int[] dy = {0, 0, 1, -1};

    public static void moveMobs(ArrayList<Mob> mobs, String[][] map, ArrayList<Mob> test) {
        Iterator<Mob> iterator = mobs.iterator();
        while (iterator.hasNext()) {
            Mob mob = iterator.next();
            if (mobs.isEmpty() || mob == null) {
                return;
            } else if (!mob.estMort() && !map[(int) mob.My][(int) mob.Mx].equals("3")) {
                Point nextMove = findNextMove(mob, map);
                if (nextMove != null) {
                    mob.Mx = nextMove.x;
                    mob.My = nextMove.y;
                }
            } else if (mob.estMort()) {
                System.out.println("Le monstre est mort.");
                test.remove(mob);
            } else if (map[(int) mob.My][(int) mob.Mx].equals("3")) {
                System.out.println("Vous avez perdu une vie!");
                test.remove(mob);
            }
        }
    }

    public static Point findNextMove(Mob mob, String[][] map) {
        boolean[][] visited = new boolean[map.length][map[0].length];
        Queue<Point> queue = new LinkedList<>();
        Map<Point, Point> parent = new HashMap<>();  // Track the path
        Point start = new Point((int) mob.Mx, (int) mob.My);
        queue.add(start);
        visited[start.y][start.x] = true;

        while (!queue.isEmpty()) {
            Point current = queue.poll();

            if (map[current.y][current.x].equals("3")) {
                return getFirstStep(start, current, parent);
            }

            for (int i = 0; i < 4; i++) {
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];
                Point next = new Point(nx, ny);

                if (isValid(nx, ny, map) && !visited[ny][nx] && (map[ny][nx].equals("1") || map[ny][nx].equals("3"))) {
                    queue.add(next);
                    visited[ny][nx] = true;
                    parent.put(next, current);
                }
            }
        }

        return null; // No path found
    }

    public static void printMapWithMobs(String[][] map, ArrayList<Mob> mobs) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (isMobPresentAt(mobs, j, i)) {
                    System.out.print("M ");
                } else {
                    System.out.print(map[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    private static Point getFirstStep(Point start, Point end, Map<Point, Point> parent) {
        Point current = end;
        while (parent.containsKey(current) && !parent.get(current).equals(start)) {
            current = parent.get(current);
        }
        return current;
    }

    private static boolean isMobPresentAt(ArrayList<Mob> mobs, int x, int y) {
        for (Mob mob : mobs) {
            if ((int)mob.Mx == x && (int)mob.My == y) {
                return true;
            }
        }
        return false;
    }

    private static boolean isValid(int x, int y, String[][] map) {
        return x >= 0 && y >= 0 && x < map.length && y < map[0].length;
    }

    public static Mob placeMobAtStartPoint(Mob mob, String[][] map) {
        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {
                if (map[i][j].equals("2")) {
                    mob.Mx = j;
                    mob.My = i;
                    return mob; // Once the start point is found, place the mob and return
                }
            }
        }
        System.out.println("Error: Start point '2' not found on the map.");
        return mob;
    }
}

class Point {
    int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
