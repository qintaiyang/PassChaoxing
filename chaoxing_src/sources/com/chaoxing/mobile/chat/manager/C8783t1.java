package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.TopBean;
import com.chaoxing.mobile.chat.manager.C8783t1;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.google.gson.AbstractC26866i;
import com.google.gson.C26863f;
import com.google.gson.C26941k;
import com.google.gson.C26942l;
import com.hyphenate.chat.EMClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8783t1 extends C10880b {

    /* renamed from: e */
    public static final String f29358e = "ConversationTopHelper";

    /* renamed from: f */
    public static final String f29359f = "sp_conversation_top";

    /* renamed from: g */
    public static final String f29360g = "sp_conversation_tops";

    /* renamed from: h */
    public static final String f29361h = "sp_conversation_top_init";

    /* renamed from: i */
    public static List<Integer> f29362i = null;

    /* renamed from: j */
    public static C8783t1 f29363j = null;

    /* renamed from: k */
    public static final int f29364k = 3;

    /* renamed from: b */
    public List<a> f29365b;

    /* renamed from: c */
    public boolean f29366c;

    /* renamed from: d */
    public final Comparator<a> f29367d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.t1$a */
    public static class a {

        /* renamed from: a */
        public String f29368a;

        /* renamed from: b */
        public int f29369b;

        public boolean equals(Object o11) {
            if (this == o11) {
                return true;
            }
            if (o11 != null && getClass() == o11.getClass()) {
                String str = this.f29368a;
                String str2 = ((a) o11).f29368a;
                if (str != null) {
                    return str.equals(str2);
                }
                if (str2 == null) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        public static a m34115b(C26941k jsonObject) {
            AbstractC26866i abstractC26866iM108264K = jsonObject.m108264K("id");
            if (abstractC26866iM108264K != null) {
                try {
                    a aVar = new a();
                    aVar.m34118e(abstractC26866iM108264K.mo108027w());
                    AbstractC26866i abstractC26866iM108264K2 = jsonObject.m108264K("sortValue");
                    if (abstractC26866iM108264K2 == null) {
                        return aVar;
                    }
                    aVar.m34119f(abstractC26866iM108264K2.mo108023l());
                    return aVar;
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            return (a) C41243d.m166798a().m107929l(jsonObject, a.class);
        }

        /* renamed from: c */
        public String m34116c() {
            return this.f29368a;
        }

        /* renamed from: d */
        public int m34117d() {
            return this.f29369b;
        }

        /* renamed from: e */
        public void m34118e(String id2) {
            this.f29368a = id2;
        }

        /* renamed from: f */
        public void m34119f(int sortValue) {
            this.f29369b = sortValue;
        }

        public int hashCode() {
            String str = this.f29368a;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }

        /* renamed from: g */
        public C26941k m34120g() {
            C26941k c26941k = (C26941k) C41243d.m166798a().m107920K(this);
            c26941k.m108260G("id", this.f29368a);
            c26941k.m108259F("sortValue", Integer.valueOf(this.f29369b));
            return c26941k;
        }
    }

    /* renamed from: c */
    public void m34096c(ConversationInfo conversationInfo) {
        conversationInfo.setTop(-1);
        m34101h(conversationInfo);
        a aVarM34103l = m34103l(conversationInfo);
        if (aVarM34103l != null) {
            this.f29365b.remove(aVarM34103l);
            m34112u();
        }
    }

    /* renamed from: n */
    public final void m34105n(int version) {
        if (version >= 3) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        f29362i = arrayList;
        if (version < 2) {
            arrayList.add(23);
        }
    }

    /* renamed from: q */
    public void m34108q() {
        m34109r(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m34109r(boolean init) {
        String str;
        String uid;
        int iM91364c;
        String strM91367f = null;
        try {
            uid = AccountManager.m97946E().m97969F().getUid();
            try {
                strM91367f = C22775j0.m91367f(this.f36805a, "sp_conversation_tops_" + uid, "");
                this.f29366c = true;
            } catch (Exception e11) {
                e = e11;
                str = strM91367f;
                strM91367f = uid;
                e.printStackTrace();
                String str2 = str;
                uid = strM91367f;
                strM91367f = str2;
                TextUtils.isEmpty(strM91367f);
                if (!TextUtils.isEmpty(strM91367f)) {
                }
                iM91364c = C22775j0.m91364c(this.f36805a, "sp_conversation_top_init_" + uid, 0);
                if (iM91364c == 0) {
                    C22775j0.m91369h(this.f36805a, "sp_conversation_top_init_" + uid, iM91364c);
                }
                m34105n(iM91364c);
                m34110s();
            }
        } catch (Exception e12) {
            e = e12;
            str = null;
        }
        TextUtils.isEmpty(strM91367f);
        if (!TextUtils.isEmpty(strM91367f)) {
            this.f29365b.clear();
            List<a> listM34099f = m34099f(strM91367f);
            if (listM34099f != null) {
                this.f29365b.addAll(listM34099f);
            }
        }
        iM91364c = C22775j0.m91364c(this.f36805a, "sp_conversation_top_init_" + uid, 0);
        if (iM91364c == 0 && (iM91364c = C22775j0.m91364c(this.f36805a, f29361h, 0)) > 0 && !TextUtils.isEmpty(uid)) {
            C22775j0.m91369h(this.f36805a, "sp_conversation_top_init_" + uid, iM91364c);
        }
        m34105n(iM91364c);
        m34110s();
    }

    /* renamed from: s */
    public final synchronized void m34110s() {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (TextUtils.isEmpty(puid)) {
            return;
        }
        List<a> list = this.f29365b;
        if (list != null && !list.isEmpty()) {
            ArrayList<a> arrayList = new ArrayList(this.f29365b);
            try {
                Collections.sort(this.f29365b, this.f29367d);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f29358e, "sortConversationList error", e11);
            }
            ArrayList arrayList2 = new ArrayList();
            for (a aVar : arrayList) {
                if (aVar != null && !TextUtils.isEmpty(aVar.m34116c())) {
                    arrayList2.add(m34094k(puid, aVar));
                }
            }
            C8692b2.m32942s(this.f36805a).m32944A(arrayList2);
            return;
        }
        C8692b2.m32942s(this.f36805a).m32944A(null);
    }

    /* renamed from: i */
    public static C8783t1 m34093i(Context mContext) {
        if (f29363j == null) {
            f29363j = new C8783t1(mContext.getApplicationContext());
        }
        return f29363j;
    }

    /* renamed from: k */
    public static TopBean m34094k(String puid, a sortBean) {
        TopBean topBean = new TopBean();
        topBean.setPuid(puid);
        topBean.setOperateType(1);
        topBean.setSessionId(sortBean.m34116c());
        topBean.setInsertTime(System.currentTimeMillis());
        if (sortBean.m34116c().startsWith("type_21_")) {
            topBean.setSessionId(sortBean.m34116c().substring(8));
            topBean.setType(3);
            return topBean;
        }
        if (sortBean.m34116c().length() > 13) {
            topBean.setType(2);
            return topBean;
        }
        if (sortBean.m34116c().length() > 7) {
            topBean.setType(1);
            return topBean;
        }
        if (sortBean.m34116c().length() > 2) {
            topBean.setType(3);
            return topBean;
        }
        topBean.setType(4);
        return topBean;
    }

    /* renamed from: d */
    public final boolean m34097d(String id2) {
        Iterator<a> it = this.f29365b.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(id2, it.next().m34116c())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final void m34098e(List<String> listString) {
        if (listString == null || listString.isEmpty()) {
            return;
        }
        for (String str : listString) {
            if (!TextUtils.isEmpty(str)) {
                a aVar = new a();
                aVar.m34118e(str);
                this.f29365b.add(aVar);
            }
        }
    }

    /* renamed from: g */
    public final String m34100g(List<a> list1) {
        if (list1 == null || list1.isEmpty()) {
            return null;
        }
        C26863f c26863f = new C26863f();
        Iterator<a> it = list1.iterator();
        while (it.hasNext()) {
            c26863f.m108001B(it.next().m34120g());
        }
        return c26863f.toString();
    }

    /* renamed from: j */
    public final int m34102j() {
        int iM34117d = 0;
        for (a aVar : this.f29365b) {
            if (iM34117d < aVar.m34117d()) {
                iM34117d = aVar.m34117d();
            }
        }
        return iM34117d;
    }

    /* renamed from: p */
    public void m34107p(List<ConversationInfo> listConversationInfo) {
        if (!this.f29366c) {
            m34108q();
        }
        for (int i11 = 0; i11 < listConversationInfo.size(); i11++) {
            m34106o(listConversationInfo.get(i11));
        }
    }

    /* renamed from: t */
    public void m34111t(List<ConversationInfo> listConversation) {
        if (listConversation == null || listConversation.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = listConversation.size();
        for (int i11 = 0; i11 < listConversation.size(); i11++) {
            String strM34101h = m34101h(listConversation.get(i11));
            a aVar = new a();
            aVar.m34118e(strM34101h);
            aVar.m34119f((size - 1) - i11);
            arrayList.add(aVar);
        }
        this.f29365b = arrayList;
        m34112u();
    }

    /* renamed from: u */
    public final void m34112u() {
        String strM34100g = m34100g(this.f29365b);
        try {
            if (!this.f29366c) {
                m34108q();
                if (this.f29366c) {
                    strM34100g = m34100g(this.f29365b);
                }
            }
            if (this.f29366c) {
                String uid = AccountManager.m97946E().m97969F().getUid();
                C22775j0.m91371j(this.f36805a, "sp_conversation_tops_" + uid, strM34100g);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        C22775j0.m91371j(this.f36805a, f29360g, strM34100g);
    }

    public C8783t1(Context mContext) {
        super(mContext);
        this.f29365b = new ArrayList();
        this.f29366c = false;
        this.f29367d = new Comparator() { // from class: com.chaoxing.mobile.chat.manager.s1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return C8783t1.m34092a((C8783t1.a) obj, (C8783t1.a) obj2);
            }
        };
    }

    /* renamed from: a */
    public static /* synthetic */ int m34092a(a aVar, a aVar2) {
        try {
            return aVar.f29369b - aVar2.f29369b;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* renamed from: b */
    public int m34095b(ConversationInfo conversationInfo) {
        String strM34101h = m34101h(conversationInfo);
        if (m34097d(strM34101h)) {
            return 1;
        }
        a aVar = new a();
        aVar.m34118e(strM34101h);
        aVar.m34119f(m34102j() + 1);
        this.f29365b.add(aVar);
        conversationInfo.setTop(aVar.m34117d());
        m34112u();
        return aVar.m34117d();
    }

    /* renamed from: f */
    public final List<a> m34099f(String jsonStr) {
        if (TextUtils.isEmpty(jsonStr)) {
            return null;
        }
        C26863f c26863fM108030m = new C26942l().m108276c(jsonStr).m108030m();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < c26863fM108030m.size(); i11++) {
            a aVarM34115b = a.m34115b(c26863fM108030m.m108010L(i11).m108032o());
            if (aVarM34115b != null && !TextUtils.isEmpty(aVarM34115b.m34116c())) {
                arrayList.add(aVarM34115b);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public String m34101h(ConversationInfo conversationInfo) {
        int type = conversationInfo.getType();
        if (type == 21) {
            return "type_" + type + "_" + conversationInfo.getId();
        }
        if (!TextUtils.isEmpty(conversationInfo.getId())) {
            return conversationInfo.getId();
        }
        return "type_" + type;
    }

    /* renamed from: l */
    public a m34103l(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() != 3 && conversationInfo.getType() != 26) {
            String strM34101h = m34101h(conversationInfo);
            for (a aVar : this.f29365b) {
                if (TextUtils.equals(aVar.m34116c(), strM34101h)) {
                    return aVar;
                }
            }
        }
        return null;
    }

    /* renamed from: m */
    public int m34104m(ConversationInfo conversationInfo) {
        a aVarM34103l = m34103l(conversationInfo);
        if (aVarM34103l == null) {
            return -1;
        }
        return aVarM34103l.m34117d();
    }

    /* renamed from: o */
    public void m34106o(ConversationInfo conversationInfo) {
        if (!m34113v(conversationInfo)) {
            conversationInfo.setTop(-2);
            return;
        }
        int iM34104m = m34104m(conversationInfo);
        if (f29362i != null) {
            int i11 = 0;
            while (true) {
                if (i11 >= f29362i.size()) {
                    break;
                }
                if (f29362i.get(i11).intValue() == conversationInfo.getType()) {
                    if (iM34104m <= 0) {
                        iM34104m = m34095b(conversationInfo);
                    }
                    f29362i.remove(i11);
                    try {
                        String currentUser = EMClient.getInstance().getCurrentUser();
                        C22775j0.m91369h(this.f36805a, "sp_conversation_top_init_" + currentUser, 3);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } else {
                    i11++;
                }
            }
        }
        conversationInfo.setTop(iM34104m);
    }

    /* renamed from: v */
    public boolean m34113v(ConversationInfo conversationInfo) {
        String strM34101h = m34101h(conversationInfo);
        if (!TextUtils.isEmpty(strM34101h) && !"0".equals(strM34101h) && conversationInfo.getType() != 16 && conversationInfo.getType() != 17 && conversationInfo.getType() != 8) {
            return true;
        }
        return false;
    }
}
