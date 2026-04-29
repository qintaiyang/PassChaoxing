package com.chaoxing.mobile.main;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.p294to.TDataList;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16888b {

    /* renamed from: k */
    public static final int f60071k = 4;

    /* renamed from: l */
    public static final int f60072l = 69;

    /* renamed from: d */
    public Context f60076d;

    /* renamed from: e */
    public C35189c f60077e;

    /* renamed from: f */
    public LoaderManager f60078f;

    /* renamed from: i */
    public InterfaceC16967e<ContactPersonInfo> f60081i;

    /* renamed from: a */
    public List<ContactPersonInfo> f60073a = new ArrayList();

    /* renamed from: b */
    public List<ContactPersonInfo> f60074b = new ArrayList();

    /* renamed from: c */
    public List<ContactPersonInfo> f60075c = new ArrayList();

    /* renamed from: g */
    public Handler f60079g = new Handler();

    /* renamed from: h */
    public String f60080h = "";

    /* renamed from: j */
    public boolean f60082j = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$key;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.b$a$a, reason: collision with other inner class name */
        public class RunnableC42109a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public RunnableC42109a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C16888b.this.f60073a.clear();
                C16888b.this.f60073a.addAll(C16888b.this.f60074b);
                C16888b.this.f60082j = false;
                C16888b.this.f60073a.addAll(C16888b.this.f60075c);
                C16888b.this.f60081i.mo65716a(C16888b.this.f60073a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public a(final String val$key) {
            this.val$key = val$key;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C16888b c16888b = C16888b.this;
            c16888b.f60074b = c16888b.f60077e.m139886c0(this.val$key);
            C16888b.this.f60079g.post(new RunnableC42109a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.b$b */
    public final class b implements LoaderManager.LoaderCallbacks<TDataList<ContactPersonInfo>> {
        public b() {
        }

        public /* synthetic */ b(C16888b c16888b, a aVar) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<ContactPersonInfo>> loader, TDataList<ContactPersonInfo> data) {
            C16888b.this.f60078f.destroyLoader(69);
            if (data.getResult() == 1) {
                C16888b.this.m65410l(data.getData().getList());
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<ContactPersonInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 69) {
                return new DataListLoader(C16888b.this.f60076d, args, ContactPersonInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<ContactPersonInfo>> loader) {
        }
    }

    /* renamed from: l */
    public final void m65410l(List<ContactPersonInfo> list) {
        this.f60075c.clear();
        for (ContactPersonInfo contactPersonInfo : list) {
            Iterator<ContactPersonInfo> it = this.f60075c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    this.f60075c.add(contactPersonInfo);
                    if (this.f60075c.size() >= 4) {
                        break;
                    }
                } else {
                    if (contactPersonInfo.getUid().equals(it.next().getUid())) {
                        break;
                    }
                }
            }
        }
        m65412n(this.f60080h);
    }

    /* renamed from: m */
    public void m65411m(String key) {
        this.f60080h = key;
        if (this.f60082j) {
            return;
        }
        this.f60082j = true;
        this.f60075c.clear();
        m65412n(key);
    }

    /* renamed from: n */
    public final void m65412n(final String key) {
        new Thread(new a(key)).start();
    }

    /* renamed from: o */
    public final void m65413o(String key) {
        this.f60078f.destroyLoader(69);
        String strM86727Ib = C21883s.m86727Ib(key, 1, 4);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86727Ib);
        this.f60078f.initLoader(69, bundle, new b(this, null));
    }

    public C16888b(Context context, InterfaceC16967e onContactReadyListener, LoaderManager loaderManager) {
        this.f60076d = context.getApplicationContext();
        this.f60081i = onContactReadyListener;
        this.f60077e = C35189c.m139842N(context);
        this.f60078f = loaderManager;
    }
}
