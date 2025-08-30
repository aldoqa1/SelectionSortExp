

public class Main {
    public static void main(String[] args) {
        
        int[] numbers = new int[]{2, 3, 2, 1, 4, 12, 4, 2, 132, 23};
        
        for(int i=0; i<numbers.length; i++){
 
            int minIdx = i;
            
            //nos aseguramos de comenzar en i para adelante, por que los numeros antes de i ya estan ordenados
            for(int j=i+1; j<numbers.length; j++){
        
                //si el numero de i es mayor que el de j se cambia
                if(numbers[i]>numbers[j]){
                    minIdx = j;            
                }

            }
        
            //si el indexminimo encontrado es diferente al de i (inicial), se encontro un index menor
            if(minIdx != i){
                int aux = numbers[i];
                numbers[i] = numbers[minIdx];
                numbers[minIdx] = aux;
            }

        }
    
        //impresion del arreglo ordenado
        for(int i=0; i<numbers.length; i++){
            System.out.println(numbers[i]);
        }

    }

}