import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

abstract interface WaterLevelObserver{
    abstract public void update(int waterLevel);
}

class DisplayFrame extends JFrame implements WaterLevelObserver{
    private JLabel displayLabel;

    DisplayFrame(){
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        setTitle("Display");

        displayLabel = new JLabel("50");
        displayLabel.setFont(new Font("", Font.BOLD, 35));
        add(displayLabel);

        setVisible(true);
    }

    public void update(int waterLevel){
        if (waterLevel>=0 && waterLevel<=100){
            this.displayLabel.setText(Integer.toString(waterLevel));
        }
    }
}

class AlarmFrame extends JFrame implements WaterLevelObserver{
    private JLabel alarmLabel;

    AlarmFrame(){
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        setTitle("Alarm");

        alarmLabel = new JLabel("OFF");
        alarmLabel.setFont(new Font("", Font.BOLD, 35));
        add(alarmLabel);

        setVisible(true);
    }

    public void update(int waterLevel){
        if (waterLevel>=0 && waterLevel<=100){
            this.alarmLabel.setText(waterLevel>=75 ? "ON" : "OFF");
        }
    }
}

class SplitterFrame extends JFrame implements WaterLevelObserver{
    private JLabel splitterLabel;

    SplitterFrame(){
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        setTitle("Splitter");

        splitterLabel = new JLabel("OFF");
        splitterLabel.setFont(new Font("", Font.BOLD, 35));
        add(splitterLabel);

        setVisible(true);
    }

    public void update(int waterLevel){
        if (waterLevel>=0 && waterLevel<=100){
            this.splitterLabel.setText(waterLevel>=90 ? "ON" : "OFF");
        }
    }
}

class SMSFrame extends JFrame implements WaterLevelObserver{
    private JLabel smsLabel;

    SMSFrame(){
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        setTitle("SMS");

        smsLabel = new JLabel("SMS Sending: ...");
        smsLabel.setFont(new Font("", Font.BOLD, 35));
        add(smsLabel);

        setVisible(true);
    }

    public void update(int waterLevel){
        if (waterLevel>=0 && waterLevel<=100){
            this.smsLabel.setText("Water Level : "+waterLevel);
        }
    }
}

class WaterTankController{
    private WaterLevelObserver[] observers = new WaterLevelObserver[0];

    private int waterLevel;

    public void setWaterLevelObserver(WaterLevelObserver levelObserver){
        WaterLevelObserver[] temp = new WaterLevelObserver[observers.length+1];
        for (int i = 0; i < observers.length; i++) {
            temp[i] = observers[i];
        }
        temp[temp.length-1] = levelObserver;
        observers = temp;
    }

    public void setWaterLevel(int waterLevel){
        this.waterLevel = waterLevel;
        notifyObject();
    }

    public void notifyObject(){
        for (WaterLevelObserver waterLevelObserver : observers) {
            waterLevelObserver.update(waterLevel);
        }
    }
}

class WaterTankFrame extends JFrame{
    private JSlider slider;
    private WaterTankController waterTankController;

    WaterTankFrame(WaterTankController waterTankController){
        this.waterTankController = waterTankController;

        setSize(500, 500);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());
        setTitle("Water Tank");

        slider = new JSlider(JSlider.VERTICAL);
        slider.setMajorTickSpacing(10);
        slider.setPaintLabels(true);
        add(slider);

        slider.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                int waterLevel = slider.getValue();
                waterTankController.setWaterLevel(waterLevel);
            }
        });

        setVisible(true);
    }
}

class WaterTankMonitoringSystem{
    public static void main(String[] args){
        WaterTankController waterTankController = new WaterTankController();
        waterTankController.setWaterLevelObserver(new AlarmFrame());
        waterTankController.setWaterLevelObserver(new DisplayFrame());
        waterTankController.setWaterLevelObserver(new SplitterFrame());
        waterTankController.setWaterLevelObserver(new SMSFrame());
        new WaterTankFrame(waterTankController);
    }
} 