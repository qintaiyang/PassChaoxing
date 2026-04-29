package com.coralline.sea01;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25366x {

    /* renamed from: a */
    public static C25366x f96536a;

    /* renamed from: b */
    public static Map<CountDownLatch, a> f96537b = Collections.synchronizedMap(new HashMap());

    /* renamed from: a */
    public static synchronized C25366x m103665a() {
        try {
            if (f96536a == null) {
                f96536a = new C25366x();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f96536a;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.coralline.sea01.x$a */
    public class a {

        /* renamed from: a */
        public String f96538a;

        /* renamed from: b */
        public String f96539b;

        /* renamed from: c */
        public String f96540c;

        /* renamed from: d */
        public String f96541d;

        public a(C25366x c25366x, String str, String str2, String str3) {
            this.f96538a = str;
            this.f96539b = str2;
            this.f96540c = str3;
        }
    }

    /* renamed from: a */
    public final void m103667a(a aVar) throws InterruptedException {
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            HashMap map = new HashMap();
            map.put("message_type", aVar.f96538a);
            map.put("protol_type", aVar.f96539b);
            map.put("body", aVar.f96540c);
            map.put("latch", countDownLatch);
            C25342p.m103589a().m103592a(map, 102);
            f96537b.put(countDownLatch, aVar);
            countDownLatch.await();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public void m103668a(Object obj) {
        try {
            if (!(obj instanceof HashMap)) {
                obj.getClass();
                return;
            }
            HashMap map = (HashMap) obj;
            String str = (String) map.get("response");
            CountDownLatch countDownLatch = (CountDownLatch) map.get("latch");
            f96537b.get(countDownLatch).f96541d = str;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public String m103666a(String str, String str2, String str3) {
        try {
            a aVar = new a(this, str, str2, str3);
            m103667a(aVar);
            return aVar.f96541d;
        } catch (Exception unused) {
            return null;
        }
    }
}
