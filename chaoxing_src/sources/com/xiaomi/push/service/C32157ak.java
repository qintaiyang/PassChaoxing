package com.xiaomi.push.service;

import android.os.RemoteException;
import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.chaoxing.mobile.chat.C8560b;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.AbstractC32018fo;
import com.xiaomi.push.C31925cc;
import com.xiaomi.push.C31929cg;
import com.xiaomi.push.C31951db;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.C31992ep;
import com.xiaomi.push.C31994er;
import com.xiaomi.push.C32005fb;
import com.xiaomi.push.C32015fl;
import com.xiaomi.push.C32016fm;
import com.xiaomi.push.C32017fn;
import com.xiaomi.push.C32029fz;
import com.xiaomi.push.EnumC31985ei;
import com.xiaomi.push.service.C32159am;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.ak */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32157ak {

    /* renamed from: a */
    private XMPushService f123962a;

    /* renamed from: a */
    public void m130830a(AbstractC32018fo abstractC32018fo) {
        if (!"5".equals(abstractC32018fo.m129746k())) {
            m130827b(abstractC32018fo);
        }
        String strM129746k = abstractC32018fo.m129746k();
        if (TextUtils.isEmpty(strM129746k)) {
            strM129746k = "1";
            abstractC32018fo.m129749l("1");
        }
        String str = strM129746k;
        if (str.equals("0")) {
            AbstractC31818b.m128227a("Received wrong packet with chid = 0 : " + abstractC32018fo.mo129710a());
        }
        if (abstractC32018fo instanceof C32016fm) {
            C32015fl c32015flM129737a = abstractC32018fo.m129737a("kick");
            if (c32015flM129737a != null) {
                String strM129748l = abstractC32018fo.m129748l();
                String strM129702a = c32015flM129737a.m129702a("type");
                String strM129702a2 = c32015flM129737a.m129702a(C8560b.f28065B);
                AbstractC31818b.m128227a("kicked by server, chid=" + str + " res=" + C32159am.b.m130850a(strM129748l) + " type=" + strM129702a + " reason=" + strM129702a2);
                if (!"wait".equals(strM129702a)) {
                    this.f123962a.m130682a(str, strM129748l, 3, strM129702a2, strM129702a);
                    C32159am.m130833a().m130846a(str, strM129748l);
                    return;
                }
                C32159am.b bVarM130836a = C32159am.m130833a().m130836a(str, strM129748l);
                if (bVarM130836a != null) {
                    this.f123962a.m130681a(bVarM130836a);
                    bVarM130836a.m130861a(C32159am.c.unbind, 3, 0, strM129702a2, strM129702a);
                    return;
                }
                return;
            }
        } else if (abstractC32018fo instanceof C32017fn) {
            C32017fn c32017fn = (C32017fn) abstractC32018fo;
            if ("redir".equals(c32017fn.m129718b())) {
                C32015fl c32015flM129737a2 = c32017fn.m129737a(DispatchConstants.HOSTS);
                if (c32015flM129737a2 != null) {
                    m130826a(c32015flM129737a2);
                    return;
                }
                return;
            }
        }
        this.f123962a.m130689b().m130995a(this.f123962a, str, abstractC32018fo);
    }

    /* renamed from: b */
    public void m130831b(C31994er c31994er) throws RemoteException {
        String strM129566a = c31994er.m129566a();
        if (c31994er.m129564a() == 0) {
            if ("PING".equals(strM129566a)) {
                byte[] bArrM129577a = c31994er.m129577a();
                if (bArrM129577a != null && bArrM129577a.length > 0) {
                    C31965dp.j jVarM129368a = C31965dp.j.m129368a(bArrM129577a);
                    if (jVarM129368a.m129374b()) {
                        C32170ax.m130899a().m130910a(jVarM129368a.m129370a());
                    }
                }
                if (!"com.xiaomi.xmsf".equals(this.f123962a.getPackageName())) {
                    this.f123962a.m130674a();
                }
                if ("1".equals(c31994er.m129590e())) {
                    AbstractC31818b.m128227a("received a server ping");
                } else {
                    C31992ep.m129557b();
                }
                this.f123962a.m130690b();
                return;
            }
            if (!"SYNC".equals(strM129566a)) {
                if ("NOTIFY".equals(c31994er.m129566a())) {
                    C31965dp.h hVarM129357a = C31965dp.h.m129357a(c31994er.m129577a());
                    AbstractC31818b.m128227a("notify by server err = " + hVarM129357a.m129363c() + " desc = " + hVarM129357a.m129360a());
                    return;
                }
                return;
            }
            if ("CONF".equals(c31994er.m129581b())) {
                C32170ax.m130899a().m130910a(C31965dp.b.m129254a(c31994er.m129577a()));
                return;
            }
            if (TextUtils.equals("U", c31994er.m129581b())) {
                C31965dp.k kVarM129375a = C31965dp.k.m129375a(c31994er.m129577a());
                C31951db.m129142a(this.f123962a).m129151a(kVarM129375a.m129381a(), kVarM129375a.m129386b(), new Date(kVarM129375a.m129376a()), new Date(kVarM129375a.m129383b()), kVarM129375a.m129388c() * 1024, kVarM129375a.m129391e());
                C31994er c31994er2 = new C31994er();
                c31994er2.m129569a(0);
                c31994er2.m129573a(c31994er.m129566a(), "UCA");
                c31994er2.m129572a(c31994er.m129590e());
                XMPushService xMPushService = this.f123962a;
                xMPushService.m130678a(new C32169aw(xMPushService, c31994er2));
                return;
            }
            if (TextUtils.equals("P", c31994er.m129581b())) {
                C31965dp.i iVarM129364a = C31965dp.i.m129364a(c31994er.m129577a());
                C31994er c31994er3 = new C31994er();
                c31994er3.m129569a(0);
                c31994er3.m129573a(c31994er.m129566a(), "PCA");
                c31994er3.m129572a(c31994er.m129590e());
                C31965dp.i iVar = new C31965dp.i();
                if (iVarM129364a.m129367a()) {
                    iVar.m129366a(iVarM129364a.m129365a());
                }
                c31994er3.m129575a(iVar.m129471a(), (String) null);
                XMPushService xMPushService2 = this.f123962a;
                xMPushService2.m130678a(new C32169aw(xMPushService2, c31994er3));
                AbstractC31818b.m128227a("ACK msgP: id = " + c31994er.m129590e());
                return;
            }
            return;
        }
        String string = Integer.toString(c31994er.m129564a());
        if ("SECMSG".equals(c31994er.m129566a())) {
            if (!c31994er.m129576a()) {
                this.f123962a.m130689b().m130994a(this.f123962a, string, c31994er);
                return;
            }
            AbstractC31818b.m128227a("Recv SECMSG errCode = " + c31994er.m129579b() + " errStr = " + c31994er.m129587c());
            return;
        }
        if (!"BIND".equals(strM129566a)) {
            if ("KICK".equals(strM129566a)) {
                C31965dp.g gVarM129347a = C31965dp.g.m129347a(c31994er.m129577a());
                String strM129592g = c31994er.m129592g();
                String strM129349a = gVarM129347a.m129349a();
                String strM129352b = gVarM129347a.m129352b();
                AbstractC31818b.m128227a("kicked by server, chid=" + string + " res= " + C32159am.b.m130850a(strM129592g) + " type=" + strM129349a + " reason=" + strM129352b);
                if (!"wait".equals(strM129349a)) {
                    this.f123962a.m130682a(string, strM129592g, 3, strM129352b, strM129349a);
                    C32159am.m130833a().m130846a(string, strM129592g);
                    return;
                }
                C32159am.b bVarM130836a = C32159am.m130833a().m130836a(string, strM129592g);
                if (bVarM130836a != null) {
                    this.f123962a.m130681a(bVarM130836a);
                    bVarM130836a.m130861a(C32159am.c.unbind, 3, 0, strM129352b, strM129349a);
                    return;
                }
                return;
            }
            return;
        }
        C31965dp.d dVarM129285a = C31965dp.d.m129285a(c31994er.m129577a());
        String strM129592g2 = c31994er.m129592g();
        C32159am.b bVarM130836a2 = C32159am.m130833a().m130836a(string, strM129592g2);
        if (bVarM130836a2 == null) {
            return;
        }
        if (dVarM129285a.m129289a()) {
            AbstractC31818b.m128227a("SMACK: channel bind succeeded, chid=" + c31994er.m129564a());
            bVarM130836a2.m130861a(C32159am.c.binded, 1, 0, (String) null, (String) null);
            return;
        }
        String strM129288a = dVarM129285a.m129288a();
        if ("auth".equals(strM129288a)) {
            if ("invalid-sig".equals(dVarM129285a.m129291b())) {
                AbstractC31818b.m128227a("SMACK: bind error invalid-sig token = " + bVarM130836a2.f123982c + " sec = " + bVarM130836a2.f123987h);
                C31992ep.m129551a(0, EnumC31985ei.BIND_INVALID_SIG.m129481a(), 1, null, 0);
            }
            bVarM130836a2.m130861a(C32159am.c.unbind, 1, 5, dVarM129285a.m129291b(), strM129288a);
            C32159am.m130833a().m130846a(string, strM129592g2);
        } else if ("cancel".equals(strM129288a)) {
            bVarM130836a2.m130861a(C32159am.c.unbind, 1, 7, dVarM129285a.m129291b(), strM129288a);
            C32159am.m130833a().m130846a(string, strM129592g2);
        } else if ("wait".equals(strM129288a)) {
            this.f123962a.m130681a(bVarM130836a2);
            bVarM130836a2.m130861a(C32159am.c.unbind, 1, 7, dVarM129285a.m129291b(), strM129288a);
        }
        AbstractC31818b.m128227a("SMACK: channel bind failed, chid=" + string + " reason=" + dVarM129285a.m129291b());
    }

    public C32157ak(XMPushService xMPushService) {
        this.f123962a = xMPushService;
    }

    /* renamed from: c */
    private void m130828c(C31994er c31994er) {
        C32159am.b bVarM130836a;
        String strM129592g = c31994er.m129592g();
        String string = Integer.toString(c31994er.m129564a());
        if (!TextUtils.isEmpty(strM129592g) && !TextUtils.isEmpty(string) && (bVarM130836a = C32159am.m130833a().m130836a(string, strM129592g)) != null) {
            C32029fz.m129798a(this.f123962a, bVarM130836a.f123976a, c31994er.mo129585c(), true, true, System.currentTimeMillis());
        }
    }

    /* renamed from: a */
    public void m130829a(C31994er c31994er) {
        if (5 != c31994er.m129564a()) {
            m130828c(c31994er);
        }
        try {
            m130831b(c31994er);
        } catch (Exception e11) {
            AbstractC31818b.m128229a("handle Blob chid = " + c31994er.m129564a() + " cmd = " + c31994er.m129566a() + " packetid = " + c31994er.m129590e() + " failure ", e11);
        }
    }

    /* renamed from: a */
    private void m130826a(C32015fl c32015fl) {
        String strM129706c = c32015fl.m129706c();
        if (TextUtils.isEmpty(strM129706c)) {
            return;
        }
        String[] strArrSplit = strM129706c.split(";");
        C31925cc c31925ccM128958a = C31929cg.m128947a().m128958a(C32005fb.m129665a(), false);
        if (c31925ccM128958a == null || strArrSplit.length <= 0) {
            return;
        }
        c31925ccM128958a.m128927a(strArrSplit);
        this.f123962a.m130676a(20, (Exception) null);
        this.f123962a.m130684a(true);
    }

    /* renamed from: b */
    private void m130827b(AbstractC32018fo abstractC32018fo) {
        C32159am.b bVarM130836a;
        String strM129748l = abstractC32018fo.m129748l();
        String strM129746k = abstractC32018fo.m129746k();
        if (TextUtils.isEmpty(strM129748l) || TextUtils.isEmpty(strM129746k) || (bVarM130836a = C32159am.m130833a().m130836a(strM129746k, strM129748l)) == null) {
            return;
        }
        C32029fz.m129798a(this.f123962a, bVarM130836a.f123976a, C32029fz.m129790a(abstractC32018fo.mo129710a()), true, true, System.currentTimeMillis());
    }
}
