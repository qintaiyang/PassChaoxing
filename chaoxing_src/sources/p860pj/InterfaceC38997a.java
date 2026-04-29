package p860pj;

import com.chaoxing.mobile.main.branch.model.ResponseResult;
import com.chaoxing.mobile.main.branch.model.WXNoticeResult;
import com.chaoxing.mobile.settings.loader.SetPwdResult;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC38997a {

    /* renamed from: a */
    public static final String f142000a = "https://message.chaoxing.com/";

    /* renamed from: b */
    public static final String f142001b = "https://learn.chaoxing.com/";

    /* renamed from: c */
    public static final String f142002c = "https://passport2-api.chaoxing.com/";

    /* renamed from: d */
    public static final String f142003d = "https://apps.chaoxing.com/";

    /* renamed from: e */
    public static final String f142004e = "https://passport2-api.chaoxing.com/api/renew-pwd?name=%s&pwd=%s&newPwd=%s&hddUid=%s";

    @InterfaceC40242f("apis/cuser/updateUserRemind")
    /* renamed from: a */
    InterfaceC39530d<ResponseResult<WXNoticeResult>> m159023a(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("remindState") int remindState);

    @InterfaceC40242f("apis/cuser/getUserRemind")
    /* renamed from: b */
    InterfaceC39530d<ResponseResult<WXNoticeResult>> m159024b(@InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/im/getImUserinfo")
    /* renamed from: c */
    InterfaceC39530d<ResponseResult> m159025c(@InterfaceC40256t("puid") String puid);

    @InterfaceC40242f("apis/im/setNotification")
    /* renamed from: d */
    InterfaceC39530d<ResponseResult> m159026d(@InterfaceC40256t("puid") String puid, @InterfaceC40256t("notification_display_style") int status);

    @InterfaceC40242f
    InterfaceC39530d<SetPwdResult> setPassword(@InterfaceC40261y String url);
}
