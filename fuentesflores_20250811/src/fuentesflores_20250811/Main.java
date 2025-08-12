/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fuentesflores_20250811;

public class Main {

    // VARIABLES GLOBALES
    public static int horasEnUnDia = 24;
    public static int segundosEnUnaHora = 3600;
    public static int segundoEnUnMinuto = 60;

    public static void main(String[] args) {
        //TODO code application logic here
        
        // VARIABLE LOCAL
        int segundosTotales = 91111;
        //SE ASIGNA EL VALOR DE DIAS A LA VARIABLE
        int dias = calcularDias(segundosTotales);
        //SE ASIGNA EL VALOR DE LOS SEGUNDOS EXCEDENTES O RESTANTES DESPUES DE HABER
        //CALCULANDO DIAS
        int segundosRestantesDespuesDeExtraerDias = obtenerSegundosRestantesDespuesDeExtraerDias(segundosTotales);
        //SE ASIGNA EL VALOR DE LAS HORAS A PARTIR DE LOS SEGUNDOS EXCEDENTES DEL CALCULO DE DIAS
        int horas = calcularHoras(segundosRestantesDespuesDeExtraerDias);
        //SE ASIGNA EL VALOR DE LOS SEGUNDOS EXCEDENTES A PARTIR DEL CALCULO DE LAS HORAS
        int segundosRestantesDespuesDeExtraerHoras = obtenerSegundosRestantesDespuesDeExtraerHoras(segundosRestantesDespuesDeExtraerDias);
        //SE ASIGNA EL VALOR DE LOS MINUTOS A PARTIR DE LOS SEGUNDOS RESTANTES DEL CALCULO DE LAS HORAS
        int minutos = calcularMinutos(segundosRestantesDespuesDeExtraerHoras);
        //LOS SEGUNDOS QUE QUEDAN 
        int segundosFinales = obtenerSegundosRestantesDespuesDeExtraerMinutos(segundosRestantesDespuesDeExtraerHoras);

        System.out.println("Usted ha solicitado calcular los días, horas, minutos y segundos a partir de un número mayor a 86400");
        System.out.println("Usted ha indicado el valor actual de segundos como: " + segundosTotales);
        System.out.println("Días: " + dias);
        System.out.println("Horas: " + horas);
        System.out.println("Minutos: " + minutos);
        System.out.println("Segundos: " + segundosFinales);
    }

    // MODULO CALCULAR DÍAS
    public static int calcularDias(int segundosTotales) {
        return segundosTotales / (horasEnUnDia * segundosEnUnaHora);
    }

    // MODULO CALCULAR EXTRAS DÍAS
    public static int obtenerSegundosRestantesDespuesDeExtraerDias(int segundosTotales) {
        return segundosTotales % (horasEnUnDia * segundosEnUnaHora);
    }

    // MODULO CALCULAR HORAS
    public static int calcularHoras(int segundosRestantes) {
        return segundosRestantes / segundosEnUnaHora;
    }

    public static int obtenerSegundosRestantesDespuesDeExtraerHoras(int segundosRestantes) {
        return segundosRestantes % segundosEnUnaHora;
    }

    public static int calcularMinutos(int segundosRestantes) {
        return segundosRestantes / segundoEnUnMinuto;
    }

    public static int obtenerSegundosRestantesDespuesDeExtraerMinutos(int segundosRestantes) {
        return segundosRestantes % segundoEnUnMinuto;
    }
}