package tarea5daa;

public class Tarea5DAA {

    public static void main(String[] args) {
        
        int[] numeros = {-9, 3, 5, -2, 9, -7, 4, 8, 6};
        int productoMax = Integer.MIN_VALUE;
        int num1 = 0;
        int num2 = 0;
        
        for (int i = 0; i < numeros.length; i++) {
            for (int j = i + 1; j < numeros.length; j++) {
                int producto = numeros[i] * numeros[j];
                
                if(producto > productoMax){
                    productoMax = producto;
                    num1 = numeros[i];
                    num2 = numeros[j];
                }  
            }
        }
        System.out.println("El producto maximo es: " + productoMax);
        System.out.println("Los numeros que dan ese producto son: " + num1 + " y " + num2);                
    } 
}
