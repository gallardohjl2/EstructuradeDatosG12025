package mx.edu.uttt.matrices;

import javax.swing.*;

public class OperacionesMatrices {
    private double [][] m;

    public OperacionesMatrices(int numFilas, int numColumnas){
        if(validarTamanio(numFilas) && validarTamanio(numColumnas)){
            m = new double[numFilas][numColumnas];
        }else{
            m = new double[2][2];
        }
    }

    private boolean validarTamanio (int tamanio){
        return tamanio > 0;
    }

    public double [][] getM(){
        return this.m;
    }

    public void setM( double [][] m){
        if (!(m.length == this.m.length &&
                m[0].length == this.m[0].length))
            return;

        for (int i = 0; i < this.m.length  ; i++) {
            for (int j = 0; j < this.m[i].length ; j++) {
                this.m[i][j] = m[i][j];
            }
        }
    }

    private boolean validarCuadrada (){
        return this.m.length == this.m[m.length-1].length;
    }

    public double sumarDiagonal() throws Exception{

        if(!validarCuadrada())
           throw new Exception("La Matriz no es cuadrada");

       int i = 0;
       double suma = 0.0;
       while(i<m.length){
           for (int j = 0; j < m[i].length ; j++) {
               if(i==j)
                   suma+= m[i][j];
           }
           i++;
       }

       return suma;
    }

    public double sumaDiagonal2() throws Exception{

        if(!validarCuadrada())
            throw new Exception("La Matriz no es cuadrada");

        double suma = 0.0;

        for (int i = 0; i <this.m.length; i++) {
            suma+=m[i][i];
        }

        return suma;
    }

   public double sumarDiagonalInversa() throws Exception{

       if(!validarCuadrada())
           throw new Exception("La Matriz no es cuadrada");

        double suma = 0.0;
        int j = 0;
       for (int i = m.length-1; i >= 0; i--) {
            suma+=m[i][j];
            j++;
       }

       return suma;
   }

   public double sumarDiagonalInversa2()throws Exception{
       if(!validarCuadrada())
           throw new Exception("La Matriz no es cuadrada");

        double suma = 0.0;
        int j=m.length-1;

       for (int i = 0; i <m.length ; i++) {
           suma+=m[i][j-1];
           j--;
       }

       return suma;
   }

    public double sumarDiagonalInversa3() throws Exception{

        if(!validarCuadrada())
            throw new Exception("La Matriz no es cuadrada");

        double suma = 0.0;
        int j = 0;
        for (int i = m.length-1; i >= 0; i--) {
            suma+=m[j][i];
            j++;
        }

        return suma;
    }

    public double sumarDiagonalInversa4() throws Exception{

        if(!validarCuadrada())
            throw new Exception("La Matriz no es cuadrada");

        double suma = 0.0;

        for (int i = m.length-1; i >= 0; i--) {
            suma+=m[i][m.length - 1 -i ];

        }

        return suma;
    }

    public void imprimir(){
        String salida="";
        for(double [] fila: this.m){
            for(double valor: fila){
                salida+= valor + " | ";
            }
            salida+="\n";
        }

        JOptionPane.showMessageDialog(null, salida);
    }

//    public double [] sumarFilas (){
//
//    }
//
//    public double [] sumarColumnas(){
//
//    }
//
//    public String imprimirSumaColumnasFilas(){
//
//    }
//
//    public void sumarMatrices (double [][] m1, double [][] m2){
//
//    }
//
//    public void restarMatrices (double [][] m1, double [][] m2) {
//
//    }
//
//    public void multiplicarMatrices (double [][] m1, double [][] m2) {
//
//    }
//
//    public void calcularTranspuesta (){
//
//    }


}
