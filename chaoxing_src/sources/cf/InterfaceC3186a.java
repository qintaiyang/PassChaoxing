package cf;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import com.chaoxing.mobile.chat.dao.cmd.ChatCmdMessageBean;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Dao
/* renamed from: cf.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC3186a {
    @Insert(onConflict = 1)
    /* renamed from: a */
    long[] mo5481a(List<ChatCmdMessageBean> entities);

    @Query("DELETE FROM chat_cmd_message_info")
    /* renamed from: b */
    int mo5482b();

    @Insert(onConflict = 1)
    /* renamed from: c */
    void mo5483c(ChatCmdMessageBean entity);

    @Query("DELETE FROM chat_cmd_message_info Where messageId = :messageId")
    int delete(String messageId);

    @Query("SELECT * FROM chat_cmd_message_info")
    List<ChatCmdMessageBean> getAll();
}
