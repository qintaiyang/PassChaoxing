package com.chaoxing.mobile.resource.home;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.main.InterfaceC16967e;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.home.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21222c {

    /* renamed from: h */
    public static final int f77994h = 30592;

    /* renamed from: i */
    public static final int f77995i = 2;

    /* renamed from: j */
    public static final int f77996j = 20;

    /* renamed from: a */
    public Context f77997a;

    /* renamed from: b */
    public LoaderManager f77998b;

    /* renamed from: c */
    public int f77999c;

    /* renamed from: d */
    public InterfaceC16967e<Group> f78000d;

    /* renamed from: e */
    public List<Group> f78001e;

    /* renamed from: f */
    public boolean f78002f = false;

    /* renamed from: g */
    public DataLoader.OnCompleteListener f78003g = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.c$a */
    public class a implements DataLoader.OnCompleteListener {
        public a() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context context, int loaderId, Result result) {
            if (C26117w.m106865q(result.getRawData()) || loaderId != 30592) {
                return;
            }
            DataParser.parseList(context, result, Group.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.c$b */
    public class b implements LoaderManager.LoaderCallbacks<Result> {
        public b() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            C21222c.this.f77998b.destroyLoader(loader.getId());
            C21222c.this.f78002f = false;
            if (result.getStatus() != 1) {
                C21222c.this.f78000d.mo65716a(C21222c.this.f78001e);
                return;
            }
            ListData listData = (ListData) result.getData();
            C21222c.this.f77999c = listData.getAllCount();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listData.getList());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((Group) it.next()).setIsFolder(HomeSearchAdapter.f77723K);
            }
            C21222c.this.f78001e.addAll(listData.getList());
            C21222c.this.f78000d.mo65716a(C21222c.this.f78001e);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(C21222c.this.f77997a, args);
            dataLoader.setOnCompleteListener(C21222c.this.f78003g);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: h */
    public int m83789h() {
        return this.f77999c;
    }

    /* renamed from: i */
    public void m83790i(String keyword) {
        this.f78001e = new ArrayList();
        this.f77999c = 0;
        if (this.f78002f) {
            return;
        }
        this.f78002f = true;
        this.f77998b.destroyLoader(f77994h);
        String strM86732J1 = C21883s.m86732J1(AccountManager.m97946E().m97969F().getUid(), AccountManager.m97946E().m97969F().getFid(), keyword, 2, (this.f78001e.size() / 20) + 1, 20);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86732J1);
        this.f77998b.initLoader(f77994h, bundle, new b());
    }

    public C21222c(Context context, LoaderManager loaderManager, InterfaceC16967e<Group> onlineGroupOnDataReadyListener) {
        this.f77997a = context;
        this.f77998b = loaderManager;
        this.f78000d = onlineGroupOnDataReadyListener;
    }
}
