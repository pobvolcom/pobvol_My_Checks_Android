🌐
**Idioma:** [English](help_en.md) | [Deutsch](help_de.md) | [Español](help_es.md) | [Français](help_fr.md)

# My Checks - Ayuda del usuario

<img src="./images/pobvol_my_checks.png" width="100" alt="pobvol My Checks">

Con la aplicación de Android **pobvol My Checks**, puede crear rápida y fácilmente listas de control
personalizadas con puntos de control y preguntas, y luego registrar, y exportar los
resultados de inspecciones en informes PDF. Todos los datos se respaldan automáticamente en archivos
SQL. Idiomas admitidos: alemán, inglés, español y francés.

## Contenido

- 🔗 [Panel y Navegación](#panel-y-navegación)
- 🔗 [Configuración](#configuración)
- 🔗 [Mis Listas de Control](#mis-listas-de-control)
- 🔗 [Puntos de control / Preguntas](#puntos-de-control--preguntas)
- 🔗 [Mis Registros](#mis-registros)
- 🔗 [Realizar Inspecciones](#realizar-inspecciones)
- 🔗 [Deep Links](#deep-links)
- 🔗 [Seguridad de Datos y Exportación](#seguridad-de-datos-y-exportación)
- 🔗 [Tecnología / Arquitectura](#tecnología--arquitectura)
- 🔗 [Copyright](#copyright)

---

## Panel y Navegación

![Panel](./images/es/dashboard.png)

El panel es tu punto de partida.

Utiliza las tarjetas para acceder a tus listas de comprobación y protocolos.

Utiliza el icono del menú en la parte superior izquierda para abrir un menú. Aquí tienes acceso al
acuerdo de licencia, la gestión de bases de datos, tus configuraciones, el diseñador de PDF, tus
módulos de texto y la ayuda del usuario. También puedes cerrar la app aquí.

**Consejo – Base de datos de demostración:** Para probar la aplicación, puedes cargar una base de
datos de demostración integrada con listas de control y registros de ejemplo desde el menú superior
izquierdo en **Gestionar base de datos** → **Cargar datos de demostración**. Ten en cuenta que esto
sobrescribe los datos existentes; crea antes una copia de seguridad si es necesario.

[Inicio ↑](#my-checks---ayuda-del-usuario)

---

## Configuración

Haz clic en el icono de menú en el panel de control y selecciona "Configuración" en el menú. Se
abrirá el cuadro de diálogo "Configuración general".

Personaliza el aspecto, el idioma preferido y las categorías para adaptarlas a tus necesidades.

Introduce tu nombre en el campo Inspector. Tu nombre se incluirá en los registros y se mostrará en
el PDF.

Si quieres, activa Narrador (TTS). Los mensajes de la app se leerán en voz alta.

[Inicio ↑](#my-checks---ayuda-del-usuario)

---

## Mis Listas de Control

![Mis Listas de Control](./images/es/my-checklists.png)

Pulsa la tarjeta "Mis listas de control" en el panel de control para abrir la pantalla
correspondiente.

**Añadir lista de control**: Puedes crear nuevas listas de control rápidamente. Pulsa el botón **
`+`** en la esquina inferior derecha. Se abrirá el diálogo "Añadir lista de control". En el campo
Título, introduce un nombre para tu nueva lista, asigna una categoría y, si quieres, introduce una
breve descripción. Con el botón "Añadir" se guardarán tus entradas y la nueva lista se mostrará en
la vista general.

**Buscar listas de control**: Toca el icono de búsqueda (🔍) en la barra superior para buscar listas
de control por título, descripción o categoría.

**Filtrar listas de control por categoría**: Filtra la lista pulsando en una categoría (Salud, UVV,
etc.). Al pulsar en Todos, el filtro se elimina.

**Editar una lista de control**: En una tarjeta de lista de control, pulsa el icono de editar (✏️)
para abrir la ventana "Editar lista de control". Aquí puedes personalizar el título, la categoría y
la descripción.

**Copiar lista de control**: En una tarjeta de lista de control, toca el icono de copiar (📄) para
abrir el cuadro de diálogo "Copiar lista de control". Ajusta el título y selecciona **[Duplicar]**.
La nueva lista se crea como una copia de la lista seleccionada y se muestra en la vista general.

**Puntos de control / Preguntas**: En una tarjeta de lista de control, toca el icono de pregunta (💬)
para abrir la pantalla "Puntos de control / Preguntas". Aquí gestionas los puntos de control y
preguntas para la lista seleccionada. Encuentra más detalles en el
capítulo [Puntos de control / Preguntas](#puntos-de-control--preguntas).

**Eliminar lista de control**: En una tarjeta de lista, toca el icono de eliminar (🗑️). Se abre una
ventana en la que debes confirmar la eliminación. Eliminar una lista elimina automáticamente las
preguntas asociadas. Ten en cuenta que las listas que ya tienen un registro no pueden eliminarse.

![Gráficos](./images/es/charts.png)

**Mostrar gráfico**: Si se han registrado al menos 3 informes para una lista de control, se muestra
el símbolo del gráfico (📋). Con este icono abres la pantalla de gráficos. El primer gráfico muestra
cuántos informes se registraron por día. Si la lista contiene una pregunta numérica, un segundo
gráfico muestra la curva del primer valor numérico. Si contiene dos preguntas numéricas, un tercer
gráfico muestra las curvas de los dos primeros valores numéricos.

**Ver y añadir registros**: Toca una tarjeta de lista de control para abrir la pantalla "Mis
registros". Aquí se enumeran los informes registrados para la lista seleccionada y también puedes
añadir nuevos registros.

[Inicio ↑](#my-checks---ayuda-del-usuario)

---

## Puntos de control / Preguntas

![Puntos de control / Preguntas](./images/es/checkpoints-questions.png)

En esta pantalla gestionas los puntos de control/preguntas de una lista de control. Se admiten los
siguientes tipos de respuesta: texto, número, fecha, fecha y hora (date_time), casilla de
selección, lista de selección simple, lista de selección múltiple, NFC y código QR.

- **Texto**: Entrada flexible de texto.
- **Número**: Entrada de valores numéricos. Puedes establecer un valor mínimo y máximo que no deben
  superarse al introducir datos.
- **Fecha**: Selección de una fecha mediante el calendario en el formato correspondiente al idioma.
- **Fecha y hora (date_time)**: Selección de fecha y hora mediante los selectores de calendario y
  hora en el formato correspondiente al idioma.
- **Casilla de selección**: Interruptor Sí/No.
- **Lista de selección**: Las opciones posibles deben introducirse separadas por comas. Una opción
  se selecciona al rellenar la lista. También puedes elegir colores de fondo (verde, amarillo o
  rojo) insertando etiquetas de color entre corchetes, como
  `sin defectos reconocibles [verde], reparación requerida [rojo]` o
  `defectos eliminados [amarillo]`. En la exportación PDF la opción seleccionada se imprimirá con un
  fondo resaltado.
- **Selección múltiple**: Las opciones posibles deben introducirse separadas por comas. Se pueden
  seleccionar una o varias opciones al rellenar la lista. También puedes especificar colores de
  fondo (verde, amarillo o rojo) añadiendo etiquetas de color entre corchetes, por ejemplo
  `opción 1 [verde], opción 2 [rojo]` u `opción 3 [amarillo]`. En la exportación PDF, las opciones
  seleccionadas se muestran con un cuadro de fondo resaltado.
- **NFC**: Lee etiquetas NFC físicas y transfiere los datos.
- **Código QR**: Escanea códigos QR con la cámara y transfiere el valor al campo de respuesta.

**Añadir punto de control/pregunta**: Pulsa el botón **`+`** en la esquina inferior derecha. Se abre
el diálogo "Añadir punto de control/pregunta". En el campo Título, introduce un nombre y selecciona
un tipo de respuesta. Dependiendo del tipo de respuesta, se requiere o es posible añadir más
información. Puedes introducir una breve descripción y un número de orden, aunque la app lo asigna
automáticamente. Los nuevos puntos de control/preguntas se marcan automáticamente como obligatorios;
puedes cambiar esta opción si es opcional. Pulsa "Guardar" para guardar tus cambios.

**Ajustar orden**: El número de orden se muestra para cada entrada (por ejemplo, `#1`, `#2`).
Utiliza las flechas arriba (↑) / abajo (↓) para ajustar el orden de las preguntas. Los números de
orden de las demás entradas se actualizan automáticamente.

**Editar punto de control/pregunta**: Toca el icono de editar (✏️) para abrir el diálogo "Editar
punto de control/pregunta" y modificar título, descripción, orden, tipo de respuesta o si es
obligatorio u opcional.

**Borrar punto de control/pregunta**: Toca el icono de borrar (🗑️) y confirma la eliminación.

[Inicio ↑](#my-checks---ayuda-del-usuario)

---

## Mis Registros

![Mis Registros](./images/es/my-logs.png)

Pulsa la tarjeta "Mis registros" en el panel de control para abrir la pantalla correspondiente.
Consulta registros guardados, filtra la lista, edita tus respuestas y crea tu informe PDF A4 al
instante.

**Configuración**: Pulsa el icono de engranaje (⚙) para abrir el "Diseñador de informes PDF".
Personaliza el diseño de los informes PDF (cabecera, pie de página, saltos de página, fecha y
estado). Para las imágenes, puedes ajustar los valores de S, M y L a tu gusto (por defecto: S =
100px, M = 200px, L = 300px).

**Añadir registros**: Pulsa el botón **`+`** en la esquina inferior derecha. Para más información,
consulta el capítulo [Realizar Inspecciones](#realizar-inspecciones).

**Buscar registros**: Toca el icono de búsqueda (🔍) en la barra superior para buscar registros por
fecha, título o notas.

**Filtrar registros por estado**: Filtra la lista tocando un estado (Completado, En progreso).
Pulsar en Todos elimina el filtro.

**Editar registro**: En una tarjeta, toca el icono de editar (✏️) para abrir la ventana "Editar
registro" y ajustar tus entradas.

**Borrar registro**: Toca el icono de borrar (🗑️) en una tarjeta y confirma la eliminación. Eliminar
un registro borra todas sus respuestas asociadas.

![Informe PDF](./images/es/pdf.png)

**Ver PDF**: Toca el icono de PDF en una tarjeta para abrir un visor PDF y mostrar el documento
generado, que puedes imprimir o compartir. Si necesitas una nueva versión del PDF, edita y guarda de
nuevo el registro. Cuando todas las preguntas obligatorias estén respondidas, se generará un nuevo
archivo PDF. Espera a que el mensaje de la app desaparezca antes de pulsar el icono PDF.

[Inicio ↑](#my-checks---ayuda-del-usuario)

---

## Realizar Inspecciones

Pulsa la tarjeta "Mis listas de control" en el panel de control y selecciona una tarjeta de lista de
control para iniciar una inspección. Se abre el formulario "Rellenar lista de control".

- **Inspector**: El nombre del inspector se rellena automáticamente desde la configuración y puedes
  cambiarlo.
- **Fecha de inspección**: Preestablecida con la fecha actual; puedes cambiarla.
- **Estado**: Preestablecido en "En progreso" y se actualiza automáticamente a "Completado" cuando
  se responden todas las preguntas obligatorias.
- **Notas**: Puedes añadir información adicional sobre la inspección; las notas aparecen en la vista
  general de registros para facilitar su búsqueda.

![Rellenar lista de control](./images/es/fill-out-checklist.png)

- **Puntos de control / Preguntas**: Responde todas las preguntas obligatorias. Puedes guardar en
  cualquier momento y continuar más tarde usando el botón Guardar en la cabecera o al final de la
  lista. Si faltan preguntas obligatorias, el estado queda en "En progreso"; cuando todas estén
  respondidas, cambia automáticamente a "Completado" al guardar.
- **Etiquetas NFC**: Para preguntas NFC, pulsa el botón NFC y acerca la etiqueta NFC a la parte
  trasera de tu dispositivo (asegúrate de tener NFC activado).
- **Códigos QR**: Para preguntas QR, pulsa "Escanear código QR" para abrir la cámara y capturar el
  código (requiere permiso de cámara).
- **Añadir imagen**: Toca "Tomar foto" o "Subir imagen" para adjuntar una foto a una respuesta. Las
  imágenes se almacenan en la carpeta segura de la app (`/data/data/com.pobvol.mychecks`). Usa "S",
  "M", "L" para indicar el tamaño en el PDF (por defecto: S = 100px, M = 200px, L = 300px) por
  respuesta.
- **Archivos PDF y SQL**: Los archivos PDF y SQL se crean automáticamente al guardar una lista
  completada. Los PDF se guardan en `Download/pobvolMyChecks/pdf` y los SQL (con sus sumas de
  comprobación y copias de imágenes) en `Download/pobvolMyChecks/sql`.

[Inicio ↑](#my-checks---ayuda-del-usuario)

---

## Deep Links

Con los **Deep Links** puede iniciar una lista de control directamente desde fuera de la app (por
ejemplo, desde una lista de tareas HTML en el navegador o mediante un código QR) y rellenar campos
automáticamente.

**Formato:**

```text
pobvolmychecks://fill?checklist=UVV&inspector=Max&location=Nave%201&notes=Escalera%2012
```

*(También se admite el esquema `mychecks://fill?...`. Los valores con espacios o caracteres
especiales deben ir codificados en URL.)*

- **Seleccionar lista de control**: `checklist` (o `checklistId`, `id`, `title`) – busca por ID o
  parte del título.
- **Precompletar campos de cabecera**: `inspector`, `location`, `date`, `notes`, `deviceId`
  (`device`, `snr`, `serial`).
- **Precompletar puntos de control/preguntas**: Cualquier parámetro adicional cuyo nombre coincida
  con el título de una pregunta rellena automáticamente ese campo de respuesta.
- **Consejo práctico**: Las hojas de cálculo como Excel o Google Sheets bloquean los esquemas URL
  personalizados por motivos de seguridad. Es preferible usar archivos HTML en el navegador o
  códigos QR (en el repositorio de GitHub hay un ejemplo con Excel y PowerShell en
  `middleware/deep_link_test`).

[Inicio ↑](#my-checks---ayuda-del-usuario)

---

## Seguridad de Datos y Exportación

**Los datos solo se almacenan en tu dispositivo. La propia aplicación no transfiere ningún dato a la
nube ni a servidores de terceros.**

Tus **ajustes personales** están en una zona segura de la app
(`/data/data/com.pobvol.mychecks/shared_prefs`).

**Las listas de control, registros y bloques de texto** se almacenan en una base de datos local
SQLite de Android (`/data/data/com.pobvol.mychecks/databases`). La app incluye una pequeña base de
datos de demostración. Puedes crear una copia de seguridad en cualquier momento desde la pantalla de
inicio (menú "Gestionar base de datos") e importarla de nuevo, cargar los datos de demostración o
restablecer la base de datos. Estas acciones sobrescriben tus datos actuales, así que realiza
siempre una copia de seguridad antes. Las copias se guardan en `Download/pobvolMyChecks/dbbackup`.

La aplicación crea automáticamente archivos **PDF** al guardar una inspección completada en
`Download/pobvolMyChecks/pdf`. Si eliminas un PDF, se volverá a crear al guardar nuevamente el
registro.

Las **imágenes** añadidas a tus respuestas se guardan en `Download/pobvolMyChecks/pictures` y se
utilizan para generar los PDFs. Si borras una imagen de esta carpeta, no aparecerá en PDFs generados
posteriormente.

Los archivos **SQL** se crean automáticamente en `Download/pobvolMyChecks/sql` junto con sus
archivos de suma de comprobación y copias de las imágenes usadas.

Los datos de tu carpeta de Descargas pueden transferirse a un PC o a la nube con otra aplicación
(por ejemplo, Autosync). **La app pobvol My Checks no transmite ningún dato.**

[Inicio ↑](#my-checks---ayuda-del-usuario)

---

## Tecnología / Arquitectura

- **Lenguaje de desarrollo**: Kotlin
- **Framework de interfaz**: Jetpack Compose & Material 3 (con soporte Edge-to-Edge)
- **Base de datos**: Room Persistence Library (SQLite con migraciones automáticas de esquema y
  borrado en cascada)
- **Creación de documentos**: API `PdfDocument` de Android (renderizado vectorial A4)
- **Procesamiento de imágenes**: Coil Compose
- **Permisos y Hardware**: Contratos de cámara, envío NFC en primer plano y Scoped Storage
  MediaStore APIs
- **Dispositivos compatibles**: Smartphones y tabletas Android
- **Idiomas soportados**: Alemán, inglés, español y francés

[Inicio ↑](#my-checks---ayuda-del-usuario)

---

## Copyright

La app **pobvol My Checks** es [Software Libre](https://en.wikipedia.org/wiki/Free_software)☯ y se
ofrece como código abierto. La app fue desarrollada con Google Android Studio y Gemini 3.5 Flash
Lite y Gemini 3.6 Flash. El código fuente está publicado
en [GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android)☯.

**CONCESIÓN DE LICENCIA**

![GPLv3 o posterior](./images/gplv3-or-later.png)

Puedes descargar, instalar, operar, modificar y redistribuir la aplicación bajo los términos de
la [GNU General Public License v3](https://www.gnu.org/licenses/gpl-3.0)☯.

**AVISO LEGAL**

La aplicación se proporciona con la esperanza de que sea útil, pero SIN NINGUNA GARANTÍA DE NINGÚN
TIPO; incluso sin la garantía implícita de COMERCIALIZACIÓN o IDONEIDAD PARA UN PROPÓSITO
PARTICULAR. El desarrollador no se hace responsable de ninguna pérdida de datos ni registros
erróneos.

**CONSENTIMIENTO**

Al hacer clic en [Aceptar y Aceptar] en el primer inicio, has confirmado que has leído, entendido y
aceptado estos términos y condiciones.

**ENLACES EXTERNOS**

El contenido de las páginas enlazadas es siempre responsabilidad del proveedor u operador
correspondiente de las páginas. Los enlaces externos están marcados con este símbolo: ☯

**DERECHOS DE AUTOR**

Copyright © 2026 Volker Pobloth, pobvol Software Services. Todos los derechos reservados.

[Inicio ↑](#my-checks---ayuda-del-usuario)
