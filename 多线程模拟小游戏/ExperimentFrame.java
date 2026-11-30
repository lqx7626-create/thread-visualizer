import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JToggleButton;
import javax.swing.SwingUtilities;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.BorderLayout;

public class ExperimentFrame {
    public static String actual;
    public static String chongfuxieru;
    static boolean x=false;
    
    public static void main(String[]args){
    
        JFrame frame = new JFrame("测试");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null); // 使窗口居中


        GridPanel gridPanel = new GridPanel();

        //线程安全选择按钮
        JToggleButton safeButton=new JToggleButton("线程安全模式");
    
        //重置按钮
        JButton reset=new JButton("重置"); 
        reset.addActionListener(e->gridPanel.resetCells());
    
        //开始按钮
        JButton startButton=new JButton("开始实验");

        //实验结果显示
        JLabel actuallabel = new JLabel("等待实验开始");
        JLabel chongfuxierulabel = new JLabel("重复写入：0次");

        JPanel f = new JPanel();

        f.add(actuallabel);
        f.add(chongfuxierulabel);

        frame.add(f, BorderLayout.SOUTH);

        startButton.addActionListener(e->{
            Counter counter;

            //防止重复启动
            gridPanel.resetCells();
            startButton.setEnabled(false);
            reset.setEnabled(false);
            safeButton.setEnabled(false);

            if (safeButton.isSelected()) {
                counter = new SafeCounter();
            } else {
                counter = new UnsafeCounter();
            }

            //为实验创建新线程，以免阻塞界面
            new Thread(() ->{
                try {
                    RunExperiment.runExperiment(counter,new ExperimentListener(){
                    
                        @Override
                         //结束实验时的操作
                        public void onFinish() {
                            SwingUtilities.invokeLater(() -> {
                            x=true;
                            startButton.setEnabled(true);
                            reset.setEnabled(true);
                            safeButton.setEnabled(true);
                        
                            actuallabel.setText(
                                "实验结束：" + RunExperiment.finalValue
                                    + "/" + RunExperiment.expectedValue
                            );
                            int writeCounts=0;
                            for (CellState cell : gridPanel.cells) {
                                writeCounts += Math.max(0, cell.writeCount - 1);
                            }
                            chongfuxierulabel.setText("重复写入"+writeCounts+"次");
                        });
                    }

                    //读取时的操作
                    @Override
                    public void onRead(String threadName, int value) {
                        SwingUtilities.invokeLater(() -> {
                            if (value <= 0) return;
                            Color color = threadName.equals("读取线程一") ? Color.RED : Color.MAGENTA;
                            gridPanel.markRead(value, color);
                        });
                    }
                    //写入时的操作
                    @Override
                    public void onWrite(String threadName, int value) {
                        SwingUtilities.invokeLater(() -> {
                                Color color;
                                switch (threadName) {
                                case "写入线程一": color = Color.CYAN;break;
                                case "写入线程二": color = Color.GREEN; break;
                                default: color = Color.ORANGE; break;
                            }
                            gridPanel.fillCell(value, color);
                        });
                    }
                    });
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                }
            }).start();
        });   

        JLabel expect=new JLabel("预期计数：60");
    
        JPanel root=new JPanel();
        root.add(reset);
        root.add(safeButton);
        root.add(startButton);
        root.add(expect);
        frame.add(root,BorderLayout.NORTH);

    
        frame.add(gridPanel,BorderLayout.CENTER);
    
        
        f.add(actuallabel);
        f.add(chongfuxierulabel);
        if(x){
            actuallabel.setText(actual);
            chongfuxierulabel.setText(chongfuxieru);
            f.repaint();
    
        }
    
        frame.add(f,BorderLayout.SOUTH);
        frame.setVisible(true);
    }
}
