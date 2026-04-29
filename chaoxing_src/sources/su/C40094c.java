package su;

import androidx.activity.C0264s;
import com.chaoxing.xingyun.apm.ApmKeep;
import com.chaoxing.xingyun.apm.bean.NetData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSOkHttp3Instrumentation;
import java.lang.reflect.Field;
import java.util.List;
import java.util.ListIterator;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import su.C40092a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
@ApmKeep
/* renamed from: su.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40094c {

    /* renamed from: a */
    public static final ThreadLocal<NetData> f146123a = new ThreadLocal<>();

    /* renamed from: c */
    public static boolean m162994c(List<Interceptor> interceptorList) {
        if (interceptorList == null || interceptorList.isEmpty()) {
            return false;
        }
        ListIterator<Interceptor> listIterator = interceptorList.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.next() instanceof C40093b) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public static OkHttpClient m162992a(OkHttpClient.Builder builder) {
        if (m162995d()) {
            try {
                if (!m162994c(builder.interceptors())) {
                    builder.addInterceptor(new C40093b());
                }
                EventListener.Factory factoryM162993b = m162993b(builder);
                if (factoryM162993b == null) {
                    builder.eventListenerFactory(new C40095d());
                }
                if (!(factoryM162993b instanceof C40095d)) {
                    C40095d c40095d = new C40095d();
                    c40095d.m162997a(factoryM162993b);
                    builder.eventListenerFactory(c40095d);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        if (!C0264s.m968a(builder)) {
            return builder.build();
        }
        return NBSOkHttp3Instrumentation.builderInit(builder);
    }

    /* renamed from: b */
    public static EventListener.Factory m162993b(OkHttpClient.Builder builder) {
        try {
            Field declaredField = builder.getClass().getDeclaredField("eventListenerFactory");
            declaredField.setAccessible(true);
            return (EventListener.Factory) declaredField.get(builder);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: d */
    public static boolean m162995d() {
        C40092a.a aVarM162988a = C40092a.m162988a();
        if (aVarM162988a != null) {
            int i11 = aVarM162988a.f146120b;
            if (i11 == 3) {
                if (aVarM162988a.f146121c < 10) {
                    return false;
                }
                return true;
            }
            if (i11 > 3) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static OkHttpClient m162996e(OkHttpClient client) {
        if (m162995d()) {
            try {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                if (!m162994c(builder.interceptors())) {
                    builder.addInterceptor(new C40093b());
                }
                builder.eventListenerFactory(new C40095d());
                return NBSOkHttp3Instrumentation.builderInit(builder);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return client;
    }
}
