//根据棋盘状态，初始点位置，终点位置，规划出最短路径
//运动条件为，每次移动时（x,y)只能改变其中的一个

import javax.swing.text.Position;
import java.util.*;

public class PathPlanner {
    private GridMap gridMap;
    private int rows,cols;
    private static final int[][]DIRS = {{0,1},{1,0},{0,-1},{-1,0}};
    public PathPlanner(GridMap map, int rows, int cols) {
        this.gridMap = map;
        this.rows = rows;
        this.cols = cols;
    }
    public List<Position> findPath(Position start, Position goal,int startTime){
        Queue<Node>queue = new LinkedList<>();
        Set<Position> visited = new HashSet<>();

        queue.add(new Node(start.x,start.y,startTime,new ArrayList<>()) {
        while(!queue.isEmpty()){
            Node cur = queue.poll();

            //到达目标点
            if (cur.x==goal.x&&cur.y==goal.y)
                return cur.path;
            for (int[] dir : DIRS) {
                int nx = cur.x+d[0];
                int ny = cur.y+d[1];
                int nt = cur.time + 1;

                if(!visited.contains(key)){
                    visited.add(key);
                    List<Position>newPath = new ArrayList<>(cur.path);
                    newPath.add(new Position(cur.x,cur.y) );
                    };
                }
            }

        });
        return  null;//没有路径
    }
    private boolean inBounds(int x,int y){
        return x>=0&&x<rows&&y>=0&&y<cols;
    }
    //内部节点类
    static class Node{
        int x,y,time;
        List<Position> path;

        Node(int x, int y, int time, List<Position> path) {
            this.x = x;
            this.y = y;
            this.time = time;
            this.path = path;
        }
    }
}
