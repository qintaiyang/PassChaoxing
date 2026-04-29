package com.networkbench.agent.impl.coulometry.p384c.p386b;

import com.networkbench.agent.impl.coulometry.p383b.AbstractC29175b;
import com.networkbench.agent.impl.coulometry.p383b.C29178e;
import com.networkbench.agent.impl.coulometry.p384c.AbstractC29186a;
import com.networkbench.agent.impl.coulometry.p384c.C29208d;
import com.networkbench.agent.impl.coulometry.p384c.C29211e;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.b.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29191b extends AbstractC29186a {

    /* renamed from: c */
    C29178e f110119c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.coulometry.c.b.b$a */
    public class a extends C29211e {
        public a() {
        }

        @Override // com.networkbench.agent.impl.coulometry.p384c.C29211e
        /* renamed from: a */
        public boolean mo117215a(Object obj, Method method, Object[] objArr) throws Throwable {
            C29245h.m117499z("LocationManager method : removeUpdates");
            Object obj2 = objArr[0];
            if (obj2 == null) {
                return super.mo117215a(obj, method, objArr);
            }
            int iHashCode = obj2.hashCode();
            C29208d c29208d = (C29208d) ((AbstractC29186a) C29191b.this).f110112b.get(Integer.valueOf(iHashCode));
            if (c29208d == null) {
                return super.mo117215a(obj, method, objArr);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            c29208d.f110140c = jCurrentTimeMillis;
            C29191b.this.f110119c.m117172a(jCurrentTimeMillis, c29208d.f110139b, c29208d);
            ((AbstractC29186a) C29191b.this).f110112b.remove(Integer.valueOf(iHashCode));
            return super.mo117215a(obj, method, objArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.coulometry.c.b.b$b */
    public class b extends C29211e {
        public b() {
        }

        @Override // com.networkbench.agent.impl.coulometry.p384c.C29211e
        /* renamed from: a */
        public boolean mo117215a(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2;
            C29245h.m117499z("LocationManager method : requestLocationUpdates");
            if (objArr[0] == null || (obj2 = objArr[1]) == null) {
                return super.mo117215a(obj, method, objArr);
            }
            int iHashCode = obj2.hashCode();
            C29208d c29208d = (C29208d) ((AbstractC29186a) C29191b.this).f110112b.get(Integer.valueOf(iHashCode));
            if (c29208d == null) {
                c29208d = new C29208d();
                ((AbstractC29186a) C29191b.this).f110112b.put(Integer.valueOf(iHashCode), c29208d);
                c29208d.f110140c = -1L;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            c29208d.f110139b = jCurrentTimeMillis;
            c29208d.f110138a = jCurrentTimeMillis;
            c29208d.f110140c = -1L;
            if (C29705p.m119822v().m119868aE().m119996c()) {
                c29208d.f110143f = Thread.currentThread().getStackTrace();
            }
            C29191b.this.f110119c.m117173a(c29208d);
            C29191b.this.f110119c.m117174c();
            return super.mo117215a(obj, method, objArr);
        }
    }

    @Override // com.networkbench.agent.impl.coulometry.p384c.AbstractC29186a
    /* renamed from: b */
    public void mo117207b() {
        this.f110111a.put("requestLocationUpdates", new b());
        this.f110111a.put("removeUpdates", new a());
    }

    public C29191b(AbstractC29175b abstractC29175b) {
        this.f110119c = (C29178e) abstractC29175b;
    }
}
