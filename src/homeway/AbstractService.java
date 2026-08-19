package homeway;

import dataStructures.*;
import java.io.Serializable;

/**
 * AbstractService Class
 * Provides the base implementation for all services in the system.
 * Handles common attributes like name, location, price, and evaluations.
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */
public abstract class AbstractService implements Service, Serializable {
    private String name;
    private ServiceType type;
    private long[] location;
    private int price;
    private TwoWayList<Evaluation> evaluations;

    /**
     * Constructor for AbstractService.
     * @param name - Name of the service
     * @param type - Type of the service
     * @param latitude - Latitude coordinate
     * @param longitude - Longitude coordinate
     * @param price - Base price of the service
     */
    public AbstractService(String name, ServiceType type, long latitude, long longitude, int price) {
        this.name = name;
        this.type = type;
        this.location = new long[]{latitude,longitude};
        this.price = price;
        this.evaluations = new DoublyLinkedList<Evaluation>();
        evaluations.addLast(new EvaluationClass(4, "".toCharArray()));
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public ServiceType getType() {
        return type;
    }

    @Override
    public long[] getLoc() {
        return location;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public int getAverageEval() {
        TwoWayIterator<Evaluation> it = evaluations.twoWayiterator();
        double sum = 0;
        double count = 0;
        while(it.hasNext()){
            sum += it.next().getStars();
            count++;
        }
        return (int) Math.round((sum/count));
    }

    @Override
    public boolean findTag(char[] tag){

        TwoWayIterator<Evaluation> evalIt = this.getEvaluations().twoWayiterator();
        boolean found = false;
        while (!found && evalIt.hasNext()) {
            if (kmpSearch(evalIt.next().getDescription(), tag)){
                return true;
            }
        }
        return false;
    }

    @Override
    public void addEvaluation(Evaluation eval){
        evaluations.addLast(eval);
    }

    @Override
    public TwoWayList<Evaluation> getEvaluations(){
            return evaluations;
    }

    @Override
    public double getEffectivePrice() {
        return this.getPrice();
    }

    /**
     * Computes the Longest Prefix Suffix (LPS) array for the Knuth-Morris-Pratt algorithm.
     * @param pattern - The pattern to analyze
     * @return The LPS array
     */
    protected int[] LPS(char[] pattern) {
        int m = pattern.length;
        int[] lps = new int[m];
        // TODO: Left as an exercise.
        int len = 0;
        int i = 1;
        lps[0] = 0;
        while(i<m){
            if(pattern[i] == pattern[len]){
                len++;
                lps[i++] = len;
            } else {
                if(len != 0) len = lps[len -1];
                else lps[i++] = 0;
            }
        }
        return lps;
    }


    /**
     * Performs the Knuth-Morris-Pratt (KMP) string search algorithm.
     * Checks if the pattern exists within the text.
     * @param text - The text to search in
     * @param pattern - The pattern to search for
     * @return true if the pattern is found, false otherwise
     */
    protected boolean kmpSearch(char[] text, char[] pattern) {
        int n = text.length;
        int m = pattern.length;
        int[] lps = LPS(pattern);
        int i = 0, j = 0;
        while (i < n) {
            char ch1 = pattern[j];
            char ch2 = text[i];

            if (ch1 >= 65 && ch1 <= 90) {
                ch1 = (char) (ch1 + 32);
            }
            if (ch2 >= 65 && ch2 <= 90) {
                ch2= (char) (ch2 + 32);
            }

            if (ch1 == ch2) {
                i++;
                j++;
            }

            if (j == m) {
                int startIndex = i - m;
                int endIndex = i;
                boolean validStart = (startIndex == 0) || !Character.isLetterOrDigit(text[startIndex - 1]);
                boolean validEnd = (endIndex == n) || !Character.isLetterOrDigit(text[endIndex]);
                if (validStart && validEnd) return true;
                j = lps[j -1];
            }
            else if (i < n && ch1 != ch2) {
                if (j != 0)
                    j = lps[j - 1];
                else
                    i++;
            }
        }
        return false;
    }

}