package statistics;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class StatisticsImpl implements Statistics {

  public static StatisticsImpl x = new StatisticsImpl();

  private static final String strKill = "Kills";
  private int kill;
  private static final String strSteps = "Steps";
  private int steps;
  private static final String strProjectile = "Projectile shoots";
  private int projectile;
  private static final String strTime = "Time played";
  private int hour;
  private int minute;
  private int second;
  private static final String strMaxScore = "Max score"; 
  private int maxScore;
  private static final String PATH_STATS = "res/statistics/stats.txt";
  
  private StatisticsImpl(){
    File file = new File(PATH_STATS);
    if (file.exists()) {
      try {
        FileReader x;
        x = new FileReader(file);
        BufferedReader y = new BufferedReader(x);
        readStats(y);
        y.close();
        x.close();
      } catch (IOException e) {
        // TODO Auto-generated catch block
        e.printStackTrace();
      } 
    } else {
      createFileStats(file);
    }

  }

  private void createFileStats(File file) {
    
  }
  
  private void readStats(BufferedReader read) throws IOException {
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
  
  public void printAll() {
    System.out.println(strKill + kill + '\n' + strSteps + steps + '\n' + strProjectile + projectile + '\n' + strTime + " " + this.hour + " " + this.minute + " " + this.second);
  }
  
  public static void main(String[] argv) {
    StatisticsImpl x = new StatisticsImpl();
    x.printAll();
    x.incrementTime(7270);
    x.printAll();
  }


}
