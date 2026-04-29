package p383w5;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: w5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC7688a {
    @Query("select * from ai_notice_cache where (sourceType=:sourceTypeExam and startTime>=:time) or (sourceType=:sourceTypeWork  and  endTime>=:time)")
    /* renamed from: a */
    List<AiNoticeCache> mo25173a(int sourceTypeExam, int sourceTypeWork, long time);

    @Delete
    /* renamed from: b */
    void mo25174b(AiNoticeCache noticeCache);

    @Query("select * from ai_notice_cache where pushMessage>=:pushMessage")
    /* renamed from: c */
    List<AiNoticeCache> mo25175c(int pushMessage);

    @Insert(onConflict = 1)
    /* renamed from: d */
    void mo25176d(List<AiNoticeCache> noticeCacheList);

    @Query("select * from ai_notice_cache ORDER BY pushMessage DESC")
    /* renamed from: e */
    List<AiNoticeCache> mo25177e();

    @Insert
    /* renamed from: f */
    long mo25178f(AiNoticeCache noticeCache);

    @Query("select * from ai_notice_cache where (sourceType=:sourceTypeExam and startTime>=:time and readStatus =:readStatus) or (sourceType=:sourceTypeWork  and  endTime>=:time and readStatus =:readStatus)")
    /* renamed from: g */
    List<AiNoticeCache> mo25179g(int sourceTypeExam, int sourceTypeWork, long time, int readStatus);

    @Query("select * from ai_notice_cache where noticeId in (:ids) ")
    /* renamed from: h */
    List<AiNoticeCache> mo25180h(List<String> ids);

    @Query("select * from ai_notice_cache where (sourceType=:sourceTypeExam and startTime>=:startTime and startTime<=:endTime) or (sourceType=:sourceTypeWork  and  endTime>=:startTime and  endTime <=:endTime)")
    /* renamed from: i */
    List<AiNoticeCache> mo25181i(int sourceTypeExam, int sourceTypeWork, long startTime, long endTime);

    @Update(onConflict = 1)
    /* renamed from: j */
    int mo25182j(List<AiNoticeCache> noticeCaches);

    @Query("select * from ai_notice_cache ORDER BY noticeId DESC")
    /* renamed from: k */
    List<AiNoticeCache> mo25183k();
}
