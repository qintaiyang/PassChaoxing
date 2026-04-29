package p1116ya;

import com.chaoxing.core.util.C6782k;
import com.chaoxing.mobile.chat.util.C10021j;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ya.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41619b extends AbstractC41621d {

    /* renamed from: b */
    public String f151087b;

    /* renamed from: c */
    public SecretKey f151088c;

    @Override // p1116ya.AbstractC41621d
    /* renamed from: b */
    public byte[] mo168520b(byte[] input) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance(C10021j.f33519d);
            cipher.init(2, m168524h());
            return cipher.doFinal(C6782k.m24734i(new String(input)));
        } catch (Exception e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    @Override // p1116ya.AbstractC41621d
    /* renamed from: e */
    public byte[] mo168521e(byte[] input) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        try {
            Cipher cipher = Cipher.getInstance(C10021j.f33519d);
            cipher.init(1, m168524h());
            return C6782k.m24726a(cipher.doFinal(input)).getBytes();
        } catch (Exception e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: h */
    public SecretKey m168524h() throws NoSuchAlgorithmException {
        SecretKeyFactory secretKeyFactory;
        if (this.f151088c == null) {
            DESKeySpec dESKeySpec = null;
            try {
                secretKeyFactory = SecretKeyFactory.getInstance(C10021j.f33519d);
            } catch (NoSuchAlgorithmException e11) {
                e11.printStackTrace();
                secretKeyFactory = null;
            }
            try {
                dESKeySpec = new DESKeySpec(this.f151087b.getBytes());
            } catch (InvalidKeyException e12) {
                e12.printStackTrace();
            }
            try {
                this.f151088c = secretKeyFactory.generateSecret(dESKeySpec);
            } catch (InvalidKeySpecException e13) {
                e13.printStackTrace();
            }
        }
        return this.f151088c;
    }

    public C41619b(String innerKey) {
        this.f151087b = innerKey;
    }
}
