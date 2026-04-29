package com.meizu.p340e0;

import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.e0.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28921a {

    /* renamed from: a */
    private static Map<String, String> f108822a = m115614a();

    /* renamed from: b */
    private static final List<String> f108823b = new ArrayList(f108822a.keySet());

    /* renamed from: a */
    public static String m115613a(String str) {
        String strSubstring;
        if (!TextUtils.isEmpty(str)) {
            try {
                if (str.length() > 3) {
                    String strSubstring2 = str.substring(0, 3);
                    if (f108822a.containsKey(strSubstring2)) {
                        String str2 = f108822a.get(strSubstring2);
                        strSubstring = str.substring(3);
                        try {
                            char[] cArr = new char[strSubstring.length() / 2];
                            int i11 = 0;
                            int i12 = 0;
                            while (i11 < strSubstring.length() / 2) {
                                if (i12 == str2.length()) {
                                    i12 = 0;
                                }
                                int i13 = i11 * 2;
                                cArr[i11] = (char) (((char) Integer.valueOf(strSubstring.substring(i13, i13 + 2), 16).intValue()) ^ str2.charAt(i12));
                                i11++;
                                i12++;
                            }
                            return new String(String.valueOf(cArr).getBytes("iso-8859-1"), "UTF-8");
                        } catch (Exception unused) {
                            DebugLogger.m115483e("PushIdEncryptUtils", "invalid pushId encryption " + strSubstring);
                            return str;
                        }
                    }
                }
            } catch (Exception unused2) {
                strSubstring = str;
            }
        }
        return str;
    }

    /* renamed from: a */
    private static Map<String, String> m115614a() {
        if (m115615a(f108822a)) {
            synchronized (C28921a.class) {
                try {
                    if (m115615a(f108822a)) {
                        TreeMap treeMap = new TreeMap();
                        f108822a = treeMap;
                        treeMap.put("UCI", "v9tC0Myz1MGwXRFy");
                        f108822a.put("G3G", "XAsFqhhaf4gKpmAi");
                        f108822a.put("V5R", "cOqH18NXwBtZVkvz");
                        f108822a.put("0XC", "IgSEKZ3Ea6Pm4woS");
                        f108822a.put("Z9K", "pH6J9DMPNgqQp8m8");
                        f108822a.put("EIM", "K11Rs9HAKRXeNwq8");
                        f108822a.put("SO7", "T8LquL1DvwVcogiU");
                        f108822a.put("DDI", "d02F6ttOtV05MYCQ");
                        f108822a.put("ULY", "ToZZIhAywnUfHShN");
                        f108822a.put("0EV", "r5D5RRwQhfV0AYLb");
                        f108822a.put("N6A", "QAtSBFcXnQoUgHO2");
                        f108822a.put("S5Q", "sDWLrZINnum227am");
                        f108822a.put("RA5", "4Uq3Ruxo1FTBdHQE");
                        f108822a.put("J04", "N5hViUTdLCpN59H0");
                        f108822a.put("B68", "EY3sH1KKtalg5ZaT");
                        f108822a.put("9IW", "q1u0MiuFyim4pCYY");
                        f108822a.put("UU3", "syLnkkd8AqNykVV7");
                        f108822a.put("Z49", "V00FiWu124yE91sH");
                        f108822a.put("BNA", "rPP7AK1VWpKEry3p");
                        f108822a.put("WXG", "om8w5ahkJJgpAH9v");
                    }
                } finally {
                }
            }
        }
        return f108822a;
    }

    /* renamed from: a */
    public static <K, V> boolean m115615a(Map<K, V> map) {
        return map == null || map.isEmpty();
    }
}
