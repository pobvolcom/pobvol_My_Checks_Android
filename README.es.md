🌐 **Idioma del README:** [English](README.md) | [Deutsch](README.de.md) | [Español](README.es.md) | [Français](README.fr.md)  
📖 **Ayuda de usuario:** [Español](help/help_es.md) | [English](help/help_en.md) | [Deutsch](help/help_de.md) | [Français](help/help_fr.md)  
📋 **Historial de cambios:** [CHANGELOG.md](CHANGELOG.md)

---

<p align="center">
  <img src=".github/social-preview.png" width="100%" alt="pobvol My Checks Banner">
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

* 📋 **Gestión de listas de verificación (*Mis listas de verificación*):**
    * Cree, edite, duplique y filtre plantillas de inspección personalizadas por categoría (p. ej., UVV, Salud, Personal).
    * Tipos de entrada flexibles por punto de control: encabezado de sección, texto libre, valor numérico (con límites mín./máx. opcionales), fecha, fecha y hora, casilla de verificación, lista desplegable (combobox), selección múltiple, escaneo de etiquetas NFC y códigos QR, coordenadas GPS bajo demanda, campos de **fórmula** calculados y **otra lista** (selección de registros).
    * Configure campos obligatorios u opcionales, orden personalizado con reindexación secuencial automática, opciones de visualización en el resumen (*No*, *Sí (solo valor)*, *Sí (Título: Valor)*), ordenación en el resumen y visibilidad en gráficos.
* 🔍 **Ejecución de inspecciones y registros (*Mis protocolos*):**
    * Filtre, ordene y busque protocolos por estado (*Todos*, *Firmado*, *Completado*, *En progreso*), plantilla, mes, cliente o respuestas destacadas.
    * Registre datos del inspector, notas del cliente/equipo, posiciones GPS, escaneos NFC/QR, fotos, archivos PDF adjuntos y firmas digitales directamente en el lugar.
    * Muestre resúmenes destacados directamente en las tarjetas de protocolo (hasta 2 líneas concatenadas).
* 📄 **Diseñador de informes PDF:**
    * Genere **informes de inspección PDF A4** listos para compartir con encabezado/pie personalizables, secciones seleccionables, distintivos digitales de inspección, firma capturada, tamaños de foto configurables (*Pequeño*, *Mediano*, *Grande*) e incorporación automática de páginas PDF adjuntas.
* 📊 **Panel y gráficos:**
    * Panel interactivo con resúmenes de protocolos por estado y por mes.
    * Gráficos de evolución para protocolos y campos numéricos/fórmula con filtros de período (*Todos*, *1M*, *6M*), selección de series y **exportación de gráficos a PDF**.
* 📝 **Bloques de texto (*Bloques de texto*):**
    * Cree, organice e inserte textos estándar reutilizables para defectos recurrentes o confirmaciones sin fallos de forma fluida y sin interrupciones de teclado.
* 🔗 **Datos maestros reutilizables entre listas (*Otra lista*):**
    * Registre datos maestros recurrentes —como **clientes, equipos, ubicaciones o instrumentos de medición**— una sola vez en una lista dedicada y seleccione con un solo toque el texto de resumen de cualquier registro como respuesta en otra lista (p. ej., asignar un cliente a una inspección UVV sin volver a escribirlo).
    * Respeta el orden configurado en la lista de origen (fecha descendente por defecto o su pregunta de ordenación) y guarda el texto directamente en el protocolo para búsquedas y exportaciones PDF/SQL consistentes.
* ⚙️ **Pantalla, colores y localización:**
    * Interfaz multilingüe (inglés, alemán, español, francés) y soporte de temas (Sistema, Claro, Oscuro).
    * Personalice colores de tarjetas y botones, escala de texto y negrita, con **exportación/importación de ajustes en JSON**.
    * Nombre predeterminado del inspector configurable, síntesis de voz (TTS) y categorías personalizadas.
* 💾 **Base de datos, copias de seguridad y middleware:**
    * Almacenamiento 100 % sin conexión con Room/SQLite, selección de carpeta de exportación mediante Storage Access Framework (SAF), copia de seguridad/importación local, restablecimiento de base de datos, datos de demostración integrados y exportación SQL con suma de verificación SHA-256.
    * Scripts auxiliares para importar archivos SQL y generar planes de prueba de Deep Links en [`middleware/`](middleware/).
* 🔗 **Deep Links:**
    * Abra listas de verificación directamente mediante `pobvolmychecks://fill?...` (o `mychecks://fill?...`) con inspector, ubicación, fecha, notas y respuestas coincidentes precompletadas.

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
