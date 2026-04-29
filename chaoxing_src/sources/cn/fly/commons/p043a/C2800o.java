package cn.fly.commons.p043a;

import android.text.TextUtils;
import cn.fly.commons.C2806ae;
import cn.fly.commons.C2811c;
import cn.fly.commons.C2870m;
import cn.fly.commons.C2875r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.AbstractC3003d;
import cn.fly.tools.utils.C3010k;
import cn.fly.tools.utils.Data;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.fly.commons.a.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2800o extends AbstractRunnableC2788c {

    /* renamed from: c */
    private volatile long f3043c;

    /* renamed from: d */
    private volatile AtomicInteger f3044d;

    public C2800o() {
        super(C2870m.m3590a("002Dhi$i"), 0L, C2870m.m3590a("004@hi.iHhkfl"), 300L, AbstractRunnableC2788c.m2974a(C2870m.m3590a("002Dhi$i"), (Long) 0L));
        this.f3043c = 0L;
        this.f3044d = new AtomicInteger(0);
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: a */
    public void mo2957a() {
        Object obj = this.f2980b;
        if (obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            this.f3044d.set(0);
        }
        m3077n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m3077n() {
        this.f3043c = System.currentTimeMillis();
        C2875r.m3630a(new AbstractC3003d<ArrayList<HashMap<String, Object>>>() { // from class: cn.fly.commons.a.o.2
            @Override // cn.fly.tools.utils.AbstractC3003d
            /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo3001a(ArrayList<HashMap<String, Object>> arrayList) {
                if (arrayList != null) {
                    try {
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<HashMap<String, Object>> it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object obj = it.next().get(C2870m.m3590a("0054hlgngngghn"));
                            if (obj != null) {
                                arrayList2.add(String.valueOf(obj));
                            }
                        }
                        Collections.sort(arrayList2);
                        String strMD5 = Data.MD5(TextUtils.join("", arrayList2));
                        C2806ae c2806aeM3141b = C2806ae.m3141b();
                        String str = C2806ae.f3108j;
                        String strM3160b = c2806aeM3141b.m3160b(str, (String) null);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C2806ae c2806aeM3141b2 = C2806ae.m3141b();
                        String str2 = C2806ae.f3109k;
                        long jM3159b = c2806aeM3141b2.m3159b(str2, 0L);
                        long jIntValue = ((Integer) C2800o.this.m2979a(C2870m.m3590a("005WhiYiJgl'fl"), (String) 7200)).intValue() * 1000;
                        if (strM3160b == null || !strM3160b.equals(strMD5) || jCurrentTimeMillis - jIntValue >= jM3159b) {
                            C2800o.this.m2984a(0L, "WLMT", (Object) arrayList, true);
                            C2806ae.m3141b().m3153a(str, strMD5);
                            C2806ae.m3141b().m3151a(str2, jCurrentTimeMillis);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().m4645w(th);
                    }
                }
            }
        });
    }

    @Override // cn.fly.commons.p043a.AbstractRunnableC2788c
    /* renamed from: d */
    public void mo2991d() {
        C3010k.m5039a().m5042a(getClass().getName(), new C3010k.a() { // from class: cn.fly.commons.a.o.1
            @Override // cn.fly.tools.utils.C3010k.a
            /* renamed from: a */
            public void mo3073a() {
                if (C2800o.this.mo2993f()) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() - C2800o.this.f3043c;
                        long jIntValue = ((Integer) C2811c.m3241a("wsct", 300)).intValue() * 1000;
                        if (jCurrentTimeMillis >= jIntValue) {
                            C2800o.this.m3077n();
                        } else if (C2800o.this.f3044d.get() == 0) {
                            C2800o.this.f3044d.getAndSet(1);
                            C2800o.this.m2977a(Boolean.TRUE);
                            RunnableC2789d.m3002a().m3005a(C2800o.this, (jIntValue - jCurrentTimeMillis) / 1000, 0);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().m4629d(th);
                    }
                }
            }
        });
    }
}
