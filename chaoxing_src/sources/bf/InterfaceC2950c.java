package bf;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.chat.bean.MessageLimiteEntity;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: bf.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public interface InterfaceC2950c {
    @Insert(onConflict = 1)
    /* renamed from: a */
    void mo4230a(List<MessageLimiteEntity> entities);

    @Query("DELETE FROM MessageLimiteEntity WHERE uid = :uid and (:sendTime - :dividePersonTime) > sendTime")
    /* renamed from: b */
    int mo4231b(long sendTime, String uid, long dividePersonTime);

    @Query("SELECT * FROM MessageLimiteEntity WHERE uid = :uid and (sendTime > (:currentTime - :hour * 60*1000)) order by sendTime asc")
    /* renamed from: c */
    List<MessageLimiteEntity> mo4232c(String uid, int hour, long currentTime);

    @Query("SELECT * FROM MessageLimiteEntity WHERE uid = :uid and (sendTime >= (:currentTime - :divideMsgTime)) order by sendTime asc")
    /* renamed from: d */
    List<MessageLimiteEntity> mo4233d(String uid, long currentTime, long divideMsgTime);

    @Query("SELECT DISTINCT conversationId FROM MessageLimiteEntity WHERE uid = :uid")
    /* renamed from: e */
    List<String> mo4234e(String uid);

    @Query("SELECT COUNT(DISTINCT conversationId) FROM MessageLimiteEntity WHERE uid = :uid")
    /* renamed from: f */
    int mo4235f(String uid);

    @Query("SELECT * FROM MessageLimiteEntity WHERE uid = :uid order by sendTime asc")
    /* renamed from: g */
    List<MessageLimiteEntity> mo4236g(String uid);

    @Query("SELECT DISTINCT conversationId FROM MessageLimiteEntity WHERE uid = :uid and (:currentTime - :divideTime) <= sendTime")
    /* renamed from: h */
    List<String> mo4237h(long currentTime, String uid, long divideTime);

    @Insert(onConflict = 1)
    /* renamed from: i */
    void mo4238i(MessageLimiteEntity entities);
}
