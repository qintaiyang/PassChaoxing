package l10;

import com.rkcloud.rtcengine.model.ConsumerState;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l10.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37300h {

    /* renamed from: a */
    public String f137694a;

    /* renamed from: b */
    public String f137695b;

    /* renamed from: c */
    public String f137696c;

    /* renamed from: d */
    public String f137697d = "";

    /* renamed from: e */
    public String f137698e = "";

    /* renamed from: f */
    public String f137699f = "";

    /* renamed from: g */
    public ConsumerState f137700g;

    /* renamed from: h */
    public ConsumerState f137701h;

    /* renamed from: i */
    public ConsumerState f137702i;

    /* renamed from: j */
    public boolean f137703j;

    /* renamed from: k */
    public boolean f137704k;

    /* renamed from: l */
    public boolean f137705l;

    /* renamed from: m */
    public boolean f137706m;

    /* renamed from: n */
    public boolean f137707n;

    /* renamed from: A */
    public void m153370A(ConsumerState consumerState) {
        this.f137702i = consumerState;
    }

    /* renamed from: B */
    public void m153371B(ConsumerState consumerState) {
        this.f137701h = consumerState;
    }

    /* renamed from: a */
    public ConsumerState m153372a() {
        return this.f137700g;
    }

    /* renamed from: b */
    public String m153373b() {
        return this.f137696c;
    }

    /* renamed from: c */
    public String m153374c() {
        return this.f137695b;
    }

    /* renamed from: d */
    public String m153375d() {
        return this.f137694a;
    }

    /* renamed from: e */
    public String m153376e() {
        return this.f137697d;
    }

    /* renamed from: f */
    public String m153377f() {
        return this.f137699f;
    }

    /* renamed from: g */
    public String m153378g() {
        return this.f137698e;
    }

    /* renamed from: h */
    public ConsumerState m153379h() {
        return this.f137702i;
    }

    /* renamed from: i */
    public ConsumerState m153380i() {
        return this.f137701h;
    }

    /* renamed from: j */
    public boolean m153381j() {
        return this.f137704k;
    }

    /* renamed from: k */
    public boolean m153382k() {
        return this.f137703j;
    }

    /* renamed from: l */
    public boolean m153383l() {
        return this.f137705l;
    }

    /* renamed from: m */
    public boolean m153384m() {
        return this.f137707n;
    }

    /* renamed from: n */
    public boolean m153385n() {
        return this.f137706m;
    }

    /* renamed from: o */
    public void m153386o(ConsumerState consumerState) {
        this.f137700g = consumerState;
    }

    /* renamed from: p */
    public void m153387p(String str) {
        this.f137696c = str;
    }

    /* renamed from: q */
    public void m153388q(String str) {
        this.f137695b = str;
    }

    /* renamed from: r */
    public void m153389r(boolean z11) {
        this.f137704k = z11;
    }

    /* renamed from: s */
    public void m153390s(boolean z11) {
        this.f137703j = z11;
    }

    /* renamed from: t */
    public void m153391t(String str) {
        this.f137694a = str;
    }

    public String toString() {
        return "RKCloudRTCEnginePeerInfo{peerId='" + this.f137694a + "', displayName='" + this.f137695b + "', deviceName='" + this.f137696c + "', publicAudioConsumerId='" + this.f137697d + "', publishVideoConsumerId='" + this.f137698e + "', publishSharedConsumerId='" + this.f137699f + "', audioConsumerState=" + this.f137700g + ", videoConsumerState=" + this.f137701h + ", shareConsumerState=" + this.f137702i + ", pauseVideo=" + this.f137703j + ", pauseAudio=" + this.f137704k + ", publishAudio=" + this.f137705l + ", publishVideo=" + this.f137706m + ", publishShare=" + this.f137707n + '}';
    }

    /* renamed from: u */
    public void m153392u(String str) {
        this.f137697d = str;
    }

    /* renamed from: v */
    public void m153393v(boolean z11) {
        this.f137705l = z11;
    }

    /* renamed from: w */
    public void m153394w(boolean z11) {
        this.f137707n = z11;
    }

    /* renamed from: x */
    public void m153395x(String str) {
        this.f137699f = str;
    }

    /* renamed from: y */
    public void m153396y(boolean z11) {
        this.f137706m = z11;
    }

    /* renamed from: z */
    public void m153397z(String str) {
        this.f137698e = str;
    }

    public C37300h(String str, String str2, String str3, boolean z11, boolean z12, boolean z13) {
        ConsumerState consumerState = ConsumerState.IDLE;
        this.f137700g = consumerState;
        this.f137701h = consumerState;
        this.f137702i = consumerState;
        this.f137703j = false;
        this.f137704k = false;
        this.f137694a = str;
        this.f137695b = str2;
        this.f137696c = str3;
        this.f137705l = z11;
        this.f137706m = z12;
        this.f137707n = z13;
    }
}
