package p575fe;

import java.io.IOException;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.C38223l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: fe.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC33043b implements InterfaceC33046e {
    /* renamed from: b */
    public abstract BufferedSource m134270b(BufferedSource result);

    @Override // p575fe.InterfaceC33046e
    /* renamed from: a */
    public Response mo134269a(Response response) throws IOException {
        ResponseBody responseBodyBody;
        if (response.isSuccessful() && (responseBodyBody = response.body()) != null) {
            BufferedSource bufferedSourceM134270b = m134270b(responseBodyBody.source());
            if (bufferedSourceM134270b == null) {
                bufferedSourceM134270b = new C38223l();
            }
            return response.newBuilder().body(ResponseBody.create(response.body().contentType(), bufferedSourceM134270b.mo157158k().size(), bufferedSourceM134270b)).build();
        }
        return response;
    }
}
