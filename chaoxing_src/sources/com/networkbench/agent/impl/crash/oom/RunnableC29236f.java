package com.networkbench.agent.impl.crash.oom;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConnectionInterface;
import com.networkbench.agent.impl.harvest.HarvestURLConnection;
import com.networkbench.agent.impl.harvest.p406a.C29419l;
import com.networkbench.agent.impl.harvest.p406a.EnumC29425r;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.p412j.EnumC29470d;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29693d;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.oom.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC29236f implements Runnable {

    /* renamed from: a */
    private static final String f110295a = "NBSAgent.OOMSenderRunnable";

    /* renamed from: b */
    private String f110296b;

    /* renamed from: c */
    private String f110297c;

    /* renamed from: d */
    private String f110298d;

    /* renamed from: e */
    private HarvestConnectionInterface f110299e;

    /* renamed from: f */
    private File f110300f;

    /* renamed from: a */
    private boolean m117423a() {
        File file = new File(this.f110300f.getAbsolutePath().replace(".json", ".content"));
        if (file.exists()) {
            file.delete();
        }
        return this.f110300f.delete();
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractC29433c abstractC29433cSendDataStr = this.f110299e.sendDataStr(this.f110296b, C29419l.m118432a(EnumC29425r.CRASH_DATA, this.f110297c, C29705p.m119822v().m119840R()));
            if (abstractC29433cSendDataStr.m118485e()) {
                Harvest.getInstance().getHarvester().doDisabledTimeout(abstractC29433cSendDataStr.m118471a());
            }
            if (abstractC29433cSendDataStr.m118488h()) {
                Logger.debug(f110295a, "harvestResponse.isOK(), delete file result is:" + m117423a());
                return;
            }
            Harvest.getInstance().getHarvester().processError(abstractC29433cSendDataStr);
            if (abstractC29433cSendDataStr.m118490j().f111207s == 464 || abstractC29433cSendDataStr.m118490j().f111207s == -1 || abstractC29433cSendDataStr.m118490j().f111207s == 460 || abstractC29433cSendDataStr.m118490j().f111207s == 462) {
                Logger.debug(f110295a, "harvestResponse  code  : " + abstractC29433cSendDataStr.m118490j().f111207s + ", delete file result is:" + m117423a());
            }
        } catch (Throwable unused) {
        }
    }

    public RunnableC29236f(String str, String str2, EnumC29470d enumC29470d, String str3, File file) throws C29693d {
        if (str != null && !TextUtils.isEmpty(str2)) {
            this.f110296b = str;
            this.f110297c = str2;
            this.f110298d = str3;
            this.f110300f = file;
            this.f110299e = new HarvestURLConnection(C29682ag.m119665i(), NBSAgent.getDeviceInformation().initUserHeaderValue(), C29705p.m119822v().m119823A());
            return;
        }
        throw new C29693d("error param in anrSender");
    }
}
