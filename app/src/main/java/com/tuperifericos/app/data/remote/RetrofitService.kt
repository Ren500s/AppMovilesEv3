package com.tuperifericos.app.data.remote
import com.tuperifericos.app.model.*
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*
interface InventarioApi {
 @GET("productos") suspend fun productos(): List<Producto>
 @GET("movimientos") suspend fun movimientos(): List<Movimiento>
 @POST("inicializar") suspend fun inicializar(@Body productos: List<Producto>)
 @POST("productos") suspend fun crear(@Body producto: Producto): Producto
 @PUT("productos/{id}") suspend fun editar(@Path("id") id: String,@Body producto: Producto): Producto
 @DELETE("productos/{id}") suspend fun eliminar(@Path("id") id: String)
 @POST("movimientos") suspend fun registrar(@Body movimiento: Movimiento): Int
}
interface UsuariosApi { @POST("login") suspend fun login(@Body datos: Map<String,String>): Usuario }
data class Indicador(val valor: Double)
data class Indicadores(val dolar: Indicador)
interface IndicadoresApi { @GET("api") suspend fun consultar(): Indicadores }
object RetrofitService {
 private fun retrofit(url:String)=Retrofit.Builder().baseUrl(url).addConverterFactory(GsonConverterFactory.create()).build()
 val inventario=retrofit("http://10.0.2.2:8082/").create(InventarioApi::class.java)
 val usuarios=retrofit("http://10.0.2.2:8081/").create(UsuariosApi::class.java)
 val indicadores=retrofit("https://mindicador.cl/").create(IndicadoresApi::class.java)
}
