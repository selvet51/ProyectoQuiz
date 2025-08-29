public class Pregunta {
    int idPregunta;
    String textoPregunta;

    public Pregunta(int idPregunta, String textoPregunta){
        this.idPregunta = idPregunta;
        this.textoPregunta = textoPregunta;
    }

    public int getIdPregunta() {
        return idPregunta;
    }

    public void setIdPregunta(int idPregunta) {
        this.idPregunta = idPregunta;
    }

    public String getTextoPregunta() {
        return textoPregunta;
    }

    public void setTextoPregunta(String textoPregunta) {
        this.textoPregunta = textoPregunta;
    }

    
}
