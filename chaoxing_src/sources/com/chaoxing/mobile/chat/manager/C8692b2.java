package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import bf.C2958k;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.TopBean;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.httpclient.ResponseData2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p010a9.InterfaceC0113c;
import p1063wv.C41243d;
import p544ef.C32810a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8692b2 extends C10880b {

    /* renamed from: f */
    public static final String f28466f = "ConversationTopManager";

    /* renamed from: g */
    public static C8692b2 f28467g = null;

    /* renamed from: h */
    public static final int f28468h = 1;

    /* renamed from: i */
    public static final int f28469i = 2;

    /* renamed from: j */
    public static final int f28470j = 1;

    /* renamed from: k */
    public static final int f28471k = 0;

    /* renamed from: l */
    public static final String f28472l = "sp_tops_sync";

    /* renamed from: b */
    public List<TopBean> f28473b;

    /* renamed from: c */
    public boolean f28474c;

    /* renamed from: d */
    public Comparator<TopBean> f28475d;

    /* renamed from: e */
    public boolean f28476e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.b2$a */
    public class a implements InterfaceC39534f<ResponseData2<List<TopBean>>> {

        /* renamed from: a */
        public final /* synthetic */ String f28477a;

        public a(final String val$puid) {
            this.f28477a = val$puid;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseData2<List<TopBean>>> call, Throwable throwable) {
            C6335d.m22919d().m23008u().mo22908e(C8692b2.f28466f, "getSessionTopList...", throwable);
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseData2<List<TopBean>>> call, C39533e0<ResponseData2<List<TopBean>>> response) {
            if (response.m160417g() && response.m160413a() != null) {
                List<TopBean> data = response.m160413a().getData();
                if (data != null && !data.isEmpty()) {
                    C6335d.m22919d().m23008u().mo22909i(C8692b2.f28466f, "getSessionTopList onResponse.." + data.size());
                    C2958k.m4306o(C8692b2.this.f36805a).m4311i();
                    for (int i11 = 0; i11 < data.size(); i11++) {
                        TopBean topBean = data.get(i11);
                        topBean.setOperateType(1);
                        topBean.setSync(1);
                        topBean.setId(i11);
                    }
                    C8692b2.this.m32949F(data, true);
                    C8692b2.this.m32947D(this.f28477a, data);
                    return;
                }
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(C8692b2.f28466f, "getSessionTopList onResponse error " + response);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.b2$b */
    public class b implements InterfaceC0113c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f28479a;

        public b(final String val$puid) {
            this.f28479a = val$puid;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean data) {
            if (data.booleanValue()) {
                C8692b2.this.m32960t(this.f28479a);
            }
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.b2$c */
    public class c implements InterfaceC39534f<ResponseData2<String>> {

        /* renamed from: a */
        public final /* synthetic */ List f28481a;

        /* renamed from: b */
        public final /* synthetic */ String f28482b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC0113c f28483c;

        public c(final List val$operateArrayStr, final String val$puid, final InterfaceC0113c val$callback) {
            this.f28481a = val$operateArrayStr;
            this.f28482b = val$puid;
            this.f28483c = val$callback;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<ResponseData2<String>> call, Throwable throwable) {
            C6335d.m22919d().m23008u().mo22903b(C8692b2.f28466f, "onFailure ", throwable);
            InterfaceC0113c interfaceC0113c = this.f28483c;
            if (interfaceC0113c != null) {
                interfaceC0113c.onSuccess(Boolean.FALSE);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<ResponseData2<String>> call, C39533e0<ResponseData2<String>> response) {
            if (response.m160417g() && response.m160413a() != null) {
                String data = response.m160413a().getData();
                C6335d.m22919d().m23008u().mo22909i(C8692b2.f28466f, "onResponse.." + data);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (TopBean topBean : this.f28481a) {
                    if (topBean.getOperateType() == 1) {
                        topBean.setSync(1);
                        arrayList.add(topBean);
                    }
                    if (topBean.getOperateType() == 2) {
                        topBean.setSync(1);
                        arrayList2.add(topBean);
                    }
                }
                if (!arrayList.isEmpty()) {
                    C8692b2.this.m32947D(this.f28482b, arrayList);
                }
                if (!arrayList2.isEmpty()) {
                    C8692b2.this.m32958q(arrayList2);
                }
            } else {
                C6335d.m22919d().m23008u().mo22909i(C8692b2.f28466f, "onResponse error " + response.toString());
            }
            InterfaceC0113c interfaceC0113c = this.f28483c;
            if (interfaceC0113c != null) {
                interfaceC0113c.onSuccess(Boolean.valueOf(response.m160417g()));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.b2$d */
    public class d implements InterfaceC40499d<Object> {
        public d() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            C8692b2.this.f28476e = false;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C8692b2.this.f28476e = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.b2$e */
    public class e implements InterfaceC0113c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f28486a;

        /* renamed from: b */
        public final /* synthetic */ List f28487b;

        public e(final String val$puid, final List val$needSync) {
            this.f28486a = val$puid;
            this.f28487b = val$needSync;
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean data) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (data.booleanValue()) {
                C22775j0.m91370i(C8692b2.this.f36805a, "sp_tops_sync_" + this.f28486a, Boolean.TRUE);
                C8692b2.this.m32951H(this.f28486a, this.f28487b);
                return;
            }
            C8692b2.this.m32949F(this.f28487b, false);
        }

        @Override // p010a9.InterfaceC0113c
        /* renamed from: a */
        public void mo575a(int code, String msg) {
        }
    }

    /* renamed from: J */
    public void m32953J(List<TopBean> operateArrayStr) {
        m32954K(operateArrayStr, null);
    }

    /* renamed from: n */
    public void m32956n(ConversationInfo conversationInfo) {
        conversationInfo.setTop(-1);
        String strM32959r = m32959r(conversationInfo);
        TopBean topBeanM32961u = m32961u(conversationInfo);
        if (topBeanM32961u != null) {
            this.f28473b.remove(topBeanM32961u);
            topBeanM32961u.setOperateType(2);
            topBeanM32961u.setSync(0);
            topBeanM32961u.setType(m32943w(strM32959r));
            m32946C(topBeanM32961u);
            m32952I(topBeanM32961u);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ Object m32929a(C8692b2 c8692b2, String str, List list, InterfaceC0113c interfaceC0113c) {
        boolean zM4321v = C2958k.m4306o(c8692b2.f36805a).m4321v(str, list);
        C6335d.m22919d().m23008u().mo22909i(f28466f, "saveTopListToDb = " + zM4321v);
        if (interfaceC0113c == null) {
            return null;
        }
        interfaceC0113c.onSuccess(Boolean.valueOf(zM4321v));
        return null;
    }

    /* renamed from: c */
    public static /* synthetic */ Object m32931c(C8692b2 c8692b2, List list) {
        boolean zM4312j = C2958k.m4306o(c8692b2.f36805a).m4312j(list);
        C6335d.m22919d().m23008u().mo22909i(f28466f, "deleteTopDb = " + zM4312j);
        return null;
    }

    /* renamed from: d */
    public static /* synthetic */ Object m32932d(C8692b2 c8692b2, TopBean topBean) throws InterruptedException {
        boolean zM4310h = C2958k.m4306o(c8692b2.f36805a).m4310h(topBean);
        C6335d.m22919d().m23008u().mo22909i(f28466f, "deleteTopDb = " + zM4310h);
        return null;
    }

    /* renamed from: e */
    public static /* synthetic */ Object m32933e(C8692b2 c8692b2, String str, List list) {
        boolean zM4321v = C2958k.m4306o(c8692b2.f36805a).m4321v(str, list);
        C6335d.m22919d().m23008u().mo22909i(f28466f, "saveTopListToDb = " + zM4321v + " = " + list.size());
        return null;
    }

    /* renamed from: g */
    public static /* synthetic */ Object m32935g(C8692b2 c8692b2, String str, TopBean topBean) {
        boolean zM4317r = C2958k.m4306o(c8692b2.f36805a).m4317r(str, topBean);
        C6335d.m22919d().m23008u().mo22909i(f28466f, "saveTopDb = " + zM4317r);
        return null;
    }

    /* renamed from: o */
    private boolean m32941o(String id2) {
        Iterator<TopBean> it = this.f28473b.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(id2, it.next().getSessionId())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public static C8692b2 m32942s(Context mContext) {
        if (f28467g == null) {
            f28467g = new C8692b2(mContext.getApplicationContext());
        }
        return f28467g;
    }

    /* renamed from: B */
    public void m32945B(List<ConversationInfo> listConversation) {
        if (listConversation == null || listConversation.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Collections.sort(this.f28473b, this.f28475d);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f28466f, "sort error", e11);
        }
        for (int i11 = 0; i11 < listConversation.size(); i11++) {
            ConversationInfo conversationInfo = listConversation.get(i11);
            String strM32959r = m32959r(conversationInfo);
            TopBean topBeanM32961u = m32961u(conversationInfo);
            if (topBeanM32961u == null) {
                topBeanM32961u = new TopBean();
                topBeanM32961u.setSessionId(strM32959r);
                topBeanM32961u.setType(m32943w(strM32959r));
                topBeanM32961u.setOperateType(1);
                topBeanM32961u.setSync(0);
                topBeanM32961u.setInsertTime(jCurrentTimeMillis - i11);
            } else {
                this.f28473b.remove(topBeanM32961u);
            }
            topBeanM32961u.setSort(i11);
            this.f28473b.add(i11, topBeanM32961u);
        }
        for (int i12 = 0; i12 < this.f28473b.size(); i12++) {
            TopBean topBean = this.f28473b.get(i12);
            topBean.setSort(i12);
            topBean.setSync(0);
        }
        m32947D(AccountManager.m97946E().m97969F().getPuid(), this.f28473b);
        m32953J(this.f28473b);
    }

    /* renamed from: D */
    public void m32947D(final String puid, final List<TopBean> beans) {
        if (beans == null) {
            return;
        }
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.y1
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8692b2.m32933e(this.f29520a, puid, beans);
            }
        }).execute();
    }

    /* renamed from: E */
    public void m32948E(final String puid, final List<TopBean> beans, final InterfaceC0113c<Boolean> callback) {
        if (beans != null) {
            C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.z1
                @Override // p985ud.InterfaceC40498c
                public final Object doInBackground() {
                    return C8692b2.m32929a(this.f29531a, puid, beans, callback);
                }
            }).execute();
        } else if (callback != null) {
            callback.onSuccess(Boolean.TRUE);
        }
    }

    /* renamed from: F */
    public final void m32949F(List<TopBean> data, boolean success) {
        this.f28473b.clear();
        if (data != null) {
            this.f28473b.addAll(data);
        }
        this.f28474c = success;
    }

    /* renamed from: I */
    public void m32952I(TopBean bean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(bean);
        m32954K(arrayList, null);
    }

    /* renamed from: K */
    public void m32954K(List<TopBean> operateArrayStr, InterfaceC0113c<Boolean> callback) {
        if (operateArrayStr == null || operateArrayStr.isEmpty()) {
            if (callback != null) {
                callback.onSuccess(Boolean.TRUE);
                return;
            }
            return;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!TextUtils.isEmpty(puid)) {
            C32810a.m133397e().m133408l(puid, C41243d.m166798a().m107913D(operateArrayStr)).mo160392i(new c(operateArrayStr, puid, callback));
        } else if (callback != null) {
            callback.onSuccess(Boolean.FALSE);
        }
    }

    /* renamed from: y */
    public void m32964y(List<ConversationInfo> listConversationInfo) {
        if (!this.f28474c) {
            m32965z();
        }
        for (int i11 = 0; i11 < listConversationInfo.size(); i11++) {
            m32963x(listConversationInfo.get(i11));
        }
    }

    /* renamed from: z */
    public void m32965z() {
        if (this.f28476e) {
            return;
        }
        this.f28476e = true;
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.w1
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8692b2.m32930b(this.f29468a);
            }
        }).mo31205b(new d());
    }

    public C8692b2(Context mContext) {
        super(mContext);
        this.f28473b = new ArrayList();
        this.f28474c = false;
        this.f28475d = new Comparator() { // from class: com.chaoxing.mobile.chat.manager.v1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C8692b2.m32934f((TopBean) obj, (TopBean) obj2);
            }
        };
        this.f28476e = false;
        m32965z();
    }

    /* renamed from: b */
    public static /* synthetic */ Object m32930b(C8692b2 c8692b2) {
        c8692b2.getClass();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (!((Boolean) C22775j0.m91366e(c8692b2.f36805a, "sp_tops_sync_" + puid, Boolean.FALSE)).booleanValue()) {
            C6335d.m22919d().m23008u().mo22909i(f28466f, "syncSP = " + puid);
            C8783t1.m34093i(c8692b2.f36805a).m34108q();
            return null;
        }
        List<TopBean> listM4314l = C2958k.m4306o(c8692b2.f36805a).m4314l();
        C6335d.m22919d().m23008u().mo22909i(f28466f, "loadTopList = " + listM4314l.size());
        c8692b2.m32949F(listM4314l, true);
        m32942s(c8692b2.f36805a).m32951H(puid, C2958k.m4306o(c8692b2.f36805a).m4315m(puid));
        return null;
    }

    /* renamed from: f */
    public static /* synthetic */ int m32934f(TopBean topBean, TopBean topBean2) {
        if (topBean.getSort() == topBean2.getSort()) {
            if (topBean.getId() <= topBean2.getId()) {
                return 1;
            }
            return -1;
        }
        if (topBean.getSort() > topBean2.getSort()) {
            return 1;
        }
        return -1;
    }

    /* renamed from: w */
    public static int m32943w(String id2) {
        if (TextUtils.isEmpty(id2)) {
            return -1;
        }
        if (id2.startsWith("type_21_")) {
            return 3;
        }
        if (id2.length() > 13) {
            return 2;
        }
        if (id2.length() > 7) {
            return 1;
        }
        if (id2.length() > 2) {
            return 3;
        }
        return 4;
    }

    /* renamed from: A */
    public void m32944A(List<TopBean> needSync) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        m32948E(puid, needSync, new e(puid, needSync));
    }

    /* renamed from: C */
    public final void m32946C(final TopBean bean) {
        final String puid = AccountManager.m97946E().m97969F().getPuid();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.x1
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8692b2.m32935g(this.f29501a, puid, bean);
            }
        }).execute();
    }

    /* renamed from: G */
    public boolean m32950G(ConversationInfo conversationInfo) {
        String strM32959r = m32959r(conversationInfo);
        if (!TextUtils.isEmpty(strM32959r) && !"0".equals(strM32959r) && conversationInfo.getType() != 16 && conversationInfo.getType() != 17 && conversationInfo.getType() != 8) {
            return true;
        }
        return false;
    }

    /* renamed from: H */
    public void m32951H(String puid, List<TopBean> needSync) {
        if (TextUtils.isEmpty(puid)) {
            return;
        }
        if (needSync != null && !needSync.isEmpty()) {
            C6335d.m22919d().m23008u().mo22909i(f28466f, "syncUpdateSessionTop..." + needSync.size());
            m32954K(needSync, new b(puid));
            return;
        }
        m32960t(puid);
    }

    /* renamed from: m */
    public int m32955m(ConversationInfo conversationInfo) {
        String strM32959r = m32959r(conversationInfo);
        if (m32941o(strM32959r)) {
            return 1;
        }
        String puid = AccountManager.m97946E().m97969F().getPuid();
        TopBean topBean = new TopBean();
        topBean.setSessionId(strM32959r);
        topBean.setSort(0);
        topBean.setPuid(puid);
        topBean.setOperateType(1);
        topBean.setType(m32943w(strM32959r));
        topBean.setId(System.currentTimeMillis());
        this.f28473b.add(0, topBean);
        conversationInfo.setTop(topBean.getSort());
        m32946C(topBean);
        m32952I(topBean);
        return topBean.getSort();
    }

    /* renamed from: p */
    public final void m32957p(final TopBean bean) {
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.a2
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8692b2.m32932d(this.f28439a, bean);
            }
        }).execute();
    }

    /* renamed from: q */
    public final void m32958q(final List<TopBean> bean) {
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.chat.manager.u1
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C8692b2.m32931c(this.f29406a, bean);
            }
        }).execute();
    }

    /* renamed from: r */
    public String m32959r(ConversationInfo conversationInfo) {
        if (!TextUtils.isEmpty(conversationInfo.getId())) {
            return conversationInfo.getId();
        }
        return "";
    }

    /* renamed from: t */
    public final void m32960t(String puid) {
        C6335d.m22919d().m23008u().mo22909i(f28466f, "getSessionTopList...");
        C32810a.m133397e().m133402f(puid).mo160392i(new a(puid));
    }

    /* renamed from: u */
    public TopBean m32961u(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() != 3 && conversationInfo.getType() != 26) {
            String strM32959r = m32959r(conversationInfo);
            for (TopBean topBean : this.f28473b) {
                if (topBean != null && TextUtils.equals(topBean.getSessionId(), strM32959r) && m32943w(strM32959r) == topBean.getType()) {
                    return topBean;
                }
            }
        }
        return null;
    }

    /* renamed from: v */
    public TopBean m32962v(ConversationInfo conversationInfo) {
        return m32961u(conversationInfo);
    }

    /* renamed from: x */
    public void m32963x(ConversationInfo conversationInfo) {
        if (!m32950G(conversationInfo)) {
            conversationInfo.setTop(-2);
            return;
        }
        TopBean topBeanM32962v = m32962v(conversationInfo);
        if (topBeanM32962v == null) {
            conversationInfo.setTop(-1);
        } else {
            conversationInfo.setTop(topBeanM32962v.getSort());
        }
    }
}
