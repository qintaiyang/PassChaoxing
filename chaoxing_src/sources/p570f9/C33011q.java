package p570f9;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.nio.charset.StandardCharsets;
import java.security.PublicKey;
import java.security.Signature;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33011q {

    /* renamed from: a */
    public PublicKey f127146a;

    /* renamed from: a */
    public boolean m134117a(@NonNull String content, @NonNull String sign) throws Exception {
        Signature signature = Signature.getInstance("MD5withRSA");
        signature.initVerify(this.f127146a);
        signature.update(content.getBytes(StandardCharsets.UTF_8));
        return signature.verify(Base64.decode(sign, 0));
    }

    /* renamed from: b */
    public boolean m134118b(@NonNull String content, @NonNull String sign) throws Exception {
        Signature signature = Signature.getInstance("SHA1withRSA");
        signature.initVerify(this.f127146a);
        signature.update(content.getBytes(StandardCharsets.UTF_8));
        return signature.verify(Base64.decode(sign, 0));
    }

    public C33011q(@NonNull PublicKey publicKey) {
        this.f127146a = publicKey;
    }
}
