package com.xiaomi.push;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.AbstractC32004fa;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.service.AbstractC32183e;
import com.xiaomi.push.service.C32159am;
import com.xiaomi.push.service.C32164ar;
import com.xiaomi.push.service.C32169aw;
import com.xiaomi.push.service.C32170ax;
import com.xiaomi.push.service.XMPushService;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ey */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32001ey extends AbstractC32011fh {

    /* renamed from: a */
    private C31996et f122664a;

    /* renamed from: a */
    private C31997eu f122665a;

    /* renamed from: a */
    private Thread f122666a;

    /* renamed from: a */
    private byte[] f122667a;

    @Override // com.xiaomi.push.AbstractC32004fa
    /* renamed from: a */
    public boolean mo129627a() {
        return true;
    }

    /* renamed from: b */
    public void m129630b(AbstractC32018fo abstractC32018fo) {
        if (abstractC32018fo == null) {
            return;
        }
        Iterator<AbstractC32004fa.a> it = ((AbstractC32004fa) this).f122694a.values().iterator();
        while (it.hasNext()) {
            it.next().m129664a(abstractC32018fo);
        }
    }

    /* renamed from: h */
    private void m129618h() throws C32012fi {
        try {
            this.f122664a = new C31996et(((AbstractC32011fh) this).f122720a.getInputStream(), this);
            this.f122665a = new C31997eu(((AbstractC32011fh) this).f122720a.getOutputStream(), this);
            Thread thread = new Thread("Blob Reader (" + ((AbstractC32004fa) this).f122695b + ")") { // from class: com.xiaomi.push.ey.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        C32001ey.this.f122664a.m129598a();
                    } catch (Exception e11) {
                        C32001ey.this.m129691c(9, e11);
                    }
                }
            };
            this.f122666a = thread;
            thread.start();
        } catch (Exception e11) {
            throw new C32012fi("Error to init reader and writer", e11);
        }
    }

    public C32001ey(XMPushService xMPushService, C32005fb c32005fb) {
        super(xMPushService, c32005fb);
    }

    /* renamed from: a */
    public synchronized byte[] m129628a() {
        try {
            if (this.f122667a == null && !TextUtils.isEmpty(((AbstractC32004fa) this).f122691a)) {
                String strM130900a = C32170ax.m130900a();
                StringBuilder sb2 = new StringBuilder();
                String str = ((AbstractC32004fa) this).f122691a;
                sb2.append(str.substring(str.length() / 2));
                sb2.append(strM130900a.substring(strM130900a.length() / 2));
                this.f122667a = C32164ar.m130878a(((AbstractC32004fa) this).f122691a.getBytes(), sb2.toString().getBytes());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f122667a;
    }

    @Override // com.xiaomi.push.AbstractC32004fa
    /* renamed from: b */
    public void mo129629b(C31994er c31994er) throws C32012fi {
        C31997eu c31997eu = this.f122665a;
        if (c31997eu != null) {
            try {
                int iM129600a = c31997eu.m129600a(c31994er);
                ((AbstractC32004fa) this).f122701d = SystemClock.elapsedRealtime();
                String strM129591f = c31994er.m129591f();
                if (!TextUtils.isEmpty(strM129591f)) {
                    C32029fz.m129798a(((AbstractC32004fa) this).f122690a, strM129591f, iM129600a, false, true, System.currentTimeMillis());
                }
                Iterator<AbstractC32004fa.a> it = ((AbstractC32004fa) this).f122698b.values().iterator();
                while (it.hasNext()) {
                    it.next().m129663a(c31994er);
                }
                return;
            } catch (Exception e11) {
                throw new C32012fi(e11);
            }
        }
        throw new C32012fi("the writer is null.");
    }

    /* renamed from: a */
    private C31994er m129616a(boolean z11) {
        C32000ex c32000ex = new C32000ex();
        if (z11) {
            c32000ex.m129572a("1");
        }
        byte[] bArrM129556a = C31992ep.m129556a();
        if (bArrM129556a != null) {
            C31965dp.j jVar = new C31965dp.j();
            jVar.m129371a(C31867a.m128567a(bArrM129556a));
            c32000ex.m129575a(jVar.m129471a(), (String) null);
        }
        return c32000ex;
    }

    @Override // com.xiaomi.push.AbstractC32011fh
    /* renamed from: a */
    public void mo129625a(boolean z11) throws C32012fi {
        if (this.f122665a != null) {
            C31994er c31994erM129616a = m129616a(z11);
            AbstractC31818b.m128227a("[Slim] SND ping id=" + c31994erM129616a.m129590e());
            mo129629b(c31994erM129616a);
            m129693f();
            return;
        }
        throw new C32012fi("The BlobWriter is null.");
    }

    @Override // com.xiaomi.push.AbstractC32004fa
    /* renamed from: a */
    public synchronized void mo129623a(C32159am.b bVar) {
        C31993eq.m129559a(bVar, m129690c(), this);
    }

    @Override // com.xiaomi.push.AbstractC32004fa
    /* renamed from: a */
    public synchronized void mo129624a(String str, String str2) {
        C31993eq.m129560a(str, str2, this);
    }

    @Override // com.xiaomi.push.AbstractC32011fh
    /* renamed from: a */
    public synchronized void mo129620a(int i11, Exception exc) {
        try {
            C31996et c31996et = this.f122664a;
            if (c31996et != null) {
                c31996et.m129599b();
                this.f122664a = null;
            }
            C31997eu c31997eu = this.f122665a;
            if (c31997eu != null) {
                try {
                    c31997eu.m129602b();
                } catch (Exception e11) {
                    AbstractC31818b.m128241d("SlimConnection shutdown cause exception: " + e11);
                }
                this.f122665a = null;
            }
            this.f122667a = null;
            super.mo129620a(i11, exc);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.xiaomi.push.AbstractC32011fh, com.xiaomi.push.AbstractC32004fa
    /* renamed from: a */
    public void mo129626a(C31994er[] c31994erArr) throws C32012fi {
        for (C31994er c31994er : c31994erArr) {
            mo129629b(c31994er);
        }
    }

    @Override // com.xiaomi.push.AbstractC32004fa
    @Deprecated
    /* renamed from: a */
    public void mo129622a(AbstractC32018fo abstractC32018fo) throws C32012fi {
        mo129629b(C31994er.m129561a(abstractC32018fo, (String) null));
    }

    @Override // com.xiaomi.push.AbstractC32011fh
    /* renamed from: a */
    public synchronized void mo129619a() {
        m129618h();
        this.f122665a.m129601a();
    }

    /* renamed from: a */
    public void m129621a(C31994er c31994er) {
        if (c31994er == null) {
            return;
        }
        if (AbstractC32183e.m130962a(c31994er)) {
            C31994er c31994er2 = new C31994er();
            c31994er2.m129569a(c31994er.m129564a());
            c31994er2.m129573a("SYNC", "ACK_RTT");
            c31994er2.m129572a(c31994er.m129590e());
            c31994er2.m129582b(c31994er.m129580b());
            c31994er2.m129570a(c31994er.m129586c());
            XMPushService xMPushService = ((AbstractC32004fa) this).f122690a;
            xMPushService.m130678a(new C32169aw(xMPushService, c31994er2));
        }
        if (c31994er.m129576a()) {
            AbstractC31818b.m128227a("[Slim] RCV blob chid=" + c31994er.m129564a() + "; id=" + c31994er.m129590e() + "; errCode=" + c31994er.m129579b() + "; err=" + c31994er.m129587c());
        }
        if (c31994er.m129564a() == 0) {
            if ("PING".equals(c31994er.m129566a())) {
                AbstractC31818b.m128227a("[Slim] RCV ping id=" + c31994er.m129590e());
                m129694g();
            } else if ("CLOSE".equals(c31994er.m129566a())) {
                m129691c(13, null);
            }
        }
        Iterator<AbstractC32004fa.a> it = ((AbstractC32004fa) this).f122694a.values().iterator();
        while (it.hasNext()) {
            it.next().m129663a(c31994er);
        }
    }
}
