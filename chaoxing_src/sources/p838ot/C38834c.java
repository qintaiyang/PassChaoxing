package p838ot;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.chaoxing.videoplayer.cache2.VideoCache;
import com.danikula.videocache.C25467i;
import com.danikula.videocache.InterfaceC25453d;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import p838ot.InterfaceC38833b;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import yt.C41765c;
import yt.C41771i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ot.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C38834c implements InterfaceC38833b, InterfaceC25453d {

    /* renamed from: f */
    public static C38834c f141650f;

    /* renamed from: a */
    public C25467i f141651a;

    /* renamed from: b */
    public File f141652b;

    /* renamed from: c */
    public boolean f141653c;

    /* renamed from: d */
    public InterfaceC38833b.a f141654d;

    /* renamed from: e */
    public C38835d f141655e = new C38835d();

    @Override // p838ot.InterfaceC38833b
    /* renamed from: d */
    public boolean mo158608d(Context context, VideoCache videoCache) throws IOException {
        if (videoCache == null) {
            return false;
        }
        String url = videoCache.getUrl();
        if (TextUtils.isEmpty(url)) {
            return false;
        }
        C25467i c25467iM158613i = m158613i(context.getApplicationContext(), TextUtils.isEmpty(videoCache.getCacheDir()) ? new File(videoCache.getCacheDir()) : null);
        if (c25467iM158613i != null) {
            url = c25467iM158613i.m104157j(url);
        }
        return !url.startsWith("http");
    }

    /* renamed from: i */
    public static C25467i m158613i(Context context, File file) throws IOException {
        if (file == null) {
            return m158612h(context);
        }
        if (m158614j().f141652b == null || m158614j().f141652b.getAbsolutePath().equals(file.getAbsolutePath())) {
            C25467i c25467i = m158614j().f141651a;
            if (c25467i != null) {
                return c25467i;
            }
            C38834c c38834cM158614j = m158614j();
            C25467i c25467iM158616l = m158614j().m158616l(context, file);
            c38834cM158614j.f141651a = c25467iM158616l;
            return c25467iM158616l;
        }
        C25467i c25467i2 = m158614j().f141651a;
        if (c25467i2 != null) {
            c25467i2.m104165r();
        }
        C38834c c38834cM158614j2 = m158614j();
        C25467i c25467iM158616l2 = m158614j().m158616l(context, file);
        c38834cM158614j2.f141651a = c25467iM158616l2;
        return c25467iM158616l2;
    }

    /* renamed from: j */
    public static synchronized C38834c m158614j() {
        try {
            if (f141650f == null) {
                f141650f = new C38834c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f141650f;
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: b */
    public boolean mo158606b() {
        return this.f141653c;
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: e */
    public void mo158609e(Context context, IMediaPlayer mediaPlayer, String originUrl, Map<String, String> header, File cachePath) throws IOException {
        Map<String, String> map = C38835d.f141656a;
        map.clear();
        if (header != null) {
            map.putAll(header);
        }
        if (originUrl.startsWith("http") && !originUrl.contains(C25467i.f97028i) && !originUrl.contains(".m3u8")) {
            C25467i c25467iM158613i = m158613i(context.getApplicationContext(), cachePath);
            if (c25467iM158613i != null) {
                String strM104157j = c25467iM158613i.m104157j(originUrl);
                boolean zStartsWith = strM104157j.startsWith("http");
                this.f141653c = !zStartsWith;
                if (zStartsWith) {
                    c25467iM158613i.m104163p(this, originUrl);
                }
                originUrl = strM104157j;
            }
        } else if (!originUrl.startsWith("http") && !originUrl.startsWith("rtmp") && !originUrl.startsWith("rtsp") && !originUrl.contains(".m3u8")) {
            this.f141653c = true;
        }
        try {
            mediaPlayer.setDataSource(context, Uri.parse(originUrl), header);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: f */
    public void mo158610f(InterfaceC38833b.a cacheAvailableListener) {
        this.f141654d = cacheAvailableListener;
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: g */
    public void mo158611g(Context context, VideoCache videoCache) {
        if (videoCache == null) {
            return;
        }
        String url = videoCache.getUrl();
        File file = !TextUtils.isEmpty(videoCache.getCacheDir()) ? new File(videoCache.getCacheDir()) : null;
        if (!TextUtils.isEmpty(url)) {
            if (file != null) {
                C41765c.m168907a(file);
            }
        } else if (file == null) {
            C41765c.m168907a(new File(C41771i.m168980c(context)));
        } else {
            C41765c.m168907a(file);
        }
    }

    /* renamed from: k */
    public C25467i m158615k(Context context) {
        return new C25467i.b(context.getApplicationContext()).m104177g(this.f141655e).m104172b();
    }

    /* renamed from: m */
    public void m158617m(C25467i proxy) {
        this.f141651a = proxy;
    }

    @Override // com.danikula.videocache.InterfaceC25453d
    public void onCacheAvailable(File cacheFile, String url, int percentsAvailable) {
        InterfaceC38833b.a aVar = this.f141654d;
        if (aVar != null) {
            aVar.onCacheAvailable(cacheFile, url, percentsAvailable);
        }
    }

    @Override // p838ot.InterfaceC38833b
    public void release() {
        C25467i c25467i = this.f141651a;
        if (c25467i != null) {
            try {
                c25467i.m104168u(this);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: h */
    public static C25467i m158612h(Context context) {
        C25467i c25467i = m158614j().f141651a;
        if (c25467i == null) {
            C38834c c38834cM158614j = m158614j();
            C25467i c25467iM158615k = m158614j().m158615k(context);
            c38834cM158614j.f141651a = c25467iM158615k;
            return c25467iM158615k;
        }
        return c25467i;
    }

    /* renamed from: l */
    public C25467i m158616l(Context context, File file) {
        if (!file.exists()) {
            file.mkdir();
        }
        C25467i.b bVar = new C25467i.b(context);
        bVar.m104174d(file);
        bVar.m104177g(this.f141655e);
        this.f141652b = file;
        return bVar.m104172b();
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: c */
    public void mo158607c(Context context) {
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: a */
    public void mo158605a(Context context, VideoCache videoCache) {
    }
}
