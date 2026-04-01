public class Hashyhash {
    Entry[] A;
    int count = 0;
    int termId = 0;

    public Hashyhash(int size){
        A = new Entry[size]; 
    }

    public void insert(String word){
        for(int k = 0; k < A.length; k++){
            int j = (word.hashCode() + k) % A.length;
            if(A[j] == null){
                count++;
                termId++;
                A[j] = new Entry(word,termId,count);
                return;
            }
        }
        resize();
        insert(word);
    }

    public void insert(Entry word, Entry[] B){
        for(int k = 0; k < B.length; k++){
            int j = (word.hashCode() + k) % B.length;
            if(B[j] != null){
                B[j] = word;
                return;
            }
        }
    }

    public void resize(){
        int length = A.length + (A.length / 10);
        Entry[] B = new Entry[length];
        for(int k = 0; k < A.length; k++){
            if(A[k] != null){
                insert(A[k],B);
            }
        }
        A = B;
    }

    public void print(){
        System.out.printf("%-25s %-10d %-10d %-10d %\n","Term", "Term_Id", "doc_count", "start");
    }

}

