🌐
**Idioma:** [English](README.md) | [Deutsch](README.de.md) | [Español](README.es.md) | [Français](README.fr.md)  
📖 **Ayuda de
usuario:** [Español](help/help_es.md) | [English](help/help_en.md) | [Deutsch](help/help_de.md) | [Français](help/help_fr.md)

---

# ✅ pobvol My Checks

![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)
![Platform: Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Privacy: 100% Offline](https://img.shields.io/badge/Privacy-100%25%20Local%20%26%20Offline-success)

<img src="help/images/pobvol_my_checks.png" width="100" alt="Logo"> **My Checks** es una aplicación móvil para crear, gestionar y ejecutar listas de verificación digitales, inspecciones de seguridad y controles de equipos (como inspecciones UVV), con generación automática de informes en PDF. La aplicación es Software Libre, publicado y distribuido como código abierto a través de GitHub. La aplicación fue desarrollada con Google Android Studio y Gemini 3.5 Flash Lite y Gemini 3.6 Flash.

---

## 📸 Capturas de pantalla

<img src="help/images/es/dashboard.png" width="40%" alt="Dashboard"> <img src="help/images/es/my-checklists.png" width="40%" alt="Checklists">
<img src="help/images/es/fill-out-checklist.png" width="40%" alt="Inspection"> <img src="help/images/es/pdf.png" width="40%" alt="PDF">

---

## ✨ Características principales

* 📋 **Gestión de listas de verificación (*My Checklists*):**
  * Cree, duplique y filtre plantillas de inspección personalizadas por categoría (p. ej., UVV, Salud, Personal).
  * Tipos de entrada flexibles por punto de control: texto libre, valores numéricos, fecha, fecha y
    hora, casillas de verificación, listas desplegables (combobox), selección múltiple, así como
    escaneo de etiquetas NFC y códigos QR.
  * Configure campos obligatorios u opcionales, establezca un orden de clasificación personalizado
    con reindexación secuencial automática y configure opciones de **«Mostrar en el resumen del
    protocolo»** (*No*, *Sí (solo valor)*, *Sí (Título: Valor)*).
* 🔍 **Ejecución de inspecciones (*My Logs*):**
    * Filtre y busque registros de inspección por estado (*Todos*, *Completado*, *En progreso*),
      plantilla, cliente o respuestas destacadas.
  * Registre datos del inspector, notas del cliente/equipo, escaneos NFC y documentación fotográfica directamente en el lugar.
    * Muestre resúmenes destacados directamente en las tarjetas de protocolo (hasta 2 líneas
      concatenadas).
    * Genere **informes de inspección en PDF** listos para compartir con alineación inteligente
      izquierda/derecha, protección contra encabezados y firmas huérfanas, distintivos digitales de
      inspección y formato de fecha/hora de 12 horas AM/PM.
* 📝 **Bloques de texto (*Text Blocks*):**
    * Cree, organice e inserte textos estándar reutilizables para defectos recurrentes o
      confirmaciones sin fallos de forma fluida y sin interrupciones de teclado.
* ⚙️ **Configuración, localización y actualizaciones:**
  * Interfaz multilingüe (inglés, alemán, español, francés) y soporte de temas (Sistema, Claro, Oscuro).
  * Nombre predeterminado del inspector configurable, comentarios de voz (TTS) y categorías personalizadas.
  * Comprobador de **actualizaciones de GitHub** integrado para detectar nuevos lanzamientos, ver
    notas de versión, descargar APK con barra de progreso e iniciar actualizaciones desde la
    aplicación.
* 💾 **Base de datos y copias de seguridad:**
  * Capacidad 100 % sin conexión con exportación/importación local de copias de seguridad, restablecimiento de base de datos y datos de demostración integrados.

---

## 💾 Gráfico de base de datos

<img src="help/images/sqlite-db-schema-pobvol-my-checks.jpg" alt="DB Schema">

La imagen visualiza con precisión las relaciones y la estructura de la base de datos SQLite: desde listas de verificación hasta puntos de control/preguntas, registros, respuestas, fotos, módulos de texto y tablas de consulta.

---

## 🔒 Privacidad

* **Almacenamiento 100 % local:** Todas las listas de verificación, registros de inspección, fotos, bloques de texto y configuraciones se almacenan exclusivamente de forma local en su dispositivo.

* **Sin intercambio de datos:** No se transmiten datos a servidores externos, servicios en la nube ni terceros. Usted mantiene el control total sobre sus datos de inspección en todo momento.

* [Privacy Policy](PRIVACY_POLICY.md)

---

## ⚖️ Licencia

Puede descargar, instalar, utilizar, modificar y redistribuir la aplicación bajo los términos de la Licencia Pública General de GNU v3 (GNU General Public License v3).  
Consulte [https://www.gnu.org/licenses/gpl-3.0](https://www.gnu.org/licenses/gpl-3.0)

---

## ⚠️ Exención de responsabilidad

La Aplicación se proporciona con la esperanza de que sea útil, pero SIN GARANTÍA DE NINGÚN TIPO; ni siquiera la garantía implícita de COMERCIABILIDAD o IDONEIDAD PARA UN PROPÓSITO PARTICULAR. El Desarrollador no se hace responsable de ninguna pérdida de datos o registros erróneos.

---

## ©️ Derechos de autor

Copyright © 2026 Volker Pobloth, pobvol Software Services

## 📲 Instalación (Android)

Dado que **pobvol My Checks** se desarrolla como software libre y de código abierto sin depender de Google Play, puedes instalar la aplicación directamente desde GitHub en tu smartphone o tablet Android.

### Opción 1: Instalación directa mediante APK (Rápida y sencilla)

1. En tu dispositivo Android, abre la **[página de lanzamientos (Releases) en GitHub](https://github.com/pobvolcom/pobvol_My_Checks_Android/releases/latest)**.
2. Desplázate hasta el final a la sección **Assets** y pulsa sobre **`app-release.apk`** para descargar el archivo de instalación.
3. Abre el archivo descargado desde la barra de notificaciones o desde tu aplicación **Archivos / Descargas**.
4. **Conceder permiso (si se solicita):** Por motivos de seguridad, Android bloquea de forma predeterminada las aplicaciones externas a Play Store. En la ventana emergente, pulsa en **Ajustes** y activa **«Permitir desde esta fuente»** para tu navegador o gestor de archivos.
5. A continuación, pulsa en **Instalar**.

> **Nota sobre Google Play Protect:** Si durante la instalación aparece una advertencia de Play Protect (*«Aplicación no reconocida»*), pulsa en **Más detalles** y selecciona **Instalar de todas formas**. La aplicación es 100 % de código abierto (GPL-3.0) y guarda todos los datos exclusivamente de forma local en tu dispositivo.

---

### Opción 2: Actualizaciones automáticas con Obtainium (Recomendado)

Si deseas recibir futuras actualizaciones de forma cómoda y automática directamente desde GitHub, te recomendamos la aplicación gratuita de código abierto **[Obtainium](https://github.com/ImranR98/Obtainium)**:

1. Instala **Obtainium** en tu dispositivo Android.
2. Abre Obtainium, pulsa en **Añadir aplicación** y pega la siguiente URL:
   ```text
   [https://github.com/pobvolcom/pobvol_My_Checks_Android](https://github.com/pobvolcom/pobvol_My_Checks_Android)
3. ​Pulsa en Añadir y luego en Instalar. A partir de ese momento, Obtainium te avisará automáticamente cuando haya nuevas versiones disponibles. 

