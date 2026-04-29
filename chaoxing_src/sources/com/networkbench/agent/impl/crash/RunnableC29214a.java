package com.networkbench.agent.impl.crash;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestSoc;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.com.google.gson.JsonObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class RunnableC29214a implements Runnable {

    /* renamed from: b */
    private static final InterfaceC29242e f110152b = C29243f.m117462a();

    /* renamed from: a */
    private JsonObject f110153a;

    /* renamed from: c */
    private InterfaceC29228h f110154c;

    /* renamed from: d */
    private String f110155d;

    /* renamed from: e */
    private int f110156e;

    /* renamed from: f */
    private String f110157f;

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractC29433c abstractC29433cSendDataInfo = HarvestSoc.sendDataInfo(this.f110153a.toString(), this.f110156e, C29705p.m119822v().m119834L(), "token=");
            if (abstractC29433cSendDataInfo != null) {
                InterfaceC29242e interfaceC29242e = f110152b;
                interfaceC29242e.mo117454a("crash report status code:" + abstractC29433cSendDataInfo.m118489i());
                if (abstractC29433cSendDataInfo.m118489i() < 400) {
                    try {
                        interfaceC29242e.mo117454a("start to delete store crash");
                        this.f110154c.mo117379b(this.f110155d);
                        interfaceC29242e.mo117454a("report crash success ,crash has been delete");
                        if (this.f110156e == 5 && !TextUtils.isEmpty(this.f110157f)) {
                            Harvest.getInstance().getHarvester().sendForgeUserActionItemPb(this.f110157f);
                        }
                    } catch (Throwable th2) {
                        f110152b.mo117455a("delete Crash occor an Exception,delete all store Crash", th2);
                        this.f110154c.mo117381d();
                    }
                }
            }
        } catch (Throwable th3) {
            f110152b.mo117455a("crash report thread occur Exception", th3);
        }
    }

    public RunnableC29214a(JsonObject jsonObject, InterfaceC29228h interfaceC29228h, String str, int i11, String str2) {
        if (jsonObject != null && interfaceC29228h != null) {
            this.f110153a = jsonObject;
            this.f110154c = interfaceC29228h;
            this.f110155d = str;
            this.f110156e = i11;
            this.f110157f = str2;
            return;
        }
        throw new IllegalArgumentException("error in param in error runnable");
    }
}
