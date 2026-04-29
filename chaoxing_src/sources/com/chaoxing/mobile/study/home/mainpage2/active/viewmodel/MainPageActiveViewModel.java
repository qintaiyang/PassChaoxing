package com.chaoxing.mobile.study.home.mainpage2.active.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.document.BookWeb;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.ResXyCourse;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager;
import com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveListFragment;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.ActiveListData;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveData;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveTab;
import com.chaoxing.mobile.study.home.mainpage2.active.respository.C22417a;
import com.chaoxing.mobile.study.home.mainpage2.active.viewmodel.MainPageActiveViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UserConfig;
import de.C32518b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p748lo.C37487b0;
import p748lo.C37495f0;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageActiveViewModel extends AndroidViewModel {

    /* renamed from: k */
    public static final int f82660k = 20;

    /* renamed from: l */
    public static final String f82661l = "id_custom_hot";

    /* renamed from: a */
    public MediatorLiveData<List<MainActiveTab>> f82662a;

    /* renamed from: b */
    public MediatorLiveData<DataModel<List<MainActiveData>>> f82663b;

    /* renamed from: c */
    public MutableLiveData<Boolean> f82664c;

    /* renamed from: d */
    public long f82665d;

    /* renamed from: e */
    public long f82666e;

    /* renamed from: f */
    public int f82667f;

    /* renamed from: g */
    public List<MainActiveTab> f82668g;

    /* renamed from: h */
    public List<MainActiveData> f82669h;

    /* renamed from: i */
    public int f82670i;

    /* renamed from: j */
    public MainPageActiveListFragment.Params f82671j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.active.viewmodel.MainPageActiveViewModel$a */
    public class C22418a implements InterfaceC40499d<List<MainActiveData>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f82672a;

        public C22418a(final MutableLiveData val$activeLiveData) {
            this.f82672a = val$activeLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<MainActiveData> activeData) {
            this.f82672a.postValue(activeData);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            this.f82672a.postValue(new ArrayList());
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m89406b(MainPageActiveViewModel mainPageActiveViewModel, LiveData liveData, boolean z11, DataModel dataModel, List list) {
        mainPageActiveViewModel.f82663b.removeSource(liveData);
        if (!z11) {
            mainPageActiveViewModel.f82669h.clear();
        }
        if (list != null) {
            mainPageActiveViewModel.f82669h.addAll(list);
        }
        dataModel.setData(list);
        mainPageActiveViewModel.f82663b.postValue(dataModel);
        if (mainPageActiveViewModel.m89434z()) {
            return;
        }
        if ((z11 || mainPageActiveViewModel.f82669h.size() >= 20) && !(z11 && list != null && list.isEmpty())) {
            return;
        }
        mainPageActiveViewModel.m89423o(true);
    }

    /* renamed from: B */
    public void m89410B(MainPageActiveListFragment.Params params) {
        this.f82671j = params;
    }

    /* renamed from: D */
    public final LiveData<List<MainActiveData>> m89412D(ActiveListData data) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        final ArrayList arrayList = new ArrayList();
        if (data != null && data.getList() != null) {
            Iterator<Resource> it = data.getList().iterator();
            while (it.hasNext()) {
                arrayList.add(new MainActiveData(it.next()));
            }
        }
        if (arrayList.isEmpty()) {
            mutableLiveData.postValue(arrayList);
            return mutableLiveData;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: bn.c
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return MainPageActiveViewModel.m89407c(this.f3221a, arrayList);
            }
        }).mo31205b(new C22418a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: i */
    public final MainActiveTab m89417i() {
        MainActiveTab mainActiveTab = new MainActiveTab("100000013", "热门帖子");
        mainActiveTab.setId(f82661l);
        return mainActiveTab;
    }

    /* renamed from: j */
    public void m89418j(MainActiveData activeData) {
        if (this.f82669h.remove(activeData)) {
            this.f82664c.postValue(Boolean.TRUE);
        }
    }

    /* renamed from: l */
    public final boolean m89420l(List<MainActiveTab> labelList) {
        if (labelList == null || labelList.isEmpty() || m89409A()) {
            return false;
        }
        Iterator<MainActiveTab> it = labelList.iterator();
        while (it.hasNext()) {
            if ("1".equals(it.next().getId())) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public final boolean m89421m(List<MainActiveTab> labelList) {
        if (labelList == null || labelList.isEmpty()) {
            return false;
        }
        Iterator<MainActiveTab> it = labelList.iterator();
        while (it.hasNext()) {
            if ("1".equals(it.next().getId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public MainActiveData m89422n(int position) {
        if (position < 0 || position >= this.f82669h.size()) {
            return null;
        }
        return this.f82669h.get(position);
    }

    /* renamed from: o */
    public void m89423o(final boolean isLoadMore) {
        if (!isLoadMore && m89434z()) {
            this.f82665d = -1L;
            this.f82666e = 0L;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        MainPageActiveListFragment.Params params = this.f82671j;
        final LiveData<C32518b<DataModel<ActiveListData>>> liveDataM89398e = C22417a.m89395b().m89398e(puid, params != null ? params.lableId : "", 20, this.f82665d);
        this.f82663b.addSource(liveDataM89398e, new Observer() { // from class: bn.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageActiveViewModel.m89405a(this.f3223a, liveDataM89398e, isLoadMore, (C32518b) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.f82665d = 0L;
    }

    /* renamed from: p */
    public LiveData<List<MainActiveTab>> m89424p() {
        return this.f82662a;
    }

    /* renamed from: r */
    public List<MainActiveData> m89426r() {
        return this.f82669h;
    }

    /* renamed from: s */
    public LiveData<DataModel<List<MainActiveData>>> m89427s() {
        return this.f82663b;
    }

    /* renamed from: t */
    public LiveData<Boolean> m89428t() {
        return this.f82664c;
    }

    /* renamed from: u */
    public int m89429u() {
        return this.f82670i;
    }

    /* renamed from: v */
    public void m89430v(List<String> courseList) {
        MainPageActiveListFragment.Params params = this.f82671j;
        String str = params != null ? params.cataid : "";
        if (("0".equals(str) || "100000034".equals(str)) && m89411C(this.f82669h, courseList)) {
            this.f82664c.postValue(Boolean.TRUE);
        }
    }

    /* renamed from: w */
    public boolean m89431w() {
        return this.f82667f == 0;
    }

    /* renamed from: x */
    public boolean m89432x() {
        return this.f82667f == 2;
    }

    /* renamed from: z */
    public boolean m89434z() {
        return this.f82666e == 1;
    }

    public MainPageActiveViewModel(@NonNull Application application) {
        super(application);
        this.f82662a = new MediatorLiveData<>();
        this.f82663b = new MediatorLiveData<>();
        this.f82664c = new MutableLiveData<>();
        this.f82665d = -1L;
        this.f82668g = new ArrayList();
        this.f82669h = new ArrayList();
        this.f82670i = C6515e.m23597b(C6515e.m23600e(application)).getHeight() * 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m89405a(final MainPageActiveViewModel mainPageActiveViewModel, LiveData liveData, final boolean z11, C32518b c32518b) {
        T t11;
        mainPageActiveViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        mainPageActiveViewModel.f82663b.removeSource(liveData);
        final DataModel<List<MainActiveData>> dataModel = new DataModel<>();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
            dataModel.setResult(1);
            ActiveListData activeListData = (ActiveListData) ((DataModel) c32518b.f125855c).getData();
            if (activeListData != null) {
                mainPageActiveViewModel.f82666e = activeListData.getLastPage();
                mainPageActiveViewModel.f82665d = activeListData.getLastValue();
                final LiveData<List<MainActiveData>> liveDataM89412D = mainPageActiveViewModel.m89412D(activeListData);
                mainPageActiveViewModel.f82663b.addSource(liveDataM89412D, new Observer() { // from class: bn.a
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        MainPageActiveViewModel.m89406b(this.f3216a, liveDataM89412D, z11, dataModel, (List) obj);
                    }
                });
                return;
            }
        }
        mainPageActiveViewModel.f82663b.postValue(dataModel);
    }

    /* renamed from: c */
    public static /* synthetic */ List m89407c(MainPageActiveViewModel mainPageActiveViewModel, List list) {
        mainPageActiveViewModel.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            MainActiveData mainActiveData = (MainActiveData) it.next();
            Resource resource = mainActiveData.getResource();
            if (resource != null) {
                Object contents = resource.getContents();
                if (contents instanceof ResXyCourse) {
                    arrayList.add(mainActiveData);
                } else if ((contents instanceof Group) || (contents instanceof AppInfo) || (contents instanceof BookWeb)) {
                    z11 = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            mainPageActiveViewModel.m89411C(arrayList, CourseStateManager.m89269d().m89271e());
        }
        if (z11) {
            mainPageActiveViewModel.m89419k(list);
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m89408d(MainPageActiveViewModel mainPageActiveViewModel, C32518b c32518b) {
        T t11;
        mainPageActiveViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        mainPageActiveViewModel.f82667f = 0;
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
            mainPageActiveViewModel.f82667f = 2;
            mainPageActiveViewModel.f82668g.clear();
            if (((DataModel) c32518b.f125855c).getData() != null) {
                mainPageActiveViewModel.f82668g.addAll((Collection) ((DataModel) c32518b.f125855c).getData());
                ArrayList arrayList = new ArrayList(mainPageActiveViewModel.f82668g);
                if (mainPageActiveViewModel.m89420l(arrayList)) {
                    mainPageActiveViewModel.m89414f(arrayList, 0);
                } else {
                    mainPageActiveViewModel.m89414f(arrayList, 1);
                }
                mainPageActiveViewModel.f82662a.postValue(arrayList);
                return;
            }
            mainPageActiveViewModel.f82662a.postValue(new ArrayList());
            return;
        }
        mainPageActiveViewModel.f82662a.postValue(null);
    }

    /* renamed from: A */
    public final boolean m89409A() {
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        UserConfig userConfig = AccountManager.m97946E().m97969F().getUserConfig();
        if (userConfig != null && userConfig.getRecommend() != null && userConfig.getRecommend().getAll() != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: C */
    public final boolean m89411C(List<MainActiveData> list, List<String> list2) {
        try {
            boolean zIsEmpty = list2.isEmpty();
            for (MainActiveData mainActiveData : list) {
                if (mainActiveData.getResource().getContents() instanceof ResXyCourse) {
                    if (zIsEmpty) {
                        mainActiveData.setState(((ResXyCourse) mainActiveData.getResource().getContents()).isJoin() ? 1 : 0);
                    } else {
                        mainActiveData.setState(list2.contains(mainActiveData.getResource().getKey()) ? 1 : 0);
                    }
                }
            }
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: e */
    public LiveData<Integer> m89413e(Resource resource) {
        ResourceLog resourceLogM82051q = C20740h.m82051q(getApplication(), resource);
        if (resourceLogM82051q == null) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.postValue(0);
            return mutableLiveData;
        }
        return C37487b0.m154230T().m154258B(getApplication(), resourceLogM82051q);
    }

    /* renamed from: f */
    public final void m89414f(List<MainActiveTab> tabList, int position) {
        if (!tabList.isEmpty()) {
            tabList.add(position, m89417i());
        }
    }

    /* renamed from: g */
    public LiveData<C32518b<String>> m89415g(Resource resource) {
        ResourceLog resourceLogM82051q = C20740h.m82051q(getApplication(), resource);
        if (resourceLogM82051q == null) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.postValue(C32518b.m132367b(null, ""));
            return mutableLiveData;
        }
        return C37495f0.m154285o().m154291f(resourceLogM82051q);
    }

    /* renamed from: h */
    public void m89416h(List<MainActiveTab> oldList) {
        if (m89432x() && oldList != null) {
            boolean zM89421m = m89421m(oldList);
            boolean zM89409A = m89409A();
            if (zM89409A != zM89421m) {
                ArrayList arrayList = new ArrayList(this.f82668g);
                if (zM89409A) {
                    m89414f(arrayList, 1);
                    this.f82662a.postValue(arrayList);
                } else if (m89420l(arrayList)) {
                    m89414f(arrayList, 0);
                    this.f82662a.postValue(arrayList);
                }
            }
        }
    }

    /* renamed from: k */
    public final void m89419k(List<MainActiveData> activeDataList) {
        List<ResourceLog> listM154275S = C37487b0.m154230T().m154275S(getApplication(), -1);
        if (listM154275S != null && !listM154275S.isEmpty()) {
            Iterator<MainActiveData> it = activeDataList.iterator();
            while (it.hasNext()) {
                Resource resource = it.next().getResource();
                if (resource != null && ((resource.getContents() instanceof Group) || (resource.getContents() instanceof AppInfo) || (resource.getContents() instanceof BookWeb))) {
                    if (m89433y(listM154275S, resource)) {
                        it.remove();
                    }
                }
            }
        }
    }

    /* renamed from: q */
    public void m89425q(String cataid) {
        this.f82662a.addSource(C22417a.m89395b().m89401h(cataid, AccountManager.m97946E().m97969F().getPuid()), new Observer() { // from class: bn.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageActiveViewModel.m89408d(this.f3220a, (C32518b) obj);
            }
        });
    }

    /* renamed from: y */
    public final boolean m89433y(List<ResourceLog> commonList, Resource resource) {
        for (ResourceLog resourceLog : commonList) {
            if (resource.getCataid().equals(resourceLog.getCataid()) && resource.getKey().equals(resourceLog.getKey())) {
                return true;
            }
        }
        return false;
    }
}
