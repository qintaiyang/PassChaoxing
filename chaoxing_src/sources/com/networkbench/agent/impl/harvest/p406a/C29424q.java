package com.networkbench.agent.impl.harvest.p406a;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.p409c.AbstractC29433c;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import java.net.HttpURLConnection;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.harvest.a.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29424q extends AbstractC29415h {
    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public String mo118345a() {
        return "https://" + C29705p.m119822v().f112306f + "/info/android.json";
    }

    /* renamed from: c */
    private void m118447c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if ("SUCCESS".equalsIgnoreCase(jSONObject.getString("status"))) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                if ("android".equalsIgnoreCase(jSONObject2.getString("os"))) {
                    String string = jSONObject2.getString("version");
                    if (TextUtils.isEmpty(string) || !C29682ag.m119608a(string, NBSAgent.getVersion())) {
                        return;
                    }
                    this.f111122d.mo117457b("本信息仅在调试模式下显示：\r\n最新SDK版本为" + string + ",请更新。\r\n新版本详情:\r\n" + jSONObject2.getString("releaseNote"));
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: a */
    public AbstractC29433c mo118344a(String str, AbstractC29433c abstractC29433c) {
        abstractC29433c.m118479b(str);
        m118447c(str);
        return super.mo118344a(str, abstractC29433c);
    }

    public C29424q(String str, boolean z11) {
        super(str, z11);
        m118425b("UpdateHintUrl");
    }

    @Override // com.networkbench.agent.impl.harvest.p406a.AbstractC29415h
    /* renamed from: b */
    public void mo118347b(HttpURLConnection httpURLConnection) {
    }
}
