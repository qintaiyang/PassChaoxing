package p920rg;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.mobile.courseschedule.bean.WeekInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: rg.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC39566c {
    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo160523a(List<WeekInfo> weekInfos);

    @Update
    /* renamed from: b */
    int mo160524b(WeekInfo weekInfo);

    @Query("delete from week_info where puid = :puid")
    /* renamed from: c */
    int mo160525c(String puid);

    @Query("select * from week_info where puid = :puid")
    /* renamed from: d */
    List<WeekInfo> mo160526d(String puid);

    @Query("select * from week_info where puid = :puid and week = :week")
    /* renamed from: e */
    WeekInfo mo160527e(String puid, String week);

    @Query("delete from week_info where puid = :puid and week = :week")
    /* renamed from: f */
    int mo160528f(String puid, String week);
}
