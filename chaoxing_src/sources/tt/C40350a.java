package tt;

import com.chaoxing.videoplayer.cache2.VideoCache;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40350a {

    /* renamed from: a */
    public String f147026a;

    /* renamed from: b */
    public Map<String, String> f147027b;

    /* renamed from: c */
    public float f147028c;

    /* renamed from: d */
    public boolean f147029d;

    /* renamed from: e */
    public VideoCache f147030e;

    /* renamed from: f */
    public String f147031f;

    /* renamed from: a */
    public Map<String, String> m163845a() {
        return this.f147027b;
    }

    /* renamed from: b */
    public String m163846b() {
        return this.f147031f;
    }

    /* renamed from: c */
    public float m163847c() {
        return this.f147028c;
    }

    /* renamed from: d */
    public String m163848d() {
        return this.f147026a;
    }

    /* renamed from: e */
    public VideoCache m163849e() {
        return this.f147030e;
    }

    /* renamed from: f */
    public boolean m163850f() {
        return this.f147029d;
    }

    /* renamed from: g */
    public void m163851g(boolean looping) {
        this.f147029d = looping;
    }

    /* renamed from: h */
    public void m163852h(Map<String, String> mapHeadData) {
        this.f147027b = mapHeadData;
    }

    /* renamed from: i */
    public void m163853i(String overrideExtension) {
        this.f147031f = overrideExtension;
    }

    /* renamed from: j */
    public void m163854j(float speed) {
        this.f147028c = speed;
    }

    /* renamed from: k */
    public void m163855k(String url) {
        this.f147026a = url;
    }

    /* renamed from: l */
    public void m163856l(VideoCache videoCache) {
        this.f147030e = videoCache;
    }

    public C40350a(String url, Map<String, String> mapHeadData, boolean loop, float speed, VideoCache videoCache, String overrideExtension) {
        this.f147026a = url;
        this.f147027b = mapHeadData;
        this.f147029d = loop;
        this.f147028c = speed;
        this.f147030e = videoCache;
        this.f147031f = overrideExtension;
    }
}
