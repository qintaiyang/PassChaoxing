package p353t5;

import androidx.room.Dao;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Upsert;
import com.chaoxing.aicore.persistent.message.p174db.model.AiRobotCache;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: t5.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC7275c {
    @Query("select * from ai_robot_cache where robot_id =:robotId and source=:source")
    /* renamed from: a */
    AiRobotCache mo24436a(String robotId, String source);

    @Update
    /* renamed from: b */
    void mo24437b(AiRobotCache robotCache);

    @Upsert
    /* renamed from: c */
    void mo24438c(AiRobotCache robotCache);

    @Query("select * from ai_robot_cache where source =:source and robot_id in (:robotIds)")
    /* renamed from: d */
    List<AiRobotCache> mo24439d(List<String> robotIds, String source);
}
