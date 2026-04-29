package p195e5;

import android.text.TextUtils;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: e5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5797a {

    /* renamed from: a */
    public static final char[] f18199a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    public static String m19530a(final byte[] bytes) {
        int length;
        if (bytes == null || (length = bytes.length) <= 0) {
            return null;
        }
        char[] cArr = new char[length << 1];
        int i9 = 0;
        for (byte b2 : bytes) {
            int i10 = i9 + 1;
            char[] cArr2 = f18199a;
            cArr[i9] = cArr2[(b2 >> 4) & 15];
            i9 += 2;
            cArr[i10] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: b */
    public static String m19531b(String key, String data) throws NoSuchAlgorithmException, InvalidKeyException {
        if (TextUtils.isEmpty(key) || TextUtils.isEmpty(data)) {
            return null;
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(key.getBytes(), "HmacSHA256"));
            return m19530a(mac.doFinal(data.getBytes()));
        } catch (Exception e10) {
            e10.printStackTrace();
            return "";
        }
    }
}
