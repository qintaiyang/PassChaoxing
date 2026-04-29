package com.chaoxing.mobile.study.home.mainpage2.videocategory.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.mainpage2.video.MainZhiVideoFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoListData;
import com.chaoxing.mobile.study.home.mainpage2.video.repository.C22514a;
import com.chaoxing.mobile.study.home.mainpage2.videocategory.viewmodel.ZhiVideoHistoryViewModel;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoHistoryViewModel extends AndroidViewModel {

    /* renamed from: c */
    public static final int f83116c = 27;

    /* renamed from: d */
    public static final int f83117d = 20;

    /* renamed from: a */
    public int f83118a;

    /* renamed from: b */
    public long f83119b;

    /* renamed from: b */
    public LiveData<Result<List<VideoItem>>> m89968b() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C22514a.m89906d().m89913h(AccountManager.m97946E().m97969F().getPuid(), MainZhiVideoFragment.f82983s, 27, 20, this.f83119b), new Observer() { // from class: un.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ZhiVideoHistoryViewModel.m89967a(this.f147924a, mediatorLiveData, (DataModel) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: c */
    public boolean m89969c() {
        return this.f83118a == 1;
    }

    public ZhiVideoHistoryViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public static /* synthetic */ void m89967a(ZhiVideoHistoryViewModel zhiVideoHistoryViewModel, MediatorLiveData mediatorLiveData, DataModel dataModel) {
        zhiVideoHistoryViewModel.getClass();
        if (dataModel != null && dataModel.getResult() == 1) {
            Result result = new Result();
            result.setResult(dataModel.getResult());
            VideoListData videoListData = (VideoListData) dataModel.getData();
            if (videoListData != null) {
                zhiVideoHistoryViewModel.f83118a = videoListData.getLastPage();
                zhiVideoHistoryViewModel.f83119b = videoListData.getLastValue();
                result.setData(videoListData.getList());
            }
            mediatorLiveData.postValue(result);
            return;
        }
        Result result2 = new Result();
        if (dataModel != null) {
            result2.setMessage(dataModel.getErrorMsg());
        }
        mediatorLiveData.postValue(result2);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
