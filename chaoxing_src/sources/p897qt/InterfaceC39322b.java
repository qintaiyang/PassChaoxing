package p897qt;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.videoplayer.cache2.VideoCache;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: qt.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC39322b {
    @Query("delete FROM video_cache where cacheId=:cacheId")
    /* renamed from: a */
    int mo160044a(String cacheId);

    @Insert(onConflict = 1)
    /* renamed from: b */
    void mo160045b(VideoCache videoCache);

    @Query("SELECT * FROM video_cache ORDER BY updateTime DESC")
    /* renamed from: c */
    List<VideoCache> mo160046c();

    @Query("SELECT * FROM video_cache WHERE objectId= :objectId")
    /* renamed from: d */
    VideoCache mo160047d(String objectId);

    @Query("delete FROM video_cache")
    /* renamed from: e */
    void mo160048e();

    @Query("SELECT * FROM video_cache WHERE cacheId = :cacheId")
    /* renamed from: f */
    VideoCache mo160049f(String cacheId);

    @Query("SELECT * FROM video_cache WHERE url= :url")
    /* renamed from: g */
    VideoCache mo160050g(String url);
}
