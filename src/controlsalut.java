import java.time.Year;
import java.util.Scanner;
import java.text.DecimalFormat;

public class controlsalut {
    public static void main(String[] args) {
    Scanner data = new Scanner(System.in);
    DecimalFormat dFormat = new DecimalFormat("#.##");

    // Declara Variables
    char answer;
    boolean program = true;
    String name = "";
    boolean validName;
    int age = 0;
    boolean validAge;
    double weight = 0;
    boolean validWeight;
    String heightInput;
    double height = 0;
    boolean validHeight;
    char modify;
    double calcImc;
    String imcCategory;
    boolean enterData = false;
    
    while (program){

    // --MENU--
    System.out.println("\n--Menu--");
    System.out.println("-Control De Salut-");
    System.out.println("a) Introdueix Dades");
    System.out.println("b) Modifica Dades");
    System.out.println("c) Visualitza Dades");
    System.out.println("d) Sortir");
    System.out.println("\nTria una opció:");
    answer = data.nextLine().charAt(0);

    // Opcions
    switch (answer) {
        case 'a':
        
        System.out.println("\nHas triat l'opció d'introduir dades.");

        // Dada 1: Nom Complet
        validName = false;    
        while (!validName) {
            try {
                System.out.println("Introdueixi el seu nom complet: ");
                name = data.nextLine();
                if (name.isEmpty()) {
                    throw new NullPointerException("Error. El nom complet no pot ser buit.");
                }
                validName = true;
                System.out.println("Nom complet introduit corectament.");

                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
        }

        // Dada 2: Edat
        validAge = false;
        while (!validAge) {
            try {
                System.out.println("Introdueixi la seva Edat: ");
                age = data.nextInt();
                if (age <= 0 || age > 120) {
                    throw new IllegalArgumentException("Error. El nùmero de l'edat no pot ser negatiu ni més gran que 120.");
                }
                validAge = true;
                System.out.println("Edat introduida correctament. ");

                } catch (NumberFormatException e) {
                    System.out.println("Error. El format de l'edat a de ser nummèric.");
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
        }

        // Dada 3: Pes en Kg
        validWeight = false;
        while (!validWeight) {
            try {
                System.out.println("Introdueixi el seu pes en kg: ");
                weight = data.nextDouble();
                if (weight <= 0 || weight > 400) {
                    throw new IllegalArgumentException("Error: El pes ha de ser un decimal positiu i més petit que 400.");
                }
                validWeight = true;
                System.out.println("Pes introduit correctament. ");

                } catch (NumberFormatException e) {
                    System.out.println("Error: El format numèric es invàlid");
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
        }

        // Dada 4: Alçada en m
        validHeight = false;
        while (!validHeight) {
            try{

                data.nextLine(); // Per evitar que no es menji la linea

                System.out.println("Introdueixi la seva alçada en m: ");
                heightInput = data.nextLine().replace(',','.');
                height = Double.parseDouble(heightInput);
                    if (height < 0.5 || height > 2.5) {
                        throw new IllegalArgumentException("Error. L'alaçada ha de ser entre 0.5 m i 2.5 m");
                    }
                    validHeight = true;
                    System.out.println("L'alçada s'ha introduit correctament");

                    } catch (NumberFormatException e) {
                    System.out.println("Error. El fomrat nùmeric es invàlid");
                    } catch (Exception e) {
                    System.out.println(e.getMessage());
                    }
        }
        
    enterData = true;    
    break;
        case 'b':
        if (!enterData) {
            System.out.println("Error. Primer has d'introduir dades.");
            break;
        }
        System.out.println("\nHas triat l'opció de modificar dades.");

        // Menu modificació de dades
        System.out.println("\n--Menu--");
        System.out.println("a) Modificar el nom complet");
        System.out.println("b) Modificar l'edat");
        System.out.println("c) Modificar el pes");
        System.out.println("d) Modificar l'altura");
        System.out.println("\nTria una opció:");
        modify = data.nextLine().charAt(0);

        switch (modify) {
            case 'a':
                // Modificar: Nom
                System.out.println("Has triat l'opció de modificar el nom.");
                validName = false;    
                while (!validName) {
                try {
                    System.out.println("Introdueixi el seu nom complet: ");
                    name = data.nextLine();
                    if (name.isEmpty()) {
                        throw new NullPointerException("Error. El nom complet no pot ser buit.");
                    }

                    validName = true;
                    System.out.println("Nom complet introduit corectament.");

                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }     

            case 'b':

                // Modificar: Edat
                System.out.println("Has triat l'opció de modificar l'edat");
                validAge = false;
                while (!validAge) {
                try {
                    System.out.println("Introdueixi la seva Edat: ");
                    age = data.nextInt();
                    if (age <= 0 || age > 120) {
                        throw new IllegalArgumentException("Error. El nùmero de l'edat no pot ser negatiu ni més gran que 120.");
                    }

                    validAge = true;
                    System.out.println("Edat introduida correctament.");

                    } catch (NumberFormatException e) {
                        System.out.println("Error. El format de l'edat a de ser nummèric.");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }

            case 'c':

                // Moodificar: Pes
                System.out.println("Has triat l'opcio de modificar el pes");
                validWeight = false;
                while (!validWeight) {
                try {
                    System.out.println("Introdueixi el seu pes en kg: ");
                    weight = data.nextDouble();
                    if (weight <= 0 || weight > 400) {
                        throw new IllegalArgumentException("Error: El pes ha de ser un decimal positiu i més petit que 400.");
                    }

                    validWeight = true;
                    System.out.println("Pes introduit correctament. ");

                    } catch (NumberFormatException e) {
                        System.out.println("Error: El format numèric es invàlid");
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }

            case 'd':

                // Modificar: Altura
                System.out.println("Has triat l'opció de modificar l'altura");
                validHeight = false;
                while (!validHeight) {
                try{
                    data.nextLine(); // Es menja la linea
                    System.out.println("Introdueixi la seva alçada en m: ");
                    heightInput = data.nextLine().replace(',','.');
                    height = Double.parseDouble(heightInput);
                    if (height < 0.5 || height > 2.5) {
                        throw new IllegalArgumentException("Error. L'alaçada ha de ser entre 0.5 m i 2.5 m");
                    }

                    validHeight = true;
                    System.out.println("L'alçada s'ha introduit correctament");

                    } catch (NumberFormatException e) {
                    System.out.println("Error. El fomrat nùmeric es invàlid");
                    } catch (Exception e) {
                    System.out.println(e.getMessage());
                    }
                }
            }

    break;

        case 'c':
        if (!enterData) {
            System.out.println("Error. Primer has d'introduir dades.");
            break;
        }

        System.out.println("Has triat l'opció de visualitzar dades.");

        // Càlcul IMC
        calcImc = weight / (height * height);
        imcCategory = "";
        if (calcImc < 18.5) {
            imcCategory = "pes baix";
        } else if (calcImc < 25) {
            imcCategory = "pes normal";
        } else if (calcImc <30) {
            imcCategory = "sobrepès";
        } else {
            imcCategory = "obesitat";
        }

        // Càlcul freqüència cardíaca
        int fcMax = 220 - age;
        int min = (int) Math.round(fcMax * 0.5);
        int max = (int) Math.round(fcMax * 0.85);

        // Aigua recomenada
        double  water = (weight * 35) / 1000;

        // Any neixement
        int actualYear = Year.now().getValue();
        int birthDate = actualYear - age;

        // Imprimir dades
        System.out.println("Hola " + name + "!");
        System.out.println("Edat: " + age + " anys | Pes: " + dFormat.format(weight) + "kg | Alçada: " + dFormat.format(height) + "m ");
        System.out.println("IMC: " + dFormat.format(calcImc) + "(" + imcCategory  + ")");
        System.out.println("FC màxima estimada: " + fcMax + " bpm");
        System.out.println("Zona FC objectiu: " + min + " - " + max + " bpm");
        System.out.println("Aigua recomenada: " + dFormat.format(water) + " L/dia");
        System.out.println("Any de neixement aproximat: " + birthDate);

    break;
        case 'd':
        program = false;
        System.out.println("Has triat sortir del programa");
    default:
        System.out.println("Operació no vàlida. Si us plau trieu una opció.");
    }
    }

    data.close();
    
}
}
