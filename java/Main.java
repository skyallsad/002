import javax.swing.text.Position;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        //设置地图样式
        int rows=6,cols=6;
        GridMap gridMap = new GridMap(rows,cols);
        //障碍设置
        //gridMap.set(1,1)
        //起点终点
        Position start1 = new Position(0,0);
        Position start2 = new Position(1,0);
        Position goal = new Position(5,5);//循环，考虑变量
        //速度
        RobotAgent robot1 = new Robot();
        RobotAgent robot2 = new Robot();
        speed = 1;


        int i = i + 1;
        PathPlanner (robot1,start1) = (i+1);//规划机器人1 路径
        RobotAgent robot1 //嗯嗯驱动
        //刷新取货点

        GridMap gridMap2 = new GridMap(rows,cols);
        PathPlanner (robot2,start2) =i;//规划机器人2 路径

        //反正这个意思就是说刷新地图状态


    }
}