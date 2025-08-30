package actividad3;

// Clase abstracta
abstract class Empleado {
    protected String nombre;
    protected double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public abstract double calcularPago();

    public String getNombre() {
        return nombre;
    }
}

// Clases específicas
class Gerente extends Empleado {
    public Gerente(String nombre, double salario) {
        super(nombre, salario);
    }

    @Override
    public double calcularPago() {
        return salario + 1000; // Bono para gerente
    }
}

class Desarrollador extends Empleado {
    public Desarrollador(String nombre, double salario) {
        super(nombre, salario);
    }

    @Override
    public double calcularPago() {
        return salario; // Sin bono
    }
}

class Practicante extends Empleado {
    public Practicante(String nombre, double salario) {
        super(nombre, salario);
    }

    @Override
    public double calcularPago() {
        return salario * 0.5; // Pago reducido para practicantes
    }
}

// Clase para guardar en BD
class EmpleadoRepository {
    public void guardar(Empleado empleado) {
        System.out.println("Guardando empleado " + empleado.getNombre() + " en la base de datos...");
    }
}

// Clase para generar reportes
class ReporteEmpleado {
    public void generar(Empleado empleado) {
        System.out.println("Generando reporte para el empleado " + empleado.getNombre() + "...");
    }
}

// Clase principal de gestión
class SistemaGestionEmpleados {
    private EmpleadoRepository repositorio;
    private ReporteEmpleado reportes;

    public SistemaGestionEmpleados(EmpleadoRepository repositorio, ReporteEmpleado reportes) {
        this.repositorio = repositorio;
        this.reportes = reportes;
    }

    public void procesarEmpleado(Empleado empleado) {
        double pago = empleado.calcularPago();
        System.out.println("Pago calculado: " + pago);
        repositorio.guardar(empleado);
        reportes.generar(empleado);
    }
}

// Clase Main (corregida)
public class Main {
    public static void main(String[] args) {
        Empleado gerente = new Gerente("Juan", 5000);
        Empleado desarrollador = new Desarrollador("Ana", 3000);
        Empleado practicante = new Practicante("Luis", 1000);

        EmpleadoRepository repo = new EmpleadoRepository();
        ReporteEmpleado report = new ReporteEmpleado();
        SistemaGestionEmpleados sistema = new SistemaGestionEmpleados(repo, report);

        sistema.procesarEmpleado(gerente);
        sistema.procesarEmpleado(desarrollador);
        sistema.procesarEmpleado(practicante);
    }
}
