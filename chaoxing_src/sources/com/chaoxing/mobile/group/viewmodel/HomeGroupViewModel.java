package com.chaoxing.mobile.group.viewmodel;

import ai.C0150c;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Data2;
import com.fanzhou.loader.Result;
import de.C32518b;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HomeGroupViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<C32518b<Data2<Group>>> f56824a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.viewmodel.HomeGroupViewModel$a */
    public class C15958a implements Observer<C32518b<Data2<Group>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f56825a;

        public C15958a(final LiveData val$liveData) {
            this.f56825a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data2<Group>> response) {
            if (!response.m132375f()) {
                HomeGroupViewModel.this.f56824a.removeSource(this.f56825a);
            }
            HomeGroupViewModel.this.f56824a.setValue(response);
        }
    }

    /* renamed from: b */
    public void m61620b(LifecycleOwner owner) {
        this.f56824a.removeObservers(owner);
    }

    /* renamed from: h */
    public LiveData<C32518b<Result>> m61626h(String groupId, boolean isCreator, String bbsid) {
        if (isCreator) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            return C0150c.m761m().m782v(C33960f.m137127c(puid) ? "" : puid, groupId);
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        return C0150c.m761m().m781u(C33960f.m137127c(uid) ? "" : uid, groupId, bbsid);
    }

    public HomeGroupViewModel(@NonNull Application application) {
        super(application);
        this.f56824a = new MediatorLiveData<>();
    }

    /* renamed from: c */
    public LiveData<C32518b<Result>> m61621c(String groupId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m766e(puid, groupId, bbsid);
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m61622d(String id2) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m771j(puid, id2);
    }

    /* renamed from: e */
    public LiveData<C32518b<Data2<Group>>> m61623e() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        LiveData<C32518b<Data2<Group>>> liveDataM776p = C0150c.m761m().m776p(puid, "1", 1, 100);
        this.f56824a.addSource(liveDataM776p, new C15958a(liveDataM776p));
        return this.f56824a;
    }

    /* renamed from: f */
    public LiveData<C32518b<Result>> m61624f(String groupId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m777q(puid, groupId, "1");
    }

    /* renamed from: g */
    public LiveData<C32518b<Result>> m61625g(String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m778r(puid, bbsid, "1");
    }

    /* renamed from: i */
    public LiveData<C32518b<Result>> m61627i(String groupId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m784x(puid, groupId, bbsid);
    }

    /* renamed from: j */
    public LiveData<C32518b<Result>> m61628j(String id2, int top2) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (C33960f.m137127c(uid)) {
            uid = "";
        }
        return C0150c.m761m().m785y(uid, id2, top2);
    }
}
