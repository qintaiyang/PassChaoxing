package com.chaoxing.mobile.office.utils;

import androidx.annotation.RequiresApi;
import com.chaoxing.mobile.util.C22766f;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import p584ft.C33154n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.utils.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20151z0 {
    /* renamed from: a */
    public static /* synthetic */ String m79530a(Map.Entry entry) {
        return ((String) entry.getKey()) + "=" + entry.getValue();
    }

    @RequiresApi(api = 24)
    /* renamed from: b */
    public static String m79531b(HashMap<String, Object> paramMap) {
        List list = (List) paramMap.entrySet().stream().sorted(Map.Entry.comparingByKey()).map(new Function() { // from class: com.chaoxing.mobile.office.utils.y0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return C20151z0.m79530a((Map.Entry) obj);
            }
        }).collect(Collectors.toList());
        list.add("Ou3xsbXu8_yir2ekEP");
        return m79532c(list);
    }

    /* renamed from: c */
    public static String m79532c(List<String> values) {
        if (C22766f.m91330a(values)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : values) {
            sb2.append("[");
            sb2.append(str);
            sb2.append("]");
        }
        try {
            return C33154n.m134641f(sb2.toString());
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static String m79533d(String formatLeft, String formatRight, List<String> values) {
        if (C22766f.m91330a(values)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : values) {
            sb2.append(formatLeft);
            sb2.append(str);
            sb2.append(formatRight);
        }
        try {
            return C33154n.m134641f(sb2.toString());
        } catch (Exception unused) {
            return null;
        }
    }
}
