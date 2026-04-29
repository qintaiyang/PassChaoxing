package com.networkbench.agent.impl.plugin.traceroute;

import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.AbstractRunnableC29711v;
import com.networkbench.agent.impl.util.p430b.C29686a;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class TraceRoute {

    /* renamed from: a */
    protected static InterfaceC29242e f111878a = C29243f.m117462a();

    /* renamed from: b */
    private StringBuilder f111879b;

    /* renamed from: c */
    private InterfaceC29619a f111880c;

    /* renamed from: a */
    public void m119132a(InterfaceC29619a interfaceC29619a) {
        this.f111880c = interfaceC29619a;
    }

    public void clearResult() {
        this.f111879b = null;
    }

    public native int execute(Object[] objArr);

    /* renamed from: a */
    public C29620b m119130a(String str, Boolean bool) {
        final ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("traceroute");
        arrayList.add(str);
        if (!bool.booleanValue()) {
            return m119131a(arrayList);
        }
        C29686a.m119724a().m119728a(new AbstractRunnableC29711v() { // from class: com.networkbench.agent.impl.plugin.traceroute.TraceRoute.1
            @Override // com.networkbench.agent.impl.util.AbstractRunnableC29711v
            public void tryCatchRun() {
                try {
                    TraceRoute.this.m119131a(arrayList);
                } catch (Throwable th2) {
                    C29245h.m117490q("TraceRouteResult   has an error : " + th2.getMessage());
                }
            }
        });
        return null;
    }

    public void appendResult(String str) {
        if (this.f111879b == null) {
            this.f111879b = new StringBuilder();
        }
        this.f111879b.append(str);
        InterfaceC29619a interfaceC29619a = this.f111880c;
        if (interfaceC29619a != null) {
            interfaceC29619a.m119135a(str);
        }
    }

    static {
        try {
            System.loadLibrary("nbstraceroute");
        } catch (UnsatisfiedLinkError e11) {
            f111878a.mo117455a("load traceroute so UnsatisfiedLinkError", e11);
        } catch (Throwable th2) {
            f111878a.mo117455a("load traceroute so Exception", th2);
        }
    }

    /* renamed from: a */
    public C29620b m119131a(ArrayList<String> arrayList) {
        StringBuilder sb2;
        C29620b c29620b = new C29620b();
        f111878a.mo117454a("begin execute by so file");
        try {
            c29620b.f111885b = execute(arrayList.toArray());
        } catch (Throwable th2) {
            f111878a.mo117455a("error invoke execute", th2);
        }
        int i11 = c29620b.f111885b;
        if (i11 == 0 && (sb2 = this.f111879b) != null) {
            c29620b.f111886c = sb2.toString();
            this.f111880c.m119134a(c29620b);
        } else {
            c29620b.f111886c = "execute traceroute failed.";
            this.f111880c.m119133a(i11, "execute traceroute failed.");
        }
        return c29620b;
    }
}
