package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24199o;
import com.fanzhou.util.C26109o;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.n2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8754n2 extends C10880b {

    /* renamed from: h */
    public static final String f29064h = "GroupUserManager";

    /* renamed from: i */
    public static final int f29065i = 3;

    /* renamed from: j */
    public static final long f29066j = 5000;

    /* renamed from: k */
    public static final int f29067k = 1;

    /* renamed from: b */
    public C35189c f29068b;

    /* renamed from: c */
    public List<String> f29069c;

    /* renamed from: d */
    public Map<String, c> f29070d;

    /* renamed from: e */
    public Handler f29071e;

    /* renamed from: f */
    public ChattingActivity f29072f;

    /* renamed from: g */
    public String f29073g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.n2$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                C8754n2.this.m33702f();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.n2$b */
    public class b implements InterfaceC24199o {

        /* renamed from: a */
        public final /* synthetic */ Set f29074a;

        public b(final Set val$setUid) {
            this.f29074a = val$setUid;
        }

        @Override // com.chaoxing.study.contacts.InterfaceC24199o
        /* renamed from: a */
        public void mo33705a() {
            Iterator it = this.f29074a.iterator();
            while (it.hasNext()) {
                c cVar = (c) C8754n2.this.f29070d.get((String) it.next());
                if (cVar != null) {
                    cVar.m33711e(3);
                    cVar.m33712f(cVar.m33709c() + 1);
                }
            }
        }

        @Override // com.chaoxing.study.contacts.InterfaceC24199o
        /* renamed from: b */
        public void mo33706b(ContactPersonInfo personInfo) {
            C8754n2.this.f29072f.f30292q.notifyDataSetChanged();
            Iterator it = this.f29074a.iterator();
            while (it.hasNext()) {
                c cVar = (c) C8754n2.this.f29070d.get((String) it.next());
                if (cVar != null) {
                    cVar.m33711e(2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.n2$c */
    public class c {

        /* renamed from: a */
        public String f29076a;

        /* renamed from: b */
        public int f29077b;

        /* renamed from: c */
        public int f29078c;

        public c() {
        }

        public /* synthetic */ c(C8754n2 c8754n2, a aVar) {
            this();
        }

        /* renamed from: a */
        public String m33707a() {
            return this.f29076a;
        }

        /* renamed from: b */
        public int m33708b() {
            return this.f29078c;
        }

        /* renamed from: c */
        public int m33709c() {
            return this.f29077b;
        }

        /* renamed from: d */
        public void m33710d(String uid) {
            this.f29076a = uid;
        }

        /* renamed from: e */
        public void m33711e(int updateStatus) {
            this.f29078c = updateStatus;
        }

        /* renamed from: f */
        public void m33712f(int updateTimes) {
            this.f29077b = updateTimes;
        }
    }

    /* renamed from: c */
    public List<AtToInfo> m33699c(String content) {
        int iKeyAt;
        try {
            SparseIntArray sparseIntArrayM106688h = C26109o.m106688h(content);
            if (sparseIntArrayM106688h != null && sparseIntArrayM106688h.size() != 0) {
                ArrayList arrayList = new ArrayList();
                StringBuilder sb2 = new StringBuilder();
                int i11 = 0;
                if (sparseIntArrayM106688h.size() > 0 && (iKeyAt = sparseIntArrayM106688h.keyAt(0)) > 0) {
                    sb2.append(content.substring(0, iKeyAt));
                }
                while (i11 < sparseIntArrayM106688h.size()) {
                    int iKeyAt2 = sparseIntArrayM106688h.keyAt(i11);
                    int i12 = sparseIntArrayM106688h.get(iKeyAt2);
                    String strReplaceAll = content.substring(iKeyAt2 + 1, i12).replaceAll("[\\s+,，]", "");
                    ChattingActivity chattingActivity = this.f29072f;
                    if (chattingActivity != null && chattingActivity.mo35180Q9() && ("所有人".equals(strReplaceAll) || "全体成员".equals(strReplaceAll) || "all".equals(strReplaceAll))) {
                        arrayList.add(new AtToInfo("all", "所有人", "all"));
                        break;
                    }
                    i11++;
                    try {
                        if (i11 < sparseIntArrayM106688h.size()) {
                            sb2.append(content.substring(i12 + 1, sparseIntArrayM106688h.keyAt(i11)));
                        } else {
                            sb2.append(content.substring(i12 + 1));
                        }
                    } catch (Exception e11) {
                        C6335d.m22919d().mo22908e("getAtToInfoList error = ", (String) null, e11);
                    }
                    ContactPersonInfo contactPersonInfoM33700d = m33700d(strReplaceAll);
                    if (contactPersonInfoM33700d != null) {
                        arrayList.add(new AtToInfo(contactPersonInfoM33700d.getUid(), contactPersonInfoM33700d.getName(), contactPersonInfoM33700d.getPuid()));
                    } else {
                        C6335d.m22919d().m23008u().mo22909i(f29064h, "getAtToInfoList no name = " + strReplaceAll);
                    }
                }
                this.f29073g = sb2.toString();
                return arrayList;
            }
            return null;
        } catch (Exception e12) {
            C6335d.m22919d().m23008u().mo22908e(f29064h, "getAtToInfoList exception: ", e12);
            this.f29073g = "";
            return new ArrayList();
        }
    }

    /* renamed from: e */
    public void m33701e() {
        this.f29070d.clear();
        this.f29071e.removeMessages(1);
    }

    /* renamed from: f */
    public void m33702f() {
        if (this.f29072f == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (c cVar : this.f29070d.values()) {
            if (cVar.m33708b() == 0 && cVar.m33709c() < 3) {
                hashSet.add(cVar.m33707a());
                cVar.m33711e(1);
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        this.f29072f.m35229ca(hashSet, new b(hashSet));
    }

    /* renamed from: g */
    public void m33703g(EMGroup emGroup) {
        ArrayList arrayList = new ArrayList(emGroup.getMembers());
        this.f29069c = arrayList;
        arrayList.addAll(emGroup.getAdminList());
        this.f29069c.add(emGroup.getOwner());
    }

    /* renamed from: h */
    public void m33704h(String uid) {
        c cVar = this.f29070d.get(uid);
        if (cVar == null) {
            c cVar2 = new c(this, null);
            cVar2.m33710d(uid);
            cVar2.m33711e(0);
            this.f29070d.put(uid, cVar2);
        } else if (cVar.m33708b() != 3 || cVar.m33709c() >= 3) {
            return;
        } else {
            cVar.m33711e(0);
        }
        this.f29071e.sendEmptyMessageDelayed(1, 5000L);
    }

    public C8754n2(Context mContext) {
        super(mContext);
        this.f29070d = new HashMap();
        if (mContext instanceof ChattingActivity) {
            this.f29072f = (ChattingActivity) mContext;
        }
        this.f29068b = C35189c.m139842N(mContext);
        this.f29071e = new a();
    }

    /* renamed from: d */
    public ContactPersonInfo m33700d(String personName) {
        List<String> list;
        if (TextUtils.isEmpty(personName)) {
            return null;
        }
        List<ContactPersonInfo> listM139881X = this.f29068b.m139881X(personName);
        List<ContactPersonInfo> listM98632h = C24201q.m98625c().m98632h(personName);
        if (listM98632h != null && listM139881X != null) {
            listM98632h.addAll(listM139881X);
        }
        if (listM98632h == null || listM98632h.isEmpty() || (list = this.f29069c) == null) {
            return null;
        }
        for (String str : list) {
            for (ContactPersonInfo contactPersonInfo : listM98632h) {
                if (str.equals(contactPersonInfo.getUid())) {
                    return contactPersonInfo;
                }
            }
        }
        return null;
    }
}
