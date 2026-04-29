package d80;

import net.lingala.zip4j.headers.HeaderSignature;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionMethod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d80.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32447a extends AbstractC32463q {

    /* renamed from: b */
    public int f125464b;

    /* renamed from: c */
    public AesVersion f125465c;

    /* renamed from: d */
    public String f125466d;

    /* renamed from: e */
    public AesKeyStrength f125467e;

    /* renamed from: f */
    public CompressionMethod f125468f;

    /* renamed from: c */
    public AesKeyStrength m132099c() {
        return this.f125467e;
    }

    /* renamed from: d */
    public AesVersion m132100d() {
        return this.f125465c;
    }

    /* renamed from: e */
    public CompressionMethod m132101e() {
        return this.f125468f;
    }

    /* renamed from: f */
    public int m132102f() {
        return this.f125464b;
    }

    /* renamed from: g */
    public String m132103g() {
        return this.f125466d;
    }

    /* renamed from: h */
    public void m132104h(AesKeyStrength aesKeyStrength) {
        this.f125467e = aesKeyStrength;
    }

    /* renamed from: i */
    public void m132105i(AesVersion aesVersion) {
        this.f125465c = aesVersion;
    }

    /* renamed from: j */
    public void m132106j(CompressionMethod compressionMethod) {
        this.f125468f = compressionMethod;
    }

    /* renamed from: k */
    public void m132107k(int i11) {
        this.f125464b = i11;
    }

    /* renamed from: l */
    public void m132108l(String str) {
        this.f125466d = str;
    }

    public C32447a() {
        m132250b(HeaderSignature.AES_EXTRA_DATA_RECORD);
        this.f125464b = 7;
        this.f125465c = AesVersion.TWO;
        this.f125466d = "AE";
        this.f125467e = AesKeyStrength.KEY_STRENGTH_256;
        this.f125468f = CompressionMethod.DEFLATE;
    }
}
