// src/AuthService.java

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;

public class AuthService {

    private Map<String, String> usuarios; // Armazena <username, senhaHasheada>
    private static final String NOME_ARQUIVO = "usuarios.txt";

    public AuthService() {
        this.usuarios = new HashMap<>();
        carregarUsuarios();
    }

    /**
     * Registra um novo usuário, validando se o nome de usuário já existe.
     * A senha é hasheada antes de ser armazenada.
     */
    public boolean registrar(String username, String senha) {
        if (usuarios.containsKey(username)) {
            System.out.println("Erro: Nome de usuário já existe.");
            return false;
        }

        String senhaHash = gerarHash(senha);
        usuarios.put(username, senhaHash);
        salvarUsuarios();
        System.out.println("Usuário registrado com sucesso!");
        return true;
    }

    /**
     * Valida o login de um usuário.
     * Gera o hash da senha fornecida e compara com o hash armazenado.
     */
    public boolean login(String username, String senha) {
        if (!usuarios.containsKey(username)) {
            return false; // Usuário não encontrado
        }

        String senhaHashArmazenada = usuarios.get(username);
        String senhaHashFornecida = gerarHash(senha);

        return senhaHashArmazenada.equals(senhaHashFornecida);
    }

    /**
     * Este é o coração da segurança. Ele converte uma senha em um hash SHA-256.
     * O hash é uma representação de mão única; não é possível obter a senha original a partir dele.
     */
    private String gerarHash(String senha) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(senha.getBytes(StandardCharsets.UTF_8));

            // Converte o array de bytes para uma representação hexadecimal
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            // Este erro é muito improvável de acontecer com algoritmos padrão como SHA-256
            throw new RuntimeException("Erro ao gerar hash da senha.", e);
        }
    }

    private void salvarUsuarios() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(NOME_ARQUIVO))) {
            for (Map.Entry<String, String> entry : usuarios.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Erro ao salvar usuários: " + e.getMessage());
        }
    }

    private void carregarUsuarios() {
        File arquivo = new File(NOME_ARQUIVO);
        if (!arquivo.exists()) {
            return; // Se o arquivo não existe, não há usuários a carregar.
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(NOME_ARQUIVO))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(":", 2); // Divide apenas no primeiro ":"
                if (partes.length == 2) {
                    usuarios.put(partes[0], partes[1]);
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao carregar usuários: " + e.getMessage());
        }
    }
}