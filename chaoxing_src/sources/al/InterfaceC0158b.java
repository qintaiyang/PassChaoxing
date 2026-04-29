package al;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecordNew;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: al.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface InterfaceC0158b {
    @Query("SELECT * FROM records_coursePlay_new WHERE video_id = :videoId AND chapter_id = :chapterId AND puid = :puid")
    /* renamed from: a */
    CoursePlayRecordNew mo899a(String videoId, String chapterId, String puid);

    @Query("SELECT * FROM records_coursePlay_new WHERE video_id = :videoId AND chapter_id = :chapterId AND puid = :puid AND courseId = :courseId AND classId = :classId")
    /* renamed from: b */
    CoursePlayRecordNew mo900b(String courseId, String classId, String videoId, String chapterId, String puid);

    @Insert(onConflict = 1)
    /* renamed from: c */
    void mo901c(List<CoursePlayRecordNew> record);

    @Insert(onConflict = 1)
    /* renamed from: d */
    void mo902d(CoursePlayRecordNew record);

    @Update(onConflict = 1)
    /* renamed from: e */
    void mo903e(CoursePlayRecordNew record);
}
