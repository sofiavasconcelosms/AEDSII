public class BubbleSort {
    public void BubbleSort(int[] vetor){
        for(int i=(vetor.length-1);i>0;i--){
            for(int j=0; j<i;j++){
                if(vetor[j]> vetor[j+1]){
                    int temporario = vetor[j];
                    vetor[j]= vetor[j+1];
                    vetor[j+1]= temporario;
                }
            }
        }
    }
}
