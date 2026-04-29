package com.baidu.location.p110h.p111a;

import android.os.Handler;
import android.os.Message;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.baidu.location.h.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4269b {

    /* renamed from: a */
    private final Map<Integer, b> f9955a = new ConcurrentHashMap();

    /* renamed from: b */
    private Handler f9956b;

    /* renamed from: com.baidu.location.h.a.b$a */
    public static class a {

        /* renamed from: a */
        private static C4269b f9960a = new C4269b();
    }

    /* renamed from: com.baidu.location.h.a.b$b */
    public static class b {

        /* renamed from: a */
        Object f9961a;

        /* renamed from: b */
        EnumC4268a f9962b;
    }

    /* renamed from: a */
    public static C4269b m10536a() {
        return a.f9960a;
    }

    /* renamed from: a */
    public static void m10537a(final int i9, final String str) {
        b bVar;
        Object obj;
        C4269b c4269bM10536a = m10536a();
        Map<Integer, b> map = c4269bM10536a.f9955a;
        if (!map.containsKey(Integer.valueOf(i9)) || (bVar = map.get(Integer.valueOf(i9))) == null || (obj = bVar.f9961a) == null) {
            return;
        }
        if (obj instanceof Handler) {
            Handler handler = (Handler) obj;
            Message messageObtainMessage = handler.obtainMessage(i9);
            messageObtainMessage.obj = str;
            handler.sendMessage(messageObtainMessage);
            return;
        }
        if (obj instanceof InterfaceC4270c) {
            final InterfaceC4270c interfaceC4270c = (InterfaceC4270c) obj;
            Handler handler2 = c4269bM10536a.f9956b;
            if (bVar.f9962b != EnumC4268a.MAIN || handler2 == null) {
                interfaceC4270c.m10540a(i9, str);
            } else {
                handler2.post(new Runnable() { // from class: com.baidu.location.h.a.b.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        interfaceC4270c.m10540a(i9, str);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
            }
        }
    }

    /* renamed from: b */
    public void m10538b() {
        this.f9956b = new Handler();
    }
}
