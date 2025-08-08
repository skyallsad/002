import javax.swing.text.Position;
import java.util.List;

public class RobotAgent {
    private int id;
    private int speed;//每秒移动几个，例如speed=1
    private List<Position> path;
    private int startTime;
    private GridMap gridMap;

    public RobotAgent(int id, List<Position> path,int startTime, GridMap gridMap, int speed) {
        this.id = id;
        this.path = path;
        this.startTime = startTime;
        this.gridMap = gridMap;
        this.speed = speed;
    }
    public void execute(){
        int currentTime = startTime;

        for(Position pos : path){
            gridMap.occupy(currentTime,pos.x,pos.y);
            System.out.println("Robot"+id+"moves to"+pos +" at t="+currentTime);
        }
    }
}
