package com.chaoxing.mobile.course.persistence.p224db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.course.persistence.p224db.ClazzCache;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: com.chaoxing.mobile.course.persistence.db.dao.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC11569a {
    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo44415a(List<ClazzCache> entities);

    @Query("DELETE FROM ClazzCache")
    /* renamed from: b */
    int mo44416b();

    @Query("SELECT * FROM ClazzCache WHERE puid = :puid AND bbsid = :bbsid")
    /* renamed from: c */
    LiveData<ClazzCache> mo44417c(String puid, String bbsid);

    @Query("DELETE FROM ClazzCache WHERE puid = :puid AND chatid = :chatid")
    /* renamed from: d */
    int mo44418d(String puid, String chatid);

    @Query("SELECT * FROM ClazzCache WHERE puid = :puid AND classId = :clazzId")
    /* renamed from: e */
    ClazzCache mo44419e(String puid, String clazzId);

    @Query("SELECT * FROM ClazzCache  WHERE puid = :puid AND courseId = :courseId")
    /* renamed from: f */
    LiveData<List<ClazzCache>> mo44420f(String puid, String courseId);

    @Query("SELECT * FROM ClazzCache WHERE puid = :puid AND classId = :clazzId")
    /* renamed from: g */
    LiveData<ClazzCache> mo44421g(String puid, String clazzId);

    @Insert(onConflict = 1)
    /* renamed from: h */
    void mo44422h(ClazzCache entity);
}
