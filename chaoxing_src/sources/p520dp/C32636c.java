package p520dp;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.resource.Resource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1145z4.C41869a;
import p553ep.C32877a;
import p958t6.AbstractC40203g;
import p958t6.InterfaceC40209m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dp.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32636c extends AbstractC40203g<List<AiLocalResource>> {
    @Override // p958t6.AbstractC40203g
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public List<AiLocalResource> mo131611g(Object params) throws Throwable {
        String str = (String) params;
        List<Note> listM67586r = C17373o.m67576n(C8104e.m30969l().m30979m()).m67586r(str, null);
        ArrayList arrayList = new ArrayList();
        if (listM67586r != null && !listM67586r.isEmpty()) {
            for (Note note : listM67586r) {
                if (!TextUtils.isEmpty(note.getTitle()) && note.getTitle().contains(str)) {
                    arrayList.add(note);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Resource resourceM51769h = C13436b.m51763g().m51769h((Note) it.next());
            if (resourceM51769h != null) {
                AiResource aiResource = new AiResource();
                aiResource.setKey(resourceM51769h.getKey());
                aiResource.setTitle(C32877a.m133677c(resourceM51769h));
                aiResource.setLogo(C32877a.m133676b(resourceM51769h));
                aiResource.setResourceType(resourceM51769h.getCataid());
                aiResource.setSubtitle(C32877a.m133675a(resourceM51769h));
                aiResource.setExtJson(C41869a.m169307g(resourceM51769h));
                AiLocalResource aiLocalResource = new AiLocalResource();
                aiLocalResource.setResource(aiResource);
                aiLocalResource.setSource(AiLocalResource.Source.NOTE.ordinal());
                arrayList2.add(aiLocalResource);
            }
        }
        return arrayList2;
    }

    public C32636c(InterfaceC40209m taskGroup) {
        super(taskGroup);
    }
}
