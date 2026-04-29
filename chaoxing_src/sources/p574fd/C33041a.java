package p574fd;

import android.content.Context;
import com.chaoxing.input.ime.widget.RimeInputLayout;
import com.osfans.trime.core.Rime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import p1067wz.C41254c;
import p1152zc.C41924e;
import p682jd.C35136b;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fd.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33041a {

    /* renamed from: c */
    public static final int f127198c = 40;

    /* renamed from: d */
    public static final int f127199d = 26;

    /* renamed from: a */
    public final Map<String, C41254c> f127200a = new HashMap();

    /* renamed from: b */
    public final Stack<C41254c> f127201b = new Stack<>();

    /* renamed from: b */
    public static int m134259b(Context context) {
        return C35137c.m139326a(context, 26.0f);
    }

    /* renamed from: f */
    public static int m134260f() {
        return C35136b.m139316c(RimeInputLayout.f24680o, 0);
    }

    /* renamed from: g */
    public static int m134261g(Context context) {
        return C35137c.m139326a(context, 40.0f);
    }

    /* renamed from: a */
    public void m134262a() {
        this.f127201b.clear();
    }

    /* renamed from: c */
    public C41254c m134263c() {
        if (this.f127201b.size() <= 0) {
            return null;
        }
        return this.f127201b.get(r0.size() - 1);
    }

    /* renamed from: d */
    public C41254c m134264d() {
        return this.f127200a.get("default");
    }

    /* renamed from: e */
    public C41254c m134265e(String str) {
        return this.f127200a.get(str);
    }

    /* renamed from: h */
    public boolean m134266h() {
        if (this.f127201b.size() <= 1) {
            return false;
        }
        this.f127201b.pop();
        C41254c c41254cM134263c = m134263c();
        if (c41254cM134263c != null) {
            if (Rime.isEnAsciiMode() != (c41254cM134263c.f149890t == 0)) {
                Rime.toggleOption("ascii_mode");
            }
        }
        return true;
    }

    /* renamed from: i */
    public void m134267i(C41254c c41254c) {
        this.f127201b.push(c41254c);
        if (Rime.isEnAsciiMode() != (c41254c.f149890t == 0)) {
            Rime.toggleOption("ascii_mode");
        }
    }

    public C33041a(Context context) {
        List<String> listM169622g = C41924e.m169615b().m169622g();
        for (int i11 = 0; i11 < listM169622g.size(); i11++) {
            String str = listM169622g.get(i11);
            this.f127200a.put(str, new C41254c(context, i11, str));
        }
    }
}
