package mx.edu.uttt.matrices;

import javax.swing.*;

public class AlumnosMaterias {


    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar(){

       double [][] calif = new double[ solicitarTamanio(true)][solicitarTamanio(false)];
       double [] promAl = new double[calif[0].length];
        double [] promCal = new double[calif.length];
       llenarCalif(calif);
       promedioAlumnos(calif, promAl);
       promedioMaterias(calif, promCal);
       imprimir(calif,promAl, promCal);

    }

    public static void llenarCalif (double [][] m){
        for (int i = 0; i <m.length ; i++) {
            for (int j = 0; j <m[i].length; j++) {
                m[i][j] =Math.round(Math.random() * 10.0 * 10.0) / 10.0;
            }
        }
    }

    public static int solicitarTamanio(boolean opcion){
        boolean sentinel = true;
        int numColumnas =0;
        do{


                if(opcion){
                    numColumnas = solicitarValor();

                }else{
                    numColumnas = solicitarValor();

                }

                if(numColumnas > 0){
                    sentinel = false;
                }else{
                    JOptionPane.showMessageDialog(null,
                            "El valor debe ser mayor a cero");
                }

        }while(sentinel);

        return numColumnas;
    }
    public static int solicitarValor(){
        int valor = 0;
        boolean sentinel = true;
        do {
            try {
                valor = Integer.parseInt
                        (JOptionPane.showInputDialog("Introduce el valor"));
                sentinel = false;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "El valor debe ser un número");
            }
        }while(sentinel);

        return valor;
    }



    public static void promedioAlumnos (double [][] m,
                                        double [] prom){

        double suma = 0.0;
        for (int i = 0; i < m.length ; i++) {
            for (int j = 0; j < m[i].length ; j++) {

                suma+= m[i][j];
            }
            prom[i] = suma/m[i].length;
            suma=0.0;
        }



    }

    public static void promedioMaterias (double [][] m,
                                        double [] prom){

        double suma = 0.0;
        for (int i = 0; i < m.length ; i++) {
            for (int j = 0; j < m[i].length ; j++) {
                suma+= m[j][i];
            }
            prom[i] = suma/m.length;
            suma=0.0;
        }


    }


    public static String crearEncabezado ( int tam ){
        String encabe = "";
        for (int i = 0; i < tam ; i++) {
            encabe+= "       "+ "M" + (i+1);
        }

        return encabe;
    }
    public static void imprimir(double m[][],
                                double [] promAl,
                                double [] promCal ){
        String salida = "";
        salida = crearEncabezado(m[0].length) + "\n";

        for (int i = 0; i <m.length ; i++) {

            salida += "A" + (i+1);
            for (int j = 0; j <m[i].length ; j++) {
                salida+=  " | " + m[i][j] + " | ";
            }
            salida+=+ promAl[i]+ "\n";
        }

        for (int i = 0; i <promCal.length ; i++) {
            salida+= promCal[i]+ "  ";
        }


        JOptionPane.showMessageDialog(null, salida);
    }
}
