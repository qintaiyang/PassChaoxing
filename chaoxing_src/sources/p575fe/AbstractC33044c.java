package p575fe;

import java.io.IOException;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: fe.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC33044c implements InterfaceC33046e {
    /* renamed from: b */
    public abstract void mo88097b(BufferedSource result);

    @Override // p575fe.InterfaceC33046e
    /* renamed from: a */
    public Response mo134269a(Response response) throws IOException {
        ResponseBody responseBodyBody;
        if (response.isSuccessful() && (responseBodyBody = response.body()) != null) {
            BufferedSource bufferedSourceSource = responseBodyBody.source();
            bufferedSourceSource.request(Long.MAX_VALUE);
            mo88097b(bufferedSourceSource.mo157158k().clone());
        }
        return response;
    }
}
