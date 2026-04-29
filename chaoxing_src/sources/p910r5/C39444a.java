package p910r5;

import android.net.Uri;
import android.text.TextUtils;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5807m;
import p1147z6.C41879b;
import p777n5.C37875a;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C39444a implements InterfaceC39451h {

    /* renamed from: a */
    public static final String f143184a = "res_scan_page";

    /* renamed from: b */
    public static final String f143185b = "res_ai_find_agent";

    /* renamed from: c */
    public static final String f143186c = "res_ai_my_resource";

    /* renamed from: d */
    public static final String f143187d = "res_create_group_chat";

    /* renamed from: e */
    public static final String f143188e = "res_create_note";

    /* renamed from: f */
    public static final String f143189f = "res_open_chat";

    /* renamed from: g */
    public static final String f143190g = "create_work_note";

    @Override // p910r5.InterfaceC39451h
    /* renamed from: a */
    public boolean mo19379a(AiData data) {
        String answerType = data.getAnswerType();
        if ("TEXT".equals(answerType) || C5807m.f17075d.equals(answerType)) {
            AiData.CmdAnswer cmdAnswerObj = data.getCmdAnswerObj();
            if (cmdAnswerObj != null && !TextUtils.isEmpty(cmdAnswerObj.getCmd())) {
                return true;
            }
            if (!TextUtils.isEmpty(data.getAnswer())) {
                String strTrim = data.getAnswer().trim();
                if (!strTrim.trim().startsWith("http://") && !strTrim.trim().startsWith("https://") && !strTrim.trim().startsWith("cmd://")) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // p910r5.InterfaceC39451h
    /* renamed from: b */
    public AbstractC40454m mo19380b(AbstractC40445d askMessage, String msgId, AiData data) {
        String strTrim;
        AiData.CmdAnswer cmdAnswerObj = data.getCmdAnswerObj();
        if (cmdAnswerObj != null && !TextUtils.isEmpty(cmdAnswerObj.getCmd())) {
            strTrim = cmdAnswerObj.getCmd();
        } else {
            strTrim = data.getAnswer().trim();
        }
        AbstractC40454m abstractC40454mMo91619K = null;
        try {
            Uri uri = Uri.parse(strTrim);
            if (uri.getHost().startsWith(C37875a.f139872a)) {
                abstractC40454mMo91619K = C41879b.m169325b().mo91619K(askMessage, msgId, data, uri);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (abstractC40454mMo91619K == null) {
            return C5807m.m19394n("指令参数错误");
        }
        return abstractC40454mMo91619K;
    }
}
