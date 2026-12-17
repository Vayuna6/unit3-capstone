public class taekwondoTester {
   public static void main (String [] args){
   
      Student Jana = new Student ("Black Belt", 1);
      Student Vayuna = new Student("Second degree Black Belt", 10);
      taekwondoStudio kick = new taekwondoStudio ();
      taekwondoStudio jcamdemy = new taekwondoStudio (10, "Joe", 1200.00, true, Jana);
      taekwondoStudio lilKickers = new taekwondoStudio (15, 20000.0);
      
      System.out.println(jcamdemy.getNumBags());
      System.out.println(jcamdemy.getLeadName());
      System.out.println(jcamdemy.getBalance());
      System.out.println(jcamdemy.isKidFriendly());
      System.out.println(jcamdemy.getBestStudent());
      
      jcamdemy.setNumBags(100);
      jcamdemy.setLeadName("Jana");
      jcamdemy.setKidFriendly(true);
      jcamdemy.setBalance(1000000.0);
      jcamdemy.setBestStudent(Vayuna);
      
      System.out.println(Jana.toString());
      System.out.println(jcamdemy.toString());
      
      

   
   }
}