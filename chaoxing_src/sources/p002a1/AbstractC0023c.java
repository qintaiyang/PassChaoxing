package p002a1;

import com.alibaba.fastjson2.JSONWriter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a1.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public abstract class AbstractC0023c implements InterfaceC0040o {

    /* renamed from: a */
    public static final ThreadLocal<JSONWriter> f95a = new ThreadLocal<>();

    /* renamed from: l */
    public abstract void m104l(Object obj);

    /* renamed from: k */
    public void m103k(JSONWriter jSONWriter, Object obj) {
        ThreadLocal<JSONWriter> threadLocal = f95a;
        JSONWriter jSONWriter2 = threadLocal.get();
        threadLocal.set(jSONWriter);
        m104l(obj);
        threadLocal.set(jSONWriter2);
    }

    /* renamed from: m */
    public final void m105m(String str, Object obj) {
        JSONWriter jSONWriter = f95a.get();
        boolean zM10275g = jSONWriter.m10275g(obj);
        jSONWriter.mo10258Z1(str);
        jSONWriter.mo10324v1();
        jSONWriter.mo10291l1(obj);
        if (zM10275g) {
            return;
        }
        jSONWriter.m10255Y0(obj);
    }
}
