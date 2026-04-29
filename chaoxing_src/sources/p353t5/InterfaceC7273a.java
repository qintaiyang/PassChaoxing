package p353t5;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.chaoxing.aicore.persistent.message.p174db.model.AiMessageCache;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: t5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC7273a {
    @Query("select * from ai_message_cache where robot_id=:robotId and s_conversation_id=:conId and platform=:platform order by create_time desc limit :count ")
    /* renamed from: a */
    List<AiMessageCache> mo24411a(String robotId, String conId, String platform, int count);

    @Query("delete from ai_message_cache where msg_id=:msgId")
    /* renamed from: b */
    int mo24412b(String msgId);

    @Query("SELECT COUNT(1) FROM ai_message_cache where (platform='star' or platform is null) and create_time<:endTime")
    /* renamed from: c */
    int mo24413c(long endTime);

    @Query("select * from ai_message_cache where s_conversation_id=:conId and platform=:platform order by create_time desc limit :count ")
    /* renamed from: d */
    List<AiMessageCache> mo24414d(String conId, String platform, int count);

    @Delete
    /* renamed from: e */
    void mo24415e(AiMessageCache messageCache);

    @Insert(onConflict = 1)
    /* renamed from: f */
    long mo24416f(AiMessageCache messageCache);

    @Query("select * from ai_message_cache where robot_id=:robotId and platform=:platform and create_time<:endTime order by create_time desc limit :count")
    /* renamed from: g */
    List<AiMessageCache> mo24417g(String robotId, long endTime, String platform, int count);

    @Query("select * from ai_message_cache where msg_id=:msgId")
    /* renamed from: h */
    AiMessageCache mo24418h(String msgId);

    @Query("update ai_message_cache set extra=:messageExtra where msg_id=:msgId")
    /* renamed from: i */
    int mo24419i(String msgId, String messageExtra);

    @Insert
    /* renamed from: j */
    long mo24420j(AiMessageCache messageCache);

    @Update
    /* renamed from: k */
    int mo24421k(AiMessageCache messageCache);

    @Query("select * from ai_message_cache")
    /* renamed from: l */
    List<AiMessageCache> mo24422l();

    @Query("select * from ai_message_cache where (platform='star' or platform is null) and create_time>=:startTime order by create_time desc")
    /* renamed from: m */
    List<AiMessageCache> mo24423m(long startTime);

    @Query("select * from ai_message_cache where robot_id=:robotId and platform=:platform and create_time>=:startTime order by create_time desc")
    /* renamed from: n */
    List<AiMessageCache> mo24424n(String robotId, long startTime, String platform);

    @Query("select * from ai_message_cache where (platform='star' or platform is null) and create_time<:endTime order by create_time desc limit :count")
    /* renamed from: o */
    List<AiMessageCache> mo24425o(long endTime, int count);

    @Query("select COUNT(1) from ai_message_cache where robot_id=:robotId and create_time<:endTime and platform=:platform")
    /* renamed from: p */
    int mo24426p(String robotId, long endTime, String platform);

    @Query("select * from ai_message_cache where robot_id=:robotId and s_conversation_id=:conId and platform=:platform and create_time<:endTime order by create_time desc limit :count")
    /* renamed from: q */
    List<AiMessageCache> mo24427q(String robotId, String conId, long endTime, String platform, int count);

    @Query("select COUNT(1) from ai_message_cache where robot_id=:robotId and s_conversation_id=:conId and create_time<:endTime and platform=:platform")
    /* renamed from: r */
    int mo24428r(String robotId, String conId, long endTime, String platform);

    @Query("select * from ai_message_cache where robot_id=:robotId and platform=:platform order by create_time desc limit :count ")
    /* renamed from: s */
    List<AiMessageCache> mo24429s(String robotId, String platform, int count);

    @Query("select * from ai_message_cache where s_conversation_id=:conId and delete_state=0 and platform=:platform and create_time>:startTime order by create_time desc limit :count")
    /* renamed from: t */
    List<AiMessageCache> mo24430t(String conId, long startTime, String platform, int count);
}
