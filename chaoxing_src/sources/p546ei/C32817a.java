package p546ei;

import com.chaoxing.mobile.http.log.C16070a;
import com.chaoxing.mobile.http.log.HttpRequest;
import com.chaoxing.mobile.http.log.HttpResponse;
import com.chaoxing.mobile.http.log.HttpTime;
import okhttp3.Call;
import okhttp3.EventListener;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ei.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C32817a implements EventListener.Factory {

    /* renamed from: b */
    public static final ThreadLocal<HttpRequest> f126485b = new ThreadLocal<>();

    /* renamed from: c */
    public static final ThreadLocal<HttpResponse> f126486c = new ThreadLocal<>();

    /* renamed from: d */
    public static final ThreadLocal<HttpTime> f126487d = new ThreadLocal<>();

    /* renamed from: a */
    public final boolean f126488a;

    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return new C16070a(this.f126488a);
    }

    public C32817a(boolean debug) {
        this.f126488a = debug;
    }
}
