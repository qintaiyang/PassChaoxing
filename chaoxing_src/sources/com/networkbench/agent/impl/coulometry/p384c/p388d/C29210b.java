package com.networkbench.agent.impl.coulometry.p384c.p388d;

import android.os.IBinder;
import com.networkbench.agent.impl.coulometry.p383b.AbstractC29175b;
import com.networkbench.agent.impl.coulometry.p383b.C29185l;
import com.networkbench.agent.impl.coulometry.p384c.AbstractC29186a;
import com.networkbench.agent.impl.coulometry.p384c.C29208d;
import com.networkbench.agent.impl.coulometry.p384c.C29211e;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.d.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29210b extends AbstractC29186a {

    /* renamed from: c */
    C29185l f110146c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.coulometry.c.d.b$a */
    public class a extends C29211e {
        public a() {
        }

        @Override // com.networkbench.agent.impl.coulometry.p384c.C29211e
        /* renamed from: a */
        public boolean mo117215a(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2;
            C29208d c29208d;
            C29245h.m117499z(" acquireWakeLock ");
            if (objArr.length >= 4 && (obj2 = objArr[0]) != null && (obj2 instanceof IBinder)) {
                int iHashCode = obj2.hashCode();
                if (((AbstractC29186a) C29210b.this).f110112b.containsKey(Integer.valueOf(iHashCode))) {
                    c29208d = (C29208d) ((AbstractC29186a) C29210b.this).f110112b.get(Integer.valueOf(iHashCode));
                    if (c29208d == null) {
                        return super.mo117215a(obj, method, objArr);
                    }
                } else {
                    c29208d = new C29208d();
                    Object obj3 = objArr[1];
                    if (obj3 == null || !(obj3 instanceof Integer)) {
                        return super.mo117215a(obj, method, objArr);
                    }
                    Object obj4 = objArr[2];
                    if (obj4 != null && (obj4 instanceof String)) {
                        c29208d.f110140c = -1L;
                    }
                }
                if (C29705p.m119822v().m119868aE().m119996c()) {
                    c29208d.f110143f = Thread.currentThread().getStackTrace();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                c29208d.f110139b = jCurrentTimeMillis;
                c29208d.f110138a = jCurrentTimeMillis;
                ((AbstractC29186a) C29210b.this).f110112b.put(Integer.valueOf(iHashCode), c29208d);
                C29210b.this.f110146c.m117203a(c29208d);
                C29210b.this.f110146c.m117204c();
            }
            return super.mo117215a(obj, method, objArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.coulometry.c.d.b$b */
    public class b extends C29211e {
        public b() {
        }

        @Override // com.networkbench.agent.impl.coulometry.p384c.C29211e
        /* renamed from: a */
        public boolean mo117215a(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2;
            C29245h.m117499z("  releaseWakeLock  ");
            if (objArr.length == 2 && (obj2 = objArr[0]) != null && (obj2 instanceof IBinder)) {
                int iHashCode = obj2.hashCode();
                C29208d c29208d = (C29208d) ((AbstractC29186a) C29210b.this).f110112b.get(Integer.valueOf(iHashCode));
                if (c29208d == null) {
                    return super.mo117215a(obj, method, objArr);
                }
                c29208d.f110140c = System.currentTimeMillis();
                C29245h.m117499z("  releaseWakeLock  " + c29208d.toString());
                C29210b.this.f110146c.m117202a(c29208d.f110140c, c29208d.f110139b, c29208d);
                ((AbstractC29186a) C29210b.this).f110112b.remove(Integer.valueOf(iHashCode));
            }
            return super.mo117215a(obj, method, objArr);
        }
    }

    @Override // com.networkbench.agent.impl.coulometry.p384c.AbstractC29186a
    /* renamed from: b */
    public void mo117207b() {
        this.f110111a.put("acquireWakeLock", new a());
        this.f110111a.put("releaseWakeLock", new b());
    }

    public C29210b(AbstractC29175b abstractC29175b) {
        this.f110146c = (C29185l) abstractC29175b;
    }
}
