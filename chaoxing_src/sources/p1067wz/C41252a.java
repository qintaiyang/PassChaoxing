package p1067wz;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import bd.C2944b;
import com.osfans.trime.core.Rime;
import com.osfans.trime.ime.enums.Keycode;
import com.yanzhenjie.recyclerview.widget.StickyNestedScrollView;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import p1152zc.C41921b;
import p1152zc.C41924e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wz.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41252a {

    /* renamed from: r */
    public static final Pattern f149785r = Pattern.compile("\\{[^\\{\\}]+\\}");

    /* renamed from: s */
    public static final Pattern f149786s = Pattern.compile("\\{[^\\{\\}]+?\\}");

    /* renamed from: a */
    public int f149787a;

    /* renamed from: b */
    public int f149788b;

    /* renamed from: c */
    public String f149789c;

    /* renamed from: d */
    public String f149790d;

    /* renamed from: e */
    public String f149791e;

    /* renamed from: f */
    public List<?> f149792f;

    /* renamed from: g */
    public List<String> f149793g;

    /* renamed from: h */
    public String f149794h;

    /* renamed from: i */
    public String f149795i;

    /* renamed from: j */
    public String f149796j;

    /* renamed from: k */
    public String f149797k;

    /* renamed from: l */
    public String f149798l;

    /* renamed from: m */
    public String f149799m;

    /* renamed from: n */
    public boolean f149800n;

    /* renamed from: o */
    public boolean f149801o;

    /* renamed from: p */
    public boolean f149802p;

    /* renamed from: q */
    public String f149803q;

    /* renamed from: o */
    public static boolean m166821o(int i11, int i12) {
        return (i11 & i12) > 0;
    }

    /* renamed from: c */
    public int m166823c() {
        return this.f149787a;
    }

    /* renamed from: d */
    public String m166824d() {
        return this.f149794h;
    }

    /* renamed from: e */
    public String m166825e() {
        return this.f149798l;
    }

    /* renamed from: f */
    public String m166826f(boolean z11, int i11) {
        List<?> list;
        if (!TextUtils.isEmpty(this.f149797k) && (list = this.f149792f) != null) {
            return (String) list.get(Rime.getOption(this.f149797k) ? 1 : 0);
        }
        String str = this.f149790d;
        if (z11) {
            int i12 = this.f149787a;
            if ((i12 >= 7 && i12 <= 16) || ((i12 >= 68 && i12 <= 76) || i12 == 55 || i12 == 56)) {
                return str;
            }
        } else if (((this.f149788b | i11) & 1) != 0) {
            return m166822a(str, true);
        }
        return m166822a(str, z11 | ((i11 & 1) != 0));
    }

    /* renamed from: g */
    public int m166827g() {
        return this.f149788b;
    }

    /* renamed from: h */
    public String m166828h() {
        return this.f149795i;
    }

    /* renamed from: i */
    public String m166829i(boolean z11, int i11) {
        return !TextUtils.isEmpty(this.f149791e) ? this.f149791e : m166826f(z11, i11);
    }

    /* renamed from: k */
    public String m166830k() {
        return this.f149796j;
    }

    /* renamed from: l */
    public String m166831l() {
        return this.f149799m;
    }

    /* renamed from: m */
    public String m166832m(boolean z11) {
        int i11;
        return m166822a(!TextUtils.isEmpty(this.f149789c) ? this.f149789c : (!z11 || this.f149788b != 0 || (i11 = this.f149787a) < 29 || i11 > 54) ? "" : this.f149790d, z11);
    }

    /* renamed from: n */
    public String m166833n() {
        if (TextUtils.isEmpty(this.f149797k)) {
            return null;
        }
        return this.f149797k;
    }

    /* renamed from: p */
    public boolean m166834p() {
        return this.f149800n;
    }

    /* renamed from: q */
    public boolean m166835q() {
        return this.f149801o;
    }

    /* renamed from: r */
    public boolean m166836r() {
        return this.f149802p;
    }

    /* renamed from: s */
    public final void m166837s() {
        if (TextUtils.isEmpty(this.f149790d)) {
            int i11 = this.f149787a;
            if (i11 == 62) {
                this.f149790d = "";
            } else if (i11 > 0) {
                this.f149790d = Keycode.getDisplayLabel(i11, this.f149788b);
            }
        }
    }

    public C41252a(@NonNull String str) {
        this.f149788b = 0;
        if (C41924e.m169615b().m169624i().containsKey(str)) {
            Map<String, String> map = C41924e.m169615b().m169624i().get(str);
            this.f149794h = C41921b.m169584D(map, "command", "");
            this.f149795i = C41921b.m169584D(map, "option", "");
            this.f149796j = C41921b.m169584D(map, "select", "");
            this.f149797k = C41921b.m169584D(map, "toggle", "");
            this.f149790d = C41921b.m169584D(map, "label", "");
            this.f149791e = C41921b.m169584D(map, "preview", "");
            this.f149799m = C41921b.m169584D(map, "shift_lock", "");
            this.f149798l = C41921b.m169584D(map, "commit", "");
            String strM169584D = C41921b.m169584D(map, "send", "");
            if (TextUtils.isEmpty(strM169584D) && !TextUtils.isEmpty(this.f149794h)) {
                strM169584D = "function";
            }
            int[] send = Keycode.parseSend(strM169584D);
            this.f149787a = send[0];
            this.f149788b = send[1];
            m166837s();
            String strM169583C = C41921b.m169583C(map, "text");
            this.f149789c = strM169583C;
            if (this.f149787a < 0 && TextUtils.isEmpty(strM169583C)) {
                this.f149789c = str;
            }
            if (map.containsKey("states")) {
                this.f149792f = (List) map.get("states");
            }
            if (map.containsKey("states_icon")) {
                this.f149793g = (List) map.get("states_icon");
            }
            this.f149802p = C41921b.m169590f(map, StickyNestedScrollView.f124486m, false);
            this.f149801o = C41921b.m169590f(map, "repeatable", false);
            this.f149800n = C41921b.m169590f(map, "functional", true);
            this.f149803q = C41921b.m169583C(map, "icon");
            return;
        }
        int iM166819b = m166819b(str);
        this.f149787a = iM166819b;
        if (iM166819b >= 0) {
            m166837s();
            return;
        }
        this.f149787a = 0;
        this.f149789c = str;
        this.f149790d = f149786s.matcher(str).replaceAll("");
    }

    /* renamed from: b */
    public static int m166819b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (Keycode.fromString(str) != Keycode.VoidSymbol) {
            return Keycode.keyCodeOf(str);
        }
        return -1;
    }

    /* renamed from: j */
    public static int[] m166820j(int i11, int i12) {
        int i13;
        int iM4198b = C2944b.m4196a().m4198b(i11);
        if (m166821o(i12, 1)) {
            i13 = Rime.META_SHIFT_ON;
        } else {
            i13 = 0;
        }
        if (m166821o(i12, 4096)) {
            i13 |= Rime.META_CTRL_ON;
        }
        if (m166821o(i12, 2)) {
            i13 |= Rime.META_ALT_ON;
        }
        if (m166821o(i12, 4)) {
            i13 |= Rime.META_SYM_ON;
        }
        if (m166821o(i12, 65536)) {
            i13 |= Rime.META_META_ON;
        }
        int i14 = Rime.META_RELEASE_ON;
        if (i12 == i14) {
            i13 |= i14;
        }
        return new int[]{iM4198b, i13};
    }

    /* renamed from: a */
    public final String m166822a(String str, boolean z11) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() == 1 && z11) {
            return str.toUpperCase(Locale.getDefault());
        }
        return str;
    }
}
