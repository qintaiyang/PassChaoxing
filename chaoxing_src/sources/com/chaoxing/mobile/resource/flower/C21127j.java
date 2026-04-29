package com.chaoxing.mobile.resource.flower;

import android.app.Activity;
import android.os.Handler;
import androidx.lifecycle.LifecycleOwner;
import androidx.loader.app.LoaderManager;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.flower.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21127j {

    /* renamed from: a */
    public Activity f77627a;

    /* renamed from: b */
    public LoaderManager f77628b;

    /* renamed from: c */
    public Handler f77629c = new Handler();

    /* renamed from: d */
    public List<UserFlower> f77630d = new ArrayList();

    /* renamed from: e */
    public b f77631e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.j$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ LifecycleOwner val$owner;
        final /* synthetic */ List val$puidList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.flower.j$a$a, reason: collision with other inner class name */
        public class RunnableC42129a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$idList;

            public RunnableC42129a(final List val$idList) {
                this.val$idList = val$idList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                a aVar = a.this;
                C21127j.this.m83499f(aVar.val$owner, this.val$idList);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final List val$puidList, final LifecycleOwner val$owner) {
            this.val$puidList = val$puidList;
            this.val$owner = val$owner;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (String str : this.val$puidList) {
                if (str != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(C21127j.this.f77630d);
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (C26117w.m106852d(str, ((UserFlower) it.next()).getPuid())) {
                                break;
                            }
                        } else {
                            Iterator it2 = arrayList.iterator();
                            boolean z11 = false;
                            while (it2.hasNext()) {
                                if (C26117w.m106852d((String) it2.next(), str)) {
                                    z11 = true;
                                }
                            }
                            if (!z11) {
                                arrayList.add(str);
                            }
                        }
                    }
                }
            }
            C21127j.this.f77629c.post(new RunnableC42129a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.flower.j$b */
    public interface b {
        /* renamed from: a */
        void mo26400a();
    }

    /* renamed from: e */
    public List<UserFlower> m83498e() {
        return this.f77630d;
    }

    /* renamed from: f */
    public final void m83499f(LifecycleOwner owner, List<String> puidList) {
        b bVar;
        if ((puidList == null || puidList.isEmpty()) && (bVar = this.f77631e) != null) {
            bVar.mo26400a();
        }
    }

    /* renamed from: g */
    public void m83500g(LifecycleOwner owner, final List<String> puidList) {
        new Thread(new a(puidList, owner)).start();
    }

    /* renamed from: h */
    public void m83501h(b loadListener) {
        this.f77631e = loadListener;
    }

    public C21127j(Activity activity, LoaderManager loaderManager) {
        this.f77627a = activity;
        this.f77628b = loaderManager;
    }

    /* renamed from: d */
    public UserFlower m83497d(String puId) {
        if (C26117w.m106865q(puId)) {
            return null;
        }
        for (UserFlower userFlower : this.f77630d) {
            if (C26117w.m106852d(puId, userFlower.getPuid())) {
                return userFlower;
            }
        }
        return null;
    }
}
