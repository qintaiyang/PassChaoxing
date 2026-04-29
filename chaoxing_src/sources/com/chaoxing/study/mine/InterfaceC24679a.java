package com.chaoxing.study.mine;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.model.AttentionState;
import com.chaoxing.mobile.login.model.UserUnitClass;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.UserUnit;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.resource.C21091c;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.bean.TContactDataList;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TMsg;
import com.huawei.hms.push.constant.RemoteMessageConst;
import de.C32518b;
import java.util.List;
import okhttp3.MultipartBody;
import p678j9.C35109t;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.mine.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC24679a {

    /* renamed from: a */
    public static final String f93932a = "http://testuseryd.chaoxing.com/";

    /* renamed from: b */
    public static final String f93933b = "https://passport2.chaoxing.com/";

    /* renamed from: c */
    public static final String f93934c = "https://floweryd.chaoxing.com/";

    /* renamed from: d */
    public static final String f93935d = "https://learn.chaoxing.com/";

    /* renamed from: e */
    public static final String f93936e = "https://statisticyd.chaoxing.com/";

    /* renamed from: f */
    public static final String f93937f = "https://photo.chaoxing.com/";

    /* renamed from: g */
    public static final String f93938g = "https://useryd.chaoxing.com/";

    /* renamed from: h */
    public static final String f93939h = "https://uc1-ans.chaoxing.com/";

    @InterfaceC40242f("apis/user/updateShieldingUser")
    /* renamed from: a */
    LiveData<C32518b<TMsg<String>>> m101006a(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("psuids") String puids, @InterfaceC40256t("status") int status);

    @InterfaceC40242f("api/extenduserinfo")
    /* renamed from: b */
    LiveData<C32518b<ResponseResult<UnitAccountData>>> m101007b(@InterfaceC40256t("uid") String puid, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("last") int last, @InterfaceC40256t("original") int original);

    @InterfaceC40242f("apis/user/getUser")
    /* renamed from: c */
    LiveData<C32518b<TMsg<UserProfile>>> m101008c(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("uid") String uid);

    @InterfaceC40242f("apis/getRoleByTwoUid")
    /* renamed from: d */
    LiveData<C32518b<CourseUserRoles>> m101009d(@InterfaceC40256t("curUid") String curUid, @InterfaceC40256t("targetUid") String targetUid, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("apis/statistic/getUserStatistic")
    /* renamed from: e */
    LiveData<C32518b<TData<StatisticCount>>> m101010e(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("otherPuid") String otherPuid);

    @InterfaceC40242f("v2apis/friend/getFollowers")
    /* renamed from: f */
    LiveData<C32518b<TContactDataList<ContactPersonInfo>>> m101011f(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("isfollower") int isFollower, @InterfaceC40256t("topsign") int topSign, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("apis/stat/getUserStatistic")
    /* renamed from: g */
    LiveData<C32518b<UserStatistic>> m101012g(@InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/user/getInviteCode")
    /* renamed from: h */
    LiveData<C32518b<DataModel<QrcodeInfo>>> m101013h(@InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("bannerApi.do")
    /* renamed from: i */
    LiveData<C32518b<Result<String>>> m101014i(@InterfaceC40256t("uid") String puid, @InterfaceC40256t("enccode") String enccode);

    @InterfaceC40242f("apis/activity/getNewestNote3")
    /* renamed from: j */
    LiveData<C32518b<TDataDynamicList<DynamicDataInfo>>> m101015j(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("puids") String puids, @InterfaceC40256t("type") int type, @InterfaceC40256t(C21091c.f77346c) int order, @InterfaceC40256t("maxW") int maxW, @InterfaceC40256t("index_updateTime") String indexUpdateTime, @InterfaceC40256t("index_Id") String indexId, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40242f("apis/user/getpersonbyuserid")
    /* renamed from: k */
    LiveData<C32518b<ResponseResult<List<UserUnitClass>>>> m101016k(@InterfaceC40256t("userid") String userid);

    @InterfaceC40242f("apis/user/updateAuthUser2")
    /* renamed from: l */
    LiveData<C32518b<ResponseResult<String>>> m101017l(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("fpuid") String fpuid, @InterfaceC40256t("sign_ban") int signBan);

    @InterfaceC40251o("apis/flower/getUserTong")
    @InterfaceC40241e
    /* renamed from: m */
    LiveData<C32518b<TDataList<UserFlower>>> m101018m(@InterfaceC40256t("puid") String puid, @InterfaceC40239c("puids") String puids);

    @InterfaceC40242f("apis/user/saveUserCollectedInfo")
    /* renamed from: n */
    LiveData<C35109t<ResponseData2<String>>> m101019n(@InterfaceC40256t("puid") String puid, @InterfaceC40256t(RemoteMessageConst.MessageBody.PARAM) String param);

    @InterfaceC40242f("v2apis/friend/isFollower")
    /* renamed from: o */
    LiveData<C32518b<ResponseResult<AttentionState>>> m101020o(@InterfaceC40256t("followedPuid") String followedPuid, @InterfaceC40256t("followedUid") String followedUid);

    @InterfaceC40242f("apis/school/getUserSchoolPrivacyConfig")
    /* renamed from: p */
    LiveData<C32518b<ResponseResult<UserUnit>>> m101021p(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("puid") String puid);

    @InterfaceC40251o
    /* renamed from: q */
    LiveData<C32518b<Result<String>>> m101022q(@InterfaceC40261y String url, @InterfaceC40237a MultipartBody build);
}
