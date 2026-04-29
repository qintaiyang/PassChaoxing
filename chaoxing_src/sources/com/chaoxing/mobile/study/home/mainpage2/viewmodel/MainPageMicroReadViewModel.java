package com.chaoxing.mobile.study.home.mainpage2.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelData;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage.bean.RefreshData;
import com.chaoxing.mobile.study.home.mainpage.bean.ResponseData;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageMicroReadViewModel;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UserConfig;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;
import mn.C37788d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageMicroReadViewModel extends AndroidViewModel {

    /* renamed from: d */
    public static final String f83265d = "sp_mainpage_page";

    /* renamed from: a */
    public MediatorLiveData<List<ChannelItem>> f83266a;

    /* renamed from: b */
    public MediatorLiveData<List<ChannelItem>> f83267b;

    /* renamed from: c */
    public ChannelData f83268c;

    /* renamed from: a */
    public static /* synthetic */ void m90163a(MainPageMicroReadViewModel mainPageMicroReadViewModel, LiveData liveData, ChannelData channelData) {
        mainPageMicroReadViewModel.f83267b.removeSource(liveData);
        List<ChannelItem> listM90170g = (channelData == null || channelData.getSubscribed() == null || channelData.getSubscribed().isEmpty()) ? null : mainPageMicroReadViewModel.m90170g(channelData.getSubscribed());
        if (listM90170g == null || listM90170g.isEmpty()) {
            listM90170g = new ArrayList<>();
            if (mainPageMicroReadViewModel.m90167o()) {
                listM90170g.add(mainPageMicroReadViewModel.m90169f());
            }
        }
        mainPageMicroReadViewModel.f83267b.postValue(listM90170g);
    }

    /* renamed from: c */
    public static /* synthetic */ void m90165c(MainPageMicroReadViewModel mainPageMicroReadViewModel, LiveData liveData, boolean z11, List list, ChannelData channelData) {
        mainPageMicroReadViewModel.f83266a.removeSource(liveData);
        List<ChannelItem> listM90170g = (channelData == null || channelData.getSubscribed() == null || channelData.getSubscribed().isEmpty()) ? null : mainPageMicroReadViewModel.m90170g(channelData.getSubscribed());
        if (listM90170g == null || listM90170g.isEmpty()) {
            listM90170g = new ArrayList<>();
            if (z11) {
                listM90170g.add(mainPageMicroReadViewModel.m90169f());
            }
        }
        if (list.size() != listM90170g.size()) {
            mainPageMicroReadViewModel.f83266a.postValue(listM90170g);
        }
    }

    /* renamed from: f */
    public final ChannelItem m90169f() {
        return new ChannelItem(0, "推荐");
    }

    /* renamed from: g */
    public final List<ChannelItem> m90170g(List<ChannelItem> channelList) {
        if (channelList == null || channelList.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(channelList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ChannelItem channelItem = (ChannelItem) it.next();
            if (channelItem.getId() == -1) {
                it.remove();
            } else if (channelItem.getId() == 0) {
                channelItem.setChannel("推荐");
                if (!m90167o()) {
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public final boolean m90171h(List<ChannelItem> channelList) {
        if (channelList == null) {
            return false;
        }
        ListIterator<ChannelItem> listIterator = channelList.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next().getId() == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public ChannelData m90172i() {
        return this.f83268c;
    }

    /* renamed from: j */
    public LiveData<List<ChannelItem>> m90173j() {
        return this.f83266a;
    }

    /* renamed from: l */
    public LiveData<List<ChannelItem>> m90175l() {
        return this.f83267b;
    }

    /* renamed from: n */
    public LiveData<Boolean> m90177n() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final String puid = AccountManager.m97946E().m97969F().getPuid();
        mediatorLiveData.addSource(C22350b.m89056g().m89071q(puid), new Observer() { // from class: xn.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageMicroReadViewModel.m90166d(puid, mediatorLiveData, (C32518b) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: p */
    public void m90178p(List<ChannelItem> oldList, List<ChannelItem> changeList) {
        if (oldList == null || changeList == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(oldList);
        ArrayList arrayList2 = new ArrayList();
        Iterator<ChannelItem> it = changeList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(it.next().getId()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (arrayList2.contains(Integer.valueOf(((ChannelItem) it2.next()).getId()))) {
                it2.remove();
            }
        }
        arrayList.addAll(changeList);
        this.f83266a.postValue(arrayList);
    }

    public MainPageMicroReadViewModel(@NonNull Application application) {
        super(application);
        this.f83266a = new MediatorLiveData<>();
        this.f83267b = new MediatorLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m90164b(MainPageMicroReadViewModel mainPageMicroReadViewModel, LiveData liveData, String str, C32518b c32518b) {
        List<ChannelItem> arrayList;
        T t11;
        mainPageMicroReadViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        mainPageMicroReadViewModel.f83266a.removeSource(liveData);
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((ResponseData) t11).isStatus()) {
            ChannelData channelData = (ChannelData) ((ResponseData) c32518b.f125855c).getData();
            mainPageMicroReadViewModel.f83268c = channelData;
            if (channelData != null && channelData.getSubscribed() != null && !channelData.getSubscribed().isEmpty()) {
                arrayList = mainPageMicroReadViewModel.m90170g(channelData.getSubscribed());
                C37788d.m155444e().m155447g(str, channelData);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            arrayList = new ArrayList<>();
            if (mainPageMicroReadViewModel.m90167o()) {
                arrayList.add(mainPageMicroReadViewModel.m90169f());
            }
        }
        mainPageMicroReadViewModel.f83266a.postValue(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m90166d(String str, final MediatorLiveData mediatorLiveData, C32518b c32518b) {
        T t11;
        if (c32518b.m132375f()) {
            return;
        }
        if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((ResponseData) t11).isStatus()) {
            LiveData<Boolean> liveDataM155445d = C37788d.m155444e().m155445d(str, (RefreshData) ((ResponseData) c32518b.f125855c).getData());
            Objects.requireNonNull(mediatorLiveData);
            mediatorLiveData.addSource(liveDataM155445d, new Observer() { // from class: xn.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    mediatorLiveData.postValue((Boolean) obj);
                }
            });
            return;
        }
        mediatorLiveData.postValue(Boolean.FALSE);
    }

    /* renamed from: o */
    private boolean m90167o() {
        if (AccountManager.m97946E().m98012c0()) {
            return false;
        }
        UserConfig userConfig = AccountManager.m97946E().m97969F().getUserConfig();
        if (userConfig != null && userConfig.getRecommend() != null && userConfig.getRecommend().getAll() != 1) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public void m90168e(final List<ChannelItem> oldList) {
        final boolean zM90167o;
        if (!AccountManager.m97946E().m98012c0() && (zM90167o = m90167o()) != m90171h(oldList)) {
            final LiveData<ChannelData> liveDataM155446f = C37788d.m155444e().m155446f(AccountManager.m97946E().m97969F().getPuid());
            this.f83266a.addSource(liveDataM155446f, new Observer() { // from class: xn.c
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    MainPageMicroReadViewModel.m90165c(this.f150692a, liveDataM155446f, zM90167o, oldList, (ChannelData) obj);
                }
            });
        }
    }

    /* renamed from: k */
    public void m90174k() {
        final LiveData<ChannelData> liveDataM155446f = C37788d.m155444e().m155446f(AccountManager.m97946E().m97969F().getPuid());
        this.f83267b.addSource(liveDataM155446f, new Observer() { // from class: xn.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageMicroReadViewModel.m90163a(this.f150698a, liveDataM155446f, (ChannelData) obj);
            }
        });
    }

    /* renamed from: m */
    public void m90176m() {
        final String puid = AccountManager.m97946E().m97969F().getPuid();
        final LiveData<C32518b<ResponseData<ChannelData>>> liveDataM89061f = C22350b.m89056g().m89061f(puid);
        this.f83266a.addSource(liveDataM89061f, new Observer() { // from class: xn.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageMicroReadViewModel.m90164b(this.f150700a, liveDataM89061f, puid, (C32518b) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
