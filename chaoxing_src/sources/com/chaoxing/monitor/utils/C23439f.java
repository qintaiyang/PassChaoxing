package com.chaoxing.monitor.utils;

import ie.C33964j;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.monitor.utils.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23439f {

    /* renamed from: a */
    public static String f86715a = "123456";

    /* renamed from: b */
    public static String f86716b = "123456";

    /* renamed from: c */
    public static final String f86717c = "1.1.2";

    /* renamed from: a */
    public static String m94073a(String secretKey, Map<String, String> params) {
        String[] strArr = (String[]) params.keySet().toArray(new String[0]);
        Arrays.sort(strArr);
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            sb2.append(str);
            sb2.append(params.get(str));
        }
        sb2.append(secretKey);
        return C33964j.m137169c(sb2.toString()).toUpperCase();
    }
}
