package com.networkbench.agent.impl.p377b;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.NBSAppAgent;
import com.networkbench.agent.impl.crash.InterfaceC29228h;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConnectionInterface;
import com.networkbench.agent.impl.harvest.HarvestURLConnection;
import com.networkbench.agent.impl.harvest.p406a.C29419l;
import com.networkbench.agent.impl.harvest.p406a.EnumC29425r;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p412j.EnumC29470d;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29705p;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.b.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC29129a implements Runnable {

    /* renamed from: b */
    private static final InterfaceC29242e f109854b = C29243f.m117462a();

    /* renamed from: a */
    private String f109855a;

    /* renamed from: c */
    private InterfaceC29228h f109856c;

    /* renamed from: d */
    private String f109857d;

    /* renamed from: e */
    private String f109858e;

    /* renamed from: f */
    private EnumC29470d f109859f;

    /* renamed from: g */
    private String f109860g;

    /* renamed from: h */
    private HarvestConnectionInterface f109861h;

    /* renamed from: i */
    private String f109862i;

    /* renamed from: a */
    public void m116935a(String str) {
        this.f109862i = str;
    }

    /* renamed from: a */
    private void m116934a() {
        try {
            this.f109856c.mo117379b(this.f109857d);
            f109854b.mo117454a("deleteStoreInfo--- userActionId : " + this.f109860g);
            if (TextUtils.isEmpty(this.f109860g)) {
                return;
            }
            Harvest.getInstance().getHarvester().sendForgeUserActionItemHttp(this.f109860g, this.f109862i);
        } catch (Throwable unused) {
            this.f109856c.mo117381d();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            EnumC29425r enumC29425r = EnumC29425r.CRASH_DATA;
            if (EnumC29470d.ANR_DATA == this.f109859f) {
                enumC29425r = EnumC29425r.ANR_DATA;
            }
            AbstractC29433c abstractC29433cSendDataStr = this.f109861h.sendDataStr(this.f109855a, C29419l.m118432a(enumC29425r, this.f109858e, C29705p.m119822v().m119840R()));
            C29245h.m117497x("harvestResponse : " + abstractC29433cSendDataStr.toString());
            if (abstractC29433cSendDataStr.m118485e()) {
                NBSAppAgent.disableTimeUnit(TimeUnit.MILLISECONDS, abstractC29433cSendDataStr.m118471a());
            }
            if (abstractC29433cSendDataStr.m118488h()) {
                C29245h.m117497x("harvestResponse.isOK()");
                m116934a();
            } else if (abstractC29433cSendDataStr.m118490j().f111207s == 464 || abstractC29433cSendDataStr.m118490j().f111207s == -1 || abstractC29433cSendDataStr.m118490j().f111207s == 460 || abstractC29433cSendDataStr.m118490j().f111207s == 462) {
                C29245h.m117497x("harvestResponse  code  : " + abstractC29433cSendDataStr.m118490j().f111207s);
                m116934a();
            }
        } catch (Throwable unused) {
        }
    }

    public RunnableC29129a(String str, InterfaceC29228h interfaceC29228h, String str2, String str3, EnumC29470d enumC29470d, String str4) throws C29693d {
        if (str != null && !TextUtils.isEmpty(str3)) {
            this.f109855a = str;
            this.f109856c = interfaceC29228h;
            this.f109857d = str2;
            this.f109858e = str3;
            this.f109859f = enumC29470d;
            this.f109860g = str4;
            this.f109861h = new HarvestURLConnection(C29682ag.m119665i(), NBSAgent.getDeviceInformation().initUserHeaderValue(), C29705p.m119822v().m119823A());
            return;
        }
        throw new C29693d("error param in anrSender");
    }
}
