package com.chaoxing.mobile.group;

import ai.C0150c;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.module.MemberData;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.util.HashMap;
import java.util.Map;
import p047bk.C2989d;
import p1157zh.InterfaceC41941b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupViewModel extends AndroidViewModel {
    public GroupViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public LiveData<C32518b<TData<Group>>> m52148a(String bbsid, String puid) {
        return ((InterfaceC41941b) C32535s.m132430b().m135168c(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41941b.class)).m169804q0(puid, bbsid, 256, new HashMap());
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<MemberData<GroupMember>>>> m52149b(String circleId, String bbsid, String lastJoinTime, String lastId, int page, int pageSize) {
        return ((InterfaceC41941b) C32535s.m132430b().m135168c(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41941b.class)).m169780e0(bbsid, circleId, AccountManager.m97946E().m97969F().getPuid(), lastJoinTime, lastId, page, pageSize);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData>> m52150c(Map<String, Object> map, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132430b().m135168c(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41941b.class)).m169759O(map);
    }

    /* renamed from: d */
    public LiveData<C32518b<Result>> m52151d(String groupId) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (C33960f.m137127c(puid)) {
            puid = "";
        }
        return C0150c.m761m().m782v(puid, groupId);
    }

    /* renamed from: e */
    public LiveData<C32518b<TData>> m52152e(Map<String, Object> map, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132430b().m135168c(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41941b.class)).m169797n(map);
    }

    /* renamed from: f */
    public LiveData<C32518b<TData>> m52153f(Map<String, Object> map, String bbsid) {
        return ((InterfaceC41941b) C32535s.m132430b().m135168c(C2989d.m4505b().m4506a(bbsid)).m160426g(InterfaceC41941b.class)).m169805r(map);
    }
}
