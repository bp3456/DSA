public class Metacharsquantifeirs 
{
      public static void main(String[] args) 
      {
         checkDigit();
         chekword();
         checkNondigits();
         checkSapce();
         checkNonSpace();
         checkNonwords();
         starQuant();
         plusQuant();
         exactCountQuant();
         atleastonetimesQuant();
         minmaxQuant();
         qstnMarkQuant();
         
      }
    
      // \d -- Matches one digit
      public static void checkDigit()
      {
        String str = "8";
        System.out.println(str.matches("\\d"));// extra var alli Store aagide -- true
        System.out.println("A".matches("\\d"));// directly -- false
        System.out.println();
      }

      // \w --matches one word character
      // equal to -- a-z, 0-9, A-z and underScore
      public static void chekword()
      {
        System.out.println("A".matches("\\w"));//true
        System.out.println("9".matches("\\w"));//true
        System.out.println("@".matches("\\w"));//false
        System.out.println("_".matches("\\w"));//true
        System.out.println(" ".matches("\\w"));//false
        System.out.println();
      }

      // \D-- matches anything except digits
      public static void checkNondigits()
      {
        System.out.println("A".matches("\\D"));//true
        System.out.println("s".matches("\\D"));//true
        System.out.println(" ".matches("\\D"));//true
        System.out.println();
      }

      // \s-- matches one white space
      public static void checkSapce()
      {
        System.out.println(" ".matches("\\s"));//true
        System.out.println("A".matches("\\s"));//false
        System.out.println("@".matches("\\s"));//false
        System.out.println();
      }

      // \S -- matches any non white space
      public static void checkNonSpace()
      {
        System.out.println("A".matches("\\S"));//true
        System.out.println(" ".matches("\\S"));//false
        System.out.println("".matches("\\S"));//false
        System.out.println();
      }

      // \W -- mactches speacial character(non word chars)
      public static void checkNonwords()
      {
        System.out.println("@".matches("\\W"));//true
        System.out.println("#".matches("\\W"));//true
        System.out.println("A".matches("\\W"));//false
        System.out.println();
      }

      //Quantifiers Matches
      // star operator
      public  static  void starQuant()
      {
        String s1 = "abcbbaac";
        String s2 = "";
        String s3 = "abc";
        String s4 = "aabb123a1b3aa";

        System.out.println(s1.matches("[abc]*"));//true
        System.out.println(s2.matches("[abc]*"));//true
        System.out.println(s3.matches("[abc]*"));//true
        System.out.println(s4.matches("[abc]*"));//false
        System.out.println();
      }

      // plus Operater
      public static void plusQuant()
      {
        String s1 = " abcbc";
        String s2 = "";
        String s3 = "abc";
        String s4 = "aabb123a1b3aa";

        System.out.println(s1.matches("[abc]+"));//false-- beacse spac eis there
        System.out.println(s2.matches("[abc]+"));//false -- one are more
        System.out.println(s3.matches("[abc]+"));//true
        System.out.println(s4.matches("[abc]+"));//false
        System.out.println();

      }

      //exact count - {count}
      public static void exactCountQuant()
      {
        String s1 = "abc";
        String s2 = "ab";
        String s3 = "abcc";

        System.out.println(s1.matches("[abc]{3}"));//true
        System.out.println(s2.matches("[abc]{3}"));//false
        System.out.println(s3.matches("[abc]{3}"));//false
        System.out.println();

      }

      //{min,max}
      public static void minmaxQuant()
      {
        String s1 = "abccba";
        String s2 = "ab";
        String s3 = "abccbaaa";

        System.out.println(s1.matches("[abc]{3,7}"));//true
        System.out.println(s2.matches("[abc]{3,7}"));//false
        System.out.println(s3.matches("[abc]{3,7}"));//false
        System.out.println();
      }

      //{n,} — At least n times
      public static void atleastonetimesQuant()
      {
        System.out.println("12345678".matches("[0-9]{5,}"));
        //here altleat 5 characters are required
      }

      // ? -- 0 or 1
      public static void qstnMarkQuant()
      {
        String s1 = "ac";
        String s2 = "abc";
        String s3 = "abbc";

        //it will check no character or single character 
        // it check which character has ? 
        System.out.println(s1.matches("ab?c"));//false
        System.out.println(s2.matches("ab?c"));//true
        System.out.println(s3.matches("ab?c"));//false -- because here two b is there
        System.out.println();
      }
}
