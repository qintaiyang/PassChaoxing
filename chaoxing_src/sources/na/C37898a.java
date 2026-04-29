package na;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: na.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37898a {
    /* renamed from: a */
    public static byte[] m155881a(@NonNull InputStream in2) throws NoSuchAlgorithmException, IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[262144];
            while (true) {
                int i11 = in2.read(bArr);
                if (i11 == -1) {
                    return messageDigest.digest();
                }
                messageDigest.update(bArr, 0, i11);
            }
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: b */
    public static byte[] m155882b(@NonNull String input) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(input.getBytes(StandardCharsets.UTF_8));
            return messageDigest.digest();
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: c */
    public static byte[] m155883c(@NonNull byte[] bytes) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            return messageDigest.digest();
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}
