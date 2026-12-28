🌐 **Idioma del README:** [English](README.md) | [Deutsch](README.de.md) | [Español](README.es.md) | [Français](README.fr.md)  
📖 **Ayuda de usuario:** [Español](help/help_es.md) | [English](help/help_en.md) | [Deutsch](help/help_de.md) | [Français](help/help_fr.md)  
📋 **Historial de cambios:** [CHANGELOG.md](CHANGELOG.md)

---

<p align="center">
  <img src="help/images/pobvolMyChecksSocialMedia.jpg" width="100%" alt="pobvol My Checks Banner">
</p>

# ✅ pobvol My Checks

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)
![Platform: Android 7.0+](https://img.shields.io/badge/Android-7.0%2B%20(API%2024%2B)-3DDC84?logo=android&logoColor=white)
![Privacy: 100% Offline](https://img.shields.io/badge/Privacy-100%25%20Local%20%26%20Offline-success)
[![Latest Release](https://img.shields.io/github/v/release/pobvolcom/pobvol_My_Checks_Android?label=Release)](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest)

<img src="help/images/pobvol_my_checks.png" width="100" alt="Logo"> **pobvol My Checks** es una aplicación móvil para crear, gestionar y ejecutar listas de verificación digitales, inspecciones de seguridad y controles de equipos (como inspecciones UVV, registros de salud, mantenimiento, etc.), con generación automática de informes en PDF y gráficos estadísticos. La aplicación es Software Libre, publicado y distribuido como código abierto a través de GitHub. Desarrollada con Google Android Studio, Gemini y Antigravity.

---

## 📸 Capturas de pantalla

<img src="help/images/es/dashboard.png" width="40%" alt="Panel"> <img src="help/images/es/my-checklists.png" width="40%" alt="Mis listas de verificación">

<img src="help/images/es/fill-out-checklist.png" width="40%" alt="Ejecución de inspección"> <img src="help/images/es/my-logs.png" width="40%" alt="Mis protocolos">

<img src="help/images/es/pdf-report-es.png" width="40%" alt="Informe PDF"> <img src="help/images/es/charts.png" width="40%" alt="Gráficos">

---

## ✨ Características principales

* 📋 **[Panel](help/help_es.md#panel)**
  * Pantalla de inicio para acceder a sus listas y datos (registros)
  * Los gráficos de barras muestran el número de sus registros por estado y por mes

* 📋 **[Mis listas de control](help/help_es.md#mis-listas-de-control)**
  * Cree rápida y fácilmente sus propias listas (clientes, escaleras, máquinas, inspecciones UVV,
    etc.)
  * Acceso rápido a sus listas mediante categorías (Datos maestros, UVV, Salud, etc.)
  * Filtre sus listas por título y descripción

* 📋 **[Puntos de control / Preguntas](help/help_es.md#puntos-de-control--preguntas)**
  * Estructure su lista con ayuda de puntos de control (secciones temáticas)
  * Añada preguntas (campos) con los siguientes tipos de entrada: texto libre, número, fecha, fecha
    y hora, casilla Sí/No, selección única y múltiple de opciones libremente definibles, etiquetas
    NFC, códigos QR, coordenadas GPS, cálculos sencillos y transferencia de datos desde otra lista
  * Defina si las entradas son obligatorias u opcionales y si deben mostrarse en el resumen y en los
    gráficos
  * Configure cómo deben ordenarse los resúmenes
  * Ajuste el orden de los puntos de control y preguntas de forma flexible y sencilla

* 🔍 **[Realizar inspección](help/help_es.md#realizar-inspección)**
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

* 🔍 **[Mis registros](help/help_es.md#mis-registros)**
  * Revise los datos registrados en documentos PDF con imágenes, comprobantes PDF adjuntos y sellos
    de inspección digitales
  * Firme digitalmente los registros completados y analice los valores numéricos registrados en
    gráficos
  * Filtre los resúmenes por estado de tramitación (En progreso, Completado, Firmado)
  * Busque en los resúmenes por inspector, ubicación, fecha y preguntas/respuestas destacadas
  * Cambie la ordenación de los resúmenes – cuando sea necesario

* 🔗 **[Importación de datos mediante Deep Links](help/help_es.md#deep-links)**
  * Inicie la app mediante `pobvolmychecks://fill?...` (o `mychecks://fill?...`)
  * Comience directamente el registro de datos en una lista seleccionada
  * Transfiera datos de inspector, ubicación, fecha, notas y otras preguntas/campos

* 📥 **[Importación de datos desde archivos CSV](help/help_es.md#importar-desde-archivos-csv)**
  * Importe datos maestros como clientes, máquinas y escaleras en sus listas para reutilizarlos en
    listas de inspección
  * Importe datos de inspección para crear registros en los que solo tenga que completar los
    resultados de la inspección
  * Guarde archivos CSV en un formato definido en la carpeta de importación
    `Download/pobvolMyChecks/import/`
  * Inicie la app para ejecutar la importación automática de los datos desde los archivos CSV

* 💾 **[Gestión de datos](help/help_es.md#gestión-de-datos)**
  * Funcionalidad 100 % sin conexión – no se requiere conexión a Internet
  * La app no transmite datos a servidores externos ni a terceros
  * Cree copias de seguridad locales de su base de datos SQLite e impórtelas cuando sea necesario
  * Utilice la base de datos de demostración incluida con datos de ejemplo para conocer la app
  * Scripts auxiliares para importación SQL, importación CSV y planes de prueba de Deep Links en [
    `middleware/`](middleware/)

* ⚙️ **[Configuración](help/help_es.md#configuración)**
  * Modo de visualización: Elija el modo que mejor se adapte a usted – Sistema / Claro / Oscuro o
    personalizado
  * Pantalla / Colores: Personalice la apariencia – sus colores y tamaños de fuente
  * Registro de importación CSV: Revise el registro de las importaciones CSV realizadas, incluidos
    avisos y errores
  * Base de datos: Gestione la base de datos (exportación, importación, datos de demostración,
    restablecimiento)
  * Exportar/importar ajustes: Guarde sus ajustes personales e impórtelos cuando sea necesario
  * Carpeta de exportación/importación: Defina la carpeta de exportación/importación deseada
  * Gestionar categorías: Adapte las categorías de listas de control a sus necesidades
  * Diseñador PDF: Personalice sus documentos PDF en
    el [Diseñador PDF](help/help_es.md#diseñador-pdf)
  * Inspector y firma: Guarde su nombre y firma para poder firmar sus documentos PDF
  * Síntesis de voz: Active o desactive la lectura en voz alta (TTS)
  * Idioma: Seleccione el idioma deseado (inglés, alemán, español, francés)
  * Bloques de texto: Guarde [Bloques de texto](help/help_es.md#bloques-de-texto) para crear y
    reutilizar textos estándar

---

## 📱 Requisitos mínimos

* **Sistema operativo:** Android 7.0 (Nougat, nivel de API 24) o superior (optimizado hasta el nivel de API 37 de Android)
* **Dispositivos:** Smartphones, tabletas y dispositivos Android de escritorio / ChromeOS
* **Almacenamiento:** Aprox. 20–30 MB para la aplicación, más espacio libre adicional para bases de datos locales, fotos, informes PDF y copias de seguridad
* **Conexión a Internet:** No requerida (100 % utilizable sin conexión; la aplicación no solicita permiso de Internet)
* **Hardware y permisos opcionales:**
    * **Cámara:** Opcional – solo necesaria para fotos en protocolos y el escáner de códigos QR
    * **NFC:** Opcional – solo necesario para leer etiquetas NFC
    * **GPS / Ubicación:** Opcional – solo necesario para registrar coordenadas GPS
    * **Síntesis de voz (TTS):** Opcional – utiliza el motor Text-to-Speech instalado en el sistema

---

## 📲 Instalación (Android)

Dado que **pobvol My Checks** se desarrolla como software libre y de código abierto sin depender de Google Play, puede instalar la aplicación directamente desde GitHub en su smartphone o tablet Android.

### Opción 1: Instalación directa mediante APK (Rápida y sencilla)

1. En su dispositivo Android, abra la **[página de lanzamientos (Releases) en GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest)**.
2. Desplácese hasta la sección **Assets** y pulse sobre **`pobvol-my-checks.apk`** para descargar el archivo de instalación.
3. Abra el archivo descargado desde la barra de notificaciones o desde su aplicación **Archivos / Descargas**.
4. **Conceder permiso (si se solicita):** Por motivos de seguridad, Android bloquea de forma predeterminada las aplicaciones externas a Play Store. En la ventana emergente, pulse en **Ajustes** y active **«Permitir desde esta fuente»** para su navegador o gestor de archivos.
5. A continuación, pulse en **Instalar**.

> **Nota sobre Google Play Protect:** Si durante la instalación aparece una advertencia de Play Protect (*«Aplicación no reconocida»*), pulse en **Más detalles** y seleccione **Instalar de todas formas**. La aplicación es 100 % de código abierto (GPL-3.0) y guarda todos los datos exclusivamente de forma local en su dispositivo.

### Opción 2: Actualizaciones automáticas con Obtainium (Recomendado)

Si desea recibir futuras actualizaciones de forma cómoda y automática directamente desde GitHub, puede utilizar la aplicación gratuita de código abierto **[Obtainium](https://github.com/ImranR98/Obtainium)**:

1. Instale **Obtainium** en su dispositivo Android.
2. Abra Obtainium, pulse en **Añadir aplicación** y pegue la siguiente URL:
   ```text
   https://github.com/pobvolcom/pobvol_My_Checks_Android
   ```
3. Pulse en **Añadir** y luego en **Instalar**. A partir de ese momento, Obtainium le avisará automáticamente cuando haya nuevas versiones disponibles.

---

## 🛠️ Compilar desde el código fuente

* **Requisitos:** Android Studio (última versión estable) o JDK 11+ con Android SDK (API 37)
* Clonar y compilar el APK de depuración:
  ```bash
  git clone https://github.com/pobvolcom/pobvol_My_Checks_Android.git
  cd pobvol_My_Checks_Android
  ./gradlew :app:assembleDebug
  ```

---

## 💾 Esquema de la base de datos

<img src="help/images/sqlite-db-schema-pobvol-my-checks.jpg" alt="DB Schema">

La imagen visualiza las relaciones y la estructura de la base de datos SQLite: desde listas de verificación y puntos de control/preguntas hasta registros, respuestas, fotos, bloques de texto y tablas de consulta.

---

## 🔒 Privacidad

* **Almacenamiento 100 % local:** Todas las listas de verificación, registros de inspección, fotos, bloques de texto y configuraciones se almacenan exclusivamente de forma local en su dispositivo.
* **Sin intercambio de datos:** No se transmiten datos a servidores externos, servicios en la nube ni terceros. Usted mantiene el control total sobre sus datos de inspección en todo momento.
* [Política de privacidad (Privacy Policy)](PRIVACY_POLICY.md)

---

## ⚖️ Licencia

Puede descargar, instalar, utilizar, modificar y redistribuir la aplicación bajo los términos de la [Licencia Pública General de GNU v3](LICENSE) ([https://www.gnu.org/licenses/gpl-3.0](https://www.gnu.org/licenses/gpl-3.0)).

---

## ⚠️ Exención de responsabilidad

La Aplicación se proporciona con la esperanza de que sea útil, pero SIN GARANTÍA DE NINGÚN TIPO; ni siquiera la garantía implícita de COMERCIABILIDAD o IDONEIDAD PARA UN PROPÓSITO PARTICULAR. El Desarrollador no se hace responsable de ninguna pérdida de datos o registros erróneos.

---

## ©️ Derechos de autor

Copyright © 2026 Volker Pobloth, pobvol Software Services
