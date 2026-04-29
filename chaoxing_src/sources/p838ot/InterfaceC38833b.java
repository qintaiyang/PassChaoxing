package p838ot;

import android.content.Context;
import com.chaoxing.videoplayer.cache2.VideoCache;
import java.io.File;
import java.util.Map;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ot.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC38833b {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ot.b$a */
    public interface a {
        void onCacheAvailable(File cacheFile, String url, int percentsAvailable);
    }

    /* renamed from: a */
    void mo158605a(Context context, VideoCache videoCache);

    /* renamed from: b */
    boolean mo158606b();

    /* renamed from: c */
    void mo158607c(Context context);

    /* renamed from: d */
    boolean mo158608d(Context context, VideoCache videoCache);

    /* renamed from: e */
    void mo158609e(Context context, IMediaPlayer mediaPlayer, String url, Map<String, String> header, File cachePath);

    /* renamed from: f */
    void mo158610f(a cacheAvailableListener);

    /* renamed from: g */
    void mo158611g(Context context, VideoCache videoCache);

    void release();
}
