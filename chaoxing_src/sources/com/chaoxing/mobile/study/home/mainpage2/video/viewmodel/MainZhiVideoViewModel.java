package com.chaoxing.mobile.study.home.mainpage2.video.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.study.home.mainpage2.video.MainZhiVideoFragment;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabel;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoLabelData;
import com.chaoxing.mobile.study.home.mainpage2.video.repository.C22514a;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainZhiVideoViewModel extends AndroidViewModel {

    /* renamed from: a */
    public MediatorLiveData<List<VideoLabel>> f83071a;

    /* renamed from: b */
    public List<VideoLabel> f83072b;

    /* renamed from: c */
    public void m89931c() {
        m89932d(0);
    }

    /* renamed from: b */
    public List<VideoLabel> m89930b() {
        return this.f83072b;
    }

    /* renamed from: e */
    public LiveData<List<VideoLabel>> m89933e() {
        return this.f83071a;
    }

    public MainZhiVideoViewModel(@NonNull Application application) {
        super(application);
        this.f83071a = new MediatorLiveData<>();
        this.f83072b = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ void m89929a(MainZhiVideoViewModel mainZhiVideoViewModel, LiveData liveData, C32518b c32518b) {
        T t11;
        mainZhiVideoViewModel.getClass();
        if (!c32518b.m132375f()) {
            mainZhiVideoViewModel.f83071a.removeSource(liveData);
            if (c32518b.m132376g() && (t11 = c32518b.f125855c) != 0 && ((DataModel) t11).getResult() == 1) {
                VideoLabelData videoLabelData = (VideoLabelData) ((DataModel) c32518b.f125855c).getData();
                mainZhiVideoViewModel.f83072b.clear();
                if (videoLabelData != null && videoLabelData.getList() != null) {
                    mainZhiVideoViewModel.f83072b.addAll(videoLabelData.getList());
                }
                mainZhiVideoViewModel.f83071a.postValue(mainZhiVideoViewModel.f83072b);
            }
        }
    }

    /* renamed from: d */
    public void m89932d(int getChild) {
        final LiveData<C32518b<DataModel<VideoLabelData>>> liveDataM89914i = C22514a.m89906d().m89914i(AccountManager.m97946E().m97969F().getPuid(), MainZhiVideoFragment.f82983s, 1, getChild);
        this.f83071a.addSource(liveDataM89914i, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.video.viewmodel.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainZhiVideoViewModel.m89929a(this.f83079a, liveDataM89914i, (C32518b) obj);
            }
        });
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
