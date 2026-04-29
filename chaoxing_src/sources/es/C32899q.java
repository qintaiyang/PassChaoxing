package es;

import androidx.annotation.NonNull;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: es.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32899q {

    /* renamed from: a */
    public static final byte[] f126773a = "0123456789ABCDEF".getBytes(StandardCharsets.US_ASCII);

    @NonNull
    /* renamed from: a */
    public static String m133725a(@NonNull byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length * 2];
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = i11 * 2;
            byte[] bArr3 = f126773a;
            bArr2[i12] = bArr3[(b11 & 255) >>> 4];
            bArr2[i12 + 1] = bArr3[b11 & 15];
        }
        return new String(bArr2, StandardCharsets.UTF_8);
    }

    @NonNull
    /* renamed from: b */
    public static String m133726b(@NonNull String str) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
        return m133725a(messageDigest.digest()).toLowerCase();
    }
}
