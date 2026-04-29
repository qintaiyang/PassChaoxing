package p1020vl;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.robot.bean.HelpEntity;
import com.chaoxing.mobile.robot.bean.ReplyEntity;
import com.chaoxing.mobile.robot.bean.RobotEntity;
import de.C32518b;
import java.util.List;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vl.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC40761a {
    @InterfaceC40242f("/ai-ans/chat/get-help-document-json")
    /* renamed from: a */
    LiveData<C32518b<List<HelpEntity>>> m165634a();

    @InterfaceC40242f("/ai-ans/chat/quit-chat-mode")
    /* renamed from: b */
    LiveData<C32518b<ReplyEntity>> m165635b(@InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("mode") String mode);

    @InterfaceC40242f("/ai-ans/chat/send-chat-msg")
    LiveData<C32518b<RobotEntity>> query(@InterfaceC40256t("msg") String msg);
}
