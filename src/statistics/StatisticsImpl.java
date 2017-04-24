package statistics;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class StatisticsImpl implements Statistics {

  public static StatisticsImpl x = new StatisticsImpl();

  private static final String strKill = "Kills";
  private int kill = 0;
  private static final String strSteps = "Steps";
  private int steps = 0;
  private static final String strProjectile = "Projectile shoots";
  private int projectile = 0;
  private static final String strTime = "Time played";
  private int hour = 0;
  private int minute = 0;
  private int second = 0;
  private static final String strMaxScore = "Max score"; 
  private int maxScore = 0;
  
  private static final String PATH_STATS = "res/statistics/stats.txt";
  
  private StatisticsImpl(){
    File file = new File(PATH_STATS);
    if (file.exists()) {
      try {
        readStats(file);
      } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
      } 
    } else {
      writeFileStats(file);
    }

  }

  private  void writeFileStats(File file) {
    try {
      BufferedWriter write = new BufferedWriter(new FileWriter(file));
      write.write(strKill + System.getProperty("line.separator") + String.valueOf(kill) +  System.getProperty("line.separator"));
      write.write(strSteps + System.getProperty("line.separator") + String.valueOf(steps) + System.getProperty("line.separator"));
      write.write(strProjectile + System.getProperty("line.separator") + String.valueOf(projectile) + System.getProperty("line.separator"));
      write.write(strTime + System.getProperty("line.separator") + String.valueOf(hour) + System.getProperty("line.separator") + String.valueOf(minute) + System.getProperty("line.separator") + String.valueOf(second) + System.getProperty("line.separator"));
      write.write(strMaxScore + System.getProperty("line.separator") + String.valueOf(maxScore) + System.getProperty("line.separator"));
      write.close();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
  
  private void readStats(File file) throws IOException {
    BufferedReader read = new BufferedReader(new FileReader(file));
    String leggi;
    while ((leggi = read.readLine()) != null) {
        switch (leggi) {
        case strKill:  this.kill = Integer.parseInt(read.readLine());
          break;
        case strSteps: this.steps = Integer.parseInt(read.readLine());
          break;
        case strProjectile: this.projectile = Integer.parseInt(read.readLine());
          break;
        case strTime: this.hour = Integer.parseInt(read.readLine());
                      this.minute = Integer.parseInt(read.readLine());
                      this.second = Integer.parseInt(read.readLine());
          break;
        case strMaxScore: this.maxScore = Integer.parseInt(read.readLine());
        default:
          break;
        }
    }
    read.close();
  }
  
  @Override
  public void incrementKill(int nKill) {
    this.kill += nKill;    
  }

  @Override
  public void incrementSteps(int nSteps) {
    this.steps += nSteps;
  }

  @Override
  public void incrementTime(int second) {
    this.second += second;
    for (; this.second > 60; this.second -=60) {
      this.minute++;
      if (this.minute >= 60) {
        this.minute = 0;
        this.hour++;
      }
    }
  }

  @Override
  public void incrementProjectile(int projectile) {
    this.projectile += projectile;
  }


  @Override
  public void updateMacScore(int score) {
    if (score > this.maxScore) {
      this.maxScore = score;
    }
  }
  
  @Override
  public int getKill() {
    return this.kill;
  }

  @Override
  public int getSteps() {
    return this.steps;
  }

  @Override
  public String getTime() {
    return  String.valueOf(this.hour) + ":" +  String.valueOf(this.minute)
            + ":" + String.valueOf(this.second);
  }

  @Override
  public int getProjectile() {
    return this.projectile;
  }
  
  @Override
  public int getMaxScore() {
    return this.maxScore;
  }
  
  @Override
  public void save() {
    writeFileStats(new File(PATH_STATS));
  }
}
