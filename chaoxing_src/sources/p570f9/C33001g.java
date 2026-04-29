package p570f9;

import androidx.annotation.NonNull;
import com.chaoxing.android.crypto.Ciphertext;
import com.chaoxing.android.crypto.Plaintext;
import com.chaoxing.mobile.chat.util.C10021j;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f9.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C33001g implements InterfaceC33000f {

    /* renamed from: a */
    public byte[] f127129a;

    /* renamed from: b */
    public byte[] f127130b;

    @Override // p570f9.InterfaceC33000f
    @NonNull
    /* renamed from: a */
    public Plaintext mo134098a(@NonNull Ciphertext ciphertext) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.f127129a, C10021j.f33519d);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(this.f127130b);
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        return new Plaintext(cipher.doFinal(ciphertext.getBytes()));
    }

    public C33001g(@NonNull byte[] key, @NonNull byte[] iv2) {
        this.f127129a = key;
        this.f127130b = iv2;
    }
}
