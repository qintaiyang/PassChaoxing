package com.chaoxing.mobile.resource;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Handler;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.resource.p246ui.MyAndFriendsSubDataFragment;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37773j;
import okhttp3.FormBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.z */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21594z {

    /* renamed from: b */
    public static final int f79721b = 0;

    /* renamed from: c */
    public static final int f79722c = 1;

    /* renamed from: a */
    public Handler f79723a = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.z$a */
    public class a implements DialogC21578r.h {

        /* renamed from: a */
        public final /* synthetic */ Context f79724a;

        /* renamed from: b */
        public final /* synthetic */ List f79725b;

        /* renamed from: c */
        public final /* synthetic */ int f79726c;

        /* renamed from: d */
        public final /* synthetic */ f f79727d;

        public a(final Context val$context, final List val$resourceList, final int val$mode, final f val$onSubscribeListener) {
            this.f79724a = val$context;
            this.f79725b = val$resourceList;
            this.f79726c = val$mode;
            this.f79727d = val$onSubscribeListener;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
        /* renamed from: a */
        public void mo44002a(long folderId, Resource folder) throws Resources.NotFoundException {
            C21594z.this.m85403e(this.f79724a, folderId, this.f79725b, this.f79726c, this.f79727d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.z$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ Context val$context;
        final /* synthetic */ String val$failedMessage;
        final /* synthetic */ long val$folderId;
        final /* synthetic */ int val$mode;
        final /* synthetic */ f val$onSubscribeListener;
        final /* synthetic */ List val$resourceList;
        final /* synthetic */ Result val$result;
        final /* synthetic */ String val$successMessage;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.z$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C21586v.m85231G(b.this.val$appContext).m85259N(b.this.val$appContext);
                WebViewerUtil.m93623c().m93629h(1);
                MyAndFriendsSubDataFragment.m84657yc(b.this.val$appContext);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.z$b$b, reason: collision with other inner class name */
        public class RunnableC42147b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42147b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar;
                f fVar;
                String str;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(b.this.val$context) && (fVar = (bVar = b.this).val$onSubscribeListener) != null) {
                    int status = bVar.val$result.getStatus();
                    if (b.this.val$result.getStatus() == 1) {
                        str = b.this.val$successMessage;
                    } else {
                        str = b.this.val$failedMessage;
                    }
                    fVar.mo84711a(status, str);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final List val$resourceList, final Context val$appContext, final int val$mode, final long val$folderId, final Result val$result, final Context val$context, final f val$onSubscribeListener, final String val$successMessage, final String val$failedMessage) {
            this.val$resourceList = val$resourceList;
            this.val$appContext = val$appContext;
            this.val$mode = val$mode;
            this.val$folderId = val$folderId;
            this.val$result = val$result;
            this.val$context = val$context;
            this.val$onSubscribeListener = val$onSubscribeListener;
            this.val$successMessage = val$successMessage;
            this.val$failedMessage = val$failedMessage;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<Resource> arrayList = new ArrayList();
            for (Resource resource : this.val$resourceList) {
                if (!C26117w.m106852d(resource.getCataid(), "100000017") && !C37773j.m155402w(this.val$appContext).m155416p(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey())) {
                    arrayList.add(resource);
                }
            }
            if (!arrayList.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (true) {
                    int iOptInt = 0;
                    if (it.hasNext()) {
                        Resource resource2 = (Resource) it.next();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("key", resource2.getKey());
                            jSONObject.put("cataid", resource2.getCataid());
                            jSONObject.put("content", resource2.getContent());
                            try {
                                iOptInt = new JSONObject(resource2.getContent()).optInt("_source_");
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                            jSONObject.put("source", iOptInt);
                            jSONArray.put(jSONObject);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                    } else {
                        try {
                            break;
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                }
                String strM87223qc = C21883s.m87223qc();
                FormBody.Builder builderAdd = new FormBody.Builder().add("puid", AccountManager.m97946E().m97969F().getPuid());
                if (this.val$mode == 1) {
                    builderAdd.add("srcFolderId", ((Resource) arrayList.get(0)).getCfid() + "");
                }
                builderAdd.add("cfid", this.val$folderId + "").add("data", jSONArray.toString());
                try {
                    this.val$result.setRawData(C26107m.m106679l(strM87223qc, builderAdd.build()));
                    if (this.val$mode == 1) {
                        DataParser.parseObject(this.val$appContext, this.val$result, Resource.class);
                    } else {
                        DataParser.parseResultStatus(this.val$appContext, this.val$result);
                    }
                } catch (Exception e14) {
                    DataParser.processError(this.val$appContext, this.val$result, e14, null);
                }
                if (this.val$result.getStatus() == 1) {
                    if (this.val$mode == 1) {
                        Resource resource3 = (Resource) this.val$result.getData();
                        resource3.setOwner(AccountManager.m97946E().m97969F().getUid());
                        resource3.setUnitId(AccountManager.m97946E().m97969F().getFid());
                        int iM155423x = C37773j.m155402w(this.val$appContext).m155423x();
                        resource3.setOrder(iM155423x);
                        C37773j.m155402w(this.val$appContext).m155407g(resource3);
                        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resource3);
                        int size = iM155423x - (arrayList.size() + 1);
                        for (Resource resource4 : arrayList) {
                            long cfid = resource4.getCfid();
                            String owner = resource4.getOwner();
                            String unitId = resource4.getUnitId();
                            int order = resource4.getOrder();
                            resource4.setCfid(folderInfoM82692k.getCfid());
                            resource4.setOwner(AccountManager.m97946E().m97969F().getUid());
                            resource4.setUnitId(AccountManager.m97946E().m97969F().getFid());
                            size++;
                            resource4.setOrder(size);
                            if (!C37773j.m155402w(this.val$appContext).m155416p(resource4.getOwner(), resource4.getCataid(), resource4.getKey())) {
                                C37773j.m155402w(this.val$appContext).m155407g(resource4);
                            }
                            resource4.setCfid(cfid);
                            resource4.setOwner(owner);
                            resource4.setUnitId(unitId);
                            resource4.setOrder(order);
                        }
                    } else {
                        int iM155423x2 = C37773j.m155402w(this.val$appContext).m155423x();
                        Resource resource5 = (Resource) this.val$resourceList.get(0);
                        long cfid2 = resource5.getCfid();
                        String owner2 = resource5.getOwner();
                        String unitId2 = resource5.getUnitId();
                        int order2 = resource5.getOrder();
                        resource5.setCfid(this.val$folderId);
                        resource5.setOwner(AccountManager.m97946E().m97969F().getUid());
                        resource5.setUnitId(AccountManager.m97946E().m97969F().getFid());
                        resource5.setOrder(iM155423x2);
                        if (!C37773j.m155402w(this.val$appContext).m155416p(resource5.getOwner(), resource5.getCataid(), resource5.getKey())) {
                            C37773j.m155402w(this.val$appContext).m155407g(resource5);
                        }
                        resource5.setCfid(cfid2);
                        resource5.setOwner(owner2);
                        resource5.setUnitId(unitId2);
                        resource5.setOrder(order2);
                    }
                    C21594z.this.f79723a.post(new a());
                }
            }
            C21594z.this.f79723a.post(new RunnableC42147b());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.z$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.z$d */
    public class d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f79730a;

        /* renamed from: b */
        public final /* synthetic */ Resource f79731b;

        /* renamed from: c */
        public final /* synthetic */ boolean f79732c;

        /* renamed from: d */
        public final /* synthetic */ f f79733d;

        public d(final Context val$context, final Resource val$resource, final boolean val$finalDelete, final f val$onSubscribeListener) {
            this.f79730a = val$context;
            this.f79731b = val$resource;
            this.f79732c = val$finalDelete;
            this.f79733d = val$onSubscribeListener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C21594z.this.m85404f(this.f79730a, this.f79731b, this.f79732c, this.f79733d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.z$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ Context val$context;
        final /* synthetic */ boolean val$deleteSubject;
        final /* synthetic */ f val$onSubscribeListener;
        final /* synthetic */ Resource val$resource;
        final /* synthetic */ Result val$result;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.z$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                WebViewerUtil.m93623c().m93629h(1);
                MyAndFriendsSubDataFragment.m84657yc(e.this.val$appContext);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.z$e$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar;
                f fVar;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(e.this.val$context) && (fVar = (eVar = e.this).val$onSubscribeListener) != null) {
                    fVar.mo84711a(eVar.val$result.getStatus(), "");
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public e(final boolean val$deleteSubject, final Resource val$resource, final Result val$result, final Context val$appContext, final Context val$context, final f val$onSubscribeListener) {
            this.val$deleteSubject = val$deleteSubject;
            this.val$resource = val$resource;
            this.val$result = val$result;
            this.val$appContext = val$appContext;
            this.val$context = val$context;
            this.val$onSubscribeListener = val$onSubscribeListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM87138l2;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$deleteSubject) {
                strM87138l2 = C21883s.m86848R3(this.val$resource.getKey(), this.val$resource.getCataid());
            } else {
                strM87138l2 = C21883s.m87138l2(AccountManager.m97946E().m97969F().getUid(), this.val$resource.getKey(), this.val$resource.getCataid());
            }
            try {
                this.val$result.setRawData(C26107m.m106677j(strM87138l2));
                DataParser.parseResultStatus(this.val$appContext, this.val$result);
                if (this.val$result.getStatus() == 1) {
                    C37773j.m155402w(this.val$appContext).m155412l(AccountManager.m97946E().m97969F().getUid(), this.val$resource.getCataid(), this.val$resource.getKey());
                    C21594z.this.f79723a.post(new a());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            C21594z.this.f79723a.post(new b());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.z$f */
    public interface f {
        /* renamed from: a */
        void mo84711a(int status, String message);

        void onStart();
    }

    /* renamed from: h */
    public void m85406h(Context context, List<Resource> resourceList, f onSubscribeListener) {
        m85407i(context, resourceList, 1, onSubscribeListener);
    }

    /* renamed from: g */
    public void m85405g(Context context, Resource resource, f onSubscribeListener) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resource);
        m85407i(context, arrayList, 0, onSubscribeListener);
    }

    /* renamed from: i */
    public final void m85407i(final Context context, final List<Resource> resourceList, final int mode, final f onSubscribeListener) {
        C21080a c21080a = new C21080a(context);
        c21080a.m83132d(new a(context, resourceList, mode, onSubscribeListener));
        c21080a.m83140l();
    }

    /* renamed from: d */
    public void m85402d(final Context context, final Resource resource, final f onSubscribeListener) {
        boolean z11;
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000001") && C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
            z11 = true;
        } else {
            z11 = false;
        }
        CustomerDialog customerDialog = new CustomerDialog(context);
        if (z11) {
            customerDialog.m24858C(context.getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>_<)"));
        } else {
            customerDialog.m24858C(context.getString(C8207R.string.something_xuexitong_isremoveclloction, "(>_<)"));
        }
        customerDialog.m24864I(context.getString(C8207R.string.something_xuexitong_cancle), new c());
        customerDialog.m24869N(context.getString(C8207R.string.something_xuexitong_ok), new d(context, resource, z11, onSubscribeListener));
        customerDialog.show();
    }

    /* renamed from: e */
    public final void m85403e(final Context context, final long folderId, final List<Resource> resourceList, final int mode, final f onSubscribeListener) throws Resources.NotFoundException {
        String string;
        Context applicationContext = context.getApplicationContext();
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        if (mode == 0) {
            string = applicationContext.getResources().getString(C8207R.string.subscribe_to_my_collection);
        } else {
            string = "你已收藏了全部资源";
        }
        String str = string;
        Result result = new Result();
        if (onSubscribeListener != null) {
            onSubscribeListener.onStart();
        }
        new Thread(new b(resourceList, applicationContext, mode, folderId, result, context, onSubscribeListener, str, "收藏失败")).start();
    }

    /* renamed from: f */
    public final void m85404f(final Context context, final Resource resource, final boolean deleteSubject, final f onSubscribeListener) {
        Context applicationContext = context.getApplicationContext();
        Result result = new Result();
        if (onSubscribeListener != null) {
            onSubscribeListener.onStart();
        }
        new Thread(new e(deleteSubject, resource, result, applicationContext, context, onSubscribeListener)).start();
    }
}
