import java.util.Scanner;

public class recursosHumanos {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        String usuarioSistema = "admin";
        String contrasenaSistema = "rabanitosEmpresa09_";
        int maxIntentos = 3;
        int intentoLog = 1;
        boolean accesoCorrecto = false;

        int maxEmpleados = 10;
        int totalEmpleados = 0;

        int totalActivos = 0;
        int totalBajas = 0;
        int produccionActivos = 0;
        int almacenActivos = 0;
        int administracionActivos = 0;
        double totalNomina = 0;

        String[] numeros = new String[maxEmpleados];
        String[] nombres = new String[maxEmpleados];
        String[] puestos = new String[maxEmpleados];
        String[] departamentos = new String[maxEmpleados];
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado"};

        double[] sueldosHora = new double[maxEmpleados];
        boolean[] activos = new boolean[maxEmpleados];
        double[] pagos = new double[maxEmpleados];
        double[][] horas = new double[maxEmpleados][6];

        while (intentoLog <= maxIntentos && !accesoCorrecto) {
            System.out.print("\nUSUARIO: ");
            String usuarioIngresado = teclado.nextLine();
            System.out.print("CONTRASEÑA: ");
            String contrasenaIngresada = teclado.nextLine();

            if (usuarioIngresado.equals(usuarioSistema) && contrasenaIngresada.equals(contrasenaSistema)) {
                accesoCorrecto = true;
            } else {
                System.err.println("USUARIO O CONTRASEÑA INCORRECTOS. ");
                System.err.println("INTENTOS RESTANTES: " + (maxIntentos - intentoLog));
                intentoLog++;
            }
        }

        if (!accesoCorrecto) {
            System.out.println("¡DEMASIADOS INTENTOS, TU SOLICITUD FUE RECHAZADA!.");
        } else {
            System.out.println("ACCEDISTE AL SISTEMA.");

            String opcion;
            do {
                System.out.println("\n.......... RABANNITO'S - RECURSOS HUMANOS ..........");
                System.out.println("\n1) ALTA DE EMPLEADO");
                System.out.println("2) CONSULTA GENERAL");
                System.out.println("3) BÚSQUEDA INDIVIDUAL");
                System.out.println("4) MODIFICAR EMPLEADO Y SUS DATOS");
                System.out.println("5) DAR DE BAJA A UN EMPLEADO");
                System.out.println("6) CAPTURA DE HORAS");
                System.out.println("7) RECIBO DE NÓMINAS");
                System.out.println("8) SALIR DEL SISTEMA");
                System.out.print("\nElige una opción: ");
                opcion = teclado.nextLine().trim();

                switch (opcion) {

                    case "1": {
                        if (totalEmpleados >= maxEmpleados) {
                            System.err.println("ERROR: YA NO HAY ESPACIO PARA MÁS EMPLEADOS...");
                        } else {
                            String numero = "";
                            boolean valido = false;
                            while (!valido) {
                                System.out.print("NÚMERO DE EMPLEADO: ");
                                numero = teclado.nextLine().trim();
                                valido = true;

                                if (numero.length() == 0) {
                                    System.err.println("ERROR: EL CAMPO ES OBLIGATORIO.");
                                    valido = false;
                                } else {
                                    for (int i = 0; i < numero.length(); i++) {
                                        char c = numero.charAt(i);
                                        if (c < '0' || c > '9') {
                                            valido = false;
                                        }
                                    }
                                    if (!valido) {
                                        System.err.println("ERROR: SOLO SE PERMITEN NÚMEROS.");
                                    } else {
                                        for (int i = 0; i < totalEmpleados; i++) {
                                            if (numeros[i].equals(numero)) {
                                                valido = false;
                                            }
                                        }
                                        if (!valido) {
                                            System.err.println("ERROR: ESE NÚMERO YA EXISTE...");
                                        }
                                    }
                                }
                            }

                            String nombre = "";
                            while (nombre.length() == 0) {
                                System.out.print("NOMBRE COMPLETO: ");
                                nombre = teclado.nextLine().trim();
                                if (nombre.length() == 0) {
                                    System.err.println("ERROR: NO PUEDE QUEDAR VACÍO.");
                                }
                            }

                            String puesto = "";
                            while (puesto.length() == 0) {
                                System.out.print("PUESTO: ");
                                puesto = teclado.nextLine().trim();
                                if (puesto.length() == 0) {
                                    System.err.println("ERROR: EL CAMPO ES OBLIGATORIO.");
                                }
                            }

                            String departamento = "";
                            while (departamento.length() == 0) {
                                System.out.println("\nDEPARTAMENTO: ");
                                System.out.println("1. PRODUCCIÓN ");
                                System.out.println("2. ALMACÉN");
                                System.out.println("3. ADMINISTRACIÓN");
                                System.out.print("\nELIGE UNA OPCIÓN DEL 1 AL 3: ");
                                String d = teclado.nextLine().trim();
                                if (d.equals("1")) {
                                    departamento = "PRODUCCIÓN";
                                } else if (d.equals("2")) {
                                    departamento = "ALMACÉN";
                                } else if (d.equals("3")) {
                                    departamento = "ADMINISTRACIÓN";
                                } else {
                                    System.err.println("ERROR: OPCIÓN NO VÁLIDA.");
                                }
                            }

                            double sueldo = 0; // Corregido: reiniciado por cada alta
                            while (sueldo <= 0) {
                                System.out.print("\nSUELDO POR HORA: ");
                                try {
                                    sueldo = Double.parseDouble(teclado.nextLine().trim());
                                    if (sueldo <= 0) {
                                        System.err.println("ERROR: DEBE SER MAYOR QUE 0.");
                                    }
                                } catch (NumberFormatException e) {
                                    System.err.println("ERROR: ESCRIBE UN NÚMERO VÁLIDO.");
                                }
                            }

                            numeros[totalEmpleados] = numero;
                            nombres[totalEmpleados] = nombre;
                            puestos[totalEmpleados] = puesto;
                            departamentos[totalEmpleados] = departamento;
                            sueldosHora[totalEmpleados] = sueldo;
                            activos[totalEmpleados] = true;
                            totalEmpleados++;

                            System.out.println("EMPLEADO REGISTRADO CORRECTAMENTE!");
                        }
                        break;
                    }

                    case "2": {
                        int mostrados = 0;
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (activos[i]) {
                                System.out.println("\nNUM. EMPLEADO: " + numeros[i]);
                                System.out.println("NOMBRE:       " + nombres[i]);
                                System.out.println("PUESTO:       " + puestos[i]);
                                System.out.println("DEPARTAMENTO: " + departamentos[i]);
                                System.out.printf("SUELDO POR HORA:  $%.2f%n", sueldosHora[i]);
                                System.out.println("----------------------------------");
                                mostrados++;
                            }
                        }
                        if (mostrados == 0) {
                            System.err.println("ERROR: NO HAY EMPLEADOS REGISTRADOS...");
                        }
                        break;
                    }

                    case "3": {
                        System.out.print("\nNÚMERO DE EMPLEADO PARA SU BÚSQUEDA: ");
                        String buscado = teclado.nextLine().trim();
                        int posicionEmpleado = -1;
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (numeros[i].equals(buscado) && activos[i]) {
                                posicionEmpleado = i;
                            }
                        }
                        if (posicionEmpleado == -1) {
                            System.err.println("ERROR: NO SE ENCONTRÓ EL EMPLEADO...");
                        } else {
                            System.out.println("\nNUM. EMPLEADO: " + numeros[posicionEmpleado]);
                            System.out.println("NOMBRE:       " + nombres[posicionEmpleado]);
                            System.out.println("PUESTO:       " + puestos[posicionEmpleado]);
                            System.out.println("DEPARTAMENTO: " + departamentos[posicionEmpleado]);
                            System.out.printf("SUELDO POR HORA:  $%.2f%n", sueldosHora[posicionEmpleado]);
                            System.out.println("----------------------------------");
                        }
                        break;
                    }

                    case "4": {
                        System.out.print("\nNÚMERO DE EMPLEADO A MODIFICAR: ");
                        String buscado = teclado.nextLine().trim();
                        int posicionEmpleado = -1;
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (numeros[i].equals(buscado) && activos[i]) {
                                posicionEmpleado = i;
                            }
                        }
                        if (posicionEmpleado == -1) {
                            System.err.println("ERROR: NO SE ENCONTRÓ EL EMPLEADO...");
                        } else {
                            System.out.println("MODIFICACIÓN A: " + nombres[posicionEmpleado]
                                    + " (EL NÚMERO DE EMPLEADO ES ÚNICO Y NO PUEDE CAMBIAR).");

                            String nombre = "";
                            while (nombre.length() == 0) {
                                System.out.print("INGRESA EL NUEVO NOMBRE COMPLETO: ");
                                nombre = teclado.nextLine().trim();
                                if (nombre.length() == 0) {
                                    System.err.println("ERROR: EL CAMPO ES OBLIGATORIO.");
                                }
                            }

                            String puesto = "";
                            while (puesto.length() == 0) {
                                System.out.print("PUESTO: ");
                                puesto = teclado.nextLine().trim();
                                if (puesto.length() == 0) {
                                    System.err.println("ERROR: EL CAMPO ES OBLIGATORIO.");
                                }
                            }

                            String departamento = "";
                            while (departamento.length() == 0) {
                                System.out.println("\nDEPARTAMENTO: ");
                                System.out.println("1. PRODUCCIÓN ");
                                System.out.println("2. ALMACÉN");
                                System.out.println("3. ADMINISTRACIÓN");
                                System.out.print("\nELIGE UNA OPCIÓN DEL 1 AL 3: ");
                                String d = teclado.nextLine().trim();

                                if (d.equals("1")) {
                                    departamento = "PRODUCCIÓN";
                                } else if (d.equals("2")) {
                                    departamento = "ALMACÉN";
                                } else if (d.equals("3")) {
                                    departamento = "ADMINISTRACIÓN";
                                } else {
                                    System.err.println("ERROR: OPCIÓN NO VÁLIDA.");
                                }
                            }

                            double sueldo = 0; // Corregido: reiniciado por cada modificación
                            while (sueldo <= 0) {
                                System.out.print("SUELDO ACTUALIZADO POR HORA: ");
                                try {
                                    sueldo = Double.parseDouble(teclado.nextLine().trim());
                                    if (sueldo <= 0) {
                                        System.err.println("ERROR: DEBE SER MAYOR QUE 0.");
                                    }
                                } catch (NumberFormatException e) {
                                    System.err.println("ERROR: ESCRIBE UN NÚMERO VÁLIDO.");
                                }
                            }

                            nombres[posicionEmpleado] = nombre;
                            puestos[posicionEmpleado] = puesto;
                            departamentos[posicionEmpleado] = departamento;
                            sueldosHora[posicionEmpleado] = sueldo;

                            double horasActuales = 0; // Corregido: reiniciado para el recálculo
                            for (int d = 0; d < 6; d++) {
                                horasActuales += horas[posicionEmpleado][d];
                            }
                            pagos[posicionEmpleado] = horasActuales * sueldo;

                            System.out.println("DATOS ACTUALIZADOS CON ÉXITO.");
                        }
                        break;
                    }

                    case "5": {
                        System.out.print("\nNÚMERO DE EMPLEADO A DAR DE BAJA: ");
                        String buscado = teclado.nextLine().trim();
                        int posicionEmpleado = -1;
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (numeros[i].equals(buscado) && activos[i]) {
                                posicionEmpleado = i;
                            }
                        }
                        if (posicionEmpleado == -1) {
                            System.err.println("ERROR: NO SE ENCONTRÓ EL EMPLEADO...");
                        } else {
                            String confirmarRespuestas = "";
                            while (!confirmarRespuestas.equals("S") && !confirmarRespuestas.equals("N")) {
                                System.out.print("¿SEGURO QUE DESEAS DAR DE BAJA A " + nombres[posicionEmpleado] + "? (S/N): ");
                                confirmarRespuestas = teclado.nextLine().trim().toUpperCase();
                                if (!confirmarRespuestas.equals("S") && !confirmarRespuestas.equals("N")) {
                                    System.err.println("ERROR: ESCRIBE S PARA SÍ O N PARA NO.");
                                }
                            }
                            if (confirmarRespuestas.equals("S")) {
                                activos[posicionEmpleado] = false;
                                System.out.println("EMPLEADO DADO DE BAJA CON ÉXITO.");
                            } else {
                                System.out.println("BAJA CANCELADA.");
                            }
                        }
                        break;
                    }

                    case "6": {
                        System.out.print("\nNÚMERO DE EMPLEADO PARA CAPTURAR HORAS: ");
                        String buscado = teclado.nextLine().trim();
                        int posicionEmpleado = -1;
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (numeros[i].equals(buscado) && activos[i]) {
                                posicionEmpleado = i;
                            }
                        }
                        if (posicionEmpleado == -1) {
                            System.err.println("ERROR: NO SE ENCONTRÓ EL EMPLEADO...");
                        } else {
                            System.out.println("\nCAPTURA DE HORAS DE: " + nombres[posicionEmpleado]);
                            double sumaHoras = 0; // Corregido: reiniciado por cada captura

                            for (int d = 0; d < 6; d++) {
                                double h = -1;
                                while (h < 0 || h > 24) {
                                    System.out.print(dias[d].toUpperCase() + " (0 A 24 HORAS): ");
                                    try {
                                        h = Double.parseDouble(teclado.nextLine().trim());
                                        if (h < 0 || h > 24) {
                                            System.err.println("ERROR: LAS HORAS DEBEN ESTAR ENTRE 0 Y 24.");
                                        }
                                    } catch (NumberFormatException e) {
                                        h = -1;
                                        System.err.println("ERROR: ESCRIBE UN NÚMERO VÁLIDO.");
                                    }
                                }
                                horas[posicionEmpleado][d] = h;
                                sumaHoras += h;
                            }
                            pagos[posicionEmpleado] = sumaHoras * sueldosHora[posicionEmpleado];
                            System.out.println("HORAS REGISTRADAS CON ÉXITO.");
                        }
                        break;
                    }

                    case "7": {
                        System.out.print("\nNÚMERO DE EMPLEADO PARA SU RECIBO: ");
                        String buscado = teclado.nextLine().trim();
                        int posicionEmpleado = -1;
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (numeros[i].equals(buscado) && activos[i]) {
                                posicionEmpleado = i;
                            }
                        }
                        if (posicionEmpleado == -1) {
                            System.err.println("ERROR: NO SE ENCONTRÓ EL EMPLEADO...");
                        } else {
                            double totalHoras = 0;
                            for (int d = 0; d < 6; d++) {
                                totalHoras = totalHoras + horas[posicionEmpleado][d];
                            }

                            if (totalHoras == 0) {
                                System.err.println("ERROR: ESTE EMPLEADO NO TIENE HORAS CAPTURADAS.");
                            } else {
                                double sueldoSemanal = totalHoras * sueldosHora[posicionEmpleado];
                                pagos[posicionEmpleado] = sueldoSemanal;

                                System.out.println("\n========== RABANNITO'S - RECIBO DE NÓMINA ==========");
                                System.out.println("NUM. EMPLEADO: " + numeros[posicionEmpleado]);
                                System.out.println("NOMBRE:        " + nombres[posicionEmpleado]);
                                System.out.println("PUESTO:        " + puestos[posicionEmpleado]);
                                System.out.println("DEPARTAMENTO:  " + departamentos[posicionEmpleado]);
                                System.out.println("......................................................");
                                for (int d = 0; d < 6; d++) {
                                    System.out.println(dias[d].toUpperCase() + ": " + horas[posicionEmpleado][d] + " HRS");
                                }
                                System.out.println("\n..............................................");
                                System.out.println("TOTAL DE HORAS:  " + totalHoras);
                                System.out.printf("SUELDO POR HORA: $%.2f%n", sueldosHora[posicionEmpleado]);
                                System.out.printf("SUELDO SEMANAL:  $%.2f%n", sueldoSemanal);
                                System.out.println("======================================================");
                            }
                        }
                        break;
                    }

                    case "8": {
                        for (int i = 0; i < totalEmpleados; i++) {
                            if (activos[i]) {
                                totalActivos++;
                                totalNomina = totalNomina + pagos[i]; // Corregido: solo suma activos
                                if (departamentos[i].equals("PRODUCCIÓN")) {
                                    produccionActivos++;
                                } else if (departamentos[i].equals("ALMACÉN")) {
                                    almacenActivos++;
                                } else {
                                    administracionActivos++;
                                }
                            } else {
                                totalBajas++;
                            }
                        }

                        System.out.println("\n========== ESTADÍSTICAS DE LA SESIÓN ==========");
                        System.out.println("EMPLEADOS REGISTRADOS:       " + totalEmpleados);
                        System.out.println("EMPLEADOS ACTIVOS:           " + totalActivos);
                        System.out.println("EMPLEADOS DADOS DE BAJA:     " + totalBajas);
                        System.out.printf("TOTAL PAGADO EN NÓMINA:      $%.2f%n", totalNomina);
                        System.out.println("DISTRIBUCIÓN POR DEPARTAMENTO (ACTIVOS):");
                        System.out.println("  PRODUCCIÓN:      " + produccionActivos);
                        System.out.println("  ALMACÉN:         " + almacenActivos);
                        System.out.println("  ADMINISTRACIÓN:  " + administracionActivos);
                        System.out.println("===============================================");
                        System.out.println("\nHASTA LUEGO, SESIÓN FINALIZADA.");
                        break;
                    }

                    default: {
                        System.err.println("ERROR: OPCIÓN NO VÁLIDA.");
                    }
                }
            } while (!opcion.equals("8"));
        }
        teclado.close();
    }
}
