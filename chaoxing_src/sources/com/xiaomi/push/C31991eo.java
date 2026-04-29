package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31892ax;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.C32091ig;
import com.xiaomi.push.service.C32170ax;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import org.joda.time.DateTimeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.eo */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31991eo {

    /* renamed from: a */
    private int f122619a;

    /* renamed from: a */
    private long f122620a;

    /* renamed from: a */
    private C31990en f122622a;

    /* renamed from: a */
    private String f122623a;

    /* renamed from: a */
    private boolean f122624a = false;

    /* renamed from: a */
    private C31892ax f122621a = C31892ax.m128714a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.eo$a */
    public static class a {

        /* renamed from: a */
        static final C31991eo f122626a = new C31991eo();
    }

    /* renamed from: a */
    public static C31991eo m129538a() {
        return a.f122626a;
    }

    /* renamed from: a */
    public static C31990en m129537a() {
        C31990en c31990en;
        C31991eo c31991eo = a.f122626a;
        synchronized (c31991eo) {
            c31990en = c31991eo.f122622a;
        }
        return c31990en;
    }

    /* renamed from: b */
    public boolean m129546b() {
        m129539a();
        if (this.f122624a && this.f122621a.m128716a() > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public synchronized void m129544a(XMPushService xMPushService) {
        this.f122622a = new C31990en(xMPushService);
        this.f122623a = "";
        C32170ax.m130899a().m130911a(new C32170ax.a() { // from class: com.xiaomi.push.eo.1
            @Override // com.xiaomi.push.service.C32170ax.a
            /* renamed from: a */
            public void mo129547a(C31965dp.b bVar) {
                if (bVar.m129266e()) {
                    C31991eo.m129538a().m129542a(bVar.m129265e());
                }
            }
        });
    }

    /* renamed from: a */
    public boolean m129545a() {
        return this.f122624a;
    }

    /* renamed from: a */
    public void m129542a(int i11) {
        if (i11 > 0) {
            int i12 = i11 * 1000;
            if (i12 > 604800000) {
                i12 = DateTimeConstants.MILLIS_PER_WEEK;
            }
            if (this.f122619a == i12 && this.f122624a) {
                return;
            }
            this.f122624a = true;
            this.f122620a = System.currentTimeMillis();
            this.f122619a = i12;
            AbstractC31818b.m128239c("enable dot duration = " + i12 + " start = " + this.f122620a);
        }
    }

    /* renamed from: a */
    private void m129539a() {
        if (!this.f122624a || System.currentTimeMillis() - this.f122620a <= this.f122619a) {
            return;
        }
        this.f122624a = false;
        this.f122620a = 0L;
    }

    /* renamed from: a */
    public synchronized C31987ek m129541a() {
        C31987ek c31987ekM129536a;
        if (m129546b()) {
            c31987ekM129536a = m129536a(!C31889au.m128684d(this.f122622a.f122611a) ? 375 : 750);
        } else {
            c31987ekM129536a = null;
        }
        return c31987ekM129536a;
    }

    /* renamed from: a */
    private C31987ek m129536a(int i11) {
        ArrayList arrayList = new ArrayList();
        C31987ek c31987ek = new C31987ek(this.f122623a, arrayList);
        if (!C31889au.m128684d(this.f122622a.f122611a)) {
            c31987ek.m129513a(C32084i.m130536i(this.f122622a.f122611a));
        }
        C32093ii c32093ii = new C32093ii(i11);
        AbstractC32085ia abstractC32085iaMo130508a = new C32091ig.a().mo130508a(c32093ii);
        try {
            c31987ek.mo129493b(abstractC32085iaMo130508a);
        } catch (C32078hu unused) {
        }
        LinkedList<C31892ax.a> linkedListM128717a = this.f122621a.m128717a();
        while (linkedListM128717a.size() > 0) {
            try {
                C31986ej c31986ejM129535a = m129535a(linkedListM128717a.getLast());
                if (c31986ejM129535a != null) {
                    c31986ejM129535a.mo129493b(abstractC32085iaMo130508a);
                }
                if (c32093ii.m130545a() > i11) {
                    break;
                }
                if (c31986ejM129535a != null) {
                    arrayList.add(c31986ejM129535a);
                }
                linkedListM128717a.removeLast();
            } catch (C32078hu | NoSuchElementException unused2) {
            }
        }
        return c31987ek;
    }

    /* renamed from: a */
    public synchronized C31986ej m129540a() {
        C31986ej c31986ej;
        c31986ej = new C31986ej();
        c31986ej.m129485a(C31889au.m128670a((Context) this.f122622a.f122611a));
        c31986ej.f122580a = (byte) 0;
        c31986ej.f122584b = 1;
        c31986ej.m129500d((int) (System.currentTimeMillis() / 1000));
        return c31986ej;
    }

    /* renamed from: a */
    private C31986ej m129535a(C31892ax.a aVar) {
        if (aVar.f122010a == 0) {
            Object obj = aVar.f122011a;
            if (obj instanceof C31986ej) {
                return (C31986ej) obj;
            }
            return null;
        }
        C31986ej c31986ejM129540a = m129540a();
        c31986ejM129540a.m129484a(EnumC31985ei.CHANNEL_STATS_COUNTER.m129481a());
        c31986ejM129540a.m129496c(aVar.f122010a);
        c31986ejM129540a.m129497c(aVar.f122012a);
        return c31986ejM129540a;
    }

    /* renamed from: a */
    public synchronized void m129543a(C31986ej c31986ej) {
        this.f122621a.m128718a(c31986ej);
    }
}
