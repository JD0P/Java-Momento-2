package com.example;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            menu();
            int opcion = scanner.nextInt();

            if (opcion == 0) {
                break;
            }

            switch (opcion) {
                case 1:
                    ejercicio1();
                    break;
                case 2:
                    ejercicio2();
                    break;
                case 3:
                    ejercicio3();
                    break;
                case 4:
                    ejercicio4();
                    break;
                case 5:
                    ejercicio5();
                    break;
                case 6:
                    ejercicio6();
                    break;
                case 7:
                    ejercicio7();
                    break;
                case 8:
                    ejercicio8();
                    break;
                case 9:
                    ejercicio9();
                    break;
                case 10:
                    ejercicio10();
                    break;
                default:
                    System.out.println("Opción Inválida");
            }

        }
        System.out.println("Fin del programa");
        scanner.close();
    }

    public static void menu() {
        System.out.println("--------------------------------");
        System.out.println("Bienvenido a la aplicación de la semana 10");
        System.out.println("1. Ejercicio 1");
        System.out.println("2. Ejercicio 2");
        System.out.println("3. Ejercicio 3");
        System.out.println("4. Ejercicio 4");
        System.out.println("5. Ejercicio 5");
        System.out.println("6. Ejercicio 6");
        System.out.println("7. Ejercicio 7");
        System.out.println("8. Ejercicio 8");
        System.out.println("9. Ejercicio 9");
        System.out.println("10. Ejercicio 10");
        System.out.println("0. para salir");
        System.out.println("Selecciona una opción: ");
        System.out.println("--------------------------------");
    }

    public static void ejercicio1() {
        System.out.println("Ejercicio 1: Calculadora de descuentos en Tienda");

        // 1. Pedir datos al usuario
        System.out.print("Ingrese la cantidad de productos: ");
        int cantidad = scanner.nextInt();

        System.out.print("Ingrese el precio por producto: ");
        double precio = scanner.nextDouble();

        // 2. Calcular el total sin descuento
        double total = cantidad * precio;

        // 3. Aplicar descuento por cantidad
        double descuento = 0;

        if (cantidad > 20) {
            descuento = 0.20;
        } else if (cantidad > 10) {
            descuento = 0.15;
        } else if (cantidad > 5) {
            descuento = 0.10;
        }

        double totalConDescuento = total - (total * descuento);

        // 4. Descuento adicional si supera $100,000
        if (totalConDescuento > 100000) {
            totalConDescuento = totalConDescuento - (totalConDescuento * 0.05);
        }

        // 5. Mostrar el resultado
        System.out.printf("El total a pagar es: $%.2f\n", totalConDescuento);

        // Fin del ejercicio
        System.out.println("Ejercicio 1 terminado. Volviendo al menú...\n");

    }

    public static void ejercicio2() {
        System.out.println("Ejercicio 2");

        // 1. Pedir datos al usuario
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();

        System.out.print("Ingrese sus ingresos mensuales: ");
        int ingresos = scanner.nextInt();

        System.out.print("Ingrese sus gastos mensuales: ");
        int gastos = scanner.nextInt();

        // 2. Verificar condiciones
        boolean cumpleIngresos = ingresos >= 2000000;
        boolean cumpleEdad = edad >= 18 && edad <= 65;
        boolean cumpleGastos = gastos <= ingresos * 0.70;

        // 3. Evaluar si cumple todo
        if (cumpleIngresos && cumpleEdad && cumpleGastos) {
            int montoCredito = ingresos * 5;
            System.out.println("Crédito APROBADO por: " + montoCredito);
        } else {
            System.out.println("Crédito NO APROBADO. No cumple con los requisitos");
        }

    }

    public static void ejercicio3() {
        System.out.println("Ejercicio 3");

        // 1. Crear frutas con su inventario inicial
        String[] frutas = { "Manzanas", "Bananos", "Naranjas" };
        int[] inventario = { 30, 25, 40 }; // unidades iniciales

        // 2. Simular 7 días
        for (int dia = 1; dia <= 7; dia++) {
            System.out.println("Día " + dia + ":");

            // Por cada fruta, simular ventas
            for (int i = 0; i < frutas.length; i++) {
                // Generar una cantidad aleatoria de ventas (entre 1 y 15)
                int ventas = (int) (Math.random() * 15 + 1);
                inventario[i] -= ventas;

                System.out.printf("  - %s: Vendidas %d unidades. ", frutas[i], ventas);

                // Revisar si hay que reponer
                if (inventario[i] < 10) {
                    System.out.print("→ Inventario bajo, se piden 50 unidades. ");
                    inventario[i] += 50;
                }

                System.out.printf("Inventario actual: %d unidades.\n", inventario[i]);
            }

            System.out.println(); // espacio entre días
        }

        // 3. Mostrar inventario final
        System.out.println("=== Inventario final después de la semana ===");
        for (int i = 0; i < frutas.length; i++) {
            System.out.printf("%s: %d unidades\n", frutas[i], inventario[i]);
        }

        System.out.println("\nEjercicio 3 terminado. Volviendo al menú...\n");
    }

    public static void ejercicio4() {
        System.out.println("Ejercicio 4");

        // 1. Tiempos base
        double bus = 20;
        double metro = 15;
        double caminar = 10;

        // 2. Preguntar condiciones
        System.out.print("¿Hay tráfico pesado? (s/n): ");
        char trafico = scanner.next().toLowerCase().charAt(0);

        System.out.print("¿Está lloviendo? (s/n): ");
        char lluvia = scanner.next().toLowerCase().charAt(0);

        // 3. Aplicar condiciones
        if (trafico == 's') {
            bus = bus + (bus * 0.5); // +50%
        }

        if (lluvia == 's') {
            caminar = caminar * 2; // +100%
        }

        // 4. Calcular tiempo total
        double tiempoTotal = bus + metro + caminar;

        // 5. Mostrar resultados
        System.out.printf("\nTiempo total del viaje: %.1f minutos\n", tiempoTotal);
        System.out.println("Detalle:");
        System.out.printf("  - Bus: %.1f min\n", bus);
        System.out.printf("  - Metro: %.1f min\n", metro);
        System.out.printf("  - Caminar: %.1f min\n", caminar);

        System.out.println("\nEjercicio 4 terminado. Volviendo al menú...\n");
    }

    public static void ejercicio5() {
        System.out.println("Ejercicio 5");

        // 1. Datos iniciales
        String[] vuelos = { "AV101", "LA202", "VH303", "CM404", "IB505" };
        int[] retrasos = new int[5]; // minutos de retraso
        String[] estados = new String[5];

        // 2. Preguntar condición climática
        System.out.print("¿Hay mal clima? (s/n): ");
        char clima = scanner.next().toLowerCase().charAt(0);
        boolean malClima = (clima == 's');

        // 3. Simular retrasos o cancelaciones
        for (int i = 0; i < vuelos.length; i++) {
            // Retraso base aleatorio entre 0 y 40 minutos
            retrasos[i] = (int) (Math.random() * 41);

            // Si hay mal clima, sumar 30 minutos a todos los vuelos
            if (malClima) {
                retrasos[i] += 30;
            }

            // Posibilidad del 10% de cancelación
            int chanceCancelado = (int) (Math.random() * 10); // 0-9
            if (chanceCancelado == 0) {
                estados[i] = "Cancelado";
                retrasos[i] = 0;
            } else if (retrasos[i] > 15) {
                estados[i] = "Retrasado (" + retrasos[i] + " min)";
            } else {
                estados[i] = "A tiempo";
            }
        }

        // 4. Mostrar resultados
        System.out.println("\n--- ESTADO DE VUELOS DEL DÍA ---");
        for (int i = 0; i < vuelos.length; i++) {
            System.out.printf("Vuelo %s → %s\n", vuelos[i], estados[i]);
        }

        System.out.println("\nEjercicio 5 terminado. Volviendo al menú...\n");
    }

    public static void ejercicio6() {
        System.out.println("Ejercicio 6");

        // 1. Definir tiempo máximo de trabajo diario
        final int TIEMPO_MAX = 480; // minutos = 8 horas

        // 2. Mostrar opciones de zona
        System.out.println("Seleccione la zona de trabajo:");
        System.out.println("1. Centro (30 min por entrega)");
        System.out.println("2. Periferia (45 min por entrega)");
        System.out.println("3. Rural (60 min por entrega)");
        System.out.print("Opción: ");

        int opcion = scanner.nextInt();
        int tiempoPorEntrega;

        // 3. Asignar tiempo según la zona
        switch (opcion) {
            case 1:
                tiempoPorEntrega = 30;
                break;
            case 2:
                tiempoPorEntrega = 45;
                break;
            case 3:
                tiempoPorEntrega = 60;
                break;
            default:
                System.out.println("Zona no válida. Volviendo al menú...\n");
                return;
        }

        // 4. Calcular cuántas entregas puede hacer
        int entregas = TIEMPO_MAX / tiempoPorEntrega;
        int tiempoUsado = entregas * tiempoPorEntrega;
        int tiempoRestante = TIEMPO_MAX - tiempoUsado;

        // 5. Mostrar resultados
        System.out.println("\nResultados del cálculo:");
        System.out.printf("Tiempo por entrega: %d minutos\n", tiempoPorEntrega);
        System.out.printf("Entregas posibles: %d\n", entregas);
        System.out.printf("Tiempo total utilizado: %d minutos\n", tiempoUsado);
        System.out.printf("Tiempo libre restante: %d minutos\n", tiempoRestante);

        System.out.println("\nEjercicio 6 terminado. Volviendo al menú...\n");
    }

    public static void ejercicio7() {
        System.out.println("Ejercicio 7");
        // 1. Calorías por minuto
        final int CARDIO = 10;
        final int PESAS = 8;
        final int YOGA = 5;

        // 2. Pedir tiempo dedicado a cada ejercicio
        System.out.print("Ingrese los minutos de cardio: ");
        int minCardio = scanner.nextInt();

        System.out.print("Ingrese los minutos de pesas: ");
        int minPesas = scanner.nextInt();

        System.out.print("Ingrese los minutos de yoga: ");
        int minYoga = scanner.nextInt();

        // 3. Calcular calorías totales
        int caloriasCardio = minCardio * CARDIO;
        int caloriasPesas = minPesas * PESAS;
        int caloriasYoga = minYoga * YOGA;

        int caloriasTotales = caloriasCardio + caloriasPesas + caloriasYoga;

        // 4. Verificar si gana bono
        int puntos = 0;
        if (caloriasTotales > 500) {
            puntos = 50;
        }

        // 5. Mostrar resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.printf("Calorías por Cardio: %d\n", caloriasCardio);
        System.out.printf("Calorías por Pesas: %d\n", caloriasPesas);
        System.out.printf("Calorías por Yoga: %d\n", caloriasYoga);
        System.out.printf("Calorías Totales: %d\n", caloriasTotales);
        System.out.printf("Puntos ganados: %d\n", puntos);

        System.out.println("\nEjercicio 7 terminado. Volviendo al menú...\n");
    }

    public static void ejercicio8() {
        System.out.println("Ejercicio 8");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Paciente #" + i);

            // Datos del paciente
            System.out.print("Ingrese la temperatura (°C): ");
            double temperatura = scanner.nextDouble();

            System.out.print("Ingrese la presión sistólica (máxima): ");
            int presionSistolica = scanner.nextInt();

            System.out.print("Ingrese la presión diastólica (mínima): ");
            int presionDiastolica = scanner.nextInt();

            System.out.print("Ingrese nivel de dolor (1 a 10): ");
            int dolor = scanner.nextInt();

            String clasificacion;

            // Criterio de urgencia
            boolean urgente = (temperatura > 38.5) ||
                    (presionSistolica > 140 || presionDiastolica > 90) ||
                    (dolor >= 8);

            boolean prioritario = (temperatura >= 37 && temperatura <= 38.5) ||
                    (presionSistolica >= 120 && presionSistolica <= 140) ||
                    (presionDiastolica >= 80 && presionDiastolica <= 90) ||
                    (dolor >= 5 && dolor <= 7);

            if (urgente) {
                clasificacion = "URGENTE";
            } else if (prioritario) {
                clasificacion = "PRIORITARIO";
            } else {
                clasificacion = "NORMAL";
            }

            // Mostrar resultados
            System.out.println("Clasificación del paciente #" + i + ": " + clasificacion + "\n");
        }

        System.out.println("Todos los pacientes han sido clasificados.\nVolviendo al menú...\n");

    }

    public static void ejercicio9() {
        System.out.println("Ejercicio 9");

        for (int i = 1; i <= 3; i++) {
            System.out.println("Estudiante #" + i);

            // Ingresar notas
            System.out.print("Ingrese nota de parciales (0-5): ");
            double parciales = scanner.nextDouble();

            System.out.print("Ingrese nota del proyecto final (0-5): ");
            double proyecto = scanner.nextDouble();

            System.out.print("Ingrese nota de participación (0-5): ");
            double participacion = scanner.nextDouble();

            // Calcular promedio ponderado
            double promedio = (parciales * 0.3) + (proyecto * 0.4) + (participacion * 0.3);

            // Determinar resultado
            String resultado;
            if (promedio >= 4.0) {
                resultado = "APROBADO";
            } else if (promedio >= 3.5) {
                resultado = "SUPLETORIO";
            } else {
                resultado = "REPROBADO";
            }

            // Mostrar resultados
            System.out.printf("Promedio final: %.2f → %s\n\n", promedio, resultado);
        }

        System.out.println("Todos los estudiantes han sido evaluados.\nVolviendo al menú...\n");
    }

    public static void ejercicio10() {
        System.out.println("Ejercicio 10");

        for (int dia = 1; dia <= 7; dia++) {
            System.out.println("Día " + dia);

            // Ingresar datos del día
            System.out.print("Ingrese la temperatura (°C): ");
            double temperatura = scanner.nextDouble();

            System.out.print("Ingrese la humedad del suelo (%): ");
            double humedad = scanner.nextDouble();

            System.out.print("¿Llovió en las últimas 24 horas? (true/false): ");
            boolean llovio = scanner.nextBoolean();

            // Determinar duración del riego
            int minutosRiego = 0;

            if (llovio) {
                minutosRiego = 0; // No se activa si llovió
            } else if (humedad < 30) {
                minutosRiego = 60;
            } else if (temperatura > 25 && humedad < 50) {
                minutosRiego = 30;
            }

            // Mostrar resultado
            if (minutosRiego == 0) {
                System.out.println("No se activa el riego hoy.\n");
            } else {
                System.out.println("Riego activado por " + minutosRiego + " minutos.\n");
            }
        }

        System.out.println("Simulación de la semana completada.\nVolviendo al menú...\n");
    }

}
