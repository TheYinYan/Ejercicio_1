public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Por favor, introduzca día de la semana y le dire qué asignatura toca a primera ese día: ");
        String diaSemana = System.console().readLine().toLowerCase();
        System.out.printf("""
                Los %s a primera hora tenemos %s
                """,diaSemana,switch(diaSemana){
                case "lunes" -> "Sistema Informatico";
                case "martes" -> "Programación";
                case "miercoles","míercoles" -> "Sistema Informatico";
                case "jueves" -> "IPE 1";
                case "viernes" -> "Base de datos";
                default -> "No hay clase el finde semana";
            }
        );
    }
}
