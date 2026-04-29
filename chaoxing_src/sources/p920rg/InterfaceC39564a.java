package p920rg;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.mobile.courseschedule.bean.ScheduleInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: rg.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC39564a {
    @Query("delete from schedule_info where puid = :puid")
    /* renamed from: a */
    int mo160516a(String puid);

    @Insert(onConflict = 1)
    /* renamed from: b */
    long mo160517b(ScheduleInfo scheduleInfo);

    @Update
    /* renamed from: c */
    int mo160518c(ScheduleInfo scheduleInfo);

    @Query("select * from schedule_info where puid = :puid")
    /* renamed from: d */
    ScheduleInfo mo160519d(String puid);
}
