package com.meizu.p352k0;

import com.meizu.p348i0.InterfaceC28953a;
import com.meizu.p350j0.AbstractC28957a;
import com.meizu.p350j0.C28961e;
import com.meizu.p350j0.C28963g;
import com.meizu.p356m0.C28980a;
import com.meizu.p356m0.C28982c;
import com.meizu.p356m0.InterfaceC28983d;
import com.meizu.p362p0.C29005c;
import com.meizu.p362p0.C29007e;
import com.meizu.p367t.C29027i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.k0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28966a extends AbstractC28957a {

    /* renamed from: r */
    private final String f108980r;

    /* renamed from: s */
    private InterfaceC28983d f108981s;

    /* renamed from: t */
    private int f108982t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.k0.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (((AbstractC28957a) C28966a.this).f108940q.compareAndSet(false, true)) {
                C28966a.this.m115877d();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.k0.a$b */
    public class b implements Callable<Integer> {

        /* renamed from: a */
        final /* synthetic */ C29027i f108984a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(C29027i c29027i) {
            this.f108984a = c29027i;
        }

        /* renamed from: a */
        public Integer m115878a() {
            return Integer.valueOf(C28966a.this.m115824a(this.f108984a));
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Integer call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM115878a = m115878a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM115878a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.meizu.k0.a$c */
    public class c implements Callable<Boolean> {

        /* renamed from: a */
        final /* synthetic */ Long f108986a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(Long l11) {
            this.f108986a = l11;
        }

        /* renamed from: a */
        public Boolean m115879a() {
            return Boolean.valueOf(C28966a.this.f108981s.mo116009a(this.f108986a.longValue()));
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM115879a = m115879a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM115879a;
        }
    }

    /* renamed from: b */
    private LinkedList<Boolean> m115873b(LinkedList<Long> linkedList) {
        boolean zBooleanValue;
        LinkedList<Boolean> linkedList2 = new LinkedList<>();
        LinkedList linkedList3 = new LinkedList();
        Iterator<Long> it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList3.add(C28967b.m115881a(m115871a(it.next())));
        }
        C29005c.m116084a(this.f108980r, "Removal Futures: %s", Integer.valueOf(linkedList3.size()));
        for (int i11 = 0; i11 < linkedList3.size(); i11++) {
            try {
                zBooleanValue = ((Boolean) ((Future) linkedList3.get(i11)).get(5L, TimeUnit.SECONDS)).booleanValue();
            } catch (InterruptedException e11) {
                C29005c.m116085b(this.f108980r, "Removal Future was interrupted: %s", e11.getMessage());
                zBooleanValue = false;
                linkedList2.add(Boolean.valueOf(zBooleanValue));
            } catch (ExecutionException e12) {
                C29005c.m116085b(this.f108980r, "Removal Future failed: %s", e12.getMessage());
                zBooleanValue = false;
                linkedList2.add(Boolean.valueOf(zBooleanValue));
            } catch (TimeoutException e13) {
                C29005c.m116085b(this.f108980r, "Removal Future had a timeout: %s", e13.getMessage());
                zBooleanValue = false;
                linkedList2.add(Boolean.valueOf(zBooleanValue));
            }
            linkedList2.add(Boolean.valueOf(zBooleanValue));
        }
        return linkedList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b4  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private LinkedList<C28963g> m115870a(LinkedList<C28961e> linkedList) {
        int iIntValue;
        LinkedList<C28963g> linkedList2 = new LinkedList<>();
        LinkedList linkedList3 = new LinkedList();
        Iterator<C28961e> it = linkedList.iterator();
        while (it.hasNext()) {
            linkedList3.add(C28967b.m115881a(m115874b(it.next().m115840b())));
        }
        C29005c.m116084a(this.f108980r, "Request Futures: %s", Integer.valueOf(linkedList3.size()));
        for (int i11 = 0; i11 < linkedList3.size(); i11++) {
            try {
                iIntValue = ((Integer) ((Future) linkedList3.get(i11)).get(5L, TimeUnit.SECONDS)).intValue();
            } catch (InterruptedException e11) {
                C29005c.m116085b(this.f108980r, "Request Future was interrupted: %s", e11.getMessage());
                iIntValue = -1;
                if (linkedList.get(i11).m115841c()) {
                }
            } catch (ExecutionException e12) {
                C29005c.m116085b(this.f108980r, "Request Future failed: %s", e12.getMessage());
                iIntValue = -1;
                if (linkedList.get(i11).m115841c()) {
                }
            } catch (TimeoutException e13) {
                C29005c.m116085b(this.f108980r, "Request Future had a timeout: %s", e13.getMessage());
                iIntValue = -1;
                if (linkedList.get(i11).m115841c()) {
                }
            }
            if (linkedList.get(i11).m115841c()) {
                linkedList2.add(new C28963g(m115827a(iIntValue), linkedList.get(i11).m115839a()));
            } else {
                linkedList2.add(new C28963g(true, linkedList.get(i11).m115839a()));
            }
        }
        return linkedList2;
    }

    /* renamed from: b */
    private Callable<Integer> m115874b(C29027i c29027i) {
        return new b(c29027i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m115877d() throws InterruptedException {
        if (!C29007e.m116099d(this.f108926c)) {
            C29005c.m116085b(this.f108980r, "Emitter loop stopping: emitter offline.", new Object[0]);
        } else {
            if (this.f108981s.mo116010b() > 0) {
                this.f108982t = 0;
                LinkedList<C28963g> linkedListM115870a = m115870a(m115825a(this.f108981s.mo116005a()));
                C29005c.m116086c(this.f108980r, "Processing emitter results.", new Object[0]);
                LinkedList<Long> linkedList = new LinkedList<>();
                Iterator<C28963g> it = linkedListM115870a.iterator();
                int size = 0;
                int size2 = 0;
                while (it.hasNext()) {
                    C28963g next = it.next();
                    if (next.m115843b()) {
                        linkedList.addAll(next.m115842a());
                        size2 += next.m115842a().size();
                    } else {
                        size += next.m115842a().size();
                        C29005c.m116085b(this.f108980r, "Request sending failed but we will retry later.", new Object[0]);
                    }
                }
                m115873b(linkedList);
                C29005c.m116084a(this.f108980r, "Success Count: %s", Integer.valueOf(size2));
                C29005c.m116084a(this.f108980r, "Failure Count: %s", Integer.valueOf(size));
                if (size > 0 && size2 == 0) {
                    if (C29007e.m116099d(this.f108926c)) {
                        C29005c.m116085b(this.f108980r, "Ensure collector path is valid: %s", m115829c());
                    }
                    C29005c.m116085b(this.f108980r, "Emitter loop stopping: failures.", new Object[0]);
                }
                m115877d();
                return;
            }
            int i11 = this.f108982t;
            if (i11 < this.f108934k) {
                this.f108982t = i11 + 1;
                C29005c.m116085b(this.f108980r, "Emitter database empty: " + this.f108982t, new Object[0]);
                try {
                    this.f108938o.sleep(this.f108933j);
                } catch (InterruptedException e11) {
                    C29005c.m116085b(this.f108980r, "Emitter thread sleep interrupted: " + e11.toString(), new Object[0]);
                }
                m115877d();
                return;
            }
            C29005c.m116085b(this.f108980r, "Emitter loop stopping: empty limit reached.", new Object[0]);
        }
        this.f108940q.compareAndSet(true, false);
    }

    public C28966a(AbstractC28957a.a aVar) {
        super(aVar);
        String simpleName = C28966a.class.getSimpleName();
        this.f108980r = simpleName;
        C28980a c28980a = new C28980a(this.f108926c, this.f108935l);
        this.f108981s = c28980a;
        if (!c28980a.isOpen()) {
            this.f108981s = new C28982c(this.f108935l);
            C29005c.m116085b(simpleName, "init memory store", new Object[0]);
        }
    }

    /* renamed from: a */
    private Callable<Boolean> m115871a(Long l11) {
        return new c(l11);
    }

    @Override // com.meizu.p350j0.AbstractC28957a
    /* renamed from: b */
    public void mo115828b() {
        C28967b.m115883a(new a());
    }

    @Override // com.meizu.p350j0.AbstractC28957a
    /* renamed from: a */
    public void mo115826a(InterfaceC28953a interfaceC28953a, boolean z11) throws InterruptedException {
        this.f108981s.mo116008a(interfaceC28953a);
        C29005c.m116085b(this.f108980r, "isRunning " + this.f108940q + " attemptEmit " + z11, new Object[0]);
        if (!z11) {
            try {
                this.f108938o.sleep(1L);
            } catch (InterruptedException e11) {
                C29005c.m116085b(this.f108980r, "Emitter add thread sleep interrupted: " + e11.toString(), new Object[0]);
            }
        }
        if (this.f108940q.compareAndSet(false, true)) {
            m115877d();
        }
    }
}
