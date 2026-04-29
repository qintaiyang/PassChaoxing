package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22775j0;
import java.util.ArrayList;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.m2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8749m2 extends C10880b {

    /* renamed from: b */
    public static List<b> f28989b = null;

    /* renamed from: c */
    public static final String f28990c = "SP_KEY_GROUPS_PUBLIC";

    /* renamed from: d */
    public static C8749m2 f28991d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m2$a */
    public class a extends C2815a<ArrayList<b>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.m2$b */
    public class b {

        /* renamed from: a */
        public String f28993a;

        /* renamed from: b */
        public List<String> f28994b;

        public b() {
        }

        public /* synthetic */ b(C8749m2 c8749m2, a aVar) {
            this();
        }

        /* renamed from: a */
        public void m33558a(String msgId) {
            if (this.f28994b == null) {
                this.f28994b = new ArrayList();
            }
            this.f28994b.add(msgId);
        }

        /* renamed from: b */
        public String m33559b() {
            return this.f28993a;
        }

        /* renamed from: c */
        public List<String> m33560c() {
            if (this.f28994b == null) {
                this.f28994b = new ArrayList();
            }
            return this.f28994b;
        }

        /* renamed from: d */
        public void m33561d(String groupId) {
            this.f28993a = groupId;
        }
    }

    /* renamed from: a */
    public synchronized void m33552a(String groupId) {
        if (TextUtils.isEmpty(groupId)) {
            return;
        }
        for (b bVar : f28989b) {
            if (bVar != null && groupId.equals(bVar.m33559b())) {
                f28989b.remove(bVar);
                m33556g();
                return;
            }
        }
    }

    /* renamed from: h */
    public synchronized void m33557h(String groupId, String msgId) {
        if (TextUtils.isEmpty(groupId)) {
            return;
        }
        for (b bVar : f28989b) {
            if (bVar != null && groupId.equals(bVar.m33559b())) {
                bVar.m33558a(msgId);
                m33556g();
                return;
            }
        }
        b bVar2 = new b(this, null);
        bVar2.m33561d(groupId);
        bVar2.m33558a(msgId);
        f28989b.add(bVar2);
        m33556g();
    }

    /* renamed from: c */
    public static C8749m2 m33550c(Context mContext) {
        if (f28991d == null) {
            f28991d = new C8749m2(mContext.getApplicationContext());
        }
        return f28991d;
    }

    /* renamed from: e */
    private void m33551e() {
        if (f28989b == null) {
            f28989b = new ArrayList();
            String strM91367f = C22775j0.m91367f(this.f36805a, f28990c, "");
            if (TextUtils.isEmpty(strM91367f)) {
                return;
            }
            List list = (List) C41243d.m166798a().m107936s(strM91367f, new a().m2969g());
            if (list != null) {
                f28989b.addAll(list);
            }
        }
    }

    public C8749m2(Context mContext) {
        super(mContext);
        m33551e();
    }

    /* renamed from: b */
    public List<String> m33553b(String groupId) {
        if (TextUtils.isEmpty(groupId)) {
            return null;
        }
        for (b bVar : f28989b) {
            if (bVar != null && groupId.equals(bVar.m33559b())) {
                return bVar.m33560c();
            }
        }
        return null;
    }

    /* renamed from: d */
    public String m33554d(String groupId) {
        List<String> listM33553b = m33553b(groupId);
        if (listM33553b != null && !listM33553b.isEmpty()) {
            return listM33553b.get(listM33553b.size() - 1);
        }
        return null;
    }

    /* renamed from: f */
    public boolean m33555f(String groupId, String msgId) {
        List<String> listM33553b;
        if (!TextUtils.isEmpty(groupId) && !TextUtils.isEmpty(msgId) && (listM33553b = m33553b(groupId)) != null && !listM33553b.isEmpty()) {
            for (int i11 = 0; i11 < listM33553b.size(); i11++) {
                if (msgId.equals(listM33553b.get(i11))) {
                    listM33553b.remove(i11);
                    m33556g();
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public void m33556g() {
        C22775j0.m91371j(this.f36805a, f28990c, C41243d.m166798a().m107913D(f28989b));
    }
}
