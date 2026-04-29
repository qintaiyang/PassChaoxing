package p10;

import androidx.collection.C0990a;
import java.io.File;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p10.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C38869m {

    /* renamed from: a */
    public final String f141720a;

    /* renamed from: b */
    public final File f141721b;

    /* renamed from: c */
    public final String f141722c;

    /* renamed from: d */
    public final String f141723d;

    /* renamed from: e */
    public final String f141724e;

    /* renamed from: f */
    public final String f141725f;

    /* renamed from: g */
    public final String f141726g;

    /* renamed from: h */
    public final long f141727h;

    public C38869m(String token, File file, String type, String os2, String osv, String dt2, String sdkv, long j11) {
        C35645f0.m144276p(token, "token");
        C35645f0.m144276p(file, "file");
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(os2, "os");
        C35645f0.m144276p(osv, "osv");
        C35645f0.m144276p(dt2, "dt");
        C35645f0.m144276p(sdkv, "sdkv");
        this.f141720a = token;
        this.f141721b = file;
        this.f141722c = type;
        this.f141723d = os2;
        this.f141724e = osv;
        this.f141725f = dt2;
        this.f141726g = sdkv;
        this.f141727h = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C38869m)) {
            return false;
        }
        C38869m c38869m = (C38869m) obj;
        return C35645f0.m144267g(this.f141720a, c38869m.f141720a) && C35645f0.m144267g(this.f141721b, c38869m.f141721b) && C35645f0.m144267g(this.f141722c, c38869m.f141722c) && C35645f0.m144267g(this.f141723d, c38869m.f141723d) && C35645f0.m144267g(this.f141724e, c38869m.f141724e) && C35645f0.m144267g(this.f141725f, c38869m.f141725f) && C35645f0.m144267g(this.f141726g, c38869m.f141726g) && this.f141727h == c38869m.f141727h;
    }

    /* renamed from: a */
    public final String m158691a() {
        return this.f141725f;
    }

    /* renamed from: b */
    public final File m158692b() {
        return this.f141721b;
    }

    /* renamed from: c */
    public final long m158693c() {
        return this.f141727h;
    }

    /* renamed from: d */
    public final String m158694d() {
        return this.f141723d;
    }

    /* renamed from: e */
    public final String m158695e() {
        return this.f141724e;
    }

    /* renamed from: f */
    public final String m158696f() {
        return this.f141726g;
    }

    /* renamed from: g */
    public final String m158697g() {
        return this.f141720a;
    }

    /* renamed from: h */
    public final String m158698h() {
        return this.f141722c;
    }

    public int hashCode() {
        return (((((((((((((this.f141720a.hashCode() * 31) + this.f141721b.hashCode()) * 31) + this.f141722c.hashCode()) * 31) + this.f141723d.hashCode()) * 31) + this.f141724e.hashCode()) * 31) + this.f141725f.hashCode()) * 31) + this.f141726g.hashCode()) * 31) + C0990a.m1535a(this.f141727h);
    }

    public String toString() {
        return "UploadBean(token=" + this.f141720a + ", file=" + this.f141721b + ", type=" + this.f141722c + ", os=" + this.f141723d + ", osv=" + this.f141724e + ", dt=" + this.f141725f + ", sdkv=" + this.f141726g + ", logtime=" + this.f141727h + ")";
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ C38869m(java.lang.String r11, java.io.File r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, long r18, int r20, kotlin.jvm.internal.DefaultConstructorMarker r21) {
        /*
            r10 = this;
            r0 = r20
            r1 = r0 & 4
            if (r1 == 0) goto L1f
            java.lang.String r13 = r12.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.C35645f0.m144275o(r13, r1)
            r1 = 2
            r2 = 0
            java.lang.String r3 = ".log"
            r4 = 0
            boolean r13 = kotlin.text.C36670g0.m149919b2(r13, r3, r4, r1, r2)
            if (r13 == 0) goto L21
            java.lang.String r13 = "Java"
        L1f:
            r3 = r13
            goto L25
        L21:
            java.lang.String r13 = "Native"
            goto L1f
        L25:
            r13 = r0 & 8
            if (r13 == 0) goto L2e
            java.lang.String r13 = "android"
            r4 = r13
            goto L2f
        L2e:
            r4 = r14
        L2f:
            r13 = r0 & 16
            if (r13 == 0) goto L37
            java.lang.String r13 = android.os.Build.VERSION.RELEASE
            r5 = r13
            goto L38
        L37:
            r5 = r15
        L38:
            r13 = r0 & 32
            if (r13 == 0) goto L40
            java.lang.String r13 = android.os.Build.MODEL
            r6 = r13
            goto L42
        L40:
            r6 = r16
        L42:
            r13 = r0 & 64
            if (r13 == 0) goto L4b
            java.lang.String r13 = "2.4.3.6"
            r7 = r13
            goto L4d
        L4b:
            r7 = r17
        L4d:
            r13 = r0 & 128(0x80, float:1.8E-43)
            if (r13 == 0) goto L5a
            long r0 = r12.lastModified()
            r8 = r0
            r2 = r12
            r0 = r10
            r1 = r11
            goto L5f
        L5a:
            r8 = r18
            r0 = r10
            r1 = r11
            r2 = r12
        L5f:
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p10.C38869m.<init>(java.lang.String, java.io.File, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
