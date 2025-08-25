public class SelectionSort {
    public void SelectionSort(int[] vetor){
        
        for(int i=0; i<vetor.length-1;i++){
            int posMenor = vetor[i];
            for(int j=i+1; j< vetor.length; j ++){
                if(vetor[j] > vetor[posMenor]){
                    posMenor = j;
                }                    
            }
            int aux = vetor[i];
            vetor[i]= vetor[posMenor];
            vetor[posMenor]= aux;
        }
    }
}
