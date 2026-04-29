package p570f9;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import p563f2.C32950d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33009o {

    /* renamed from: a */
    public final PrivateKey f127144a;

    public C33009o(@NonNull String privateKeyStr) {
        try {
            this.f127144a = KeyFactory.getInstance(C32950d.f126955a).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(privateKeyStr, 0)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e11) {
            e11.printStackTrace();
            throw new RuntimeException(e11);
        }
    }

    public C33009o(@NonNull PrivateKey privateKey) {
        this.f127144a = privateKey;
    }
}
