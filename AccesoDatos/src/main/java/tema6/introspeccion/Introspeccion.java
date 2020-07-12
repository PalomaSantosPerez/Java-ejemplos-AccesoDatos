package main.java.tema6.introspeccion;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class Introspeccion {
	
	public static void main(String[]args) {
		Empleado objetoDeMiClase = new Empleado("lau",4);

		Class<? extends Empleado> objetoDeClassConInfoDeMiClase = objetoDeMiClase.getClass();
		Persona persona = new Persona("Laura");
//		Class p = Class.forName("com.test.introspeccion.Persona");
//		
//		Constructor[] userConstructors = userClass.getConstructors();
//		String nombreClase ="introspeccion.Empleado";
//		try{
//			//Posibilidad de cambiar el nombre de una clase en tiempo de ejecución.
//			cl = Class.forName(nombreClase);
//			System.out.print(persona.getName());
//		} catch(ClassNotFoundException e){
//
//		}
//		
//		Empleado empleado = new Empleado("Gomez");
//		Field empleadoField= empleado.getDeclaredField("nombre");
//
//		String nombreAtributo = empleadoField.getName();
//		Object tipoAtributo = empleadoField.getType();


	}
}
