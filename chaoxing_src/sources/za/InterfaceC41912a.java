package za;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.dao.care.SpecialCareInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: za.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC41912a {
    @Insert(onConflict = 1)
    /* renamed from: a */
    long[] mo169491a(List<SpecialCareInfo> entities);

    @Query("DELETE FROM special_care_info")
    /* renamed from: b */
    int mo169492b();

    @Insert(onConflict = 1)
    /* renamed from: c */
    void mo169493c(SpecialCareInfo entity);

    @Query("SELECT * FROM special_care_info")
    /* renamed from: d */
    List<SpecialCareInfo> mo169494d();

    @Query("DELETE FROM special_care_info Where ftuid = :ftuid")
    int delete(String ftuid);
}
