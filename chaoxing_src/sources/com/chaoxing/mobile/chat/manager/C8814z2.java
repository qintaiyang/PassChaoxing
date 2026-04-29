package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.activity.C0264s;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.dao.C6761a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.chat.MessageSpecies;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.NoticeOperInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSSQLiteInstrumentation;
import de.C32518b;
import de.C32535s;
import hk.C33655d;
import hk.C33659h;
import hk.C33660i;
import hk.C33666o;
import ie.C33960f;
import java.io.IOException;
import java.io.StringReader;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import nr.C38003h;
import org.greenrobot.eventbus.EventBus;
import p052bx.C3031a;
import p1063wv.C41243d;
import p514df.C32561l0;
import p624he.C33627c;
import p658ik.C33992n;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40283b;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.z2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8814z2 {

    /* renamed from: e */
    public static final String f29535e = "MessageManager";

    /* renamed from: f */
    public static List<MessageSpecies> f29536f;

    /* renamed from: g */
    public static MessageSpecies f29537g;

    /* renamed from: h */
    public static Executor f29538h = C10881c.m41482b(2, 2, 10);

    /* renamed from: i */
    public static int f29539i = 0;

    /* renamed from: j */
    public static String f29540j;

    /* renamed from: k */
    public static String f29541k;

    /* renamed from: l */
    public static C8814z2 f29542l;

    /* renamed from: m */
    public static List<NoticeInfo> f29543m;

    /* renamed from: a */
    public Context f29544a;

    /* renamed from: b */
    public C40283b f29545b;

    /* renamed from: c */
    public Handler f29546c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public boolean f29547d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$a */
    public class a implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f29548a;

        public a(final String val$url) {
            this.f29548a = val$url;
        }

        /* renamed from: a */
        public String m34297a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM135959g = C33627c.m135959g(this.f29548a);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strM135959g;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM34297a = m34297a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM34297a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$b */
    public class b implements InterfaceC40499d<List<NoticeInfo>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f29550a;

        public b(final InterfaceC24110v val$operable) {
            this.f29550a = val$operable;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<NoticeInfo> noticeInfoList) {
            InterfaceC24110v interfaceC24110v = this.f29550a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
            if (noticeInfoList == null || noticeInfoList.isEmpty()) {
                return;
            }
            C8814z2.this.m34285n(noticeInfoList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            InterfaceC24110v interfaceC24110v = this.f29550a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$c */
    public class c implements InterfaceC40498c<List<NoticeInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.z2$c$a */
        public class a extends C2815a<TData<String>> {
            public a() {
            }
        }

        public c() {
        }

        /* renamed from: a */
        public List<NoticeInfo> m34299a() throws InterruptedException {
            TData tData;
            String strM135959g;
            NBSRunnableInstrumentation.preRunMethod(this);
            int iM136155z = C33659h.m136085t(C8814z2.this.f29544a).m136155z();
            String strM136087A = C33659h.m136085t(C8814z2.this.f29544a).m136087A();
            List<NoticeInfo> listM136121g0 = C33659h.m136085t(C8814z2.this.f29544a).m136121g0(0, 0);
            C33659h.m136085t(C8814z2.this.f29544a).m136156z0();
            C33655d.m136028m(C8814z2.this.f29544a).m136041t();
            try {
                strM135959g = C33627c.m135959g(C21883s.m87016d0(C8814z2.this.f29544a, iM136155z + "", strM136087A));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (!TextUtils.isEmpty(strM135959g)) {
                tData = (TData) C41243d.m166798a().m107936s(strM135959g, new a().m2969g());
            } else {
                tData = null;
            }
            if (tData != null && tData.getResult() == 1) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM136121g0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<NoticeInfo> doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<NoticeInfo> listM34299a = m34299a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM34299a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$d */
    public class d implements InterfaceC40499d<Object> {
        public d() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            C19073m.m75081t(C8814z2.this.f29544a).m75095N("0");
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$e */
    public class e implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ List f29555a;

        public e(final List val$noticeInfoList) {
            this.f29555a = val$noticeInfoList;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NoticeOperInfo noticeOperInfoM34296z;
            NBSRunnableInstrumentation.preRunMethod(this);
            C33660i c33660iM136161l = C33660i.m136161l(C8814z2.this.f29544a);
            for (NoticeInfo noticeInfo : this.f29555a) {
                if (noticeInfo != null && (noticeOperInfoM34296z = C8814z2.this.m34296z(noticeInfo, 1)) != null) {
                    c33660iM136161l.m136166n(noticeOperInfoM34296z);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$f */
    public class f implements InterfaceC24110v {
        public f() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            C8814z2.this.m34279M();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$g */
    public class g implements InterfaceC40499d<String> {
        public g() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            EventBus.getDefault().post(new C32561l0());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$h */
    public class h implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f29559a;

        public h(final String val$url) {
            this.f29559a = val$url;
        }

        /* renamed from: a */
        public String m34301a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM135959g = C33627c.m135959g(this.f29559a);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strM135959g;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM34301a = m34301a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM34301a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int unused = C8814z2.f29539i = new C38003h(C8814z2.this.f29544a).m156540i();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$j */
    public class j implements Observer<C32518b<TDataList<MessageSpecies>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f29561a;

        public j(final boolean val$getNoticeNoReadCount) {
            this.f29561a = val$getNoticeNoReadCount;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TDataList<MessageSpecies>> response) {
            if (response.m132376g()) {
                C8814z2.this.f29547d = false;
                TDataList<MessageSpecies> tDataList = response.f125855c;
                if (tDataList != null) {
                    if (tDataList.getResult() == 1) {
                        C8814z2.this.m34272F(tDataList.getJsonData());
                        List<MessageSpecies> list = tDataList.getData().getList();
                        for (int size = list.size() - 1; size >= 0; size--) {
                            MessageSpecies messageSpecies = list.get(size);
                            if (messageSpecies.getType() != 2 && messageSpecies.getType() != 3 && messageSpecies.getType() != 7 && messageSpecies.getType() != 13) {
                                if (C8814z2.f29536f != null && messageSpecies.getUpdateTime() <= 0) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 < C8814z2.f29536f.size()) {
                                            MessageSpecies messageSpecies2 = (MessageSpecies) C8814z2.f29536f.get(i11);
                                            if (messageSpecies2.getType() == messageSpecies.getType()) {
                                                messageSpecies.setUpdateTime(messageSpecies2.getUpdateTime());
                                                break;
                                            }
                                            i11++;
                                        }
                                    }
                                }
                            } else {
                                list.remove(size);
                            }
                        }
                        List unused = C8814z2.f29536f = list;
                    }
                    C8814z2.this.m34270C(this.f29561a);
                }
                EventBus.getDefault().post(new C32561l0());
                return;
            }
            if (response.m132373d()) {
                C8814z2.this.f29547d = false;
                C6335d.m22919d().m23008u().mo22907e(C8814z2.f29535e, "loadMessageSpecies e = " + response.f125856d);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$k */
    public class k implements InterfaceC40499d<Integer> {

        /* renamed from: a */
        public final /* synthetic */ boolean f29563a;

        public k(final boolean val$getNoticeNoReadCount) {
            this.f29563a = val$getNoticeNoReadCount;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer count) {
            if (this.f29563a) {
                C19073m.m75081t(C8814z2.this.f29544a).m75106x();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$l */
    public class l implements InterfaceC40498c<Integer> {
        public l() {
        }

        /* renamed from: a */
        public Integer m34304a() throws InterruptedException, SQLException {
            Cursor cursorRawQuery;
            NBSRunnableInstrumentation.preRunMethod(this);
            SQLiteDatabase sQLiteDatabaseM163641i = C8814z2.this.f29545b.m163641i();
            String[] strArr = {"idx_select_notice_4"};
            if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                cursorRawQuery = sQLiteDatabaseM163641i.rawQuery("SELECT count(name) FROM sqlite_master WHERE name = ? ", strArr);
            } else {
                cursorRawQuery = NBSSQLiteInstrumentation.rawQuery(sQLiteDatabaseM163641i, "SELECT count(name) FROM sqlite_master WHERE name = ? ", strArr);
            }
            int count = cursorRawQuery.getCount();
            cursorRawQuery.close();
            if (count != 1) {
                if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                    sQLiteDatabaseM163641i.execSQL("delete from list_noticeinfo where rowid not in ( select min(rowid) from list_noticeinfo group by puid,id,sendTag)");
                } else {
                    NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, "delete from list_noticeinfo where rowid not in ( select min(rowid) from list_noticeinfo group by puid,id,sendTag)");
                }
                if (C6761a.m24584m(sQLiteDatabaseM163641i, C33666o.f128696d)) {
                    if (!C0264s.m968a(sQLiteDatabaseM163641i)) {
                        sQLiteDatabaseM163641i.execSQL("create unique index if not exists idx_select_notice_4 on list_noticeinfo(puid,id,sendTag)");
                    } else {
                        NBSSQLiteInstrumentation.execSQL(sQLiteDatabaseM163641i, "create unique index if not exists idx_select_notice_4 on list_noticeinfo(puid,id,sendTag)");
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() throws InterruptedException, SQLException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM34304a = m34304a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM34304a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$m */
    public class m implements InterfaceC40499d<Integer> {
        public m() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer count) {
            if (count == null) {
                return;
            }
            MessageSpecies messageSpeciesM34295y = C8814z2.this.m34295y();
            messageSpeciesM34295y.setShowNum(1);
            messageSpeciesM34295y.setNoRead(count.intValue());
            EventBus.getDefault().post(new C32561l0());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$n */
    public class n implements InterfaceC40498c<Integer> {
        public n() {
        }

        /* renamed from: a */
        public Integer m34306a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(C33659h.m136085t(C8814z2.this.f29544a).m136149w());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Integer doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM34306a = m34306a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM34306a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$o */
    public class o implements InterfaceC24110v {
        public o() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            C8814z2.this.m34279M();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$p */
    public class p implements InterfaceC40499d<String> {
        public p() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            EventBus.getDefault().post(new C32561l0());
            EventBus.getDefault().post(new C33992n());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$q */
    public class q implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f29570a;

        public q(final String val$url) {
            this.f29570a = val$url;
        }

        /* renamed from: a */
        public String m34308a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM135959g = C33627c.m135959g(this.f29570a);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return strM135959g;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM34308a = m34308a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM34308a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.z2$r */
    public class r implements InterfaceC40499d<String> {
        public r() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String s11) {
            EventBus.getDefault().post(new C32561l0());
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* renamed from: E */
    public static void m34258E() {
        f29536f = null;
        f29540j = null;
        f29541k = null;
        f29537g = null;
    }

    /* renamed from: B */
    public synchronized void m34269B(final boolean getNoticeNoReadCount) {
        try {
            final String puid = AccountManager.m97946E().m97969F().getPuid();
            if (TextUtils.isEmpty(puid)) {
                return;
            }
            if (this.f29547d) {
                return;
            }
            this.f29547d = true;
            C6335d.m22919d().m23008u().mo22909i(f29535e, "loadMessageSpecies...");
            List<MessageSpecies> list = f29536f;
            if (list == null || list.isEmpty()) {
                f29540j = null;
                f29541k = null;
            }
            final String strM34288q = m34288q();
            this.f29546c.post(new Runnable() { // from class: com.chaoxing.mobile.chat.manager.y2
                @Override // java.lang.Runnable
                public final void run() {
                    C8814z2.m34259a(this.f29523a, puid, strM34288q, getNoticeNoReadCount);
                }
            });
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: J */
    public void m34276J(int type) {
        m34277K(type, 1);
    }

    /* renamed from: K */
    public void m34277K(int type, int count) {
        MessageSpecies messageSpeciesM34293w = type == 3 ? f29537g : m34293w(type);
        if (messageSpeciesM34293w == null || messageSpeciesM34293w.getNoRead() < count) {
            return;
        }
        messageSpeciesM34293w.setNoRead(messageSpeciesM34293w.getNoRead() - count);
        EventBus.getDefault().post(new C32561l0());
    }

    /* renamed from: t */
    public static C8814z2 m34267t(Context mContext) {
        if (f29542l == null) {
            f29542l = new C8814z2(mContext.getApplicationContext());
        }
        return f29542l;
    }

    /* renamed from: A */
    public int m34268A() {
        return f29539i;
    }

    /* renamed from: C */
    public void m34270C(boolean getNoticeNoReadCount) {
        if (getNoticeNoReadCount) {
            m34279M();
        }
        C40496a.m164886b().mo31222a(new l()).mo31205b(new k(getNoticeNoReadCount));
    }

    /* renamed from: D */
    public void m34271D() {
        new Thread(new i()).start();
    }

    /* renamed from: H */
    public void m34274H() {
        new C38003h(this.f29544a).m156545n();
        m34271D();
    }

    /* renamed from: L */
    public void m34278L(int count, boolean unread) {
        MessageSpecies messageSpecies = f29537g;
        if (messageSpecies != null) {
            if (unread) {
                messageSpecies.setNoRead(messageSpecies.getNoRead() + count);
            } else {
                messageSpecies.setNoRead(messageSpecies.getNoRead() - count);
            }
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* renamed from: i */
    public void m34280i() {
        List<MessageSpecies> list = f29536f;
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < f29536f.size(); i11++) {
                f29536f.get(i11).setNoRead(0);
            }
        }
        m34274H();
        m34284m(new o());
        C40496a.m164887c().m31224b(new q(C21883s.m87001c0(this.f29544a, null)), f29538h).mo31205b(new p());
    }

    /* renamed from: j */
    public void m34281j() {
        if (f29536f == null) {
            return;
        }
        for (int i11 = 0; i11 < f29536f.size(); i11++) {
            MessageSpecies messageSpecies = f29536f.get(i11);
            if (messageSpecies.getType() != 3) {
                messageSpecies.setNoRead(0);
            }
        }
        m34274H();
        C40496a.m164887c().m31224b(new a(C21883s.m87001c0(this.f29544a, null)), f29538h).mo31205b(new r());
    }

    /* renamed from: k */
    public void m34282k(List<String> listSpeciesId) {
        if (listSpeciesId == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < listSpeciesId.size(); i11++) {
            String str = listSpeciesId.get(i11);
            MessageSpecies messageSpeciesM34292v = m34292v(str);
            if (messageSpeciesM34292v != null && messageSpeciesM34292v.getType() != 3 && messageSpeciesM34292v.getNoRead() > 0) {
                messageSpeciesM34292v.setNoRead(0);
                sb2.append(str);
                sb2.append(",");
                if (messageSpeciesM34292v.getType() != 7 && messageSpeciesM34292v.getType() == 13) {
                    m34274H();
                }
            }
        }
        EventBus.getDefault().post(new C32561l0());
        if (sb2.length() == 0) {
            return;
        }
        C40496a.m164887c().m31224b(new h(C21883s.m87001c0(this.f29544a, sb2.toString())), f29538h).mo31205b(new g());
    }

    /* renamed from: l */
    public void m34283l() {
        if (f29536f == null) {
            return;
        }
        for (int i11 = 0; i11 < f29536f.size(); i11++) {
            MessageSpecies messageSpecies = f29536f.get(i11);
            if (messageSpecies.getType() == 3) {
                messageSpecies.setNoRead(0);
            }
        }
        m34284m(new f());
    }

    /* renamed from: o */
    public void m34286o(int type) {
        List<MessageSpecies> list = f29536f;
        if (list == null) {
            return;
        }
        for (MessageSpecies messageSpecies : list) {
            if (messageSpecies.getType() == type) {
                messageSpecies.setNoRead(0);
            }
        }
    }

    /* renamed from: p */
    public boolean m34287p() {
        if (f29536f == null) {
            return false;
        }
        for (int i11 = 0; i11 < f29536f.size(); i11++) {
            if (f29536f.get(i11).getType() == 7) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public int m34290s() {
        MessageSpecies messageSpecies;
        List<MessageSpecies> list = f29536f;
        int noRead = 0;
        if (list == null) {
            return 0;
        }
        for (MessageSpecies messageSpecies2 : list) {
            if (messageSpecies2.getShowNum() == 1) {
                noRead += messageSpecies2.getNoRead();
            }
        }
        return (!C39327a.f142999E || (messageSpecies = f29537g) == null) ? noRead : noRead + messageSpecies.getNoRead();
    }

    /* renamed from: u */
    public MessageSpecies m34291u(String uniqueId) {
        if (f29536f != null && !TextUtils.isEmpty(uniqueId)) {
            for (MessageSpecies messageSpecies : f29536f) {
                if (uniqueId.equals(messageSpecies.getUniqueId())) {
                    return messageSpecies;
                }
            }
        }
        return null;
    }

    /* renamed from: v */
    public MessageSpecies m34292v(String id2) {
        if (f29536f != null && !TextUtils.isEmpty(id2)) {
            for (MessageSpecies messageSpecies : f29536f) {
                if (id2.equals(messageSpecies.getId() + "")) {
                    return messageSpecies;
                }
            }
        }
        return null;
    }

    /* renamed from: w */
    public MessageSpecies m34293w(int type) {
        List<MessageSpecies> list = f29536f;
        if (list == null) {
            return null;
        }
        for (MessageSpecies messageSpecies : list) {
            if (type == messageSpecies.getType()) {
                return messageSpecies;
            }
        }
        return null;
    }

    /* renamed from: x */
    public List<MessageSpecies> m34294x() {
        return f29536f;
    }

    /* renamed from: y */
    public MessageSpecies m34295y() {
        if (f29537g == null) {
            f29537g = new MessageSpecies();
        }
        return f29537g;
    }

    /* renamed from: z */
    public NoticeOperInfo m34296z(NoticeInfo noticeInfo, int status) {
        if (noticeInfo == null) {
            return null;
        }
        NoticeOperInfo noticeOperInfo = new NoticeOperInfo();
        noticeOperInfo.setId(noticeInfo.getId());
        noticeOperInfo.setStatus(status);
        noticeOperInfo.setInsert_time(System.currentTimeMillis());
        noticeOperInfo.setIdCode(noticeInfo.getIdCode());
        noticeOperInfo.setTop(noticeInfo.getTop());
        noticeOperInfo.setIsread(noticeInfo.getIsread());
        noticeOperInfo.setFolderId(noticeInfo.getFolderId());
        noticeOperInfo.setSendTag(noticeInfo.getSendTag());
        noticeOperInfo.setRedDot(1);
        return noticeOperInfo;
    }

    public C8814z2(Context mContext) {
        this.f29544a = mContext;
        this.f29545b = C40283b.m163634g(mContext);
    }

    /* renamed from: a */
    public static /* synthetic */ void m34259a(C8814z2 c8814z2, String str, String str2, boolean z11) {
        c8814z2.getClass();
        ((InterfaceC41629a) C32535s.m132434f(C21883s.f80762D).m160426g(InterfaceC41629a.class)).m168567b0(str, f29540j, C21883s.f80763a, str2).observeForever(c8814z2.new j(z11));
    }

    /* renamed from: F */
    public final void m34272F(String json) {
        if (!TextUtils.isEmpty(json)) {
            C3031a c3031a = new C3031a(new StringReader(json));
            try {
                try {
                    try {
                        c3031a.mo4721h();
                        while (true) {
                            if (!c3031a.mo4723i0()) {
                                break;
                            }
                            if (TextUtils.equals(c3031a.mo4734s0(), "data")) {
                                c3031a.mo4721h();
                                while (c3031a.mo4723i0()) {
                                    if (TextUtils.equals(c3031a.mo4734s0(), "sign")) {
                                        f29540j = c3031a.mo4739w0();
                                        try {
                                            return;
                                        } catch (IOException e11) {
                                            return;
                                        }
                                    }
                                    c3031a.mo4717I0();
                                }
                                c3031a.mo4737v();
                            } else {
                                c3031a.mo4717I0();
                            }
                        }
                        c3031a.mo4737v();
                        c3031a.close();
                    } catch (IOException e12) {
                        e12.printStackTrace();
                    }
                } catch (IOException e13) {
                    e13.printStackTrace();
                    c3031a.close();
                }
            } finally {
                try {
                    c3031a.close();
                } catch (IOException e112) {
                    e112.printStackTrace();
                }
            }
        }
    }

    /* renamed from: G */
    public void m34273G(String uniqueId) {
        MessageSpecies messageSpeciesM34291u = m34291u(uniqueId);
        if (messageSpeciesM34291u != null && messageSpeciesM34291u.getNoRead() > 0) {
            messageSpeciesM34291u.setNoRead(0);
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* renamed from: I */
    public void m34275I(String uniqueId) {
        MessageSpecies messageSpeciesM34291u = m34291u(uniqueId);
        if (messageSpeciesM34291u != null && messageSpeciesM34291u.getNoRead() > 0) {
            messageSpeciesM34291u.setNoRead(messageSpeciesM34291u.getNoRead() - 1);
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* renamed from: M */
    public void m34279M() {
        C40496a.m164886b().mo31222a(new n()).mo31205b(new m());
    }

    /* renamed from: m */
    public final void m34284m(InterfaceC24110v operable) {
        C40496a.m164887c().m31224b(new c(), f29538h).mo31205b(new b(operable));
    }

    /* renamed from: n */
    public final void m34285n(List<NoticeInfo> noticeInfoList) {
        C40496a.m164886b().mo31222a(new e(noticeInfoList)).mo31205b(new d());
    }

    /* renamed from: q */
    public final String m34288q() {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        String str = "";
        if (unitConfigInfos == null) {
            return "";
        }
        Iterator<UnitConfigInfo> it = unitConfigInfos.iterator();
        while (it.hasNext()) {
            str = str + it.next().getFid() + ",";
        }
        if (!C33960f.m137127c(str)) {
            return str.substring(0, str.length() - 1);
        }
        return str;
    }

    /* renamed from: r */
    public void m34289r(String uniqueId, boolean isRead) {
        MessageSpecies messageSpeciesM34291u = m34291u(uniqueId);
        if (messageSpeciesM34291u != null) {
            if (!isRead && messageSpeciesM34291u.getNoRead() > 0) {
                messageSpeciesM34291u.setNoRead(messageSpeciesM34291u.getNoRead() - 1);
                EventBus.getDefault().post(new C32561l0());
            }
            if (messageSpeciesM34291u.getAllCount() > 0) {
                messageSpeciesM34291u.setAllCount(messageSpeciesM34291u.getAllCount() - 1);
            }
        }
    }
}
