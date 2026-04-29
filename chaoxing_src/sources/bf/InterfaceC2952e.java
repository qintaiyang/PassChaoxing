package bf;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.chat.bean.QRcodeToChatLimiteEntity;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: bf.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface InterfaceC2952e {
    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo4241a(QRcodeToChatLimiteEntity entities);

    @Query("DELETE FROM QRcodeToChatLimiteEntity WHERE uid = :uid and (:sendTime - :dividePersonTime) > sendTime")
    /* renamed from: b */
    int mo4242b(long sendTime, String uid, long dividePersonTime);

    @Query("SELECT * FROM QRcodeToChatLimiteEntity WHERE uid = :uid and (sendTime > (:currentTime - :hour * 60*1000)) order by sendTime asc")
    /* renamed from: c */
    List<QRcodeToChatLimiteEntity> mo4243c(String uid, int hour, long currentTime);

    @Query("SELECT * FROM QRcodeToChatLimiteEntity WHERE uid = :uid and (sendTime >= (:currentTime - :divideMsgTime)) order by sendTime asc")
    /* renamed from: d */
    List<QRcodeToChatLimiteEntity> mo4244d(String uid, long currentTime, long divideMsgTime);

    @Query("SELECT DISTINCT toUid FROM QRcodeToChatLimiteEntity WHERE uid = :uid")
    /* renamed from: e */
    List<String> mo4245e(String uid);

    @Query("SELECT COUNT(DISTINCT toUid) FROM QRcodeToChatLimiteEntity WHERE uid = :uid")
    /* renamed from: f */
    int mo4246f(String uid);

    @Query("SELECT * FROM QRcodeToChatLimiteEntity WHERE uid = :uid order by sendTime asc")
    /* renamed from: g */
    List<QRcodeToChatLimiteEntity> mo4247g(String uid);

    @Query("SELECT toUid FROM QRcodeToChatLimiteEntity WHERE uid = :uid and (:currentTime - :divideTime) <= sendTime")
    /* renamed from: h */
    List<String> mo4248h(long currentTime, String uid, long divideTime);
}
