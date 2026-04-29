package p210f9;

import android.util.Base64;
import androidx.annotation.NonNull;
import java.nio.charset.StandardCharsets;
import java.security.PrivateKey;
import java.security.Signature;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5871r {

    /* renamed from: a */
    public PrivateKey f18464a;

    /* renamed from: a */
    public String m19738a(@NonNull String content) throws Exception {
        Signature signature = Signature.getInstance("MD5withRSA");
        signature.initSign(this.f18464a);
        signature.update(content.getBytes(StandardCharsets.UTF_8));
        return Base64.encodeToString(signature.sign(), 0);
    }

    /* renamed from: b */
    public String m19739b(@NonNull String content) throws Exception {
        Signature signature = Signature.getInstance("SHA1withRSA");
        signature.initSign(this.f18464a);
        signature.update(content.getBytes(StandardCharsets.UTF_8));
        return Base64.encodeToString(signature.sign(), 0);
    }

    public C5871r(@NonNull PrivateKey privateKey) {
        this.f18464a = privateKey;
    }
}
