package com.chaoxing.mobile.study.home.mainpage2.video.viewmodel;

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
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.webkit.layer.data.VideoData;
import com.fanzhou.loader.Result;
import de.C32518b;
import eu.C32903a;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoListViewModel extends AndroidViewModel {

    /* renamed from: c */
    public static final int f83073c = 27;

    /* renamed from: d */
    public static final int f83074d = 20;

    /* renamed from: a */
    public int f83075a;

    /* renamed from: b */
    public long f83076b;

    /* renamed from: d */
    public LiveData<Result<List<VideoItem>>> m89937d(String otherPuid) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C22514a.m89906d().m89911f(AccountManager.m97946E().m97969F().getPuid(), otherPuid, 27, 20, this.f83076b), new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ZhiVideoListViewModel.m89936c(this.f83081a, mediatorLiveData, (DataModel) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: e */
    public LiveData<Result<List<VideoItem>>> m89938e() {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C22514a.m89906d().m89913h(AccountManager.m97946E().m97969F().getPuid(), MainZhiVideoFragment.f82983s, 27, 20, this.f83076b), new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ZhiVideoListViewModel.m89934a(this.f83083a, mediatorLiveData, (DataModel) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: f */
    public LiveData<Result<List<VideoItem>>> m89939f(String bbsId, String labelUuid) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C22514a.m89906d().m89912g(AccountManager.m97946E().m97969F().getPuid(), bbsId, labelUuid, 27, 20, this.f83076b), new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ZhiVideoListViewModel.m89935b(this.f83085a, mediatorLiveData, (DataModel) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: h */
    public boolean m89941h() {
        return this.f83075a == 1;
    }

    public ZhiVideoListViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public static /* synthetic */ void m89934a(ZhiVideoListViewModel zhiVideoListViewModel, MediatorLiveData mediatorLiveData, DataModel dataModel) {
        zhiVideoListViewModel.getClass();
        if (dataModel != null && dataModel.getResult() == 1) {
            Result result = new Result();
            result.setResult(dataModel.getResult());
            VideoListData videoListData = (VideoListData) dataModel.getData();
            if (videoListData != null) {
                zhiVideoListViewModel.f83075a = videoListData.getLastPage();
                zhiVideoListViewModel.f83076b = videoListData.getLastValue();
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

    /* renamed from: b */
    public static /* synthetic */ void m89935b(ZhiVideoListViewModel zhiVideoListViewModel, MediatorLiveData mediatorLiveData, DataModel dataModel) {
        zhiVideoListViewModel.getClass();
        if (dataModel != null && dataModel.getResult() == 1) {
            Result result = new Result();
            result.setResult(dataModel.getResult());
            VideoListData videoListData = (VideoListData) dataModel.getData();
            if (videoListData != null) {
                zhiVideoListViewModel.f83075a = videoListData.getLastPage();
                zhiVideoListViewModel.f83076b = videoListData.getLastValue();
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

    /* renamed from: c */
    public static /* synthetic */ void m89936c(ZhiVideoListViewModel zhiVideoListViewModel, MediatorLiveData mediatorLiveData, DataModel dataModel) {
        zhiVideoListViewModel.getClass();
        if (dataModel != null && dataModel.getResult() == 1) {
            Result result = new Result();
            result.setResult(dataModel.getResult());
            VideoListData videoListData = (VideoListData) dataModel.getData();
            if (videoListData != null) {
                zhiVideoListViewModel.f83075a = videoListData.getLastPage();
                zhiVideoListViewModel.f83076b = videoListData.getLastValue();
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

    /* renamed from: g */
    public LiveData<VideoData> m89940g(String objectId2) {
        return C32903a.m133756g().m133763l(objectId2, "");
    }

    /* renamed from: i */
    public LiveData<C32518b<String>> m89942i(String uuid) {
        return C22514a.m89906d().m89917n(AccountManager.m97946E().m97969F().getPuid(), uuid, 1, 1);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
