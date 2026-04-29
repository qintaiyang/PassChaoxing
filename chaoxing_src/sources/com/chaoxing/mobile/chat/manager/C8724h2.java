package com.chaoxing.mobile.chat.manager;

import af.C0139f;
import android.text.TextUtils;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.h2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8724h2 {

    /* renamed from: c */
    public static C8724h2 f28871c;

    /* renamed from: a */
    public ConcurrentMap<String, C0139f> f28872a;

    /* renamed from: b */
    public boolean f28873b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.manager.h2$a */
    public class a implements InterfaceC40498c<Object> {
        public a() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            List<EMGroup> allGroups = EMClient.getInstance().groupManager().getAllGroups();
            if (allGroups != null) {
                Iterator<EMGroup> it = allGroups.iterator();
                while (it.hasNext()) {
                    C0139f c0139f = new C0139f(it.next());
                    concurrentHashMap.put(c0139f.m693e(), c0139f);
                }
            }
            C8724h2.this.f28872a = concurrentHashMap;
            C8724h2.this.f28873b = false;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* renamed from: f */
    public synchronized void m33454f() {
        if (this.f28873b) {
            return;
        }
        this.f28873b = true;
        C40496a.m164887c().mo31222a(new a()).execute();
    }

    /* renamed from: d */
    public static C8724h2 m33450d() {
        if (f28871c == null) {
            f28871c = new C8724h2();
        }
        return f28871c;
    }

    /* renamed from: b */
    public List<C0139f> m33451b() {
        if (this.f28872a == null) {
            m33454f();
        }
        return this.f28872a == null ? new ArrayList() : new ArrayList(this.f28872a.values());
    }

    /* renamed from: c */
    public C0139f m33452c(String groupId) {
        ConcurrentMap<String, C0139f> concurrentMap = this.f28872a;
        if (concurrentMap == null || concurrentMap.isEmpty()) {
            m33454f();
        }
        if (this.f28872a == null) {
            this.f28872a = new ConcurrentHashMap();
        }
        C0139f c0139f = this.f28872a.get(groupId);
        if (c0139f != null) {
            return c0139f;
        }
        EMGroup group = EMClient.getInstance().isSdkInited() ? EMClient.getInstance().groupManager().getGroup(groupId) : null;
        if (group == null) {
            return c0139f;
        }
        C0139f c0139f2 = new C0139f(group);
        this.f28872a.put(c0139f2.m693e(), c0139f2);
        return c0139f2;
    }

    /* renamed from: e */
    public int m33453e(String groupId) {
        ConcurrentMap<String, C0139f> concurrentMap = this.f28872a;
        if (concurrentMap == null) {
            return 0;
        }
        concurrentMap.remove(groupId);
        return this.f28872a.size();
    }

    /* renamed from: h */
    public void m33456h(C0139f emGroup) {
        if (this.f28872a == null) {
            m33454f();
        } else {
            if (emGroup == null || emGroup.m692d() == null) {
                return;
            }
            this.f28872a.put(emGroup.m693e(), emGroup);
        }
    }

    /* renamed from: i */
    public void m33457i(EMGroup emGroup) {
        if (emGroup == null) {
            return;
        }
        m33456h(new C0139f(emGroup));
    }

    /* renamed from: g */
    public void m33455g(List<C0139f> emGroupList) {
        m33454f();
        if (emGroupList != null) {
            for (int i11 = 0; i11 < emGroupList.size(); i11++) {
                C0139f c0139f = emGroupList.get(i11);
                Iterator<C0139f> it = this.f28872a.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        C0139f next = it.next();
                        if (TextUtils.equals(c0139f.m693e(), next.m693e())) {
                            emGroupList.remove(i11);
                            emGroupList.add(i11, next);
                            break;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: j */
    public void m33458j(String groupId) {
        EMGroup group = EMClient.getInstance().groupManager().getGroup(groupId);
        if (group != null) {
            m33457i(group);
        }
    }
}
