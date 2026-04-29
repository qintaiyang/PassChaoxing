package com.chaoxing.mobile.study.web.blacklist.persistence;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.data.ListModel;
import com.chaoxing.mobile.study.web.blacklist.model.BlacklistEntity;
import com.chaoxing.mobile.study.web.blacklist.model.WhitelistEntity;
import com.chaoxing.mobile.study.web.blacklist.persistence.p256db.BlacklistDatabase;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import io.reactivex.AbstractC34882z;
import java.util.List;
import java.util.concurrent.Callable;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22678b {

    /* renamed from: d */
    public static volatile C22678b f83789d;

    /* renamed from: a */
    public BlacklistDatabase f83790a;

    /* renamed from: b */
    public MediatorLiveData<List<BlacklistEntity>> f83791b;

    /* renamed from: c */
    public MediatorLiveData<List<WhitelistEntity>> f83792c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.b$a */
    public class a implements Observer<List<BlacklistEntity>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BlacklistEntity> entities) {
            C22678b.this.f83791b.postValue(entities);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ MediatorLiveData val$result;

        public b(final MediatorLiveData val$result) {
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22678b.this.f83790a.mo90897g().mo90905b();
            this.val$result.postValue(Boolean.TRUE);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.b$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$entities;
        final /* synthetic */ MediatorLiveData val$result;

        public c(final List val$entities, final MediatorLiveData val$result) {
            this.val$entities = val$entities;
            this.val$result = val$result;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22678b.this.f83790a.mo90897g().mo90904a(this.val$entities);
            this.val$result.postValue(Boolean.TRUE);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.b$d */
    public class d implements Observer<List<WhitelistEntity>> {
        public d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<WhitelistEntity> entities) {
            C22678b.this.f83792c.postValue(entities);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.b$e */
    public class e implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public e() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22678b.this.f83790a.mo90898j().mo90912b();
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.web.blacklist.persistence.b$f */
    public class f implements Callable<Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$entities;

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolCall = call();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolCall;
        }

        public f(final List val$entities) {
            this.val$entities = val$entities;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22678b.this.f83790a.mo90898j().mo90911a(this.val$entities);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }
    }

    /* renamed from: i */
    public synchronized LiveData<List<BlacklistEntity>> m90889i() {
        try {
            if (this.f83791b == null) {
                MediatorLiveData<List<BlacklistEntity>> mediatorLiveData = new MediatorLiveData<>();
                this.f83791b = mediatorLiveData;
                mediatorLiveData.addSource(this.f83790a.mo90897g().mo90906c(), new a());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f83791b;
    }

    /* renamed from: l */
    public synchronized LiveData<List<WhitelistEntity>> m90892l() {
        try {
            if (this.f83792c == null) {
                MediatorLiveData<List<WhitelistEntity>> mediatorLiveData = new MediatorLiveData<>();
                this.f83792c = mediatorLiveData;
                mediatorLiveData.addSource(this.f83790a.mo90898j().mo90913c(), new d());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f83792c;
    }

    /* renamed from: h */
    public static C22678b m90883h() {
        return f83789d;
    }

    /* renamed from: m */
    public static C22678b m90884m(Context context) {
        if (f83789d == null) {
            synchronized (C22678b.class) {
                try {
                    if (f83789d == null) {
                        f83789d = new C22678b(context);
                    }
                } finally {
                }
            }
        }
        return f83789d;
    }

    /* renamed from: d */
    public LiveData<Boolean> m90885d(List<BlacklistEntity> entities) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        new Thread(new c(entities, mediatorLiveData)).start();
        return mediatorLiveData;
    }

    /* renamed from: e */
    public AbstractC34882z<Boolean> m90886e(List<WhitelistEntity> entities) {
        return AbstractC34882z.fromCallable(new f(entities));
    }

    /* renamed from: f */
    public LiveData<Boolean> m90887f() {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        new Thread(new b(mediatorLiveData)).start();
        return mediatorLiveData;
    }

    /* renamed from: g */
    public AbstractC34882z<Boolean> m90888g() {
        return AbstractC34882z.fromCallable(new e());
    }

    /* renamed from: j */
    public LiveData<C32518b<DataModel<ListModel<BlacklistEntity>>>> m90890j(int pageSize) {
        return ((InterfaceC22677a) C32535s.m132432d(C2986a.f3179e, true).m160426g(InterfaceC22677a.class)).m90878a(pageSize, 0);
    }

    /* renamed from: k */
    public LiveData<C32518b<DataModel<ListModel<WhitelistEntity>>>> m90891k(int pageSize, String fid) {
        return ((InterfaceC22677a) C32535s.m132432d(C2986a.f3179e, true).m160426g(InterfaceC22677a.class)).m90879b(pageSize, 1, fid);
    }

    public C22678b(Context context) {
        this.f83790a = BlacklistDatabase.m90896i(context.getApplicationContext());
    }
}
