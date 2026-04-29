package p889ql;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.rklive.bean.response.LivePwd;
import com.chaoxing.mobile.rklive.bean.response.PwdVerification;
import de.C32518b;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ql.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC39299a {
    @InterfaceC40242f("/liveAPI/checkNewLivePwd")
    /* renamed from: a */
    LiveData<C32518b<PwdVerification>> m159998a(@InterfaceC40256t("liveId") String liveId);

    @InterfaceC40251o("/live/checkPwd")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C32518b<LivePwd>> m159999b(@InterfaceC40239c("liveId") String liveId, @InterfaceC40239c("pwd") String pwd);
}
