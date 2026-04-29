package p1124yj;

import com.chaoxing.study.account.PassportResult;
import com.ksyun.media.player.p329d.C28264d;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40251o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yj.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC41642a {
    @InterfaceC40251o("secVerifyLogin/login")
    @InterfaceC40241e
    /* renamed from: a */
    InterfaceC39530d<PassportResult> m168629a(@InterfaceC40239c("token") String token, @InterfaceC40239c("opToken") String opToken, @InterfaceC40239c("operator") String operator, @InterfaceC40239c(C28264d.f106561D) String ip2);

    @InterfaceC40251o("secVerifyLogin/register")
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<PassportResult> m168630b(@InterfaceC40239c("token") String token, @InterfaceC40239c("opToken") String opToken, @InterfaceC40239c("operator") String operator, @InterfaceC40239c(C28264d.f106561D) String ip2);
}
