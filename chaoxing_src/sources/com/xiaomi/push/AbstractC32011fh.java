package com.xiaomi.push;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.service.C32199m;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.fh */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC32011fh extends AbstractC32004fa {

    /* renamed from: a */
    protected Exception f122719a;

    /* renamed from: a */
    protected Socket f122720a;

    /* renamed from: b */
    protected XMPushService f122721b;

    /* renamed from: c */
    private int f122722c;

    /* renamed from: c */
    String f122723c;

    /* renamed from: d */
    private String f122724d;

    /* renamed from: e */
    protected volatile long f122725e;

    /* renamed from: f */
    protected volatile long f122726f;

    /* renamed from: g */
    protected volatile long f122727g;

    /* renamed from: h */
    private long f122728h;

    /* renamed from: a */
    public Context m129685a() {
        return this.f122721b;
    }

    /* renamed from: a */
    public abstract void mo129625a(boolean z11);

    @Override // com.xiaomi.push.AbstractC32004fa
    /* renamed from: b */
    public void mo129658b(boolean z11) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        mo129625a(z11);
        C32199m.m131014a(this.f122721b).m131040c();
        if (z11) {
            return;
        }
        this.f122721b.m130679a(new XMPushService.AbstractC32134j(13) { // from class: com.xiaomi.push.fh.1
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                Thread.yield();
                if (!AbstractC32011fh.this.m129661c() || AbstractC32011fh.this.m129650a(jElapsedRealtime)) {
                    return;
                }
                C32199m.m131014a(AbstractC32011fh.this.f122721b).m131039b();
                AbstractC32011fh.this.f122721b.m130676a(22, (Exception) null);
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "check the ping-pong." + jCurrentTimeMillis;
            }
        }, 10000L);
    }

    /* renamed from: c */
    public String m129690c() {
        return ((AbstractC32004fa) this).f122691a;
    }

    /* renamed from: e */
    public synchronized void m129692e() {
        try {
            if (!m129661c() && !m129659b()) {
                m129645a(0, 0, (Exception) null);
                m129683a(((AbstractC32004fa) this).f122688a);
                return;
            }
            AbstractC31818b.m128227a("WARNING: current xmpp has connected");
        } catch (IOException e11) {
            throw new C32012fi(e11);
        }
    }

    @Override // com.xiaomi.push.AbstractC32004fa
    /* renamed from: a */
    public String mo129643a() {
        return this.f122724d;
    }

    /* renamed from: c */
    public void m129691c(final int i11, final Exception exc) {
        C31889au.m128681b();
        this.f122721b.m130678a(new XMPushService.AbstractC32134j(2) { // from class: com.xiaomi.push.fh.2
            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public void mo129525a() {
                AbstractC32011fh.this.f122721b.m130676a(i11, exc);
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC32134j
            /* renamed from: a */
            public String mo129524a() {
                return "shutdown the connection. " + i11 + ", " + exc;
            }
        });
    }

    public AbstractC32011fh(XMPushService xMPushService, C32005fb c32005fb) {
        super(xMPushService, c32005fb);
        this.f122719a = null;
        this.f122723c = null;
        this.f122725e = 0L;
        this.f122726f = 0L;
        this.f122727g = 0L;
        this.f122728h = 0L;
        this.f122721b = xMPushService;
    }

    /* renamed from: a */
    public synchronized void mo129620a(int i11, Exception exc) {
        if (m129651b() == 2) {
            return;
        }
        m129645a(2, i11, exc);
        ((AbstractC32004fa) this).f122691a = "";
        try {
            this.f122720a.close();
        } catch (Throwable unused) {
        }
        this.f122725e = 0L;
        this.f122726f = 0L;
    }

    /* renamed from: f */
    public void m129693f() {
        this.f122725e = SystemClock.elapsedRealtime();
    }

    /* renamed from: g */
    public void m129694g() {
        this.f122726f = SystemClock.elapsedRealtime();
    }

    @Override // com.xiaomi.push.AbstractC32004fa
    /* renamed from: b */
    public void mo129654b(int i11, Exception exc) {
        mo129620a(i11, exc);
        if ((exc != null || i11 == 18) && this.f122727g != 0) {
            m129688a(exc);
        }
    }

    /* renamed from: a */
    public void m129688a(Exception exc) {
        if (SystemClock.elapsedRealtime() - this.f122727g < 300000) {
            if (C31889au.m128680a((Context) this.f122721b)) {
                int i11 = this.f122722c + 1;
                this.f122722c = i11;
                if (i11 >= 2) {
                    String strMo129643a = mo129643a();
                    AbstractC31818b.m128227a("max short conn time reached, sink down current host:" + strMo129643a);
                    m129689a(strMo129643a, 0L, exc);
                    this.f122722c = 0;
                    return;
                }
                return;
            }
            return;
        }
        this.f122722c = 0;
    }

    /* renamed from: a */
    public void m129689a(String str, long j11, Exception exc) {
        C31925cc c31925ccM128958a = C31929cg.m128947a().m128958a(C32005fb.m129665a(), false);
        if (c31925ccM128958a != null) {
            c31925ccM128958a.m128932b(str, j11, 0L, exc);
            C31929cg.m128947a().m128971c();
        }
    }

    @Override // com.xiaomi.push.AbstractC32004fa
    /* renamed from: a */
    public void mo129626a(C31994er[] c31994erArr) throws C32012fi {
        throw new C32012fi("Don't support send Blob");
    }

    /* renamed from: a */
    private void m129683a(C32005fb c32005fb) throws Throwable {
        m129684a(c32005fb.m129674c(), c32005fb.m129668a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0342  */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean, int] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m129684a(String str, int i11) throws Throwable {
        StringBuilder sb2;
        long j11;
        String str2;
        boolean z11;
        Iterator<String> it;
        String str3;
        String str4;
        String str5;
        String str6;
        C31925cc c31925cc;
        long jCurrentTimeMillis;
        this.f122719a = null;
        ArrayList<String> arrayList = new ArrayList<>();
        Integer numM128215a = AbstractC31818b.m128215a("get bucket for host : " + str);
        numM128215a.intValue();
        C31925cc c31925ccM129686a = m129686a(str);
        AbstractC31818b.m128226a(numM128215a);
        ?? r102 = 1;
        if (c31925ccM129686a != null) {
            arrayList = c31925ccM129686a.mo128917a(true);
        }
        C31925cc c31925ccM128972d = C31929cg.m128947a().m128972d(str);
        if (c31925ccM128972d != null) {
            Iterator<String> it2 = c31925ccM128972d.mo128917a(true).iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                if (arrayList.indexOf(next) == -1) {
                    arrayList.add(next);
                }
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(str);
        }
        long j12 = 0;
        this.f122727g = 0L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strM128670a = C31889au.m128670a((Context) this.f122721b);
        StringBuilder sb3 = new StringBuilder();
        Iterator<String> it3 = arrayList.iterator();
        StringBuilder sb4 = sb3;
        String str7 = "";
        int i12 = 0;
        while (it3.hasNext()) {
            String next2 = it3.next();
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ((AbstractC32004fa) this).f122686a += r102;
            int i13 = i12 + 1;
            try {
                try {
                    try {
                        AbstractC31818b.m128227a("begin to connect to " + next2);
                        this.f122720a = m129687a();
                        this.f122720a.connect(C31927ce.m128943a(next2, i11), 8000);
                        AbstractC31818b.m128227a("tcp connected");
                        this.f122720a.setTcpNoDelay(r102);
                        this.f122724d = next2;
                        mo129619a();
                        c31925cc = c31925ccM129686a;
                        jCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis2;
                    } catch (Exception e11) {
                        e = e11;
                        Iterator<String> it4 = it3;
                        sb2 = sb4;
                        it = it4;
                    }
                } catch (Exception e12) {
                    e = e12;
                    Iterator<String> it5 = it3;
                    sb2 = sb4;
                    it = it5;
                    str3 = strM128670a;
                    str4 = str7;
                    j11 = 0;
                }
            } catch (Throwable th2) {
                th = th2;
                Iterator<String> it6 = it3;
                sb2 = sb4;
                it = it6;
            }
            try {
                ((AbstractC32004fa) this).f122687a = jCurrentTimeMillis;
                ((AbstractC32004fa) this).f122697b = strM128670a;
                if (c31925cc != null) {
                    Iterator<String> it7 = it3;
                    sb2 = sb4;
                    it = it7;
                    j11 = 0;
                    c31925ccM129686a = c31925cc;
                    str3 = strM128670a;
                    try {
                        c31925ccM129686a.m128931b(next2, jCurrentTimeMillis, 0L);
                    } catch (Exception e13) {
                        e = e13;
                        str4 = str7;
                        try {
                            this.f122719a = e;
                            AbstractC31818b.m128241d("SMACK: Could not connect to:" + next2);
                            sb2.append("SMACK: Could not connect to ");
                            sb2.append(next2);
                            sb2.append(" port:");
                            sb2.append(i11);
                            sb2.append(" err:");
                            sb2.append(this.f122719a.getClass().getSimpleName());
                            sb2.append("\n");
                            if (TextUtils.isEmpty(str4)) {
                                str5 = str4 + "|" + next2;
                            } else {
                                str5 = next2;
                            }
                            C31992ep.m129555a(next2, this.f122719a);
                            if (c31925ccM129686a != null) {
                                c31925ccM129686a.m128932b(next2, System.currentTimeMillis() - jCurrentTimeMillis2, 0L, this.f122719a);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            AbstractC31818b.m128241d("SMACK: Could not connect to:" + next2);
                            sb2.append("SMACK: Could not connect to ");
                            sb2.append(next2);
                            sb2.append(" port:");
                            sb2.append(i11);
                            sb2.append(" err:");
                            sb2.append(this.f122719a.getClass().getSimpleName());
                            sb2.append("\n");
                            if (TextUtils.isEmpty(str4)) {
                                str6 = str4 + "|" + next2;
                            } else {
                                str6 = next2;
                            }
                            C31992ep.m129555a(next2, this.f122719a);
                            if (c31925ccM129686a != null) {
                                c31925ccM129686a.m128932b(next2, System.currentTimeMillis() - jCurrentTimeMillis2, 0L, this.f122719a);
                            }
                            if (!TextUtils.equals(str3, C31889au.m128670a((Context) this.f122721b))) {
                                throw th;
                            }
                            str2 = str6;
                            i12 = i13;
                            z11 = false;
                            C31929cg.m128947a().m128971c();
                            int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                            if (z11) {
                            }
                        }
                        if (!TextUtils.equals(str3, C31889au.m128670a((Context) this.f122721b))) {
                            str2 = str5;
                            i12 = i13;
                            z11 = false;
                            C31929cg.m128947a().m128971c();
                            int iElapsedRealtime2 = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                            if (z11) {
                            }
                        }
                        str7 = str5;
                        StringBuilder sb5 = sb2;
                        it3 = it;
                        sb4 = sb5;
                        strM128670a = str3;
                        j12 = j11;
                        i12 = i13;
                        r102 = 1;
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            this.f122719a = new Exception("abnormal exception", th);
                            AbstractC31818b.m128231a(th);
                            AbstractC31818b.m128241d("SMACK: Could not connect to:" + next2);
                            sb2.append("SMACK: Could not connect to ");
                            sb2.append(next2);
                            sb2.append(" port:");
                            sb2.append(i11);
                            sb2.append(" err:");
                            sb2.append(this.f122719a.getClass().getSimpleName());
                            sb2.append("\n");
                            if (TextUtils.isEmpty(str7)) {
                                str5 = str7 + "|" + next2;
                            } else {
                                str5 = next2;
                            }
                            C31992ep.m129555a(next2, this.f122719a);
                            if (c31925ccM129686a != null) {
                                c31925ccM129686a.m128932b(next2, System.currentTimeMillis() - jCurrentTimeMillis2, 0L, this.f122719a);
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            str4 = str7;
                            AbstractC31818b.m128241d("SMACK: Could not connect to:" + next2);
                            sb2.append("SMACK: Could not connect to ");
                            sb2.append(next2);
                            sb2.append(" port:");
                            sb2.append(i11);
                            sb2.append(" err:");
                            sb2.append(this.f122719a.getClass().getSimpleName());
                            sb2.append("\n");
                            if (TextUtils.isEmpty(str4)) {
                            }
                            C31992ep.m129555a(next2, this.f122719a);
                            if (c31925ccM129686a != null) {
                            }
                            if (!TextUtils.equals(str3, C31889au.m128670a((Context) this.f122721b))) {
                            }
                        }
                        if (!TextUtils.equals(str3, C31889au.m128670a((Context) this.f122721b))) {
                            str2 = str5;
                            i12 = i13;
                            z11 = false;
                            C31929cg.m128947a().m128971c();
                            int iElapsedRealtime22 = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
                            if (z11) {
                            }
                        }
                        str7 = str5;
                        StringBuilder sb52 = sb2;
                        it3 = it;
                        sb4 = sb52;
                        strM128670a = str3;
                        j12 = j11;
                        i12 = i13;
                        r102 = 1;
                    }
                } else {
                    Iterator<String> it8 = it3;
                    sb2 = sb4;
                    it = it8;
                    c31925ccM129686a = c31925cc;
                    str3 = strM128670a;
                    j11 = 0;
                }
                this.f122727g = SystemClock.elapsedRealtime();
                AbstractC31818b.m128227a("connected to " + next2 + " in " + ((AbstractC32004fa) this).f122687a);
                str2 = str7;
                i12 = i13;
                z11 = true;
                break;
            } catch (Exception e14) {
                e = e14;
                Iterator<String> it9 = it3;
                sb2 = sb4;
                it = it9;
                c31925ccM129686a = c31925cc;
                str3 = strM128670a;
                j11 = 0;
                str4 = str7;
                this.f122719a = e;
                AbstractC31818b.m128241d("SMACK: Could not connect to:" + next2);
                sb2.append("SMACK: Could not connect to ");
                sb2.append(next2);
                sb2.append(" port:");
                sb2.append(i11);
                sb2.append(" err:");
                sb2.append(this.f122719a.getClass().getSimpleName());
                sb2.append("\n");
                if (TextUtils.isEmpty(str4)) {
                }
                C31992ep.m129555a(next2, this.f122719a);
                if (c31925ccM129686a != null) {
                }
                if (!TextUtils.equals(str3, C31889au.m128670a((Context) this.f122721b))) {
                }
                str7 = str5;
                StringBuilder sb522 = sb2;
                it3 = it;
                sb4 = sb522;
                strM128670a = str3;
                j12 = j11;
                i12 = i13;
                r102 = 1;
            } catch (Throwable th6) {
                th = th6;
                Iterator<String> it10 = it3;
                sb2 = sb4;
                it = it10;
                c31925ccM129686a = c31925cc;
                str3 = strM128670a;
                j11 = 0;
                this.f122719a = new Exception("abnormal exception", th);
                AbstractC31818b.m128231a(th);
                AbstractC31818b.m128241d("SMACK: Could not connect to:" + next2);
                sb2.append("SMACK: Could not connect to ");
                sb2.append(next2);
                sb2.append(" port:");
                sb2.append(i11);
                sb2.append(" err:");
                sb2.append(this.f122719a.getClass().getSimpleName());
                sb2.append("\n");
                if (TextUtils.isEmpty(str7)) {
                }
                C31992ep.m129555a(next2, this.f122719a);
                if (c31925ccM129686a != null) {
                }
                if (!TextUtils.equals(str3, C31889au.m128670a((Context) this.f122721b))) {
                }
                str7 = str5;
                StringBuilder sb5222 = sb2;
                it3 = it;
                sb4 = sb5222;
                strM128670a = str3;
                j12 = j11;
                i12 = i13;
                r102 = 1;
            }
        }
        sb2 = sb4;
        j11 = j12;
        str2 = str7;
        z11 = false;
        C31929cg.m128947a().m128971c();
        int iElapsedRealtime222 = (int) (SystemClock.elapsedRealtime() - jElapsedRealtime);
        if (z11) {
            if (this.f122728h == j11 || SystemClock.elapsedRealtime() - this.f122728h > 480000) {
                this.f122728h = SystemClock.elapsedRealtime();
                C31992ep.m129551a(0, EnumC31985ei.BATCH_TCP_CONN_FAIL.m129481a(), iElapsedRealtime222, str2, C31889au.m128682b(this.f122721b.getApplicationContext()) ? 1 : 0);
            }
            throw new C32012fi(sb2.toString());
        }
        C31992ep.m129551a(0, EnumC31985ei.BATCH_TCP_CONN_SUCCESS.m129481a(), iElapsedRealtime222, str2, i12);
    }

    /* renamed from: a */
    public synchronized void mo129619a() {
    }

    /* renamed from: a */
    public Socket m129687a() {
        return new Socket();
    }

    /* renamed from: a */
    public C31925cc m129686a(final String str) {
        C31925cc c31925ccM128958a = C31929cg.m128947a().m128958a(str, false);
        if (!c31925ccM128958a.mo128933b()) {
            C32028fy.m129788a(new Runnable() { // from class: com.xiaomi.push.fh.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C31929cg.m128947a().m128958a(str, true);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        return c31925ccM128958a;
    }
}
