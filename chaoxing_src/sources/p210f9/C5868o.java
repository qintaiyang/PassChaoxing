package p210f9;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import p203f2.C5836d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5868o {

    /* renamed from: a */
    public final PrivateKey f18461a;

    public C5868o(@NonNull String privateKeyStr) {
        try {
            this.f18461a = KeyFactory.getInstance(C5836d.f18331a).generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(privateKeyStr, 0)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            e10.printStackTrace();
            throw new RuntimeException(e10);
        }
    }

    public C5868o(@NonNull PrivateKey privateKey) {
        this.f18461a = privateKey;
    }
}
