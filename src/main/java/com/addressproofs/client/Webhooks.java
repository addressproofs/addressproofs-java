// Hand-written (kept on regeneration via .openapi-generator-ignore).
package com.addressproofs.client;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Checks the AddressProofs-Signature header of a webhook request:
 * t=&lt;unix seconds&gt;,v1=&lt;hex HMAC-SHA256 of "&lt;t&gt;.&lt;raw body&gt;" keyed with your webhook secret&gt;.
 */
public final class Webhooks {
    private Webhooks() {}

    /** True when the header is a valid signature of rawBody made within the last 5 minutes. */
    public static boolean verify(String rawBody, String header, String secret) {
        return verify(rawBody, header, secret, 300, System.currentTimeMillis() / 1000);
    }

    /** Pass the body exactly as received: re-serialising the JSON changes the bytes. */
    public static boolean verify(String rawBody, String header, String secret, long toleranceSeconds, long nowSeconds) {
        String tRaw = null;
        String v1 = null;
        for (String part : String.valueOf(header).split(",")) {
            int i = part.indexOf('=');
            if (i <= 0) continue;
            String k = part.substring(0, i).trim();
            String v = part.substring(i + 1).trim();
            if (k.equals("t")) tRaw = v;
            if (k.equals("v1")) v1 = v;
        }
        if (tRaw == null || v1 == null || v1.length() != 64) return false;
        long t;
        try {
            t = Long.parseLong(tRaw);
        } catch (NumberFormatException e) {
            return false;
        }
        if (Math.abs(nowSeconds - t) > toleranceSeconds) return false;
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] digest = mac.doFinal((t + "." + rawBody).getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder();
            for (byte b : digest) hex.append(String.format("%02x", b));
            return MessageDigest.isEqual(hex.toString().getBytes(StandardCharsets.UTF_8), v1.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            return false;
        }
    }
}
