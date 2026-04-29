package p548ek;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.note.InterfaceC17299a;
import com.chaoxing.mobile.note.bean.NoteRecyclebinResouceCount;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ek.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32826g {

    /* renamed from: a */
    public static C32826g f126630a = new C32826g();

    /* renamed from: b */
    public static C32826g m133633b() {
        return f126630a;
    }

    /* renamed from: a */
    public LiveData<C32518b<TData<String>>> m133634a(String str, boolean z11) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134435d(AccountManager.m97946E().m97969F().getPuid(), str, z11 ? 1 : 0);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<Integer>>> m133635c() {
        return ((InterfaceC17299a) C32535s.m132434f("https://cooperateyd.chaoxing.com/").m160426g(InterfaceC17299a.class)).m66984b(AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: d */
    public LiveData<C32518b<TData<NoteRecyclebinResouceCount>>> m133636d() {
        return ((InterfaceC17299a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC17299a.class)).m66986d(AccountManager.m97946E().m97969F().getPuid());
    }

    /* renamed from: e */
    public LiveData<C32518b<TData<String>>> m133637e(String cids) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134466w(AccountManager.m97946E().m97969F().getPuid(), cids);
    }
}
