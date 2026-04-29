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
/* renamed from: com.chaoxing.mobile.group.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14196n {

    /* renamed from: c */
    public static final int f48984c = 65408;

    /* renamed from: d */
    public static C14196n f48985d;

    /* renamed from: a */
    public GroupMessage f48986a;

    /* renamed from: b */
    public a f48987b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.n$a */
    public interface a {
        /* renamed from: a */
        void m54839a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.n$b */
    public final class b implements LoaderManager.LoaderCallbacks<TData<GroupMessage>> {

        /* renamed from: a */
        public Context f48988a;

        /* renamed from: b */
        public LoaderManager f48989b;

        public b(Context context, LoaderManager loaderManager) {
            this.f48988a = context;
            this.f48989b = loaderManager;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<GroupMessage>> loader, TData<GroupMessage> data) {
            this.f48989b.destroyLoader(C14196n.f48984c);
            if (data.getResult() == 1) {
                C14196n.this.f48986a = data.getData();
            }
            if (C14196n.this.f48987b != null) {
                C14196n.this.f48987b.m54839a();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<GroupMessage>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65408) {
                return new DepDataLoader(this.f48988a, args, GroupMessage.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<GroupMessage>> loader) {
        }
    }

    /* renamed from: c */
    public void m54832c() {
        this.f48986a = null;
    }

    /* renamed from: e */
    public static C14196n m54831e() {
        if (f48985d == null) {
            synchronized (C14196n.class) {
                try {
                    if (f48985d == null) {
                        f48985d = new C14196n();
                    }
                } finally {
                }
            }
        }
        return f48985d;
    }

    /* renamed from: d */
    public int m54833d(Context context) {
        GroupMessage groupMessage = this.f48986a;
        if (groupMessage == null) {
            return 0;
        }
        return groupMessage.getCount();
    }

    /* renamed from: f */
    public GroupMessage m54834f(Context context) {
        return this.f48986a;
    }

    /* renamed from: g */
    public a m54835g() {
        return this.f48987b;
    }

    /* renamed from: i */
    public void m54837i(int count) {
        GroupMessage groupMessage = this.f48986a;
        if (groupMessage != null) {
            groupMessage.setCount(count);
        }
    }

    /* renamed from: j */
    public void m54838j(a loadListener) {
        this.f48987b = loadListener;
    }

    /* renamed from: h */
    public void m54836h(Context context, LoaderManager loaderManager) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (C26117w.m106865q(uid)) {
            return;
        }
        loaderManager.destroyLoader(f48984c);
        String strM87311wa = C21883s.m87311wa(uid);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87311wa);
        loaderManager.initLoader(f48984c, bundle, new b(context, loaderManager));
    }
}
