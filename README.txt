Proyecto Ant de NetBeans: File > Open Project > carpeta MisionesEspaciales.
Clase principal: controlador.MainApp
Requiere JavaFX (agregar los .jar de javafx-sdk/lib en Libraries y en
Run > VM Options: --module-path "ruta/javafx-sdk/lib" --add-modules javafx.controls,javafx.fxml).

Estructura
----------
  src/entidades      -> Agencia, MisionEspecial (abstracta), MisionTripulada,
                        MisionNoTripulada, TipoDispositivo
  src/controlador    -> MainApp, ControladorMisiones, vista_misiones.fxml
  src/persistencia   -> CargadorAgencias (lee agencias.json),
                        GestorMisiones (guarda en misiones.bin)
  src/excepciones    -> MisionExistenteException

Archivos (en la carpeta del proyecto)
-------------------------------------
  agencias.json                   -> agencias que se cargan en el combo
  misiones.bin                    -> se guarda en cada alta / modificación / baja
  misiones_alto_presupuesto.txt   -> misiones de más de 100 millones USD

La vista vista_misiones.fxml se puede abrir con Scene Builder.
