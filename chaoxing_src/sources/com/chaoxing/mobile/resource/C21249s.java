package com.chaoxing.mobile.resource;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.DataLoadThread;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import ml.C37773j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21249s {

    /* renamed from: b */
    public static Handler f78143b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public static C21249s f78144c;

    /* renamed from: a */
    public Set<f> f78145a = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.s$a */
    public class a implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ d f78146a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.s$a$a, reason: collision with other inner class name */
        public class RunnableC42133a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Context val$appContext;

            public RunnableC42133a(final Context val$appContext) {
                this.val$appContext = val$appContext;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C21586v.m85231G(this.val$appContext).m85283l0(this.val$appContext, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final d val$callbacks) {
            this.f78146a = val$callbacks;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(final Context appContext, boolean loadStatus, int loaderId, Result result) {
            DataParser.parseObject(appContext, result, SubscribeResult.class);
            if (result.getStatus() == 1) {
                SubscribeResult subscribeResult = (SubscribeResult) result.getData();
                Resource folder = subscribeResult.getFolder();
                if (AccountManager.m97946E().m98012c0()) {
                    return;
                }
                if (folder != null) {
                    C21249s.this.m83937d(appContext, AccountManager.m97946E().m97969F(), folder);
                }
                Resource sourceVo = subscribeResult.getSourceVo();
                if (sourceVo != null) {
                    C21249s.this.m83937d(appContext, AccountManager.m97946E().m97969F(), sourceVo);
                }
            }
            C21249s.f78143b.post(new RunnableC42133a(appContext));
            d dVar = this.f78146a;
            if (dVar != null) {
                dVar.m83943a(result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.s$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Context f78148a;

        /* renamed from: b */
        public final /* synthetic */ Resource f78149b;

        /* renamed from: c */
        public final /* synthetic */ e f78150c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.s$b$a */
        public class a implements C21586v.c0 {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: b */
            public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
                e eVar = b.this.f78150c;
                if (eVar != null) {
                    eVar.m83944a();
                }
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            public void onStart() {
            }

            @Override // com.chaoxing.mobile.resource.C21586v.c0
            /* renamed from: a */
            public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
            }
        }

        public b(final Context val$context, final Resource val$resource, final e val$callbacks) {
            this.f78148a = val$context;
            this.f78149b = val$resource;
            this.f78150c = val$callbacks;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            C21586v.m85230F().m85285n0(this.f78148a, this.f78149b, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.s$c */
    public class c implements DialogInterface.OnClickListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.s$d */
    public interface d {
        /* renamed from: a */
        void m83943a(Result result);

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.s$e */
    public interface e {
        /* renamed from: a */
        void m83944a();

        void onStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.s$f */
    public interface f {
        /* renamed from: s8 */
        void mo83945s8();
    }

    /* renamed from: c */
    public static C21249s m83936c() {
        if (f78144c == null) {
            synchronized (C21249s.class) {
                try {
                    if (f78144c == null) {
                        f78144c = new C21249s();
                    }
                } finally {
                }
            }
        }
        return f78144c;
    }

    /* renamed from: e */
    public void m83938e() {
        for (f fVar : this.f78145a) {
            if (fVar != null) {
                fVar.mo83945s8();
            }
        }
    }

    /* renamed from: f */
    public void m83939f(f callback) {
        this.f78145a.remove(callback);
    }

    /* renamed from: g */
    public void m83940g(f callback) {
        this.f78145a.add(callback);
    }

    /* renamed from: i */
    public void m83942i(final Context context, final Resource resource, final e callbacks) {
        CustomerDialog customerDialog = new CustomerDialog(context);
        String string = context.getString(C8207R.string.something_xuexitong_isremoveclloction, "(>﹏<)");
        if (C26117w.m106852d(resource.getCataid(), "100000001") && ResourceClassBridge.m82686e(resource.getContent()) != null && ResourceClassBridge.m82686e(resource.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
            string = context.getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)");
        }
        customerDialog.m24879v("提示");
        customerDialog.m24858C(string);
        customerDialog.m24867L(C8207R.string.btn_ok, new b(context, resource, callbacks));
        customerDialog.m24862G(C8207R.string.btn_no, new c());
        customerDialog.show();
    }

    /* renamed from: d */
    public final boolean m83937d(Context context, Account user, Resource resource) {
        if (!C37773j.m155402w(context).m155416p(user.getUid(), resource.getCataid(), resource.getKey())) {
            resource.setOwner(user.getUid());
            resource.setUnitId(user.getFid());
            resource.setOrder(C37773j.m155402w(context).m155423x());
            return C37773j.m155402w(context).m155407g(resource);
        }
        return true;
    }

    /* renamed from: h */
    public void m83941h(final Context context, Resource resource, final d callbacks) {
        try {
            String strM87178nc = C21883s.m87178nc();
            HashMap map = new HashMap();
            map.put("cataid", resource.getCataid());
            map.put("key", resource.getKey());
            map.put("content", resource.getContent());
            if (callbacks != null) {
                callbacks.onStart();
            }
            DataLoadThread dataLoadThread = new DataLoadThread(context, 0, strM87178nc, map);
            dataLoadThread.setOnCompleteListener(new a(callbacks));
            dataLoadThread.loadData();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
