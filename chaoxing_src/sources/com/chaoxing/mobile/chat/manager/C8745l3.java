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
/* renamed from: com.chaoxing.mobile.chat.manager.l3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8745l3 extends C10880b {

    /* renamed from: b */
    public static List<b> f28975b = null;

    /* renamed from: c */
    public static final String f28976c = "ReplyMeChatGroups";

    /* renamed from: d */
    public static C8745l3 f28977d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.l3$a */
    public class a extends C2815a<ArrayList<b>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.l3$b */
    public class b {

        /* renamed from: a */
        public String f28979a;

        /* renamed from: b */
        public List<String> f28980b;

        public b() {
        }

        public /* synthetic */ b(C8745l3 c8745l3, a aVar) {
            this();
        }

        /* renamed from: a */
        public void m33546a(String msgId) {
            if (this.f28980b == null) {
                this.f28980b = new ArrayList();
            }
            this.f28980b.add(msgId);
        }

        /* renamed from: b */
        public String m33547b() {
            return this.f28979a;
        }

        /* renamed from: c */
        public List<String> m33548c() {
            if (this.f28980b == null) {
                this.f28980b = new ArrayList();
            }
            return this.f28980b;
        }

        /* renamed from: d */
        public void m33549d(String groupId) {
            this.f28979a = groupId;
        }
    }

    /* renamed from: a */
    public synchronized void m33540a(String groupId) {
        if (TextUtils.isEmpty(groupId)) {
            return;
        }
        for (b bVar : f28975b) {
            if (bVar != null && groupId.equals(bVar.m33547b())) {
                f28975b.remove(bVar);
                m33544g();
                return;
            }
        }
    }

    /* renamed from: h */
    public synchronized void m33545h(String groupId, String msgId) {
        if (TextUtils.isEmpty(groupId)) {
            return;
        }
        for (b bVar : f28975b) {
            if (bVar != null && groupId.equals(bVar.m33547b())) {
                bVar.m33546a(msgId);
                m33544g();
                return;
            }
        }
        b bVar2 = new b(this, null);
        bVar2.m33549d(groupId);
        bVar2.m33546a(msgId);
        f28975b.add(bVar2);
        m33544g();
    }

    /* renamed from: b */
    public static C8745l3 m33538b(Context mContext) {
        if (f28977d == null) {
            f28977d = new C8745l3(mContext.getApplicationContext());
        }
        return f28977d;
    }

    /* renamed from: e */
    private void m33539e() {
        if (f28975b == null) {
            f28975b = new ArrayList();
            String strM91367f = C22775j0.m91367f(this.f36805a, f28976c, "");
            if (TextUtils.isEmpty(strM91367f)) {
                return;
            }
            List list = (List) C41243d.m166798a().m107936s(strM91367f, new a().m2969g());
            if (list != null) {
                f28975b.addAll(list);
            }
        }
    }

    public C8745l3(Context mContext) {
        super(mContext);
        m33539e();
    }

    /* renamed from: c */
    public String m33541c(String groupId) {
        List<String> listM33542d = m33542d(groupId);
        if (listM33542d != null && !listM33542d.isEmpty()) {
            return listM33542d.get(listM33542d.size() - 1);
        }
        return null;
    }

    /* renamed from: d */
    public List<String> m33542d(String groupId) {
        if (TextUtils.isEmpty(groupId)) {
            return null;
        }
        for (b bVar : f28975b) {
            if (bVar != null && groupId.equals(bVar.m33547b())) {
                return bVar.m33548c();
            }
        }
        return null;
    }

    /* renamed from: f */
    public boolean m33543f(String groupId, String msgId) {
        List<String> listM33542d;
        if (!TextUtils.isEmpty(groupId) && !TextUtils.isEmpty(msgId) && (listM33542d = m33542d(groupId)) != null && !listM33542d.isEmpty()) {
            for (int i11 = 0; i11 < listM33542d.size(); i11++) {
                if (msgId.equals(listM33542d.get(i11))) {
                    listM33542d.remove(i11);
                    m33544g();
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: g */
    public void m33544g() {
        C22775j0.m91371j(this.f36805a, f28976c, C41243d.m166798a().m107913D(f28975b));
    }
}
