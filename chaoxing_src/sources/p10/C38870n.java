package p10;

import androidx.collection.C0990a;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.C36707z;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p10.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38870n implements InterfaceC38857a {

    /* renamed from: a */
    public final String f141728a;

    /* renamed from: b */
    public final String f141729b;

    /* renamed from: c */
    public final int f141730c;

    /* renamed from: d */
    public final int f141731d;

    /* renamed from: e */
    public final int f141732e;

    /* renamed from: f */
    public final String f141733f;

    /* renamed from: g */
    public final String f141734g;

    /* renamed from: h */
    public final long f141735h;

    public C38870n(String roomid, String peerid, int i11, int i12, int i13, String os2, String method, long j11) {
        C35645f0.m144276p(roomid, "roomid");
        C35645f0.m144276p(peerid, "peerid");
        C35645f0.m144276p(os2, "os");
        C35645f0.m144276p(method, "method");
        this.f141728a = roomid;
        this.f141729b = peerid;
        this.f141730c = i11;
        this.f141731d = i12;
        this.f141732e = i13;
        this.f141733f = os2;
        this.f141734g = method;
        this.f141735h = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38870n)) {
            return false;
        }
        C38870n c38870n = (C38870n) obj;
        return C35645f0.m144267g(this.f141728a, c38870n.f141728a) && C35645f0.m144267g(this.f141729b, c38870n.f141729b) && this.f141730c == c38870n.f141730c && this.f141731d == c38870n.f141731d && this.f141732e == c38870n.f141732e && C35645f0.m144267g(this.f141733f, c38870n.f141733f) && C35645f0.m144267g(this.f141734g, c38870n.f141734g) && this.f141735h == c38870n.f141735h;
    }

    @Override // p10.InterfaceC38857a
    /* renamed from: a */
    public String mo158663a() {
        return C36707z.m150560v("\n        {\"os\":\"" + this.f141733f + "\",\"roomid\":\"" + this.f141728a + "\",\"peerid\":\"" + this.f141729b + "\",\"wssErrorCode\":\"" + this.f141730c + "\",\"udpSendErrorCode\":\"" + this.f141731d + "\",\"udpRecvErrorCode\":\"" + this.f141732e + "\",\"method\":\"" + this.f141734g + "\",\"time\":" + this.f141735h + "}\n    ");
    }

    public int hashCode() {
        return (((((((((((((this.f141728a.hashCode() * 31) + this.f141729b.hashCode()) * 31) + this.f141730c) * 31) + this.f141731d) * 31) + this.f141732e) * 31) + this.f141733f.hashCode()) * 31) + this.f141734g.hashCode()) * 31) + C0990a.m1535a(this.f141735h);
    }

    public String toString() {
        return "WssLogEntity(roomid=" + this.f141728a + ", peerid=" + this.f141729b + ", wssErrorCode=" + this.f141730c + ", udpSendErrorCode=" + this.f141731d + ", udpRecvErrorCode=" + this.f141732e + ", os=" + this.f141733f + ", method=" + this.f141734g + ", time=" + this.f141735h + ")";
    }

    public /* synthetic */ C38870n(String str, String str2, int i11, int i12, int i13, String str3, String str4, long j11, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i11, i12, i13, (i14 & 32) != 0 ? "android" : str3, (i14 & 64) != 0 ? "socketclose" : str4, (i14 & 128) != 0 ? System.currentTimeMillis() : j11);
    }
}
