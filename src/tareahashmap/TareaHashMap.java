package tareahashmap;

import java.util.HashMap;

public class TareaHashMap {
    public static void main(String[] args) {
        // 1. Crear el mapa con valores iniciales
        HashMap<String, Object> informacionPersonal = new HashMap<>();
        informacionPersonal.put("nombre", "Juan Pérez");
        informacionPersonal.put("edad", 25);
        informacionPersonal.put("ciudad", "Quito");

        // 2. Acceder y modificar valores
        informacionPersonal.put("ciudad", "Guayaquil"); // cambia la ciudad
        informacionPersonal.put("profesion", "Ingeniero de Software"); // agrega profesión

        // 3. Verificar existencia de clave "telefono"
        if (!informacionPersonal.containsKey("telefono")) {
            informacionPersonal.putIfAbsent("telefono", "0999999999");
        }

        // 4. Eliminar la clave "edad"
        informacionPersonal.remove("edad");

        // 5. Imprimir resultado final
        System.out.println("Contenido final del HashMap:");
        System.out.println(informacionPersonal);
    }
}
