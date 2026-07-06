public class Main {

        public static void main(String[] args) {
                // Variables -
                //    String name = "Punit";
                //    String name2 = name;
                //    int age = 22;
                //    boolean bool = true;
                //    float f = 3.14F;
                //    double d = 1.74;
                //
                //    System.out.println(name);
                //    System.out.println(age);
                //    System.out.println(bool);
                //    System.out.println(f);
                //    System.out.println(d);
                //    System.out.println(name2);

                //    Data Types -
                byte age = 19;
                int phone = 787714577;
                long phone2 = 7877145775999999999L;
                float pi = 3.149898198998989988989899898989898989899898889899898989898989898989998F;
                char ch = '@';
                boolean isAdult = age >= 18 ? true : false;

//          System.out.println(age);
//          System.out.println(phone);
//          System.out.println(phone2);
//          System.out.println(pi);
//          System.out.println(ch);
//          System.out.println(isAdult);

                // String methods -
                String name = "Punit";
                String name2 = "Virat Kohli";
                String n1 = name.concat(name2);

//          System.out.println(n1);
//          System.out.println(name.charAt(name.length() - 1));
//          System.out.println(name2.toLowerCase().replace("v", "B"));
//          System.out.println(name2.substring(0, 5));

//          Arrays -
//                int[] marks = new int[30, 20, 30]; // not works
//                int[] marks = new int[3];
//                int[] marks = {30, 20, 30};
//                int[] marks = new int[]{101, 102};
//
//                char[] chars = new char[2];
//                System.out.println(chars[1]);

//          2D arrays -
                int[][] finalMarks = {{101, 102, 103}, {10, 20, 30}};
                System.out.println(finalMarks[3][2]);

        }
}