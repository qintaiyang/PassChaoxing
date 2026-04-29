package com.baidu.platform.comapi.util;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5231a {

    /* renamed from: a */
    public static final C5231a f15235a = new C5231a();

    /* renamed from: b */
    private final Map<Class<?>, CopyOnWriteArraySet<b>> f15236b = new HashMap();

    /* renamed from: c */
    private final Map<Class<?>, Object> f15237c = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.util.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ b f15245a;

        /* renamed from: b */
        final /* synthetic */ Object f15246b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(b bVar, Object obj) {
            this.f15245a = bVar;
            this.f15246b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C5231a.this.m16545a(this.f15245a, this.f15246b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.util.a$b */
    public class b implements c {

        /* renamed from: a */
        private final c f15255a;

        @Override // com.baidu.platform.comapi.util.C5231a.c
        /* renamed from: a */
        public void mo16559a(Object obj) {
            this.f15255a.mo16559a(obj);
        }

        public boolean equals(Object obj) {
            return this.f15255a.equals(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.util.a$c */
    public interface c {
        /* renamed from: a */
        void mo16559a(Object obj);
    }

    /* renamed from: a */
    public static C5231a m16544a() {
        return f15235a;
    }

    private C5231a() {
    }

    /* renamed from: a */
    public void m16547a(Object obj) {
        CopyOnWriteArraySet<b> copyOnWriteArraySet;
        if (this.f15236b.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.f15236b.get(obj.getClass());
            }
            Iterator<b> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                MapTaskManager.postToMainThread(new a(it.next(), obj), 0L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m16545a(c cVar, Object obj) {
        cVar.mo16559a(obj);
    }
}
