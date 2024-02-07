package com.fdmgroup.CVGenerator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import org.springframework.stereotype.Component;

@Component
public class TokenGenerator {

	public TokenGenerator() {}
	
	public String getToken(String path) {
		String generatedToken = executePowerShellScript(path);
		System.out.println("Updating database password to: " + generatedToken);
		return generatedToken;
	}

	private static String executePowerShellScript(String scriptName) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder("powershell.exe","-ExecutionPolicy", "Bypass", "-File", scriptName);
            processBuilder.redirectErrorStream(true);
            
            processBuilder.environment().put("verb", "runas"); // this runs it as an administrator to allow for the authentification policy to bypassed
            
            Process process = processBuilder.start();

            // Read the output
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            StringBuilder output = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                output.append(line).append(System.lineSeparator());
            }

            // Wait for the process to finish
            int exitCode = process.waitFor();
            System.out.println("Script executed with exit code " + exitCode);
            String token = trimToToken(output.toString());
            return token.trim();

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Error executing PowerShell script", e);
        }
    }
    
    private static String trimToToken(String response) {
    	int startOfToken = response.lastIndexOf("'Store in Vault':");
    	int endOfToken = response.indexOf("8. ");
    	return response.substring(startOfToken+17, endOfToken);
    }


}
