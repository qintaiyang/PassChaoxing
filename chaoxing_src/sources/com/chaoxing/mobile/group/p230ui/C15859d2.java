package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.C15864e2;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.d2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15859d2 {

    /* renamed from: a */
    public String f55785a;

    /* renamed from: b */
    public int f55786b;

    /* renamed from: c */
    public Activity f55787c;

    /* renamed from: d */
    public LoaderManager f55788d;

    /* renamed from: e */
    public Group f55789e;

    /* renamed from: f */
    public b f55790f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.d2$b */
    public interface b {
        /* renamed from: a */
        void mo53604a(TData<String> data);

        /* renamed from: b */
        void mo53605b(String failedMessage);

        void onFinish();

        void onStart();

        void onSuccess();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.d2$c */
    public class c implements LoaderManager.LoaderCallbacks<TData<String>> {
        public c() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            C15859d2.this.f55788d.destroyLoader(C15859d2.this.f55786b);
            if (C15859d2.this.f55790f != null) {
                C15859d2.this.f55790f.onFinish();
            }
            if (data.getResult() == 1) {
                if (C15859d2.this.f55790f != null) {
                    C15859d2.this.f55790f.onSuccess();
                }
            } else if (C15859d2.this.f55790f != null) {
                C15859d2.this.f55790f.mo53605b(data.getErrorMsg());
            }
            if (C15859d2.this.f55790f != null) {
                C15859d2.this.f55790f.mo53604a(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == C15859d2.this.f55786b) {
                return new DepDataLoader(C15859d2.this.f55787c, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    public C15859d2(Activity context, Group group, LoaderManager loaderManager, int loaderId, String folderId) {
        this.f55787c = context;
        this.f55788d = loaderManager;
        this.f55786b = loaderId;
        this.f55789e = group;
        this.f55785a = folderId;
    }

    /* renamed from: f */
    public void m61114f(View parentView, C15864e2.e requestListener) {
        m61115g(parentView, null, requestListener);
    }

    /* renamed from: h */
    public static C15859d2 m61111h(Activity activity, Group group, LoaderManager loaderManager, int loaderId) {
        return new C15859d2(activity, group, loaderManager, loaderId);
    }

    /* renamed from: i */
    public static C15859d2 m61112i(Activity activity, Group group, LoaderManager loaderManager, int loaderId, String folderId) {
        return new C15859d2(activity, group, loaderManager, loaderId, folderId);
    }

    /* renamed from: e */
    public void m61113e() {
        this.f55788d.destroyLoader(this.f55786b);
        b bVar = this.f55790f;
        if (bVar != null) {
            bVar.onStart();
        }
        Bundle bundle = new Bundle();
        Group group = this.f55789e;
        bundle.putString("url", C21883s.m86910V9(AccountManager.m97946E().m97969F().getPuid(), this.f55789e.getId(), this.f55785a, (group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f55789e.getBbsid()));
        this.f55788d.initLoader(this.f55786b, bundle, new c());
    }

    /* renamed from: g */
    public void m61115g(View parentView, String msg, C15864e2.e requestListener) {
        if (this.f55789e.getIsCheck() == 1) {
            new C15864e2(this.f55787c, this.f55789e, msg, this.f55788d, this.f55786b).m61159p(parentView, requestListener);
        } else {
            m61113e();
        }
    }

    /* renamed from: j */
    public void m61116j(b joinGroupListener) {
        this.f55790f = joinGroupListener;
    }

    public C15859d2(Activity context, Group group, LoaderManager loaderManager, int loaderId) {
        this.f55785a = "0";
        this.f55787c = context;
        this.f55788d = loaderManager;
        this.f55786b = loaderId;
        this.f55789e = group;
    }
}
