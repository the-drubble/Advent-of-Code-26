package nz.drubble.d2;


public class CharBucket {
    private final int[] counts = new int[128];
    private static int numOfCharsInWord = 0;
    private static int pulls = 0;

    public CharBucket(String word) {
        numOfCharsInWord = word.length();
        for (int i = 0; i < numOfCharsInWord; i++) {
            counts[word.charAt(i)]++;
        }
        
    }
    
    public boolean pull(char c) {
        if (counts[c] > 0) {
            counts[c]--;
            pulls+=1;
            return true;
        }
        return false;
    }

    public boolean has(char c) {
        return counts[c] > 0;
    }

    public int getNumberOfPulls(){
        return pulls;
    }

    public boolean isBucketEmpty() {
        return (numOfCharsInWord - pulls) <= 0;
    }
}
