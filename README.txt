Proyecto Ant de NetBeans: File > Open Project > carpeta MisionesEspaciales.
Clase principal: com.misiones.Main
Requiere JavaFX (ver instrucciones en el chat).

Interfaz gráfica con FXML (Scene Builder)
-----------------------------------------
Las ventanas ya no se arman con código: están definidas en archivos FXML
que se pueden abrir y editar visualmente con Scene Builder.

  src/com/misiones/ui/VentanaPrincipal.fxml          -> VentanaPrincipalController
  src/com/misiones/ui/VentanaPresupuestoTotal.fxml   -> VentanaPresupuestoTotalController
  src/com/misiones/ui/VentanaTexto.fxml              -> VentanaTextoController

Para editarlas desde NetBeans: Tools > Options > Java > JavaFX y en
"Scene Builder Home" seleccionar la carpeta de instalación de Scene Builder.
Luego, clic derecho sobre el .fxml > Open (se abre en Scene Builder).

Si se agregan controles nuevos en Scene Builder, asignarles un fx:id
(panel "Code") y declarar el campo con @FXML en el controlador.
Los botones llaman a los métodos del controlador mediante "On Action" (#metodo).

Al compilar con Ant los .fxml se copian junto a las clases, porque
build.classes.excludes sólo excluye **/*.java y **/*.form.
