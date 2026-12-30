# Eclipse RCP Screenshot Capture

## About

Eclipse RCP screenshot tool that captures the screen, crops a region in a scaled preview window, and saves it as a PNG.

## Context

This repository has two Eclipse projects:

- [`mckelvym.capture`](mckelvym.capture): the plugin. It has the application, the window, the capture command and the preferences.
- [`mckelvym.capture.feature`](mckelvym.capture.feature): the feature that the product uses for an export.

## Screenshot Capture

![The Screenshot Capture window](doc/screenshot-capture.png)

The window has three buttons: **New Capture**, **Preferences** and **Close**. The **File** menu has the commands **Capture**, **Preferences** and **Exit**. The key Ctrl+C (Command+C on macOS) also starts a capture.

When you click **New Capture**, the tool copies the full screen. Then it opens the window **Crop Screenshot Region**. This window shows the copy at a smaller size. When you change the size of the window, the image changes to the new size. Drag the mouse to select a region. When you release the mouse button, the tool saves the region at full size as a PNG file. The window stays open, so you can save more regions.

The file name is a prefix and the date and time, for example `Capture 2026-12-30 05.04.07 PM.png`. On the preferences page **Capture Preferences**, you can set these items:

- The folder for the files. The default is your home folder.
- The file name prefix and the date format.
- A message after each save.
- The initial size of the crop window, as a percentage of the screen. The default is 30 percent.

### Run Screenshot Capture on macOS

These steps use macOS on Apple silicon and the latest release of the [Eclipse platform](https://download.eclipse.org/eclipse/downloads/). Step 2 finds the latest release. Step 4 finds the Java version that this release needs.

Before you start, clone this repository. Do all the steps in the same terminal window.

1. Make an empty folder and go to it:

   ```sh
   mkdir capture-run
   cd capture-run
   ```

2. Find the name of the latest Eclipse release:

   ```sh
   ECLIPSE_BUILD=$(curl -s https://download.eclipse.org/eclipse/downloads/data.json | grep -oE 'R-[0-9.]+-[0-9]{12}' | head -1)
   ECLIPSE_VERSION=$(echo "$ECLIPSE_BUILD" | cut -d- -f2)
   echo "$ECLIPSE_BUILD"
   ```

3. Download the Eclipse platform and extract it:

   ```sh
   curl -L -O "https://download.eclipse.org/eclipse/downloads/drops4/$ECLIPSE_BUILD/eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   tar -xzf "eclipse-platform-$ECLIPSE_VERSION-macosx-cocoa-aarch64.tar.gz"
   ```

4. Find the Java version that Eclipse needs, and find a JDK for it:

   ```sh
   ECLIPSE="$PWD/Eclipse.app/Contents/Eclipse"
   JAVA_VERSION=$(grep -o 'requiredJavaVersion=[0-9]*' "$ECLIPSE/eclipse.ini" | cut -d= -f2)
   JDK_HOME=$(/usr/libexec/java_home -v "$JAVA_VERSION+")
   JDK_VERSION=$("$JDK_HOME/bin/java" -XshowSettings:properties -version 2>&1 | awk -F' = ' '/java.specification.version/ {print $2}')
   echo "Eclipse needs Java $JAVA_VERSION. The JDK is version $JDK_VERSION: $JDK_HOME"
   ```

   The JDK version must be equal to or more than the Java version. If it is less, install a JDK of the necessary version, for example from [Amazon Corretto](https://aws.amazon.com/corretto/) or [Eclipse Temurin](https://adoptium.net/temurin/releases/). Then do this step again. If no applicable JDK is installed, `java_home` gives a different JDK and shows no error.

5. Download log4j 1.2.12 to the `lib` folder of the plugin. Change `REPO` to the path of your clone:

   ```sh
   REPO=~/eclipse-rcp-screenshot-capture
   PLUGIN="$REPO/mckelvym.capture"
   mkdir -p "$PLUGIN/lib"
   curl -L -o "$PLUGIN/lib/log4j-1.2.12.jar" https://repo1.maven.org/maven2/log4j/log4j/1.2.12/log4j-1.2.12.jar
   ```

   The plugin manifest needs the file `lib/log4j-1.2.12.jar`.

6. Compile the plugin:

   ```sh
   ECLIPSE_JARS=$(find "$ECLIPSE/plugins" -name '*.jar' | tr '\n' ':')
   mkdir -p build/classes
   "$JDK_HOME/bin/javac" -nowarn -cp "$ECLIPSE_JARS:$PLUGIN/lib/log4j-1.2.12.jar" -d build/classes $(find "$PLUGIN/src" -name '*.java')
   ```

7. Make the plugin jar and copy it to the `dropins` folder of Eclipse:

   ```sh
   cp -R "$PLUGIN/plugin.xml" "$PLUGIN/META-INF" "$PLUGIN/icons" "$PLUGIN/lib" "$PLUGIN/product_lg.gif" "$PLUGIN/splash.bmp" "$PLUGIN/plugin_customization.ini" "$PLUGIN/src/log4j.properties" build/classes/
   (cd build/classes && "$JDK_HOME/bin/jar" cfm ../mckelvym.capture_1.0.0.jar META-INF/MANIFEST.MF .)
   mkdir -p "$ECLIPSE/dropins"
   cp build/mckelvym.capture_1.0.0.jar "$ECLIPSE/dropins/"
   ```

8. Start Screenshot Capture:

   ```sh
   Eclipse.app/Contents/MacOS/eclipse -vm "$JDK_HOME/lib/libjli.dylib" -application mckelvym.capture.application -product mckelvym.capture.product -data "$PWD/workspace"
   ```

   Use the two options `-application` and `-product`. Without `-application`, Eclipse starts its own workbench with the Screenshot Capture name, and the preferences have no values.

9. If the window does not come to the front, click **Eclipse** in the Dock.

10. To include the windows of other applications in a capture, give the permission **Screen Recording** to `Eclipse.app`. Open **System Settings**, go to **Privacy & Security** > **Screen & System Audio Recording**, and add `Eclipse.app`. Then start Screenshot Capture again. Without this permission, a capture shows only the desktop and the windows of Screenshot Capture.

These steps were tested on macOS 26.7 with Eclipse 4.42 and JDK 25.

Known limitations:

- On macOS 26.7, the window **Crop Screenshot Region** stays white. It does not show the screen copy, but it shows the red selection rectangle. The saved PNG files contain the correct region.
- The Screenshot Capture window shows in the capture. The tool makes the window transparent before the copy, but the change does not occur before the copy.
- The crop window does not keep the aspect ratio of the screen. When you change the size of the window, the image stretches.
- Each release of the mouse button saves a file. You cannot cancel a selection.
- `capture.product` includes the Windows 32-bit SWT fragment. These steps do not use the product export.
- The description, copyright and license in `feature.xml` are the placeholder text of the feature template.

## Credits

- [`SWTResourceManager`](mckelvym.capture/src/org/eclipse/wb/swt/SWTResourceManager.java) is from WindowBuilder, © 2011 Google, Inc., under the [Eclipse Public License 1.0](https://www.eclipse.org/legal/epl-v10.html).
- `product_lg.gif` and the images in `icons` are from the Eclipse RCP application templates, under the Eclipse Public License.
- [log4j](https://logging.apache.org/log4j/1.x/) 1.2.12 is from the Apache Software Foundation, under the [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0).
