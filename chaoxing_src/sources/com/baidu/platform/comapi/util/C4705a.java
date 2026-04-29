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
public class C4705a {

    /* renamed from: a */
    public static final C4705a f13508a = new C4705a();

    /* renamed from: b */
    private final Map<Class<?>, CopyOnWriteArraySet<b>> f13509b = new HashMap();

    /* renamed from: c */
    private final Map<Class<?>, Object> f13510c = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.baidu.platform.comapi.util.a$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ b f13518a;

        /* renamed from: b */
        final /* synthetic */ Object f13519b;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(b bVar, Object obj) {
            this.f13518a = bVar;
            this.f13519b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C4705a.this.m13264a(this.f13518a, this.f13519b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.util.a$b */
    public class b implements c {

        /* renamed from: a */
        private final c f13528a;

        @Override // com.baidu.platform.comapi.util.C4705a.c
        /* renamed from: a */
        public void mo13278a(Object obj) {
            this.f13528a.mo13278a(obj);
        }

        public boolean equals(Object obj) {
            return this.f13528a.equals(obj);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.platform.comapi.util.a$c */
    public interface c {
        /* renamed from: a */
        void mo13278a(Object obj);
    }

    /* renamed from: a */
    public static C4705a m13263a() {
        return f13508a;
    }

    private C4705a() {
    }

    /* renamed from: a */
    public void m13266a(Object obj) {
        CopyOnWriteArraySet<b> copyOnWriteArraySet;
        if (this.f13509b.containsKey(obj.getClass())) {
            synchronized (this) {
                copyOnWriteArraySet = this.f13509b.get(obj.getClass());
            }
            Iterator<b> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                MapTaskManager.postToMainThread(new a(it.next(), obj), 0L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13264a(c cVar, Object obj) {
        cVar.mo13278a(obj);
    }
}
