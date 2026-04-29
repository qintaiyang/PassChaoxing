package ms;

import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.PersonGroup;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ls.InterfaceC37553a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ms.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37809d {

    /* renamed from: a */
    public static final String f139541a = "ContactDataUtil";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$a */
    public class a implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139542a;

        public a(final Observer val$observer) {
            this.f139542a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataApiResponse) {
            Observer observer = this.f139542a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$b */
    public class b implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139543a;

        public b(final Observer val$observer) {
            this.f139543a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataApiResponse) {
            Observer observer = this.f139543a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$c */
    public class c implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139544a;

        public c(final Observer val$observer) {
            this.f139544a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            Observer observer = this.f139544a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$d */
    public class d implements Observer<C32518b<TMsgList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139545a;

        public d(final Observer val$observer) {
            this.f139545a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsgList<ContactPersonInfo>> tDataApiResponse) {
            Observer observer = this.f139545a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$e */
    public class e implements Observer<C32518b<TMsg<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139546a;

        public e(final Observer val$observer) {
            this.f139546a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<ContactPersonInfo>> tDataApiResponse) {
            Observer observer = this.f139546a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$f */
    public class f implements Observer<C32518b<TDataList<PersonGroup>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139547a;

        public f(final Observer val$observer) {
            this.f139547a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<PersonGroup>> tDataApiResponse) {
            Observer observer = this.f139547a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$g */
    public class g implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139548a;

        public g(final Observer val$observer) {
            this.f139548a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataApiResponse) {
            Observer observer = this.f139548a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$h */
    public class h implements Observer<C32518b<TDataList<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139549a;

        public h(final Observer val$observer) {
            this.f139549a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<ContactPersonInfo>> tDataApiResponse) {
            Observer observer = this.f139549a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$i */
    public class i implements Observer<C32518b<TData<PersonGroup>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139550a;

        public i(final Observer val$observer) {
            this.f139550a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<PersonGroup>> tDataApiResponse) {
            Observer observer = this.f139550a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$j */
    public class j implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139551a;

        public j(final Observer val$observer) {
            this.f139551a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            Observer observer = this.f139551a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$k */
    public class k implements Observer<C32518b<TDataList<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139552a;

        public k(final Observer val$observer) {
            this.f139552a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<String>> tDataApiResponse) {
            Observer observer = this.f139552a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$l */
    public class l implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139553a;

        public l(final Observer val$observer) {
            this.f139553a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            Observer observer = this.f139553a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$m */
    public class m implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139554a;

        public m(final Observer val$observer) {
            this.f139554a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            Observer observer = this.f139554a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ms.d$n */
    public class n implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f139555a;

        public n(final Observer val$observer) {
            this.f139555a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            Observer observer = this.f139555a;
            if (observer != null) {
                observer.onChanged(tDataApiResponse);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m155481a(Observer observer, C32518b c32518b) {
        if (observer != null) {
            observer.onChanged(c32518b);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m155482b(Observer observer, C32518b c32518b) {
        if (observer != null) {
            observer.onChanged(c32518b);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m155483c(Observer observer, C32518b c32518b) {
        if (observer != null) {
            observer.onChanged(c32518b);
        }
    }

    /* renamed from: d */
    public static void m155484d(String tid, String puid, String name, Observer<C32518b<TData<PersonGroup>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154406l(tid, puid, name).observeForever(new i(observer));
    }

    /* renamed from: e */
    public static void m155485e(String tid, String puid, String gid, String puids, String tids, Observer<C32518b<TDataList<ContactPersonInfo>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154395a(tid, puid, gid, puids, tids).observeForever(new h(observer));
    }

    /* renamed from: f */
    public static void m155486f(String uid, String puid, String followedUid, String followedPuid, String gids, String alias, Observer<C32518b<TDataList<ContactPersonInfo>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154413s(uid, puid, followedUid, followedPuid, gids, alias, "1").observeForever(new b(observer));
    }

    /* renamed from: g */
    public static void m155487g(String tid, String puid, String ogid, String gid, String tids, String puids, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154408n(tid, puid, ogid, gid, tids, puids).observeForever(new n(observer));
    }

    /* renamed from: h */
    public static void m155488h(String uid, String puid, String followedUid, String followedPuid, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154381D(uid, puid, followedUid, followedPuid).observeForever(new c(observer));
    }

    /* renamed from: i */
    public static void m155489i(String tid, String puid, String gid, String tids, String puids, Observer<C32518b<TDataList<String>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154415u(tid, puid, gid, tids, puids).observeForever(new k(observer));
    }

    /* renamed from: j */
    public static void m155490j(String tid, String puid, String gid, String gids, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154401g(tid, puid, gid, gids).observeForever(new j(observer));
    }

    /* renamed from: k */
    public static void m155491k(int isfollower, int topsign, int page, int pageSize, final Observer<C32518b<TDataList<ContactPersonInfo>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154394Q(isfollower, topsign, page, pageSize).observeForever(new Observer() { // from class: ms.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C37809d.m155481a(observer, (C32518b) obj);
            }
        });
    }

    /* renamed from: l */
    public static void m155492l(int isfollower, int topsign, int page, int pageSize, Observer<C32518b<TDataList<ContactPersonInfo>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154390M(isfollower, topsign, page, pageSize, 1).observeForever(new a(observer));
    }

    /* renamed from: p */
    public static void m155496p(String uids, String puids, Observer<C32518b<TMsgList<ContactPersonInfo>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154419y(uids, puids).observeForever(new d(observer));
    }

    /* renamed from: q */
    public static void m155497q(String tid, String puid, int page, int pageSize, Observer<C32518b<TDataList<PersonGroup>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154379B(tid, puid, page, pageSize).observeForever(new f(observer));
    }

    /* renamed from: r */
    public static void m155498r(String tid, String puid, int page, int pageSize, Observer<C32518b<TDataList<ContactPersonInfo>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154402h(tid, puid, page, pageSize).observeForever(new g(observer));
    }

    /* renamed from: s */
    public static void m155499s(String tid, String puid, String gid, String name, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154397c(tid, puid, gid, name).observeForever(new l(observer));
    }

    /* renamed from: t */
    public static String m155500t(String uid) {
        return uid.contains(",,") ? m155500t(uid.replace(",,", ",")) : uid;
    }

    /* renamed from: u */
    public static void m155501u(String tid, String puid, String gids, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://learn.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154398d(tid, puid, gids).observeForever(new m(observer));
    }

    /* renamed from: v */
    public static LiveData<C32518b<TMsg<ContactPersonInfo>>> m155502v(String myPuid, String puid, String uid) {
        return ((InterfaceC37553a) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154378A(myPuid, puid, uid);
    }

    /* renamed from: w */
    public static void m155503w(String myPuid, String puid, String uid, Observer<C32518b<TMsg<ContactPersonInfo>>> observer) {
        ((InterfaceC37553a) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154378A(myPuid, puid, uid).observeForever(new e(observer));
    }

    /* renamed from: m */
    public static void m155493m(String uids, String puids, final Observer<C32518b<TDataListNew<ContactPersonInfo>>> observer) {
        C6335d.m22919d().mo22935D("getPersonsByPost");
        ((InterfaceC37553a) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154380C(AccountManager.m97946E().m97969F().getPuid(), uids, puids).observeForever(new Observer() { // from class: ms.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C37809d.m155483c(observer, (C32518b) obj);
            }
        });
    }

    /* renamed from: n */
    public static LiveData<C32518b<TDataListNew<ContactPersonInfo>>> m155494n(String event, String uids, String puids) {
        C6335d.m22919d().m23008u().mo22909i(f139541a, "getPersonsByPostNew 3= " + uids + " ;puid= " + puids);
        if (C26117w.m106867s(event)) {
            event = InterfaceC24198n.f91146a;
        }
        if (!C26117w.m106867s(uids)) {
            if (uids.contains("undefined")) {
                uids = uids.replace("undefined", "");
            }
            if (uids.contains(",,")) {
                uids = uids.replace(",,", ",");
            }
            if (uids.endsWith(",")) {
                uids = uids.substring(0, uids.length() - 1);
            }
        }
        if (!C26117w.m106867s(puids)) {
            if (puids.contains("undefined")) {
                puids = puids.replace("undefined", "");
            }
            if (puids.contains(",,")) {
                puids = puids.replace(",,", ",");
            }
            if (puids.endsWith(",")) {
                puids = puids.substring(0, puids.length() - 1);
            }
        }
        return ((InterfaceC37553a) C32535s.m132434f("https://useryd.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154392O(event, AccountManager.m97946E().m97969F().getPuid(), uids, puids);
    }

    /* renamed from: o */
    public static void m155495o(String event, String uids, String puids, final Observer<C32518b<TDataListNew<ContactPersonInfo>>> observer) {
        LiveData<C32518b<TDataListNew<ContactPersonInfo>>> liveDataM155494n;
        if ((!C26117w.m106867s(uids) || !C26117w.m106867s(puids)) && (liveDataM155494n = m155494n(event, uids, puids)) != null) {
            liveDataM155494n.observeForever(new Observer() { // from class: ms.b
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C37809d.m155482b(observer, (C32518b) obj);
                }
            });
        }
    }
}
