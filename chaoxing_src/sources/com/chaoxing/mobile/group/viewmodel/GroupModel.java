package com.chaoxing.mobile.group.viewmodel;

import ai.C0148a;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.mobile.group.Group;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import de.C32518b;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupModel extends AndroidViewModel {

    /* renamed from: a */
    public final C0148a f56822a;

    /* renamed from: b */
    public MediatorLiveData<TData<Group>> f56823b;

    /* renamed from: a */
    public LiveData<C32518b<TData>> m61616a(String uuid, String url) {
        return this.f56822a.m758a(uuid, url);
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<Group>>> m61617b(String bbsid, String circleId, int mContentImgMaxW, Map<String, Object> paramMap) {
        if (paramMap == null) {
            paramMap = new HashMap<>();
        }
        if (C26117w.m106867s(bbsid)) {
            paramMap.put("circleId", circleId + "");
        }
        return this.f56822a.m759b(bbsid, mContentImgMaxW, paramMap);
    }

    /* renamed from: c */
    public MediatorLiveData<TData<Group>> m61618c() {
        return this.f56823b;
    }

    public GroupModel(@NonNull Application application) {
        super(application);
        this.f56823b = new MediatorLiveData<>();
        this.f56822a = C0148a.m757c();
    }
}
