package com.tuperifericos.app.model
object Reglas {
 fun cantidadValida(cantidad:Int?, salida:Boolean, stock:Int):Boolean = cantidad != null && cantidad > 0 && (!salida || cantidad <= stock)
}
