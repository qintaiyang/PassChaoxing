package com.chaoxing.mobile.resource;

import android.content.Context;
import android.os.Handler;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.LoaderHelper;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import ml.C37769f;
import okhttp3.FormBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21092c0 {

    /* renamed from: g */
    public static C21092c0 f77347g;

    /* renamed from: d */
    public Resource f77351d;

    /* renamed from: f */
    public i f77353f;

    /* renamed from: a */
    public Handler f77348a = new Handler();

    /* renamed from: b */
    public Set<k> f77349b = new HashSet();

    /* renamed from: c */
    public Set<l> f77350c = new HashSet();

    /* renamed from: e */
    public Set<j> f77352e = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.c0$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ boolean val$refresh;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.c0$a$a, reason: collision with other inner class name */
        public class RunnableC42128a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Resource val$rootFolder;

            public RunnableC42128a(final Resource val$rootFolder) {
                this.val$rootFolder = val$rootFolder;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C21092c0.this.f77351d = this.val$rootFolder;
                for (k kVar : C21092c0.this.f77349b) {
                    if (kVar != null) {
                        kVar.mo82575a(a.this.val$refresh);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final Context val$appContext, final boolean val$refresh) {
            this.val$appContext = val$appContext;
            this.val$refresh = val$refresh;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM155351n = C37769f.m155342o(this.val$appContext).m155351n(AccountManager.m97946E().m97969F().getUid());
            Resource resourceM83172l = C21092c0.m83172l();
            C21092c0.m83171i(resourceM83172l, listM155351n);
            C21092c0.this.f77348a.post(new RunnableC42128a(resourceM83172l));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.c0$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ Result val$result;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.c0$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Resource val$firstFolder;

            public a(final Resource val$firstFolder) {
                this.val$firstFolder = val$firstFolder;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Resource resource = this.val$firstFolder;
                if (resource != null) {
                    C21092c0.this.f77351d = resource;
                }
                for (l lVar : C21092c0.this.f77350c) {
                    if (lVar != null) {
                        if (b.this.val$result.getStatus() == 1) {
                            lVar.onSuccess(b.this.val$result.getMessage());
                        }
                    } else if (lVar != null) {
                        lVar.mo82576b(b.this.val$result.getMessage());
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final String val$apiUrl, final Context val$appContext, final Result val$result) {
            this.val$apiUrl = val$apiUrl;
            this.val$appContext = val$appContext;
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Resource resource = null;
            try {
                String strM106677j = C26107m.m106677j(this.val$apiUrl);
                if (C26117w.m106865q(strM106677j)) {
                    Context context = this.val$appContext;
                    DataParser.processError(context, this.val$result, null, context.getString(C25727R.string.exception_data_get_error));
                } else {
                    this.val$result.setRawData(strM106677j);
                    C21092c0.this.m83201z(this.val$appContext, AccountManager.m97946E().m97969F(), this.val$result);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                DataParser.processError(this.val$appContext, this.val$result, e11, null);
            }
            if (this.val$result.getStatus() == 1) {
                List list = (List) this.val$result.getData();
                Resource resourceM83172l = C21092c0.m83172l();
                C21092c0.m83171i(resourceM83172l, list);
                resource = resourceM83172l;
            }
            C21092c0.this.f77348a.post(new a(resource));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.c0$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ Resource val$item;
        final /* synthetic */ m val$listener;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.c0$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                c cVar = c.this;
                m mVar = cVar.val$listener;
                if (mVar != null) {
                    mVar.mo82565a(cVar.val$item, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(final Context val$appContext, final String val$apiUrl, final m val$listener, final Resource val$item) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$listener = val$listener;
            this.val$item = val$item;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            C21092c0.this.f77348a.post(new a(resultLoad));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.c0$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ Resource val$folder;
        final /* synthetic */ FormBody val$formBody;
        final /* synthetic */ m val$listener;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.c0$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                d dVar = d.this;
                m mVar = dVar.val$listener;
                if (mVar != null) {
                    mVar.mo82565a(dVar.val$folder, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(final Context val$appContext, final String val$apiUrl, final FormBody val$formBody, final m val$listener, final Resource val$folder) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$formBody = val$formBody;
            this.val$listener = val$listener;
            this.val$folder = val$folder;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl, this.val$formBody);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            C21092c0.this.f77348a.post(new a(resultLoad));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.c0$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ FormBody val$formBody;
        final /* synthetic */ m val$listener;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.c0$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                m mVar = e.this.val$listener;
                if (mVar != null) {
                    mVar.mo82565a(null, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public e(final Context val$appContext, final String val$apiUrl, final FormBody val$formBody, final m val$listener) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$formBody = val$formBody;
            this.val$listener = val$listener;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl, this.val$formBody);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            C21092c0.this.f77348a.post(new a(resultLoad));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.c0$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ FormBody val$formBody;
        final /* synthetic */ m val$listener;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.c0$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                m mVar = f.this.val$listener;
                if (mVar != null) {
                    mVar.mo82565a(null, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public f(final Context val$appContext, final String val$apiUrl, final FormBody val$formBody, final m val$listener) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$formBody = val$formBody;
            this.val$listener = val$listener;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl, this.val$formBody);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            C21092c0.this.f77348a.post(new a(resultLoad));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.c0$g */
    public class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ FormBody val$formBody;
        final /* synthetic */ Resource val$item;
        final /* synthetic */ m val$listener;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.c0$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                g gVar = g.this;
                m mVar = gVar.val$listener;
                if (mVar != null) {
                    mVar.mo82565a(gVar.val$item, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public g(final Context val$appContext, final String val$apiUrl, final FormBody val$formBody, final m val$listener, final Resource val$item) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$formBody = val$formBody;
            this.val$listener = val$listener;
            this.val$item = val$item;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl, this.val$formBody);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            C21092c0.this.f77348a.post(new a(resultLoad));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.c0$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$apiUrl;
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ FormBody val$formBody;
        final /* synthetic */ Resource val$item;
        final /* synthetic */ m val$listener;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.c0$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                h hVar = h.this;
                m mVar = hVar.val$listener;
                if (mVar != null) {
                    mVar.mo82565a(hVar.val$item, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public h(final Context val$appContext, final String val$apiUrl, final FormBody val$formBody, final m val$listener, final Resource val$item) {
            this.val$appContext = val$appContext;
            this.val$apiUrl = val$apiUrl;
            this.val$formBody = val$formBody;
            this.val$listener = val$listener;
            this.val$item = val$item;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result resultLoad = new LoaderHelper().load(this.val$appContext, this.val$apiUrl, this.val$formBody);
            if (!C26117w.m106865q(resultLoad.getRawData())) {
                DataParser.parseResultStatus(this.val$appContext, resultLoad);
            }
            C21092c0.this.f77348a.post(new a(resultLoad));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.c0$i */
    public interface i {
        /* renamed from: a */
        List<Resource> mo82567a();

        /* renamed from: b */
        Resource mo82568b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.c0$j */
    public interface j {
        /* renamed from: a */
        void mo82569a(Resource folder, List<Resource> movedList);

        /* renamed from: b */
        void mo82570b(Resource item);

        /* renamed from: c */
        void mo82571c();

        /* renamed from: d */
        void mo82572d(Resource folder, Resource item);

        /* renamed from: e */
        void mo82573e(List<Resource> deleteList);

        /* renamed from: f */
        void mo82574f(Resource item);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.c0$k */
    public interface k {
        /* renamed from: a */
        void mo82575a(boolean refreshable);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.c0$l */
    public interface l {
        /* renamed from: b */
        void mo82576b(String message);

        void onStart();

        void onSuccess(String message);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.c0$m */
    public interface m {
        /* renamed from: a */
        void mo82565a(Resource item, Result result);

        /* renamed from: b */
        void mo82566b(Resource item);
    }

    /* renamed from: k */
    public void m83190k() {
        this.f77353f = null;
    }

    /* renamed from: i */
    public static void m83171i(Resource parent, List<Resource> subjectList) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : subjectList) {
            if (resource.getCfid() == C21081a0.m83141a(parent).getCfid()) {
                resource.setParent(parent);
                arrayList.add(resource);
            }
        }
        parent.setSubResource(arrayList);
        subjectList.removeAll(arrayList);
        for (Resource resource2 : arrayList) {
            if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                m83171i(resource2, subjectList);
            }
        }
    }

    /* renamed from: l */
    public static Resource m83172l() {
        Resource resource = new Resource();
        resource.setCataid("100000017");
        resource.setCfid(-2L);
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setCfid(-1L);
        folderInfo.setFolderName(C6759c.m24571b(C8207R.string.note_root));
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        return resource;
    }

    /* renamed from: q */
    public static Resource m83174q(Resource root, String cataId, String key) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(root);
        while (arrayDeque.size() != 0) {
            Resource resource = (Resource) arrayDeque.poll();
            if (C26117w.m106852d(resource.getCataid(), cataId) && C26117w.m106852d(resource.getKey(), key)) {
                return resource;
            }
            if (resource.getSubResource() != null) {
                for (Resource resource2 : resource.getSubResource()) {
                    if (C26117w.m106852d(resource2.getCataid(), cataId) && C26117w.m106852d(resource2.getKey(), key)) {
                        return resource2;
                    }
                    if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                        arrayDeque.add(resource2);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: u */
    public static C21092c0 m83175u() {
        if (f77347g == null) {
            f77347g = new C21092c0();
        }
        return f77347g;
    }

    /* renamed from: A */
    public void m83176A(k listener) {
        this.f77349b.remove(listener);
    }

    /* renamed from: B */
    public void m83177B(l listener) {
        this.f77350c.remove(listener);
    }

    /* renamed from: C */
    public void m83178C(j listener) {
        this.f77352e.remove(listener);
    }

    /* renamed from: D */
    public void m83179D(i moveCallback) {
        this.f77353f = moveCallback;
    }

    /* renamed from: E */
    public void m83180E(k onLoadSubjectListener) {
        this.f77349b.add(onLoadSubjectListener);
    }

    /* renamed from: F */
    public void m83181F(l onLoadSubjectListener) {
        this.f77350c.add(onLoadSubjectListener);
    }

    /* renamed from: G */
    public void m83182G(Context context, final Resource folder, final Resource item, final m listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strM87073gc = C21883s.m87073gc();
        try {
            FormBody formBodyBuild = new FormBody.Builder().add(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid()).add("cfid", C21081a0.m83141a(folder).getCfid() + "").add("id", item.getKey() + "").build();
            if (listener != null) {
                listener.mo82566b(item);
            }
            new Thread(new g(applicationContext, strM87073gc, formBodyBuild, listener, item)).start();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: H */
    public void m83183H(Resource item) {
        for (j jVar : this.f77352e) {
            if (jVar != null) {
                jVar.mo82574f(item);
            }
        }
    }

    /* renamed from: J */
    public void m83185J() {
        for (j jVar : this.f77352e) {
            if (jVar != null) {
                jVar.mo82571c();
            }
        }
    }

    /* renamed from: f */
    public void m83186f(j listener) {
        this.f77352e.add(listener);
    }

    /* renamed from: g */
    public void m83187g(List<Resource> movedList) {
        for (j jVar : this.f77352e) {
            if (jVar != null) {
                jVar.mo82573e(movedList);
            }
        }
    }

    /* renamed from: h */
    public void m83188h(Resource folder, List<Resource> movedList) {
        for (j jVar : this.f77352e) {
            if (jVar != null) {
                jVar.mo82569a(folder, movedList);
            }
        }
    }

    /* renamed from: j */
    public void m83189j(Context context, final Resource folder, final Resource item, final m listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strM86872T = C21883s.m86872T();
        try {
            FormBody formBodyBuild = new FormBody.Builder().add(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid()).add("cfid", C21081a0.m83141a(folder).getCfid() + "").add("id", item.getKey() + "").build();
            if (listener != null) {
                listener.mo82566b(item);
            }
            new Thread(new h(applicationContext, strM86872T, formBodyBuild, listener, item)).start();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: n */
    public void m83192n(Resource item) {
        for (j jVar : this.f77352e) {
            if (jVar != null) {
                jVar.mo82570b(item);
            }
        }
    }

    /* renamed from: r */
    public Resource m83194r(String cataId, String key) {
        if (this.f77351d == null) {
            this.f77351d = m83172l();
        }
        return m83174q(this.f77351d, cataId, key);
    }

    /* renamed from: s */
    public i m83195s() {
        return this.f77353f;
    }

    /* renamed from: t */
    public Resource m83196t() {
        return this.f77351d;
    }

    /* renamed from: v */
    public void m83197v(Context context, final boolean refresh) {
        if (context == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        for (k kVar : this.f77349b) {
            if (kVar != null) {
                kVar.onStart();
            }
        }
        new Thread(new a(context.getApplicationContext(), refresh)).start();
    }

    /* renamed from: w */
    public void m83198w(Context context) {
        if (context == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        for (l lVar : this.f77350c) {
            if (lVar != null) {
                lVar.onStart();
            }
        }
        new Thread(new b(C21883s.m86892U5(AccountManager.m97946E().m97969F().getPuid()), applicationContext, new Result())).start();
    }

    /* renamed from: y */
    public void m83200y(Resource folder, Resource item) {
        for (j jVar : this.f77352e) {
            if (jVar != null) {
                jVar.mo82572d(folder, item);
            }
        }
    }

    /* renamed from: p */
    public static Resource m83173p(Resource item) {
        if (item.getParent() == null) {
            return item;
        }
        return m83173p(item.getParent());
    }

    /* renamed from: I */
    public void m83184I(Context context, List<Resource> subjectList, final m listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strM87043ec = C21883s.m87043ec();
        try {
            int size = subjectList.size();
            String str = "";
            for (int i11 = 0; i11 < size; i11++) {
                Resource resource = subjectList.get(i11);
                if (i11 == size - 1) {
                    str = str + resource.getKey();
                } else {
                    str = str + resource.getKey() + ",";
                }
            }
            FormBody formBodyBuild = new FormBody.Builder().add("ids", str).build();
            if (listener != null) {
                listener.mo82566b(null);
            }
            new Thread(new f(applicationContext, strM87043ec, formBodyBuild, listener)).start();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: m */
    public void m83191m(Context context, final Resource item, final m listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strM87197p1 = C21883s.m87197p1(item.getKey());
        if (listener != null) {
            listener.mo82566b(item);
        }
        new Thread(new c(applicationContext, strM87197p1, listener, item)).start();
    }

    /* renamed from: o */
    public void m83193o(Context context, List<Resource> subjectList, final m listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strM87212q1 = C21883s.m87212q1();
        try {
            int size = subjectList.size();
            String str = "";
            for (int i11 = 0; i11 < size; i11++) {
                Resource resource = subjectList.get(i11);
                if (i11 == size - 1) {
                    str = str + resource.getKey();
                } else {
                    str = str + resource.getKey() + ",";
                }
            }
            FormBody formBodyBuild = new FormBody.Builder().add("ids", str).build();
            if (listener != null) {
                listener.mo82566b(null);
            }
            new Thread(new e(applicationContext, strM87212q1, formBodyBuild, listener)).start();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: x */
    public void m83199x(Context context, final Resource folder, List<Resource> subjectList, final m listener) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strM87101ia = C21883s.m87101ia();
        try {
            int size = subjectList.size();
            String str = "";
            for (int i11 = 0; i11 < size; i11++) {
                Resource resource = subjectList.get(i11);
                if (i11 == size - 1) {
                    str = str + resource.getKey();
                } else {
                    str = str + resource.getKey() + ",";
                }
            }
            FormBody formBodyBuild = new FormBody.Builder().add("cfid", C21081a0.m83141a(folder).getCfid() + "").add("ids", str).add(NoticeSettingsActivity.f70939V0, AccountManager.m97946E().m97969F().getPuid()).build();
            if (listener != null) {
                listener.mo82566b(folder);
            }
            new Thread(new d(applicationContext, strM87101ia, formBodyBuild, listener, folder)).start();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: z */
    public final void m83201z(Context context, Account user, Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            if (jSONObject.optInt("result") == 1) {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("channelList");
                if (jSONArrayOptJSONArray != null) {
                    for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                        Resource resourceM83997d = C21267t.m83997d(jSONArrayOptJSONArray.optJSONObject(i11));
                        resourceM83997d.setOwner(user.getUid());
                        arrayList.add(resourceM83997d);
                    }
                }
                if (context != null) {
                    C37769f c37769f = new C37769f(context);
                    c37769f.m155353q(user.getUid(), arrayList);
                    List<Resource> listM155351n = c37769f.m155351n(user.getUid());
                    arrayList.clear();
                    arrayList.addAll(listM155351n);
                }
                result.setStatus(1);
                result.setMessage(jSONObject.optString("msg"));
                result.setData(arrayList);
                return;
            }
            result.setStatus(0);
            result.setMessage(jSONObject.optString("errorMsg"));
        } catch (Exception e11) {
            e11.printStackTrace();
            result.setStatus(0);
            result.setMessage(C26119y.m106895L(context, e11));
        }
    }
}
