package com.fanzhou.util;

import anet.channel.util.HttpConstant;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26114t {
    /* renamed from: b */
    public static HashMap m106799b(String params, String splite, String key_value) {
        String[] strArrSplit;
        if (C26115u.m106830m(new String[0]) || C26115u.m106829l(splite) || (strArrSplit = params.split(splite)) == null || strArrSplit.length <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (String str : strArrSplit) {
            if (str.contains(key_value)) {
                String[] strArrSplit2 = str.split(key_value);
                if (strArrSplit2.length < 2) {
                    map.put(strArrSplit2[0], "null");
                } else {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                }
            }
        }
        return map;
    }

    /* renamed from: a */
    public static StringBuilder m106798a(String scheme, String path) {
        if (!C26115u.m106829l(scheme) && !C26115u.m106829l(path)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(scheme);
            sb2.append(HttpConstant.SCHEME_SPLIT);
            sb2.append(path);
            return sb2;
        }
        return null;
    }

    /* renamed from: c */
    public static String m106800c(String str) {
        if (!C26115u.m106829l(str)) {
            Matcher matcher = Pattern.compile("\\[([\\s\\S]*)\\]").matcher(str);
            if (matcher.find()) {
                System.out.println("m.group():" + matcher.group());
                System.out.println("m.group(1):" + matcher.group(1));
                return matcher.group(1);
            }
            return null;
        }
        return null;
    }
}
