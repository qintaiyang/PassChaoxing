package p548ek;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.note.bean.TShareNoteDataList;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ek.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32827h {

    /* renamed from: a */
    public static C32827h f126631a = new C32827h();

    /* renamed from: a */
    public static C32827h m133638a() {
        return f126631a;
    }

    /* renamed from: b */
    public LiveData<C32518b<TShareNoteDataList>> m133639b(String puid, String fpuid, String notebookCid, String friendsGroupId, String kw2, int contSize, int maxW, int page, int pageSize) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134457o(puid, fpuid, notebookCid, friendsGroupId, kw2, contSize, maxW, page, pageSize);
    }
}
