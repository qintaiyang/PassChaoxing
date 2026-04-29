package com.chaoxing.mobile.study.home.mainpage2.active.viewmodel;

import ai.C0150c;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.ActiveListData;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainHotGroup;
import com.chaoxing.mobile.study.home.mainpage2.active.respository.C22417a;
import com.chaoxing.mobile.study.home.mainpage2.active.viewmodel.MainPageHotViewModel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageHotViewModel extends AndroidViewModel {

    /* renamed from: g */
    public static final int f82674g = 20;

    /* renamed from: a */
    public MediatorLiveData<DataModel<List<Resource>>> f82675a;

    /* renamed from: b */
    public MediatorLiveData<Boolean> f82676b;

    /* renamed from: c */
    public int f82677c;

    /* renamed from: d */
    public long f82678d;

    /* renamed from: e */
    public long f82679e;

    /* renamed from: f */
    public List<Resource> f82680f;

    /* renamed from: l */
    public final boolean m89447l(List<Resource> resourceList, List<String> praiseTopicList) {
        Topic showHotTopic;
        if (praiseTopicList == null || praiseTopicList.isEmpty()) {
            return false;
        }
        boolean z11 = false;
        for (Resource resource : resourceList) {
            if ((resource.getContents() instanceof MainHotGroup) && (showHotTopic = ((MainHotGroup) resource.getContents()).getShowHotTopic()) != null) {
                if (praiseTopicList.contains(showHotTopic.getId() + "")) {
                    z11 = true;
                    showHotTopic.setIsPraise(1);
                } else {
                    showHotTopic.setIsPraise(0);
                }
            }
        }
        return z11;
    }

    /* renamed from: d */
    public void m89439d(final boolean isLoadMore) {
        if (!isLoadMore && m89445j()) {
            this.f82678d = -1L;
            this.f82679e = 0L;
        }
        final LiveData<C32518b<DataModel<ActiveListData>>> liveDataM89399f = C22417a.m89395b().m89399f(AccountManager.m97946E().m97969F().getPuid(), "100000013", 20, this.f82678d);
        this.f82675a.addSource(liveDataM89399f, new Observer() { // from class: bn.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageHotViewModel.m89436a(this.f3226a, liveDataM89399f, isLoadMore, (C32518b) obj);
            }
        });
    }

    /* renamed from: e */
    public LiveData<DataModel<List<Resource>>> m89440e() {
        return this.f82675a;
    }

    /* renamed from: f */
    public List<Resource> m89441f() {
        return this.f82680f;
    }

    /* renamed from: g */
    public void m89442g(final List<Resource> resources) {
        Topic showHotTopic;
        if (resources == null || resources.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resources) {
            if ((resource.getContents() instanceof MainHotGroup) && (showHotTopic = ((MainHotGroup) resource.getContents()).getShowHotTopic()) != null && C33960f.m137137m(showHotTopic.getUuid())) {
                arrayList.add(showHotTopic.getUuid());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        final LiveData<C32518b<DataModel<List<String>>>> liveDataM89400g = C22417a.m89395b().m89400g(AccountManager.m97946E().m97969F().getPuid(), arrayList);
        this.f82676b.addSource(liveDataM89400g, new Observer() { // from class: bn.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageHotViewModel.m89437b(this.f3229a, liveDataM89400g, resources, (C32518b) obj);
            }
        });
    }

    /* renamed from: h */
    public LiveData<Boolean> m89443h() {
        return this.f82676b;
    }

    /* renamed from: i */
    public int m89444i() {
        return this.f82677c;
    }

    /* renamed from: j */
    public boolean m89445j() {
        return this.f82679e == 1;
    }

    public MainPageHotViewModel(@NonNull Application application) {
        super(application);
        this.f82675a = new MediatorLiveData<>();
        this.f82676b = new MediatorLiveData<>();
        this.f82678d = -1L;
        this.f82680f = new ArrayList();
        this.f82677c = C6515e.m23597b(C6515e.m23600e(application)).getHeight() * 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m89436a(MainPageHotViewModel mainPageHotViewModel, LiveData liveData, boolean z11, C32518b c32518b) {
        T t11;
        mainPageHotViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        mainPageHotViewModel.f82675a.removeSource(liveData);
        DataModel<List<Resource>> dataModel = new DataModel<>();
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
            dataModel.setResult(1);
            ActiveListData activeListData = (ActiveListData) ((DataModel) c32518b.f125855c).getData();
            if (activeListData != null) {
                mainPageHotViewModel.f82679e = activeListData.getLastPage();
                mainPageHotViewModel.f82678d = activeListData.getLastValue();
                dataModel.setData(activeListData.getList());
                if (!z11) {
                    mainPageHotViewModel.f82680f.clear();
                }
                if (activeListData.getList() != null) {
                    mainPageHotViewModel.f82680f.addAll(activeListData.getList());
                }
            }
        }
        mainPageHotViewModel.f82675a.postValue(dataModel);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ void m89437b(MainPageHotViewModel mainPageHotViewModel, LiveData liveData, List list, C32518b c32518b) {
        T t11;
        mainPageHotViewModel.getClass();
        if (!c32518b.m132375f()) {
            mainPageHotViewModel.f82676b.removeSource(liveData);
            if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
                mainPageHotViewModel.f82676b.setValue(Boolean.valueOf(mainPageHotViewModel.m89447l(list, (List) ((DataModel) c32518b.f125855c).getData())));
            }
        }
    }

    /* renamed from: c */
    public SourceData m89438c(Resource resource) {
        MainHotGroup mainHotGroup;
        Topic showHotTopic;
        if ((resource.getContents() instanceof MainHotGroup) && (showHotTopic = (mainHotGroup = (MainHotGroup) resource.getContents()).getShowHotTopic()) != null) {
            if (showHotTopic.getGroup() == null) {
                showHotTopic.setGroup(mainHotGroup);
            }
            Attachment attachmentM51853n = C13449m.m51853n(showHotTopic);
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(9);
            sourceData.setChatAttachment(attachmentM51853n);
            return sourceData;
        }
        return null;
    }

    /* renamed from: k */
    public LiveData<C32518b<Result>> m89446k(String uuid, boolean praise) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        if (praise) {
            return C0150c.m761m().m780t(uuid, puid);
        }
        return C0150c.m761m().m765d(uuid, puid);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
