package p575fe;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: fe.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33048g implements Interceptor {

    /* renamed from: a */
    public int f127205a;

    /* renamed from: b */
    public long f127206b;

    public C33048g(int retryCount) {
        this(retryCount, 0L);
    }

    public C33048g(int retryCount, long delayMillis) {
        this.f127205a = retryCount;
        this.f127206b = delayMillis;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws InterruptedException, IOException {
        Request request = chain.request();
        Response responseProceed = null;
        IOException e11 = null;
        int i11 = -1;
        do {
            if (i11 >= 0) {
                long j11 = this.f127206b;
                if (j11 > 0) {
                    try {
                        Thread.sleep(j11);
                    } catch (InterruptedException e12) {
                        e12.printStackTrace();
                    }
                }
            }
            try {
                responseProceed = chain.proceed(request);
            } catch (IOException e13) {
                e11 = e13;
                e11.printStackTrace();
            }
            if (responseProceed != null && responseProceed.isSuccessful()) {
                break;
            }
            i11++;
        } while (i11 < this.f127205a);
        if (responseProceed == null) {
            if (e11 == null) {
                throw new IOException();
            }
            throw e11;
        }
        return responseProceed;
    }
}
