/** 7 - 1 */
public class Main {
    public static void main(String[] args) {
        HyperHero superHero = new HyperHero("Minato");
        SuperHero hero = new SuperHero("Asaka");
        Hero hyperHero = new SuperHero("Sugawara");
        
        hyperHero = hero;

        System.out.println("----- superHero attack-----");
        superHero.attack();

        System.out.println("----- hyperHero attack-----");
        hyperHero.attack();

        System.out.println("----- superHero heal-----");
        superHero.heal();
        
        System.out.println("----- hyperHero heal-----");
        hyperHero.heal();
    }
}







/** 3 - 3 */
// public class Main {
//     public static void main(String[] args) {
//         int a = 1;
//         int[] array = {1, 2, 3};
//         print(a, array);
//         System.out.println(a);
//         System.out.println(array[0]);
//     }
//     public static void print(int a, int[] array) {
//         a = 10;
//         array[0] = 10;
//     }
// }




/** 2 - 2 */
// public class Main {
//     public static void main(String[] args) {
//         String[] fruits = {"strawberry", "peach", "Pear", "grape", "muscat", "apple", "tangerin", "banana", "mango", "melon"};

//         for ( int i = 0; i < fruits.length; i += 2 ) {
//             System.out.println(fruits[i++]+ ", ");
//         }
//     }
// }




/** 1 - 3 */
// public class Main {
//     public static void main(String[] args) {
//         int itemCounter = 0;
//         int money = 150;
//         switch ( money ) {
//             case 200:
//                 System.out.println("Monster evergy");
//                 itemCounter++;
//                 break;
//             case 150 + 10:
//                 System.out.println("Coke");
//                 itemCounter++;
//             case 130:
//                 System.out.println("Green tea");
//                 itemCounter++;
//                 break;
//             case 150:
//                 System.out.println("Momo water");
//                 itemCounter++;
//                 default:
//                 System.out.println("Charge your money");
//                 itemCounter = 0;

//             case 110:
//                 System.out.println("Water");
//                 itemCounter++;
//         }
//         System.out.println("itemCounter" + itemCounter);
//     }
// }




/** 1 - 1  */
// public class Main {
//     public static void main(String[] args) throws Exception {
//         boolean b = false;
        
//         if ( b == true ) {
//             System.out.println(false);
//         } else {
//             System.out.println(true);
//         }
//     }
// }
