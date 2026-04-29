package p210f9;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import p203f2.C5836d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5869p {

    /* renamed from: a */
    public final PublicKey f18462a;

    public C5869p(@NonNull String publicKeyStr) {
        try {
            this.f18462a = KeyFactory.getInstance(C5836d.f18331a).generatePublic(new X509EncodedKeySpec(Base64.decode(publicKeyStr, 0)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            e10.printStackTrace();
            throw new RuntimeException(e10);
        }
    }

    public C5869p(@NonNull PublicKey publicKey) {
        this.f18462a = publicKey;
    }
}
