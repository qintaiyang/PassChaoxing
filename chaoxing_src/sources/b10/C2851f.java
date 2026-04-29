package b10;

import android.os.Build;
import com.rkcloud.data.config.Name;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.C35378g0;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import org.android.agoo.xiaomi.MiPushRegistar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b10.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public final class C2851f {

    /* renamed from: a */
    public static final C2851f f2827a;

    /* renamed from: b */
    public static final ConcurrentHashMap<String, Boolean> f2828b;

    /* renamed from: c */
    public static final ConcurrentHashMap<String, List<String>> f2829c;

    static {
        C2851f c2851f = new C2851f();
        f2827a = c2851f;
        f2828b = new ConcurrentHashMap<>();
        f2829c = new ConcurrentHashMap<>();
        c2851f.m3120c();
    }

    /* renamed from: g */
    public static /* synthetic */ void m3117g(C2851f c2851f, List list, String str, String str2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str2 = C2852g.f2830a;
        }
        c2851f.m3123f(list, str, str2);
    }

    /* renamed from: a */
    public final boolean m3118a(Name name) {
        C35645f0.m144276p(name, "name");
        return C35645f0.m144267g(f2828b.get(name.getAction()), Boolean.TRUE);
    }

    /* renamed from: b */
    public final List<String> m3119b(Name name) {
        C35645f0.m144276p(name, "name");
        return f2829c.get(name.getAction());
    }

    /* renamed from: c */
    public final void m3120c() {
        List listM142517l = C35378g0.m142517l(MiPushRegistar.XIAOMI);
        List listM142517l2 = C35378g0.m142517l("MI 9");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = f2828b;
        concurrentHashMap.put(Name.DUAL_STREAM_H_264.getAction(), Boolean.TRUE);
        concurrentHashMap.put(Name.GET_SCREEN_SIZE_FORM_LOG.getAction(), Boolean.valueOf(listM142517l.contains(Build.BRAND)));
        concurrentHashMap.put(Name.MODE_IN_CALL.getAction(), Boolean.valueOf(listM142517l2.contains(Build.MODEL)));
        String action = Name.SOFT_CODEC_DECODER.getAction();
        Boolean bool = Boolean.FALSE;
        concurrentHashMap.put(action, bool);
        concurrentHashMap.put(Name.MAXIMUM_WINDOW_METRICS.getAction(), bool);
        ConcurrentHashMap<String, List<String>> concurrentHashMap2 = f2829c;
        concurrentHashMap2.put(Name.VIDEO_ENCODER.getAction(), C35381h0.m142542Q("OMX.google.", "OMX.SEC.", "c2."));
        concurrentHashMap2.put(Name.VIDEO_DECODER.getAction(), C35381h0.m142542Q("OMX.google.", "OMX.SEC.", "c2."));
    }

    /* renamed from: d */
    public final void m3121d(List<C2846a> configs) {
        C35645f0.m144276p(configs, "configs");
        m3120c();
        m3122e(configs, Name.MODE_IN_CALL.getAction());
        m3122e(configs, Name.GET_SCREEN_SIZE_FORM_LOG.getAction());
        m3122e(configs, Name.SOFT_CODEC_DECODER.getAction());
        m3122e(configs, Name.MAXIMUM_WINDOW_METRICS.getAction());
        m3122e(configs, Name.DUAL_STREAM_H_264.getAction());
        m3123f(configs, Name.VIDEO_ENCODER.getAction(), C2852g.f2830a);
        m3117g(this, configs, Name.VIDEO_DECODER.getAction(), null, 4, null);
    }

    /* renamed from: e */
    public final void m3122e(List<C2846a> list, String str) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (C35645f0.m144267g(((C2846a) next).m3104j(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2846a c2846a = (C2846a) next;
        if (c2846a != null) {
            f2828b.put(str, Boolean.valueOf(C35645f0.m144267g(c2846a.m3101g(), Boolean.TRUE)));
        }
    }

    /* renamed from: f */
    public final void m3123f(List<C2846a> list, String str, String str2) {
        String strM3103i;
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            strM3103i = null;
            if (it.hasNext()) {
                next = it.next();
                if (C35645f0.m144267g(((C2846a) next).m3104j(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2846a c2846a = (C2846a) next;
        if (c2846a != null) {
            strM3103i = c2846a.m3103i();
        }
        if (C35645f0.m144267g(strM3103i, str2) && c2846a.m3102h() != null) {
            f2829c.put(str, c2846a.m3102h());
        }
    }
}
