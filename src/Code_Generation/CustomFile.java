package Code_Generation;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CustomFile {
    private static FileWriter htmlWriter;
    private static FileWriter cssWriter;
    private static FileWriter jsWriter;

    private static final List<String> jsVariables = new ArrayList<>();
    private static final List<String> jsFunctions = new ArrayList<>();
    private static final List<String> jsListeners = new ArrayList<>();

    public static void init(String htmlPath, String cssPath, String jsPath) throws IOException {
        if (htmlWriter == null) {
            htmlWriter = new FileWriter(htmlPath);
            writeToFile(htmlWriter, """
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                      <meta charset="UTF-8">
                      <meta name="viewport" content="width=device-width, initial-scale=1.0">
                      <title>Product App</title>
                      <link rel="stylesheet" href="style.css">
                    </head>
                    <body>
                    <main class="main-tag">
                    """);
        }
        if (cssWriter == null) cssWriter = new FileWriter(cssPath);
        if (jsWriter == null) jsWriter = new FileWriter(jsPath);
    }

    public static void writeHTML(String text) {
        writeToFile(htmlWriter, text);
    }

    public static void writeCSS(String text) {
        writeToFile(cssWriter, text);
    }

    public static void addJSVariable(String code) {
        jsVariables.add(code);
    }

    public static void addJSFunction(String code) {
        jsFunctions.add(code);
    }

    public static void addJSListener(String code) {
        jsListeners.add(code);
    }

    private static void flushJS() {
        try {
            for (String v : jsVariables) jsWriter.write(v);
            for (String f : jsFunctions) jsWriter.write(f);
            for (String l : jsListeners) jsWriter.write(l);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void writeToFile(FileWriter writer, String text) {
        try {
            if (writer != null) {
                writer.write(text);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void close() {
        try {
            flushJS();

            if (htmlWriter != null) {
                writeToFile(htmlWriter, """
                        </main>
                        <script src="script.js"></script>
                        </body>
                        </html>""");
                htmlWriter.close();
            }
            if (cssWriter != null) cssWriter.close();
            if (jsWriter != null) {
                writeToFile(jsWriter, "(function init() {\n" +
                        "  renderProductCard();\n" +
                        "\n" +
                        "  renderList();\n" +
                        "\n" +
                        "  state.showDialog = false;\n" +
                        "  renderDialog();\n" +
                        "})();");
                jsWriter.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String kebabToCamel(String input) {
        StringBuilder result = new StringBuilder();
        boolean capitalizeNext = false;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '-') {
                capitalizeNext = true;
            } else {
                if (capitalizeNext) {
                    result.append(Character.toUpperCase(c));
                    capitalizeNext = false;
                } else {
                    result.append(c);
                }
            }
        }
        return result.toString();
    }
}
