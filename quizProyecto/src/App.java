public class App {
    public static void main(String[] args){
        System.out.println("INICIO DE PROGRAMA\n");
        System.out.println("Hola Mundo");
        Pregunta pregunta1 = new Pregunta(1,"Como estas?");
        System.out.println(pregunta1.getTextoPregunta());

        System.out.println("\nFIN DEL PROGRAMA");
    }
}
