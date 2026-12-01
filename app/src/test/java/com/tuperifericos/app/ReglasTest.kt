package com.tuperifericos.app
import com.tuperifericos.app.model.Reglas
import org.junit.Test
import org.junit.Assert.*
class ReglasTest {
 @Test fun ingreso(){assertTrue(Reglas.cantidadValida(5,false,0))}
 @Test fun cero(){assertFalse(Reglas.cantidadValida(0,false,0))}
 @Test fun negativo(){assertFalse(Reglas.cantidadValida(-1,false,0))}
 @Test fun nulo(){assertFalse(Reglas.cantidadValida(null,false,0))}
 @Test fun salidaValida(){assertTrue(Reglas.cantidadValida(5,true,5))}
 @Test fun salidaExcesiva(){assertFalse(Reglas.cantidadValida(6,true,5))}
}
