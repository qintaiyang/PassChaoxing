package p744lj;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.login.model.ResponseStatus;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.SimpleData;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.util.List;
import okhttp3.MultipartBody;
import p047bk.C2986a;
import p1157zh.InterfaceC41940a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lj.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C37471e {
    /* renamed from: d */
    public LiveData<C32518b<ResponseStatus<List<UserUnitClass>>>> m153997d(String puid) {
        return ((InterfaceC37470d) C32535s.m132434f("https://uc1-ans.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153986f(String.format("https://uc1-ans.chaoxing.com/apis/user/getpersonbyuserid?userid=%s", puid));
    }

    /* renamed from: a */
    public LiveData<C32518b<ResponseResult<String>>> m153994a(String uid, String puid) {
        return ((InterfaceC37470d) C32535s.m132434f("https://apps.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153989i(uid, puid);
    }

    /* renamed from: b */
    public LiveData<C32518b<ResponseResult>> m153995b(MultipartBody params) {
        return ((InterfaceC37470d) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153981a(params);
    }

    /* renamed from: c */
    public LiveData<C32518b<ResponseResult<ListData<Group>>>> m153996c(String myPuid, String puid, int type, int curPage, int pageSize) {
        return ((InterfaceC37470d) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC37470d.class)).m153988h(myPuid, puid, type, curPage, pageSize);
    }

    /* renamed from: e */
    public LiveData<C32518b<TMsg<UserProfile>>> m153998e(String myPuid, String puid, String uid) {
        return ((InterfaceC37470d) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153983c(myPuid, puid, uid);
    }

    /* renamed from: f */
    public LiveData<C32518b<ResponseResult<UserUnit>>> m153999f(String puid, String myPuid) {
        return ((InterfaceC37470d) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153991k(puid, myPuid);
    }

    /* renamed from: g */
    public LiveData<C32518b<SimpleData>> m154000g(String puid, String circleId, String type) {
        return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169717h(puid, circleId, type);
    }

    /* renamed from: h */
    public LiveData<C32518b<SimpleData>> m154001h(String puid, String bbsid, String type) {
        return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169725p(puid, bbsid, type);
    }

    /* renamed from: i */
    public LiveData<C32518b<ResponseResult<AttentionState>>> m154002i(String followedUid, String followedPuid) {
        return ((InterfaceC37470d) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153987g(followedUid, followedPuid);
    }

    /* renamed from: j */
    public LiveData<C32518b<SimpleData>> m154003j(String puid, String circleId) {
        return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169706C(puid, circleId);
    }

    /* renamed from: l */
    public LiveData<C32518b<ResponseResult<ListData<PersonGroup>>>> m154005l(MultipartBody params) {
        return ((InterfaceC37470d) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153985e(params);
    }

    /* renamed from: m */
    public LiveData<C32518b<TMsg<String>>> m154006m(String puid, String psuids, String status) {
        return ((InterfaceC37470d) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC37470d.class)).m153984d(puid, psuids, status);
    }

    /* renamed from: n */
    public LiveData<C32518b<ResponseResult>> m154007n(String puid, String fpuid, String banState) {
        return ((InterfaceC37470d) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37470d.class)).m153990j(puid, fpuid, banState);
    }

    /* renamed from: k */
    public LiveData<C32518b<SimpleData>> m154004k(String puid, String circleId, String bbsid) {
        if (C33960f.m137127c(bbsid)) {
            return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169718i(puid, circleId);
        }
        return ((InterfaceC41940a) C32535s.m132434f(C2986a.f3179e).m160426g(InterfaceC41940a.class)).m169722m(puid, bbsid);
    }
}
