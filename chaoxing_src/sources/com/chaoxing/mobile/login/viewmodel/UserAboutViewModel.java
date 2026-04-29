package com.chaoxing.mobile.login.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import ie.C33960f;
import okhttp3.MultipartBody;
import p744lj.C37471e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UserAboutViewModel extends AndroidViewModel {

    /* renamed from: b */
    public static final int f60009b = 1;

    /* renamed from: c */
    public static final int f60010c = 2;

    /* renamed from: d */
    public static final int f60011d = 20;

    /* renamed from: a */
    public C37471e f60012a;

    /* renamed from: a */
    public LiveData<C32518b<ResponseResult<String>>> m65294a(String uid, String puid) {
        return this.f60012a.m153994a(uid, puid);
    }

    /* renamed from: b */
    public LiveData<C32518b<ResponseResult>> m65295b(MultipartBody body) {
        return this.f60012a.m153995b(body);
    }

    /* renamed from: f */
    public LiveData<C32518b<ResponseResult<AttentionState>>> m65299f(String followedUid, String followedPuid) {
        return this.f60012a.m154002i(followedUid, followedPuid);
    }

    /* renamed from: h */
    public LiveData<C32518b<ResponseResult<ListData<PersonGroup>>>> m65301h(MultipartBody params) {
        return this.f60012a.m154005l(params);
    }

    public UserAboutViewModel(@NonNull Application application) {
        super(application);
        this.f60012a = new C37471e();
    }

    /* renamed from: c */
    public LiveData<C32518b<ResponseResult<ListData<Group>>>> m65296c(String puid, int page) {
        return this.f60012a.m153996c(AccountManager.m97946E().m97969F().getPuid(), puid, 2, page, 20);
    }

    /* renamed from: d */
    public LiveData<C32518b<ResponseResult<ListData<Group>>>> m65297d(String puid, int page) {
        return this.f60012a.m153996c(AccountManager.m97946E().m97969F().getPuid(), puid, 1, page, 20);
    }

    /* renamed from: e */
    public LiveData<C32518b<SimpleData>> m65298e(Group group) {
        String bbsid;
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (group != null && !TextUtils.isEmpty(group.getBbsid())) {
            bbsid = group.getBbsid();
        } else {
            bbsid = "";
        }
        if (C33960f.m137127c(bbsid)) {
            return this.f60012a.m154000g(puid, group.getId(), "1");
        }
        return this.f60012a.m154001h(puid, bbsid, "1");
    }

    /* renamed from: g */
    public LiveData<C32518b<SimpleData>> m65300g(Group group) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (group.getGroupAuth().getDismiss() == 1) {
            return this.f60012a.m154003j(puid, group.getId());
        }
        return this.f60012a.m154004k(puid, group.getId(), group.getBbsid());
    }

    /* renamed from: i */
    public LiveData<C32518b<TMsg<String>>> m65302i(String psuids, String status) {
        return this.f60012a.m154006m(AccountManager.m97946E().m97969F().getPuid(), psuids, status);
    }
}
