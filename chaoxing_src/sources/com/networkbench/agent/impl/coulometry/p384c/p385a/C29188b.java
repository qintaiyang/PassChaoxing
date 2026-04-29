package com.networkbench.agent.impl.coulometry.p384c.p385a;

import android.app.PendingIntent;
import android.os.SystemClock;
import com.networkbench.agent.impl.coulometry.p383b.AbstractC29175b;
import com.networkbench.agent.impl.coulometry.p383b.C29174a;
import com.networkbench.agent.impl.coulometry.p384c.AbstractC29186a;
import com.networkbench.agent.impl.coulometry.p384c.C29208d;
import com.networkbench.agent.impl.coulometry.p384c.C29211e;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.util.C29705p;
import java.lang.reflect.Method;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.coulometry.c.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29188b extends AbstractC29186a {

    /* renamed from: c */
    C29174a f110113c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.coulometry.c.a.b$a */
    public class a extends C29211e {
        public a() {
        }

        @Override // com.networkbench.agent.impl.coulometry.p384c.C29211e
        /* renamed from: a */
        public boolean mo117215a(Object obj, Method method, Object[] objArr) throws Throwable {
            C29245h.m117499z("AlarmManager  method :  remove() ");
            Object obj2 = objArr[0];
            if (obj2 == null || !(obj2 instanceof PendingIntent)) {
                return super.mo117215a(obj, method, objArr);
            }
            int iHashCode = obj2.hashCode();
            C29245h.m117499z("AlarmManager  method :  remove()  pendingIntent : " + iHashCode);
            C29208d c29208d = (C29208d) ((AbstractC29186a) C29188b.this).f110112b.get(Integer.valueOf(iHashCode));
            if (c29208d != null) {
                C29188b.this.f110113c.m117159a(c29208d);
            }
            ((AbstractC29186a) C29188b.this).f110112b.remove(Integer.valueOf(iHashCode));
            return super.mo117215a(obj, method, objArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.coulometry.c.a.b$b */
    public class b extends C29211e {
        public b() {
        }

        @Override // com.networkbench.agent.impl.coulometry.p384c.C29211e
        /* renamed from: a */
        public boolean mo117215a(Object obj, Method method, Object[] objArr) throws Throwable {
            C29245h.m117499z("AlarmManager  method :  set() ");
            C29208d c29208d = new C29208d();
            boolean z11 = false;
            int i11 = 0;
            for (Object obj2 : objArr) {
                if ((obj2 instanceof Integer) && !z11) {
                    c29208d.f110141d = ((Integer) obj2).intValue();
                    z11 = true;
                } else if (obj2 instanceof Long) {
                    if (i11 == 0) {
                        long jLongValue = ((Long) obj2).longValue();
                        c29208d.f110139b = jLongValue;
                        int i12 = c29208d.f110141d;
                        if (i12 != 1 && i12 != 0) {
                            jLongValue = (jLongValue + System.currentTimeMillis()) - SystemClock.elapsedRealtime();
                        }
                        c29208d.f110139b = jLongValue;
                    } else if (i11 == 2) {
                        c29208d.f110142e = ((Long) obj2).longValue();
                    }
                    i11++;
                } else if (obj2 instanceof PendingIntent) {
                    PendingIntent pendingIntent = (PendingIntent) obj2;
                    ((AbstractC29186a) C29188b.this).f110112b.put(Integer.valueOf(pendingIntent.hashCode()), c29208d);
                    C29245h.m117499z("AlarmManager  method :  set()  pendingIntent : " + pendingIntent.hashCode());
                }
            }
            c29208d.f110138a = c29208d.f110139b;
            if (C29705p.m119822v().m119868aE().m119996c()) {
                c29208d.f110143f = Thread.currentThread().getStackTrace();
            }
            return super.mo117215a(obj, method, objArr);
        }
    }

    @Override // com.networkbench.agent.impl.coulometry.p384c.AbstractC29186a
    /* renamed from: b */
    public void mo117207b() {
        this.f110111a.put(C40592d.f148097h, new b());
        this.f110111a.put("remove", new a());
    }

    public C29188b(AbstractC29175b abstractC29175b) {
        this.f110113c = (C29174a) abstractC29175b;
    }
}
