package p520dp;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37771h;
import p1145z4.C41869a;
import p553ep.C32877a;
import p958t6.AbstractC40203g;
import p958t6.InterfaceC40209m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dp.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32637d extends AbstractC40203g<List<AiLocalResource>> {
    @Override // p958t6.AbstractC40203g
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public List<AiLocalResource> mo131611g(Object params) throws Throwable {
        String str = (String) params;
        ArrayList arrayList = new ArrayList();
        for (ResourceLog resourceLog : C37771h.m155367z(C8104e.m30969l().m30979m()).m155392v(AccountManager.m97946E().m97969F().getUid())) {
            Resource resource = resourceLog.getResource();
            if (resource != null) {
                String strM133677c = C32877a.m133677c(resource);
                StringBuilder sb2 = new StringBuilder("");
                if (!TextUtils.isEmpty(strM133677c)) {
                    sb2.append(strM133677c);
                }
                if (sb2.toString().toUpperCase().contains(str.toUpperCase())) {
                    arrayList.add(resourceLog);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Resource resource2 = ((ResourceLog) it.next()).getResource();
            if (resource2 != null) {
                AiResource aiResource = new AiResource();
                aiResource.setKey(resource2.getKey());
                aiResource.setTitle(C32877a.m133677c(resource2));
                aiResource.setLogo(C32877a.m133676b(resource2));
                aiResource.setResourceType(resource2.getCataid());
                aiResource.setSubtitle(C32877a.m133675a(resource2));
                aiResource.setExtJson(C41869a.m169307g(resource2));
                AiLocalResource aiLocalResource = new AiLocalResource();
                aiLocalResource.setResource(aiResource);
                aiLocalResource.setSource(AiLocalResource.Source.RECENT.ordinal());
                arrayList2.add(aiLocalResource);
            }
        }
        return arrayList2;
    }

    public C32637d(InterfaceC40209m taskGroup) {
        super(taskGroup);
    }
}
