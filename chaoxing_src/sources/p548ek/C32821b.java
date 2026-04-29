package p548ek;

import androidx.lifecycle.LiveData;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import java.util.HashMap;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ek.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32821b {

    /* renamed from: a */
    public static C32821b f126505a = new C32821b();

    /* renamed from: c */
    public static C32821b m133529c() {
        return f126505a;
    }

    /* renamed from: a */
    public LiveData<C32518b<TData<String>>> m133530a(HashMap<String, String> map) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134422T(map);
    }

    /* renamed from: b */
    public LiveData<C32518b<TDataList<ContactPersonInfo>>> m133531b(String puid, String usersGroupId, int page, int pageSize) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3178d).m160426g(InterfaceC33095a.class)).m134421S(puid, usersGroupId, page, pageSize);
    }
}
