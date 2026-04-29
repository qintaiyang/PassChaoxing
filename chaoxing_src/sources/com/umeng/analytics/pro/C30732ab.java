package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.ccg.ActionInfo;
import com.umeng.ccg.C30869a;
import com.umeng.ccg.CcgAgent;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.ArrayList;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30732ab implements InterfaceC30740aj {

    /* renamed from: a */
    private String f117717a;

    /* renamed from: b */
    private ArrayList<InterfaceC30733ac> f117718b;

    /* renamed from: c */
    private String f117719c;

    /* renamed from: d */
    private String f117720d;

    /* renamed from: e */
    private String f117721e;

    /* renamed from: f */
    private String f117722f;

    /* renamed from: a */
    public String mo125109a() {
        return this.f117717a;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30740aj
    /* renamed from: b */
    public void mo125114b(String str, JSONObject jSONObject) {
    }

    /* renamed from: c */
    public String mo125115c() {
        return this.f117720d;
    }

    /* renamed from: c */
    private String m125108c(String str) {
        String[] strArrSplit = str.split(",");
        String str2 = "";
        if (strArrSplit.length > 0) {
            ArrayList<String> forbidSdkArray = CcgAgent.getForbidSdkArray(this.f117717a);
            if (forbidSdkArray == null || forbidSdkArray.size() <= 0) {
                for (String str3 : strArrSplit) {
                    ActionInfo actionInfo = CcgAgent.getActionInfo(str3);
                    if (actionInfo != null) {
                        String[] supportAction = actionInfo.getSupportAction(UMGlobalContext.getAppContext());
                        if (supportAction.length > 0) {
                            int i11 = 0;
                            while (true) {
                                if (i11 >= supportAction.length) {
                                    break;
                                }
                                if (this.f117717a.equals(supportAction[i11])) {
                                    str2 = str3;
                                    break;
                                }
                                i11++;
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                return str2;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            } else {
                this.f117722f = forbidSdkArray.toString();
                for (String str4 : strArrSplit) {
                    if (CcgAgent.getActionInfo(str4) != null && !forbidSdkArray.contains(str4)) {
                        return str4;
                    }
                }
            }
        }
        return str2;
    }

    /* renamed from: a */
    public void mo125111a(String str) {
        this.f117719c = str;
    }

    /* renamed from: b */
    public String mo125112b() {
        return this.f117719c;
    }

    public C30732ab(String str, ArrayList<InterfaceC30733ac> arrayList) {
        this.f117717a = null;
        new ArrayList();
        this.f117719c = "";
        this.f117720d = "";
        this.f117721e = "";
        this.f117722f = "";
        this.f117717a = str;
        this.f117718b = arrayList;
    }

    @Override // com.umeng.analytics.pro.InterfaceC30740aj
    /* renamed from: a */
    public JSONObject mo125110a(String str, JSONObject jSONObject) {
        try {
            int size = this.f117718b.size();
            if (size == 0) {
                return null;
            }
            for (int i11 = 0; i11 < size; i11++) {
                if (this.f117718b.get(i11).mo125117b()) {
                    return null;
                }
            }
            if (CcgAgent.hasRegistedActionInfo() && !TextUtils.isEmpty(this.f117720d)) {
                String strM125108c = m125108c(this.f117720d);
                this.f117721e = strM125108c;
                if (TextUtils.isEmpty(strM125108c)) {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "采集项：" + this.f117717a + "; 未选中可用Module ; sdk: " + this.f117720d);
                } else {
                    UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "采集项：" + this.f117717a + "; 选中Module: " + this.f117721e + "; sdk: " + this.f117720d);
                }
            }
            InterfaceC30733ac interfaceC30733ac = this.f117718b.get(size - 1);
            if (interfaceC30733ac == null || !(interfaceC30733ac instanceof C30736af)) {
                return null;
            }
            long jMo125118c = interfaceC30733ac.mo125118c();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("actionName", this.f117717a);
                jSONObject2.put(C30869a.f118770u, this.f117720d);
                jSONObject2.put(C30869a.f118767r, this.f117719c);
                jSONObject2.put("delay", jMo125118c);
                jSONObject2.put(C30869a.f118768s, this.f117721e);
                jSONObject2.put(C30869a.f118769t, this.f117722f);
                return jSONObject2;
            } catch (Throwable unused) {
                return jSONObject2;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: b */
    public void mo125113b(String str) {
        this.f117720d = str;
    }
}
