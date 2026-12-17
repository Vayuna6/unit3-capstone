public class Student {
   private String beltLevel;
   private int numYears;

   public Student (String beltLevel, int numYears){
      this.beltLevel = beltLevel;
      this.numYears = numYears;
   }
   
   public String toString() {
   return beltLevel + " " + numYears;
   }
   
   public Student (){
   this.beltLevel = "white belt";
   this.numYears = 0;
   }
}