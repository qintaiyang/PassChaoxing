package d80;

import e80.C32760j0;
import java.util.List;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d80.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class AbstractC32448b extends AbstractC32463q {

    /* renamed from: b */
    public int f125469b;

    /* renamed from: c */
    public byte[] f125470c;

    /* renamed from: d */
    public CompressionMethod f125471d;

    /* renamed from: e */
    public long f125472e;

    /* renamed from: i */
    public int f125476i;

    /* renamed from: j */
    public int f125477j;

    /* renamed from: k */
    public String f125478k;

    /* renamed from: l */
    public boolean f125479l;

    /* renamed from: n */
    public boolean f125481n;

    /* renamed from: o */
    public C32462p f125482o;

    /* renamed from: p */
    public C32447a f125483p;

    /* renamed from: q */
    public boolean f125484q;

    /* renamed from: r */
    public List<C32455i> f125485r;

    /* renamed from: s */
    public boolean f125486s;

    /* renamed from: f */
    public long f125473f = 0;

    /* renamed from: g */
    public long f125474g = 0;

    /* renamed from: h */
    public long f125475h = 0;

    /* renamed from: m */
    public EncryptionMethod f125480m = EncryptionMethod.NONE;

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof AbstractC32448b)) {
            return m132129j().equals(((AbstractC32448b) obj).m132129j());
        }
        return false;
    }

    /* renamed from: A */
    public void m132109A(boolean z11) {
        this.f125486s = z11;
    }

    /* renamed from: B */
    public void m132110B(boolean z11) {
        this.f125479l = z11;
    }

    /* renamed from: C */
    public void m132111C(EncryptionMethod encryptionMethod) {
        this.f125480m = encryptionMethod;
    }

    /* renamed from: D */
    public void m132112D(List<C32455i> list) {
        this.f125485r = list;
    }

    /* renamed from: E */
    public void m132113E(int i11) {
        this.f125477j = i11;
    }

    /* renamed from: F */
    public void m132114F(String str) {
        this.f125478k = str;
    }

    /* renamed from: G */
    public void m132115G(int i11) {
        this.f125476i = i11;
    }

    /* renamed from: H */
    public void m132116H(boolean z11) {
        this.f125484q = z11;
    }

    /* renamed from: I */
    public void m132117I(byte[] bArr) {
        this.f125470c = bArr;
    }

    /* renamed from: J */
    public void m132118J(long j11) {
        this.f125472e = j11;
    }

    /* renamed from: K */
    public void m132119K(long j11) {
        this.f125475h = j11;
    }

    /* renamed from: L */
    public void m132120L(int i11) {
        this.f125469b = i11;
    }

    /* renamed from: M */
    public void m132121M(C32462p c32462p) {
        this.f125482o = c32462p;
    }

    /* renamed from: c */
    public C32447a m132122c() {
        return this.f125483p;
    }

    /* renamed from: d */
    public long m132123d() {
        return this.f125474g;
    }

    /* renamed from: e */
    public CompressionMethod m132124e() {
        return this.f125471d;
    }

    /* renamed from: f */
    public long m132125f() {
        return this.f125473f;
    }

    /* renamed from: g */
    public EncryptionMethod m132126g() {
        return this.f125480m;
    }

    /* renamed from: h */
    public List<C32455i> m132127h() {
        return this.f125485r;
    }

    /* renamed from: i */
    public int m132128i() {
        return this.f125477j;
    }

    /* renamed from: j */
    public String m132129j() {
        return this.f125478k;
    }

    /* renamed from: k */
    public int m132130k() {
        return this.f125476i;
    }

    /* renamed from: l */
    public byte[] m132131l() {
        return this.f125470c;
    }

    /* renamed from: m */
    public long m132132m() {
        return this.f125472e;
    }

    /* renamed from: n */
    public long m132133n() {
        return C32760j0.m133216f(this.f125472e);
    }

    /* renamed from: o */
    public long m132134o() {
        return this.f125475h;
    }

    /* renamed from: p */
    public int m132135p() {
        return this.f125469b;
    }

    /* renamed from: q */
    public C32462p m132136q() {
        return this.f125482o;
    }

    /* renamed from: r */
    public boolean m132137r() {
        return this.f125481n;
    }

    /* renamed from: s */
    public boolean m132138s() {
        return this.f125486s;
    }

    /* renamed from: t */
    public boolean m132139t() {
        return this.f125479l;
    }

    /* renamed from: u */
    public boolean m132140u() {
        return this.f125484q;
    }

    /* renamed from: v */
    public void m132141v(C32447a c32447a) {
        this.f125483p = c32447a;
    }

    /* renamed from: w */
    public void m132142w(long j11) {
        this.f125474g = j11;
    }

    /* renamed from: x */
    public void m132143x(CompressionMethod compressionMethod) {
        this.f125471d = compressionMethod;
    }

    /* renamed from: y */
    public void m132144y(long j11) {
        this.f125473f = j11;
    }

    /* renamed from: z */
    public void m132145z(boolean z11) {
        this.f125481n = z11;
    }
}
