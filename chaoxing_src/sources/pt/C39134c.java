package pt;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.videoplayer.cache2.CacheConfig;
import com.chaoxing.videoplayer.cache2.VideoCache;
import com.chaoxing.videoplayer.model.ClarityItem;
import ie.C33960f;
import ie.C33964j;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p838ot.InterfaceC38833b;
import p897qt.C39321a;
import p961t9.C40262a;
import tt.C40353d;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import yt.C41765c;
import yt.C41771i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39134c implements InterfaceC38833b {

    /* renamed from: b */
    public static volatile C39134c f142287b;

    /* renamed from: a */
    public final ExecutorService f142288a = Executors.newSingleThreadExecutor();

    @Override // p838ot.InterfaceC38833b
    /* renamed from: b */
    public boolean mo158606b() {
        return false;
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: d */
    public boolean mo158608d(Context context, VideoCache videoCache) {
        return false;
    }

    /* renamed from: j */
    public static VideoCache m159353j(Context context, C40353d videoSource, String oriUrl, CacheConfig cacheConfig) {
        try {
            VideoCache videoCache = new VideoCache();
            if (videoSource != null) {
                String strM163934e = videoSource.m163934e();
                videoCache.setCacheId(TextUtils.isEmpty(strM163934e) ? m159352i(oriUrl) : strM163934e);
                videoCache.setObjectId(strM163934e);
                videoCache.setUrl(videoSource.m163936g());
                ClarityItem clarityItemM163931b = videoSource.m163931b();
                if (clarityItemM163931b == null || TextUtils.isEmpty(clarityItemM163931b.getType())) {
                    videoCache.setClarity(ClarityItem.f95263HD);
                } else {
                    videoCache.setClarity(clarityItemM163931b.getType());
                }
                if (videoSource.m163939j() != null) {
                    try {
                        videoCache.setData(C40262a.m163454g(videoSource.m163939j()));
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            } else {
                videoCache.setCacheId(m159352i(oriUrl));
                videoCache.setUrl(oriUrl);
                videoCache.setClarity(ClarityItem.f95263HD);
            }
            videoCache.setCacheConfig(cacheConfig);
            videoCache.setCacheDir(new File(C41771i.m168980c(context.getApplicationContext()), videoCache.getCacheId()).getAbsolutePath());
            return videoCache;
        } catch (Throwable th3) {
            th3.printStackTrace();
            return null;
        }
    }

    /* renamed from: k */
    public static C39134c m159354k() {
        if (f142287b == null) {
            synchronized (C39134c.class) {
                try {
                    if (f142287b == null) {
                        f142287b = new C39134c();
                    }
                } finally {
                }
            }
        }
        return f142287b;
    }

    /* renamed from: l */
    public static void m159355l(IjkMediaPlayer mediaPlayer, VideoCache videoCache) {
        CacheConfig cacheConfig;
        if (videoCache == null || (cacheConfig = videoCache.getCacheConfig()) == null || cacheConfig.getCacheMode() == 0) {
            return;
        }
        File file = new File(videoCache.getCacheDir(), videoCache.getClarity());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "cache-map");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file, videoCache.getCacheId() + ".tmp");
        File file4 = new File(file2, "map_" + videoCache.getCacheId() + ".tmp");
        mediaPlayer.setOption(1, "cache_file_path", file3.getAbsolutePath());
        mediaPlayer.setOption(1, "cache_map_path", file4.getAbsolutePath());
        mediaPlayer.setOption(1, "parse_cache_map", 1L);
        mediaPlayer.setOption(1, "auto_save_map", 1L);
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: a */
    public void mo158605a(final Context context, final VideoCache videoCache) {
        this.f142288a.execute(new Runnable() { // from class: pt.b
            @Override // java.lang.Runnable
            public final void run() {
                C39134c.m159351h(context, videoCache);
            }
        });
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: c */
    public void mo158607c(Context context) {
        try {
            C41765c.m168907a(new File(C41771i.m168980c(context)));
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: g */
    public void mo158611g(Context context, VideoCache videoCache) {
        if (videoCache == null) {
            return;
        }
        String cacheDir = videoCache.getCacheDir();
        if (TextUtils.isEmpty(cacheDir)) {
            return;
        }
        C41765c.m168907a(new File(cacheDir));
    }

    /* renamed from: h */
    public static /* synthetic */ void m159351h(Context context, VideoCache videoCache) {
        try {
            C39321a.m160038d().m160039a(context, videoCache);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: i */
    public static String m159352i(String url) throws NoSuchAlgorithmException {
        String strM137169c = C33964j.m137169c(url);
        if (C33960f.m137137m(strM137169c)) {
            return "md_" + strM137169c;
        }
        return "";
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: f */
    public void mo158610f(InterfaceC38833b.a cacheAvailableListener) {
    }

    @Override // p838ot.InterfaceC38833b
    public void release() {
    }

    @Override // p838ot.InterfaceC38833b
    /* renamed from: e */
    public void mo158609e(Context context, IMediaPlayer mediaPlayer, String url, Map<String, String> header, File cachePath) {
    }
}
