package p956t4;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: t4.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC40165h extends AbstractC40170m {
    public AbstractC40165h() {
        super(0);
    }

    @NonNull
    /* renamed from: c */
    public abstract Pair<String, String>[] mo163275c();

    public AbstractC40165h(int index) {
        super(index);
    }

    @Override // okhttp3.Interceptor
    @NonNull
    public Response intercept(@NonNull Interceptor.Chain chain) throws IOException {
        Object obj;
        Pair<String, String>[] pairArrMo163275c = mo163275c();
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        for (Pair<String, String> pair : pairArrMo163275c) {
            Object obj2 = pair.first;
            if (obj2 != null && (obj = pair.second) != null) {
                builderNewBuilder.header((String) obj2, (String) obj);
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
