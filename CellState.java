import java.awt.Color;

public class CellState {
    boolean filled;          // 是否已写入
    Color fillColor;         // 由哪个写入线程写入
    boolean readMarked;      // 是否被读取标记
    Color borderColor;       // 最近一次读取的边框颜色
    int writeCount;          //被写入的次数
}
