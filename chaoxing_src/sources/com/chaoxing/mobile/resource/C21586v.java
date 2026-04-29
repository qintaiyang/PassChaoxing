package com.chaoxing.mobile.resource;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.MainThread;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.DataLoadThread;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ml.C37772i;
import ml.C37773j;
import ml.C37778o;
import okhttp3.FormBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p693js.C35196j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21586v {

    /* renamed from: n */
    public static Account f79608n = null;

    /* renamed from: p */
    public static final String f79610p = "sp_rm_selfsubject";

    /* renamed from: q */
    public static final String f79611q = "_rm_status";

    /* renamed from: s */
    public static C21586v f79613s;

    /* renamed from: c */
    public boolean f79617c;

    /* renamed from: d */
    public Account f79618d;

    /* renamed from: e */
    public boolean f79619e;

    /* renamed from: f */
    public Account f79620f;

    /* renamed from: g */
    public boolean f79621g;

    /* renamed from: h */
    public boolean f79622h;

    /* renamed from: o */
    public static Resource f79609o = m85250x();

    /* renamed from: r */
    public static Handler f79612r = new Handler(Looper.getMainLooper());

    /* renamed from: t */
    public static boolean f79614t = false;

    /* renamed from: a */
    public Set<y> f79615a = new HashSet();

    /* renamed from: b */
    public Set<z> f79616b = new HashSet();

    /* renamed from: i */
    public String f79623i = "resource_timestamp";

    /* renamed from: j */
    public String f79624j = "timestamp_";

    /* renamed from: k */
    public String f79625k = "control_list";

    /* renamed from: l */
    public String f79626l = C21097f.f77402m;

    /* renamed from: m */
    public String f79627m = "load_status";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$a$a, reason: collision with other inner class name */
        public class RunnableC42138a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Resource val$rootFolder;

            public RunnableC42138a(final Resource val$rootFolder) {
                this.val$rootFolder = val$rootFolder;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Resource unused = C21586v.f79609o = this.val$rootFolder;
                C21586v.this.m85266U();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final Context val$appContext) {
            this.val$appContext = val$appContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM155417q = C37773j.m155402w(this.val$appContext).m155417q(C21586v.f79608n.getUid());
            if (listM155417q.isEmpty()) {
                C21586v.this.m85292v(this.val$appContext);
            }
            Resource resourceM85250x = C21586v.m85250x();
            C21586v.m85248r(resourceM85250x, listM155417q);
            C21586v.f79612r.post(new RunnableC42138a(resourceM85250x));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$a0 */
    public interface a0 {
        /* renamed from: a */
        void mo82845a(boolean status, String message);

        /* renamed from: b */
        void mo82846b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$b */
    public class b implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ String f79628a;

        /* renamed from: b */
        public final /* synthetic */ String f79629b;

        /* renamed from: c */
        public final /* synthetic */ String f79630c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$result.getStatus() == 1) {
                    WebViewerUtil.m93623c().m93629h(1);
                    for (y yVar : C21586v.this.f79615a) {
                        if (yVar != null) {
                            yVar.mo65715c();
                        }
                    }
                } else {
                    for (y yVar2 : C21586v.this.f79615a) {
                        if (yVar2 != null) {
                            yVar2.mo65714b();
                        }
                    }
                }
                C21586v.this.f79621g = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final String val$uid, final String val$unitId, final String val$lastTimestamp) {
            this.f79628a = val$uid;
            this.f79629b = val$unitId;
            this.f79630c = val$lastTimestamp;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(Context appContext, boolean loadStatus, int loaderId, final Result result) {
            if (loadStatus) {
                C21586v.this.m85268W(this.f79628a, this.f79629b, result);
                C21586v.this.m85255J(appContext, this.f79628a, this.f79630c, result);
            }
            C21586v.f79612r.post(new a(result));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$b0 */
    public interface b0 {
        /* renamed from: a */
        void mo82849a(Result result);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$c */
    public class c implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ t f79632a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                boolean z11 = false;
                C21586v.this.f79622h = false;
                t tVar = c.this.f79632a;
                if (tVar != null) {
                    if (this.val$result.getStatus() == 1) {
                        z11 = true;
                    }
                    tVar.m85305a(z11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(final t val$callbacks) {
            this.f79632a = val$callbacks;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(Context appContext, boolean loadStatus, int loaderId, final Result result) throws InterruptedException {
            if (loadStatus) {
                C21586v.this.m85269X(result);
                C21586v.this.m85256K(appContext, result);
            }
            C21586v.f79612r.post(new a(result));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$c0 */
    public interface c0 {
        /* renamed from: a */
        void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message);

        /* renamed from: b */
        void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ e0 val$callback;
        final /* synthetic */ String val$cataId;
        final /* synthetic */ String val$key;
        final /* synthetic */ Account val$userInfo;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Resource val$finalResourceFolder;
            final /* synthetic */ Resource val$resource;

            public a(final Resource val$resource, final Resource val$finalResourceFolder) {
                this.val$resource = val$resource;
                this.val$finalResourceFolder = val$finalResourceFolder;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                d dVar = d.this;
                e0 e0Var = dVar.val$callback;
                if (e0Var != null) {
                    e0Var.m85296a(dVar.val$cataId, dVar.val$key, this.val$resource, this.val$finalResourceFolder);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(final Context val$appContext, final Account val$userInfo, final String val$cataId, final String val$key, final e0 val$callback) {
            this.val$appContext = val$appContext;
            this.val$userInfo = val$userInfo;
            this.val$cataId = val$cataId;
            this.val$key = val$key;
            this.val$callback = val$callback;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Resource resourceM155420t = C37773j.m155402w(this.val$appContext).m155420t(this.val$userInfo.getUid(), this.val$cataId, this.val$key);
            Resource resource = null;
            if (resourceM155420t != null) {
                if (resourceM155420t.getCfid() != -1) {
                    Iterator<Resource> it = C37773j.m155402w(this.val$appContext).m155422v(this.val$userInfo.getUid(), "100000017").iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Resource next = it.next();
                        if (ResourceClassBridge.m82692k(next).getCfid() == resourceM155420t.getCfid()) {
                            resource = next;
                            break;
                        }
                    }
                }
                if (resource == null) {
                    resource = new Resource();
                    resource.setCataid("100000017");
                    resource.setCfid(-1L);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("cfid", -1);
                        jSONObject.put("folderName", C6759c.m24571b(C8207R.string.note_root));
                        resource.setContent(jSONObject.toString());
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
            C21586v.f79612r.post(new a(resourceM155420t, resource));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$d0 */
    public interface d0 {
        /* renamed from: a */
        void mo84274a(Context appContext, boolean status, String message);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ f0 val$callback;
        final /* synthetic */ String val$cataId;
        final /* synthetic */ String val$key;
        final /* synthetic */ Account val$userInfo;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Resource val$resource;

            public a(final Resource val$resource) {
                this.val$resource = val$resource;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z11;
                NBSRunnableInstrumentation.preRunMethod(this);
                e eVar = e.this;
                f0 f0Var = eVar.val$callback;
                if (f0Var != null) {
                    String str = eVar.val$cataId;
                    String str2 = eVar.val$key;
                    if (this.val$resource != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    f0Var.mo51406a(str, str2, z11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public e(final Context val$appContext, final Account val$userInfo, final String val$cataId, final String val$key, final f0 val$callback) {
            this.val$appContext = val$appContext;
            this.val$userInfo = val$userInfo;
            this.val$cataId = val$cataId;
            this.val$key = val$key;
            this.val$callback = val$callback;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C21586v.f79612r.post(new a(C37773j.m155402w(this.val$appContext).m155420t(this.val$userInfo.getUid(), this.val$cataId, this.val$key)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$e0 */
    public interface e0 {
        /* renamed from: a */
        void m85296a(String cataId, String key, Resource resource, Resource resourceFolder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ d0 val$callback;
        final /* synthetic */ String val$failedMessage;
        final /* synthetic */ long val$folderId;
        final /* synthetic */ Resource val$resource;
        final /* synthetic */ String val$successMessage;
        final /* synthetic */ Account val$userInfo;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                NBSRunnableInstrumentation.preRunMethod(this);
                f fVar = f.this;
                d0 d0Var = fVar.val$callback;
                if (d0Var != null) {
                    Context context = fVar.val$appContext;
                    String string = fVar.val$successMessage;
                    if (string == null) {
                        string = context.getResources().getString(C8207R.string.subscribe_to_my_collection);
                    }
                    d0Var.mo84274a(context, true, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$f$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$statue;

            public b(final boolean val$statue) {
                this.val$statue = val$statue;
            }

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                String string;
                NBSRunnableInstrumentation.preRunMethod(this);
                f fVar = f.this;
                if (fVar.val$callback != null) {
                    if (this.val$statue) {
                        string = fVar.val$successMessage;
                        if (string == null) {
                            string = fVar.val$appContext.getResources().getString(C8207R.string.subscribe_to_my_collection);
                        }
                    } else {
                        string = fVar.val$failedMessage;
                        if (string == null) {
                            string = "收藏失败";
                        }
                    }
                    f fVar2 = f.this;
                    fVar2.val$callback.mo84274a(fVar2.val$appContext, this.val$statue, string);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public f(final Context val$appContext, final Account val$userInfo, final Resource val$resource, final d0 val$callback, final String val$successMessage, final long val$folderId, final String val$failedMessage) {
            this.val$appContext = val$appContext;
            this.val$userInfo = val$userInfo;
            this.val$resource = val$resource;
            this.val$callback = val$callback;
            this.val$successMessage = val$successMessage;
            this.val$folderId = val$folderId;
            this.val$failedMessage = val$failedMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C37773j.m155402w(this.val$appContext).m155416p(this.val$userInfo.getUid(), this.val$resource.getCataid(), this.val$resource.getKey())) {
                if (this.val$callback != null) {
                    C21586v.f79612r.post(new a());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            long cfid = this.val$resource.getCfid();
            String owner = this.val$resource.getOwner();
            String unitId = this.val$resource.getUnitId();
            int order = this.val$resource.getOrder();
            this.val$resource.setCfid(this.val$folderId);
            this.val$resource.setOwner(this.val$userInfo.getUid());
            this.val$resource.setUnitId(this.val$userInfo.getFid());
            this.val$resource.setOrder(C37773j.m155402w(this.val$appContext).m155423x());
            boolean zM155407g = C37773j.m155402w(this.val$appContext).m155407g(this.val$resource);
            this.val$resource.setCfid(cfid);
            this.val$resource.setOwner(owner);
            this.val$resource.setUnitId(unitId);
            this.val$resource.setOrder(order);
            if (this.val$callback != null) {
                C21586v.f79612r.post(new b(zM155407g));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$f0 */
    public interface f0 {
        /* renamed from: a */
        void mo51406a(String cataId, String key, boolean status);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$g */
    public class g implements DialogC21578r.h {

        /* renamed from: a */
        public final /* synthetic */ Context f79634a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79635b;

        /* renamed from: c */
        public final /* synthetic */ c0 f79636c;

        public g(final Context val$context, final Resource val$resource, final c0 val$callback) {
            this.f79634a = val$context;
            this.f79635b = val$resource;
            this.f79636c = val$callback;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
        /* renamed from: a */
        public void mo44002a(long folderId, Resource folder) throws Resources.NotFoundException {
            C21586v.this.m85279h0(this.f79634a, this.f79635b, folderId, this.f79636c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$g0 */
    public interface g0 {
        /* renamed from: a */
        boolean mo82767a(Resource newResource, Resource oldResource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ c0 val$callback;
        final /* synthetic */ Context val$context;
        final /* synthetic */ long val$folderId;
        final /* synthetic */ Resource val$resource;
        final /* synthetic */ String val$successMessage;
        final /* synthetic */ String val$uid;
        final /* synthetic */ String val$unitId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resourceList;

            public a(final List val$resourceList) {
                this.val$resourceList = val$resourceList;
            }

            @Override // java.lang.Runnable
            public void run() {
                h hVar;
                c0 c0Var;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(h.this.val$context) && (c0Var = (hVar = h.this).val$callback) != null) {
                    c0Var.mo51414b(hVar.val$appContext, this.val$resourceList, true, hVar.val$successMessage);
                    h hVar2 = h.this;
                    hVar2.val$callback.mo51413a(hVar2.val$appContext, this.val$resourceList, true, hVar2.val$successMessage);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$h$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ C37773j val$resourceDao;
            final /* synthetic */ List val$resourceList;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.resource.v$h$b$a */
            public class a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @NBSInstrumented
                /* renamed from: com.chaoxing.mobile.resource.v$h$b$a$a, reason: collision with other inner class name */
                public class RunnableC42139a implements Runnable {
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                    final /* synthetic */ int val$finalStatus;

                    public RunnableC42139a(final int val$finalStatus) {
                        this.val$finalStatus = val$finalStatus;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        b bVar;
                        h hVar;
                        c0 c0Var;
                        b bVar2;
                        h hVar2;
                        c0 c0Var2;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (this.val$finalStatus == 1) {
                            if (!C26119y.m106919e0(h.this.val$context) && (c0Var2 = (hVar2 = h.this).val$callback) != null) {
                                c0Var2.mo51413a(hVar2.val$appContext, bVar2.val$resourceList, true, hVar2.val$successMessage);
                            }
                        } else if (!C26119y.m106919e0(h.this.val$context) && (c0Var = (hVar = h.this).val$callback) != null) {
                            c0Var.mo51413a(hVar.val$appContext, bVar.val$resourceList, false, "操作失败");
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }

                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Handler handler;
                    RunnableC42139a runnableC42139a;
                    int iOptInt;
                    JSONObject jSONObject;
                    JSONObject jSONObjectOptJSONObject;
                    Resource resourceM83146f;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    int iOptInt2 = -1;
                    try {
                        try {
                            String strM87193oc = C21883s.m87193oc();
                            try {
                                iOptInt = new JSONObject(h.this.val$resource.getContent()).optInt("_source_");
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                iOptInt = 0;
                            }
                            String strM106679l = C26107m.m106679l(strM87193oc, new FormBody.Builder().add("uid", h.this.val$uid).add("cataid", h.this.val$resource.getCataid()).add("key", h.this.val$resource.getKey()).add("cfid", h.this.val$folderId + "").add("content", h.this.val$resource.getContent()).add("source", iOptInt + "").add("version", C26108n.f100229c).build());
                            if (!C26117w.m106865q(strM106679l) && (iOptInt2 = (jSONObject = new JSONObject(strM106679l)).optInt("result")) == 1 && (jSONObjectOptJSONObject = jSONObject.optJSONObject("msg")) != null && (resourceM83146f = C21081a0.m83146f(jSONObjectOptJSONObject.toString())) != null) {
                                resourceM83146f.setOwner(h.this.val$uid);
                                resourceM83146f.setUnitId(h.this.val$unitId);
                                b.this.val$resourceDao.m155412l(resourceM83146f.getOwner(), resourceM83146f.getCataid(), resourceM83146f.getKey());
                                b.this.val$resourceDao.m155407g(resourceM83146f);
                            }
                            handler = C21586v.f79612r;
                            runnableC42139a = new RunnableC42139a(iOptInt2);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            handler = C21586v.f79612r;
                            runnableC42139a = new RunnableC42139a(iOptInt2);
                        }
                        handler.post(runnableC42139a);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th2) {
                        C21586v.f79612r.post(new RunnableC42139a(iOptInt2));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            }

            public b(final List val$resourceList, final C37773j val$resourceDao) {
                this.val$resourceList = val$resourceList;
                this.val$resourceDao = val$resourceDao;
            }

            @Override // java.lang.Runnable
            public void run() {
                h hVar;
                c0 c0Var;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(h.this.val$context) && (c0Var = (hVar = h.this).val$callback) != null) {
                    c0Var.mo51414b(hVar.val$appContext, this.val$resourceList, true, hVar.val$successMessage);
                }
                h hVar2 = h.this;
                C21586v.this.m85267V(hVar2.val$appContext);
                new Thread(new a()).start();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public h(final Resource val$resource, final Context val$appContext, final Context val$context, final c0 val$callback, final String val$successMessage, final String val$uid, final long val$folderId, final String val$unitId) {
            this.val$resource = val$resource;
            this.val$appContext = val$appContext;
            this.val$context = val$context;
            this.val$callback = val$callback;
            this.val$successMessage = val$successMessage;
            this.val$uid = val$uid;
            this.val$folderId = val$folderId;
            this.val$unitId = val$unitId;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.val$resource);
            C37773j c37773jM155402w = C37773j.m155402w(this.val$appContext);
            if (c37773jM155402w.m155420t(this.val$resource.getOwner(), this.val$resource.getCataid(), this.val$resource.getKey()) != null) {
                C21586v.f79612r.post(new a(arrayList));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            c37773jM155402w.m155412l(this.val$uid, this.val$resource.getCataid(), this.val$resource.getKey());
            String owner = this.val$resource.getOwner();
            long cfid = this.val$resource.getCfid();
            this.val$resource.setOwner(this.val$uid);
            this.val$resource.setCfid(this.val$folderId);
            this.val$resource.setOrder(c37773jM155402w.m155423x());
            this.val$resource.set_flag(1);
            c37773jM155402w.m155407g(this.val$resource);
            this.val$resource.setOwner(owner);
            this.val$resource.setCfid(cfid);
            this.val$resource.set_flag(0);
            C21586v.f79612r.post(new b(arrayList, c37773jM155402w));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ c0 val$callback;
        final /* synthetic */ Context val$context;
        final /* synthetic */ List val$resourceList;
        final /* synthetic */ String val$uid;
        final /* synthetic */ String val$unitId;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$i$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$delResourceList;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.resource.v$i$a$a, reason: collision with other inner class name */
            public class RunnableC42140a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @NBSInstrumented
                /* renamed from: com.chaoxing.mobile.resource.v$i$a$a$a, reason: collision with other inner class name */
                public class RunnableC42141a implements Runnable {
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                    final /* synthetic */ int val$finalStatus;

                    public RunnableC42141a(final int val$finalStatus) {
                        this.val$finalStatus = val$finalStatus;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        i iVar;
                        c0 c0Var;
                        i iVar2;
                        c0 c0Var2;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (this.val$finalStatus == 1) {
                            if (!C26119y.m106919e0(i.this.val$context) && (c0Var2 = (iVar2 = i.this).val$callback) != null) {
                                c0Var2.mo51413a(iVar2.val$appContext, iVar2.val$resourceList, true, "操作成功");
                            }
                        } else if (!C26119y.m106919e0(i.this.val$context) && (c0Var = (iVar = i.this).val$callback) != null) {
                            c0Var.mo51413a(iVar.val$appContext, iVar.val$resourceList, false, "操作失败");
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }

                public RunnableC42140a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Handler handler;
                    RunnableC42141a runnableC42141a;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    int iOptInt = -1;
                    try {
                        try {
                            String strM86728Ic = C21883s.m86728Ic();
                            JSONArray jSONArray = new JSONArray();
                            for (Resource resource : a.this.val$delResourceList) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("cataid", resource.getCataid());
                                jSONObject.put("key", resource.getKey());
                                jSONArray.put(jSONObject);
                            }
                            String strM106679l = C26107m.m106679l(strM86728Ic, new FormBody.Builder().add("uid", i.this.val$uid).add("version", C26108n.f100229c).add("data", jSONArray.toString()).build());
                            if (!C26117w.m106865q(strM106679l)) {
                                iOptInt = new JSONObject(strM106679l).optInt("result");
                            }
                            handler = C21586v.f79612r;
                            runnableC42141a = new RunnableC42141a(iOptInt);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            handler = C21586v.f79612r;
                            runnableC42141a = new RunnableC42141a(-1);
                        }
                        handler.post(runnableC42141a);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th2) {
                        C21586v.f79612r.post(new RunnableC42141a(-1));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            }

            public a(final List val$delResourceList) {
                this.val$delResourceList = val$delResourceList;
            }

            @Override // java.lang.Runnable
            public void run() {
                i iVar;
                c0 c0Var;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(i.this.val$context) && (c0Var = (iVar = i.this).val$callback) != null) {
                    c0Var.mo51414b(iVar.val$appContext, iVar.val$resourceList, true, null);
                    if (this.val$delResourceList.isEmpty()) {
                        i iVar2 = i.this;
                        iVar2.val$callback.mo51413a(iVar2.val$appContext, iVar2.val$resourceList, true, "操作成功");
                    }
                }
                i iVar3 = i.this;
                C21586v.this.m85267V(iVar3.val$appContext);
                if (this.val$delResourceList.isEmpty()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } else {
                    new Thread(new RunnableC42140a()).start();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }

        public i(final Context val$appContext, final String val$uid, final List val$resourceList, final String val$unitId, final Context val$context, final c0 val$callback) {
            this.val$appContext = val$appContext;
            this.val$uid = val$uid;
            this.val$resourceList = val$resourceList;
            this.val$unitId = val$unitId;
            this.val$context = val$context;
            this.val$callback = val$callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            C37773j c37773jM155402w = C37773j.m155402w(this.val$appContext);
            List<Resource> listM155417q = c37773jM155402w.m155417q(this.val$uid);
            ArrayDeque arrayDeque = new ArrayDeque();
            for (Resource resource : this.val$resourceList) {
                Iterator<Resource> it = listM155417q.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Resource next = it.next();
                        if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                            resource.setOwner(this.val$uid);
                            resource.setUnitId(this.val$unitId);
                            arrayList.add(resource);
                            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                                arrayDeque.add(resource);
                            }
                            it.remove();
                        }
                    }
                }
            }
            while (arrayDeque.size() != 0) {
                FolderInfo folderInfo = (FolderInfo) ((Resource) arrayDeque.poll()).getContents();
                Iterator<Resource> it2 = listM155417q.iterator();
                while (it2.hasNext()) {
                    Resource next2 = it2.next();
                    if (next2.getCfid() == folderInfo.getCfid()) {
                        next2.setOwner(this.val$uid);
                        next2.setUnitId(this.val$unitId);
                        arrayList.add(next2);
                        if (C26117w.m106852d(next2.getCataid(), "100000017")) {
                            arrayDeque.add(next2);
                        }
                        it2.remove();
                    }
                }
            }
            c37773jM155402w.m155413m(arrayList);
            C21586v.f79612r.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$j */
    public class j implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ Account f79638a;

        /* renamed from: b */
        public final /* synthetic */ String f79639b;

        /* renamed from: c */
        public final /* synthetic */ a0 f79640c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$j$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$appContext;
            final /* synthetic */ boolean val$loadStatus;
            final /* synthetic */ Result val$result;

            public a(final Result val$result, final boolean val$loadStatus, final Context val$appContext) {
                this.val$result = val$result;
                this.val$loadStatus = val$loadStatus;
                this.val$appContext = val$appContext;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (C26117w.m106852d(j.this.f79638a.getUid(), C21586v.this.f79618d.getUid())) {
                    if (this.val$result.getStatus() == 1) {
                        boolean unused = C21586v.f79614t = true;
                        WebViewerUtil.m93623c().m93629h(1);
                        a0 a0Var = j.this.f79640c;
                        if (a0Var != null) {
                            a0Var.mo82845a(true, this.val$result.getMessage());
                        }
                    } else {
                        a0 a0Var2 = j.this.f79640c;
                        if (a0Var2 != null) {
                            a0Var2.mo82845a(false, this.val$result.getMessage());
                        }
                    }
                    C21586v.this.f79617c = false;
                    if (this.val$loadStatus && !C21586v.this.m85257L(this.val$result)) {
                        C21586v.m85231G(this.val$appContext).m85259N(this.val$appContext);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public j(final Account val$user, final String val$lastTimestamp, final a0 val$callbacks) {
            this.f79638a = val$user;
            this.f79639b = val$lastTimestamp;
            this.f79640c = val$callbacks;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(final Context appContext, boolean loadStatus, int loaderId, final Result result) {
            if (loadStatus) {
                C21586v.this.m85268W(this.f79638a.getUid(), this.f79638a.getFid(), result);
                C21586v.this.m85255J(appContext, this.f79638a.getUid(), this.f79639b, result);
            }
            C21586v.f79612r.post(new a(result, loadStatus, appContext));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$k */
    public class k implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ t f79642a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$k$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                boolean z11 = false;
                C21586v.this.f79619e = false;
                t tVar = k.this.f79642a;
                if (tVar != null) {
                    if (this.val$result.getStatus() == 1) {
                        z11 = true;
                    }
                    tVar.m85305a(z11);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public k(final t val$callbacks) {
            this.f79642a = val$callbacks;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(Context appContext, boolean loadStatus, int loaderId, final Result result) throws InterruptedException {
            if (loadStatus) {
                C21586v.this.m85269X(result);
                C21586v.this.m85256K(appContext, result);
            }
            C21586v.f79612r.post(new a(result));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$l */
    public class l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ v val$callbacks;
        final /* synthetic */ List val$resourceList;
        final /* synthetic */ Account val$user;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$delResourceList;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.resource.v$l$a$a, reason: collision with other inner class name */
            public class RunnableC42142a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
                @NBSInstrumented
                /* renamed from: com.chaoxing.mobile.resource.v$l$a$a$a, reason: collision with other inner class name */
                public class RunnableC42143a implements Runnable {
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                    final /* synthetic */ int val$finalStatus;

                    public RunnableC42143a(final int val$finalStatus) {
                        this.val$finalStatus = val$finalStatus;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        l lVar = l.this;
                        v vVar = lVar.val$callbacks;
                        if (vVar != null) {
                            if (this.val$finalStatus == 1) {
                                vVar.m85307b(true, "操作成功", lVar.val$user.getUid(), l.this.val$resourceList);
                            } else {
                                vVar.m85307b(false, "操作失败", lVar.val$user.getUid(), l.this.val$resourceList);
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }

                public RunnableC42142a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Handler handler;
                    RunnableC42143a runnableC42143a;
                    NBSRunnableInstrumentation.preRunMethod(this);
                    int iOptInt = -1;
                    try {
                        try {
                            String strM86728Ic = C21883s.m86728Ic();
                            JSONArray jSONArray = new JSONArray();
                            for (Resource resource : a.this.val$delResourceList) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("cataid", resource.getCataid());
                                jSONObject.put("key", resource.getKey());
                                jSONArray.put(jSONObject);
                            }
                            String strM106679l = C26107m.m106679l(strM86728Ic, new FormBody.Builder().add("uid", l.this.val$user.getUid()).add("version", C26108n.f100229c).add("data", jSONArray.toString()).build());
                            if (!C26117w.m106865q(strM106679l)) {
                                iOptInt = new JSONObject(strM106679l).optInt("result");
                            }
                            if (iOptInt == 1) {
                                for (Resource resource2 : l.this.val$resourceList) {
                                    if (C26117w.m106852d(resource2.getCataid(), "100000001") && C26117w.m106852d(ResourceClassBridge.m82686e(resource2.getContent()), l.this.val$user.getPuid())) {
                                        C21586v.m85228B(l.this.val$appContext, resource2);
                                    }
                                }
                            }
                            handler = C21586v.f79612r;
                            runnableC42143a = new RunnableC42143a(iOptInt);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            handler = C21586v.f79612r;
                            runnableC42143a = new RunnableC42143a(iOptInt);
                        }
                        handler.post(runnableC42143a);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } catch (Throwable th2) {
                        C21586v.f79612r.post(new RunnableC42143a(iOptInt));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            }

            public a(final List val$delResourceList) {
                this.val$delResourceList = val$delResourceList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C21586v.m85227A(C21586v.f79609o, l.this.val$resourceList);
                C21586v.this.m85266U();
                l lVar = l.this;
                v vVar = lVar.val$callbacks;
                if (vVar != null) {
                    vVar.m85308c(true, null, lVar.val$user.getUid(), l.this.val$resourceList);
                }
                if (this.val$delResourceList.isEmpty()) {
                    l lVar2 = l.this;
                    v vVar2 = lVar2.val$callbacks;
                    if (vVar2 != null) {
                        vVar2.m85307b(true, "操作成功", lVar2.val$user.getUid(), l.this.val$resourceList);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                new Thread(new RunnableC42142a()).start();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public l(final Context val$appContext, final Account val$user, final List val$resourceList, final v val$callbacks) {
            this.val$appContext = val$appContext;
            this.val$user = val$user;
            this.val$resourceList = val$resourceList;
            this.val$callbacks = val$callbacks;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            C37773j c37773jM155402w = C37773j.m155402w(this.val$appContext);
            List<Resource> listM155417q = c37773jM155402w.m155417q(this.val$user.getUid());
            ArrayDeque arrayDeque = new ArrayDeque();
            for (Resource resource : this.val$resourceList) {
                Iterator<Resource> it = listM155417q.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Resource next = it.next();
                        if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                            resource.setOwner(this.val$user.getUid());
                            resource.setUnitId(this.val$user.getFid());
                            arrayList.add(resource);
                            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                                arrayDeque.add(resource);
                            }
                            it.remove();
                        }
                    }
                }
            }
            while (arrayDeque.size() != 0) {
                FolderInfo folderInfo = (FolderInfo) ((Resource) arrayDeque.poll()).getContents();
                Iterator<Resource> it2 = listM155417q.iterator();
                while (it2.hasNext()) {
                    Resource next2 = it2.next();
                    if (next2.getCfid() == folderInfo.getCfid()) {
                        next2.setOwner(this.val$user.getUid());
                        next2.setUnitId(this.val$user.getFid());
                        arrayList.add(next2);
                        if (C26117w.m106852d(next2.getCataid(), "100000017")) {
                            arrayDeque.add(next2);
                        }
                        it2.remove();
                    }
                }
            }
            c37773jM155402w.m155413m(arrayList);
            C21586v.f79612r.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$m */
    public class m implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ List f79644a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79645b;

        /* renamed from: c */
        public final /* synthetic */ b0 f79646c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$applicationContext;
            final /* synthetic */ Result val$result;

            public a(final Result val$result, final Context val$applicationContext) {
                this.val$result = val$result;
                this.val$applicationContext = val$applicationContext;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                b0 b0Var = m.this.f79646c;
                if (b0Var != null) {
                    b0Var.mo82849a(this.val$result);
                }
                C21586v.m85231G(this.val$applicationContext).m85259N(this.val$applicationContext);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public m(final List val$moveList, final Resource val$folder, final b0 val$callback) {
            this.f79644a = val$moveList;
            this.f79645b = val$folder;
            this.f79646c = val$callback;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(final Context applicationContext, boolean loadStatus, int loaderId, final Result result) {
            if (loadStatus) {
                DataParser.parseResultStatus(applicationContext, result);
            }
            if (result.getStatus() == 1) {
                result.setMessage("操作成功");
                int iM155423x = C37773j.m155402w(applicationContext).m155423x() - this.f79644a.size();
                int i11 = 0;
                while (i11 < this.f79644a.size()) {
                    Resource resource = (Resource) this.f79644a.get(i11);
                    resource.setCfid(((FolderInfo) this.f79645b.getContents()).getCfid());
                    if (C26117w.m106852d(resource.getCataid(), "100000017") && ((FolderInfo) this.f79645b.getContents()).getCfid() != -1) {
                        C21586v.this.m85287p0(applicationContext, resource, ((FolderInfo) this.f79645b.getContents()).getShareType());
                    }
                    resource.setOrder(iM155423x);
                    C37773j.m155402w(applicationContext).m155403A(resource);
                    i11++;
                    iM155423x++;
                }
            } else {
                result.setMessage("操作失败");
            }
            C21586v.f79612r.post(new a(result, applicationContext));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$n */
    public class n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ Context val$context;
        final /* synthetic */ long val$folderId;
        final /* synthetic */ x val$listener;
        final /* synthetic */ Account val$user;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$n$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resourceList;

            public a(final List val$resourceList) {
                this.val$resourceList = val$resourceList;
            }

            @Override // java.lang.Runnable
            public void run() {
                n nVar;
                x xVar;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(n.this.val$context) && (xVar = (nVar = n.this).val$listener) != null) {
                    xVar.mo84373b(nVar.val$folderId, this.val$resourceList, nVar.val$user);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public n(final Context val$appContext, final Account val$user, final long val$folderId, final x val$listener, final Context val$context) {
            this.val$appContext = val$appContext;
            this.val$user = val$user;
            this.val$folderId = val$folderId;
            this.val$listener = val$listener;
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM155421u = C37773j.m155402w(this.val$appContext).m155421u(this.val$user.getUid(), this.val$folderId);
            if (this.val$folderId == -1) {
                int i11 = 0;
                while (true) {
                    if (i11 >= listM155421u.size()) {
                        break;
                    }
                    if (C26117w.m106852d(listM155421u.get(i11).getCataid(), "0")) {
                        if (i11 != 0) {
                            listM155421u.add(0, listM155421u.remove(i11));
                        }
                    } else {
                        i11++;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Resource> it = listM155421u.iterator();
            while (it.hasNext()) {
                Resource next = it.next();
                if (next.getTopsign() == 1) {
                    arrayList.add(next);
                    it.remove();
                }
            }
            listM155421u.addAll(0, arrayList);
            if (this.val$listener != null) {
                C21586v.f79612r.post(new a(listM155421u));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$o */
    public class o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ Context val$context;
        final /* synthetic */ w val$listener;
        final /* synthetic */ Account val$user;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$o$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resourceList;

            public a(final List val$resourceList) {
                this.val$resourceList = val$resourceList;
            }

            @Override // java.lang.Runnable
            public void run() {
                o oVar;
                w wVar;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(o.this.val$context) && (wVar = (oVar = o.this).val$listener) != null) {
                    wVar.mo65712b(oVar.val$appContext, this.val$resourceList, oVar.val$user);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public o(final Context val$appContext, final Account val$user, final w val$listener, final Context val$context) {
            this.val$appContext = val$appContext;
            this.val$user = val$user;
            this.val$listener = val$listener;
            this.val$context = val$context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM155417q = C37773j.m155402w(this.val$appContext).m155417q(this.val$user.getUid());
            if (this.val$listener != null) {
                C21586v.f79612r.post(new a(listM155417q));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$p */
    public class p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ u val$callbacks;
        final /* synthetic */ Context val$context;
        final /* synthetic */ Account val$user;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$p$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resourceList;

            public a(final List val$resourceList) {
                this.val$resourceList = val$resourceList;
            }

            @Override // java.lang.Runnable
            public void run() {
                p pVar;
                u uVar;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(p.this.val$context) && (uVar = (pVar = p.this).val$callbacks) != null) {
                    uVar.mo85015b(pVar.val$appContext, this.val$resourceList, pVar.val$user);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public p(final Context val$appContext, final Account val$user, final Context val$context, final u val$callbacks) {
            this.val$appContext = val$appContext;
            this.val$user = val$user;
            this.val$context = val$context;
            this.val$callbacks = val$callbacks;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C21586v.f79612r.post(new a(C37773j.m155402w(this.val$appContext).m155418r(this.val$user.getUid())));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.v$q */
    public class q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ u val$callbacks;
        final /* synthetic */ String val$cataId;
        final /* synthetic */ Context val$context;
        final /* synthetic */ Account val$user;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.v$q$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resourceList;

            public a(final List val$resourceList) {
                this.val$resourceList = val$resourceList;
            }

            @Override // java.lang.Runnable
            public void run() {
                q qVar;
                u uVar;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(q.this.val$context) && (uVar = (qVar = q.this).val$callbacks) != null) {
                    uVar.mo85015b(qVar.val$appContext, this.val$resourceList, qVar.val$user);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public q(final Context val$appContext, final Account val$user, final String val$cataId, final Context val$context, final u val$callbacks) {
            this.val$appContext = val$appContext;
            this.val$user = val$user;
            this.val$cataId = val$cataId;
            this.val$context = val$context;
            this.val$callbacks = val$callbacks;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C21586v.f79612r.post(new a(C37773j.m155402w(this.val$appContext).m155422v(this.val$user.getUid(), this.val$cataId)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$r */
    public static class r {

        /* renamed from: a */
        public String f79648a;

        /* renamed from: b */
        public List<Resource> f79649b;

        /* renamed from: a */
        public List<Resource> m85297a() {
            return this.f79649b;
        }

        /* renamed from: b */
        public String m85298b() {
            return this.f79648a;
        }

        /* renamed from: c */
        public void m85299c(List<Resource> resourceList) {
            this.f79649b = resourceList;
        }

        /* renamed from: d */
        public void m85300d(String timeStamp) {
            this.f79648a = timeStamp;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$s */
    public static class s {

        /* renamed from: a */
        public String f79650a;

        /* renamed from: b */
        public List<ResControl> f79651b;

        /* renamed from: a */
        public List<ResControl> m85301a() {
            return this.f79651b;
        }

        /* renamed from: b */
        public String m85302b() {
            return this.f79650a;
        }

        /* renamed from: c */
        public void m85303c(List<ResControl> controlList) {
            this.f79651b = controlList;
        }

        /* renamed from: d */
        public void m85304d(String mcode) {
            this.f79650a = mcode;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$t */
    public interface t {
        /* renamed from: a */
        void m85305a(boolean changed);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$u */
    public interface u {
        /* renamed from: a */
        void mo85014a();

        /* renamed from: b */
        void mo85015b(Context context, List<Resource> resourceList, Account user);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$v */
    public interface v {
        /* renamed from: a */
        void m85306a(List<Resource> deleteResourceList);

        /* renamed from: b */
        void m85307b(boolean status, String message, String uid, List<Resource> deleteResourceList);

        /* renamed from: c */
        void m85308c(boolean status, String message, String uid, List<Resource> deleteResourceList);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$w */
    public interface w {
        /* renamed from: a */
        void mo65711a();

        /* renamed from: b */
        void mo65712b(Context context, List<Resource> resourceList, Account user);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$x */
    public interface x {
        /* renamed from: a */
        void mo84372a();

        /* renamed from: b */
        void mo84373b(long folderId, List<Resource> resourceList, Account user);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$y */
    public interface y {
        /* renamed from: a */
        void mo65713a();

        /* renamed from: b */
        void mo65714b();

        /* renamed from: c */
        void mo65715c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.v$z */
    public interface z {
        /* renamed from: a */
        void mo82323a();

        /* renamed from: b */
        void mo82324b();
    }

    /* renamed from: C */
    public static Resource m85229C(Resource folder, String cataId, String key) {
        if (folder == null) {
            return null;
        }
        if (C26117w.m106852d(folder.getCataid(), cataId) && C26117w.m106852d(folder.getKey(), key)) {
            return folder;
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folder);
        while (arrayDeque.size() != 0) {
            List<Resource> subResource = ((Resource) arrayDeque.poll()).getSubResource();
            if (subResource != null) {
                for (Resource resource : subResource) {
                    if (resource != null) {
                        if (C26117w.m106852d(resource.getCataid(), cataId) && C26117w.m106852d(resource.getKey(), key)) {
                            return resource;
                        }
                        if (C26117w.m106852d(resource.getCataid(), "100000017") && resource.getSubResource() != null) {
                            arrayDeque.add(resource);
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: E */
    public String m85252E(Context context) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(this.f79625k, 0).getString(this.f79626l, null);
    }

    /* renamed from: I */
    public final String m85254I(Context context, String uid) {
        if (context == null) {
            return null;
        }
        return context.getSharedPreferences(this.f79623i, 0).getString(this.f79624j + uid, null);
    }

    /* renamed from: Y */
    public void m85270Y(Context context) {
        m85284m0(context, null, false);
    }

    /* renamed from: l0 */
    public void m85283l0(Context context, a0 callbacks) {
        m85284m0(context, callbacks, true);
    }

    /* renamed from: v */
    public void m85292v(Context context) {
        if (context != null) {
            context.getSharedPreferences(this.f79623i, 0).edit().clear().commit();
        }
        f79614t = false;
    }

    /* renamed from: w */
    public boolean m85293w(Context context) {
        if (context == null) {
            return false;
        }
        return context.getSharedPreferences(this.f79625k, 0).getBoolean(this.f79627m, false);
    }

    /* renamed from: A */
    public static void m85227A(Resource folder, List<Resource> resourceList) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(resourceList);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folder);
        while (arrayDeque.size() != 0 && !arrayList.isEmpty()) {
            List<Resource> subResource = ((Resource) arrayDeque.poll()).getSubResource();
            if (subResource != null) {
                Iterator<Resource> it = subResource.iterator();
                while (it.hasNext() && !arrayList.isEmpty()) {
                    Resource next = it.next();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Resource resource = (Resource) it2.next();
                        if (C26117w.m106852d(next.getCataid(), resource.getCataid()) && C26117w.m106852d(next.getKey(), resource.getKey())) {
                            it.remove();
                            it2.remove();
                        }
                    }
                    if (C26117w.m106852d(next.getCataid(), "100000017")) {
                        arrayDeque.add(next);
                    }
                }
            }
        }
    }

    @Deprecated
    /* renamed from: F */
    public static C21586v m85230F() {
        if (f79613s == null) {
            synchronized (C21586v.class) {
                try {
                    if (f79613s == null) {
                        f79613s = new C21586v();
                    }
                } finally {
                }
            }
        }
        return f79613s;
    }

    /* renamed from: s */
    public static int m85249s(Resource folder) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folder);
        int i11 = 0;
        while (arrayDeque.size() != 0) {
            List<Resource> subResource = ((Resource) arrayDeque.poll()).getSubResource();
            if (subResource != null) {
                for (Resource resource : subResource) {
                    if (resource != null) {
                        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                            arrayDeque.add(resource);
                        } else {
                            i11++;
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* renamed from: x */
    public static Resource m85250x() {
        Resource resource = new Resource();
        resource.setCfid(-1L);
        resource.setCataid("100000017");
        resource.setKey("");
        FolderInfo folderInfo = new FolderInfo();
        folderInfo.setFolderName(C6759c.m24571b(C8207R.string.note_root));
        folderInfo.setCfid(-1L);
        resource.setContent(C41243d.m166798a().m107913D(folderInfo));
        resource.setSubResource(new ArrayList());
        return resource;
    }

    /* renamed from: D */
    public Resource m85251D(String cataId, String key) {
        return m85229C(f79609o, cataId, key);
    }

    /* renamed from: H */
    public Resource m85253H() {
        return f79609o;
    }

    /* renamed from: M */
    public boolean m85258M() {
        return f79614t;
    }

    /* renamed from: N */
    public void m85259N(final Context context) {
        if (context == null) {
            return;
        }
        m85265T();
        new Thread(new a(context.getApplicationContext())).start();
    }

    /* renamed from: O */
    public void m85260O(final Context context, final long folderId, final x listener) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (listener != null) {
            listener.mo84372a();
        }
        new Thread(new n(applicationContext, accountM97969F, folderId, listener, context)).start();
    }

    /* renamed from: P */
    public void m85261P(final Context context, final w listener) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (listener != null) {
            listener.mo65711a();
        }
        new Thread(new o(applicationContext, accountM97969F, listener, context)).start();
    }

    /* renamed from: S */
    public void m85264S(Context context, List<Resource> resourceList, final Resource folder, final b0 callback) {
        ArrayList<Resource> arrayList = new ArrayList();
        arrayList.addAll(resourceList);
        try {
            JSONArray jSONArray = new JSONArray();
            for (Resource resource : arrayList) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("cataid", resource.getCataid());
                jSONObject.put("key", resource.getKey());
                jSONArray.put(jSONObject);
            }
            HashMap map = new HashMap();
            map.put("uid", AccountManager.m97946E().m97969F().getUid());
            map.put("cfid", ((FolderInfo) folder.getContents()).getCfid() + "");
            map.put("data", jSONArray.toString());
            if (callback != null) {
                callback.onStart();
            }
            DataLoadThread dataLoadThread = new DataLoadThread(context, 0, C21883s.m86751K5(), map);
            dataLoadThread.setOnCompleteListener(new m(arrayList, folder, callback));
            dataLoadThread.loadData();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: T */
    public void m85265T() {
        for (z zVar : this.f79616b) {
            if (zVar != null) {
                zVar.mo82323a();
            }
        }
    }

    /* renamed from: U */
    public void m85266U() {
        for (z zVar : this.f79616b) {
            if (zVar != null) {
                zVar.mo82324b();
            }
        }
    }

    /* renamed from: V */
    public void m85267V(Context context) {
        if (context == null) {
            return;
        }
        m85231G(context).m85259N(context);
        MyAndFriendsSubDataFragment.m84657yc(context);
        WebViewerUtil.m93623c().m93629h(1);
    }

    /* renamed from: X */
    public final void m85269X(Result result) {
        try {
            JSONObject jSONObject = new JSONObject(result.getRawData());
            if (jSONObject.optInt("result") == 1) {
                ArrayList arrayList = new ArrayList();
                String strOptString = jSONObject.optString(C21097f.f77402m);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cataChannelList");
                for (int i11 = 0; jSONArrayOptJSONArray != null && i11 < jSONArrayOptJSONArray.length(); i11++) {
                    try {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                        ResControl resControl = new ResControl();
                        resControl.setAccountKey(jSONObjectOptJSONObject.optString(C37778o.f139430l));
                        resControl.setAvailable(jSONObjectOptJSONObject.optInt("available"));
                        resControl.setCataName(jSONObjectOptJSONObject.optString("cataName"));
                        resControl.setCataid(jSONObjectOptJSONObject.optString("cataid"));
                        resControl.setLoginId(jSONObjectOptJSONObject.optInt("loginId"));
                        resControl.setLoginUrl(jSONObjectOptJSONObject.optString("loginUrl"));
                        resControl.setNeedLogin(jSONObjectOptJSONObject.optInt("needLogin"));
                        resControl.setOtherConfig(jSONObjectOptJSONObject.optString("otherConfig"));
                        resControl.setUsable(jSONObjectOptJSONObject.optString("usable"));
                        arrayList.add(resControl);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
                result.setStatus(1);
                s sVar = new s();
                sVar.m85304d(strOptString);
                sVar.m85303c(arrayList);
                result.setData(sVar);
            }
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: Z */
    public void m85271Z(Context context, final t callbacks) {
        if (this.f79622h) {
            return;
        }
        this.f79622h = true;
        DataLoadThread dataLoadThread = new DataLoadThread(context.getApplicationContext(), 0, C21883s.m87031e0(""));
        dataLoadThread.setOnCompleteListener(new c(callbacks));
        dataLoadThread.loadData();
    }

    @MainThread
    /* renamed from: b0 */
    public void m85273b0(z listener) {
        this.f79616b.remove(listener);
    }

    /* renamed from: c0 */
    public void m85274c0(y listener) {
        this.f79615a.remove(listener);
    }

    /* renamed from: d0 */
    public void m85275d0(Context context, boolean status) {
        if (context != null) {
            context.getSharedPreferences(this.f79625k, 0).edit().putBoolean(this.f79627m, status).commit();
        }
    }

    /* renamed from: e0 */
    public void m85276e0(Context context, String mcode) {
        if (context != null) {
            context.getSharedPreferences(this.f79625k, 0).edit().putString(this.f79626l, mcode).commit();
        }
    }

    /* renamed from: f0 */
    public final void m85277f0(Context context, String uid, String timestamp) {
        if (context != null) {
            context.getSharedPreferences(this.f79623i, 0).edit().putString(this.f79624j + uid, timestamp).commit();
        }
    }

    /* renamed from: g0 */
    public void m85278g0(y listener) {
        this.f79615a.add(listener);
    }

    /* renamed from: i0 */
    public void m85280i0(final Context context, final Resource resource, final c0 callback) {
        C21080a c21080a = new C21080a(context);
        c21080a.m83132d(new g(context, resource, callback));
        c21080a.m83140l();
    }

    /* renamed from: k0 */
    public void m85282k0(Context context, final t callbacks) {
        Account account = this.f79620f;
        if (account == null || !C26117w.m106852d(account.getUid(), f79608n.getUid())) {
            this.f79619e = false;
        }
        if (this.f79619e) {
            return;
        }
        this.f79619e = true;
        this.f79620f = f79608n;
        DataLoadThread dataLoadThread = new DataLoadThread(context.getApplicationContext(), 0, C21883s.m87031e0(m85252E(context)));
        dataLoadThread.setOnCompleteListener(new k(callbacks));
        dataLoadThread.loadData();
    }

    /* renamed from: m0 */
    public final void m85284m0(Context context, final a0 callbacks, final boolean syncMemoryCache) {
        Account account = this.f79618d;
        if (account == null || !C26117w.m106852d(account.getUid(), f79608n.getUid())) {
            this.f79617c = false;
        }
        if (this.f79617c) {
            return;
        }
        this.f79617c = true;
        this.f79618d = f79608n;
        if (context == null) {
            this.f79617c = false;
            return;
        }
        m85282k0(context, null);
        Account account2 = f79608n;
        String strM85254I = m85254I(context, account2.getUid());
        if (callbacks != null) {
            callbacks.mo82846b();
        }
        DataLoadThread dataLoadThread = new DataLoadThread(context.getApplicationContext(), 0, C21883s.m87046f0(strM85254I));
        dataLoadThread.setOnCompleteListener(new j(account2, strM85254I, callbacks));
        dataLoadThread.loadData();
    }

    /* renamed from: n0 */
    public void m85285n0(Context context, Resource resource, c0 callback) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m85286o0(context, arrayList, callback);
    }

    @MainThread
    /* renamed from: q */
    public void m85288q(z listener) {
        this.f79616b.add(listener);
    }

    /* renamed from: y */
    public void m85294y(Context context, Resource resource, final v callbacks) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m85295z(context, arrayList, callbacks);
    }

    /* renamed from: B */
    public static void m85228B(Context context, Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000001") && resource.getKey() != null) {
            String key = resource.getKey();
            int iIndexOf = resource.getKey().indexOf("_");
            if (iIndexOf != -1) {
                key = resource.getKey().substring(iIndexOf + 1);
            }
            File file = new File(C12046d.m46429d(context).getDirectory(), key);
            File file2 = new File(C12046d.m46428c(context).getDirectory(), key + ".zip");
            if (file.exists()) {
                C22784o.m91409i(file);
            }
            if (file2.exists()) {
                file2.delete();
            }
        }
    }

    /* renamed from: G */
    public static C21586v m85231G(Context context) {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (f79608n == null || !C26117w.m106852d(accountM97969F.getUid(), f79608n.getUid())) {
            f79608n = accountM97969F;
            if (f79609o == null) {
                f79609o = m85250x();
            }
            f79609o.setSubResource(new ArrayList());
            f79609o.setParent(null);
            f79614t = false;
        }
        if (f79613s == null) {
            synchronized (C21586v.class) {
                try {
                    if (f79613s == null) {
                        f79613s = new C21586v();
                    }
                } finally {
                }
            }
        }
        return f79613s;
    }

    /* renamed from: r */
    public static void m85248r(Resource rootFolder, List<Resource> resourceList) {
        FolderInfo folderInfo = (FolderInfo) rootFolder.getContents();
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            if (resource.getCfid() == folderInfo.getCfid()) {
                resource.setParent(rootFolder);
                arrayList.add(resource);
            }
        }
        resourceList.removeAll(arrayList);
        rootFolder.setSubResource(arrayList);
        for (Resource resource2 : arrayList) {
            if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                m85248r(resource2, resourceList);
            }
        }
    }

    /* renamed from: J */
    public final void m85255J(Context context, String uid, String lastTimestamp, Result result) {
        if (result.getStatus() == 1) {
            C37773j c37773jM155402w = C37773j.m155402w(context);
            r rVar = (r) result.getData();
            String strM85298b = rVar.m85298b();
            List<Resource> listM85297a = rVar.m85297a();
            if (C26117w.m106865q(lastTimestamp)) {
                c37773jM155402w.m155424y(uid, listM85297a);
            } else {
                c37773jM155402w.m155414n(uid, listM85297a);
            }
            m85277f0(context, uid, strM85298b);
        }
    }

    /* renamed from: K */
    public final void m85256K(Context context, Result result) throws InterruptedException {
        if (result.getStatus() == 1) {
            C37772i.m155397i(context).m155400j(((s) result.getData()).m85301a());
            m85275d0(context, true);
        }
    }

    /* renamed from: L */
    public final boolean m85257L(Result result) {
        if (result.getStatus() != 1) {
            return true;
        }
        return ((r) result.getData()).m85297a().isEmpty();
    }

    /* renamed from: Q */
    public void m85262Q(final Context context, final String cataId, final u callbacks) {
        Context applicationContext = context.getApplicationContext();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (callbacks != null) {
            callbacks.mo85014a();
        }
        new Thread(new q(applicationContext, accountM97969F, cataId, context, callbacks)).start();
    }

    /* renamed from: R */
    public void m85263R(final Context context, final u callbacks) {
        Context applicationContext = context.getApplicationContext();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (callbacks != null) {
            callbacks.mo85014a();
        }
        new Thread(new p(applicationContext, accountM97969F, context, callbacks)).start();
    }

    /* renamed from: W */
    public final void m85268W(String uid, String unitId, Result result) {
        String rawData = result.getRawData();
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONObject jSONObject = new JSONObject(rawData);
                if (jSONObject.optInt("result") == 1) {
                    String strOptString = jSONObject.optString("timeStamp");
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                                Resource resource = new Resource();
                                resource.setOwner(uid);
                                resource.setUnitId(unitId);
                                resource.setCataid(jSONObjectOptJSONObject.optString("cataid"));
                                resource.setKey(jSONObjectOptJSONObject.optString("key"));
                                resource.setCfid(jSONObjectOptJSONObject.optLong("cfid"));
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("content");
                                if (jSONObjectOptJSONObject2 != null) {
                                    resource.setContent(jSONObjectOptJSONObject2.toString());
                                }
                                resource.setOrder(jSONObjectOptJSONObject.optInt(C35196j.f132968h));
                                resource.setTopsign(jSONObjectOptJSONObject.optInt("topsign"));
                                resource.setStatus(jSONObjectOptJSONObject.optInt("status"));
                                resource.setCataName(jSONObjectOptJSONObject.optString("cataName"));
                                resource.setId(jSONObjectOptJSONObject.optString("id"));
                                resource.setPraiseCnt(jSONObjectOptJSONObject.optInt("praiseCnt"));
                                resource.setSubscriberCnt(jSONObjectOptJSONObject.optInt("subscriberCnt"));
                                if (!C26117w.m106865q(resource.getCataid()) && !C26117w.m106865q(resource.getKey()) && !C26117w.m106865q(resource.getContent())) {
                                    arrayList.add(resource);
                                }
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                    r rVar = new r();
                    rVar.m85300d(strOptString);
                    rVar.m85299c(arrayList);
                    result.setStatus(1);
                    result.setData(rVar);
                }
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: a0 */
    public void m85272a0(Context context) {
        if (AccountManager.m97946E().m98012c0() || this.f79621g) {
            return;
        }
        this.f79621g = true;
        if (context == null) {
            this.f79621g = false;
            return;
        }
        m85271Z(context, null);
        Account accountM97969F = AccountManager.m97946E().m97969F();
        String uid = accountM97969F.getUid();
        String fid = accountM97969F.getFid();
        String strM85254I = m85254I(context, uid);
        for (y yVar : this.f79615a) {
            if (yVar != null) {
                yVar.mo65713a();
            }
        }
        DataLoadThread dataLoadThread = new DataLoadThread(context, 0, C21883s.m87046f0(strM85254I));
        dataLoadThread.setOnCompleteListener(new b(uid, fid, strM85254I));
        dataLoadThread.loadData();
    }

    /* renamed from: h0 */
    public void m85279h0(final Context context, final Resource resource, final long folderId, final c0 callback) throws Resources.NotFoundException {
        Context applicationContext = context.getApplicationContext();
        String uid = AccountManager.m97946E().m97969F().getUid();
        String fid = AccountManager.m97946E().m97969F().getFid();
        String string = applicationContext.getResources().getString(C8207R.string.subscribe_to_my_collection);
        if (callback != null) {
            callback.onStart();
        }
        new Thread(new h(resource, applicationContext, context, callback, string, uid, folderId, fid)).start();
    }

    /* renamed from: j0 */
    public void m85281j0(Context context, final Resource resource, final long folderId, final d0 callback, final String successMessage, final String failedMessage) {
        Context applicationContext = context.getApplicationContext();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (callback != null) {
            callback.onStart();
        }
        new Thread(new f(applicationContext, accountM97969F, resource, callback, successMessage, folderId, failedMessage)).start();
    }

    /* renamed from: o0 */
    public void m85286o0(final Context context, final List<Resource> resourceList, final c0 callback) {
        Context applicationContext = context.getApplicationContext();
        String uid = AccountManager.m97946E().m97969F().getUid();
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (callback != null) {
            callback.onStart();
        }
        new Thread(new i(applicationContext, uid, resourceList, fid, context, callback)).start();
    }

    /* renamed from: p0 */
    public void m85287p0(Context context, Resource folder, int sharedType) {
        Resource resource;
        Resource resourceM85251D;
        if (C26117w.m106852d(folder.getCataid(), "100000017") && (resource = f79609o) != null && resource.getSubResource() != null && ((FolderInfo) folder.getContents()).getShareType() != sharedType && (resourceM85251D = m85251D(folder.getCataid(), folder.getKey())) != null) {
            Gson gsonM166798a = C41243d.m166798a();
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(resourceM85251D);
            while (arrayDeque.size() != 0) {
                Resource resource2 = (Resource) arrayDeque.poll();
                ((FolderInfo) resource2.getContents()).setShareType(sharedType);
                resource2.setContent(gsonM166798a.m107913D((FolderInfo) resource2.getContents()));
                C37773j.m155402w(context).m155425z(resource2);
                if (resource2.getSubResource() != null) {
                    for (Resource resource3 : resource2.getSubResource()) {
                        if (C26117w.m106852d(resource3.getCataid(), "100000017")) {
                            arrayDeque.add(resource3);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: q0 */
    public void m85289q0(Resource newResource, g0 callback) {
        Resource resourceM85251D = m85251D(newResource.getCataid(), newResource.getKey());
        if (resourceM85251D != null && callback.mo82767a(newResource, resourceM85251D)) {
            m85266U();
        }
    }

    /* renamed from: t */
    public void m85290t(Context context, final String cataId, final String key, final f0 callback) {
        new Thread(new e(context.getApplicationContext(), AccountManager.m97946E().m97969F(), cataId, key, callback)).start();
    }

    /* renamed from: u */
    public void m85291u(Context context, final String cataId, final String key, final e0 callback) {
        new Thread(new d(context.getApplicationContext(), AccountManager.m97946E().m97969F(), cataId, key, callback)).start();
    }

    /* renamed from: z */
    public void m85295z(Context context, final List<Resource> resourceList, final v callbacks) {
        Context applicationContext = context.getApplicationContext();
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (callbacks != null) {
            callbacks.m85306a(resourceList);
        }
        new Thread(new l(applicationContext, accountM97969F, resourceList, callbacks)).start();
    }
}
