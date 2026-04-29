package com.chaoxing.mobile.course.persistence.p224db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.course.persistence.p224db.TaskRedCount;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: com.chaoxing.mobile.course.persistence.db.dao.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC11571c {
    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo44426a(TaskRedCount taskRedCount);

    @Query("SELECT * FROM course_task_red_count WHERE puid = :puid")
    /* renamed from: b */
    LiveData<List<TaskRedCount>> mo44427b(String puid);

    @Query("SELECT * FROM course_task_red_count WHERE puid = :puid AND aid = :aid")
    /* renamed from: c */
    TaskRedCount mo44428c(String puid, String aid);
}
