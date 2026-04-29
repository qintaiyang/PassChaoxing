package com.networkbench.agent.impl.harvest;

import androidx.annotation.VisibleForTesting;
import com.chaoxing.fanya.aphone.C6929b;
import com.networkbench.agent.impl.crash.p389a.C29215a;
import com.networkbench.agent.impl.crash.p389a.C29216b;
import com.networkbench.agent.impl.crash.p389a.C29217c;
import com.networkbench.agent.impl.data.type.C29294c;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p402g.C29381d;
import com.networkbench.agent.impl.p402g.InterfaceC29379b;
import com.networkbench.agent.impl.p414l.C29515a;
import com.networkbench.agent.impl.session.SpanFormat;
import com.networkbench.agent.impl.util.C29703n;
import com.networkbench.agent.impl.util.C29705p;
import com.networkbench.agent.impl.util.Logger;
import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonParser;
import com.tencent.cloud.stream.tts.core.p444ws.Constant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class HarvestDataProcessing {
    public static final int MAX_LENGTH = 102400;
    private static final String TAG = "NBSAgent.HarvestDataProcessing";

    public static String sendSaveCustomData(int i11, long j11) {
        long j12 = i11;
        if (j12 > j11) {
            return "";
        }
        try {
            if (C29217c.m117267c() <= 0 && C29217c.m117265b() <= 0) {
                return "";
            }
            Map<String, ?> mapMergeFetchAllByMap = mergeFetchAllByMap();
            C29217c.m117270f();
            C29217c.m117261a();
            JsonArray jsonArrayConvertMapToJsonArray = convertMapToJsonArray(mapMergeFetchAllByMap, j11 - j12);
            return jsonArrayConvertMapToJsonArray.size() > 0 ? new C29216b(jsonArrayConvertMapToJsonArray).formatInfo() : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static JsonArray convertMapToJsonArray(Map<String, ?> map, long j11) {
        JsonArray jsonArray = new JsonArray();
        ArrayList arrayList = new ArrayList();
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    jsonArray.add(new JsonParser().parse(String.valueOf(map.get(str))));
                    arrayList.add(str);
                    if (jsonArray.toString().length() > j11) {
                        break;
                    }
                }
                C29217c.m117263a(arrayList);
                return jsonArray;
            } catch (Throwable th2) {
                C29245h.m117497x("sendSaveCustomData  convertMapToJsonArray has error : " + th2.getMessage());
            }
        }
        return jsonArray;
    }

    @VisibleForTesting
    public static String formatPageData(String str) {
        String string;
        try {
            string = new JSONObject(str).getString("type");
        } catch (Throwable unused) {
        }
        if (string.equals("pageMetrics")) {
            return "page" + str + "\n";
        }
        if (string.equals("appStarts")) {
            return "appStart" + str + "\n";
        }
        if (string.equals("userActions")) {
            return "userAction" + str + "\n";
        }
        return "";
    }

    private static String formatValue(String str, String str2) {
        if (str2.equals(ConfigurationName.PLUGIN_DATA_STORE_PATH)) {
            return C6929b.f21816b + str + "\n";
        }
        if (str2.equals(ConfigurationName.ACTION_DATA_STORE_PATH)) {
            return Constant.NETWORK_KEY + str + "\n";
        }
        if (str2.equals(ConfigurationName.TRANSACTIONSPAN_DATA_PATH)) {
            return str;
        }
        if (str2.equals(ConfigurationName.PAGE_DATA_STORE_PATH)) {
            return formatPageData(str);
        }
        if (!str2.equals(ConfigurationName.APPHOTSTART_DATA_STORE_PATH)) {
            return "";
        }
        return "hotStart" + str + "\n";
    }

    public static String processingBatchData(HarvestData harvestData) {
        if (harvestData == null) {
            return "";
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            appendDataAndReset(sb2, C29294c.m117900a());
            appendDataAndReset(sb2, C29215a.m117250c());
            appendDataAndReset(sb2, HarvestData.getSpanDatas());
            appendDataAndReset(sb2, harvestData.getNbsEventActions());
            appendDataAndReset(sb2, HarvestData.getAppStartDatas());
            appendDataAndReset(sb2, HarvestData.successPageDatas);
            appendDataAndReset(sb2, HarvestData.getPluginData());
            sb2.append(C29381d.m118287a().m118288a(InterfaceC29379b.a.f110999a));
            sb2.append(HarvestData.getCustomEvents());
            HarvestData.customEvents.clear();
            if (sb2.length() <= 5) {
                sb2.append(harvestData.getNetworkPerfMetrics().formatInfoNoCheck());
                harvestData.getNetworkPerfMetrics().reset();
            } else {
                appendDataAndReset(sb2, harvestData.getNetworkPerfMetrics());
            }
            return sb2.toString();
        } catch (Throwable th2) {
            Logger.error(TAG, "processingBatchData error processing :", th2);
            return "";
        }
    }

    public static String processingOldBatchData(String str, int i11, boolean z11) {
        if (i11 >= 102400) {
            return "";
        }
        C29515a c29515a = new C29515a(C29705p.m119822v().m119833K(), str);
        Map<String, ?> mapM118663a = c29515a.m118663a();
        if (mapM118663a.size() <= 0) {
            return "";
        }
        ArrayList arrayList = new ArrayList(mapM118663a.entrySet());
        Collections.sort(arrayList, new Comparator<Map.Entry<String, ?>>() { // from class: com.networkbench.agent.impl.harvest.HarvestDataProcessing.1
            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(Map.Entry<String, ?> entry, Map.Entry<String, ?> entry2) {
                try {
                    return Integer.compare(((String) entry2.getValue()).length(), ((String) entry.getValue()).length());
                } catch (Throwable unused) {
                    return -1;
                }
            }
        });
        Iterator it = arrayList.iterator();
        C29245h.m117497x("processingOldBatchData  : " + mapM118663a.size());
        StringBuilder sb2 = new StringBuilder();
        while (it.hasNext() && i11 < 102400) {
            Map.Entry entry = (Map.Entry) it.next();
            String strM119810c = C29703n.m119810c((String) entry.getValue());
            if (z11) {
                strM119810c = formatValue(strM119810c, str);
            }
            sb2.append(strM119810c);
            c29515a.m118664a(C29703n.m119810c((String) entry.getKey()));
            i11 += strM119810c.length();
        }
        return sb2.toString();
    }

    private static void appendDataAndReset(StringBuilder sb2, SpanFormat spanFormat) {
        String info = spanFormat.formatInfo();
        if (info == null) {
            info = "";
        }
        sb2.append(info);
        spanFormat.reset();
    }

    private static Map<String, ?> mergeFetchAllByMap() {
        Map<String, ?> mapM117268d = C29217c.m117268d();
        Map<String, ?> mapM117269e = C29217c.m117269e();
        HashMap map = new HashMap();
        if (mapM117268d != null) {
            map.putAll(mapM117268d);
        }
        if (mapM117269e != null) {
            map.putAll(mapM117269e);
        }
        return map;
    }
}
