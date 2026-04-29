package p1167zs;

import androidx.lifecycle.LiveData;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.login.personalInfo.UnitAccountData;
import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.study.settings.FaceCollectionStatus;
import de.C32518b;
import java.util.HashMap;
import t80.InterfaceC40239c;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zs.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC41976a {

    /* renamed from: a */
    public static final String f152533a = "uWwjeEKsri";

    /* renamed from: b */
    public static final String f152534b = "https://mooc1-api.chaoxing.com/";

    /* renamed from: c */
    public static final String f152535c = "https://passport2.chaoxing.com/";

    /* renamed from: d */
    public static final String f152536d = "https://authen.chaoxing.com/";

    /* renamed from: e */
    public static final String f152537e = "https://learn.chaoxing.com/";

    /* renamed from: f */
    public static final String f152538f = "https://apps.chaoxing.com/";

    /* renamed from: g */
    public static final String f152539g = "https://passport2.chaoxing.com/logoutAccount/applyLogout";

    /* renamed from: h */
    public static final String f152540h = "https://authen.chaoxing.com/authsign/show";

    @InterfaceC40251o("elog/v1/app/problemLog/uploadLog")
    @InterfaceC40241e
    /* renamed from: a */
    LiveData<C32518b<DataModel<String>>> m170009a(@InterfaceC40240d HashMap<String, String> maps);

    @InterfaceC40242f("api/extenduserinfo")
    /* renamed from: b */
    LiveData<C32518b<ResponseResult<UnitAccountData>>> m170010b(@InterfaceC40256t("uid") String puid, @InterfaceC40256t("enc") String enc, @InterfaceC40256t("last") int last, @InterfaceC40256t("original") int original);

    @InterfaceC40242f("visit/phone/isOpenFace")
    /* renamed from: c */
    LiveData<C32518b<FaceCollectionStatus>> m170011c();

    @InterfaceC40251o("apis/user/setUserRecommendConfig")
    @InterfaceC40241e
    /* renamed from: d */
    LiveData<C32518b<DataModel<String>>> m170012d(@InterfaceC40239c("config") String config);

    @InterfaceC40242f("apis/user/updateUserRights")
    /* renamed from: e */
    LiveData<C32518b<DataModel<String>>> m170013e(@InterfaceC40256t("uid") String uid, @InterfaceC40256t("code") long code);
}
