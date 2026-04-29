package p897qt;

import android.content.Context;
import androidx.annotation.NonNull;
import com.chaoxing.videoplayer.cache2.VideoCache;
import com.chaoxing.videoplayer.cache2.p269db.VideoCacheDatabase;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C39321a {

    /* renamed from: a */
    public static volatile C39321a f142982a;

    /* renamed from: d */
    public static C39321a m160038d() {
        if (f142982a == null) {
            synchronized (C39321a.class) {
                try {
                    if (f142982a == null) {
                        f142982a = new C39321a();
                    }
                } finally {
                }
            }
        }
        return f142982a;
    }

    /* renamed from: a */
    public void m160039a(@NonNull Context context, @NonNull VideoCache videoCache) {
        Context applicationContext = context.getApplicationContext();
        VideoCache videoCacheMo160049f = VideoCacheDatabase.m102369h(applicationContext).mo102370i().mo160049f(videoCache.getCacheId());
        if (videoCacheMo160049f != null) {
            videoCache.setCreateTime(videoCacheMo160049f.getCreateTime());
            videoCache.setUpdateTime(System.currentTimeMillis());
        } else {
            videoCache.setCreateTime(System.currentTimeMillis());
            videoCache.setUpdateTime(System.currentTimeMillis());
        }
        VideoCacheDatabase.m102369h(applicationContext).mo102370i().mo160045b(videoCache);
    }

    /* renamed from: b */
    public void m160040b(@NonNull Context context) {
        VideoCacheDatabase.m102369h(context.getApplicationContext()).mo102370i().mo160048e();
    }

    /* renamed from: c */
    public boolean m160041c(@NonNull Context context, @NonNull String cacheId) {
        if (VideoCacheDatabase.m102369h(context.getApplicationContext()).mo102370i().mo160044a(cacheId) > 0) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public List<VideoCache> m160042e(@NonNull Context context) {
        return VideoCacheDatabase.m102369h(context.getApplicationContext()).mo102370i().mo160046c();
    }

    /* renamed from: f */
    public VideoCache m160043f(@NonNull Context context, @NonNull String objectId) {
        return VideoCacheDatabase.m102369h(context.getApplicationContext()).mo102370i().mo160047d(objectId);
    }
}
