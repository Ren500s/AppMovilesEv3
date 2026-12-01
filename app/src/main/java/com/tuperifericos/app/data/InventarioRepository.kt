package com.tuperifericos.app.data
import com.tuperifericos.app.model.*
import com.tuperifericos.app.data.remote.RetrofitService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
class InventarioRepository {
 private val api=RetrofitService.inventario
 val productos=MutableStateFlow<List<Producto>>(emptyList())
 val movimientos=MutableStateFlow<List<Movimiento>>(emptyList())
 suspend fun iniciarSesion(usuario:String,clave:String):Usuario? = try { RetrofitService.usuarios.login(mapOf("usuario" to usuario,"clave" to clave)) } catch(e:HttpException){if(e.code()==401)null else throw e}
 suspend fun refrescar(){productos.value=api.productos(); movimientos.value=api.movimientos()}
 suspend fun cargarDatosDeEjemploSiVacio(){api.inicializar(MockData.productos);refrescar()}
 fun historial(id:String?)=movimientos.map { lista -> lista.filter { id==null || it.productoId==id } }
 suspend fun registrarMovimiento(m:Movimiento):Int {val saldo=api.registrar(m);refrescar();return saldo}
 suspend fun guardar(p:Producto){if(p.id.isBlank())api.crear(p) else api.editar(p.id,p);refrescar()}
 suspend fun eliminar(id:String){api.eliminar(id);refrescar()}
 suspend fun dolar()=RetrofitService.indicadores.consultar().dolar.valor
}
