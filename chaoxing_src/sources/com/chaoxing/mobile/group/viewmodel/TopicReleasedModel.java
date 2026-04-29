package com.chaoxing.mobile.group.viewmodel;

import ai.C0153f;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.group.participate.TopicListLong;
import com.chaoxing.mobile.group.participate.ireply.TopicListReply;
import com.chaoxing.mobile.group.participate.replyme.TopicListReplyMe;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicReleasedModel extends AndroidViewModel {

    /* renamed from: a */
    public final C0153f f56835a;

    /* renamed from: b */
    public MediatorLiveData<Result> f56836b;

    /* renamed from: a */
    public LiveData<C32518b<TData<TopicListReply>>> m61707a(String uid, int maxW, String bbsid, String mLastValue) {
        return this.f56835a.m869b(uid, maxW, bbsid, mLastValue);
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<TopicListReplyMe>>> m61708b(String puid, String bbsid, long mLastValue) {
        return this.f56835a.m870c(puid, bbsid, mLastValue);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<TopicListLong>>> m61709c(String puid, String bbsid) {
        return this.f56835a.m871d(puid, bbsid);
    }

    public TopicReleasedModel(@NonNull Application application) {
        super(application);
        this.f56836b = new MediatorLiveData<>();
        this.f56835a = C0153f.m868a();
    }
}
