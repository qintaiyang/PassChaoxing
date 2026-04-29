package p924rk;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.mobile.office.bean.RemindInfo;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: rk.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC39581c {
    @Query("delete from punch_remind where remindId = :id and puid = :puid")
    /* renamed from: a */
    int mo160559a(long id2, String puid);

    @Query("select * from punch_remind where puid = :puid")
    /* renamed from: b */
    List<RemindInfo> mo160560b(String puid);

    @Update
    /* renamed from: c */
    int mo160561c(RemindInfo remindInfo);

    @Query("select * from punch_remind where remindId = :id and puid = :puid")
    /* renamed from: d */
    RemindInfo mo160562d(long id2, String puid);

    @Insert(onConflict = 1)
    /* renamed from: e */
    long mo160563e(RemindInfo remindInfo);
}
