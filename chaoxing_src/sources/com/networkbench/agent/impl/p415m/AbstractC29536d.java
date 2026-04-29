package com.networkbench.agent.impl.p415m;

import android.content.Context;
import com.networkbench.agent.impl.harvest.ConfigurationName;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HarvestConnection;
import com.networkbench.agent.impl.harvest.p406a.EnumC29425r;
import com.networkbench.agent.impl.harvest.p408b.C29430b;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.harvest.type.HarvestableObject;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p414l.C29515a;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.p430b.C29686a;
import com.networkbench.com.google.gson.JsonObject;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.m.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29536d extends HarvestableObject {

    /* renamed from: a */
    protected static final InterfaceC29242e f111483a = C29243f.m117462a();

    /* renamed from: b */
    protected Context f111484b;

    /* renamed from: c */
    public AtomicBoolean f111485c = new AtomicBoolean(false);

    /* renamed from: d */
    protected String f111486d = "";

    /* renamed from: e */
    protected int f111487e;

    /* renamed from: f */
    protected HarvestConnection f111488f;

    /* renamed from: g */
    protected EnumC29425r f111489g;

    /* renamed from: a */
    private boolean m118788a(JsonObject jsonObject) {
        if (jsonObject == null) {
            return false;
        }
        if (this.f111488f == null) {
            this.f111488f = Harvest.getInstance().getHarvestConnection();
        }
        HarvestConnection harvestConnection = this.f111488f;
        if (harvestConnection == null) {
            f111483a.mo117454a("flushInternal harvest connection is null and stop!");
            return false;
        }
        AbstractC29433c abstractC29433cSendDataPb = harvestConnection.sendDataPb(jsonObject.toString(), this.f111487e, this.f111488f.getApplicationToken(), "token=");
        if (abstractC29433cSendDataPb == null) {
            return false;
        }
        int iM118489i = abstractC29433cSendDataPb.m118489i();
        InterfaceC29242e interfaceC29242e = f111483a;
        interfaceC29242e.mo117454a("send user base data response status code:" + iM118489i);
        if (iM118489i != 0) {
            interfaceC29242e.mo117454a("socket error code is 1000, send failed!");
            return false;
        }
        interfaceC29242e.mo117454a("send success NBSUserBase~~~");
        return true;
    }

    /* renamed from: b */
    public abstract void mo118784b();

    /* renamed from: c */
    public abstract boolean mo118785c();

    public abstract void reset();

    /* renamed from: f */
    public void m118790f() {
        C29245h.m117490q("harvestData  send onEvent data : .....1111");
        if (C29705p.m119822v().m119952l()) {
            if (!C29430b.m118455a().m118469i()) {
                C29245h.m117490q("harvestData  send onEvent data : return !!");
                return;
            }
            C29245h.m117490q("harvestData  send onEvent data : .....2222 !!");
            if (mo118785c()) {
                f111483a.mo117454a("the user action data is empty!");
            } else {
                m118791g();
            }
        }
    }

    /* renamed from: d */
    public void mo118786d() {
        if (!C29705p.m119822v().m119952l() || !C29430b.m118455a().m118469i() || Harvest.getInstance().getHarvester() == null) {
            return;
        }
        if (!Harvest.getInstance().getHarvester().isConnect()) {
            C29245h.m117490q("sdk 初始化还没有完成,暂时不上传userAction数据...");
            return;
        }
        C29245h.m117490q("harvestData  send onEvent data : .....");
        C29245h.m117485l("useraction  harvestData gather  begin !!");
        if (mo118785c()) {
            f111483a.mo117454a("the user action data is empty!");
        } else {
            m118791g();
        }
    }

    /* renamed from: g */
    public void m118791g() {
        if (HarvestConnection.isSoDisable()) {
            if (!m118789a(asJsonObject().toString())) {
                f111483a.mo117454a("flushInternal failed");
                return;
            } else {
                reset();
                return;
            }
        }
        if (!m118788a(asJsonObject())) {
            f111483a.mo117454a("flushInternal failed");
        } else {
            f111483a.mo117454a("flushInternal success and reset!");
            reset();
        }
    }

    /* renamed from: a */
    public void mo118783a(HarvestConnection harvestConnection) {
        f111483a.mo117454a("stop : //////// ");
        this.f111488f = harvestConnection;
        C29686a.m119724a().m119728a(new Runnable() { // from class: com.networkbench.agent.impl.m.d.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC29536d.this.m118790f();
                } catch (Throwable th2) {
                    C29245h.m117490q("HarvestTimer userActions stop has an error : " + th2.getMessage());
                }
            }
        });
    }

    /* renamed from: a */
    public boolean m118789a(String str) {
        C29515a c29515a;
        if (this.f111485c.get()) {
            return false;
        }
        try {
            this.f111485c.set(true);
        } catch (Throwable unused) {
        }
        if (str == null) {
            this.f111485c.set(false);
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        AbstractC29433c response = Harvest.getInstance().getHarvestConnection().getResponse(str, this.f111489g);
        C29245h.m117497x("harvestResponse :" + response.toString());
        if (!response.m118488h() && response.m118490j().f111207s != -1 && response.m118490j().f111207s != 460 && response.m118490j().f111207s != 462) {
            if (this.f111489g == EnumC29425r.USER_ACTION) {
                c29515a = new C29515a(C29705p.m119822v().m119833K(), ConfigurationName.USERACTION_DATA_STORE_PATH);
            } else {
                c29515a = new C29515a(C29705p.m119822v().m119833K(), ConfigurationName.PROFILE_DATA_STORE_PATH);
            }
            c29515a.m118665a(str, jCurrentTimeMillis);
        }
        this.f111485c.set(false);
        return true;
    }
}
