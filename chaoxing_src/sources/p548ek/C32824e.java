package p548ek;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.CooperateNoteMembers;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataPageOffList;
import com.fanzhou.p294to.TMsg;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import java.util.HashMap;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ek.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32824e {

    /* renamed from: a */
    public static C32824e f126527a = new C32824e();

    /* renamed from: f */
    public static C32824e m133569f() {
        return f126527a;
    }

    /* renamed from: a */
    public LiveData<C32518b<TData<String>>> m133570a(String noteCid, String puids, String createrPuid, String cidJson) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134467x(noteCid, puids, createrPuid, cidJson);
    }

    /* renamed from: b */
    public LiveData<C32518b<TData<HashMap<String, Integer>>>> m133571b(String cooperatorPuid, String cidJson) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134417O(cooperatorPuid, cidJson);
    }

    /* renamed from: c */
    public LiveData<C32518b<TData<String>>> m133572c(String noteCid, String puid, String createrPuid, String cidJson) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134409G(noteCid, puid, createrPuid, cidJson);
    }

    /* renamed from: d */
    public LiveData<C32518b<TDataPageOffList<NoteInfo>>> m133573d(String updateTime, int pageSize, int mMaxW, String kw2) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134444h0(AccountManager.m97946E().m97969F().getPuid(), updateTime, pageSize, mMaxW, kw2);
    }

    /* renamed from: e */
    public LiveData<C32518b<TData<CooperateNoteMembers>>> m133574e(String noteCid, String notebookCid, String puid) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134439f(noteCid, notebookCid, puid);
    }

    /* renamed from: g */
    public LiveData<C32518b<TMsg<DynamicDataInfo>>> m133575g(String puid, String noteCid, int type, int maxW) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134458o0(puid, noteCid, type, maxW);
    }

    /* renamed from: h */
    public LiveData<C32518b<TData<PraiseResult>>> m133576h(String url) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134423U(url);
    }

    /* renamed from: i */
    public LiveData<C32518b<TData<String>>> m133577i(String noteCid, String puid, String toPuid) {
        return ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134464u(noteCid, puid, toPuid);
    }
}
