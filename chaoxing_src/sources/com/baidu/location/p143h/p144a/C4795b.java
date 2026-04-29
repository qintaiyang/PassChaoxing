package com.baidu.location.p143h.p144a;

import android.os.Handler;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.baidu.location.h.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4795b {

    /* renamed from: a */
    private final Map<Integer, b> f11682a = new ConcurrentHashMap();

    /* renamed from: b */
    private Handler f11683b;

    /* renamed from: com.baidu.location.h.a.b$a */
    public static class a {

        /* renamed from: a */
        private static C4795b f11687a = new C4795b();
    }

    /* renamed from: com.baidu.location.h.a.b$b */
    public static class b {

        /* renamed from: a */
        Object f11688a;

        /* renamed from: b */
        EnumC4794a f11689b;
    }

    /* renamed from: a */
    public static C4795b m13817a() {
        return a.f11687a;
    }

    /* renamed from: a */
    public static void m13818a(final int i11, final String str) {
        b bVar;
        Object obj;
        C4795b c4795bM13817a = m13817a();
        Map<Integer, b> map = c4795bM13817a.f11682a;
        if (!map.containsKey(Integer.valueOf(i11)) || (bVar = map.get(Integer.valueOf(i11))) == null || (obj = bVar.f11688a) == null) {
            return;
        }
        if (obj instanceof Handler) {
            Handler handler = (Handler) obj;
            Message messageObtainMessage = handler.obtainMessage(i11);
            messageObtainMessage.obj = str;
            handler.sendMessage(messageObtainMessage);
            return;
        }
        if (obj instanceof InterfaceC4796c) {
            final InterfaceC4796c interfaceC4796c = (InterfaceC4796c) obj;
            Handler handler2 = c4795bM13817a.f11683b;
            if (bVar.f11689b != EnumC4794a.MAIN || handler2 == null) {
                interfaceC4796c.m13821a(i11, str);
            } else {
                handler2.post(new Runnable() { // from class: com.baidu.location.h.a.b.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        interfaceC4796c.m13821a(i11, str);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* renamed from: b */
    public void m13819b() {
        this.f11683b = new Handler();
    }
}
