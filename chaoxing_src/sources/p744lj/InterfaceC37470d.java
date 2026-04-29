package p744lj;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.login.model.ResponseStatus;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.main.Model.UserAuth;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.loader.ListData;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import java.util.List;
import okhttp3.MultipartBody;
import t80.InterfaceC40237a;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lj.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC37470d {

    /* renamed from: a */
    public static final String f138344a = "https://useryd.chaoxing.com/";

    /* renamed from: b */
    public static final String f138345b = "https://learn.chaoxing.com/";

    /* renamed from: c */
    public static final String f138346c = "https://apps.chaoxing.com/";

    /* renamed from: d */
    public static final String f138347d = "https://learn.chaoxing.com/";

    /* renamed from: e */
    public static final String f138348e = "https://uc1-ans.chaoxing.com/";

    @InterfaceC40251o("apis/user/updateAuthUser2")
    /* renamed from: a */
    LiveData<C32518b<ResponseResult>> m153981a(@InterfaceC40237a MultipartBody params);

    @InterfaceC40242f
    /* renamed from: b */
    LiveData<C32518b<ResponseResult>> m153982b(@InterfaceC40261y String url);

    @InterfaceC40242f("apis/user/getUser")
    /* renamed from: c */
    LiveData<C32518b<TMsg<UserProfile>>> m153983c(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("uid") String uid);

    @InterfaceC40242f("apis/user/updateShieldingUser")
    /* renamed from: d */
    LiveData<C32518b<TMsg<String>>> m153984d(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("psuids") String psuids, @InterfaceC40256t("status") String status);

    @InterfaceC40251o("apis/friend/updateUserFollowAlias")
    /* renamed from: e */
    LiveData<C32518b<ResponseResult<ListData<PersonGroup>>>> m153985e(@InterfaceC40237a MultipartBody param);

    @InterfaceC40242f
    /* renamed from: f */
    LiveData<C32518b<ResponseStatus<List<UserUnitClass>>>> m153986f(@InterfaceC40261y String url);

    @InterfaceC40242f("v2apis/friend/isFollower")
    /* renamed from: g */
    LiveData<C32518b<ResponseResult<AttentionState>>> m153987g(@InterfaceC40256t("followedUid") String followedUid, @InterfaceC40256t("followedPuid") String followedPuid);

    @InterfaceC40242f("apis/circle/getUserJoinCircles")
    /* renamed from: h */
    LiveData<C32518b<ResponseResult<ListData<Group>>>> m153988h(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("type") int type, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("apis/subscribe/isExistsSharedSubscribe.jspx")
    /* renamed from: i */
    LiveData<C32518b<ResponseResult<String>>> m153989i(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/user/updateAuthUser2")
    /* renamed from: j */
    LiveData<C32518b<ResponseResult>> m153990j(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fpuid") String fpuid, @InterfaceC40256t("sign_ban") String banState);

    @InterfaceC40242f("apis/school/getUserSchoolPrivacyConfig")
    /* renamed from: k */
    LiveData<C32518b<ResponseResult<UserUnit>>> m153991k(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("myPuid") String myPuid);

    @InterfaceC40242f("apis/user/getUser")
    /* renamed from: l */
    LiveData<C32518b<TMsg<UserAuth>>> m153992l(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("uid") String uid);

    @InterfaceC40251o("apis/report/addReportNew")
    /* renamed from: m */
    LiveData<C32518b<ResponseResult<String>>> m153993m(@InterfaceC40237a MultipartBody params);
}
