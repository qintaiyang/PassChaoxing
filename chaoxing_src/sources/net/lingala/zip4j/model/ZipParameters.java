package net.lingala.zip4j.model;

import d80.InterfaceC32454h;
import net.lingala.zip4j.model.enums.AesKeyStrength;
import net.lingala.zip4j.model.enums.AesVersion;
import net.lingala.zip4j.model.enums.CompressionLevel;
import net.lingala.zip4j.model.enums.CompressionMethod;
import net.lingala.zip4j.model.enums.EncryptionMethod;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ZipParameters {

    /* renamed from: a */
    public CompressionMethod f140005a;

    /* renamed from: b */
    public CompressionLevel f140006b;

    /* renamed from: c */
    public boolean f140007c;

    /* renamed from: d */
    public EncryptionMethod f140008d;

    /* renamed from: e */
    public boolean f140009e;

    /* renamed from: f */
    public boolean f140010f;

    /* renamed from: g */
    public AesKeyStrength f140011g;

    /* renamed from: h */
    public AesVersion f140012h;

    /* renamed from: i */
    public boolean f140013i;

    /* renamed from: j */
    public long f140014j;

    /* renamed from: k */
    public String f140015k;

    /* renamed from: l */
    public String f140016l;

    /* renamed from: m */
    public long f140017m;

    /* renamed from: n */
    public long f140018n;

    /* renamed from: o */
    public boolean f140019o;

    /* renamed from: p */
    public boolean f140020p;

    /* renamed from: q */
    public String f140021q;

    /* renamed from: r */
    public String f140022r;

    /* renamed from: s */
    public SymbolicLinkAction f140023s;

    /* renamed from: t */
    public InterfaceC32454h f140024t;

    /* renamed from: u */
    public boolean f140025u;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SymbolicLinkAction {
        INCLUDE_LINK_ONLY,
        INCLUDE_LINKED_FILE_ONLY,
        INCLUDE_LINK_AND_LINKED_FILE
    }

    public ZipParameters() {
        this.f140005a = CompressionMethod.DEFLATE;
        this.f140006b = CompressionLevel.NORMAL;
        this.f140007c = false;
        this.f140008d = EncryptionMethod.NONE;
        this.f140009e = true;
        this.f140010f = true;
        this.f140011g = AesKeyStrength.KEY_STRENGTH_256;
        this.f140012h = AesVersion.TWO;
        this.f140013i = true;
        this.f140017m = 0L;
        this.f140018n = -1L;
        this.f140019o = true;
        this.f140020p = true;
        this.f140023s = SymbolicLinkAction.INCLUDE_LINKED_FILE_ONLY;
    }

    /* renamed from: A */
    public void m156065A(boolean z11) {
        this.f140007c = z11;
    }

    /* renamed from: B */
    public void m156066B(EncryptionMethod encryptionMethod) {
        this.f140008d = encryptionMethod;
    }

    /* renamed from: C */
    public void m156067C(long j11) {
        this.f140014j = j11;
    }

    /* renamed from: D */
    public void m156068D(long j11) {
        this.f140018n = j11;
    }

    /* renamed from: E */
    public void m156069E(InterfaceC32454h interfaceC32454h) {
        this.f140024t = interfaceC32454h;
    }

    /* renamed from: F */
    public void m156070F(String str) {
        this.f140022r = str;
    }

    /* renamed from: G */
    public void m156071G(String str) {
        this.f140016l = str;
    }

    /* renamed from: H */
    public void m156072H(boolean z11) {
        this.f140013i = z11;
    }

    /* renamed from: I */
    public void m156073I(long j11) {
        if (j11 < 0) {
            this.f140017m = 0L;
        } else {
            this.f140017m = j11;
        }
    }

    /* renamed from: J */
    public void m156074J(boolean z11) {
        this.f140020p = z11;
    }

    /* renamed from: K */
    public void m156075K(boolean z11) {
        this.f140009e = z11;
    }

    /* renamed from: L */
    public void m156076L(boolean z11) {
        this.f140010f = z11;
    }

    /* renamed from: M */
    public void m156077M(String str) {
        this.f140021q = str;
    }

    /* renamed from: N */
    public void m156078N(SymbolicLinkAction symbolicLinkAction) {
        this.f140023s = symbolicLinkAction;
    }

    /* renamed from: O */
    public void m156079O(boolean z11) {
        this.f140025u = z11;
    }

    /* renamed from: P */
    public void m156080P(boolean z11) {
        this.f140019o = z11;
    }

    /* renamed from: a */
    public AesKeyStrength m156081a() {
        return this.f140011g;
    }

    /* renamed from: b */
    public AesVersion m156082b() {
        return this.f140012h;
    }

    /* renamed from: c */
    public CompressionLevel m156083c() {
        return this.f140006b;
    }

    /* renamed from: d */
    public CompressionMethod m156084d() {
        return this.f140005a;
    }

    /* renamed from: e */
    public String m156085e() {
        return this.f140015k;
    }

    /* renamed from: f */
    public EncryptionMethod m156086f() {
        return this.f140008d;
    }

    /* renamed from: g */
    public long m156087g() {
        return this.f140014j;
    }

    /* renamed from: h */
    public long m156088h() {
        return this.f140018n;
    }

    /* renamed from: i */
    public InterfaceC32454h m156089i() {
        return this.f140024t;
    }

    /* renamed from: j */
    public String m156090j() {
        return this.f140022r;
    }

    /* renamed from: k */
    public String m156091k() {
        return this.f140016l;
    }

    /* renamed from: l */
    public long m156092l() {
        return this.f140017m;
    }

    /* renamed from: m */
    public String m156093m() {
        return this.f140021q;
    }

    /* renamed from: n */
    public SymbolicLinkAction m156094n() {
        return this.f140023s;
    }

    /* renamed from: o */
    public boolean m156095o() {
        return this.f140007c;
    }

    /* renamed from: p */
    public boolean m156096p() {
        return this.f140013i;
    }

    /* renamed from: q */
    public boolean m156097q() {
        return this.f140020p;
    }

    /* renamed from: r */
    public boolean m156098r() {
        return this.f140009e;
    }

    /* renamed from: s */
    public boolean m156099s() {
        return this.f140010f;
    }

    /* renamed from: t */
    public boolean m156100t() {
        return this.f140025u;
    }

    /* renamed from: u */
    public boolean m156101u() {
        return this.f140019o;
    }

    /* renamed from: v */
    public void m156102v(AesKeyStrength aesKeyStrength) {
        this.f140011g = aesKeyStrength;
    }

    /* renamed from: w */
    public void m156103w(AesVersion aesVersion) {
        this.f140012h = aesVersion;
    }

    /* renamed from: x */
    public void m156104x(CompressionLevel compressionLevel) {
        this.f140006b = compressionLevel;
    }

    /* renamed from: y */
    public void m156105y(CompressionMethod compressionMethod) {
        this.f140005a = compressionMethod;
    }

    /* renamed from: z */
    public void m156106z(String str) {
        this.f140015k = str;
    }

    public ZipParameters(ZipParameters zipParameters) {
        this.f140005a = CompressionMethod.DEFLATE;
        this.f140006b = CompressionLevel.NORMAL;
        this.f140007c = false;
        this.f140008d = EncryptionMethod.NONE;
        this.f140009e = true;
        this.f140010f = true;
        this.f140011g = AesKeyStrength.KEY_STRENGTH_256;
        this.f140012h = AesVersion.TWO;
        this.f140013i = true;
        this.f140017m = 0L;
        this.f140018n = -1L;
        this.f140019o = true;
        this.f140020p = true;
        this.f140023s = SymbolicLinkAction.INCLUDE_LINKED_FILE_ONLY;
        this.f140005a = zipParameters.m156084d();
        this.f140006b = zipParameters.m156083c();
        this.f140007c = zipParameters.m156095o();
        this.f140008d = zipParameters.m156086f();
        this.f140009e = zipParameters.m156098r();
        this.f140010f = zipParameters.m156099s();
        this.f140011g = zipParameters.m156081a();
        this.f140012h = zipParameters.m156082b();
        this.f140013i = zipParameters.m156096p();
        this.f140014j = zipParameters.m156087g();
        this.f140015k = zipParameters.m156085e();
        this.f140016l = zipParameters.m156091k();
        this.f140017m = zipParameters.m156092l();
        this.f140018n = zipParameters.m156088h();
        this.f140019o = zipParameters.m156101u();
        this.f140020p = zipParameters.m156097q();
        this.f140021q = zipParameters.m156093m();
        this.f140022r = zipParameters.m156090j();
        this.f140023s = zipParameters.m156094n();
        this.f140024t = zipParameters.m156089i();
        this.f140025u = zipParameters.m156100t();
    }
}
