package com.networkbench.agent.impl.harvest;

import com.networkbench.agent.impl.harvest.p406a.C29420m;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.harvest.p409c.C29432b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p412j.C29469c;
import com.networkbench.agent.impl.p412j.C29471e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.com.google.gson.JsonObject;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HarvestSoc implements HarvestDataSend {
    private final InterfaceC29242e log = C29243f.m117462a();

    public static AbstractC29433c sendDataInfo(String str, int i11, String str2, String str3) {
        C29432b c29432b = new C29432b();
        if (str != null) {
            try {
                byte[] bArrSendData = sendData(str.getBytes("UTF-8"), i11, str2, str3);
                if (bArrSendData != null) {
                    int iM118644c = C29471e.m118644c(bArrSendData);
                    c29432b.m118472a(iM118644c);
                    if (iM118644c == 0) {
                        c29432b.m118480c("success");
                        return c29432b;
                    }
                    c29432b.m118477b(iM118644c);
                    c29432b.m118480c("error");
                }
            } catch (Exception e11) {
                C29245h.m117481h("sendDataInfo error" + e11.getMessage());
                return c29432b;
            }
        }
        return c29432b;
    }

    @Override // com.networkbench.agent.impl.harvest.HarvestDataSend
    public AbstractC29433c sendConnect(ConnectInformation connectInformation) {
        try {
            C29432b c29432b = new C29432b();
            if (connectInformation == null) {
                throw new IllegalArgumentException();
            }
            JsonObject jsonObjectAsSocketJsonObject = connectInformation.asSocketJsonObject();
            this.log.mo117454a("init mobile agent  :" + jsonObjectAsSocketJsonObject.toString());
            byte[] bArrSendData = sendData(jsonObjectAsSocketJsonObject.toString().getBytes("UTF-8"), 2, C29682ag.m119665i(), "sign=");
            if (bArrSendData != null) {
                int iM118644c = C29471e.m118644c(bArrSendData);
                this.log.mo117454a("init mobile agent response code :" + iM118644c);
                c29432b.m118472a(iM118644c);
                if (iM118644c == 0) {
                    c29432b.m118480c("success");
                    JSONObject jSONObjectM118649d = C29471e.m118649d(bArrSendData);
                    if (jSONObjectM118649d != null) {
                        HarvestConfiguration harvestConfiguration = new HarvestConfiguration();
                        harvestConfiguration.reconfigurePb(jSONObjectM118649d);
                        c29432b.m118475a(harvestConfiguration);
                        return c29432b;
                    }
                } else {
                    c29432b.m118477b(iM118644c);
                    c29432b.m118480c("error");
                }
            }
            return c29432b;
        } catch (Throwable th2) {
            C29245h.m117484k("HarvestSoc sendConnect has  an error  : " + th2);
            return null;
        }
    }

    public void setSocketInfo(AbstractC29433c abstractC29433c) {
        if (abstractC29433c != null) {
            C29471e.m118635a(abstractC29433c.m118496p());
            C29469c.m118627a(C29420m.m118433a().f111130b);
            C29469c.m118629b(C29420m.m118433a().f111129a);
        }
    }

    public static byte[] sendData(byte[] bArr, int i11, String str, String str2) {
        return C29471e.m118639a(bArr, i11, str, str2);
    }
}
