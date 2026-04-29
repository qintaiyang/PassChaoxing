package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.ui.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21561a {

    /* renamed from: a */
    public Context f79264a;

    /* renamed from: b */
    public LoaderManager f79265b;

    /* renamed from: c */
    public String f79266c;

    /* renamed from: d */
    public final int f79267d = 1;

    /* renamed from: e */
    public b f79268e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.a$b */
    public interface b {
        /* renamed from: a */
        void mo84451a(boolean isHasRights);

        /* renamed from: b */
        void mo84452b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.a$c */
    public class c implements LoaderManager.LoaderCallbacks<TData<String>> {
        public c() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            boolean z11 = true;
            C21561a.this.f79265b.destroyLoader(1);
            if (data == null) {
                z11 = false;
            } else if (data.getResult() != 1) {
                C6518a.m23606k(C21561a.this.f79264a, data.getErrorMsg()).m23623s();
                z11 = false;
            }
            if (C21561a.this.f79268e != null) {
                C21561a.this.f79268e.mo84451a(z11);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (C21561a.this.f79268e != null) {
                C21561a.this.f79268e.mo84452b();
            }
            return new DepDataLoader(C21561a.this.f79264a, args, String.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* renamed from: d */
    public void m85056d() {
        this.f79265b.destroyLoader(1);
        Bundle bundle = new Bundle();
        bundle.putString("url", this.f79266c);
        this.f79265b.initLoader(1, bundle, new c());
    }

    /* renamed from: e */
    public void m85057e(b callback) {
        this.f79268e = callback;
    }

    public C21561a(Context context, LoaderManager loaderManager, String url) {
        this.f79264a = context;
        this.f79265b = loaderManager;
        this.f79266c = url;
    }
}
