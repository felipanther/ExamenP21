# Bitácora de uso de Copilot

Se registran el prompt principal solicitado y dos prompts complementarios redactados para documentar tareas relacionadas con la implementación.

## 1. Interfaz y flujo de atención

**Prompt**

> Crea una interfaz con diferentes pestañas en la cual se pueda registrar el turno y se respete el numero de ficha cuando se asigne un turno ese ya deeb estar ocupado, los turnos son de 9 de la mañana hasta las 4 de la tarde, debe tener validaciones, tambien que ahi se registre el dueño, su nombre su telefno, y el numero de ficha que ya te dije, cuando se registre el dueño ya luego se pueda pasar a registrar el animal, aqui se debe desplegar una lista la cual muestre perro ,gato, conejo y exotico, se registre la edad en años y el peso en kg, que solo acepte valores positivos, tambien si el paciente ya lleva muchos años se le realice el descuento, si el animal es exotico te permita una ocpion que diga derivar a especialista, luego se despliegue una ventana que diga tratamiento y en esa ventana sepueda registarr si fue consulta con vacuna solo vacuna o solo consulta, si el paciente no esta registrado dar alerta de que no existe, para ver la mascota en la pestaña de de tratamiento solo se eliga el dueño y a raiz de eso se desplieguen los ainmales que estan registrados al nomnbre del dueño, al fnal que haya un psetaña que diga informacion del dia, aqui se vea ya cuanto se recaudo al final, cuantas atenciones tuvieron y que animales nomas fueron atendidos, y cuantas vacunas se pusieron en el dia, las fichas 1,2,3,4 ya deben estar cargadas cuando abrimos el programa pero nos debe permiir ingresas mas animalse si as ilo deseamos

**Qué se corrigió o precisó**

- Se usaron turnos fijos de 09:00 a 16:00 como hora de inicio (el último termina a las 17:00), y la ficha se asigna automáticamente al registrar cada mascota.
- Se separaron el registro del dueño y el registro de la mascota, asociando cada paciente al dueño elegido.
- Se añadieron controles para impedir turnos duplicados, pacientes inexistentes, edades negativas y pesos no positivos.
- Se aplicó el descuento únicamente a la consulta y se dejó fuera del registro clínico a los animales exóticos, ofreciendo derivación.

## 2. Organización de clases

**Prompt complementario**

> Organiza las clases Java en paquetes modelo e interfaz. Deja las entidades y la lógica de pacientes, turnos y cobros en modelo, y la ventana y la clase de inicio en interfaz. Actualiza los imports y comprueba que compile.

**Qué se corrigió o precisó**

- Se ubicaron las clases de dominio y gestión en `modelo`, y la interfaz Swing y `Main` en `interfaz`.
- Se corrigieron los nombres de paquete para usar minúsculas y coincidir con las carpetas, y se verificó la compilación conjunta.

## 3. Verificación de cobros y agenda

**Prompt complementario**

> Revisa los cálculos de consulta, descuento por edad, vacunas y recargo para perros de más de 25 kg. Comprueba también que la agenda no permita asignar dos pacientes al mismo turno ni más de un turno al mismo paciente.

**Qué se corrigió o precisó**

- Se validó que el recargo aplique solo a perros de más de 25 kg y que el descuento por edad no afecte al valor de las vacunas.
- Se comprobó el desglose de consulta, vacunas y total, además de la ocupación exclusiva de turnos.
- La información permanece en memoria y se pierde al cerrar el programa; no se añadió persistencia.
