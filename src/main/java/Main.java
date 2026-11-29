public class Main {
    public static void main(String[] args) {
        Modulo[] modulos = new Modulo[5];
        modulos[0] = new Modulo("Autenticación", "Java", 100, true);
        modulos[1] = new Modulo("Inventario", "Java", 75, false);
        modulos[2] = new Modulo("Reportes", "Java", 40, false);
        modulos[3] = new Modulo("Pagos", "Java", 90, true);
        modulos[4] = new Modulo("Notificaciones", "Java", 20, false);

        AnalizadorProyecto analizador = new AnalizadorProyecto(modulos);

        System.out.println(analizador.listarModulos());
        System.out.println("Módulos terminados: " + analizador.contarTerminados());
        System.out.println("Progreso promedio: " + analizador.calcularProgresoPromedio());

        Modulo encontrado = analizador.buscarModulo("Autenticación");
        if (encontrado != null) {
            System.out.println("Encontrado: " + encontrado.mostrarInformacion());
        } else {
            System.out.println("Módulo no encontrado");
        }

        Modulo inexistente = analizador.buscarModulo("Ventas");
        if (inexistente != null) {
            System.out.println("Encontrado: " + inexistente.mostrarInformacion());
        } else {
            System.out.println("Módulo no encontrado");
        }
    }
}