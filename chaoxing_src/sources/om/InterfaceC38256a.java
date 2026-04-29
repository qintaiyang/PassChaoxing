package om;

import androidx.lifecycle.LiveData;
import com.alipay.sdk.widget.C4504d;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.study.home.config.bean.BannerBean;
import com.chaoxing.mobile.study.home.config.bean.MicroConfig;
import com.chaoxing.mobile.study.home.config.bean.RecommendAdsData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeData;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeResult;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelData;
import com.chaoxing.mobile.study.home.mainpage.bean.ChannelTypes;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendResponse;
import com.chaoxing.mobile.study.home.mainpage.bean.RefreshData;
import com.chaoxing.mobile.study.home.mainpage.bean.ResponseData;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.ActiveListData;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveTab;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendListData;
import com.chaoxing.mobile.study.home.mainpage2.school.bean.SchoolData;
import com.chaoxing.mobile.study.model.Data;
import com.fanzhou.loader.Data1;
import com.fanzhou.p294to.TData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.C30777bt;
import de.C32518b;
import java.util.List;
import java.util.Map;
import p678j9.C35109t;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: om.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC38256a {

    /* renamed from: a */
    public static final String f141168a = "https://home-yd.chaoxing.com/";

    /* renamed from: b */
    public static final String f141169b = "https://relt1.duxiu.com/";

    /* renamed from: c */
    public static final String f141170c = "https://rec.chaoxing.com/";

    /* renamed from: d */
    public static final String f141171d = "https://guanli.chaoxing.com";

    /* renamed from: e */
    public static final String f141172e = "https://rec2.chaoxing.com/";

    /* renamed from: f */
    public static final String f141173f = "https://data-xxt.aichaoxing.com/";

    /* renamed from: g */
    public static final String f141174g = "https://rec2dev.chaoxing.com/";

    /* renamed from: h */
    public static final String f141175h = "https://appswh.chaoxing.com/";

    /* renamed from: i */
    public static final String f141176i = "https://apps.chaoxing.com/";

    @InterfaceC40242f
    /* renamed from: A */
    LiveData<C32518b<List<String>>> m157947A(@InterfaceC40261y String url);

    @InterfaceC40251o("apis/activity/getNoteTopicList")
    @InterfaceC40241e
    /* renamed from: B */
    LiveData<C32518b<DataModel<RecommendListData>>> m157948B(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40251o("siteInter/getSiteType")
    @InterfaceC40241e
    /* renamed from: C */
    InterfaceC39530d<DataModel<MicroConfig>> m157949C(@InterfaceC40239c("fid") String fid);

    @InterfaceC40242f("analysis/recommends")
    /* renamed from: D */
    LiveData<C32518b<String>> m157950D(@InterfaceC40256t(C30777bt.f117964aN) String puid, @InterfaceC40256t("rids") String rid, @InterfaceC40256t("tab") int tab, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("analysis/recommend")
    /* renamed from: E */
    LiveData<C32518b<String>> m157951E(@InterfaceC40256t(C30777bt.f117964aN) String puid, @InterfaceC40256t("tab") String tab, @InterfaceC40256t("rid") String rid, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("api/v1/recommend/disinterest")
    /* renamed from: F */
    LiveData<C32518b<ResponseData>> m157952F(@InterfaceC40256t("uid") String puid, @InterfaceC40256t("type") int type, @InterfaceC40256t("id") String id2, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40242f("apis/praise/addNotePraise")
    /* renamed from: G */
    LiveData<C32518b<TData<PraiseResult>>> m157953G(@InterfaceC40256t(C13436b.f46169f) String relationId, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("api/v1/recommend/timestamp")
    /* renamed from: a */
    LiveData<C32518b<ResponseData<RefreshData>>> m157954a(@InterfaceC40256t("uid") String puid, @InterfaceC40256t("timestamp") long timestamp, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40251o("apis/activity/getActivityType")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C32518b<Data1<List<MainActiveTab>>>> m157955b(@InterfaceC40239c("puid") String puid);

    @InterfaceC40242f("analysis/recommend")
    /* renamed from: c */
    LiveData<C32518b<String>> m157956c(@InterfaceC40256t(C30777bt.f117964aN) String puid, @InterfaceC40256t("rid") String rid, @InterfaceC40256t("tab") int tab, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("apis/right/quitIncode.jspx")
    /* renamed from: d */
    LiveData<C32518b<Data>> m157957d(@InterfaceC40256t(C40304w.f146843w) String inviteCode);

    @InterfaceC40242f("api/v1/recommend/channel/list")
    /* renamed from: e */
    LiveData<C32518b<ResponseData<ChannelData>>> m157958e(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("source") String source, @InterfaceC40256t("timestamp") long timestamp, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40242f("apis/banner/getConfigInfoForClient")
    /* renamed from: f */
    LiveData<C32518b<DataModel<List<BannerBean>>>> m157959f(@InterfaceC40256t("incode") String incode);

    @InterfaceC40242f("api/v1/recommend/resource/history")
    /* renamed from: g */
    LiveData<C32518b<RecommendResponse>> m157960g(@InterfaceC40256t("page") int page, @InterfaceC40256t("size") int size, @InterfaceC40256t("source") String source, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40242f("api/v1/channel/getResources")
    /* renamed from: h */
    LiveData<C32518b<RecommendResponse>> m157961h(@InterfaceC40256t("uid") String puid, @InterfaceC40256t("page") int page, @InterfaceC40256t("size") int size, @InterfaceC40256t(RemoteMessageConst.Notification.CHANNEL_ID) int channelId, @InterfaceC40256t("sort") String sort, @InterfaceC40256t("source") String source, @InterfaceC40256t("timestamp") long timestamp, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40242f("apis/home/getHpXsqy.jspx")
    /* renamed from: i */
    LiveData<C35109t<DataModel<SchoolData>>> m157962i();

    @InterfaceC40251o("apis/praise/getPraiseStatus")
    @InterfaceC40241e
    /* renamed from: j */
    LiveData<C32518b<DataModel<List<String>>>> m157963j(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("uuid") String uuid);

    @InterfaceC40242f("apis/data/getAdsRecommend")
    /* renamed from: k */
    LiveData<C32518b<RecommendAdsData>> m157964k();

    @InterfaceC40242f("apis/right/getHomeConfigByUid.jspx")
    /* renamed from: l */
    InterfaceC39530d<Data<InviteCodeData>> m157965l(@InterfaceC40256t("uid") String uid);

    @InterfaceC40242f("analysis/recommends")
    /* renamed from: m */
    InterfaceC39530d<String> m157966m(@InterfaceC40256t(C30777bt.f117964aN) String puid, @InterfaceC40256t("tab") String tab, @InterfaceC40256t("rids") String rids, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("apis/right/getHomeConfigByUid.jspx")
    /* renamed from: n */
    LiveData<C32518b<Data1<InviteCodeData>>> m157967n(@InterfaceC40256t("isDelete") int isDelete);

    @InterfaceC40242f("apis/praise/cancelNotePraise")
    /* renamed from: o */
    LiveData<C32518b<TData<PraiseResult>>> m157968o(@InterfaceC40256t(C13436b.f46169f) String relationId, @InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("api/v1/recommend/home")
    /* renamed from: p */
    LiveData<C32518b<RecommendResponse>> m157969p(@InterfaceC40256t("uid") String puid, @InterfaceC40256t("page") int page, @InterfaceC40256t(C4504d.f9769w) int refresh, @InterfaceC40256t("source") String source, @InterfaceC40256t("timestamp") long timestamp, @InterfaceC40256t("index") int index, @InterfaceC40256t("channel") int channel, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40251o("api/v1/channel/setChannelSort")
    @InterfaceC40241e
    /* renamed from: q */
    LiveData<C32518b<DataModel<String>>> m157970q(@InterfaceC40239c("source") String source, @InterfaceC40239c("uid") String uid, @InterfaceC40239c("channelSort") String channelSort);

    @InterfaceC40242f("apis/right/verifyIncode.jspx")
    /* renamed from: r */
    LiveData<C32518b<InviteCodeResult>> m157971r(@InterfaceC40256t(C40304w.f146843w) String inviteCode, @InterfaceC40256t("loginId") int loginId, @InterfaceC40256t("completeValue") int completeValue, @InterfaceC40256t("mustBindHome") int mustBindHome, @InterfaceC40256t("version") String productVersion);

    @InterfaceC40242f("apis/right/verifyIncode.jspx")
    /* renamed from: s */
    LiveData<C32518b<InviteCodeResult>> m157972s(@InterfaceC40256t(C40304w.f146843w) String inviteCode, @InterfaceC40256t("func") String func);

    @InterfaceC40242f("api/v1/channel/treeDatas")
    /* renamed from: t */
    LiveData<C32518b<ResponseData<ChannelTypes>>> m157973t(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("source") String sorce, @InterfaceC40256t("timestamp") long timestamp, @InterfaceC40256t("sn") String sn2);

    @InterfaceC40242f("apis/right/verifyIncode.jspx")
    /* renamed from: u */
    LiveData<C32518b<InviteCodeResult>> m157974u(@InterfaceC40256t(C40304w.f146843w) String inviteCode);

    @InterfaceC40251o("apis/activity/getActivityByLabelid")
    @InterfaceC40241e
    /* renamed from: v */
    LiveData<C32518b<DataModel<ActiveListData>>> m157975v(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40251o("apis/activity/getActivityList")
    @InterfaceC40241e
    /* renamed from: w */
    LiveData<C32518b<Data1<ActiveListData>>> m157976w(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40251o("apis/activity/getLabelByCataid")
    @InterfaceC40241e
    /* renamed from: x */
    LiveData<C32518b<DataModel<List<MainActiveTab>>>> m157977x(@InterfaceC40239c("cataid") String cataid, @InterfaceC40239c("puid") String puid);

    @InterfaceC40251o("apis/_activity/getActivityList")
    @InterfaceC40241e
    /* renamed from: y */
    LiveData<C32518b<DataModel<ActiveListData>>> m157978y(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40242f("apis/banner/getConfigInfoForXsqy")
    /* renamed from: z */
    LiveData<C35109t<DataModel<List<BannerBean>>>> m157979z();
}
