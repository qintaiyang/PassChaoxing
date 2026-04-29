package y70;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y70.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C41603b implements InterfaceC41607f {

    /* renamed from: a */
    public Mac f151033a;

    /* renamed from: b */
    public int f151034b;

    /* renamed from: c */
    public String f151035c;

    @Override // y70.InterfaceC41607f
    /* renamed from: a */
    public int mo168445a() {
        return this.f151034b;
    }

    @Override // y70.InterfaceC41607f
    /* renamed from: b */
    public void mo168446b(byte[] bArr) throws InvalidKeyException {
        try {
            this.f151033a.init(new SecretKeySpec(bArr, this.f151035c));
        } catch (InvalidKeyException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // y70.InterfaceC41607f
    /* renamed from: c */
    public byte[] mo168447c(byte[] bArr) {
        return this.f151033a.doFinal(bArr);
    }

    /* renamed from: d */
    public byte[] m168448d() {
        return this.f151033a.doFinal();
    }

    /* renamed from: e */
    public void m168449e(byte[] bArr) throws IllegalStateException {
        try {
            this.f151033a.update(bArr);
        } catch (IllegalStateException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: f */
    public void m168450f(byte[] bArr, int i11, int i12) throws IllegalStateException {
        try {
            this.f151033a.update(bArr, i11, i12);
        } catch (IllegalStateException e11) {
            throw new RuntimeException(e11);
        }
    }

    public C41603b(String str) throws NoSuchAlgorithmException {
        this.f151035c = str;
        try {
            Mac mac = Mac.getInstance(str);
            this.f151033a = mac;
            this.f151034b = mac.getMacLength();
        } catch (NoSuchAlgorithmException e11) {
            throw new RuntimeException(e11);
        }
    }
}
