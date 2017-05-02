package statistics;

public interface Statistics {
  
  void save();
  
  void incrementKill(int nKill);
  
  void incrementSteps(int nSteps);
  
  void incrementTime(int second);
  
  void incrementProjectile(int projectile);
  
  void updateMaxScore(int score);
  
  int getKill();
  
  int getSteps();
  
  String getTime();
  
  int getProjectile();
  
  int getMaxScore();
  

}
