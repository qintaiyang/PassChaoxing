package p495cp;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TMsg;
import de.C32535s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p744lj.InterfaceC37468b;
import p958t6.AbstractC40203g;
import p958t6.InterfaceC40201e;
import p958t6.InterfaceC40209m;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32289c extends AbstractC40203g<List<AiIntentData>> implements InterfaceC40201e {
    @Override // p958t6.InterfaceC40201e
    /* renamed from: e */
    public boolean mo131617e(Object params) {
        return (params instanceof List) && !((List) params).isEmpty();
    }

    @Override // p958t6.AbstractC40203g
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public List<AiIntentData> mo131611g(Object params) throws Throwable {
        List<ContactPersonInfo> list = (List) params;
        ArrayList arrayList = new ArrayList();
        try {
            for (ContactPersonInfo contactPersonInfo : list) {
                AiIntentData aiIntentData = new AiIntentData();
                TMsg<UserProfile> tMsgM160413a = ((InterfaceC37468b) C32535s.m132432d("https://useryd.chaoxing.com/", true).m160426g(InterfaceC37468b.class)).m153954d(AccountManager.m97946E().m97969F().getPuid(), contactPersonInfo.getPuid(), contactPersonInfo.getUid()).execute().m160413a();
                if (tMsgM160413a != null && tMsgM160413a.getResult() == 1) {
                    UserProfile msg = tMsgM160413a.getMsg();
                    if (!TextUtils.isEmpty(msg.getPhone())) {
                        aiIntentData.setTitle(msg.getPhone());
                        aiIntentData.setSubtitle(TextUtils.isEmpty(msg.getName()) ? TextUtils.isEmpty(msg.getNick()) ? "" : msg.getNick() : msg.getName());
                        aiIntentData.setLogoUrl(msg.getPic());
                        aiIntentData.setExtraData(C40262a.m163454g(contactPersonInfo));
                        arrayList.add(aiIntentData);
                    }
                }
            }
            return arrayList;
        } catch (IOException e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    public C32289c(InterfaceC40209m taskGroup) {
        super(taskGroup);
    }
}
