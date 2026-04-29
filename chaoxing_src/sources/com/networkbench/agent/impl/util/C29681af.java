package com.networkbench.agent.impl.util;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.data.C29289j;
import com.networkbench.agent.impl.harvest.ActionData;
import com.networkbench.agent.impl.harvest.HarvestConfiguration;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.util.af */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29681af {

    /* renamed from: a */
    private static InterfaceC29242e f112145a = C29243f.m117462a();

    /* renamed from: a */
    public static boolean m119575a(String str, int i11, List<C29289j.a> list) {
        if (list == null) {
            return false;
        }
        try {
            if (list.size() <= 0) {
                return false;
            }
            for (C29289j.a aVar : list) {
                String str2 = aVar.f110617c;
                int i12 = aVar.f110615a;
                String str3 = aVar.f110616b;
                if (i12 == 0) {
                    if (str.contains(str3)) {
                        if (str2.contains("" + i11)) {
                            return true;
                        }
                    } else {
                        continue;
                    }
                } else if (i12 == 1) {
                    try {
                        if (Pattern.compile(str3, 2).matcher(str).find()) {
                            if (str2.contains("" + i11)) {
                                return true;
                            }
                        } else {
                            continue;
                        }
                    } catch (Throwable th2) {
                        f112145a.mo117454a("URLFilterUtils errorFilter Pattern.compile has an error :" + th2.getMessage());
                    }
                } else {
                    continue;
                }
            }
            return false;
        } catch (Throwable th3) {
            f112145a.mo117454a("URLFilterUtils errorFilter has an error :" + th3.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m119576b(String str, int i11, List<C29289j.b> list) {
        try {
            f112145a.mo117454a("urlFilter:" + str + ", ulrFilterMode:" + i11);
            f112145a.mo117454a("urlMatchList:");
            if (list != null) {
                for (C29289j.b bVar : list) {
                    f112145a.mo117454a("match mode:" + bVar.f110618a);
                    f112145a.mo117454a("match rule:" + bVar.f110619b);
                }
            }
            if (i11 != 0) {
                if (list != null) {
                    for (C29289j.b bVar2 : list) {
                        int i12 = bVar2.f110618a;
                        String str2 = bVar2.f110619b;
                        if (i12 == 0) {
                            if (str.contains(str2)) {
                                return i11 == 1;
                            }
                        } else if (i12 == 1) {
                            try {
                                if (Pattern.compile(str2, 2).matcher(str).find()) {
                                    return i11 == 1;
                                }
                            } catch (Throwable th2) {
                                f112145a.mo117454a("URLFilterUtils urlFilter   Pattern.compile error : " + th2.getMessage());
                            }
                        } else {
                            continue;
                        }
                    }
                }
                return i11 != 1;
            }
        } catch (Throwable th3) {
            f112145a.mo117454a("URLFilterUtils urlFilter error : " + th3.getMessage());
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m119574a(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (str.length() > 1024) {
                    str = str.substring(0, 1024);
                }
                NBSAndroidAgentImpl impl = NBSAgent.getImpl();
                HarvestConfiguration harvestConfigurationM119275m = impl != null ? impl.m119275m() : null;
                if (harvestConfigurationM119275m != null) {
                    if (!m119576b(str, harvestConfigurationM119275m.getUrlFilterMode(), harvestConfigurationM119275m.getUrlRules())) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e11) {
            C29705p.f112214B.mo117461e("filterNameList e:" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: a */
    public static void m119573a(ActionData actionData) {
        if (actionData == null || m119572a(actionData.getUrl(), actionData.getStatusCode()) != 200) {
            return;
        }
        actionData.setStatusCode(200);
        actionData.setErrorCode(0);
    }

    /* renamed from: a */
    public static int m119572a(String str, int i11) {
        if (!TextUtils.isEmpty(str) && str.length() > 1024) {
            str = str.substring(0, 1024);
        }
        NBSAndroidAgentImpl impl = NBSAgent.getImpl();
        HarvestConfiguration harvestConfigurationM119275m = impl != null ? impl.m119275m() : null;
        if (harvestConfigurationM119275m == null || !m119575a(str, i11, harvestConfigurationM119275m.getIgnoreErrRules())) {
            return i11;
        }
        return 200;
    }
}
