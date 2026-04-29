package ge;

import java.util.Map;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40240d;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: ge.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC33338a {

    /* renamed from: a */
    public static final String f127875a = "https://chaoxing.com/";

    @InterfaceC40251o
    /* renamed from: a */
    InterfaceC39530d<ResponseBody> m135148a(@InterfaceC40261y String url, @InterfaceC40237a RequestBody requestBody);

    @InterfaceC40251o
    @InterfaceC40241e
    /* renamed from: b */
    InterfaceC39530d<ResponseBody> m135149b(@InterfaceC40261y String url, @InterfaceC40240d Map<String, String> fields);

    @InterfaceC40242f
    InterfaceC39530d<ResponseBody> get(@InterfaceC40261y String url);
}
