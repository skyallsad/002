//获取当前棋盘在第t秒时格子占用情况，其中t秒总时长来源于用户1,2…,(n-1)路径规划总时长。初始记作0
import java.util.*;

public class GridMap {
    private int rows,cols;

    //每秒占用集合
    private Map<Integer,Set<Position>>occupiedMap;

    public GridMap(int row, int cols) {
        this.rows = row;
        this.cols = cols;
        this.occupiedMap = new HashMap<>();
    }
    //添加占用：第t秒格子被(x,y)占用
    public void occupy(int time,int x,int y) {
        occupiedMap.putIfAbsent(time,new HashSet<>());
        occupiedMap.get(time).add(new Position(x,y));
    }
    //查询某时间段内所有被占用的位置（去重）
    public Set<Position> getOccupied(int startTime,int endTime) {
        Set<Position> result = new HashSet<>();
        for (int t=startTime;t<=endTime;t++) {
            if (occupiedMap.containsKey(t)) {
                result.addAll(occupiedMap.get(t));
            }
        }
        return result;
    }
//判断某秒某个位置是否被占用
    public  boolean isOccupied(int time,int x,int y) {
        return occupiedMap.containsKey(time)&&occupiedMap.get(time).contains(new Position(x,y));
    }


}


