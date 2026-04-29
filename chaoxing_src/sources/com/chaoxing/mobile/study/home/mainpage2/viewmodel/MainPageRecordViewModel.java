package com.chaoxing.mobile.study.home.mainpage2.viewmodel;

import ai.C0150c;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.mobile.study.home.mainpage2.C22462n;
import com.chaoxing.mobile.study.home.mainpage2.recommend.C22474d;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendListData;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageRecordViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UserConfig;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import de.C32518b;
import hk.C33659h;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1092xn.C41443n;
import p519dn.C32633a;
import p748lo.C37487b0;
import p748lo.C37495f0;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageRecordViewModel extends AndroidViewModel {

    /* renamed from: m */
    public static final int f83269m = 24;

    /* renamed from: n */
    public static final int f83270n = 3;

    /* renamed from: a */
    public final MediatorLiveData<List<ResourceLog>> f83271a;

    /* renamed from: b */
    public final MediatorLiveData<C32633a> f83272b;

    /* renamed from: c */
    public final MediatorLiveData<Boolean> f83273c;

    /* renamed from: d */
    public final int f83274d;

    /* renamed from: e */
    public C32633a f83275e;

    /* renamed from: f */
    public final List<ResourceLog> f83276f;

    /* renamed from: g */
    public String f83277g;

    /* renamed from: h */
    public int f83278h;

    /* renamed from: i */
    public ResourceLog f83279i;

    /* renamed from: j */
    public ResourceLog f83280j;

    /* renamed from: k */
    public boolean f83281k;

    /* renamed from: l */
    public final ExecutorService f83282l;

    /* renamed from: a */
    public static /* synthetic */ void m90179a(MainPageRecordViewModel mainPageRecordViewModel, LiveData liveData, Integer num) {
        mainPageRecordViewModel.f83273c.removeSource(liveData);
        ResourceLog resourceLog = mainPageRecordViewModel.f83280j;
        if (resourceLog == null) {
            return;
        }
        if (!(resourceLog.getParams() instanceof Integer)) {
            mainPageRecordViewModel.f83280j.setParams(num);
            mainPageRecordViewModel.f83273c.postValue(Boolean.TRUE);
        } else if (((Integer) mainPageRecordViewModel.f83280j.getParams()).intValue() != num.intValue()) {
            mainPageRecordViewModel.f83280j.setParams(num);
            mainPageRecordViewModel.f83273c.postValue(Boolean.TRUE);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m90180b(MainPageRecordViewModel mainPageRecordViewModel, LiveData liveData, C32633a c32633a) {
        mainPageRecordViewModel.f83271a.removeSource(liveData);
        mainPageRecordViewModel.f83275e = c32633a;
        List<ResourceLog> listM90194J = mainPageRecordViewModel.m90194J();
        mainPageRecordViewModel.m90212x(mainPageRecordViewModel.m90202n(c32633a));
        mainPageRecordViewModel.f83271a.postValue(listM90194J);
        mainPageRecordViewModel.f83272b.postValue(c32633a);
    }

    /* renamed from: e */
    public static /* synthetic */ void m90183e(MainPageRecordViewModel mainPageRecordViewModel, LiveData liveData, C32633a c32633a) {
        mainPageRecordViewModel.f83271a.removeSource(liveData);
        ArrayList arrayList = new ArrayList();
        if (c32633a != null) {
            if (!c32633a.m132629b().isEmpty()) {
                arrayList.add(C41443n.m167751e());
                arrayList.addAll(c32633a.m132629b());
                arrayList.add(C41443n.m167749c());
            }
            if (!c32633a.m132631d().isEmpty()) {
                arrayList.add(C41443n.m167753g(c32633a.m132630c() > 0));
                arrayList.addAll(c32633a.m132631d());
                arrayList.add(C41443n.m167750d());
            }
        }
        arrayList.add(C41443n.m167752f(true));
        mainPageRecordViewModel.f83271a.postValue(arrayList);
    }

    /* renamed from: A */
    public boolean m90185A() {
        return this.f83278h == 1;
    }

    /* renamed from: B */
    public boolean m90186B() {
        return this.f83276f.isEmpty();
    }

    /* renamed from: G */
    public void m90191G(ResourceLog resourceLog) {
        ResourceLog resourceLog2 = this.f83279i;
        if (resourceLog2 == null || resourceLog != resourceLog2) {
            return;
        }
        if (C33960f.m137137m(this.f83277g)) {
            C22462n.m89619d(this.f83277g);
        }
        this.f83279i = null;
    }

    /* renamed from: J */
    public List<ResourceLog> m90194J() {
        ArrayList arrayList = new ArrayList();
        if (this.f83275e != null) {
            if (C22462n.m89616a() == 0) {
                List<ResourceLog> listM132629b = this.f83275e.m132629b();
                if (listM132629b.size() > 10) {
                    listM132629b = listM132629b.subList(0, 10);
                }
                arrayList.addAll(listM132629b);
                arrayList.add(C41443n.m167749c());
            }
            if (!this.f83275e.m132631d().isEmpty()) {
                arrayList.add(C41443n.m167753g(this.f83275e.m132630c() > 0));
                arrayList.addAll(this.f83275e.m132631d());
                arrayList.add(C41443n.m167750d());
            }
        }
        if (this.f83281k) {
            arrayList.add(C41443n.m167754h());
        }
        return arrayList;
    }

    /* renamed from: i */
    public void m90197i() {
        if (this.f83280j == null) {
            return;
        }
        final LiveData<Integer> liveDataM90209u = m90209u();
        this.f83273c.addSource(liveDataM90209u, new Observer() { // from class: xn.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageRecordViewModel.m90179a(this.f150703a, liveDataM90209u, (Integer) obj);
            }
        });
    }

    /* renamed from: k */
    public final List<ResourceLog> m90199k(List<Resource> resourceList) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            ResourceLog resourceLog = new ResourceLog();
            resourceLog.setCataid(resource.getCataid());
            resourceLog.setKey(resource.getKey());
            resourceLog.setResource(resource);
            arrayList.add(resourceLog);
        }
        return arrayList;
    }

    /* renamed from: o */
    public LiveData<DataModel<List<ResourceLog>>> m90203o(final boolean z11, final boolean z12, boolean z13) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (!this.f83281k) {
            this.f83276f.clear();
            DataModel dataModel = new DataModel();
            dataModel.setResult(1);
            dataModel.setData(new ArrayList());
            mediatorLiveData.postValue(dataModel);
            return mediatorLiveData;
        }
        if (!z12) {
            if (z11 && m90185A()) {
                this.f83277g = null;
                this.f83278h = 0;
            } else {
                this.f83277g = C22462n.m89617b();
            }
        }
        final LiveData<C32518b<DataModel<RecommendListData>>> liveDataM89670g = C22474d.m89662e().m89670g(this.f83277g, z11 ? 1 : 0, z13 ? 1 : 0);
        mediatorLiveData.addSource(liveDataM89670g, new Observer() { // from class: xn.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageRecordViewModel.m90182d(this.f150710a, mediatorLiveData, liveDataM89670g, z12, z11, (C32518b) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: r */
    public LiveData<List<ResourceLog>> m90206r() {
        return this.f83271a;
    }

    /* renamed from: s */
    public LiveData<C32633a> m90207s() {
        return this.f83272b;
    }

    /* renamed from: t */
    public LiveData<Boolean> m90208t() {
        return this.f83273c;
    }

    /* renamed from: u */
    public final LiveData<Integer> m90209u() {
        return Transformations.map(C40729a.m165575a(new InterfaceC40731c() { // from class: xn.i
            @Override // p1015vd.InterfaceC40731c
            public final Object doInBackground() {
                return Integer.valueOf(C33659h.m136085t(this.f150707a.getApplication()).m136149w());
            }
        }, this.f83282l).execute(), new InterfaceC39210l() { // from class: xn.j
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return MainPageRecordViewModel.m90181c((CallData) obj);
            }
        });
    }

    /* renamed from: v */
    public int m90210v() {
        return this.f83274d;
    }

    /* renamed from: x */
    public final void m90212x(ResourceLog resource) {
        if (resource == null) {
            this.f83280j = null;
            return;
        }
        ResourceLog resourceLog = this.f83280j;
        if (resourceLog != null) {
            resource.setParams(resourceLog.getParams());
            this.f83280j = resource;
        } else {
            this.f83280j = resource;
            m90197i();
        }
    }

    /* renamed from: y */
    public boolean m90213y() {
        return this.f83281k;
    }

    /* renamed from: z */
    public boolean m90214z(ResourceLog resourceLog) {
        ResourceLog next;
        C32633a c32633a = this.f83275e;
        if (c32633a != null) {
            Iterator<ResourceLog> it = c32633a.m132628a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next.getTopSign() == 1) {
                    break;
                }
            }
            if (next != null && Objects.equals(next.getCataid(), resourceLog.getCataid()) && Objects.equals(next.getKey(), resourceLog.getKey())) {
                return true;
            }
        }
        return false;
    }

    public MainPageRecordViewModel(@NonNull Application application) {
        super(application);
        this.f83271a = new MediatorLiveData<>();
        this.f83272b = new MediatorLiveData<>();
        this.f83273c = new MediatorLiveData<>();
        this.f83276f = new ArrayList();
        this.f83282l = Executors.newSingleThreadExecutor();
        this.f83274d = C6515e.m23597b(C6515e.m23600e(application)).getHeight() * 2;
        this.f83281k = m90211w();
    }

    /* renamed from: c */
    public static /* synthetic */ Integer m90181c(CallData callData) {
        int iIntValue;
        if (callData.isSuccess()) {
            iIntValue = ((Integer) callData.getData()).intValue();
        } else {
            iIntValue = 0;
        }
        return Integer.valueOf(iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m90182d(MainPageRecordViewModel mainPageRecordViewModel, MediatorLiveData mediatorLiveData, LiveData liveData, boolean z11, boolean z12, C32518b c32518b) {
        T t11;
        mainPageRecordViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        mediatorLiveData.removeSource(liveData);
        DataModel dataModel = new DataModel();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
            dataModel.setResult(1);
            RecommendListData recommendListData = (RecommendListData) ((DataModel) c32518b.f125855c).getData();
            if (recommendListData != null) {
                mainPageRecordViewModel.f83278h = recommendListData.getLastPage();
                mainPageRecordViewModel.f83277g = recommendListData.getLastValue();
                if (!z11 || z12) {
                    mainPageRecordViewModel.f83276f.clear();
                }
                List<Resource> list = recommendListData.getList();
                if (list != null) {
                    List<ResourceLog> listM90199k = mainPageRecordViewModel.m90199k(list);
                    mainPageRecordViewModel.f83276f.addAll(listM90199k);
                    mainPageRecordViewModel.m90190F(listM90199k);
                }
                dataModel.setData(mainPageRecordViewModel.f83276f);
            }
        }
        mediatorLiveData.postValue(dataModel);
    }

    /* renamed from: C */
    public LiveData<Boolean> m90187C(ResourceLog commonUseRecord) {
        return C37487b0.m154230T().m154266J(getApplication(), commonUseRecord);
    }

    /* renamed from: D */
    public LiveData<C32518b<TData<PraiseResult>>> m90188D(String cid, boolean praise) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (praise) {
            return C22350b.m89056g().m89069o(cid, puid);
        }
        return C22350b.m89056g().m89068n(cid, puid);
    }

    /* renamed from: E */
    public LiveData<C32518b<Result>> m90189E(String uuid, boolean praise) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        if (praise) {
            return C0150c.m761m().m780t(uuid, puid);
        }
        return C0150c.m761m().m765d(uuid, puid);
    }

    /* renamed from: F */
    public final void m90190F(List<ResourceLog> resourceList) {
        if (resourceList.size() >= 2) {
            this.f83279i = resourceList.get(1);
        } else {
            this.f83279i = null;
        }
    }

    /* renamed from: H */
    public LiveData<C32518b<String>> m90192H(ResourceLog record, int topSign) {
        return C37495f0.m154285o().m154309y(record, topSign);
    }

    /* renamed from: I */
    public LiveData<Boolean> m90193I(ResourceLog record, int topSign) {
        return C37487b0.m154230T().m154267K(getApplication(), record, topSign);
    }

    /* renamed from: g */
    public LiveData<C32518b<String>> m90195g(ResourceLog record) {
        return C37495f0.m154285o().m154291f(record);
    }

    /* renamed from: h */
    public LiveData<Integer> m90196h(ResourceLog record) {
        return C37487b0.m154230T().m154258B(getApplication(), record);
    }

    /* renamed from: j */
    public boolean m90198j() {
        boolean zM90211w = m90211w();
        if (this.f83281k != zM90211w) {
            this.f83281k = zM90211w;
            this.f83271a.postValue(m90194J());
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public LiveData<C32518b<String>> m90200l(ResourceLog record) {
        return C37495f0.m154285o().m154296k(record);
    }

    /* renamed from: m */
    public LiveData<Boolean> m90201m(ResourceLog resourceLog) {
        return C37487b0.m154230T().m154273Q(getApplication(), resourceLog);
    }

    /* renamed from: n */
    public final ResourceLog m90202n(C32633a recordData) {
        for (ResourceLog resourceLog : recordData.m132628a()) {
            if (TextUtils.equals(resourceLog.getCataid(), "100000009") && TextUtils.equals(resourceLog.getKey(), "res_shoujianxiang")) {
                return resourceLog;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }

    /* renamed from: p */
    public void m90204p() {
        final LiveData<C32633a> liveDataM154278W = C37487b0.m154230T().m154278W(getApplication(), 24, 3);
        this.f83271a.addSource(liveDataM154278W, new Observer() { // from class: xn.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageRecordViewModel.m90180b(this.f150708a, liveDataM154278W, (C32633a) obj);
            }
        });
    }

    /* renamed from: q */
    public void m90205q() {
        final LiveData<C32633a> liveDataM154278W = C37487b0.m154230T().m154278W(getApplication(), 10, 3);
        this.f83271a.addSource(liveDataM154278W, new Observer() { // from class: xn.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageRecordViewModel.m90183e(this.f150705a, liveDataM154278W, (C32633a) obj);
            }
        });
    }

    /* renamed from: w */
    public final boolean m90211w() {
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        UserConfig userConfig = AccountManager.m97946E().m97969F().getUserConfig();
        if (userConfig != null && userConfig.getRecommend() != null && userConfig.getRecommend().getAll() != 1) {
            return false;
        }
        return true;
    }
}
