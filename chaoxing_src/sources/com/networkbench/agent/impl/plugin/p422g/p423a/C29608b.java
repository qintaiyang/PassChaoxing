package com.networkbench.agent.impl.plugin.p422g.p423a;

import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.plugin.p422g.p423a.p424a.C29605b;
import com.networkbench.agent.impl.plugin.p422g.p423a.p424a.C29606c;
import com.networkbench.agent.impl.plugin.p422g.p423a.p424a.C29607d;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import kotlinx.coroutines.CoroutineContextKt;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.g.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29608b {

    /* renamed from: a */
    private final String f111824a;

    /* renamed from: b */
    private final String f111825b;

    /* renamed from: c */
    private final InterfaceC29609c f111826c;

    /* renamed from: d */
    private final a f111827d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.g.a.b$a */
    public interface a {
        /* renamed from: a */
        void mo118906a(b bVar);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.g.a.b$b */
    public static class b {

        /* renamed from: a */
        public final int f111828a;

        /* renamed from: b */
        public final int f111829b;

        /* renamed from: c */
        public final C29606c[] f111830c;

        /* renamed from: d */
        public final String f111831d;

        private b(int i11, int i12, C29606c[] c29606cArr, String str) {
            this.f111828a = i11;
            this.f111829b = i12;
            this.f111830c = c29606cArr;
            this.f111831d = str;
        }
    }

    /* renamed from: a */
    public static void m119111a(String str, InterfaceC29609c interfaceC29609c, a aVar) {
        m119112a(str, null, interfaceC29609c, aVar);
    }

    /* renamed from: a */
    public static void m119112a(String str, String str2, InterfaceC29609c interfaceC29609c, a aVar) {
        String[] strArrM119090a;
        if (str2 == null && (strArrM119090a = C29603a.m119090a()) != null) {
            str2 = strArrM119090a[0];
        }
        new C29608b(str, str2, interfaceC29609c, aVar).m119110a();
    }

    private C29608b(String str, String str2, InterfaceC29609c interfaceC29609c, a aVar) {
        this.f111824a = str;
        this.f111825b = str2;
        this.f111826c = interfaceC29609c;
        this.f111827d = aVar;
    }

    /* renamed from: a */
    private void m119110a() {
        try {
            if (this.f111825b == null) {
                this.f111827d.mo118906a(new b(-1, 0, null, "dns has an error ."));
                return;
            }
            this.f111826c.mo119113a("nslookup " + this.f111824a + CoroutineContextKt.f136668a + this.f111825b);
            try {
                C29607d c29607d = new C29607d(InetAddress.getByName(this.f111825b));
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C29606c[] c29606cArrM119109a = c29607d.m119109a(this.f111824a);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    for (C29606c c29606c : c29606cArrM119109a) {
                        this.f111826c.mo119113a(c29606c.toString());
                    }
                    this.f111827d.mo118906a(new b(0, (int) jCurrentTimeMillis2, c29606cArrM119109a, C29605b.m119095a(C29605b.f111792a.ordinal())));
                } catch (IOException e11) {
                    String message = e11.getMessage();
                    e11.printStackTrace();
                    if (message == null) {
                        message = e11.toString();
                    }
                    this.f111827d.mo118906a(new b(-3, 0, null, message));
                }
            } catch (UnknownHostException e12) {
                b bVar = new b(-1, 0, null, "nslookup server invalid : " + e12.getMessage());
                this.f111826c.mo119113a("nslookup server invalid");
                this.f111827d.mo118906a(bVar);
            }
        } catch (Throwable th2) {
            C29245h.m117475c("NsLookup run has an error , ", th2);
        }
    }
}
