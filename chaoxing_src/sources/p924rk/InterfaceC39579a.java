package p924rk;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.mobile.office.bean.RemindConfig;
import com.chaoxing.mobile.office.bean.RemindInfo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: rk.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC39579a {
    @Query("select * from punch_remind_config where bindRemindId = :id or clockId1 = :id or clockId2 = :id or clockId3 = :id or clockId4 = :id or clockId5 = :id or clockId6 = :id or clockId7 = :id")
    /* renamed from: a */
    RemindConfig mo160551a(long id2);

    @Query("SELECT remindId,puid,title,content,read,repeat,priority,open,operation,looperType,happenTime,remindTime,remindType from punch_remind_config LEFT JOIN punch_remind ON punch_remind.remindId = punch_remind_config.bindRemindId where puid = :puid and (bindRemindId = :id or clockId1 = :id or clockId2 = :id or clockId3 = :id or clockId4 = :id or clockId5 = :id or clockId6 = :id or clockId7 = :id)")
    /* renamed from: b */
    RemindInfo mo160552b(long id2, String puid);

    @Insert(onConflict = 1)
    /* renamed from: c */
    long mo160553c(RemindConfig remindConfig);

    @Update
    /* renamed from: d */
    int mo160554d(RemindConfig remindConfig);

    @Query("delete from punch_remind_config where bindRemindId = :id")
    /* renamed from: e */
    int mo160555e(long id2);
}
