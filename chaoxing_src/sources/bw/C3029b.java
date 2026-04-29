package bw;

import android.content.Context;
import java.io.File;
import java.util.List;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bw.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C3029b extends AbstractC3028a {

    /* renamed from: d */
    public static C3029b f3309d = null;

    /* renamed from: e */
    public static final String f3310e = "files";

    /* renamed from: f */
    public static final String f3311f = "images";

    /* renamed from: g */
    public static final String f3312g = "voice";

    /* renamed from: h */
    public static final String f3313h = "web_cache";

    /* renamed from: i */
    public static final String f3314i = "video_cache";

    /* renamed from: j */
    public static final String f3315j = "mail_file";

    /* renamed from: k */
    public static final String f3316k = "opds_cover";

    /* renamed from: l */
    public static final String f3317l = "resource_cover";

    /* renamed from: m */
    public static final String f3318m = "site_cover";

    /* renamed from: n */
    public static final String f3319n = "icon";

    /* renamed from: o */
    public static final String f3320o = "beautiful_library_photo";

    /* renamed from: c */
    public Context f3321c;

    @Override // bw.AbstractC3028a
    /* renamed from: d */
    public List<File> mo4685d() {
        return null;
    }

    /* renamed from: j */
    public static synchronized C3029b m4691j() {
        try {
            if (f3309d == null) {
                f3309d = new C3029b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f3309d;
    }

    @Override // bw.AbstractC3028a
    /* renamed from: g */
    public void mo4688g(Context context) {
        this.f3321c = context.getApplicationContext();
        m4682a("images", new File(C39258a.m159704f(this.f3321c).getDirectory(), "images"));
        m4682a(f3316k, new File(C39258a.m159704f(this.f3321c).getDirectory(), "images"));
        m4682a(f3317l, new File(C39258a.m159704f(this.f3321c).getDirectory(), "images"));
        m4682a(f3318m, new File(C39258a.m159704f(this.f3321c).getDirectory(), "covers"));
        m4682a("icon", new File(C39258a.m159704f(this.f3321c).getDirectory(), "icons"));
        m4682a(f3320o, new File(m4686e("images"), "pho"));
        m4682a(f3315j, new File(C39258a.m159704f(this.f3321c).getDirectory(), f3315j));
        m4682a("voice", new File(C39258a.m159704f(this.f3321c).getDirectory(), "voice"));
        m4682a(f3313h, new File(C39258a.m159704f(this.f3321c).getDirectory(), f3313h));
        m4682a(f3314i, new File(C39258a.m159704f(this.f3321c).getDirectory(), f3314i));
        m4682a("files", new File(C39258a.m159704f(this.f3321c).getDirectory(), "files"));
    }

    @Override // bw.AbstractC3028a
    /* renamed from: h */
    public void mo4689h() {
    }

    @Override // bw.AbstractC3028a
    /* renamed from: i */
    public void mo4690i() {
    }
}
