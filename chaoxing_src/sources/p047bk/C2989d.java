package p047bk;

import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.fanzhou.util.C26117w;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2989d {

    /* renamed from: a */
    public static C2989d f3192a;

    /* renamed from: b */
    public static HashMap<String, String> f3193b = new HashMap<>();

    /* renamed from: b */
    public static C2989d m4505b() {
        if (f3192a == null) {
            synchronized (C2989d.class) {
                try {
                    if (f3192a == null) {
                        f3192a = new C2989d();
                    }
                } finally {
                }
            }
        }
        return f3192a;
    }

    /* renamed from: a */
    public String m4506a(String bbsid) {
        if (C26117w.m106867s(bbsid)) {
            return C2986a.f3179e;
        }
        if (!C26117w.m106867s(f3193b.get(bbsid))) {
            return f3193b.get(bbsid);
        }
        return C2986a.f3179e;
    }

    /* renamed from: c */
    public void m4507c(MirrorConfig mMirror, String bbsid) {
        if (mMirror.getIsMirror() == 1 && !C26117w.m106867s(bbsid)) {
            f3193b.put(bbsid, C2987b.m4485f(mMirror.getFid(), mMirror.getIsMirror(), mMirror.getMirrorConfig()));
        }
    }
}
