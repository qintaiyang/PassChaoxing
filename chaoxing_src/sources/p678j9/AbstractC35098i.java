package p678j9;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j9.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AbstractC35098i extends AbstractC35103n {
    public AbstractC35098i() {
        super(0);
    }

    @NonNull
    /* renamed from: c */
    public abstract Pair<String, String>[] mo139259c();

    public AbstractC35098i(int i11) {
        super(i11);
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Pair<String, String>[] pairArrMo139259c = mo139259c();
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        for (Pair<String, String> pair : pairArrMo139259c) {
            if (!chain.request().headers().names().contains(pair.first)) {
                builderNewBuilder.header((String) pair.first, (String) pair.second);
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
