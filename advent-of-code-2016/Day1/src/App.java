import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {
        Set<String> visited = new HashSet<>();

        String input = "L1, L5, R1, R3, L4, L5, R5, R1, L2, L2, L3, R4, L2, R3, R1, L2, R5, R3, L4, R4, L3, R3, R3, L2, R1, L3, R2, L1, R4, L2, R4, L4, R5, L3, R1, R1, L1, L3, L2, R1, R3, R2, L1, R4, L4, R2, L189, L4, R5, R3, L1, R47, R4, R1, R3, L3, L3, L2, R70, L1, R4, R185, R5, L4, L5, R4, L1, L4, R5, L3, R2, R3, L5, L3, R5, L1, R5, L4, R1, R2, L2, L5, L2, R4, L3, R5, R1, L5, L4, L3, R4, L3, L4, L1, L5, L5, R5, L5, L2, L1, L2, L4, L1, L2, R3, R1, R1, L2, L5, R2, L3, L5, L4, L2, L1, L2, R3, L1, L4, R3, R3, L2, R5, L1, L3, L3, L3, L5, R5, R1, R2, L3, L2, R4, R1, R1, R3, R4, R3, L3, R3, L5, R2, L2, R4, R5, L4, L3, L1, L5, L1, R1, R2, L1, R3, R4, R5, R2, R3, L2, L1, L5";
        String[] inputArrayString = input.split(", ");

        // Looking north!
        char lookingAt = 'N';
        int x = 0, y = 0;
        visited.add(x+","+y);

        String tmpS;
        boolean founded = false;
        
        for (String string : inputArrayString) {
            lookingAt = changeWhereILook(lookingAt, string.charAt(0));
            switch (lookingAt) {
                case 'N':
                    for (int i = 1; i <= Integer.valueOf(string.substring(1)); i++) {
                        y ++;
                        tmpS = x + "," + y;

                        if (visited.contains(tmpS) && !founded) {
                            System.out.println(tmpS);
                            founded = true;
                        } else {
                            visited.add(tmpS);
                            // System.out.println("Ite: "+ ite + " " +tmpS);
                        }
                    }
                    break;
                case 'E':
                    for (int i = 1; i <= Integer.valueOf(string.substring(1)); i++) {
                        x ++;
                        tmpS = x + "," + y;

                        if (visited.contains(tmpS) && !founded) {
                            System.out.println(tmpS);
                        } else {
                            visited.add(tmpS);
                            // System.out.println("Ite: "+ ite + " " +tmpS);
                        }
                    }
                    break;
                case 'S':
                    for (int i = 1; i <= Integer.valueOf(string.substring(1)); i++) {
                        y --;
                        tmpS = x + "," + y;

                        if (visited.contains(tmpS) && !founded) {
                            System.out.println(tmpS);
                        } else {
                            visited.add(tmpS);
                            // System.out.println("Ite: "+ ite + " " +tmpS);
                        }
                    }
                    break;
                case 'W':
                    for (int i = 1; i <= Integer.valueOf(string.substring(1)); i++) {
                        x --;
                        tmpS = x + "," + y;
                        
                        if (visited.contains(tmpS) && !founded) {
                            System.out.println(tmpS);
                        } else {
                            visited.add(tmpS);
                            // System.out.println("Ite: "+ ite + " " +tmpS);
                        }
                    }
                    break;
                default:
                    System.out.println("Wrong entry LOOKING AT!!!");
                    break;
            }
        }

        System.out.println("Distancia: " + (y + x));
        




        // IMPLEMENTACION 1
        // // Looking north!
        // char lookingAt = 'N';
        
        // int n = 0;
        // int e = 0;
        // int s = 0;
        // int w = 0;       
        
        // for (String string : inputArrayString) {
        //     lookingAt = changeWhereILook(lookingAt, string.charAt(0));
        //     switch (lookingAt) {
        //         case 'N':
        //             n += Integer.valueOf(string.substring(1));
        //             break;
        //         case 'E':
        //             e += Integer.valueOf(string.substring(1));
        //             break;
        //         case 'S':
        //             s += Integer.valueOf(string.substring(1));
        //             break;
        //         case 'W':
        //             w += Integer.valueOf(string.substring(1));
        //             break;
            
        //         default:
        //             System.out.println("Wrong entry LOOKING AT!!!");
        //             break;
        //     }
        // }

        // System.out.println("Distancia: " + (Math.abs(n - s) + Math.abs(w - e)));
    }

    public static char changeWhereILook(char look, char dir) {
        char lookingAt = ' ';
        switch (look) {
            case 'N':
                if (dir == 'R') {
                    lookingAt = 'E';
                }
                if (dir == 'L') {
                    lookingAt = 'W';
                }
                break;
            case 'E':
                if (dir == 'R') {
                    lookingAt = 'S';
                }
                if (dir == 'L') {
                    lookingAt = 'N';
                }
                break;
            case 'S':
                if (dir == 'R') {
                    lookingAt = 'W';
                }
                if (dir == 'L') {
                    lookingAt = 'E';
                }
                break;
            case 'W':
                if (dir == 'R') {
                    lookingAt = 'N';
                }
                if (dir == 'L') {
                    lookingAt = 'S';
                }
                break;
            default:
                System.out.println("Wrong entry LOOK!!!");
                break;
        }
        return lookingAt;
    }

}
