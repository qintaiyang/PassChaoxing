package d80;

import java.util.Objects;
import net.lingala.zip4j.headers.HeaderSignature;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d80.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C32456j extends AbstractC32448b {

    /* renamed from: t */
    public int f125507t;

    /* renamed from: u */
    public int f125508u = 0;

    /* renamed from: v */
    public int f125509v;

    /* renamed from: w */
    public byte[] f125510w;

    /* renamed from: x */
    public byte[] f125511x;

    /* renamed from: y */
    public long f125512y;

    /* renamed from: z */
    public String f125513z;

    @Override // d80.AbstractC32448b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && super.equals(obj) && m132187N(this) == m132187N((C32456j) obj);
    }

    /* renamed from: O */
    public int m132188O() {
        return this.f125509v;
    }

    /* renamed from: P */
    public byte[] m132189P() {
        return this.f125511x;
    }

    /* renamed from: Q */
    public String m132190Q() {
        return this.f125513z;
    }

    /* renamed from: R */
    public int m132191R() {
        return this.f125508u;
    }

    /* renamed from: S */
    public byte[] m132192S() {
        return this.f125510w;
    }

    /* renamed from: T */
    public long m132193T() {
        return this.f125512y;
    }

    /* renamed from: U */
    public int m132194U() {
        return this.f125507t;
    }

    /* renamed from: V */
    public void m132195V(int i11) {
        this.f125509v = i11;
    }

    /* renamed from: W */
    public void m132196W(byte[] bArr) {
        this.f125511x = bArr;
    }

    /* renamed from: X */
    public void m132197X(String str) {
        this.f125513z = str;
    }

    /* renamed from: Y */
    public void m132198Y(int i11) {
        this.f125508u = i11;
    }

    /* renamed from: Z */
    public void m132199Z(byte[] bArr) {
        this.f125510w = bArr;
    }

    /* renamed from: a0 */
    public void m132200a0(long j11) {
        this.f125512y = j11;
    }

    /* renamed from: b0 */
    public void m132201b0(int i11) {
        this.f125507t = i11;
    }

    public C32456j() {
        m132250b(HeaderSignature.CENTRAL_DIRECTORY);
    }

    /* renamed from: N */
    public final long m132187N(C32456j c32456j) {
        if (c32456j.m132136q() != null) {
            return c32456j.m132136q().m132241e();
        }
        return c32456j.m132193T();
    }

    public int hashCode() {
        return Objects.hash(m132129j(), Long.valueOf(m132187N(this)));
    }

    public String toString() {
        return m132129j();
    }
}
