Crea la clase Empleado con los atributos privados nombre, salario y departamento, sus getters y un constructor que los inicialice. Como son privados, las subclases solo pueden leerlos mediante los getters. 
•	Gerente extiende Empleado y añade bono. Añade el método calcu-larSalarioTotal(), que devuelve el salario más el bono. 
•	Desarrollador extiende Empleado y añade lenguajeProgramacion. 
•	Cada clase tiene su mostrarInformacion(), y las subclases llaman a la de Empleado con super. 
Clase de prueba: TestEmpleado. Anota en un comentario qué cambiaría en Gerente si los atributos de Empleado fueran protected en lugar de private. 
