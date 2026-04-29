package p570f9;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.nio.charset.StandardCharsets;
import java.security.PrivateKey;
import java.security.Signature;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33012r {

    /* renamed from: a */
    public PrivateKey f127147a;

    /* renamed from: a */
    public String m134119a(@NonNull String content) throws Exception {
        Signature signature = Signature.getInstance("MD5withRSA");
        signature.initSign(this.f127147a);
        signature.update(content.getBytes(StandardCharsets.UTF_8));
        return Base64.encodeToString(signature.sign(), 0);
    }

    /* renamed from: b */
    public String m134120b(@NonNull String content) throws Exception {
        Signature signature = Signature.getInstance("SHA1withRSA");
        signature.initSign(this.f127147a);
        signature.update(content.getBytes(StandardCharsets.UTF_8));
        return Base64.encodeToString(signature.sign(), 0);
    }

    public C33012r(@NonNull PrivateKey privateKey) {
        this.f127147a = privateKey;
    }
}
