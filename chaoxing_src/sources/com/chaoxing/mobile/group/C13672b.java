package com.chaoxing.mobile.group;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13672b {

    /* renamed from: c */
    public static final int f46903c = 65424;

    /* renamed from: d */
    public static C13672b f46904d;

    /* renamed from: a */
    public AtMeMessage f46905a;

    /* renamed from: b */
    public a f46906b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.b$a */
    public interface a {
        /* renamed from: a */
        void m52576a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.b$b */
    public final class b implements LoaderManager.LoaderCallbacks<TData<AtMeMessage>> {

        /* renamed from: a */
        public Context f46907a;

        /* renamed from: b */
        public LoaderManager f46908b;

        public b(Context context, LoaderManager loaderManager) {
            this.f46907a = context;
            this.f46908b = loaderManager;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<AtMeMessage>> loader, TData<AtMeMessage> data) {
            this.f46908b.destroyLoader(C13672b.f46903c);
            if (data.getResult() == 1) {
                C13672b.this.f46905a = data.getData();
            }
            if (C13672b.this.f46906b != null) {
                C13672b.this.f46906b.m52576a();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<AtMeMessage>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65424) {
                return new DepDataLoader(this.f46907a, args, AtMeMessage.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<AtMeMessage>> loader) {
        }
    }

    /* renamed from: c */
    public void m52569c() {
        this.f46905a = null;
    }

    /* renamed from: d */
    public static C13672b m52568d() {
        if (f46904d == null) {
            synchronized (C13672b.class) {
                try {
                    if (f46904d == null) {
                        f46904d = new C13672b();
                    }
                } finally {
                }
            }
        }
        return f46904d;
    }

    /* renamed from: e */
    public AtMeMessage m52570e(Context context) {
        return this.f46905a;
    }

    /* renamed from: f */
    public a m52571f() {
        return this.f46906b;
    }

    /* renamed from: g */
    public int m52572g(Context context) {
        AtMeMessage atMeMessage = this.f46905a;
        if (atMeMessage == null) {
            return 0;
        }
        return atMeMessage.getCount();
    }

    /* renamed from: i */
    public void m52574i(int count) {
        AtMeMessage atMeMessage = this.f46905a;
        if (atMeMessage != null) {
            atMeMessage.setCount(count);
        }
    }

    /* renamed from: j */
    public void m52575j(a loadListener) {
        this.f46906b = loadListener;
    }

    /* renamed from: h */
    public void m52573h(Context context, LoaderManager loaderManager) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C26117w.m106865q(puid)) {
            return;
        }
        loaderManager.destroyLoader(f46903c);
        String strM86640D = C21883s.m86640D(puid);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86640D);
        loaderManager.initLoader(f46903c, bundle, new b(context, loaderManager));
    }
}
