package p1089xk;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.personal.model.JobLocation;
import com.chaoxing.mobile.personal.model.JobPosition;
import com.chaoxing.study.common.httpclient.ResponseData2;
import com.chaoxing.study.common.httpclient.ResponseMsg;
import java.util.List;
import p678j9.C35109t;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC41415a {

    /* renamed from: a */
    public static final String f150656a = "https://useryd.chaoxing.com/";

    /* renamed from: b */
    public static final String f150657b = "https://photo.chaoxing.com/";

    /* renamed from: c */
    public static final String f150658c = "https://learn.chaoxing.com/";

    @InterfaceC40251o("apis/personnel/updateUserPositionAndWorkplace")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C35109t<ResponseData2<Boolean>>> m167716a(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("privince") String privince, @InterfaceC40239c("city") String city);

    @InterfaceC40251o("apis/personnel/updateUserPositionAndWorkplace")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C35109t<ResponseData2<Boolean>>> m167717b(@InterfaceC40239c("puid") String puid, @InterfaceC40239c("position") String position);

    @InterfaceC40242f("apis/user/getUser")
    /* renamed from: c */
    LiveData<C35109t<ResponseMsg<UserProfile>>> m167718c(@InterfaceC40256t("myPuid") String myPuid, @InterfaceC40256t("puid") String puid, @InterfaceC40256t("uid") String uid);

    @InterfaceC40242f("apis/user/uploadheadBack")
    /* renamed from: d */
    LiveData<C35109t<ResponseMsg<String>>> m167719d(@InterfaceC40256t("objectid") String objectId);

    @InterfaceC40251o("apis/personnel/getPositionList")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C35109t<ResponseData2<List<JobPosition>>>> m167720e(@InterfaceC40239c("keyword") String keyword);

    @InterfaceC40242f("apis/personnel/getAdministrativeArea")
    /* renamed from: f */
    LiveData<C35109t<ResponseData2<List<JobLocation>>>> m167721f();

    @InterfaceC40242f("doPrevPhoto.do")
    /* renamed from: g */
    LiveData<C35109t<String>> m167722g(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("enccode") String enccode);
}
