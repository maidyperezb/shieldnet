package com.example.security;

import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class SecurityDemoApplication {

	public static void main(String[] args) {
		configureNpcapLibraryPath();
		SpringApplication.run(SecurityDemoApplication.class, args);
	}

	/**
	 * Npcap instala sus DLL en {@code %SystemRoot%\System32\Npcap}, una carpeta
	 * que JNA no busca por defecto. Sin esta ruta pcap4j no encuentra
	 * {@code wpcap.dll} aunque Npcap esté instalado, y la captura de tráfico
	 * falla con {@link UnsatisfiedLinkError}.
	 */
	private static void configureNpcapLibraryPath() {
		if (System.getProperty("jna.library.path") != null) {
			return;
		}

		String systemRoot = System.getenv("SystemRoot");
		if (systemRoot == null) {
			return;
		}

		Path npcapDirectory = Path.of(systemRoot, "System32", "Npcap");
		if (Files.isDirectory(npcapDirectory)) {
			System.setProperty("jna.library.path", npcapDirectory.toString());
		}
	}
}
