package com.networkbench.agent.impl.p402g;

import android.content.Context;
import com.networkbench.agent.impl.coulometry.CoulometryModuleWrapper;
import com.networkbench.agent.impl.harvest.p406a.p407a.C29407c;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.g.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29381d {

    /* renamed from: a */
    public static final int f111000a = 1;

    /* renamed from: b */
    private static C29381d f111001b = null;

    /* renamed from: c */
    private static final String f111002c = "com.networkbench.agent.impl.coulometry.CoulometryModuleWrapper";

    /* renamed from: d */
    private Map<String, InterfaceC29380c> f111003d = new ConcurrentHashMap();

    /* renamed from: a */
    public static C29381d m118287a() {
        if (f111001b == null) {
            synchronized (C29381d.class) {
                try {
                    if (f111001b == null) {
                        f111001b = new C29381d();
                    }
                } finally {
                }
            }
        }
        return f111001b;
    }

    /* renamed from: b */
    public void m118290b() {
        Iterator<InterfaceC29380c> it = this.f111003d.values().iterator();
        while (it.hasNext()) {
            it.next().harvestRestart();
        }
    }

    /* renamed from: c */
    public void m118291c() {
        Iterator<InterfaceC29380c> it = this.f111003d.values().iterator();
        while (it.hasNext()) {
            it.next().harvestStop();
        }
    }

    private C29381d() {
    }

    /* renamed from: a */
    public String m118288a(String str) {
        return CoulometryModuleWrapper.getInstance().getModuleData();
    }

    /* renamed from: a */
    public void m118289a(Context context, InterfaceC29242e interfaceC29242e, int i11, C29407c c29407c) {
        CoulometryModuleWrapper.getInstance().initModule(context, interfaceC29242e, c29407c, i11);
    }
}
