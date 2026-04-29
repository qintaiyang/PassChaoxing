package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseIntArray;
import com.chaoxing.mobile.chat.p217ui.ChattingActivity;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24199o;
import com.fanzhou.util.C26109o;
import com.hyphenate.chat.EMChatRoom;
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
/* renamed from: com.chaoxing.mobile.chat.manager.u0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8787u0 extends C10880b {

    /* renamed from: h */
    public static final int f29391h = 3;

    /* renamed from: i */
    public static final long f29392i = 5000;

    /* renamed from: j */
    public static final int f29393j = 1;

    /* renamed from: b */
    public C35189c f29394b;

    /* renamed from: c */
    public List<String> f29395c;

    /* renamed from: d */
    public EMChatRoom f29396d;

    /* renamed from: e */
    public Map<String, c> f29397e;

    /* renamed from: f */
    public Handler f29398f;

    /* renamed from: g */
    public ChattingActivity f29399g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.u0$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 1) {
                C8787u0.this.m34158f();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.u0$b */
    public class b implements InterfaceC24199o {

        /* renamed from: a */
        public final /* synthetic */ Set f29400a;

        public b(final Set val$setUid) {
            this.f29400a = val$setUid;
        }

        @Override // com.chaoxing.study.contacts.InterfaceC24199o
        /* renamed from: a */
        public void mo33705a() {
            Iterator it = this.f29400a.iterator();
            while (it.hasNext()) {
                c cVar = (c) C8787u0.this.f29397e.get((String) it.next());
                if (cVar != null) {
                    cVar.m34165e(3);
                    cVar.m34166f(cVar.m34163c() + 1);
                }
            }
        }

        @Override // com.chaoxing.study.contacts.InterfaceC24199o
        /* renamed from: b */
        public void mo33706b(ContactPersonInfo personInfo) {
            C8787u0.this.f29399g.f30292q.notifyDataSetChanged();
            Iterator it = this.f29400a.iterator();
            while (it.hasNext()) {
                c cVar = (c) C8787u0.this.f29397e.get((String) it.next());
                if (cVar != null) {
                    cVar.m34165e(2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.u0$c */
    public class c {

        /* renamed from: a */
        public String f29402a;

        /* renamed from: b */
        public int f29403b;

        /* renamed from: c */
        public int f29404c;

        public c() {
        }

        public /* synthetic */ c(C8787u0 c8787u0, a aVar) {
            this();
        }

        /* renamed from: a */
        public String m34161a() {
            return this.f29402a;
        }

        /* renamed from: b */
        public int m34162b() {
            return this.f29404c;
        }

        /* renamed from: c */
        public int m34163c() {
            return this.f29403b;
        }

        /* renamed from: d */
        public void m34164d(String uid) {
            this.f29402a = uid;
        }

        /* renamed from: e */
        public void m34165e(int updateStatus) {
            this.f29404c = updateStatus;
        }

        /* renamed from: f */
        public void m34166f(int updateTimes) {
            this.f29403b = updateTimes;
        }
    }

    /* renamed from: e */
    public void m34157e() {
        this.f29397e.clear();
        this.f29398f.removeMessages(1);
    }

    /* renamed from: f */
    public void m34158f() {
        if (this.f29399g == null) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (c cVar : this.f29397e.values()) {
            if (cVar.m34162b() == 0 && cVar.m34163c() < 3) {
                hashSet.add(cVar.m34161a());
                cVar.m34165e(1);
            }
        }
        if (hashSet.isEmpty()) {
            return;
        }
        this.f29399g.m35229ca(hashSet, new b(hashSet));
    }

    /* renamed from: g */
    public void m34159g(EMChatRoom eMChatRoom) {
        this.f29396d = this.f29396d;
        ArrayList arrayList = new ArrayList(eMChatRoom.getMemberList());
        this.f29395c = arrayList;
        arrayList.add(eMChatRoom.getOwner());
    }

    /* renamed from: h */
    public void m34160h(String uid) {
        c cVar = this.f29397e.get(uid);
        if (cVar == null) {
            c cVar2 = new c(this, null);
            cVar2.m34164d(uid);
            cVar2.m34165e(0);
            this.f29397e.put(uid, cVar2);
        } else if (cVar.m34162b() != 3 || cVar.m34163c() >= 3) {
            return;
        } else {
            cVar.m34165e(0);
        }
        this.f29398f.sendEmptyMessageDelayed(1, 5000L);
    }

    public C8787u0(Context mContext) {
        super(mContext);
        this.f29397e = new HashMap();
        if (mContext instanceof ChattingActivity) {
            this.f29399g = (ChattingActivity) mContext;
        }
        this.f29394b = C35189c.m139842N(mContext);
        this.f29398f = new a();
    }

    /* renamed from: c */
    public List<AtToInfo> m34155c(String content) {
        SparseIntArray sparseIntArrayM106688h = C26109o.m106688h(content);
        if (sparseIntArrayM106688h != null && sparseIntArrayM106688h.size() != 0) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < sparseIntArrayM106688h.size(); i11++) {
                int iKeyAt = sparseIntArrayM106688h.keyAt(i11);
                String strReplaceAll = content.substring(iKeyAt + 1, sparseIntArrayM106688h.get(iKeyAt)).replaceAll("[\\s+,，]", "");
                ChattingActivity chattingActivity = this.f29399g;
                if (chattingActivity != null && chattingActivity.mo35180Q9() && ("所有人".equals(strReplaceAll) || "全体成员".equals(strReplaceAll) || "all".equals(strReplaceAll))) {
                    arrayList.add(new AtToInfo("all", "所有人", "all"));
                    return arrayList;
                }
                ContactPersonInfo contactPersonInfoM34156d = m34156d(strReplaceAll);
                if (contactPersonInfoM34156d != null) {
                    arrayList.add(new AtToInfo(contactPersonInfoM34156d.getUid(), contactPersonInfoM34156d.getName(), contactPersonInfoM34156d.getPuid()));
                }
            }
            return arrayList;
        }
        return null;
    }

    /* renamed from: d */
    public ContactPersonInfo m34156d(String personName) {
        List<ContactPersonInfo> listM139881X;
        List<String> list;
        if (TextUtils.isEmpty(personName) || (listM139881X = this.f29394b.m139881X(personName)) == null || listM139881X.isEmpty() || (list = this.f29395c) == null) {
            return null;
        }
        for (String str : list) {
            for (ContactPersonInfo contactPersonInfo : listM139881X) {
                if (str.equals(contactPersonInfo.getUid())) {
                    return contactPersonInfo;
                }
            }
        }
        return null;
    }
}
