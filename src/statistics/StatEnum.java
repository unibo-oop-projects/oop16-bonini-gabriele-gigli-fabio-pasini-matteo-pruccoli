package statistics;

public enum StatEnum {
  KILL("number of kill:"), STEPS("number of steps:"), ENEMY_SPWAN("enemy spwaned:"), N_PLAYED("game played:"), 
  MAX_SCORE("max score:"), SHOOT("projectile shoot:"), TIME("time played:"), POTION("potion collected:");  
  
  private String name;
  
  private StatEnum(final String name) {
    this.name = name;
  }
  
  public String getName() {
    return this.name;
  }
}
