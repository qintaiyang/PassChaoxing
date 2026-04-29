package com.xiaomi.push;

import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.AbstractC32004fa;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.service.C32156aj;
import com.xiaomi.push.service.C32159am;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ez */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32002ez implements InterfaceC32013fj {

    /* renamed from: a */
    public static boolean f122669a;

    /* renamed from: a */
    private AbstractC32004fa f122671a;

    /* renamed from: a */
    private SimpleDateFormat f122674a = new SimpleDateFormat("hh:mm:ss aaa");

    /* renamed from: a */
    private a f122670a = null;

    /* renamed from: b */
    private a f122675b = null;

    /* renamed from: a */
    private InterfaceC32007fd f122672a = null;

    /* renamed from: a */
    private final String f122673a = "[Slim] ";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.ez$a */
    public class a implements InterfaceC32009ff, InterfaceC32014fk {

        /* renamed from: a */
        String f122678a;

        /* renamed from: a */
        private boolean f122679a;

        @Override // com.xiaomi.push.InterfaceC32014fk
        /* renamed from: a */
        public boolean mo128999a(AbstractC32018fo abstractC32018fo) {
            return true;
        }

        public a(boolean z11) {
            this.f122679a = z11;
            this.f122678a = z11 ? " RCV " : " Sent ";
        }

        @Override // com.xiaomi.push.InterfaceC32009ff
        /* renamed from: a */
        public void mo128998a(AbstractC32018fo abstractC32018fo) {
            if (C32002ez.f122669a) {
                AbstractC31818b.m128239c("[Slim] " + C32002ez.this.f122674a.format(new Date()) + this.f122678a + " PKT " + abstractC32018fo.mo129710a());
                return;
            }
            AbstractC31818b.m128239c("[Slim] " + C32002ez.this.f122674a.format(new Date()) + this.f122678a + " PKT [" + abstractC32018fo.m129746k() + "," + abstractC32018fo.m129745j() + "]");
        }

        @Override // com.xiaomi.push.InterfaceC32009ff
        /* renamed from: a */
        public void mo128997a(C31994er c31994er) throws NumberFormatException {
            if (C32002ez.f122669a) {
                AbstractC31818b.m128239c("[Slim] " + C32002ez.this.f122674a.format(new Date()) + this.f122678a + c31994er.toString());
            } else {
                AbstractC31818b.m128239c("[Slim] " + C32002ez.this.f122674a.format(new Date()) + this.f122678a + " Blob [" + c31994er.m129566a() + "," + c31994er.m129564a() + "," + C32156aj.m130824a(c31994er.m129590e()) + "]");
            }
            if (c31994er == null || c31994er.m129564a() != 99999) {
                return;
            }
            String strM129566a = c31994er.m129566a();
            C31994er c31994er2 = null;
            if (!this.f122679a) {
                if ("BIND".equals(strM129566a)) {
                    AbstractC31818b.m128227a("build binded result for loopback.");
                    C31965dp.d dVar = new C31965dp.d();
                    dVar.m129287a(true);
                    dVar.m129293c("login success.");
                    dVar.m129290b("success");
                    dVar.m129286a("success");
                    C31994er c31994er3 = new C31994er();
                    c31994er3.m129575a(dVar.m129471a(), (String) null);
                    c31994er3.m129574a((short) 2);
                    c31994er3.m129569a(99999);
                    c31994er3.m129573a("BIND", (String) null);
                    c31994er3.m129572a(c31994er.m129590e());
                    c31994er3.m129583b((String) null);
                    c31994er3.m129589c(c31994er.m129592g());
                    c31994er2 = c31994er3;
                } else if (!"UBND".equals(strM129566a) && "SECMSG".equals(strM129566a)) {
                    C31994er c31994er4 = new C31994er();
                    c31994er4.m129569a(99999);
                    c31994er4.m129573a("SECMSG", (String) null);
                    c31994er4.m129589c(c31994er.m129592g());
                    c31994er4.m129572a(c31994er.m129590e());
                    c31994er4.m129574a(c31994er.m129568a());
                    c31994er4.m129583b(c31994er.m129591f());
                    c31994er4.m129575a(c31994er.m129578a(C32159am.m130833a().m130836a(String.valueOf(99999), c31994er.m129592g()).f123987h), (String) null);
                    c31994er2 = c31994er4;
                }
            }
            if (c31994er2 != null) {
                for (Map.Entry<InterfaceC32009ff, AbstractC32004fa.a> entry : C32002ez.this.f122671a.m129644a().entrySet()) {
                    if (C32002ez.this.f122670a != entry.getKey()) {
                        entry.getValue().m129663a(c31994er2);
                    }
                }
            }
        }
    }

    public C32002ez(AbstractC32004fa abstractC32004fa) {
        this.f122671a = abstractC32004fa;
        m129634a();
    }

    /* renamed from: a */
    private void m129634a() {
        this.f122670a = new a(true);
        this.f122675b = new a(false);
        AbstractC32004fa abstractC32004fa = this.f122671a;
        a aVar = this.f122670a;
        abstractC32004fa.m129648a(aVar, aVar);
        AbstractC32004fa abstractC32004fa2 = this.f122671a;
        a aVar2 = this.f122675b;
        abstractC32004fa2.m129657b(aVar2, aVar2);
        this.f122672a = new InterfaceC32007fd() { // from class: com.xiaomi.push.ez.1
            @Override // com.xiaomi.push.InterfaceC32007fd
            /* renamed from: a */
            public void mo129055a(AbstractC32004fa abstractC32004fa3, int i11, Exception exc) {
                AbstractC31818b.m128239c("[Slim] " + C32002ez.this.f122674a.format(new Date()) + " Connection closed (" + C32002ez.this.f122671a.hashCode() + ")");
            }

            @Override // com.xiaomi.push.InterfaceC32007fd
            /* renamed from: b */
            public void mo129057b(AbstractC32004fa abstractC32004fa3) {
                AbstractC31818b.m128239c("[Slim] " + C32002ez.this.f122674a.format(new Date()) + " Connection reconnected (" + C32002ez.this.f122671a.hashCode() + ")");
            }

            @Override // com.xiaomi.push.InterfaceC32007fd
            /* renamed from: a */
            public void mo129056a(AbstractC32004fa abstractC32004fa3, Exception exc) {
                AbstractC31818b.m128239c("[Slim] " + C32002ez.this.f122674a.format(new Date()) + " Reconnection failed due to an exception (" + C32002ez.this.f122671a.hashCode() + ")");
                exc.printStackTrace();
            }

            @Override // com.xiaomi.push.InterfaceC32007fd
            /* renamed from: a */
            public void mo129054a(AbstractC32004fa abstractC32004fa3) {
                AbstractC31818b.m128239c("[Slim] " + C32002ez.this.f122674a.format(new Date()) + " Connection started (" + C32002ez.this.f122671a.hashCode() + ")");
            }
        };
    }
}
