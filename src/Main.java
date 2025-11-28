import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class PerfilUsuario implements Serializable {
    private String nombre;
    private List<String> emails;

    // Primer constructor vacío
    public PerfilUsuario() {

    }

    // Segundo constructor (En la imagen aparece duplicado, lo cual daría error real)
    public PerfilUsuario() {
        this.emails = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<String> getEmails() {
        return emails;
    }

    public void setEmails(List<String> emails) {
        this.emails = emails;
    }
}//respuesta C




// 2. class Feline { }
class Feline {

}

// 3. public class BarnCat2 extends Feline {
public class BarnCat2 extends Feline {
    // 4. public static void main(String[] args) {
    public static void main(String[] args) {
        // 5. Feline ff = new Feline();
        Feline ff = new Feline();
        // 6. BarnCat2 b = new BarnCat2();
        BarnCat2 b = new BarnCat2();

        // 7. // insert code here
        // --- Opción C (CORRECTA) insertada aquí ---
        if (b instanceof Feline) {
            System.out.print("3 ");
        }
    }
    // 8. }
}
// 9. }

/*

// A. if (b instanceof ff) System.out.print("1 ");
//    ERROR: 'ff' es una variable de objeto, no una Clase.

// B. if (b.instanceof(ff)) System.out.print("2 ");
//    ERROR: 'instanceof' no es un método.

// C. if (b instanceof Feline) System.out.print("3 ");
//    CORRECTO: Sintaxis válida y la condición es TRUE por herencia.

// D. if (b instanceOf Feline) System.out.print("4 ");
//    ERROR: 'instanceof' es sensible a mayúsculas y debe ser todo minúscula.

// E. if (b.instanceof(Feline)) System.out.print("5 ");
//    ERROR: 'instanceof' no es un método.

*/
//respuesta C



class Material {
    Material(String s) {
        System.out.print("M:" + s + " ");
    }
}

class Base extends Material {
    Base() {
        super("A"); // llamada explícita al constructor de Material
        System.out.print("B:0 ");
    }
}

class Mezcla extends Base {
    Mezcla(int i) {
        // llamada implícita a super() (Base()) al inicio
        System.out.print("X:" + i + " ");
    }
}

public class TestHerencia {
    public static void main(String[] args) {
        new Mezcla(5);
    }
}
//respuesta correcta M:A B:0 X:5




public class LoopScopeTest {
    public static void main(String[] args) {
        String result = "";
        int val = 5;

        for (int i = 0; i < 3; i++) {
            if (i == 1) {
                // Punto 1: Post-incremento
                int loopVar = val++;
                result += "A" + loopVar + " ";
            }

            if (i == 2) {
                // Punto 2: Pre-incremento
                int loopVar = ++val;
                result += "B" + loopVar + " ";
                break; // Salida del ciclo
            }
        }

        System.out.println(result + "ValFinal:" + val);
    }
}
//La salida exacta es: A5 B7 ValFinal:7.




public class Choosy {
    public static void main(String[] args) {
        String result = "";
        int x = 7, y = 8;

        if (x == 3) {
            result += "1";
        } else if (x > 9) {
            result += "2";
        } else if (y < 9) {
            result += "3";
        } else if (x == 7) {
            result += "4";
        } else {
            result += "5";
        }

        System.out.println(result);
    }
}
//respuesta 3






public class Encuestadora {

    private static List<Persona> listaEncuestas = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        do {
            try {
                System.out.println("1. Registrar | 2. Mostrar | 3. Salir");
                String input = scanner.nextLine();
                opcion = Integer.parseInt(input);

                switch (opcion) {
                    case 1: registrarEncuesta(); break;
                    case 2: mostrarResultados(); break;
                    case 3: System.out.println("Saliendo..."); break;
                    default: System.out.println("Opción inválida");
                }
            } catch (Exception e) {
                opcion = 0;
            }
        } while (opcion != 3);
    }

    // 1. Clase Persona
    static class Persona {
        private String nombre;
        private int puntaje;

        public Persona(String nombre, int puntaje) {
            this.nombre = nombre;
            this.puntaje = puntaje;
        }

        public String getNombre() { return nombre; }
        public int getPuntaje() { return puntaje; }

        @Override
        public String toString() {
            return "Nombre: " + nombre + " | Puntaje: " + puntaje;
        }
    }

    // 2. Método Registrar
    public static void registrarEncuesta() {
        try {
            System.out.print("Ingrese nombre: ");
            String nombre = scanner.nextLine();

            // Requerimiento: Nombres en mayúscula
            if (nombre != null) {
                nombre = nombre.toUpperCase();
            }

            System.out.print("Ingrese puntaje (1-5): ");
            int puntaje = Integer.parseInt(scanner.nextLine());

            if (puntaje < 1 || puntaje > 5) {
                System.out.println("Error: El puntaje debe ser entre 1 y 5.");
                return;
            }

            listaEncuestas.add(new Persona(nombre, puntaje));
            System.out.println("Encuesta registrada.");

        } catch (NumberFormatException e) {
            System.out.println("Error: Ingrese un número válido.");
        }
    }

    // 3. Método Mostrar
    public static void mostrarResultados() {
        System.out.println("Resultados:");
        if (listaEncuestas.isEmpty()) {
            System.out.println("No hay encuestas.");
        } else {
            for (Persona p : listaEncuestas) {
                System.out.println(p);
            }
        }
    }
}


public class Bunnies {
    static int count = 0;

    Bunnies() {
        while (count < 10)
            new Bunnies(++count);
    }

    Bunnies(int x) {
        super();
    }

    public static void main(String[] args) {
        new Bunnies();
        new Bunnies(count);
        System.out.println(count++);
    }
}
 //respuesta 10



interface IContratoA {
    void procesar();
}

interface IContratoB extends IContratoA {
    default void auditar() {
        System.out.println("Auditoria de B");
    }
}

class Implementacion implements IContratoB {
    @Override
    public void procesar() {
        System.out.println("Procesamiento OK");
    }
}

public class Prueba {
    public static void main(String[] args) {
        IContratoB obj = new Implementacion();

        // LLAMADA 1
        obj.procesar();

        // LLAMADA 2
        obj.auditar();
    }
}
//respuesta B



abstract class Sand {
    Sand() { System.out.print("s "); }
}

class Concrete extends Sand {
    Concrete() { System.out.print("c "); }
    private Concrete(String s) { }
}

public class RediMix extends Concrete {
    RediMix() { System.out.println("r "); }

    public static void main(String[] args) {
        new RediMix();
    }
}
//respuesta SCR


public class Jail {
    private int x = 4;   // ← variable de instancia

    public static void main(String[] args) {
        protected int x = 6;  // ❌ Esto NO está permitido
        new Jail().new Cell().slam();
    }

    class Cell {
        void slam() {
            System.out.println("throw away key " + x);
        }
    }
}


//Compilación falla debido a error en línea 5.