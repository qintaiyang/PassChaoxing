package com.chaoxing.aicore.platform.robot.repository;

import com.chaoxing.aicommon.utils.C5142m;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.repository.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5333b {
    /* renamed from: a */
    public static String m16376a(TreeMap<String, String> params, String robotAppKey) {
        StringBuilder sb = new StringBuilder();
        for (String str : params.keySet()) {
            sb.append(str);
            sb.append("=");
            String str2 = params.get(str);
            if (str2 != null) {
                sb.append(str2);
            }
        }
        sb.append(robotAppKey);
        return C5142m.m15644c(sb.toString());
    }
}
