package com.chaoxing.mobile.resource;

import android.content.Context;
import android.os.Handler;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataLoadThread;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37773j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21268u {

    /* renamed from: a */
    public Handler f78204a = new Handler();

    /* renamed from: b */
    public List<Resource> f78205b = new ArrayList();

    /* renamed from: c */
    public List<Resource> f78206c = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.u$a */
    public class a implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ String f78207a;

        /* renamed from: b */
        public final /* synthetic */ Resource f78208b;

        /* renamed from: c */
        public final /* synthetic */ int f78209c;

        /* renamed from: d */
        public final /* synthetic */ c f78210d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.u$a$a, reason: collision with other inner class name */
        public class RunnableC42134a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$appContext;
            final /* synthetic */ Result val$result;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.resource.u$a$a$a, reason: collision with other inner class name */
            public class C42135a implements C21586v.g0 {
                public C42135a() {
                }

                @Override // com.chaoxing.mobile.resource.C21586v.g0
                /* renamed from: a */
                public boolean mo82767a(Resource newResource, Resource oldResource) {
                    oldResource.setTopsign(a.this.f78209c);
                    return true;
                }
            }

            public RunnableC42134a(final Result val$result, final Context val$appContext) {
                this.val$result = val$result;
                this.val$appContext = val$appContext;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z11;
                NBSRunnableInstrumentation.preRunMethod(this);
                Iterator it = C21268u.this.f78205b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Resource resource = (Resource) it.next();
                    if (C26117w.m106852d(resource.getCataid(), a.this.f78208b.getCataid()) && C26117w.m106852d(resource.getKey(), a.this.f78208b.getKey())) {
                        it.remove();
                        break;
                    }
                }
                if (!C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), a.this.f78207a)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (this.val$result.getStatus() == 1) {
                    C21586v.m85231G(this.val$appContext).m85289q0(a.this.f78208b, new C42135a());
                }
                c cVar = a.this.f78210d;
                if (cVar != null) {
                    if (this.val$result.getStatus() == 1) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    String message = this.val$result.getMessage();
                    a aVar = a.this;
                    cVar.mo82848b(z11, message, aVar.f78207a, aVar.f78208b, aVar.f78209c);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$uid, final Resource val$resource, final int val$topSign, final c val$callback) {
            this.f78207a = val$uid;
            this.f78208b = val$resource;
            this.f78209c = val$topSign;
            this.f78210d = val$callback;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(final Context appContext, boolean loadStatus, int loaderId, final Result result) {
            DataParser.parseResultStatus(appContext, result);
            C37773j.m155402w(appContext).m155406D(this.f78207a, this.f78208b.getCataid(), this.f78208b.getKey(), this.f78209c);
            C21268u.this.f78204a.post(new RunnableC42134a(result, appContext));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.u$b */
    public class b implements C21586v.b0 {

        /* renamed from: a */
        public final /* synthetic */ C21586v.b0 f78213a;

        /* renamed from: b */
        public final /* synthetic */ Resource f78214b;

        public b(final C21586v.b0 val$callback, final Resource val$resource) {
            this.f78213a = val$callback;
            this.f78214b = val$resource;
        }

        @Override // com.chaoxing.mobile.resource.C21586v.b0
        /* renamed from: a */
        public void mo82849a(Result result) {
            Iterator it = C21268u.this.f78206c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource resource = (Resource) it.next();
                if (C26117w.m106852d(resource.getCataid(), this.f78214b.getCataid()) && C26117w.m106852d(resource.getKey(), this.f78214b.getKey())) {
                    it.remove();
                    break;
                }
            }
            C21586v.b0 b0Var = this.f78213a;
            if (b0Var != null) {
                b0Var.mo82849a(result);
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.b0
        public void onStart() {
            C21586v.b0 b0Var = this.f78213a;
            if (b0Var != null) {
                b0Var.onStart();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.u$c */
    public interface c {
        /* renamed from: a */
        void mo82847a(String uid, Resource resource, int topSign);

        /* renamed from: b */
        void mo82848b(boolean status, String message, String uid, Resource resource, int topSign);
    }

    /* renamed from: d */
    public void m84004d(Context context, final Resource resource, Resource folder, final C21586v.b0 callback) {
        for (Resource resource2 : this.f78206c) {
            if (C26117w.m106852d(resource2.getCataid(), resource.getCataid()) && C26117w.m106852d(resource2.getKey(), resource.getKey())) {
                return;
            }
        }
        this.f78206c.add(resource);
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        C21586v.m85231G(context).m85264S(context, arrayList, folder, new b(callback, resource));
    }

    /* renamed from: e */
    public void m84005e(Context context, final String uid, final Resource resource, final int topSign, final c callback) {
        for (Resource resource2 : this.f78205b) {
            if (C26117w.m106852d(resource2.getCataid(), resource.getCataid()) && C26117w.m106852d(resource2.getKey(), resource.getKey())) {
                return;
            }
        }
        this.f78205b.add(resource);
        DataLoadThread dataLoadThread = new DataLoadThread(context, 0, topSign == 0 ? C21883s.m87123k2(uid, resource.getKey(), resource.getCataid(), resource.getCfid()) : C21883s.m87084h8(uid, resource.getKey(), resource.getCataid(), resource.getCfid()));
        dataLoadThread.setOnCompleteListener(new a(uid, resource, topSign, callback));
        if (callback != null) {
            callback.mo82847a(uid, resource, topSign);
        }
        dataLoadThread.loadData();
    }
}
