package p1093xo;

import androidx.lifecycle.LiveData;
import bf.C2970w;
import com.chaoxing.mobile.user.bean.CourseRoles;
import com.chaoxing.mobile.user.bean.FollowStatus;
import com.chaoxing.mobile.user.bean.UnitList;
import com.chaoxing.mobile.user.bean.User;
import com.chaoxing.mobile.user.bean.UserGroup;
import com.chaoxing.study.common.httpclient.PagingList;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.common.httpclient.ResponseMsg;
import okhttp3.RequestBody;
import p678j9.C35109t;
import t80.InterfaceC40237a;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xo.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC41444a {

    /* renamed from: a */
    public static final String f150726a = "https://useryd.chaoxing.com/";

    /* renamed from: b */
    public static final String f150727b = "https://learn.chaoxing.com/";

    /* renamed from: c */
    public static final String f150728c = "https://uc1-ans.chaoxing.com/";

    /* renamed from: d */
    public static final String f150729d = "https://im.chaoxing.com/";

    /* renamed from: e */
    public static final String f150730e = "https://groupyd2.chaoxing.com/";

    @InterfaceC40242f("apis/user/updateShieldingUser")
    /* renamed from: a */
    LiveData<C35109t<ResponseMsg<String>>> m167766a(@InterfaceC40256t("puid") String str, @InterfaceC40256t("psuids") String str2, @InterfaceC40256t("status") int i11);

    @InterfaceC40242f("apis/fans/editFans")
    /* renamed from: b */
    LiveData<C35109t<ResponseData2<Void>>> m167767b(@InterfaceC40256t(C2970w.f3128i) String str, @InterfaceC40256t("ftuid") String str2, @InterfaceC40256t("type") int i11);

    @InterfaceC40242f("apis/user/getUser")
    /* renamed from: c */
    LiveData<C35109t<ResponseMsg<User>>> m167768c(@InterfaceC40256t("myPuid") String str, @InterfaceC40256t("puid") String str2, @InterfaceC40256t("uid") String str3);

    @InterfaceC40242f("v2apis/friend/isFollower")
    /* renamed from: d */
    LiveData<C35109t<ResponseData2<FollowStatus>>> m167769d(@InterfaceC40256t("followedPuid") String str, @InterfaceC40256t("followedUid") String str2);

    @InterfaceC40251o("apis/user/updateAuthUser2")
    /* renamed from: e */
    LiveData<C35109t<ResponseData2<Void>>> m167770e(@InterfaceC40237a RequestBody requestBody);

    @InterfaceC40242f("apis/user/updateAuthUser2")
    /* renamed from: f */
    LiveData<C35109t<ResponseData2<Void>>> m167771f(@InterfaceC40256t("puid") String str, @InterfaceC40256t("fpuid") String str2, @InterfaceC40256t("sign_ban") int i11);

    @InterfaceC40242f("apis/school/getUserSchoolPrivacyConfig")
    /* renamed from: g */
    LiveData<C35109t<ResponseData2<UnitList>>> m167772g(@InterfaceC40256t("myPuid") String str, @InterfaceC40256t("puid") String str2);

    @InterfaceC40242f("apis/fans/checkFans")
    /* renamed from: h */
    LiveData<C35109t<ResponseData2<String>>> m167773h(@InterfaceC40256t(C2970w.f3128i) String str, @InterfaceC40256t("ftuid") String str2);

    @InterfaceC40242f("apis/getRoleByTwoUid")
    /* renamed from: i */
    LiveData<C35109t<CourseRoles>> m167774i(@InterfaceC40256t("curUid") String str, @InterfaceC40256t("targetUid") String str2, @InterfaceC40256t("enc") String str3);

    @InterfaceC40251o("apis/friend/updateUserFollowAlias")
    /* renamed from: j */
    LiveData<C35109t<ResponseData2<PagingList<UserGroup>>>> m167775j(@InterfaceC40237a RequestBody requestBody);
}
