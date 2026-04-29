package p1152zc;

import android.content.Context;
import com.osfans.trime.core.Rime;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p951t.C40111a;
import sv.C40097a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: zc.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41924e {

    /* renamed from: l */
    public static C41924e f152225l;

    /* renamed from: m */
    public static final C41920a f152226m = C41920a.m169506a();

    /* renamed from: a */
    public Map<String, ?> f152227a;

    /* renamed from: b */
    public Map<String, Map<String, String>> f152228b;

    /* renamed from: c */
    public Map<String, Map<String, ?>> f152229c;

    /* renamed from: d */
    public Map<String, Map<String, String>> f152230d;

    /* renamed from: e */
    public Map<String, ?> f152231e;

    /* renamed from: f */
    public String f152232f;

    /* renamed from: g */
    public String f152233g;

    /* renamed from: h */
    public String f152234h;

    /* renamed from: i */
    public final List<String> f152235i = new ArrayList();

    /* renamed from: j */
    public final Map<String, Integer> f152236j = new HashMap();

    /* renamed from: k */
    public final Map<String, String> f152237k = new HashMap();

    /* renamed from: o */
    public boolean m169630o() {
        try {
            String str = this.f152234h + ".yaml";
            if (!new File(Rime.get_user_data_dir(), "build/" + str).exists()) {
                Rime.deploy_config_file(str, "config_version");
            }
            Map<String, Map<String, ?>> mapConfig_get_map = Rime.config_get_map(this.f152234h, "");
            if (mapConfig_get_map == null) {
                return false;
            }
            this.f152227a = mapConfig_get_map.get("style");
            this.f152228b = (Map) mapConfig_get_map.get("preset_color_schemes");
            this.f152229c = (Map) mapConfig_get_map.get("preset_keyboards");
            this.f152230d = (Map) mapConfig_get_map.get("preset_keys");
            this.f152231e = mapConfig_get_map.get("candidate_page");
            m169629n();
            m169627l();
            m169628m();
            return true;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static C41924e m169615b() {
        return f152225l;
    }

    /* renamed from: q */
    public static void m169616q(Context context) {
        C41924e c41924e = new C41924e();
        f152225l = c41924e;
        c41924e.f152232f = context.getFilesDir().getAbsolutePath() + "/rime";
        f152225l.f152233g = context.getFilesDir().getAbsolutePath() + "/rime";
    }

    /* renamed from: a */
    public void m169617a() {
        this.f152235i.clear();
        this.f152236j.clear();
        this.f152237k.clear();
        Map<String, ?> map = this.f152227a;
        if (map != null) {
            map.clear();
            this.f152227a = null;
        }
        Map<String, Map<String, String>> map2 = this.f152228b;
        if (map2 != null) {
            map2.clear();
            this.f152228b = null;
        }
        Map<String, Map<String, ?>> map3 = this.f152229c;
        if (map3 != null) {
            map3.clear();
            this.f152229c = null;
        }
        Map<String, Map<String, String>> map4 = this.f152230d;
        if (map4 != null) {
            map4.clear();
            this.f152230d = null;
        }
        Map<String, ?> map5 = this.f152231e;
        if (map5 != null) {
            map5.clear();
            this.f152231e = null;
        }
    }

    /* renamed from: c */
    public Map<String, ?> m169618c() {
        return this.f152231e;
    }

    /* renamed from: d */
    public Map<String, Integer> m169619d() {
        return this.f152236j;
    }

    /* renamed from: e */
    public Map<String, String> m169620e() {
        return this.f152237k;
    }

    /* renamed from: f */
    public Map<String, ?> m169621f(String str) {
        if (!this.f152229c.containsKey(str)) {
            str = "default";
        }
        return this.f152229c.get(str);
    }

    /* renamed from: g */
    public List<String> m169622g() {
        return this.f152235i;
    }

    /* renamed from: h */
    public Map<String, ?> m169623h() {
        return this.f152227a;
    }

    /* renamed from: i */
    public Map<String, Map<String, String>> m169624i() {
        return this.f152230d;
    }

    /* renamed from: j */
    public String m169625j() {
        return this.f152232f;
    }

    /* renamed from: k */
    public String m169626k() {
        return this.f152233g;
    }

    /* renamed from: l */
    public final void m169627l() {
        this.f152236j.clear();
        C41920a c41920a = f152226m;
        String strM169573a = c41920a.m169508c().m169573a();
        if (!this.f152228b.containsKey(strM169573a)) {
            strM169573a = C41921b.m169581A("color_scheme");
        }
        if (!this.f152228b.containsKey(strM169573a)) {
            strM169573a = "default";
        }
        Map<String, String> map = this.f152228b.get(strM169573a);
        if (map == null) {
            return;
        }
        c41920a.m169508c().m169578f(strM169573a);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f152236j.put(entry.getKey().toString(), Integer.valueOf(C41921b.m169585a(entry.getValue())));
        }
    }

    /* renamed from: m */
    public final void m169628m() {
        try {
            Map<? extends String, ? extends String> map = (Map) C41921b.m169586b("enter_labels");
            this.f152237k.clear();
            this.f152237k.putAll(map);
            String str = "Enter";
            if (this.f152237k.containsKey("default")) {
                str = this.f152237k.get("default");
            } else {
                this.f152237k.put("default", "Enter");
            }
            if (!this.f152237k.containsKey("done")) {
                this.f152237k.put("done", str);
            }
            if (!this.f152237k.containsKey("go")) {
                this.f152237k.put("go", str);
            }
            if (!this.f152237k.containsKey("next")) {
                this.f152237k.put("next", str);
            }
            if (!this.f152237k.containsKey("none")) {
                this.f152237k.put("none", str);
            }
            if (!this.f152237k.containsKey(C40111a.f146203m)) {
                this.f152237k.put(C40111a.f146203m, str);
            }
            if (!this.f152237k.containsKey(C40097a.c.f146144f)) {
                this.f152237k.put(C40097a.c.f146144f, str);
            }
            if (this.f152237k.containsKey("send")) {
                return;
            }
            this.f152237k.put("send", str);
        } catch (Exception unused) {
        }
    }

    /* renamed from: n */
    public final void m169629n() {
        this.f152235i.clear();
        List<?> listM169605u = C41921b.m169605u("keyboards");
        if (listM169605u == null) {
            return;
        }
        Iterator<?> it = listM169605u.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!this.f152229c.containsKey(str)) {
                str = "default";
            }
            if (!this.f152235i.contains(str)) {
                this.f152235i.add(str);
            }
        }
    }

    /* renamed from: p */
    public boolean m169631p(String str) {
        this.f152234h = str;
        f152226m.m169508c().m169579g(this.f152234h);
        return m169630o();
    }
}
