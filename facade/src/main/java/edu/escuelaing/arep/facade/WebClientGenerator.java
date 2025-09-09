package edu.escuelaing.arep.facade;

/**
 * Genera el cliente web HTML+JS
 */
public class WebClientGenerator {
    
    public static String generateWebClient() {
        return "<!DOCTYPE html>\n" +
                "<html>\n" +
                "<head>\n" +
                "    <title>Servidor Web Key-Value</title>\n" +
                "    <meta charset=\"UTF-8\">\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                "    <style>\n" +
                "        body {margin: 40px; }\n" +
                "        .container { max-width: 600px; }\n" +
                "        .form-group { margin-bottom: 15px; }\n" +
                "        label { display: block;}\n" +
                "        input[type=\"text\"] { width: 100%;}\n" +
                "        button { background-color: #007bff; color: white;}\n" +
                "        button:hover { background-color: #0056b3; }\n" +
                "        .result { margin-top: 20px; }\n" +
                "        .error { border-color: #dc3545; background-color: #f8d7da; }\n" +
                "        .success { border-color: #28a745; background-color: #d4edda; }\n" +
                "    </style>\n" +
                "</head>\n" +
                "<body>\n" +
                "    <div class=\"container\">\n" +
                "        <h1>Distributed Key-Value Storage</h1>\n" +
                "        \n" +
                "        <h2>Set Key-Value</h2>\n" +
                "        <div class=\"form-group\">\n" +
                "            <label for=\"setKey\">Key:</label>\n" +
                "            <input type=\"text\" id=\"setKey\">\n" +
                "        </div>\n" +
                "        <div class=\"form-group\">\n" +
                "            <label for=\"setValue\">Value:</label>\n" +
                "            <input type=\"text\" id=\"setValue\">\n" +
                "        </div>\n" +
                "        <button onclick=\"setKeyValue()\">Set Value</button>\n" +
                "        <div id=\"setResult\" class=\"result\" style=\"display:none;\"></div>\n" +
                "        \n" +
                "        <h2>Get Value</h2>\n" +
                "        <div class=\"form-group\">\n" +
                "            <label for=\"getKey\">Key:</label>\n" +
                "            <input type=\"text\" id=\"getKey\">\n" +
                "        </div>\n" +
                "        <button onclick=\"getKeyValue()\">Get Value</button>\n" +
                "        <div id=\"getResult\" class=\"result\" style=\"display:none;\"></div>\n" +
                "    </div>\n" +
                "\n" +
                "    <script>\n" +
                "        function setKeyValue() {\n" +
                "            const key = document.getElementById('setKey').value.trim();\n" +
                "            const value = document.getElementById('setValue').value.trim();\n" +
                "            \n" +
                "            if (!key || !value) {\n" +
                "                showResult('setResult', 'Key and value are required', 'error');\n" +
                "                return;\n" +
                "            }\n" +
                "            \n" +
                "            const xhr = new XMLHttpRequest();\n" +
                "            xhr.onload = function() {\n" +
                "                try {\n" +
                "                    const response = JSON.parse(this.responseText);\n" +
                "                    if (this.status === 200) {\n" +
                "                        showResult('setResult', 'Key \"' + response.key + '\" set successfully with value \"' + response.value + '\"', 'success');\n" +
                "                    } else {\n" +
                "                        showResult('setResult', 'Error: ' + (response.error || 'Unknown error'), 'error');\n" +
                "                    }\n" +
                "                } catch (e) {\n" +
                "                    showResult('setResult', 'Error parsing response', 'error');\n" +
                "                }\n" +
                "            };\n" +
                "            xhr.onerror = function() {\n" +
                "                showResult('setResult', 'Network error', 'error');\n" +
                "            };\n" +
                "            \n" +
                "            xhr.open('GET', '/setkv?key=' + encodeURIComponent(key) + '&value=' + encodeURIComponent(value));\n" +
                "            xhr.send();\n" +
                "        }\n" +
                "        \n" +
                "        function getKeyValue() {\n" +
                "            const key = document.getElementById('getKey').value.trim();\n" +
                "            \n" +
                "            if (!key) {\n" +
                "                showResult('getResult', 'Key is required', 'error');\n" +
                "                return;\n" +
                "            }\n" +
                "            \n" +
                "            const xhr = new XMLHttpRequest();\n" +
                "            xhr.onload = function() {\n" +
                "                try {\n" +
                "                    const response = JSON.parse(this.responseText);\n" +
                "                    if (this.status === 200) {\n" +
                "                        showResult('getResult', 'Key \"' + response.key + '\" has value: \"' + response.value + '\"', 'success');\n" +
                "                    } else if (this.status === 404) {\n" +
                "                        showResult('getResult', 'Key \"' + key + '\" not found', 'error');\n" +
                "                    } else {\n" +
                "                        showResult('getResult', 'Error: ' + (response.error || 'Unknown error'), 'error');\n" +
                "                    }\n" +
                "                } catch (e) {\n" +
                "                    showResult('getResult', 'Error parsing response', 'error');\n" +
                "                }\n" +
                "            };\n" +
                "            xhr.onerror = function() {\n" +
                "                showResult('getResult', 'Network error', 'error');\n" +
                "            };\n" +
                "            \n" +
                "            xhr.open('GET', '/getkv?key=' + encodeURIComponent(key));\n" +
                "            xhr.send();\n" +
                "        }\n" +
                "        \n" +
                "        function showResult(elementId, message, type) {\n" +
                "            const element = document.getElementById(elementId);\n" +
                "            element.textContent = message;\n" +
                "            element.className = 'result ' + type;\n" +
                "            element.style.display = 'block';\n" +
                "        }\n" +
                "    </script>\n" +
                "</body>\n" +
                "</html>";
    }
}
