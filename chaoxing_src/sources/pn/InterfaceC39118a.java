package pn;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Query;
import androidx.room.Upsert;
import com.chaoxing.mobile.study.home.mainpage2.school.p254db.model.SchoolAppCache;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: pn.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public interface InterfaceC39118a {
    @Delete
    /* renamed from: a */
    int mo159266a(SchoolAppCache app);

    @Upsert
    /* renamed from: b */
    void mo159267b(SchoolAppCache app);

    @Query("select * from school_app_cache order by create_time desc")
    /* renamed from: c */
    List<SchoolAppCache> mo159268c();

    @Query("delete from school_app_cache")
    /* renamed from: d */
    void mo159269d();

    @Query("select * from school_app_cache order by create_time desc limit :count")
    /* renamed from: e */
    List<SchoolAppCache> mo159270e(int count);

    @Query("delete from school_app_cache where cata_id=:cataId and app_key=:key")
    /* renamed from: f */
    int mo159271f(String cataId, String key);
}
