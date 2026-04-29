package com.tencent.cloud.stream.tts.core.utils;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.text.C36700v0;
import p563f2.C32947a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SignHelper {
    public static String createUrl(Map<String, Object> paramMap) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("?");
        for (Map.Entry<String, Object> entry : paramMap.entrySet()) {
            if (entry.getValue() != null && entry.getValue() != "") {
                sb2.append(entry.getKey());
                sb2.append(C32947a.f126952h);
                sb2.append(entry.getValue());
                sb2.append(C36700v0.f136560d);
            }
        }
        if (paramMap.size() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public static Map<String, Object> encode(Map<String, Object> src) throws UnsupportedEncodingException {
        if (src != null) {
            for (String str : src.keySet()) {
                if (src.get(str) instanceof String) {
                    src.put(str, URLEncoder.encode(String.valueOf(src.get(str)), "UTF-8"));
                }
            }
        }
        return src;
    }
}
