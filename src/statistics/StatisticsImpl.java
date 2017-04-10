package statistics;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class StatisticsImpl implements Statistics {

  public static StatisticsImpl x = new StatisticsImpl();
  
  private static final String PATH_STATS = "res/statistics/stats.txt";
  
  private StatisticsImpl(){
    FileReader x;
    try {
      x = new FileReader(new File(PATH_STATS));
      BufferedReader y = new BufferedReader(x);
      /*y.readLine();*/
        y.close();
        x.close();
    } catch (Exception e) {
      e.printStackTrace();
    }

  }

  
  @Override
  public void incrementSteps(int nSteps) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void incrementKill() {
    // TODO Auto-generated method stub
    
  }

  @Override
  public void maxScore(int score) {
    // TODO Auto-generated method stub
    
  }
  
  public static void main(String[] argv) throws IOException {
    StatisticsImpl x = new StatisticsImpl();
    
  }
  
  private void readStats() {
    
  }

}
