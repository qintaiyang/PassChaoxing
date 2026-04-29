package com.chaoxing.mobile.resource.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.attention.model.SharedData;
import com.chaoxing.mobile.resource.RecommendSubscripData;
import com.chaoxing.mobile.resource.SubscribePublicCnt;
import com.chaoxing.mobile.resource.TalentData;
import com.chaoxing.mobile.resource.bean.RecommendResourceList;
import com.chaoxing.mobile.resource.persistence.C21245k;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Data2;
import com.fanzhou.loader.Data3;
import com.fanzhou.loader.Result;
import de.C32518b;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceViewModel extends AndroidViewModel {
    /* renamed from: b */
    public LiveData<C32518b<Data3<RecommendSubscripData>>> m85328b(String courseId) {
        return C21245k.m83889e().m83892g(courseId, "mooc_courseId,subCount", "1");
    }

    public ResourceViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public LiveData<C32518b<Result<RecommendResourceList>>> m85327a(int page, int pageSize) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C21245k.m83889e().m83891f(puid, page, pageSize);
    }

    /* renamed from: c */
    public LiveData<C32518b<Data2<SharedData>>> m85329c(int page, int pageSize) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        String str = "";
        if (C33960f.m137127c(uid)) {
            uid = "";
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!C33960f.m137127c(puid)) {
            str = puid;
        }
        return C21245k.m83889e().m83893h(uid, str, page, pageSize);
    }

    /* renamed from: d */
    public LiveData<C32518b<Result<List<SubscribePublicCnt>>>> m85330d(String puids) {
        return C21245k.m83889e().m83894i(puids);
    }

    /* renamed from: e */
    public LiveData<C32518b<Data2<TalentData>>> m85331e(int page, int pageSize, int praiseStatus) {
        return C21245k.m83889e().m83895j(page, pageSize, praiseStatus);
    }
}
