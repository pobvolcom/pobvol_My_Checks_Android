🌐
**Idioma:** [English](help_en.md) | [Deutsch](help_de.md) | [Español](help_es.md) | [Français](help_fr.md)

<img src="./images/pobvolMyChecksSocialMedia.jpg" width="100%" alt="pobvol My Checks Banner">

# ✅ pobvol My Checks - Ayuda del usuario

<img src="./images/pobvol_my_checks.png" width="100" alt="Logo"> Con la aplicación de Android
**pobvol My Checks**, puede crear de forma rápida y sencilla sus
propias listas de control con puntos de control y preguntas, y posteriormente registrar los
resultados de inspecciones y otras actividades y emitirlos en informes PDF. Todos los datos
registrados se guardan automáticamente en archivos SQL. No es necesario programar complejas
estructuras de datos en bases de datos. Se admiten alemán, inglés, español y francés.
La aplicación es Software Libre y se publica y distribuye como código abierto a través de GitHub.
La aplicación fue desarrollada con Google Android Studio, Gemini y Antigravity.

---

## ✨ Funciones principales

* 📋 **[Panel](#panel)**
  * Pantalla de inicio para acceder a sus listas y datos (registros)
  * Los gráficos de barras muestran el número de sus registros por estado y por mes

* 📋 **[Mis listas de control](#mis-listas-de-control)**
  * Cree rápida y fácilmente sus propias listas (clientes, escaleras, máquinas, inspecciones UVV,
    etc.)
  * Acceso rápido a sus listas mediante categorías (Datos maestros, UVV, Salud, etc.)
  * Filtre sus listas por título y descripción

* 📋 **[Puntos de control / Preguntas](#puntos-de-control--preguntas)**
  * Estructure su lista con ayuda de puntos de control (secciones temáticas)
  * Añada preguntas (campos) con los siguientes tipos de entrada: texto libre, número, fecha, fecha
    y hora, casilla Sí/No, selección única y múltiple de opciones libremente definibles, etiquetas
    NFC, códigos QR, coordenadas GPS, cálculos sencillos y transferencia de datos desde otra lista
  * Defina si las entradas son obligatorias u opcionales y si deben mostrarse en el resumen y en los
    gráficos
  * Configure cómo deben ordenarse los resúmenes
  * Ajuste el orden de los puntos de control y preguntas de forma flexible y sencilla

* 🔍 **[Realizar inspección](#realizar-inspección)**
  * Registre los resultados de inspecciones y otras actividades (añadir y actualizar datos maestros,
    etc.)
  * Una barra de progreso en el encabezado muestra en todo momento cuántas preguntas obligatorias ya
    se han respondido
  * Añada notas por pregunta/campo, inserte bloques de texto predefinidos o adjunte un documento PDF
    (p. ej. recibos)
  * Tome una foto por pregunta/campo o cargue una imagen desde su galería
  * Escanee códigos QR y etiquetas NFC o registre coordenadas GPS
  * Cuando se hayan introducido los datos de todas las preguntas/campos obligatorios, la app crea
    automáticamente un documento PDF y guarda los datos en un archivo SQL

* 🔍 **[Mis registros](#mis-registros)**
  * Revise los datos registrados en documentos PDF con imágenes, comprobantes PDF adjuntos y sellos
    de inspección digitales
  * Firme digitalmente los registros completados y analice los valores numéricos registrados en
    gráficos
  * Filtre los resúmenes por estado de tramitación (En progreso, Completado, Firmado)
  * Busque en los resúmenes por inspector, ubicación, fecha y preguntas/respuestas destacadas
  * Cambie la ordenación de los resúmenes – cuando sea necesario

* 🔗 **[Importación de datos mediante Deep Links](#deep-links)**
  * Inicie la app mediante `pobvolmychecks://fill?...` (o `mychecks://fill?...`)
  * Comience directamente el registro de datos en una lista seleccionada
  * Transfiera datos de inspector, ubicación, fecha, notas y otras preguntas/campos

* 📥 **[Importación de datos desde archivos CSV](#importar-desde-archivos-csv)**
  * Importe datos maestros como clientes, máquinas y escaleras en sus listas para reutilizarlos en
    listas de inspección
  * Importe datos de inspección para crear registros en los que solo tenga que completar los
    resultados de la inspección
  * Guarde archivos CSV en un formato definido en la carpeta de importación
    `Download/pobvolMyChecks/import/`
  * Inicie la app para ejecutar la importación automática de los datos desde los archivos CSV

* 💾 **[Gestión de datos](#gestión-de-datos)**
  * Funcionalidad 100 % sin conexión – no se requiere conexión a Internet
  * La app no transmite datos a servidores externos ni a terceros
  * Cree copias de seguridad locales de su base de datos SQLite e impórtelas cuando sea necesario
  * Utilice la base de datos de demostración incluida con datos de ejemplo para conocer la app

* ⚙️ **[Configuración](#configuración)**
  * Pulse el icono de menú en el panel y seleccione «Configuración». Se abrirá el menú de
    configuración, desde el cual podrá acceder a todos los ajustes.

---

## Panel

El panel es su punto de partida.

<img src="./images/es/dashboard.png" alt="Panel">

Utilice las tarjetas del panel para acceder a sus [Listas de control](#mis-listas-de-control) y
[Registros](#mis-registros):

- **Listas de verificación**: Muestra el número de listas de control y abre la pantalla
  [Mis listas de control](#mis-listas-de-control).

- **Mis registros por estado**: Muestra el número de registros por estado (**Todos**, **Firmado**,
  **Completado**, **En progreso**) en un gráfico de barras con el valor situado directamente sobre
  cada barra. Al pulsar una barra se abre [Mis registros](#mis-registros) filtrado por el estado
  seleccionado; al pulsar el encabezado de la tarjeta se abren todos los registros.

- **Mis registros por mes**: Muestra el número de registros por mes en un gráfico de barras (con el
  valor situado directamente sobre cada barra) para los últimos 6 meses con datos. Si hay registros
  en más de 6 meses, puede desplazarse hacia la izquierda y la derecha deslizando o mediante los
  botones de flecha. Al pulsar una barra de mes se abre [Mis registros](#mis-registros) filtrado por
  el mes seleccionado; al pulsar el encabezado de la tarjeta se abren todos los registros.

A través del icono de menú en la parte superior izquierda se abre un menú con acceso a
- el acuerdo de licencia,
- la [Configuración](#configuración),
- esta ayuda al usuario (en la app, use los iconos de lupa en la esquina superior derecha para
  ajustar el tamaño del texto y toque cualquier captura de pantalla para ampliarla a pantalla
  completa),
- y también puede cerrar la aplicación.

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Mis listas de control

Pulse la tarjeta "Listas de verificación" en el panel para abrir la pantalla correspondiente.

<img src="./images/es/my-checklists.png" alt="Mis listas de control">

---

**Agregar lista de verificación**: Puede crear nuevas listas rápidamente. Pulse el botón **`+`** en
la esquina inferior derecha para abrir el diálogo "Agregar lista de verificación".

<img src="./images/es/add-checklist.png" width="400" alt="Agregar lista de verificación">

Introduzca un título, asigne una categoría y, si lo desea, una breve descripción.

Opcionalmente, en *Copiar preguntas de lista existente* puede tomar directamente los puntos de
control de otra lista como plantilla.

Con el botón "Agregar" se guardará su nueva lista y aparecerá en la vista general.

---

**Buscar listas**: Pulse el icono de búsqueda (🔍) en la barra superior para buscar listas por
título, descripción o categoría.

---

**Filtrar por categoría**: Filtre la lista pulsando sobre una categoría (Salud, UVV, etc.). Al
pulsar en **Todos** se elimina el filtro.

---

**Editar lista**: En una tarjeta, pulse el icono de editar (✏️) para abrir "Editar lista" y ajustar
el título, la categoría y la descripción.

<img src="./images/es/edit-checklist.png" width="400" alt="Editar lista">

---

**Duplicar lista**: En una tarjeta, pulse el icono de copiar (📄) para abrir "Duplicar lista de
control".

<img src="./images/es/copy-checklist.png" width="400" alt="Duplicar lista de control">

Ajuste el título y seleccione **[Duplicar]**.
La nueva lista se creará como copia de la seleccionada y aparecerá en la vista general.

---

**Puntos de control / Preguntas**: En una tarjeta, pulse el icono de pregunta (💬) para abrir la
pantalla "Preguntas de la lista", donde gestiona los puntos de control y preguntas de esa lista.
Más detalles en el capítulo [Puntos de control / Preguntas](#puntos-de-control--preguntas).

---

**Eliminar lista**: En una tarjeta, pulse el icono de eliminar (🗑️) y confirme la eliminación. Al
eliminar una lista se eliminan automáticamente sus preguntas asociadas. Tenga en cuenta que no se
pueden eliminar listas que ya tengan algún registro guardado.

---

**Ver registros y añadir inspección**: Pulse sobre una lista para abrir la pantalla de registros
correspondiente a esa lista. Pulse el botón **`+`** en la esquina inferior derecha para añadir un
nuevo registro. Más información en el capítulo [Realizar inspección](#realizar-inspección).

---

**Mostrar gráfico(s)**: Cuando se hayan registrado al menos 3 informes para una lista, aparecerá el
icono de gráfico (📈). Al pulsarlo se abre la pantalla de gráficos: el primero muestra cuántos
informes se registraron por día. Mediante los chips de selección debajo de los filtros de período
(**Seleccionar series de datos**) puede elegir libremente qué preguntas numéricas y calculadas (tipo
*Número* o *Cálculo*) se muestran en los gráficos. La selección inicial sigue la opción **Mostrar en
gráficos** de cada pregunta. Con los filtros de período (**Todos**, **1 mes**, **6 meses**) puede
acotar el rango mostrado y, con el icono PDF, exportar y compartir los gráficos seleccionados
directamente como PDF.

<img src="./images/es/charts.png" alt="Gráficos">

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Puntos de control / Preguntas

En esta pantalla gestiona los puntos de control y preguntas de una lista de control.

<img src="./images/es/checkpoints-questions.png" alt="Puntos de control / Preguntas">

---

Se admiten los siguientes tipos de respuesta: Encabezado de sección, Texto, Número, Fecha, Fecha y
hora, Casilla de verificación, Cuadro combinado (lista de selección simple), Selección múltiple,
NFC, Código QR, Coordenadas GPS, Cálculo y Otra lista.

- **Encabezado de sección**: Sirve como título para estructurar visualmente listas largas en
  secciones temáticas (no requiere entrada al rellenar).

- **Texto**: Entrada flexible de texto. Los textos cortos se alinean a la derecha en el PDF; los
  textos más largos o de varias líneas se alinean a la izquierda.

- **Número**: Entrada de valores numéricos. Puede asignar un valor mínimo, un valor máximo y un
  **Valor predeterminado** opcional (que se rellena automáticamente al iniciar una nueva lista y
  puede modificarse en cualquier momento). Los límites mínimo y máximo no podrán rebasarse al
  introducir los datos. Con **Mostrar en gráficos** decide si este valor numérico se preselecciona
  en la pantalla de gráficos.

- **Fecha**: Selección de una fecha mediante el calendario en el formato correspondiente al idioma.

- **Fecha y hora (date_time)**: Selección de fecha y hora mediante los selectores de calendario y
  hora en el formato correspondiente al idioma. Con el botón **Ahora** puede insertar la fecha y
  hora actuales con un solo toque y modificarlas después si lo desea.

- **Casilla de verificación**: Interruptor Sí/No.

- **Cuadro combinado (Lista de selección)**: Las opciones posibles deben introducirse separadas por
  comas. Al rellenar la lista se selecciona una opción. También puede indicar colores de fondo
  (verde, amarillo o rojo) añadiendo etiquetas de color entre corchetes, por ejemplo
  `sin defectos reconocibles [verde], reparación requerida [rojo]` o
  `defectos eliminados [amarillo]`. En la exportación PDF, la opción seleccionada se imprime con un
  fondo resaltado.

- **Selección múltiple**: Las opciones posibles deben introducirse separadas por comas. Al rellenar
  la lista se pueden seleccionar una o varias opciones. También puede indicar colores de fondo
  (verde, amarillo o rojo) entre corchetes, como `Opción 1 [verde], Opción 2 [rojo]` u
  `Opción 3 [amarillo]`. En el PDF, las opciones seleccionadas se imprimen con un fondo resaltado.

- **NFC**: Lee etiquetas NFC físicas y transfiere los datos.

- **Código QR**: Escanea códigos QR con la cámara y transfiere el valor contenido al campo de
  respuesta.

- **Coordenadas GPS**: Obtiene la posición actual directamente mediante los servicios de ubicación
  nativos de Android (sin Google Play Services) en formato `latitud, longitud`. Las coordenadas se
  pueden editar manualmente en cualquier momento y abrirse en cualquier aplicación de mapas
  instalada mediante **Abrir en el mapa**.

- **Cálculo**: Calcula automáticamente resultados de solo lectura a partir de otros campos de la
  misma lista de control sin tener que escribir sintaxis de fórmulas. Admite operaciones numéricas
  (`A − B`, `A + B`, `A × B`, `A ÷ B` con unidad y decimales opcionales, p. ej., `Kilometraje
  destino − Kilometraje origen` en `km`), diferencias de tiempo entre dos campos de Fecha o Fecha y
  hora (p. ej., `Llegada − Salida` como `1,25 h (1 h 15 min)`, `1 h 15 min`, horas decimales,
  minutos o días) y **Valor de lista vinculada** (extrae automáticamente cualquier campo del
  registro elegido en una pregunta de tipo *Otra lista* como valor de solo lectura, p. ej.,
  `Cliente → N.º cliente` o `Cliente → Tarifa por hora`). Un cálculo también puede basarse en otros
  cálculos (p. ej., velocidad media `Distancia ÷ Tiempo de viaje` o seguir calculando con un valor
  numérico extraído). Con **Mostrar en gráficos** decide si el resultado se preselecciona en los
  gráficos estadísticos.

- **Otra lista**: Vincula una **lista de origen** (por ejemplo, una lista dedicada a datos maestros
  como *Clientes*, *Equipos*, *Ubicaciones* o *Instrumentos de medición*) para poder seleccionar
  cualquiera de sus registros como respuesta de texto sin volver a escribirlo. Las opciones muestran
  exactamente la misma cadena de resumen que aparece en el resumen de protocolos de la lista de
  origen (todos los campos marcados con **Mostrar en el resumen del protocolo**). El orden sigue
  automáticamente la ordenación configurada en la lista de origen (por defecto: fecha descendente o
  la pregunta configurada en **Ordenar resumen del protocolo por esta pregunta**). Si la lista
  actual contiene otros campos editables con el **mismo título de pregunta** que en la lista de
  origen (p. ej., `N.º cliente`, `Dirección` o `Teléfono`), se rellenan automáticamente al elegir un
  registro; para campos de datos maestros de solo lectura, utilice una pregunta de tipo **Cálculo**
  con **Valor de lista vinculada**. Como los valores seleccionados se guardan directamente en el
  protocolo, los registros permanecen inalterables aunque los datos maestros cambien más adelante, y
  funcionan automáticamente en el resumen, la búsqueda, el PDF y la exportación SQL.

---

**Agregar punto de control/pregunta**: Pulse el botón **`+`** en la esquina inferior derecha. Se
abrirá el diálogo "Agregar pregunta". Introduzca un nombre en el campo Título y seleccione un tipo
de respuesta. Según el tipo elegido, se requerirán o permitirán datos adicionales. Si lo desea,
añada una breve descripción y un número de orden (la app también lo asigna automáticamente). Las
nuevas preguntas se marcan por defecto como obligatorias; cambie esta opción si es opcional. Con la
opción **Mostrar en el resumen del protocolo** (*No*, *Sí (solo valor)*, *Sí (Título: Valor)*, *Sí –
nueva línea (solo valor)* o *Sí – nueva línea (Título: Valor)*) puede elegir si la respuesta se
muestra directamente en las tarjetas de registros y si debe empezar en una nueva línea. Mediante
**Ordenar resumen del protocolo por esta pregunta** (*No (Predeterminado: Fecha ↓)*,
*Ascendente (↑)* o *Descendente (↓)*) puede definir además la pregunta como criterio de orden
predeterminado para los registros de esta lista (como máximo una pregunta por lista actúa como orden
predeterminado; la pregunta configurada se marca en la lista con la etiqueta **Orden ↑** u **Orden
↓**). Pulse "Guardar" para guardar la entrada.

---

**Ajustar orden**: En cada entrada se muestra el número de orden (p. ej., `#1`, `#2`). Use las
flechas arriba (↑) / abajo (↓) para cambiar el orden de las preguntas; los números del resto de
entradas se ajustan automáticamente.

---

**Editar punto de control/pregunta**: Pulse el icono de editar (✏️) para modificar el título, la
descripción, el orden, el tipo de respuesta, la visualización y el orden predeterminado en el
resumen del protocolo, así como si es obligatorio u opcional.

<img src="./images/es/edit-checkpoint-question.png" width="400" alt="Editar pregunta">

---

**Eliminar punto de control/pregunta**: Pulse el icono de eliminar (🗑️) y confirme la eliminación.

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Realizar inspección

Pulse la tarjeta "Listas de verificación" en el panel y luego seleccione una tarjeta de lista para
abrir sus registros. Inicie una nueva inspección pulsando el botón "+" en la esquina inferior
derecha. Se abrirá el formulario "Añadir entrada".

<img src="./images/es/fill-out-checklist.png" alt="Añadir entrada">

---

- **Barra de progreso en el encabezado**: Justo debajo del título y estado de la lista, una barra
  de progreso muestra en directo cuántas preguntas obligatorias se han respondido (p. ej., `3 / 5
  (60 %)`). En cuanto se completan todas las preguntas obligatorias, el indicador cambia a verde.

---

- **Datos generales (Inspector, Fecha de control, Ubicación, Notas)**:
  - **Inspector**: Se rellena automáticamente desde la configuración y puede modificarse.
  - **Fecha de control**: Se rellena con la fecha actual y puede modificarse.
  - **Ubicación**: Se rellena automáticamente desde el Diseñador PDF y puede modificarse.
  - **Notas**: Si lo desea, añada información adicional sobre la inspección (hasta 500 caracteres,
    con el contador alineado a la derecha debajo del campo). Las notas se muestran en la vista
    general de registros para localizar fácilmente cada inspección.

---

- **Puntos de control / Preguntas**: Responda a todas las preguntas obligatorias. Los campos
  numéricos con un **Valor predeterminado** configurado se rellenan automáticamente al iniciar una
  nueva inspección y pueden modificarse en cualquier momento. Puede guardar en cualquier momento y
  continuar más tarde usando el botón Guardar de la cabecera o el botón situado al final de la
  lista. Si faltan preguntas obligatorias, el estado permanecerá en "En progreso"; cuando estén
  todas respondidas, al guardar cambiará automáticamente a "Completado".

---

- **Notas de respuesta y bloques de texto**: Justo debajo de cada campo de entrada, a la izquierda,
  se encuentra una barra compacta de iconos para funciones adicionales (en los campos de texto, el
  contador `x / 500` aparece a la derecha). Pulse el icono de notas para mostrar u ocultar el campo
  opcional de **Notas de respuesta** (hasta 500 caracteres), que se imprimen en el PDF si está
  activado. Tanto en respuestas de texto como en notas de respuesta puede pulsar el icono de bloques
  de texto a la derecha del campo para insertar directamente textos guardados en sus
  [Bloques de texto](#bloques-de-texto).

---

- **Restablecer entrada**: Mediante el icono de restablecimiento (↺) en la barra de iconos debajo de
  una pregunta puede volver a dejar vacíos (`NULL`) todos los datos de esa pregunta: valor de
  respuesta, nota de respuesta, foto (restableciendo el tamaño de imagen) y documento PDF adjunto.

---

- **Fecha y hora («Ahora»)**: En preguntas de tipo *Fecha y hora*, pulse el botón **Ahora** para
  insertar la fecha y hora actuales con un solo toque (ideal, por ejemplo, para horas de salida y
  llegada). Al pulsar el campo o el icono del reloj puede ajustar el valor en cualquier momento
  mediante los selectores de calendario y hora.

---

- **Coordenadas GPS**: En preguntas GPS, pulse **Obtener posición GPS** para registrar su ubicación
  actual directamente mediante los servicios de ubicación nativos de Android (sin Google Play
  Services) en formato `latitud, longitud`. Se requiere permiso de ubicación y tener activados los
  servicios de ubicación del dispositivo. Volver a pulsar el botón durante la búsqueda cancela la
  solicitud. Las coordenadas se pueden editar manualmente en cualquier momento; cuando haya
  coordenadas válidas, el botón **Abrir en el mapa** las abre en cualquier aplicación de mapas
  instalada en su dispositivo.

---

- **Cálculos**: Los campos de tipo *Cálculo* se actualizan automáticamente en tiempo real tanto al
  rellenar una lista como al editar posteriormente un registro guardado, en cuanto se introducen
  los valores de referencia. El resultado se guarda con el registro y queda disponible en el
  resumen, en los informes PDF y en los gráficos estadísticos.

---

- **Otra lista (Datos maestros reutilizables)**: En preguntas de tipo *Otra lista*, pulse el icono
  de lista a la derecha del campo de entrada (de forma similar a los bloques de texto) para abrir un
  menú desplegable con las cadenas de resumen de todos los registros guardados en la lista de origen
  vinculada (p. ej., todos los clientes). Al tocar una entrada, el texto del campo se sustituye por
  dicha cadena de resumen, los demás campos editables con el mismo título (p. ej., `N.º cliente`,
  `Teléfono`) se rellenan automáticamente y los campos de **Cálculo (Valor de lista vinculada)** se
  actualizan en tiempo real como valores de solo lectura — ahorrando escritura repetitiva y
  permitiendo ajustar manualmente los campos editables si lo necesita.

---

- **Etiquetas NFC**: Para preguntas NFC, pulse el botón NFC y acerque una etiqueta NFC a la parte
  trasera del dispositivo para escanearla. Asegúrese de que NFC esté activado en su dispositivo.

---

- **Códigos QR**: Para preguntas QR, pulse "Escanear código QR" para abrir el escáner de cámara y
  capturar el código. La aplicación requiere permiso de cámara.

---

- **Abrir enlace en el navegador**: Si una respuesta de texto, NFC o código QR contiene una
  dirección web (URL), aparece automáticamente el botón **Abrir enlace en el navegador** para abrir
  la página directamente.

---

- **Añadir foto**: Pulse el icono de cámara (*Tomar foto*) o el de galería (*Subir foto*) en la
  barra de iconos debajo del campo de respuesta para adjuntar una foto. Las imágenes se guardan en
  la carpeta `/Download/pobvolMyChecks/pictures`. Mediante los chips "S", "M" y "L" puede elegir el
  tamaño de cada imagen en el PDF (por defecto: S = 75px, M = 150px, L = 300px) de forma individual
  por respuesta.

---

- **Adjuntar documento PDF**: Pulse el icono de PDF en la barra de iconos debajo del campo de
  respuesta para subir un **documento PDF** opcional para cualquier respuesta (p. ej., recibos,
  facturas o justificantes; si tiene varios documentos, puede combinarlos previamente en un solo
  PDF). El PDF adjunto puede abrirse directamente en un visor PDF, sustituirse por otro o eliminarse
  desde la propia tarjeta de respuesta. El archivo se guarda en `/Download/pobvolMyChecks/documents`.
  Al generar el PDF del protocolo se muestra una nota debajo de la respuesta y todas las páginas de
  los PDF adjuntos se añaden automáticamente como páginas anexas al final del informe.

---

- **Archivos PDF y SQL**: Los archivos PDF y SQL se crean automáticamente para las listas
  completadas en cuanto se guardan todos los datos obligatorios, cambiando el estado a "Completado".
  El archivo PDF se guarda en `Download/pobvolMyChecks/pdf` y el archivo SQL en
  `Download/pobvolMyChecks/sql` (junto con su archivo de suma de comprobación y copias de las
  imágenes y documentos PDF adjuntos).

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Mis registros

Pulse en el panel la tarjeta «Mis registros por estado» (o directamente una barra de estado para
abrir la lista filtrada) o la tarjeta «Mis registros por mes» (o directamente una barra de mes para
filtrar por ese mes) para abrir la pantalla correspondiente.

<img src="./images/es/my-logs.png" alt="Mis registros">

---

Consulte los registros guardados, filtre la lista, edite sus respuestas y genere al instante su
informe PDF en formato DIN A4.

---

**Configuración**: Pulse el icono de engranaje (⚙) para abrir el menú de
[Configuración](#configuración). Desde allí puede acceder al [Diseñador PDF](#diseñador-pdf) para
personalizar el diseño de los informes PDF (encabezado, pie de página, saltos de página, fecha y
estado) y ajustar los tamaños de imagen S, M y L (por defecto: 75px, 150px y 300px).

---

**Añadir registro**: Pulse el botón **`+`** en la esquina inferior derecha. Más información en el
capítulo [Realizar inspección](#realizar-inspección).

---

**Buscar registros**: Pulse el icono de búsqueda (🔍) en la barra superior para buscar registros por
fecha, título de la lista, inspector, notas y también por todas las respuestas habilitadas para
mostrarse en el resumen del protocolo (incluido el título de la pregunta si está configurada la
opción *Sí (Título: Valor)*).

---

**Filtrar registros por estado**: Filtre la lista pulsando sobre un estado (Firmado, Completado, En
progreso). Al pulsar en **Todos** se elimina el filtro.

---

**Ordenar registros**: Por defecto, los registros se ordenan por fecha descendente — o según la
pregunta configurada como orden predeterminado para esa lista en
[Puntos de control / Preguntas](#puntos-de-control--preguntas). Pulse el chip **Orden** debajo de
los filtros de estado para cambiar en cualquier momento entre **Fecha** y cualquier
pregunta/respuesta y elegir el sentido. Con el chip **Ascendente / Descendente** puede invertir el
orden con un toque, y con **Predeterminado** restablecer el orden inicial. La ordenación se adapta
automáticamente al tipo de dato (números y fórmulas de forma numérica, fechas y horas
cronológicamente, texto alfabéticamente sin distinguir mayúsculas/minúsculas); las respuestas vacías
aparecen siempre al final y en caso de empate se ordena por fecha descendente. Si ordena por una
pregunta que no se muestra habitualmente en el resumen, su valor aparece automáticamente en las
tarjetas de registro.

---

**Editar entrada**: En una tarjeta, pulse el icono de editar (✏️) para abrir "Editar entrada" y
modificar sus entradas. También pueden editarse los registros ya firmados: al volver a guardarlos,
el estado cambia de nuevo a **Completado** (o **En progreso** si faltan campos obligatorios). Tras
una nueva revisión, el PDF podrá volver a firmarse.

---

**Eliminar registro**: En una tarjeta, pulse el icono de eliminar (🗑️) y confirme la eliminación. Al
eliminar un registro se borran todas sus respuestas asociadas. Tenga en cuenta que, en el estado
**Firmado**, los registros están protegidos frente a la eliminación directa. Si aun así desea
eliminar un registro firmado, ábralo con el icono de editar (✏️) y vuelva a guardarlo; de este modo
el estado volverá a **Completado** (o **En progreso**) y podrá eliminarlo a continuación.

---

**Ver PDF**: En una tarjeta, pulse el icono de PDF para abrir un visor PDF y consultar el documento
generado (incluidas todas las páginas de los PDF adjuntos añadidas al final), que podrá imprimir o
compartir. Si necesita una nueva versión del PDF, edite el registro (✏️) y vuelva a guardarlo.
Cuando todas las preguntas obligatorias estén respondidas se generará un nuevo archivo PDF. Espere a
que desaparezca el mensaje de la app antes de pulsar el icono de PDF.

<img src="./images/es/pdf.png" alt="Informe PDF">

---

**Firmar PDF**: En los registros completados aparece el icono de firma (✍️). Púlselo para incorporar
al PDF la firma guardada en el [Diseñador PDF](#diseñador-pdf). El estado cambiará a **Firmado** y
el archivo PDF se regenerará automáticamente.

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Deep Links

Con los Deep Links puede iniciar una lista de control directamente desde fuera de la app (p. ej.,
desde una lista de tareas HTML en el navegador o mediante un código QR) y rellenar campos
automáticamente.

**Formato:**

```text
pobvolmychecks://fill?checklist=UVV&inspector=Max&location=Nave%201&notes=Escalera%2012
```

*(También se admite el esquema `mychecks://fill?...`. Los valores con espacios o caracteres
especiales deben ir codificados en URL.)*

- **Seleccionar lista de control**: `checklist` (o `checklistId`, `id`, `title`) – busca por ID o
  parte del título.

- **Precompletar datos de cabecera**: `inspector`, `location`, `date`, `notes`, `deviceId`
  (`device`, `snr`, `serial`).

- **Precompletar puntos de control propios**: Cualquier parámetro adicional cuyo nombre coincida con
  el título de un punto de control (o esté contenido en él) rellena automáticamente su campo de
  respuesta.

- **Consejo práctico**: Las hojas de cálculo como Excel o Google Sheets bloquean los esquemas URL
  personalizados por motivos de seguridad. Utilice en su lugar archivos HTML en el navegador o
  códigos QR (en el repositorio de GitHub hay un ejemplo con Excel y PowerShell en
  `middleware/deep_link_test`).

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Importar desde archivos CSV

Mediante la importación automática de CSV puede importar registros de forma masiva (p. ej., datos
maestros de clientes, equipos o instalaciones) desde archivos CSV directamente en listas de control
existentes.

* **Carpeta de importación:** Coloque uno o varios archivos `.csv` en la subcarpeta
  `Download/pobvolMyChecks/import/`.
* **Inicio automático:** Al iniciar la aplicación (y justo después de confirmar la carpeta de
  exportación), todos los archivos `.csv` pendientes se procesan automáticamente. Un diálogo muestra
  el progreso en vivo y, al finalizar, un resumen del resultado (nuevos, actualizados,
  avisos/errores).
* **Protección contra duplicados:** Tras el procesamiento, cada archivo `<nombre>.csv` se renombra
  automáticamente a `<nombre>.csv.done` para evitar volver a importarlo en el siguiente inicio.

**Estructura del archivo CSV:**

```csv
header;checklist;Nombre / Empresa;Dirección;Contacto;Teléfono;E-Mail;IDCliente;**key**
data;Clientes;A001 Import;Calle 1, 12345 Ciudad;A. Nombre;0123-456;a@example.com;A001;IDCliente
data;Clientes;A002 Import;Calle 2, 12345 Ciudad;B. Nombre;0123-789;b@example.com;A002;IDCliente
```

* **Fila de encabezado (`header`):** La primera columna contiene la marca `header` y la segunda
  `checklist`. Los demás encabezados indican los títulos de las preguntas/puntos de control donde se
  guardarán las respuestas (sin distinguir mayúsculas/minúsculas).
* **Filas de datos (`data`):** La primera columna contiene la marca `data`, la segunda el título de
  la lista de control de destino (p. ej. `Clientes`) y a continuación los valores de cada respuesta.
* **Delimitadores y codificación:** Los delimitadores (`;`, `,` o tabulador) así como UTF-8 (con o
  sin BOM) y Windows-1252/ISO-8859-1 (p. ej., exportaciones de Excel) se detectan automáticamente.
* **Sobrescribir registros existentes (`**key**`):** Si el encabezado incluye la columna de control
  opcional `**key**`, cada fila `data` puede indicar el título de la pregunta que actúa como clave
  única (p. ej. `IDCliente`). Si ya existe un registro en esa lista con el mismo valor clave (p. ej.
  `A001`), se sobrescribe; en caso contrario, se crea un registro nuevo.
* **Campos de cabecera del protocolo (opcionales):** Mediante las columnas de control opcionales
  `**inspector**` (inspector), `**location**` (ubicación), `**date**` (fecha, p. ej. `27/12/2026` o
  `2026-12-27`), `**notes**` (notas) y `**status**` (`IN_PROGRESS`, `COMPLETED` o `SIGNED`), puede
  definir los Datos generales por fila. Si faltan o están vacías, se aplican los valores
  predeterminados de la app (configuración, fecha actual y estado automático según las preguntas
  obligatorias).
* **Registro de importación CSV:** Cada importación (archivos procesados, registros
  creados/actualizados, avisos por listas o columnas no encontradas y errores) queda registrada
  localmente en la carpeta de importación en `Download/pobvolMyChecks/import/CSV-Import-Log.log`.
  Puede abrirlo directamente con el botón **Abrir Registro de importación CSV** del diálogo final o
  en cualquier momento desde **Configuración → Registro de importación CSV** (con **Ajuste de
  línea** y controles de **zoom** para el tamaño de texto) y vaciarlo si lo desea.

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Gestión de datos

* **100 % almacenamiento local:** Los datos solo se almacenan en su dispositivo. La aplicación en sí
  no transfiere ningún dato a la nube ni a servidores externos.
* **Sin intercambio de datos:** No se transmite ningún dato a servidores externos, servicios en la
  nube ni terceros. Usted mantiene en todo momento el control total sobre sus datos de inspección.

**Ajustes personales:** Sus ajustes personales se almacenan en una zona protegida de la aplicación
(`/data/data/com.pobvol.mychecks/shared_prefs`).

**Base de datos SQLite:** Las listas de control, los registros y los bloques de texto se guardan en
una base de datos local SQLite de Android. Esta también se encuentra en la zona protegida de la
aplicación (`/data/data/com.pobvol.mychecks/databases`).
La siguiente imagen visualiza con precisión las relaciones y la estructura de la base de datos
SQLite: desde las listas de control y los puntos de control / preguntas, pasando por los registros,
respuestas y fotos, hasta los bloques de texto y tablas de consulta.

<img src="./images/sqlite-db-schema-pobvol-my-checks.jpg" alt="DB Schema">

**Archivos PDF:** La app genera automáticamente archivos PDF al completar y guardar un registro. Los
encontrará en su carpeta **Download**, subcarpeta `pobvolMyChecks/pdf`. Puede eliminar los PDF que
ya no necesite; se volverán a generar cuando guarde el registro de nuevo.

Las **imágenes** añadidas a sus respuestas se guardan en su carpeta **Download**, subcarpeta
`pobvolMyChecks/pictures`, y la app las utiliza al regenerar un PDF. Puede borrar las imágenes que
ya no necesite, pero las imágenes borradas no aparecerán en los PDF que se generen posteriormente.

Los **documentos PDF (adjuntos)** añadidos a respuestas concretas se guardan en su carpeta
**Download**, subcarpeta `pobvolMyChecks/documents`. La app anexa automáticamente sus páginas al
generar el PDF del protocolo. Tenga en cuenta que los documentos eliminados no podrán incluirse al
regenerar un informe PDF.

La app genera automáticamente **archivos SQL** al completar y guardar un registro, en su carpeta
**Download**, subcarpeta `pobvolMyChecks/sql`. En esa carpeta encontrará también el archivo de suma
de comprobación de cada SQL y copias de las imágenes y documentos PDF utilizados. Los archivos SQL
se regeneran cada vez que vuelva a guardar un registro completado.

Los datos almacenados en su carpeta de Descargas pueden transferirse a un PC o a la nube mediante
otra aplicación (p. ej., Autosync). **La aplicación pobvol My Checks no transmite ningún dato.**

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Configuración

Pulse el icono de menú en el panel y seleccione «Configuración».
Se abrirá el menú de configuración. Desde aquí accede a todas las opciones de ajuste.

<img src="./images/es/settings.png" width="400" alt="Menú de configuración">

---

### Modo de pantalla

Elija el modo de visualización que mejor se adapte a usted: Sistema / Claro / Oscuro o Tema
personalizado.

<img src="./images/es/settings-display-mode.png" width="400" alt="Modo de pantalla">

---

### Pantalla y colores

Personalice el aspecto a su gusto: los colores y la tipografía (color de título/texto, tamaño de
fuente y negrita) pueden configurarse de forma independiente para cada **Modo** (*Modo claro*,
*Modo oscuro*, *Tema personalizado*) y **Tipo de tarjeta** (*Lista*, *Registros*, *Otras*).

<img src="./images/es/settings-design-and-colors.png" width="400" alt="Pantalla y colores">

---

### Registro de importación CSV

Consulte el registro de las importaciones CSV realizadas, incluidos avisos y errores. En el diálogo
del registro puede activar **Ajuste de línea**, cambiar el tamaño del texto con los iconos de lupa
(**Reducir / Aumentar tamaño de texto**) y vaciar el registro cuando lo desee.

<img src="./images/es/settings-csv-import-log.png" width="400" alt="Registro de importación CSV">

---

### Base de datos

Gestione la base de datos local SQLite (exportación, importación, datos de demostración,
restablecimiento y caché de la app).

<img src="./images/es/database.png" width="400" alt="Base de datos">

- **Crear copia de base de datos**: Guarde una copia de la base de datos en la carpeta
  `/Download/pobvolMyChecks/dbbackup` con el nombre `yyyy-mm-dd-time-mychecks-dbbackup.sqlite3`.
- **Importar base de datos**: Importe una copia de la base de datos desde la carpeta
  `/Download/pobvolMyChecks/dbbackup`. ¡Atención! Esto sobrescribirá sus datos actuales. Si todavía
  los necesita, cree primero una copia de la base de datos.
- **Cargar datos de demostración**: Para probar la aplicación, puede cargar una base de datos de
  demostración integrada con listas de control y registros de ejemplo. ¡Atención! Esto sobrescribirá
  sus datos actuales. Si todavía los necesita, cree primero una copia de la base de datos.
- **Restablecer base de datos**: Restablece la base de datos a su estado original de fábrica.
  ¡Atención! Esto sobrescribirá sus datos actuales. Si todavía los necesita, cree primero una copia
  de la base de datos.
- **Borrar caché de la app**: Elimina la caché de la aplicación. No se borrarán configuraciones ni
  datos relevantes.

---

### Exportar configuración

Guarde sus ajustes personales en un archivo.

<img src="./images/es/settings-export-settings.png" width="400" alt="Exportar configuración">

---

### Importar configuración

Importe de nuevo en la aplicación una configuración guardada anteriormente.

<img src="./images/es/settings-import-settings.png" width="400" alt="Importar configuración">

---

### Carpeta de exportación

Defina la carpeta de exportación deseada.

<img src="./images/es/settings-export-folder.png" width="400" alt="Carpeta de exportación">

---

### Administrar categorías

Adapte las categorías de listas de control (título, icono y color) a sus necesidades.

<img src="./images/es/settings-categories.png" width="400" alt="Administrar categorías">

---

### Diseñador PDF

Personalice el diseño y el contenido de sus documentos PDF.

<img src="./images/es/pdf-designer.png" width="400" alt="Diseñador PDF">

- **Diseño de Encabezado**: Defina el título de cabecera PDF y su **Ubicación predeterminada de
  inspección** (se rellena automáticamente al completar nuevas listas de control). Mediante los
  interruptores puede decidir si el título de la lista, la descripción, el estado y las notas de
  envío (opcionalmente en negrita) aparecen en el PDF.
- **Diseño de Respuestas**: Controle mediante interruptores si se incluyen en el informe PDF las
  preguntas sin responder, los títulos de las preguntas, las descripciones de las preguntas, los
  valores de respuesta, las notas de respuesta y las imágenes de respuesta.
- **Tamaño de imagen en PDF**: Ajuste el tamaño en píxeles para **S**, **M** y **L** según sus
  preferencias (por defecto: S = 75px, M = 150px, L = 300px).
- **Diseño de Pie de Página**: Introduzca un texto de pie de página / descargo y elija si se
  imprimen la marca de tiempo, los números de página, la fecha de inspección y el nombre del
  inspector.

---

### Inspector y firma

Introduzca su nombre en el campo Inspector. Su nombre se incluirá automáticamente en los registros y
se mostrará en el PDF. Guarde su firma personal para poder firmar los informes PDF completados.

<img src="./images/es/settings-inspector.png" width="400" alt="Inspector y firma">

---

### Retroalimentación de voz

Si lo desea, active la retroalimentación de voz (TTS). Los mensajes de la aplicación se leerán en
voz alta.

<img src="./images/es/settings-tts-on-off.png" width="400" alt="Retroalimentación de voz">

---

### Idioma

Seleccione el idioma deseado para la aplicación (inglés, alemán, español, francés).

<img src="./images/es/settings-language.png" width="400" alt="Idioma">

---

### Bloques de texto

Guarde bloques de texto reutilizables para insertarlos rápidamente al rellenar sus listas de
control.

<img src="./images/es/text-blocks.png" width="400" alt="Bloques de texto">

- **Añadir bloque de texto**: Pulse el botón **`+`** en la esquina inferior derecha. Se abrirá el
  diálogo "Añadir bloque de texto". Introduzca el texto en el campo y pulse "Guardar" para guardarlo
  y mostrarlo en la vista general.
- **Ajustar orden**: En cada entrada se muestra su número de orden (p. ej., `#1`, `#2`), que
  controla su posición en la lista. Utilice las flechas arriba (↑) / abajo (↓) para reorganizar los
  textos; los números de orden de las demás entradas se actualizan automáticamente.
- **Editar bloque de texto**: Pulse el icono de editar (✏️) en una entrada para abrir el diálogo
  "Editar bloque de texto" y modificar el contenido.
- **Eliminar bloque de texto**: Pulse el icono de eliminar (🗑️) en una entrada para abrir una
  ventana de confirmación.

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Tecnología / Arquitectura

- **Lenguaje de desarrollo**: Kotlin

- **Framework de interfaz**: Jetpack Compose & Material 3 (con soporte Edge-to-Edge)

- **Base de datos**: Room Persistence Library (SQLite con migraciones automáticas de esquema y
  borrado en cascada)

- **Creación de documentos**: APIs `PdfDocument` y `PdfRenderer` de Android (renderizado vectorial
  A4 con incorporación automática de páginas PDF adjuntas)

- **Procesamiento de imágenes**: Coil Compose

- **Permisos y Hardware**: Camera Contracts, NFC Foreground Dispatch, servicios de ubicación
  nativos de Android (`LocationManager`) y APIs Scoped Storage MediaStore

- **Dispositivos compatibles**: Smartphones, tabletas y dispositivos Android de escritorio /
  ChromeOS

- **Idiomas admitidos**: Alemán, inglés, español y francés

**Requisitos mínimos:**

- **Sistema operativo**: Android 7.0 (Nougat, nivel de API 24) o superior (optimizado hasta el
  nivel de API 37 de Android)

- **Almacenamiento**: Aprox. 20–30 MB para la aplicación, más espacio libre adicional para bases
  de datos locales, fotos, informes PDF y copias de seguridad (según el uso)

- **Conexión a Internet**: No requerida (100 % utilizable sin conexión; la aplicación no solicita
  permiso de Internet)

- **Hardware y permisos opcionales**:
  - **Cámara**: Opcional – solo necesaria para fotos en protocolos y el escáner de códigos QR
  - **NFC**: Opcional – solo necesario para leer etiquetas NFC
  - **GPS / Ubicación**: Opcional – solo necesario para registrar coordenadas GPS
  - **Síntesis de voz (TTS)**: Opcional – utiliza el motor Text-to-Speech instalado en el sistema

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)

---

## Licencia y Copyright

La aplicación **pobvol My Checks** es [Software Libre](https://es.wikipedia.org/wiki/Software_libre)☯
y se entrega como código abierto. Desarrollada con Google Android Studio, Gemini y Antigravity. El
código fuente se publica
en [GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android)☯.

## ⚖️ Licencia

![GPLv3 o posterior](./images/gplv3-or-later.png)

Puede descargar, instalar, utilizar, modificar y redistribuir la aplicación bajo los términos de
la [GNU General Public License v3](https://www.gnu.org/licenses/gpl-3.0)☯.

## ⚠️ Exención de responsabilidad

La aplicación se proporciona con la esperanza de que sea útil, pero SIN GARANTÍA DE NINGÚN TIPO; ni
siquiera la garantía implícita de COMERCIABILIDAD o IDONEIDAD PARA UN PROPÓSITO PARTICULAR. El
desarrollador no se hace responsable de pérdidas de datos ni de registros erróneos.

## ✅ Consentimiento

Al pulsar [Aceptar y acordar] en el primer inicio, confirmó que ha leído, comprendido y aceptado
estas condiciones.

## 🔗 Enlaces externos

El contenido de las páginas enlazadas es siempre responsabilidad de su respectivo proveedor u
operador. Los enlaces externos están marcados con este símbolo: ☯

## ©️ Copyright

Copyright © 2026 Volker Pobloth, pobvol Software Services. Todos los derechos reservados.

[Inicio ↑](#-pobvol-my-checks---ayuda-del-usuario)
