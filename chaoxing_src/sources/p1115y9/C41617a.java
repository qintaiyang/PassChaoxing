package p1115y9;

import com.chaoxing.android.http1.log.C6319a;
import com.chaoxing.android.http1.log.HttpRequest;
import com.chaoxing.android.http1.log.HttpResponse;
import com.chaoxing.android.http1.log.HttpTime;
import okhttp3.Call;
import okhttp3.EventListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: y9.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41617a implements EventListener.Factory {

    /* renamed from: a */
    public static final ThreadLocal<HttpRequest> f151084a = new ThreadLocal<>();

    /* renamed from: b */
    public static final ThreadLocal<HttpResponse> f151085b = new ThreadLocal<>();

    /* renamed from: c */
    public static final ThreadLocal<HttpTime> f151086c = new ThreadLocal<>();

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return new C6319a();
    }
}
