package com.chaoxing.mobile.study.home.mainpage2.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.C21247q;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.study.home.config.C22119a;
import com.chaoxing.mobile.study.home.config.C22120b;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import com.chaoxing.mobile.study.home.config.bean.RecommendAdsData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeHelper;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.MainPageAttentionFragment;
import com.chaoxing.mobile.study.home.mainpage2.MainPageConfigManager;
import com.chaoxing.mobile.study.home.mainpage2.MainPageFindFragment;
import com.chaoxing.mobile.study.home.mainpage2.MainPageMicroReadFragment;
import com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment;
import com.chaoxing.mobile.study.home.mainpage2.MainPageUnitFragment;
import com.chaoxing.mobile.study.home.mainpage2.MainPageVideoWebFragment;
import com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveWebFragment;
import com.chaoxing.mobile.study.home.mainpage2.bean.MainPageConfig;
import com.chaoxing.mobile.study.home.mainpage2.bean.MainPageTab;
import com.chaoxing.mobile.study.home.mainpage2.school.SchoolSupplyStationFragment;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageViewModel;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import jm.C35165e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<RecommendAdsData> f83283a;

    /* renamed from: b */
    public final MediatorLiveData<Integer> f83284b;

    /* renamed from: c */
    public RecommendAdsData f83285c;

    /* renamed from: d */
    public MainPageConfig f83286d;

    /* renamed from: c */
    public void m90217c(Fragment fragment) {
        if (fragment instanceof MainPageRecordFragment) {
            C35165e.m139676m();
            return;
        }
        if (fragment instanceof MainPageAttentionFragment) {
            C35165e.m139669f();
            return;
        }
        if (fragment instanceof MainPageActiveWebFragment) {
            C35165e.m139668e();
        } else if (fragment instanceof MainPageMicroReadFragment) {
            C35165e.m139682s();
        } else if (fragment instanceof MainPageVideoWebFragment) {
            C35165e.m139681r();
        }
    }

    /* renamed from: d */
    public List<MainPageBaseFragment> m90218d(List<MainPageTab> tabList) {
        ArrayList arrayList = new ArrayList();
        ListIterator<MainPageTab> listIterator = tabList.listIterator();
        while (listIterator.hasNext()) {
            MainPageTab next = listIterator.next();
            if (MainPageConfigManager.m89126w(next)) {
                arrayList.add(MainPageRecordFragment.m89209V9());
            } else if (MainPageConfigManager.m89120q(next)) {
                arrayList.add(MainPageAttentionFragment.m89086A9());
            } else if (MainPageConfigManager.m89123t(next)) {
                arrayList.add(MainPageMicroReadFragment.m89171C9());
            } else if (MainPageConfigManager.m89128y(next)) {
                arrayList.add(MainPageVideoWebFragment.m89265s9());
            } else if (MainPageConfigManager.m89121r(next)) {
                arrayList.add(MainPageFindFragment.m89130s9());
            } else if (MainPageConfigManager.m89124u(next)) {
                arrayList.add(MainPageUnitFragment.m89260z9());
            } else if (MainPageConfigManager.m89125v(next)) {
                arrayList.add(new SchoolSupplyStationFragment());
            } else {
                listIterator.remove();
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public List<MainPageTab> m90219e() {
        List<MainPageTab> list;
        ArrayList arrayList = new ArrayList();
        MainPageConfig mainPageConfig = this.f83286d;
        if (mainPageConfig != null && (list = mainPageConfig.list) != null) {
            for (MainPageTab mainPageTab : list) {
                if (mainPageTab != null && mainPageTab.getDisplay() == 1 && !MainPageConfigManager.m89124u(mainPageTab)) {
                    mainPageTab.setInitialize(false);
                    mainPageTab.setShowToTop(false);
                    arrayList.add(mainPageTab);
                }
            }
        }
        if (arrayList.isEmpty()) {
            if (InviteCodeHelper.m88172E()) {
                arrayList.add(MainPageConfigManager.m89112i(1));
            } else {
                arrayList.add(MainPageConfigManager.m89114k(1));
            }
        }
        if ((arrayList.size() != 1 || !MainPageConfigManager.m89124u((MainPageTab) arrayList.get(0))) && !m90226l()) {
            arrayList.add(MainPageConfigManager.m89113j());
        }
        return arrayList;
    }

    /* renamed from: f */
    public BannerBean m90220f(int position) {
        List<BannerBean> list;
        RecommendAdsData recommendAdsData = this.f83285c;
        if (recommendAdsData == null || (list = recommendAdsData.bannerListV2) == null || position < 0 || position >= list.size()) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: g */
    public RecommendAdsData m90221g() {
        return this.f83285c;
    }

    /* renamed from: h */
    public LiveData<RecommendAdsData> m90222h() {
        return this.f83283a;
    }

    /* renamed from: i */
    public LiveData<Integer> m90223i() {
        return this.f83284b;
    }

    /* renamed from: j */
    public MainPageConfig m90224j() {
        return this.f83286d;
    }

    /* renamed from: k */
    public void m90225k(boolean loadCache) {
        RecommendAdsData recommendAdsDataM88101a;
        if (loadCache && (recommendAdsDataM88101a = C22119a.m88101a(getApplication())) != null) {
            this.f83285c = recommendAdsDataM88101a;
            this.f83283a.setValue(recommendAdsDataM88101a);
        }
        final LiveData<C32518b<RecommendAdsData>> liveDataM88109e = C22120b.m88105c().m88109e();
        this.f83283a.addSource(liveDataM88109e, new Observer() { // from class: xn.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageViewModel.m90215a(this.f150715a, liveDataM88109e, (C32518b) obj);
            }
        });
    }

    /* renamed from: m */
    public final boolean m90227m(List<MainPageTab> tabList) {
        if (tabList == null || tabList.isEmpty()) {
            return false;
        }
        return tabList.contains(MainPageConfigManager.m89113j());
    }

    /* renamed from: o */
    public void m90229o() {
        RecommendAdsData recommendAdsData = this.f83285c;
        if (recommendAdsData != null) {
            this.f83283a.postValue(recommendAdsData);
        }
    }

    /* renamed from: p */
    public void m90230p(MainPageConfig mainPageConfig) {
        this.f83286d = mainPageConfig;
    }

    public MainPageViewModel(@NonNull Application application) {
        super(application);
        this.f83283a = new MediatorLiveData<>();
        this.f83284b = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m90215a(MainPageViewModel mainPageViewModel, LiveData liveData, C32518b c32518b) {
        mainPageViewModel.getClass();
        if (!c32518b.m132375f()) {
            mainPageViewModel.f83283a.removeSource(liveData);
            if (c32518b.m132376g() && c32518b.f125855c != 0) {
                C22119a.m88103c(mainPageViewModel.getApplication(), (RecommendAdsData) c32518b.f125855c);
                RecommendAdsData recommendAdsData = (RecommendAdsData) c32518b.f125855c;
                mainPageViewModel.f83285c = recommendAdsData;
                mainPageViewModel.f83283a.setValue(recommendAdsData);
            }
        }
    }

    /* renamed from: b */
    public void m90216b(MainPageTab mainPageTab) {
        Resource resourceM83929k;
        if (MainPageConfigManager.m89123t(mainPageTab)) {
            resourceM83929k = C21247q.m83928j();
        } else if (MainPageConfigManager.m89128y(mainPageTab)) {
            resourceM83929k = C21247q.m83929k();
        } else {
            resourceM83929k = null;
        }
        if (resourceM83929k != null) {
            C20740h.m82046l().m82057k(getApplication(), resourceM83929k);
        }
    }

    /* renamed from: l */
    public final boolean m90226l() {
        if (AccountManager.m97946E().m98012c0() || AccountManager.m97946E().m97969F().getUserConfig().getNoHpXsqy() == 1 || ServiceAppConfig.getCurConfig().getNoHpXsqy() == 1) {
            return true;
        }
        return false;
    }

    /* renamed from: n */
    public void m90228n(List<MainPageTab> tabList) {
        int iM89122s;
        if (m90226l() != m90227m(tabList)) {
            iM89122s = 257;
        } else {
            iM89122s = MainPageConfigManager.m89122s(this.f83286d);
        }
        this.f83286d = MainPageConfigManager.m89116m();
        this.f83284b.postValue(Integer.valueOf(iM89122s));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
