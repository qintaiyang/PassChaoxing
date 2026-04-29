package com.networkbench.agent.impl.socket;

import android.text.TextUtils;
import com.networkbench.agent.impl.p391d.C29244g;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.socket.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29646o {

    /* renamed from: b */
    private static final InterfaceC29242e f112005b = new C29244g();

    /* renamed from: a */
    public final ConcurrentHashMap<String, C29645n> f112006a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public void m119196a(String str, int i11, int i12) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C29645n c29645n = new C29645n();
        c29645n.m119193a(i11);
        c29645n.m119195b(i12);
        this.f112006a.put(str, c29645n);
    }

    /* renamed from: b */
    public C29645n m119198b(String str) {
        if (str == null || this.f112006a.get(str) == null) {
            return null;
        }
        return this.f112006a.get(str);
    }

    /* renamed from: c */
    public int m119199c(String str) {
        if (str == null || this.f112006a.get(str) == null) {
            return -1;
        }
        return this.f112006a.get(str).m119192a();
    }

    /* renamed from: d */
    public int m119200d(String str) {
        if (str == null || this.f112006a.get(str) == null) {
            return -1;
        }
        return this.f112006a.get(str).m119194b();
    }

    /* renamed from: e */
    public C29645n m119201e(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (Map.Entry<String, C29645n> entry : this.f112006a.entrySet()) {
                if (str.contains(entry.getKey().toString())) {
                    return entry.getValue();
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public boolean m119197a(String str) {
        return (str == null || this.f112006a.get(str) == null || this.f112006a.get(str) == null) ? false : true;
    }
}
