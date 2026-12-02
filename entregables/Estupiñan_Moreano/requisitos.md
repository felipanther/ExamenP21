# Requerimientos del sistema

## Requerimientos funcionales

- **RF01. Inicio del programa:** iniciar la aplicación desde la clase `Main` y mostrar la ventana principal de la clínica con pestañas para acceder a sus funciones.
- **RF02. Datos iniciales:** cargar al iniciar los pacientes de prueba con fichas 1 a 4: Firulais, Misha, Tambor y Rocky.
- **RF03. Registro de dueños:** permitir registrar el nombre y teléfono del dueño. El teléfono se conserva como texto y debe contener entre 7 y 15 dígitos.
- **RF04. Registro de mascotas:** permitir registrar una mascota asociándola con un dueño registrado, con nombre, especie, edad y peso.
- **RF05. Especies admitidas:** permitir el registro de perros, gatos y conejos. Si se selecciona un animal exótico, ofrecer la opción de derivarlo a un especialista; no registrar ese animal como paciente de la clínica.
- **RF06. Validación de datos:** rechazar nombres vacíos, edades negativas, pesos menores o iguales a cero, teléfonos inválidos y valores numéricos con formato incorrecto.
- **RF07. Número de ficha:** asignar automáticamente un número de ficha secuencial a cada paciente nuevo, sin que la persona usuaria lo ingrese manualmente.
- **RF08. Búsqueda de pacientes:** buscar pacientes por número de ficha. Si no existe la ficha indicada, mostrar un aviso y permitir continuar usando la aplicación.
- **RF09. Búsqueda por dueño:** mostrar las mascotas asociadas al dueño seleccionado en la pestaña de tratamiento.
- **RF10. Turnos disponibles:** ofrecer ocho turnos fijos de una hora, desde las 09:00 hasta las 17:00, con inicio a las 09:00, 10:00, 11:00, 12:00, 13:00, 14:00, 15:00 y 16:00.
- **RF11. Asignación de turnos:** permitir asignar un paciente identificado por ficha a un turno libre. Un turno ocupado no se puede asignar nuevamente y un paciente no puede ocupar dos turnos.
- **RF12. Tratamientos:** permitir registrar una atención como solo consulta, solo vacuna o consulta y vacuna. La mascota debe tener un turno asignado y no debe tener ya una atención registrada para ese turno.
- **RF13. Tarifas de consulta:** cobrar $25 por perro, $20 por gato y $18 por conejo. Añadir $5 únicamente a perros que pesen más de 25 kg.
- **RF14. Descuento por edad:** aplicar un descuento del 15% al valor de la consulta de pacientes de 10 años o más. El descuento no se aplica a vacunas.
- **RF15. Vacunas:** cobrar $12 por vacuna y permitir registrar de una a tres vacunas en una atención. No se deben agregar vacunas en la opción de solo consulta.
- **RF16. Desglose del cobro:** mostrar por separado el valor de la consulta, el valor de vacunas y el total, con dos decimales.
- **RF17. Información del día:** mostrar el total recaudado, el número de atenciones realizadas, el número de perros, gatos y conejos atendidos, la cantidad de vacunas aplicadas y los pacientes atendidos.
- **RF18. Ejecución en memoria:** mantener los datos durante la ejecución del programa, sin guardarlos en archivos o bases de datos.

## Fuera de alcance

- Guardar o recuperar información después de cerrar el programa.
- Recordatorios por WhatsApp.
- Servicio de baño y peluquería.
- Facturación electrónica.
- Registrar animales exóticos como pacientes o gestionar su tratamiento; únicamente se ofrece derivarlos a un especialista.
- Administrar varios días de agenda: los turnos y el resumen corresponden a una sola jornada de ejecución.

## Suposiciones de implementación

- La edad puede ser cero; el peso debe ser estrictamente mayor que cero.
- El último turno comienza a las 16:00 y termina a las 17:00.
- Los datos de teléfono del dueño de Tambor corresponden a Carla Vega, utilizando el número proporcionado para ella.
- La interfaz solicita la ficha al asignar un turno; el número lo genera el sistema al registrar la mascota.
