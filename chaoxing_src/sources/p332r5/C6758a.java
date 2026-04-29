package p332r5;

import android.net.Uri;
import android.text.TextUtils;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.persistent.message.C5281m;
import p287n5.C6290a;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: r5.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6758a implements InterfaceC6765h {

    /* renamed from: a */
    public static final String f20317a = "res_scan_page";

    /* renamed from: b */
    public static final String f20318b = "res_ai_find_agent";

    /* renamed from: c */
    public static final String f20319c = "res_ai_my_resource";

    /* renamed from: d */
    public static final String f20320d = "res_create_group_chat";

    /* renamed from: e */
    public static final String f20321e = "res_create_note";

    /* renamed from: f */
    public static final String f20322f = "res_open_chat";

    /* renamed from: g */
    public static final String f20323g = "create_work_note";

    @Override // p332r5.InterfaceC6765h
    /* renamed from: a */
    public boolean mo16119a(AiData data) {
        String answerType = data.getAnswerType();
        if (C5281m.f15347c.equals(answerType) || C5281m.f15348d.equals(answerType)) {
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

    @Override // p332r5.InterfaceC6765h
    /* renamed from: b */
    public AbstractC7384m mo16120b(AbstractC7375d askMessage, String msgId, AiData data) {
        String strTrim;
        AiData.CmdAnswer cmdAnswerObj = data.getCmdAnswerObj();
        if (cmdAnswerObj != null && !TextUtils.isEmpty(cmdAnswerObj.getCmd())) {
            strTrim = cmdAnswerObj.getCmd();
        } else {
            strTrim = data.getAnswer().trim();
        }
        AbstractC7384m abstractC7384mMo26143K = null;
        try {
            Uri uri = Uri.parse(strTrim);
            if (uri.getHost().startsWith(C6290a.f19385a)) {
                abstractC7384mMo26143K = C7910b.m26178b().mo26143K(askMessage, msgId, data, uri);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (abstractC7384mMo26143K == null) {
            return C5281m.m16134n("指令参数错误");
        }
        return abstractC7384mMo26143K;
    }
}
