package statistics;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


/**
 * Implementazioni statistiche.
 */
public final class StatisticsImpl implements Statistics {
    /*
     * oggetto singleton con statistiche.
     */
    private static final  Statistics STATISTIC = new StatisticsImpl();

    private static final String STRKILL = "Kills";
    private int kill = 0;
    private static final String STRSTEPS = "Steps";
    private int steps = 0;
    private static final String STRPROJECTILE = "Projectile shoots";
    private int projectile = 0;
    private static final String STRTIME = "Time played";
    private int hour = 0;
    private int minute = 0;
    private int second = 0;
    private static final String STRMAXSCORE = "Max score";
    private int maxScore = 0;
    private final int sec60 = 60;
    private static final String NEW_DIR = "/jGame";
    private static final String FILE_STATS = "/stats.txt";

    /**
     * @return singleton di StatisticImpl
     */
    public static Statistics getStatistics() {
        return STATISTIC;
    }
    private StatisticsImpl() {
        try {
            final File file = new File(System.getProperty("user.home") + NEW_DIR + FILE_STATS);
            System.out.println(System.getProperty("user.home")/* + newDir + FILE_STATS*/);
            readStats(file);
        } catch (Exception e) {
            boolean success = (new File(System.getProperty("user.home") + NEW_DIR)).mkdir();
            if (success) {
                writeFileStats(new File(System.getProperty("user.home") + NEW_DIR + FILE_STATS));
            } 
        }
    }

    private void writeFileStats(final File file) {
        try {
            BufferedWriter write = new BufferedWriter(new FileWriter(file));
            write.write(STRKILL + System.getProperty("line.separator") + String.valueOf(kill)
                    + System.getProperty("line.separator"));
            write.write(STRSTEPS + System.getProperty("line.separator") + String.valueOf(steps)
                    + System.getProperty("line.separator"));
            write.write(STRPROJECTILE + System.getProperty("line.separator") + String.valueOf(projectile)
                    + System.getProperty("line.separator"));
            write.write(STRTIME + System.getProperty("line.separator") + String.valueOf(hour)
                    + System.getProperty("line.separator") + String.valueOf(minute)
                    + System.getProperty("line.separator") + String.valueOf(second)
                    + System.getProperty("line.separator"));
            write.write(STRMAXSCORE + System.getProperty("line.separator") + String.valueOf(maxScore)
                    + System.getProperty("line.separator"));
            write.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void readStats(final File file) throws IOException {
        BufferedReader read = new BufferedReader(new FileReader(file));
        String leggi;
        try {
        while ((leggi = read.readLine()) != null) {
            switch (leggi) {
            case STRKILL:
                this.kill = Integer.parseInt(read.readLine());
                break;
            case STRSTEPS:
                this.steps = Integer.parseInt(read.readLine());
                break;
            case STRPROJECTILE:
                this.projectile = Integer.parseInt(read.readLine());
                break;
            case STRTIME:
                this.hour = Integer.parseInt(read.readLine());
                this.minute = Integer.parseInt(read.readLine());
                this.second = Integer.parseInt(read.readLine());
                break;
            case STRMAXSCORE:
                this.maxScore = Integer.parseInt(read.readLine());
            default:
                    break;
                }
            }
        } catch (final Exception e) {
            writeFileStats(file);
        }
        read.close();
    }

    @Override
    public void incrementKill(final int nKill) {
        if (nKill > 0) {
            this.kill += nKill;
        }
    }

    @Override
    public void incrementSteps(final int nSteps) {
        if (nSteps > 0) {
            this.steps += nSteps;
        }
    }

    @Override
    public void incrementTime(final int second) {
        if (second > 0) {
            int hours = second / (sec60 * sec60);
            int min = (second % (sec60 * sec60)) / sec60;
            int sec = (second % (sec60 * sec60)) % sec60;
            this.second += sec;
            if (this.second >= sec60) {
                this.second -= sec60;
                this.minute++;
            }
            if (this.second > sec60) {
                System.out.println("dd");
            }
            this.minute += min;
            if (this.minute >= sec60) {
                this.minute -= sec60;
                this.hour++;
            }
            this.hour += hours;
        }
    }

    @Override
    public void incrementProjectile(final int projectile) {
        if (projectile > 0) {
            this.projectile += projectile;
        }
    }

    @Override
    public void updateMaxScore(final int score) {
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
        return String.valueOf(this.hour) + ":" + String.valueOf(this.minute) + ":" + String.valueOf(this.second);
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
        writeFileStats(new File(System.getProperty("user.home") + NEW_DIR + FILE_STATS));
    }
}