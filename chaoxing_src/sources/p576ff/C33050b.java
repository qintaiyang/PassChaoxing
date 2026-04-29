package p576ff;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ff.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33050b {

    /* renamed from: a */
    public String f127215a;

    /* renamed from: c */
    public String f127217c;

    /* renamed from: d */
    public String f127218d;

    /* renamed from: b */
    public Map<String, C33054f> f127216b = new HashMap();

    /* renamed from: e */
    public long f127219e = 60000;

    /* renamed from: f */
    public boolean f127220f = false;

    /* renamed from: a */
    public String m134288a() {
        return this.f127218d;
    }

    /* renamed from: b */
    public long m134289b() {
        return this.f127219e;
    }

    /* renamed from: c */
    public String m134290c() {
        return this.f127215a;
    }

    /* renamed from: d */
    public String m134291d() {
        return this.f127217c;
    }

    /* renamed from: e */
    public Map<String, C33054f> m134292e() {
        return this.f127216b;
    }

    /* renamed from: f */
    public boolean m134293f() {
        return this.f127220f;
    }

    /* renamed from: g */
    public void m134294g(String agoraAppId) {
        this.f127218d = agoraAppId;
    }

    /* renamed from: h */
    public void m134295h(long callTimeOut) {
        this.f127219e = callTimeOut;
    }

    /* renamed from: i */
    public void m134296i(String defaultHeadImage) {
        this.f127215a = defaultHeadImage;
    }

    /* renamed from: j */
    public void m134297j(boolean enableRTCToken) {
        this.f127220f = enableRTCToken;
    }

    /* renamed from: k */
    public void m134298k(String autoFile) {
        this.f127217c = autoFile;
    }

    /* renamed from: l */
    public void m134299l(String userName, C33054f userInfo) {
        if (this.f127216b == null) {
            this.f127216b = new HashMap();
        }
        this.f127216b.put(userName, userInfo);
    }

    /* renamed from: m */
    public void m134300m(Map<String, C33054f> userMap) {
        this.f127216b.clear();
        if (userMap == null || userMap.size() <= 0) {
            return;
        }
        for (String str : userMap.keySet()) {
            C33054f c33054f = userMap.get(str);
            if (c33054f != null) {
                this.f127216b.put(str, new C33054f(c33054f.m134305b(), c33054f.m134304a()));
            } else {
                this.f127216b.put(str, null);
            }
        }
    }
}
