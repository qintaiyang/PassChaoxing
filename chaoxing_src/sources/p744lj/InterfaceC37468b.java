package p744lj;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.login.personalInfo.PhoneEditResult;
import com.chaoxing.mobile.login.personalInfo.ReponseResult;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.main.branch.model.Integral;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import java.util.Map;
import okhttp3.MultipartBody;
import p678j9.C35109t;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lj.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC37468b {

    /* renamed from: a */
    public static final String f138315a = "https://rec.chaoxing.com/";

    /* renamed from: b */
    public static final String f138316b = "https://useryd.chaoxing.com/";

    /* renamed from: c */
    public static final String f138317c = "https://passport2-api.chaoxing.com/";

    /* renamed from: d */
    public static final String f138318d = "https://money.chaoxing.com/";

    /* renamed from: e */
    public static final String f138319e = "https://mooc1-api.chaoxing.com/";

    /* renamed from: f */
    public static final String f138320f = "https://learn.chaoxing.com/";

    /* renamed from: g */
    public static final String f138321g = "https://passport2-api.chaoxing.com/";

    /* renamed from: h */
    public static final String f138322h = "https://passport2.chaoxing.com/";

    /* renamed from: i */
    public static final String f138323i = "https://sso.chaoxing.com/apis/login/userLogin4Uname.do";

    @InterfaceC40242f("api/points/info")
    /* renamed from: a */
    InterfaceC39530d<ResponseResult<Integral>> m153951a();

    @InterfaceC40251o("apis/user/uploadhead")
    /* renamed from: b */
    InterfaceC39530d<TMsg<String>> m153952b(@InterfaceC40237a MultipartBody body);

    @InterfaceC40242f("api/setmainfid")
    /* renamed from: c */
    LiveData<C32518b<ResponseResult>> m153953c(@InterfaceC40256t("id") long id2);

    @InterfaceC40242f("apis/user/getUser")
    /* renamed from: d */
    InterfaceC39530d<TMsg<UserProfile>> m153954d(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("uid") String uid);

    @InterfaceC40242f("api/recoverLoginInfo")
    /* renamed from: e */
    LiveData<C32518b<ResponseResult>> m153955e(@InterfaceC40256t("recoverId") String id2, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("api/xxtchangephone")
    /* renamed from: f */
    InterfaceC39530d<PhoneEditResult> m153956f(@InterfaceC40256t("countrycode") String countrycode, @InterfaceC40256t("phone") String phone, @InterfaceC40256t("rcode") String rcode);

    @InterfaceC40251o("apis/user/updateUser")
    @InterfaceC40241e
    /* renamed from: g */
    InterfaceC39530d<ResponseResult> m153957g(@InterfaceC40240d Map<String, String> map);

    @InterfaceC40242f("api/removeLoginInfo")
    /* renamed from: h */
    LiveData<C32518b<ResponseResult>> m153958h(@InterfaceC40256t("fid") String fid, @InterfaceC40256t("loginName") String loginName, @InterfaceC40256t("enc") String enc);

    @InterfaceC40242f("api/extenduserinfo")
    /* renamed from: i */
    LiveData<C35109t<ResponseData2<UnitAccountData>>> m153959i(@InterfaceC40256t("uid") String puid, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("last") int last, @InterfaceC40256t("original") int original);

    @InterfaceC40242f("api/getRecoverLoginInfo")
    /* renamed from: j */
    LiveData<C32518b<String>> m153960j(@InterfaceC40256t("enc") String enc);

    @InterfaceC40242f
    /* renamed from: k */
    InterfaceC39530d<ReponseResult> m153961k(@InterfaceC40261y String url);

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: l */
    InterfaceC39530d<String> m153962l(@InterfaceC40261y String url, @InterfaceC40240d Map<String, String> params);

    @InterfaceC40242f("api/extenduserinfo")
    /* renamed from: m */
    InterfaceC39530d<ResponseResult<UnitAccountData>> m153963m(@InterfaceC40256t("uid") String puid, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("last") int last, @InterfaceC40256t("original") int original);

    @InterfaceC40242f("visit/phone/isOpenFace")
    /* renamed from: n */
    InterfaceC39530d<ResponseResult> m153964n();
}
