package cn.fly.commons.p028a;

import android.text.TextUtils;
import cn.fly.commons.C2723ae;
import cn.fly.commons.C2728c;
import cn.fly.commons.C2787m;
import cn.fly.commons.C2792r;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.d;
import cn.fly.tools.utils.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: cn.fly.commons.a.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2717o extends AbstractRunnableC2705c {

    /* renamed from: c */
    private volatile long f2801c;

    /* renamed from: d */
    private volatile AtomicInteger f2802d;

    public C2717o() {
        super(C2787m.m3318a("002Dhi$i"), 0L, C2787m.m3318a("004@hi.iHhkfl"), 300L, AbstractRunnableC2705c.m2669a(C2787m.m3318a("002Dhi$i"), (Long) 0L));
        this.f2801c = 0L;
        this.f2802d = new AtomicInteger(0);
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: a */
    public void mo2652a() {
        Object obj = this.f2738b;
        if (obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            this.f2802d.set(0);
        }
        m2777n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void m2777n() {
        this.f2801c = System.currentTimeMillis();
        C2792r.m3358a(new d<ArrayList<HashMap<String, Object>>>() { // from class: cn.fly.commons.a.o.2
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void m2779a(ArrayList<HashMap<String, Object>> arrayList) {
                if (arrayList != null) {
                    try {
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<HashMap<String, Object>> it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object obj = it.next().get(C2787m.m3318a("0054hlgngngghn"));
                            if (obj != null) {
                                arrayList2.add(String.valueOf(obj));
                            }
                        }
                        Collections.sort(arrayList2);
                        String strMD5 = Data.MD5(TextUtils.join("", arrayList2));
                        C2723ae c2723aeM2847b = C2723ae.m2847b();
                        String str = C2723ae.f2866j;
                        String strM2866b = c2723aeM2847b.m2866b(str, (String) null);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C2723ae c2723aeM2847b2 = C2723ae.m2847b();
                        String str2 = C2723ae.f2867k;
                        long jM2865b = c2723aeM2847b2.m2865b(str2, 0L);
                        long jIntValue = ((Integer) C2717o.this.m2674a(C2787m.m3318a("005WhiYiJgl'fl"), (String) 7200)).intValue() * 1000;
                        if (strM2866b == null || !strM2866b.equals(strMD5) || jCurrentTimeMillis - jIntValue >= jM2865b) {
                            C2717o.this.m2679a(0L, "WLMT", (Object) arrayList, true);
                            C2723ae.m2847b().m2859a(str, strMD5);
                            C2723ae.m2847b().m2857a(str2, jCurrentTimeMillis);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().w(th);
                    }
                }
            }
        });
    }

    @Override // cn.fly.commons.p028a.AbstractRunnableC2705c
    /* renamed from: d */
    public void mo2686d() {
        k.a().a(getClass().getName(), new k.a() { // from class: cn.fly.commons.a.o.1
            /* renamed from: a */
            public void m2778a() {
                if (C2717o.this.mo2688f()) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() - C2717o.this.f2801c;
                        long jIntValue = ((Integer) C2728c.m2953a("wsct", 300)).intValue() * 1000;
                        if (jCurrentTimeMillis >= jIntValue) {
                            C2717o.this.m2777n();
                        } else if (C2717o.this.f2802d.get() == 0) {
                            C2717o.this.f2802d.getAndSet(1);
                            C2717o.this.m2672a(Boolean.TRUE);
                            RunnableC2706d.m2700a().m2703a(C2717o.this, (jIntValue - jCurrentTimeMillis) / 1000, 0);
                        }
                    } catch (Throwable th) {
                        FlyLog.getInstance().d(th);
                    }
                }
            }
        });
    }
}
