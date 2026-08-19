public class disciplinaGraduacao extends disciplina{
    int nota = 0;

    @Override
    public void determinarResultado(){
        if(this.nota >= 7){
            this.resultado = "Aprovado";
        }
        else{
            this.resultado = "Reprovado";
        }
    }
    

}