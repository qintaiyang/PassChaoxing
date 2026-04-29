package p520dp;

import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.mobile.course.persistence.C11585k;
import com.chaoxing.mobile.resource.Resource;
import java.util.ArrayList;
import java.util.List;
import p1145z4.C41869a;
import p553ep.C32877a;
import p958t6.AbstractC40203g;
import p958t6.InterfaceC40209m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32634a extends AbstractC40203g<List<AiLocalResource>> {
    @Override // p958t6.AbstractC40203g
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public List<AiLocalResource> mo131611g(Object params) throws Throwable {
        List<Resource> listM44559d = C11585k.m44556f().m44559d((String) params);
        ArrayList arrayList = new ArrayList();
        if (listM44559d != null) {
            for (Resource resource : listM44559d) {
                AiResource aiResource = new AiResource();
                aiResource.setKey(resource.getKey());
                aiResource.setTitle(C32877a.m133677c(resource));
                aiResource.setLogo(C32877a.m133676b(resource));
                aiResource.setResourceType(resource.getCataid());
                aiResource.setSubtitle(C32877a.m133675a(resource));
                aiResource.setExtJson(C41869a.m169307g(resource));
                AiLocalResource aiLocalResource = new AiLocalResource();
                aiLocalResource.setResource(aiResource);
                aiLocalResource.setSource(AiLocalResource.Source.COURSE.ordinal());
                arrayList.add(aiLocalResource);
            }
        }
        return arrayList;
    }

    public C32634a(InterfaceC40209m taskGroup) {
        super(taskGroup);
    }
}
