import java.util.Scanner;

public class MainCode {
            public static void main(String[] args) throws InterruptedException {
                        Scanner scr = new Scanner(System.in);
                        System.out.println("Hi Welcome to the Temperature convertion");
                        CelsiusToFaranite a = new CelsiusToFaranite();
                        FaraniteToCelsius b = new FaraniteToCelsius();
                        do {
                                    System.out.println("Press \n 1 --> CtoF \n 2 --> FtoC \n\n");
                                    System.out.print("Enter the option: ");
                                    int userInp = scr.nextInt();
                                    if (userInp == 1) {
                                                System.out.print("Enter the Number you need to convert from C to F: ");
                                                int c = scr.nextInt();
                                                System.out.println("The C to F value will be: " + a.cTof(c) + "F");
                                    } else if (userInp == 2) {
                                                System.out.print("Enter the Number you need to convert from F to C: ");
                                                int f = scr.nextInt();
                                                System.out.println("The F to C value will be: " + b.fToc(f) + " C");
                                    }
                                    Thread.sleep(1000);
                                    System.out.print("Do you want to continue (y or n): ");
                                    String inp = scr.next().toLowerCase();
                                    if (inp.equals("n")) {
                                                break;
                                    }
                        } while (true);
                        scr.close();
            }
}
