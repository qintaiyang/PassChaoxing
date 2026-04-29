package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22775j0;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8689b extends C10880b {

    /* renamed from: b */
    public static List<b> f28448b = new CopyOnWriteArrayList();

    /* renamed from: c */
    public static final String f28449c = "AtMeChatGroups";

    /* renamed from: d */
    public static volatile C8689b f28450d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.manager.b$a$a, reason: collision with other inner class name */
        public class C42068a extends C2815a<ArrayList<b>> {
            public C42068a() {
            }
        }

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM91367f = C22775j0.m91367f(C8689b.this.f36805a, C8689b.f28449c, "");
            if (!TextUtils.isEmpty(strM91367f)) {
                List list = (List) C41243d.m166798a().m107936s(strM91367f, new C42068a().m2969g());
                if (list != null) {
                    C8689b.f28448b.addAll(list);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.b$b */
    public class b {

        /* renamed from: a */
        public String f28452a;

        /* renamed from: b */
        public String f28453b;

        /* renamed from: c */
        public List<String> f28454c;

        public b() {
        }

        public /* synthetic */ b(C8689b c8689b, a aVar) {
            this();
        }

        /* renamed from: a */
        public void m32924a(String msgId) {
            if (this.f28454c == null) {
                this.f28454c = new ArrayList();
            }
            this.f28454c.add(msgId);
        }

        /* renamed from: b */
        public String m32925b() {
            return this.f28452a;
        }

        /* renamed from: c */
        public List<String> m32926c() {
            if (this.f28454c == null) {
                this.f28454c = new ArrayList();
            }
            if (this.f28454c.isEmpty() && !TextUtils.isEmpty(this.f28453b)) {
                this.f28454c.add(this.f28453b);
                this.f28453b = null;
            }
            return this.f28454c;
        }

        /* renamed from: d */
        public void m32927d(String groupId) {
            this.f28452a = groupId;
        }

        /* renamed from: e */
        public void m32928e(List<String> msgIdList) {
            this.f28454c = msgIdList;
        }
    }

    /* renamed from: c */
    public synchronized void m32917c(String groupId) {
        if (TextUtils.isEmpty(groupId)) {
            return;
        }
        for (b bVar : f28448b) {
            if (bVar != null && groupId.equals(bVar.m32925b())) {
                f28448b.remove(bVar);
                m32922i();
                return;
            }
        }
    }

    /* renamed from: j */
    public synchronized void m32923j(String groupId, String msgId) {
        if (TextUtils.isEmpty(groupId)) {
            return;
        }
        for (b bVar : f28448b) {
            if (bVar != null && groupId.equals(bVar.m32925b())) {
                bVar.m32924a(msgId);
                m32922i();
                return;
            }
        }
        b bVar2 = new b(this, null);
        bVar2.m32927d(groupId);
        bVar2.m32924a(msgId);
        f28448b.add(bVar2);
        m32922i();
    }

    /* renamed from: e */
    public static C8689b m32916e(Context mContext) {
        if (f28450d == null) {
            synchronized (C8689b.class) {
                try {
                    if (f28450d == null) {
                        f28450d = new C8689b(mContext.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f28450d;
    }

    /* renamed from: g */
    public final void m32920g() {
        new Thread(new a()).start();
    }

    public C8689b(Context mContext) {
        super(mContext);
        m32920g();
    }

    /* renamed from: d */
    public List<String> m32918d(String groupId) {
        if (TextUtils.isEmpty(groupId)) {
            return null;
        }
        for (b bVar : f28448b) {
            if (bVar != null && groupId.equals(bVar.m32925b())) {
                return bVar.m32926c();
            }
        }
        return null;
    }

    /* renamed from: f */
    public String m32919f(String groupId) {
        List<String> listM32918d = m32918d(groupId);
        if (listM32918d != null && !listM32918d.isEmpty()) {
            return listM32918d.get(listM32918d.size() - 1);
        }
        return null;
    }

    /* renamed from: h */
    public boolean m32921h(String groupId, String msgId) {
        List<String> listM32918d;
        if (!TextUtils.isEmpty(groupId) && !TextUtils.isEmpty(msgId) && (listM32918d = m32918d(groupId)) != null && !listM32918d.isEmpty()) {
            for (int i11 = 0; i11 < listM32918d.size(); i11++) {
                if (msgId.equals(listM32918d.get(i11))) {
                    listM32918d.remove(i11);
                    m32922i();
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: i */
    public void m32922i() {
        C22775j0.m91371j(this.f36805a, f28449c, C41243d.m166798a().m107913D(f28448b));
    }
}
