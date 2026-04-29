package com.networkbench.agent.impl.asyncaction;

import android.os.Handler;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.asyncaction.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29123m {

    /* renamed from: a */
    private static final InterfaceC29242e f109816a = C29243f.m117462a();

    /* renamed from: b */
    private static final String f109817b = "nbsHandler";

    /* renamed from: c */
    private static final String f109818c = "handleMessage";

    /* renamed from: b */
    private <T> boolean m116858b(T t11) {
        return t11.getClass().isAssignableFrom(Handler.class);
    }

    /* renamed from: a */
    public <T> void m116860a(T t11) throws Exception {
        if (m116857b()) {
            InterfaceC29242e interfaceC29242e = f109816a;
            interfaceC29242e.mo117454a("invoke source: " + C29682ag.m119651f(6));
            interfaceC29242e.mo117454a("configInstrumentHandler to instrumentObj:" + t11.getClass().getName());
            if ((t11 instanceof Handler) && m116858b(t11)) {
                interfaceC29242e.mo117461e("handler not rewrite handleMessage, skip");
            } else {
                m116856a(t11, new NBSRunnableHandler(m116859a()));
            }
        }
    }

    /* renamed from: b */
    private boolean m116857b() {
        if (!C29705p.m119822v().m119883ah()) {
            f109816a.mo117454a("ui is closed");
            return false;
        }
        C29126p c29126pM116859a = m116859a();
        if (c29126pM116859a != null && c29126pM116859a.m116885d() != null) {
            return true;
        }
        f109816a.mo117461e("traceEngine or currentContextTrace is null, skip async hook");
        return false;
    }

    /* renamed from: a */
    public C29126p m116859a() {
        return C29126p.m116874a();
    }

    /* renamed from: a */
    private <T> void m116856a(T t11, NBSRunnableHandler nBSRunnableHandler) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField;
        try {
            try {
                declaredField = t11.getClass().getField(f109817b);
            } catch (Exception e11) {
                f109816a.mo117461e("getField nbsHandler failed" + e11);
                declaredField = null;
            }
            if (declaredField == null) {
                declaredField = t11.getClass().getDeclaredField(f109817b);
            }
            declaredField.setAccessible(true);
            declaredField.set(t11, nBSRunnableHandler);
        } catch (Exception e12) {
            f109816a.mo117455a("set nbsHandler failed", e12);
        }
    }
}
