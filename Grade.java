public class Grade {
        public double score;
        public boolean passed;

        public Grade(double score){
            this.score = score;
            this.passed = false;
        }
        public void compute(){
            if (score >= 75){
                passed = true;
            }else{
                passed = false;
            }
        }
        public String getIdentity(){
            return "I am the Grade class. I am the basis if the student passed or not. Grade:  "  + score + ", Passed: " + passed;
        }
    }