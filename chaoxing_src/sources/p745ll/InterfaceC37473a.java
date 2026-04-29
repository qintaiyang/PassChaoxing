package p745ll;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.attention.model.SharedData;
import com.chaoxing.mobile.resource.RecommendSubscripData;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.SubscribePublicCnt;
import com.chaoxing.mobile.resource.TalentData;
import com.chaoxing.mobile.resource.bean.RecommendResourceList;
import com.chaoxing.mobile.resource.bean.SortResult;
import com.fanzhou.loader.Data1;
import com.fanzhou.loader.Data2;
import com.fanzhou.loader.Data3;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import java.util.List;
import java.util.Map;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40255s;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ll.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC37473a {

    /* renamed from: a */
    public static final String f138353a = "https://apps.chaoxing.com/";

    /* renamed from: b */
    public static final String f138354b = "https://rec.chaoxing.com/";

    /* renamed from: c */
    public static final String f138355c = "https://special.chaoxing.com/";

    @InterfaceC40242f("apis/user/getUserTalents")
    /* renamed from: a */
    LiveData<C32518b<Data2<TalentData>>> m154008a(@InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t("praiseStatus") int praiseStatus);

    @InterfaceC40242f("api/subject/recommend2/{puid}")
    /* renamed from: b */
    LiveData<C32518b<Result<RecommendResourceList>>> m154009b(@InterfaceC40255s(encoded = true, value = "puid") String puid, @InterfaceC40256t("cpage") int cpage, @InterfaceC40256t("size") int pageSize);

    @InterfaceC40242f("apis/subscribe/getCntForPubSub.jspx")
    /* renamed from: c */
    LiveData<C32518b<Result<List<SubscribePublicCnt>>>> m154010c(@InterfaceC40256t("puids") String puids);

    @InterfaceC40251o("")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C32518b> m154011d();

    @InterfaceC40251o("apis/subscribe/addSubscribe.jspx")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<Result<Resource>>> m154012e(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40242f("apis/activity/dataActivity")
    /* renamed from: f */
    LiveData<C32518b<Data2<SharedData>>> m154013f(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize);

    @InterfaceC40251o("apis/subscribe/addCustomFolder.jspx")
    @InterfaceC40241e
    /* renamed from: g */
    LiveData<C32518b<TMsg<Resource>>> m154014g(@InterfaceC40240d Map<String, String> params);

    @InterfaceC40242f("apis/special/getSpecial")
    /* renamed from: h */
    LiveData<C32518b<Data3<RecommendSubscripData>>> m154015h(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("fields") String fields, @InterfaceC40256t("version") String version);

    @InterfaceC40251o("apis/subscribe/moveSubscribeOrder.jspx")
    @InterfaceC40241e
    /* renamed from: i */
    LiveData<C32518b<Data1<SortResult>>> m154016i(@InterfaceC40256t("version") String version, @InterfaceC40240d Map<String, String> params);

    @InterfaceC40251o("apis/subscribe/updateCustomFolder.jspx")
    @InterfaceC40241e
    /* renamed from: j */
    LiveData<C32518b<TMsg<Resource>>> m154017j(@InterfaceC40240d Map<String, String> params);
}
