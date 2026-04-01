public class Entry {
    String word;
    int termId = 0;
    int count = 0;
    int start = -1;

    public Entry(String word, int termId, int count){
        this.termId = termId;
        this.count = count;
        this.word = word;
    }
    
    public int hashCode(){
        return word.hashCode();
    }

    public String toString(){
        return String.format("%-25s %-10d %-10d % -10d %\n", word, termId, count);
    }
}
