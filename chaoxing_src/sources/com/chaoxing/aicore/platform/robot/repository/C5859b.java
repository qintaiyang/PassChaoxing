package com.chaoxing.aicore.platform.robot.repository;

import com.chaoxing.aicommon.utils.C5668m;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.robot.repository.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5859b {
    /* renamed from: a */
    public static String m19636a(TreeMap<String, String> params, String robotAppKey) {
        StringBuilder sb2 = new StringBuilder();
        for (String str : params.keySet()) {
            sb2.append(str);
            sb2.append("=");
            String str2 = params.get(str);
            if (str2 != null) {
                sb2.append(str2);
            }
        }
        sb2.append(robotAppKey);
        return C5668m.m18904c(sb2.toString());
    }
}
