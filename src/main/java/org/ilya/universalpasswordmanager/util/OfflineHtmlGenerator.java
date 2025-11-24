package org.ilya.universalpasswordmanager.util;

import org.springframework.stereotype.Service;

@Service
public class OfflineHtmlGenerator {

    public String generate(String base64Ciphertext, String base64Iv, String expectedHash, String salt) {
        return """
            <html>
            <head>
                <meta charset="utf-8">
                <title>Офлайн хранилище</title>
                <style>
                    body {
                        display: flex;
                        flex-direction: column;
                        align-items: center;
                        font-family: Arial, sans-serif;
                        margin: 40px;
                        background-color: #f5f5f5;
                        color: #333;
                    }
        
                    h2 {
                        color: #2c3e50;
                    }
        
                    input[type='password'] {
                        padding: 10px;
                        font-size: 16px;
                        border: 1px solid #ccc;
                        border-radius: 4px;
                        width: 300px;
                    }
        
                    button {
                        margin-left: 10px;
                        margin-top: 30px;
                        padding: 10px 20px;
                        font-size: 16px;
                        color: white;
                        background-color: #3498db;
                        border: none;
                        border-radius: 4px;
                        cursor: pointer;
                    }
        
                    button:hover {
                        background-color: #2980b9;
                    }
        
                    pre {
                        height: 100%;
                        width: 25%;
                        margin-top: 20px;
                        padding: 15px;
                        white-space: pre-wrap;
                        word-wrap: break-word;
                        overflow-y: auto;
                    }
            
                    #output {
                        margin-top: 30px;
                    }
           
                    .vault-entry {
                        width: 90%;
                        max-width: 600px;
                        background-color: #ffffff;
                        border: 1px solid #ddd;
                        border-radius: 8px;
                        padding: 15px 20px;
                        margin-bottom: 20px;
                        box-shadow: 0 2px 6px rgba(0, 0, 0, 0.05);
                        font-size: 16px;
                        line-height: 1.6;
                    }
                </style>
            </head>
            <body>
                <h2>Введите мастер-пароль:</h2>
                <input type='password' id='pwd'>
                <button onclick='decrypt()'>Открыть хранилище</button>
                <pre id='output'></pre>

                <script>
            """ +
                "const encryptedData = '" + base64Ciphertext + "';\n" +
                "const iv = '" + base64Iv + "';\n" +
                "const expectedHash = '" + expectedHash + "';\n" +
                "const salt = '" + salt + "';\n" +
                """
                        async function decrypt() {
                            const pwd = document.getElementById('pwd').value;
                            const key = await deriveKey(pwd);
                            try {
                                const decrypted = await decryptData(encryptedData, iv, key);
                                const hash = await sha256(decrypted);
                                if (hash !== expectedHash) {
                                    alert('Неверный пароль или повреждённые данные');
                                    return;
                                }
                                document.getElementById('output').innerHTML = formatVaultEntries(JSON.parse(decrypted));
                            } catch (e) {
                                alert('Ошибка при расшифровке');
                            }
                        }
    
                        async function deriveKey(password) {
                            const enc = new TextEncoder();
                            const keyMaterial = await window.crypto.subtle.importKey(
                                'raw', enc.encode(password), { name: 'PBKDF2' }, false, ['deriveKey']
                            );
                            return await window.crypto.subtle.deriveKey(
                                {
                                    name: 'PBKDF2',
                                    salt: enc.encode(salt),
                                    iterations: 100000,
                                    hash: 'SHA-256'
                                },
                                keyMaterial,
                                { name: 'AES-GCM', length: 256 },
                                false,
                                ['decrypt']
                            );
                        }
    
                        async function decryptData(base64Data, base64Iv, key) {
                            const data = Uint8Array.from(atob(base64Data), c => c.charCodeAt(0));
                            const ivBytes = Uint8Array.from(atob(base64Iv), c => c.charCodeAt(0));
                            const decrypted = await window.crypto.subtle.decrypt(
                                {
                                    name: 'AES-GCM',
                                    iv: ivBytes
                                },
                                key,
                                data
                            );
                            return new TextDecoder().decode(decrypted);
                        }
    
                        async function sha256(message) {
                            const msgBuffer = new TextEncoder().encode(message);
                            const hashBuffer = await crypto.subtle.digest('SHA-256', msgBuffer);
                            const hashArray = Array.from(new Uint8Array(hashBuffer));
                            return hashArray.map(b => b.toString(16).padStart(2, '0')).join('');
                        }
    
                        function formatVaultEntries(entries) {
                                    if (!Array.isArray(entries)) return '<p>Данные повреждены или имеют неверный формат</p>';
               
                                    return entries.map(entry => `
                                        <div class="vault-entry">
                                            <div><strong>Сайт:</strong> ${entry.url || '-'}</div>
                                            <div><strong>Логин:</strong> ${entry.login || '-'}</div>
                                            <div><strong>Пароль:</strong> ${entry.password || '-'}</div>
                                            <div><strong>Комментарий:</strong> ${entry.note || '-'}</div>
                                        </div>
                                    `).join('');
                                }
                    </script>
                </body>
                </html>
                """;
    }
}
