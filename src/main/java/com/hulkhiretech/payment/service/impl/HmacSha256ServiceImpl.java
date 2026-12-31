package com.hulkhiretech.payment.service.impl;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payment.constant.Constant;
import com.hulkhiretech.payment.service.interfaces.HmacSha256Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class HmacSha256ServiceImpl implements HmacSha256Service {

	@Value("${merchant-secret-key}")
	private String secretKey;

    @Override
	public String generateSignature(String jsonInput) {
		log.info("Generating HMAC-SHA256 signature for input: {}", jsonInput);

        try {
            // Create a SecretKeySpec object from the secret key
            SecretKeySpec keySpec = new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), Constant.HMAC_SHA256);

            // Initialize the HMAC-SHA256 Mac instance
            Mac mac = Mac.getInstance(Constant.HMAC_SHA256);
            mac.init(keySpec);

            // Compute the HMAC-SHA256 signature
            byte[] signatureBytes = mac.doFinal(jsonInput.getBytes(StandardCharsets.UTF_8));

            // Encode the signature in Base64
            String hmacSignature = Base64.getEncoder().encodeToString(signatureBytes);
            log.info("Generated HMAC-SHA256 signature: {}", hmacSignature);
            
            return hmacSignature;

        } catch (Exception e) {
            log.error("Error Generating HMAC-SHA256 signature",e);
            throw new RuntimeException("Failed to generate HMAC-SHA256 signature", e);
        }
	
    }

    /**    
     * Here both JsonInput & incomingHmacSignature are never be null. So we can check and take it forward.
     * @see HmacSha256Service#verifySignature(java.lang.String, java.lang.String)
     */ 
    
    @Override
    public void verifySignature(String jsonInput, String incomingHmacSignature) {
       log.info("Verifying HMAC-SHA256 signature for input: {}", jsonInput);
       
       try {
           String generatedSignature = generateSignature(jsonInput);
           boolean isValid = generatedSignature.equals(incomingHmacSignature);
           log.info("Signature verification result: {}", isValid);

           if(incomingHmacSignature == null || incomingHmacSignature.isBlank()) {
               log.error("Incoming HMAC-Signature is null or empty.");
               throw new RuntimeException("Incoming HMAC-Signature is null or empty. Payment request rejected.");
              }

              if (!isValid) {
               log.error("HMAC-SHA256 signature verification failed. Incoming signature: {}, Generated signature: {}", 
                incomingHmacSignature, generatedSignature);
                throw new RuntimeException("HMAC-SHA256 signature verification mismatch. Payment request rejected.");
              }

              log.info("HMAC-SHA256 signature verification successful.");
       
        } catch (Exception e) {
       
            log.error("Error verifying HMAC-SHA256 signature", e);
       
            throw new RuntimeException("Failed to verify HMAC-SHA256 signature", e);
       }
    }
    


}
