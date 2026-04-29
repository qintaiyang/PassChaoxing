package p495cp;

import android.text.Spannable;
import android.text.TextUtils;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import java.util.ArrayList;
import java.util.List;
import p958t6.AbstractC40203g;
import p958t6.InterfaceC40201e;
import p958t6.InterfaceC40209m;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cp.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32290d extends AbstractC40203g<List<AiIntentData>> implements InterfaceC40201e {
    @Override // p958t6.InterfaceC40201e
    /* renamed from: e */
    public boolean mo131617e(Object params) {
        return (params instanceof List) && !((List) params).isEmpty();
    }

    @Override // p958t6.AbstractC40203g
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public List<AiIntentData> mo131611g(Object params) throws Throwable {
        ArrayList arrayList = new ArrayList();
        for (ContactPersonInfo contactPersonInfo : (List) params) {
            AiIntentData aiIntentData = new AiIntentData();
            aiIntentData.setTitle(contactPersonInfo.getName());
            aiIntentData.setLogoUrl(contactPersonInfo.getPic());
            aiIntentData.setExtraData(C40262a.m163454g(contactPersonInfo));
            EMConversation conversation = EMClient.getInstance().chatManager().getConversation(contactPersonInfo.getUid());
            if (conversation != null) {
                Spannable spannableM33846S0 = C8768q1.m33733O0(C8104e.m30969l().m30979m()).m33846S0(conversation.getLastMessage(), new ArrayList(), false, false);
                if (spannableM33846S0 != null) {
                    aiIntentData.setSubtitle(spannableM33846S0.toString());
                }
            } else {
                String description = contactPersonInfo.getDescription();
                if (TextUtils.isEmpty(description)) {
                    description = contactPersonInfo.getDept();
                }
                aiIntentData.setSubtitle(description);
            }
            arrayList.add(aiIntentData);
        }
        return arrayList;
    }

    public C32290d(InterfaceC40209m taskGroup) {
        super(taskGroup);
    }
}
