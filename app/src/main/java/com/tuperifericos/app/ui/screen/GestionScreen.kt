package com.tuperifericos.app.ui.screen
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tuperifericos.app.model.*
import com.tuperifericos.app.viewmodel.TuPerifericosViewModel
@Composable fun GestionScreen(vm:TuPerifericosViewModel, volver:()->Unit){
 val productos by vm.productos.collectAsState()
 var seleccionado by remember { mutableStateOf<Producto?>(null) }
 var nombre by remember { mutableStateOf("") }; var codigo by remember { mutableStateOf("") }; var ubicacion by remember { mutableStateOf("") }
 Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
 Button(onClick=volver){Text("Volver")}; Text("Gestión de productos",style=MaterialTheme.typography.headlineSmall)
 OutlinedTextField(nombre,{nombre=it},label={Text("Nombre")}); OutlinedTextField(codigo,{codigo=it},label={Text("Código")}); OutlinedTextField(ubicacion,{ubicacion=it},label={Text("Ubicación")})
 Button(enabled=nombre.isNotBlank()&&codigo.isNotBlank(),onClick={vm.guardarProducto(seleccionado?.copy(nombre=nombre,codigo=codigo,ubicacion=ubicacion)?:Producto("",codigo,nombre,"",CategoriaProducto.OTRO,UnidadMedida.UNIDAD,0,0,ubicacion));seleccionado=null;nombre="";codigo="";ubicacion=""}){Text(if(seleccionado==null)"Crear" else "Actualizar")}
 TextButton(onClick={seleccionado=null;nombre="";codigo="";ubicacion=""}){Text("Nuevo / limpiar")}
 productos.forEach { p -> Card(Modifier.fillMaxWidth()){Column(Modifier.padding(8.dp)){Text(p.nombre+" · "+p.codigo);Row{TextButton(onClick={seleccionado=p;nombre=p.nombre;codigo=p.codigo;ubicacion=p.ubicacion}){Text("Editar")};TextButton(onClick={vm.eliminarProducto(p.id)}){Text("Eliminar")}}}} }
 }
}
