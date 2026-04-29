package bf;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.chat.bean.LimiteSendTypeData;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: bf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface InterfaceC2948a {
    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo4226a(LimiteSendTypeData entities);

    @Query("SELECT * FROM LimiteSendTypeData WHERE fid = :fid")
    /* renamed from: b */
    LimiteSendTypeData mo4227b(String fid);
}
