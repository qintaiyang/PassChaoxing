package com.chaoxing.mobile.study.home.mainpage2.microread.channel.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelItem;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelTypes;
import com.chaoxing.mobile.study.home.mainpage.bean.ResponseData;
import com.chaoxing.mobile.study.home.mainpage.viewmodel.C22350b;
import com.chaoxing.mobile.study.home.mainpage2.microread.channel.viewmodel.MicroReadChannelViewModel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroReadChannelViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<DataModel<List<ChannelItem>>> f82797a;

    /* renamed from: b */
    public ArrayList<ChannelItem> f82798b;

    /* renamed from: c */
    public ChannelTypes f82799c;

    /* renamed from: b */
    public final ChannelItem m89591b() {
        return new ChannelItem(Integer.MAX_VALUE, getApplication().getString(C25727R.string.sort));
    }

    /* renamed from: d */
    public List<ChannelItem> m89593d() {
        return this.f82798b;
    }

    /* renamed from: e */
    public LiveData<DataModel<List<ChannelItem>>> m89594e() {
        return this.f82797a;
    }

    /* renamed from: f */
    public ChannelTypes m89595f() {
        return this.f82799c;
    }

    /* renamed from: g */
    public void m89596g(List<ChannelItem> sortList) {
        if (sortList != null) {
            this.f82798b.clear();
            this.f82798b.addAll(sortList);
            ChannelTypes channelTypes = this.f82799c;
            if (channelTypes != null) {
                channelTypes.setChannels(sortList);
            }
            DataModel<List<ChannelItem>> dataModel = new DataModel<>();
            dataModel.setResult(1);
            ArrayList arrayList = new ArrayList(this.f82798b);
            if (arrayList.size() >= 2) {
                arrayList.add(m89591b());
            }
            dataModel.setData(arrayList);
            this.f82797a.postValue(dataModel);
        }
    }

    public MicroReadChannelViewModel(@NonNull Application application) {
        super(application);
        this.f82797a = new MediatorLiveData<>();
        this.f82798b = new ArrayList<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m89590a(MicroReadChannelViewModel microReadChannelViewModel, LiveData liveData, C32518b c32518b) {
        microReadChannelViewModel.getClass();
        if (c32518b.m132375f()) {
            return;
        }
        microReadChannelViewModel.f82797a.removeSource(liveData);
        DataModel<List<ChannelItem>> dataModel = new DataModel<>();
        if (c32518b.m132376g()) {
            T t11 = c32518b.f125855c;
            if (t11 != 0) {
                if (((ResponseData) t11).isStatus()) {
                    microReadChannelViewModel.f82799c = (ChannelTypes) ((ResponseData) c32518b.f125855c).getData();
                    microReadChannelViewModel.f82798b.clear();
                    ChannelTypes channelTypes = microReadChannelViewModel.f82799c;
                    if (channelTypes != null && channelTypes.getChannels() != null) {
                        microReadChannelViewModel.f82798b.addAll(microReadChannelViewModel.f82799c.getChannels());
                    }
                    dataModel.setResult(1);
                    ArrayList arrayList = new ArrayList(microReadChannelViewModel.f82798b);
                    if (arrayList.size() >= 2) {
                        arrayList.add(microReadChannelViewModel.m89591b());
                    }
                    dataModel.setData(arrayList);
                } else {
                    dataModel.setErrorMsg(((ResponseData) c32518b.f125855c).getMsg());
                }
            }
        } else if (c32518b.m132373d()) {
            dataModel.setErrorMsg(C41628a.m168537a(c32518b.f125856d));
        }
        microReadChannelViewModel.f82797a.postValue(dataModel);
    }

    /* renamed from: c */
    public void m89592c() {
        final LiveData<C32518b<ResponseData<ChannelTypes>>> liveDataM89060e = C22350b.m89056g().m89060e(AccountManager.m97946E().m97969F().getPuid());
        this.f82797a.addSource(liveDataM89060e, new Observer() { // from class: jn.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MicroReadChannelViewModel.m89590a(this.f132789a, liveDataM89060e, (C32518b) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
