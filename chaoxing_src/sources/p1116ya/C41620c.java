package p1116ya;

import com.chaoxing.core.util.C6782k;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ya.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41620c extends AbstractC41621d {
    @Override // p1116ya.AbstractC41621d
    /* renamed from: b */
    public byte[] mo168520b(byte[] input) {
        throw new UnsupportedOperationException();
    }

    @Override // p1116ya.AbstractC41621d
    /* renamed from: e */
    public byte[] mo168521e(byte[] input) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(input);
            return C6782k.m24726a(messageDigest.digest()).getBytes();
        } catch (Exception e11) {
            throw new IllegalArgumentException(e11);
        }
    }
}
