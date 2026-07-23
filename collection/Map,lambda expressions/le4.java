// Functional Interface
interface WordCount {
    int count(String str);
}

class MyClassWithLambda {
    public static void main(String[] args) {
        // Lambda implementation
        WordCount wc = (str) -> {
            if(str == null || str.trim().isEmpty()) 
                return 0;
            String[] words = str.trim().split("\\s+");
            return words.length;
        };
        
        String sentence = "Welcome to Wipro TalentNext Java Stack";
        int result = wc.count(sentence);
        
        System.out.println("Sentence: " + sentence);
        System.out.println("Number of Words: " + result);
    }
}