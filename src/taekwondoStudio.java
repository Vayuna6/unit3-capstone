public class taekwondoStudio {
//primary class
   // instance variables
   private int numBags;
   private String leadName;
   private double balance;
   private boolean kidFriendly;
   private Student bestStudent;
   private static int counter = 0;
   
   //constructors 
   public taekwondoStudio () {
      this.numBags = 10;
      this.leadName = "Bob";
      this. balance = 10000.0;
      this.kidFriendly = true;
      this.bestStudent = new Student ("Black belt", 15);
      counter++;
   }
   
   public taekwondoStudio (int numBags, String leadName, double balance, boolean kidFriendly, Student bestStudent ) {
      this.numBags = numBags;
      this.leadName = leadName;
      this. balance = balance;
      this.kidFriendly = kidFriendly;
      this.bestStudent = bestStudent; 
      counter++;
   }
   
   public taekwondoStudio (int numBags, double balance){
      this.numBags = numBags;
      this.balance = balance;
      counter++;
   }
   //methods
   //getters
   public int getNumBags(){
      return numBags;
   }
   public String getLeadName(){
      return leadName;
   }
   public double getBalance(){
      return balance;
   }
   public boolean isKidFriendly(){
      return kidFriendly;
   }
   public Student getBestStudent(){
      return bestStudent;
   }
   //setter
   public void setNumBags(int newNumBags){
      this.numBags = newNumBags;
   }
   public void setLeadName(String newLeadName){
      this.leadName = newLeadName;
   }
   public void setKidFriendly(boolean newKidFriendly){
      this.kidFriendly = newKidFriendly;
   }
   public void setBalance(double newbalance){
      this.balance = newbalance;
   }
   public void setBestStudent(Student newbestStudent){
      this.bestStudent = newbestStudent;
   }
   
   public String toString (){
   return numBags + " " +  leadName + " " + kidFriendly + " " + balance + " " + bestStudent;
   }





   


   
   
   
   
   
   
}