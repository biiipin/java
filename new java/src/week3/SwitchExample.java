package week3;

public class SwitchExample {
    public static void main(String[] args) {
        // switch statement
        String day = "sunday";
//
//            switch (day){
//                case "sunday":
//                    System.out.println("6 AM");
//                    break;
//                case "monday":
//                    System.out.println("5 AM");
//                    break;
//                case "tuesday":
//                    System.out.println("7 AM");
//                    break;
//                default:
//                    System.out.println("8 AM");
//            }
//        switch (day){
//            case "sunday"-> System.out.println("6 AM");
//            case "monday" -> System.out.println("5 AM");
//            case "tuesday"-> System.out.println("7 AM");
//            default -> System.out.println("8 AM");
//        }

        String result = "";
//        switch (day){
//            case "sunday"-> result="6 AM";
//            case "monday" -> result="5 AM";
//            case "tuesday"-> result="7 AM";
//            default -> result="8 AM";
//        }
//        System.out.println(result);
//    }

        String wakeupDay = "sunday";
        String res = switch (wakeupDay) {
            case "sunday" -> "6 AM";
            case "tuesday" -> "7 AM";
            default -> "8 AM";
        };
        System.out.println(res);
    }
}
