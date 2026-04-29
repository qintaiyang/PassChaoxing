package cn.fly.commons.p076a;

import android.text.TextUtils;
import cn.fly.commons.C3322ae;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3391r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3519d;
import cn.fly.tools.utils.C3526k;
import cn.fly.tools.utils.Data;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.fly.commons.a.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3316o extends AbstractRunnableC3304c {

    /* renamed from: c */
    private volatile long f4750c;

    /* renamed from: d */
    private volatile AtomicInteger f4751d;

    public C3316o() {
        super(C3386m.m6881a("002Dhi$i"), 0L, C3386m.m6881a("004@hi.iHhkfl"), 300L, AbstractRunnableC3304c.m6265a(C3386m.m6881a("002Dhi$i"), (Long) 0L));
        this.f4750c = 0L;
        this.f4751d = new AtomicInteger(0);
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: a */
    public void mo6248a() {
        Object obj = this.f4687b;
        if (obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            this.f4751d.set(0);
        }
        m6368n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m6368n() {
        this.f4750c = System.currentTimeMillis();
        C3391r.m6921a(new AbstractC3519d<ArrayList<HashMap<String, Object>>>() { // from class: cn.fly.commons.a.o.2
            @Override // cn.fly.tools.utils.AbstractC3519d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo6292a(ArrayList<HashMap<String, Object>> arrayList) {
                if (arrayList != null) {
                    try {
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<HashMap<String, Object>> it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object obj = it.next().get(C3386m.m6881a("0054hlgngngghn"));
                            if (obj != null) {
                                arrayList2.add(String.valueOf(obj));
                            }
                        }
                        Collections.sort(arrayList2);
                        String strMD5 = Data.MD5(TextUtils.join("", arrayList2));
                        C3322ae c3322aeM6432b = C3322ae.m6432b();
                        String str = C3322ae.f4815j;
                        String strM6451b = c3322aeM6432b.m6451b(str, (String) null);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C3322ae c3322aeM6432b2 = C3322ae.m6432b();
                        String str2 = C3322ae.f4816k;
                        long jM6450b = c3322aeM6432b2.m6450b(str2, 0L);
                        long jIntValue = ((Integer) C3316o.this.m6270a(C3386m.m6881a("005WhiYiJgl'fl"), (String) 7200)).intValue() * 1000;
                        if (strM6451b == null || !strM6451b.equals(strMD5) || jCurrentTimeMillis - jIntValue >= jM6450b) {
                            C3316o.this.m6275a(0L, "WLMT", (Object) arrayList, true);
                            C3322ae.m6432b().m6444a(str, strMD5);
                            C3322ae.m6432b().m6442a(str2, jCurrentTimeMillis);
                        }
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m7936w(th2);
                    }
                }
            }
        });
    }

    @Override // cn.fly.commons.p076a.AbstractRunnableC3304c
    /* renamed from: d */
    public void mo6282d() {
        C3526k.m8330a().m8333a(getClass().getName(), new C3526k.a() { // from class: cn.fly.commons.a.o.1
            @Override // cn.fly.tools.utils.C3526k.a
            /* renamed from: a */
            public void mo6364a() {
                if (C3316o.this.mo6284f()) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() - C3316o.this.f4750c;
                        long jIntValue = ((Integer) C3327c.m6532a("wsct", 300)).intValue() * 1000;
                        if (jCurrentTimeMillis >= jIntValue) {
                            C3316o.this.m6368n();
                        } else if (C3316o.this.f4751d.get() == 0) {
                            C3316o.this.f4751d.getAndSet(1);
                            C3316o.this.m6268a(Boolean.TRUE);
                            RunnableC3305d.m6293a().m6296a(C3316o.this, (jIntValue - jCurrentTimeMillis) / 1000, 0);
                        }
                    } catch (Throwable th2) {
                        FlyLog.getInstance().m7920d(th2);
                    }
                }
            }
        });
    }
}
