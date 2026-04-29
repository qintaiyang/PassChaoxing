package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10412t;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.DataLoadThread;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26108n;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import ml.C37768e;
import ml.C37773j;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21593y {

    /* renamed from: a */
    public static Handler f79685a = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$a */
    public class a implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79686a;

        /* renamed from: b */
        public final /* synthetic */ n f79687b;

        /* renamed from: c */
        public final /* synthetic */ String f79688c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.y$a$a, reason: collision with other inner class name */
        public class RunnableC42144a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$applicationContext;
            final /* synthetic */ Result val$result;

            public RunnableC42144a(final Result val$result, final Context val$applicationContext) {
                this.val$result = val$result;
                this.val$applicationContext = val$applicationContext;
            }

            @Override // java.lang.Runnable
            public void run() {
                Resource resourceM85251D;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$result.getStatus() == 1 && (resourceM85251D = C21586v.m85231G(this.val$applicationContext).m85251D(a.this.f79686a.getCataid(), a.this.f79686a.getKey())) != null) {
                    if (resourceM85251D.getSubResource() == null) {
                        resourceM85251D.setSubResource(new ArrayList());
                    }
                    Resource resource = (Resource) this.val$result.getData();
                    resource.setParent(resourceM85251D);
                    Iterator<Resource> it = resourceM85251D.getSubResource().iterator();
                    while (it.hasNext()) {
                        Resource next = it.next();
                        if (C26117w.m106852d(next.getCataid(), resource.getCataid()) && C26117w.m106852d(next.getKey(), resource.getKey())) {
                            it.remove();
                        }
                    }
                    resourceM85251D.getSubResource().add(0, resource);
                    C21586v.m85231G(this.val$applicationContext).m85266U();
                    WebViewerUtil.m93623c().m93629h(1);
                }
                a aVar = a.this;
                n nVar = aVar.f79687b;
                if (nVar != null) {
                    nVar.mo85397a(aVar.f79688c, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final Resource val$folder, final n val$callback, final String val$raw) {
            this.f79686a = val$folder;
            this.f79687b = val$callback;
            this.f79688c = val$raw;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(final Context applicationContext, boolean loadStatus, int loaderId, final Result result) {
            if (loadStatus) {
                DataParser.parseMsgObject(applicationContext, result, Resource.class);
            }
            if (result.getStatus() == 1) {
                Resource resource = (Resource) result.getData();
                resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                resource.setUnitId(AccountManager.m97946E().m97969F().getFid());
                resource.setOrder(C37773j.m155402w(applicationContext).m155423x());
                C37773j.m155402w(applicationContext).m155407g(resource);
            }
            C21593y.f79685a.post(new RunnableC42144a(result, applicationContext));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.y$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$applicationContext;
        final /* synthetic */ m val$callback;
        final /* synthetic */ Result val$failedResult;
        final /* synthetic */ Resource val$folder;
        final /* synthetic */ Resource val$resource;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.y$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Resource val$newResource;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.resource.y$b$a$a, reason: collision with other inner class name */
            public class C42145a implements DataLoadThread.OnCompleteListener {
                public C42145a() {
                }

                @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
                public void onCompleteInBackground(final Context applicationContext, boolean loadStatus, int loaderId, Result result) {
                    if (loadStatus) {
                        DataParser.parseMsgObject(applicationContext, result, Resource.class);
                    }
                    if (result.getStatus() == 1) {
                        Resource resource = (Resource) result.getData();
                        if (C37773j.m155402w(applicationContext).m155416p(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey())) {
                            resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                            resource.setUnitId(AccountManager.m97946E().m97969F().getFid());
                            resource.setOrder(C37773j.m155402w(applicationContext).m155423x());
                            C37773j.m155402w(applicationContext).m155407g(resource);
                        }
                    }
                }
            }

            public a(final Resource val$newResource) {
                this.val$newResource = val$newResource;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    this.val$newResource.set_flag(0);
                    Resource resourceM85251D = C21586v.m85231G(b.this.val$applicationContext).m85251D(b.this.val$folder.getCataid(), b.this.val$folder.getKey());
                    if (resourceM85251D != null) {
                        if (resourceM85251D.getSubResource() == null) {
                            resourceM85251D.setSubResource(new ArrayList());
                        }
                        Iterator<Resource> it = resourceM85251D.getSubResource().iterator();
                        while (it.hasNext()) {
                            Resource next = it.next();
                            if (C26117w.m106852d(next.getCataid(), this.val$newResource.getCataid()) && C26117w.m106852d(next.getKey(), this.val$newResource.getKey())) {
                                it.remove();
                            }
                        }
                        resourceM85251D.getSubResource().add(0, this.val$newResource);
                        this.val$newResource.setParent(resourceM85251D);
                        C21586v.m85231G(b.this.val$applicationContext).m85266U();
                    }
                    if (b.this.val$callback != null) {
                        Result result = new Result();
                        result.setData(this.val$newResource);
                        result.setStatus(1);
                        result.setMessage(b.this.val$applicationContext.getResources().getString(C8207R.string.subscribe_to_my_collection));
                        b.this.val$callback.mo44122a(result);
                    }
                    int iOptInt = !C26117w.m106865q(b.this.val$resource.getContent()) ? new JSONObject(b.this.val$resource.getContent()).optInt("_source_") : 0;
                    HashMap map = new HashMap();
                    map.put("uid", AccountManager.m97946E().m97969F().getUid());
                    map.put("cataid", b.this.val$resource.getCataid());
                    map.put("key", b.this.val$resource.getKey());
                    map.put("cfid", ((FolderInfo) b.this.val$folder.getContents()).getCfid() + "");
                    map.put("content", b.this.val$resource.getContent());
                    map.put("source", iOptInt + "");
                    map.put("version", C26108n.f100229c);
                    DataLoadThread dataLoadThread = new DataLoadThread(b.this.val$applicationContext, 0, C21883s.m87193oc(), map);
                    dataLoadThread.setOnCompleteListener(new C42145a());
                    dataLoadThread.loadData();
                } catch (Exception e11) {
                    e11.printStackTrace();
                    b bVar = b.this;
                    bVar.val$failedResult.setMessage(C26119y.m106895L(bVar.val$applicationContext, e11));
                    b bVar2 = b.this;
                    m mVar = bVar2.val$callback;
                    if (mVar != null) {
                        mVar.mo44122a(bVar2.val$failedResult);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final Resource val$resource, final Resource val$folder, final Context val$applicationContext, final m val$callback, final Result val$failedResult) {
            this.val$resource = val$resource;
            this.val$folder = val$folder;
            this.val$applicationContext = val$applicationContext;
            this.val$callback = val$callback;
            this.val$failedResult = val$failedResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Resource resource = new Resource();
                resource.setOwner(AccountManager.m97946E().m97969F().getUid());
                resource.setUnitId(AccountManager.m97946E().m97969F().getFid());
                resource.setCataid(this.val$resource.getCataid());
                resource.setKey(this.val$resource.getKey());
                resource.setContent(this.val$resource.getContent());
                resource.setCfid(((FolderInfo) this.val$folder.getContents()).getCfid());
                resource.setOrder(C37773j.m155402w(this.val$applicationContext).m155423x());
                resource.set_flag(1);
                C37773j.m155402w(this.val$applicationContext).m155407g(resource);
                C21593y.f79685a.post(new a(resource));
            } catch (Exception e11) {
                e11.printStackTrace();
                this.val$failedResult.setMessage(C26119y.m106895L(this.val$applicationContext, e11));
                m mVar = this.val$callback;
                if (mVar != null) {
                    mVar.mo44122a(this.val$failedResult);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.y$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$applicationContext;
        final /* synthetic */ m val$callback;
        final /* synthetic */ Result val$failedResult;
        final /* synthetic */ List val$resourceList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.y$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.resource.y$c$a$a, reason: collision with other inner class name */
            public class C42146a implements DataLoadThread.OnCompleteListener {
                public C42146a() {
                }

                @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
                public void onCompleteInBackground(Context applicationContext, boolean loadStatus, int loaderId, Result result) {
                    if (loadStatus) {
                        DataParser.parseList3(applicationContext, result, Resource.class);
                    }
                    if (result.getStatus() == 1) {
                        List<Resource> list = (List) result.getData();
                        C37773j.m155402w(applicationContext).m155411k(list);
                        for (Resource resource : list) {
                            if (C26117w.m106852d(resource.getCataid(), "100000001") && C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
                                C21593y.m85379e(applicationContext, resource.getCataid(), resource.getKey());
                            }
                        }
                    }
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    Resource resourceM85253H = C21586v.m85231G(c.this.val$applicationContext).m85253H();
                    if (resourceM85253H.getSubResource() != null && !resourceM85253H.getSubResource().isEmpty()) {
                        for (Resource resource : c.this.val$resourceList) {
                            ArrayDeque arrayDeque = new ArrayDeque();
                            arrayDeque.add(resourceM85253H);
                            while (true) {
                                if (arrayDeque.size() == 0) {
                                    break;
                                }
                                List<Resource> subResource = ((Resource) arrayDeque.poll()).getSubResource();
                                if (subResource != null) {
                                    Iterator<Resource> it = subResource.iterator();
                                    while (it.hasNext()) {
                                        Resource next = it.next();
                                        if (C26117w.m106852d(next.getCataid(), resource.getCataid()) && C26117w.m106852d(next.getKey(), resource.getKey())) {
                                            it.remove();
                                            break;
                                        } else if (C26117w.m106852d(next.getCataid(), "100000017")) {
                                            arrayDeque.add(next);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C21586v.m85231G(c.this.val$applicationContext).m85266U();
                    if (c.this.val$callback != null) {
                        Result result = new Result();
                        result.setStatus(1);
                        result.setData(c.this.val$resourceList);
                        result.setMessage("操作成功");
                        c.this.val$callback.mo44122a(result);
                    }
                    JSONArray jSONArray = new JSONArray();
                    for (Resource resource2 : c.this.val$resourceList) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("cataid", resource2.getCataid());
                        jSONObject.put("key", resource2.getKey());
                        jSONArray.put(jSONObject);
                    }
                    HashMap map = new HashMap();
                    map.put("uid", AccountManager.m97946E().m97969F().getUid());
                    map.put("version", C26108n.f100229c);
                    map.put("data", jSONArray.toString());
                    DataLoadThread dataLoadThread = new DataLoadThread(c.this.val$applicationContext, 0, C21883s.m86728Ic(), map);
                    dataLoadThread.setOnCompleteListener(new C42146a());
                    dataLoadThread.loadData();
                } catch (Exception e11) {
                    e11.printStackTrace();
                    c cVar = c.this;
                    cVar.val$failedResult.setMessage(C26119y.m106895L(cVar.val$applicationContext, e11));
                    c cVar2 = c.this;
                    m mVar = cVar2.val$callback;
                    if (mVar != null) {
                        mVar.mo44122a(cVar2.val$failedResult);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(final Context val$applicationContext, final List val$resourceList, final m val$callback, final Result val$failedResult) {
            this.val$applicationContext = val$applicationContext;
            this.val$resourceList = val$resourceList;
            this.val$callback = val$callback;
            this.val$failedResult = val$failedResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C37773j.m155402w(this.val$applicationContext).m155413m(this.val$resourceList);
                C21593y.f79685a.post(new a());
            } catch (Exception e11) {
                e11.printStackTrace();
                this.val$failedResult.setMessage(C26119y.m106895L(this.val$applicationContext, e11));
                m mVar = this.val$callback;
                if (mVar != null) {
                    mVar.mo44122a(this.val$failedResult);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$d */
    public class d implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ List f79691a;

        /* renamed from: b */
        public final /* synthetic */ Context f79692b;

        /* renamed from: c */
        public final /* synthetic */ m f79693c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.y$d$a */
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
                m mVar = d.this.f79693c;
                if (mVar != null) {
                    mVar.mo44122a(this.val$result);
                }
                if (this.val$result.getStatus() == 1) {
                    Resource resourceM85253H = C21586v.m85231G(this.val$applicationContext).m85253H();
                    if (resourceM85253H.getSubResource() != null && !resourceM85253H.getSubResource().isEmpty()) {
                        for (Resource resource : d.this.f79691a) {
                            ArrayDeque arrayDeque = new ArrayDeque();
                            arrayDeque.add(resourceM85253H);
                            while (true) {
                                if (arrayDeque.size() == 0) {
                                    break;
                                }
                                List<Resource> subResource = ((Resource) arrayDeque.poll()).getSubResource();
                                if (subResource != null) {
                                    Iterator<Resource> it = subResource.iterator();
                                    while (it.hasNext()) {
                                        Resource next = it.next();
                                        if (C26117w.m106852d(next.getCataid(), resource.getCataid()) && C26117w.m106852d(next.getKey(), resource.getKey())) {
                                            it.remove();
                                            break;
                                        } else if (C26117w.m106852d(next.getCataid(), "100000017")) {
                                            arrayDeque.add(next);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C21586v.m85231G(this.val$applicationContext).m85266U();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public d(final List val$deleteList, final Context val$appContext, final m val$callback) {
            this.f79691a = val$deleteList;
            this.f79692b = val$appContext;
            this.f79693c = val$callback;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(final Context applicationContext, boolean loadStatus, int loaderId, final Result result) {
            if (loadStatus) {
                DataParser.parseResultStatus(applicationContext, result);
            }
            if (result.getStatus() == 1) {
                C37773j.m155402w(applicationContext).m155411k(this.f79691a);
                for (Resource resource : this.f79691a) {
                    if (C26117w.m106852d(resource.getCataid(), "100000001") && C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
                        C21593y.m85379e(this.f79692b, resource.getCataid(), resource.getKey());
                    }
                }
            }
            C21593y.f79685a.post(new a(result, applicationContext));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$e */
    public class e implements C10412t.e {

        /* renamed from: a */
        public final /* synthetic */ Resource f79694a;

        /* renamed from: b */
        public final /* synthetic */ n f79695b;

        /* renamed from: c */
        public final /* synthetic */ String f79696c;

        public e(final Resource val$resource, final n val$callback, final String val$value) {
            this.f79694a = val$resource;
            this.f79695b = val$callback;
            this.f79696c = val$value;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10412t.e
        /* renamed from: a */
        public void mo39704a(int code, String message) {
            Result result = new Result();
            result.setMessage(message);
            result.setStatus(code);
            result.setData(this.f79694a);
            n nVar = this.f79695b;
            if (nVar != null) {
                nVar.mo85397a(this.f79696c, result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$f */
    public class f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f79697a;

        public f(final CustomerDialog val$cd) {
            this.f79697a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f79697a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$g */
    public class g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f79698a;

        /* renamed from: b */
        public final /* synthetic */ Activity f79699b;

        /* renamed from: c */
        public final /* synthetic */ String f79700c;

        /* renamed from: d */
        public final /* synthetic */ String f79701d;

        /* renamed from: e */
        public final /* synthetic */ String f79702e;

        /* renamed from: f */
        public final /* synthetic */ String f79703f;

        /* renamed from: g */
        public final /* synthetic */ boolean f79704g;

        /* renamed from: h */
        public final /* synthetic */ n f79705h;

        public g(final CustomerDialog val$cd, final Activity val$activity, final String val$raw, final String val$cataid, final String val$key, final String val$loadingMsg, final boolean val$deletable, final n val$callback) {
            this.f79698a = val$cd;
            this.f79699b = val$activity;
            this.f79700c = val$raw;
            this.f79701d = val$cataid;
            this.f79702e = val$key;
            this.f79703f = val$loadingMsg;
            this.f79704g = val$deletable;
            this.f79705h = val$callback;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f79698a.dismiss();
            C21593y.m85396v(this.f79699b, this.f79700c, this.f79701d, this.f79702e, this.f79703f, this.f79704g, this.f79705h);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$h */
    public class h implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ Context f79706a;

        /* renamed from: b */
        public final /* synthetic */ n f79707b;

        /* renamed from: c */
        public final /* synthetic */ String f79708c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.y$h$a */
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
                if (this.val$result.getStatus() == 1) {
                    Resource resource = (Resource) this.val$result.getData();
                    Resource resourceM85251D = C21586v.m85231G(this.val$applicationContext).m85251D(resource.getCataid(), resource.getKey());
                    if (resourceM85251D != null && resourceM85251D.getParent() != null) {
                        resourceM85251D.getParent().getSubResource().remove(resourceM85251D);
                        C21586v.m85231G(this.val$applicationContext).m85266U();
                    }
                    WebViewerUtil.m93623c().m93629h(1);
                }
                h hVar = h.this;
                n nVar = hVar.f79707b;
                if (nVar != null) {
                    nVar.mo85397a(hVar.f79708c, this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(final Context applicationContext, boolean loadStatus, int loaderId, final Result result) throws InterruptedException {
            if (loadStatus) {
                try {
                    JSONObject jSONObject = new JSONObject(result.getRawData());
                    if (jSONObject.optInt("result") == 1) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                            Resource resource = new Resource();
                            resource.setCataid(jSONObjectOptJSONObject.optString("cataid"));
                            resource.setKey(jSONObjectOptJSONObject.optString("key"));
                            result.setData(resource);
                            result.setStatus(1);
                        }
                        result.setMessage(jSONObject.optString("msg"));
                    } else {
                        result.setMessage(jSONObject.optString("errorMsg"));
                        result.setStatus(0);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            if (result.getStatus() == 1) {
                Resource resource2 = (Resource) result.getData();
                if (C26117w.m106852d(resource2.getCataid(), "100000002")) {
                    C37768e.m155323q(applicationContext).m155327j(AccountManager.m97946E().m97969F().getUid(), resource2.getCataid(), resource2.getKey(), resource2.getPersonId());
                } else {
                    C37773j.m155402w(applicationContext).m155412l(AccountManager.m97946E().m97969F().getUid(), resource2.getCataid(), resource2.getKey());
                    C21593y.m85379e(this.f79706a, resource2.getCataid(), resource2.getKey());
                }
            }
            C21593y.f79685a.post(new a(result, applicationContext));
        }

        public h(final Context val$appContext, final n val$callback, final String val$raw) {
            this.f79706a = val$appContext;
            this.f79707b = val$callback;
            this.f79708c = val$raw;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.y$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$applicationContext;
        final /* synthetic */ m val$callback;
        final /* synthetic */ Resource val$folder;
        final /* synthetic */ String val$folderName;
        final /* synthetic */ int val$mode;
        final /* synthetic */ List val$resourceList;
        final /* synthetic */ List val$subscribeList;
        final /* synthetic */ String val$successMessage;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.y$i$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Context context = i.this.val$applicationContext;
                Account accountM97969F = AccountManager.m97946E().m97969F();
                i iVar = i.this;
                C21593y.m85386l(context, accountM97969F, iVar.val$mode, iVar.val$folder, iVar.val$folderName, iVar.val$resourceList, iVar.val$subscribeList, iVar.val$callback, iVar.val$successMessage, "收藏失败");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public i(final Context val$applicationContext, final List val$subscribeList, final int val$mode, final Resource val$folder, final String val$folderName, final List val$resourceList, final m val$callback, final String val$successMessage) {
            this.val$applicationContext = val$applicationContext;
            this.val$subscribeList = val$subscribeList;
            this.val$mode = val$mode;
            this.val$folder = val$folder;
            this.val$folderName = val$folderName;
            this.val$resourceList = val$resourceList;
            this.val$callback = val$callback;
            this.val$successMessage = val$successMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM155415o = C37773j.m155402w(this.val$applicationContext).m155415o(AccountManager.m97946E().m97969F().getUid(), this.val$subscribeList);
            Iterator it = this.val$subscribeList.iterator();
            while (it.hasNext()) {
                Resource resource = (Resource) it.next();
                Iterator<Resource> it2 = listM155415o.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Resource next = it2.next();
                        if (C26117w.m106852d(resource.getCataid(), next.getCataid()) && C26117w.m106852d(resource.getKey(), next.getKey())) {
                            it.remove();
                            break;
                        }
                    }
                }
            }
            C21593y.f79685a.post(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$j */
    public class j implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ int f79709a;

        /* renamed from: b */
        public final /* synthetic */ List f79710b;

        /* renamed from: c */
        public final /* synthetic */ Resource f79711c;

        /* renamed from: d */
        public final /* synthetic */ Account f79712d;

        /* renamed from: e */
        public final /* synthetic */ m f79713e;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.y$j$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$applicationContext;
            final /* synthetic */ Resource val$newResource;
            final /* synthetic */ Result val$result;

            public a(final Result val$result, final Context val$applicationContext, final Resource val$newResource) {
                this.val$result = val$result;
                this.val$applicationContext = val$applicationContext;
                this.val$newResource = val$newResource;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$result.getStatus() == 1) {
                    Resource resourceM85251D = C21586v.m85231G(this.val$applicationContext).m85251D(j.this.f79711c.getCataid(), j.this.f79711c.getKey());
                    if (resourceM85251D != null) {
                        if (resourceM85251D.getSubResource() == null) {
                            resourceM85251D.setSubResource(new ArrayList());
                        }
                        Iterator<Resource> it = resourceM85251D.getSubResource().iterator();
                        while (it.hasNext()) {
                            Resource next = it.next();
                            if (C26117w.m106852d(next.getCataid(), this.val$newResource.getCataid()) && C26117w.m106852d(next.getKey(), this.val$newResource.getKey())) {
                                it.remove();
                            }
                        }
                        resourceM85251D.getSubResource().add(0, this.val$newResource);
                        Resource resource = this.val$newResource;
                        resource.setParent(resource);
                        C21586v.m85231G(this.val$applicationContext).m85266U();
                    }
                    this.val$result.setData(this.val$newResource);
                }
                m mVar = j.this.f79713e;
                if (mVar != null) {
                    mVar.mo44122a(this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.y$j$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$applicationContext;
            final /* synthetic */ Resource val$finalParentResource;
            final /* synthetic */ List val$newResourceList;
            final /* synthetic */ Result val$result;

            public b(final Result val$result, final Resource val$finalParentResource, final List val$newResourceList, final Context val$applicationContext) {
                this.val$result = val$result;
                this.val$finalParentResource = val$finalParentResource;
                this.val$newResourceList = val$newResourceList;
                this.val$applicationContext = val$applicationContext;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$result.getStatus() == 1) {
                    this.val$finalParentResource.setSubResource(this.val$newResourceList);
                    Resource resourceM85251D = C21586v.m85231G(this.val$applicationContext).m85251D(j.this.f79711c.getCataid(), j.this.f79711c.getKey());
                    if (resourceM85251D != null) {
                        if (resourceM85251D.getSubResource() == null) {
                            resourceM85251D.setSubResource(new ArrayList());
                        }
                        Iterator<Resource> it = resourceM85251D.getSubResource().iterator();
                        while (it.hasNext()) {
                            Resource next = it.next();
                            if (C26117w.m106852d(next.getCataid(), this.val$finalParentResource.getCataid()) && C26117w.m106852d(next.getKey(), this.val$finalParentResource.getKey())) {
                                it.remove();
                            }
                        }
                        resourceM85251D.getSubResource().add(0, this.val$finalParentResource);
                        this.val$finalParentResource.setParent(resourceM85251D);
                        C21586v.m85231G(this.val$applicationContext).m85266U();
                    }
                    this.val$result.setData(this.val$finalParentResource);
                }
                m mVar = j.this.f79713e;
                if (mVar != null) {
                    mVar.mo44122a(this.val$result);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(final Context applicationContext, boolean loadStatus, int loaderId, final Result result) {
            Resource resource;
            if (loadStatus) {
                if (this.f79709a == 1) {
                    DataParser.parseResultStatus(applicationContext, result);
                } else {
                    DataParser.parseObject(applicationContext, result, Resource.class);
                }
            }
            if (this.f79709a == 1) {
                Resource resource2 = (Resource) this.f79710b.get(0);
                Resource resource3 = new Resource();
                resource3.setCataid(resource2.getCataid());
                resource3.setKey(resource2.getKey());
                resource3.setContent(resource2.getContent());
                if (result.getStatus() == 1) {
                    resource3.setCfid(((FolderInfo) this.f79711c.getContents()).getCfid());
                    resource3.setOwner(this.f79712d.getUid());
                    resource3.setUnitId(this.f79712d.getFid());
                    resource3.setOrder(C37773j.m155402w(applicationContext).m155423x());
                    C37773j.m155402w(applicationContext).m155407g(resource3);
                }
                C21593y.f79685a.post(new a(result, applicationContext, resource3));
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (result.getStatus() == 1) {
                resource = (Resource) result.getData();
                resource.setOwner(this.f79712d.getUid());
                resource.setUnitId(this.f79712d.getFid());
                int iM155423x = C37773j.m155402w(applicationContext).m155423x();
                resource.setOrder(iM155423x);
                C37773j.m155402w(applicationContext).m155407g(resource);
                int size = iM155423x - (this.f79710b.size() + 1);
                for (Resource resource4 : this.f79710b) {
                    Resource resource5 = new Resource();
                    resource5.setOwner(this.f79712d.getUid());
                    resource5.setUnitId(this.f79712d.getFid());
                    resource5.setCfid(((FolderInfo) resource.getContents()).getCfid());
                    resource5.setCataid(resource4.getCataid());
                    resource5.setKey(resource4.getKey());
                    resource5.setContent(resource4.getContent());
                    size++;
                    resource5.setOrder(size);
                    resource5.setParent(resource);
                    arrayList.add(resource5);
                }
                C37773j.m155402w(applicationContext).m155408h(arrayList);
            } else {
                resource = null;
            }
            C21593y.f79685a.post(new b(result, resource, arrayList, applicationContext));
        }

        public j(final int val$mode, final List val$subscribeList, final Resource val$folder, final Account val$user, final m val$callback) {
            this.f79709a = val$mode;
            this.f79710b = val$subscribeList;
            this.f79711c = val$folder;
            this.f79712d = val$user;
            this.f79713e = val$callback;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$k */
    public class k implements C10365p.a {

        /* renamed from: a */
        public final /* synthetic */ Context f79714a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79715b;

        /* renamed from: c */
        public final /* synthetic */ m f79716c;

        /* renamed from: d */
        public final /* synthetic */ int f79717d;

        public k(final Context val$applicationContext, final Resource val$resource, final m val$callback, final int val$favoriteType) {
            this.f79714a = val$applicationContext;
            this.f79715b = val$resource;
            this.f79716c = val$callback;
            this.f79717d = val$favoriteType;
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            C21593y.m85382h(this.f79714a, chooseFolder, this.f79715b, this.f79716c, this.f79717d);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$l */
    public class l implements C10412t.e {

        /* renamed from: a */
        public final /* synthetic */ m f79718a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79719b;

        /* renamed from: c */
        public final /* synthetic */ Context f79720c;

        @Override // com.chaoxing.mobile.clouddisk.C10412t.e
        /* renamed from: a */
        public void mo39704a(int code, String message) {
            if (code == 1) {
                if (this.f79718a != null) {
                    Result result = new Result();
                    result.setData(this.f79719b);
                    result.setStatus(1);
                    result.setMessage(this.f79720c.getResources().getString(C8207R.string.subscribe_to_my_collection));
                    this.f79718a.mo44122a(result);
                    return;
                }
                Result result2 = new Result();
                result2.setMessage(message);
                m mVar = this.f79718a;
                if (mVar != null) {
                    mVar.mo44122a(result2);
                }
            }
        }

        public l(final m val$callback, final Resource val$resource, final Context val$applicationContext) {
            this.f79718a = val$callback;
            this.f79719b = val$resource;
            this.f79720c = val$applicationContext;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$m */
    public interface m {
        /* renamed from: a */
        void mo44122a(Result result);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.y$n */
    public interface n {
        /* renamed from: a */
        void mo85397a(String raw, Result result);

        /* renamed from: b */
        void mo85398b(String raw, String loading);
    }

    /* renamed from: g */
    public static void m85381g(Context applicationContext, CloudDiskFile1 folder, Resource resource, m callback) {
        m85382h(applicationContext, folder, resource, callback, 4);
    }

    /* renamed from: k */
    public static void m85385k(Context context, Resource folder, String folderName, List<Resource> resourceList, m callback) throws Resources.NotFoundException {
        m85383i(context, 0, folder, folderName, resourceList, callback);
    }

    /* renamed from: o */
    public static void m85389o(Context context, final Resource resource, final m callback) {
        m85388n(context, resource, 4, callback);
    }

    /* renamed from: q */
    public static void m85391q(Activity activity, String value, CloudDiskFile1 chooseFolder, final n callback) {
        String strOptString = null;
        try {
            JSONObject jSONObject = new JSONObject(value);
            strOptString = jSONObject.optString("loadingMsg");
            jSONObject.optJSONObject("content").optInt("_source_", 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (strOptString == null) {
            strOptString = "正在添加";
        }
        Resource resource = (Resource) C41243d.m166798a().m107935r(value, Resource.class);
        if (callback != null) {
            callback.mo85398b(value, strOptString);
        }
        C10412t.m39772a(activity).m39774c(activity, resource, chooseFolder, new e(resource, callback, value), 1);
    }

    /* renamed from: e */
    public static void m85379e(Context context, String cataid, String key) {
        if (!C26117w.m106852d(cataid, "100000001") || key == null) {
            return;
        }
        String strM85380f = m85380f(key);
        File file = new File(new File(C12046d.m46428c(context).getDirectory(), strM85380f + ".zip").getAbsolutePath());
        File file2 = new File(C12046d.m46429d(context).getDirectory(), strM85380f);
        if (file2.exists()) {
            C22784o.m91409i(file2);
        }
        if (file.exists()) {
            file.delete();
        }
    }

    /* renamed from: f */
    public static String m85380f(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: h */
    public static void m85382h(Context applicationContext, CloudDiskFile1 folder, Resource resource, m callback, int favoriteType) {
        if (callback != null) {
            callback.onStart();
        }
        C10412t.m39772a(applicationContext).m39774c(applicationContext, resource, folder, new l(callback, resource, applicationContext), favoriteType);
    }

    /* renamed from: j */
    public static void m85384j(Context context, Resource folder, Resource resource, m callback) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m85383i(context, 1, folder, null, arrayList, callback);
    }

    /* renamed from: l */
    public static void m85386l(Context applicationContext, final Account user, final int mode, final Resource folder, String folderName, final List<Resource> resourceList, final List<Resource> subscribeList, final m callback, String successMessage, String failedMessage) {
        if (subscribeList.isEmpty()) {
            if (callback != null) {
                Result result = new Result();
                result.setData(subscribeList);
                result.setStatus(1);
                result.setMessage(successMessage);
                callback.mo44122a(result);
                return;
            }
            return;
        }
        Result result2 = new Result();
        HashMap map = new HashMap();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<Resource> it = subscribeList.iterator();
            while (true) {
                int iOptInt = 0;
                if (!it.hasNext()) {
                    break;
                }
                Resource next = it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", next.getKey());
                jSONObject.put("cataid", next.getCataid());
                jSONObject.put("content", next.getContent());
                if (!C26117w.m106865q(next.getContent())) {
                    iOptInt = new JSONObject(next.getContent()).optInt("_source_");
                }
                jSONObject.put("source", iOptInt);
                jSONArray.put(jSONObject);
            }
            map.put("puid", user.getPuid());
            if (mode == 0) {
                map.put("srcFolderName", folderName);
            }
            map.put("cfid", ((FolderInfo) folder.getContents()).getCfid() + "");
            map.put("data", jSONArray.toString());
            DataLoadThread dataLoadThread = new DataLoadThread(applicationContext, 0, C21883s.m87223qc(), map);
            dataLoadThread.setOnCompleteListener(new j(mode, subscribeList, folder, user, callback));
            dataLoadThread.loadData();
        } catch (Exception e11) {
            e11.printStackTrace();
            DataParser.processError(applicationContext, result2, e11, null);
            if (callback != null) {
                callback.mo44122a(result2);
            }
        }
    }

    /* renamed from: p */
    public static void m85390p(Context context, final String raw, final Resource folder, final n callback) {
        int iOptInt;
        String strOptString = null;
        try {
            try {
                JSONObject jSONObject = new JSONObject(raw);
                strOptString = jSONObject.optString("loadingMsg");
                iOptInt = jSONObject.optJSONObject("content").optInt("_source_", 0);
            } catch (Exception e11) {
                e11.printStackTrace();
                iOptInt = 0;
            }
            if (strOptString == null) {
                strOptString = "正在添加";
            }
            HashMap map = new HashMap();
            map.put("uid", AccountManager.m97946E().m97969F().getUid());
            map.put("cfid", ((FolderInfo) folder.getContents()).getCfid() + "");
            map.put("source", iOptInt + "");
            map.put("resinfo", raw);
            map.put("version", C26108n.f100229c);
            DataLoadThread dataLoadThread = new DataLoadThread(context, 0, C21883s.m87208pc(), map);
            dataLoadThread.setOnCompleteListener(new a(folder, callback, raw));
            if (callback != null) {
                callback.mo85398b(raw, strOptString);
            }
            dataLoadThread.loadData();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: s */
    public static void m85393s(Context context, Resource resource, m callback) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m85394t(context, arrayList, callback);
    }

    /* renamed from: u */
    public static void m85395u(final Activity activity, final String raw, final n callback) {
        String string;
        boolean z11;
        try {
            JSONObject jSONObject = new JSONObject(raw);
            String strOptString = jSONObject.optString("cataid");
            String strOptString2 = jSONObject.optString("key");
            String strOptString3 = jSONObject.optString("content");
            String strOptString4 = jSONObject.optString("loadingMsg", "正在取消");
            if (C26117w.m106852d(strOptString, "100000002")) {
                if (strOptString2.contains("tea")) {
                    string = "真的要删除课程吗(>_<)";
                    z11 = true;
                } else {
                    string = "真的要退课吗(>_<)";
                    z11 = false;
                }
            } else if (C26117w.m106852d(strOptString, "100000001") && C26117w.m106852d(ResourceClassBridge.m82686e(strOptString3), AccountManager.m97946E().m97969F().getPuid())) {
                string = activity.getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>_<)");
                z11 = true;
            } else {
                string = activity.getString(C8207R.string.something_xuexitong_isremoveclloction, "(>﹏<)");
                z11 = false;
            }
            CustomerDialog customerDialog = new CustomerDialog(activity);
            customerDialog.m24879v("提示");
            customerDialog.m24858C(string);
            customerDialog.m24864I(activity.getString(C8207R.string.something_xuexitong_cancle), new f(customerDialog));
            customerDialog.m24869N(activity.getString(C8207R.string.something_xuexitong_ok), new g(customerDialog, activity, raw, strOptString, strOptString2, strOptString4, z11, callback));
            customerDialog.show();
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: i */
    public static void m85383i(Context context, final int mode, final Resource folder, final String folderName, final List<Resource> resourceList, final m callback) throws Resources.NotFoundException {
        String string;
        Context applicationContext = context.getApplicationContext();
        if (mode == 1) {
            string = applicationContext.getResources().getString(C8207R.string.subscribe_to_my_collection);
        } else {
            string = "你已收藏了全部资源";
        }
        String str = string;
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            if (!C26117w.m106852d(resource.getCataid(), "100000017")) {
                arrayList.add(resource);
            }
        }
        if (arrayList.isEmpty()) {
            if (callback != null) {
                Result result = new Result();
                result.setData(arrayList);
                result.setStatus(1);
                result.setMessage(str);
                callback.mo44122a(result);
                return;
            }
            return;
        }
        new Result();
        if (callback != null) {
            callback.onStart();
        }
        new Thread(new i(applicationContext, arrayList, mode, folder, folderName, resourceList, callback, str)).start();
    }

    /* renamed from: m */
    public static void m85387m(Context context, final Resource folder, final Resource resource, final m callback) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (callback != null) {
            callback.onStart();
        }
        new Thread(new b(resource, folder, applicationContext, callback, new Result())).start();
    }

    /* renamed from: n */
    public static void m85388n(Context context, final Resource resource, int favoriteType, final m callback) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        C10365p.m39541a(context, new k(context.getApplicationContext(), resource, callback, favoriteType));
    }

    /* renamed from: r */
    public static void m85392r(Context context, final List<Resource> resourceList, final m callback) {
        Context applicationContext = context.getApplicationContext();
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
            if (jSONArray.length() == 0) {
                return;
            }
            HashMap map = new HashMap();
            map.put("data", jSONArray.toString());
            if (callback != null) {
                callback.onStart();
            }
            DataLoadThread dataLoadThread = new DataLoadThread(context, 0, C21883s.m86886U(AccountManager.m97946E().m97969F().getUid()), map);
            dataLoadThread.setOnCompleteListener(new d(arrayList, applicationContext, callback));
            dataLoadThread.loadData();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: t */
    public static void m85394t(Context context, final List<Resource> resourceList, final m callback) {
        Context applicationContext = context.getApplicationContext();
        if (callback != null) {
            callback.onStart();
        }
        new Thread(new c(applicationContext, resourceList, callback, new Result())).start();
    }

    /* renamed from: v */
    public static void m85396v(Context context, final String raw, final String cataid, String key, String loadingMsg, final boolean delete, final n callback) {
        String strM87138l2;
        Context applicationContext = context.getApplicationContext();
        if (delete) {
            strM87138l2 = C21883s.m86848R3(key, cataid);
        } else {
            strM87138l2 = C21883s.m87138l2(AccountManager.m97946E().m97969F().getUid(), key, cataid);
        }
        DataLoadThread dataLoadThread = new DataLoadThread(context, 0, strM87138l2);
        dataLoadThread.setOnCompleteListener(new h(applicationContext, callback, raw));
        if (callback != null) {
            callback.mo85398b(raw, loadingMsg);
        }
        dataLoadThread.loadData();
    }
}
