package p520dp;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.resource.Resource;
import hk.C33659h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1145z4.C41869a;
import p553ep.C32877a;
import p958t6.AbstractC40203g;
import p958t6.InterfaceC40209m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32635b extends AbstractC40203g<List<AiLocalResource>> {
    @Override // p958t6.AbstractC40203g
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public List<AiLocalResource> mo131611g(Object params) throws Throwable {
        String str = (String) params;
        List<NoticeInfo> listM136098J = C33659h.m136085t(C8104e.m30969l().m30979m()).m136098J(str, 0, 0, null, 0);
        ArrayList arrayList = new ArrayList();
        if (listM136098J != null && !listM136098J.isEmpty()) {
            for (NoticeInfo noticeInfo : listM136098J) {
                if (!TextUtils.isEmpty(noticeInfo.getTitle()) && noticeInfo.getTitle().contains(str)) {
                    arrayList.add(noticeInfo);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Resource resourceM51770i = C13436b.m51763g().m51770i((NoticeInfo) it.next());
            if (resourceM51770i != null) {
                AiResource aiResource = new AiResource();
                aiResource.setKey(resourceM51770i.getKey());
                aiResource.setTitle(C32877a.m133677c(resourceM51770i));
                aiResource.setLogo(C32877a.m133676b(resourceM51770i));
                aiResource.setResourceType(resourceM51770i.getCataid());
                aiResource.setSubtitle(C32877a.m133675a(resourceM51770i));
                aiResource.setExtJson(C41869a.m169307g(resourceM51770i));
                AiLocalResource aiLocalResource = new AiLocalResource();
                aiLocalResource.setResource(aiResource);
                aiLocalResource.setSource(AiLocalResource.Source.NOTICE.ordinal());
                arrayList2.add(aiLocalResource);
            }
        }
        return arrayList2;
    }

    public C32635b(InterfaceC40209m taskGroup) {
        super(taskGroup);
    }
}
