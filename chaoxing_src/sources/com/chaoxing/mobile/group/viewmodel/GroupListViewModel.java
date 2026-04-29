package com.chaoxing.mobile.group.viewmodel;

import ai.C0150c;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Data2;
import com.fanzhou.loader.Result;
import de.C32518b;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupListViewModel extends AndroidViewModel {
    /* renamed from: j */
    public LiveData<C32518b<Result>> m61613j(String groupId, boolean isCreator, String bbsid) {
        if (isCreator) {
            String puid = AccountManager.m97946E().m97969F().getPuid();
            return C0150c.m761m().m782v(C33960f.m137127c(puid) ? "" : puid, groupId);
        }
        String uid = AccountManager.m97946E().m97969F().getUid();
        return C0150c.m761m().m781u(C33960f.m137127c(uid) ? "" : uid, groupId, bbsid);
    }

    public GroupListViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public LiveData<C32518b<Result>> m61604a(String groupId, int attention) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (C33960f.m137127c(uid)) {
            uid = "";
        }
        return C0150c.m761m().m762a(groupId, uid, attention);
    }

    /* renamed from: b */
    public LiveData<C32518b<Result>> m61605b(String circleId, int showActivity) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (C33960f.m137127c(uid)) {
            uid = "";
        }
        return C0150c.m761m().m764c(circleId, uid, showActivity);
    }

    /* renamed from: c */
    public LiveData<C32518b<Result>> m61606c(String groupId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m766e(puid, groupId, bbsid);
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m61607d(String id2) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m771j(puid, id2);
    }

    /* renamed from: e */
    public LiveData<C32518b<Data2<Group>>> m61608e(String kw2, int order, int page, int pageSize) {
        String str;
        String str2;
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (C33960f.m137127c(uid)) {
            str = "";
        } else {
            str = uid;
        }
        String fid = AccountManager.m97946E().m97969F().getFid();
        if (C33960f.m137127c(fid)) {
            str2 = "";
        } else {
            str2 = fid;
        }
        return C0150c.m761m().m773l(str, str2, kw2, order, page, pageSize);
    }

    /* renamed from: f */
    public LiveData<C32518b<Data2<DynamicDataInfo>>> m61609f(String url) {
        return C0150c.m761m().m774n(url);
    }

    /* renamed from: g */
    public LiveData<C32518b<Result>> m61610g(String groupId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m777q(puid, groupId, "1");
    }

    /* renamed from: h */
    public LiveData<C32518b<Result>> m61611h(String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m778r(puid, bbsid, "1");
    }

    /* renamed from: i */
    public LiveData<C32518b<Result>> m61612i(String uuid, boolean praise) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        if (praise) {
            return C0150c.m761m().m780t(uuid, puid);
        }
        return C0150c.m761m().m765d(uuid, puid);
    }

    /* renamed from: k */
    public LiveData<C32518b<Result>> m61614k(String groupId, String bbsid) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m784x(puid, groupId, bbsid);
    }

    /* renamed from: l */
    public LiveData<C32518b<Result>> m61615l(String id2, int top2) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (C33960f.m137127c(uid)) {
            uid = "";
        }
        return C0150c.m761m().m785y(uid, id2, top2);
    }
}
