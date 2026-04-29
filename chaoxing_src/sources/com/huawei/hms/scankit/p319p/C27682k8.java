package com.huawei.hms.scankit.p319p;

import android.text.TextUtils;
import com.huawei.hms.p317ml.scan.HmsScan;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.k8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27682k8 extends AbstractC27767t6 {

    /* renamed from: b */
    private static final Pattern f104393b = Pattern.compile("WIFI:[^:]", 2);

    /* renamed from: c */
    static final String[] f104394c = new String[0];

    /* renamed from: a */
    public static String[] m111609a(String str, String str2, char c11, boolean z11) {
        int length = str2.length();
        ArrayList arrayList = null;
        int i11 = 0;
        while (i11 < length) {
            int iIndexOf = str2.indexOf(str, i11);
            if (iIndexOf < 0) {
                break;
            }
            int length2 = iIndexOf + str.length();
            ArrayList arrayList2 = arrayList;
            boolean z12 = true;
            int length3 = length2;
            while (z12) {
                int iIndexOf2 = str2.indexOf(c11, length3);
                if (iIndexOf2 < 0) {
                    length3 = str2.length();
                } else if (m111608a(str2, iIndexOf2) % 2 != 0) {
                    length3 = iIndexOf2 + 1;
                } else {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(3);
                    }
                    String strM112121b = AbstractC27767t6.m112121b(str2.substring(length2, iIndexOf2));
                    if (z11) {
                        strM112121b = strM112121b.trim();
                    }
                    arrayList2.add(strM112121b);
                    length3 = iIndexOf2 + 1;
                }
                z12 = false;
            }
            i11 = length3;
            arrayList = arrayList2;
        }
        if (arrayList == null) {
            return null;
        }
        return (String[]) arrayList.toArray(f104394c);
    }

    /* renamed from: c */
    private static int m111611c(String str) {
        if (str == null) {
            return 0;
        }
        if (str.equalsIgnoreCase("WEP")) {
            return 2;
        }
        if ((str.equalsIgnoreCase("WPA") | str.equalsIgnoreCase("WPA2") | str.equalsIgnoreCase("WPA/WPA2")) || str.equalsIgnoreCase("WPA2/WPA")) {
            return 1;
        }
        return str.equalsIgnoreCase("SAE") ? 3 : 0;
    }

    @Override // com.huawei.hms.scankit.p319p.AbstractC27767t6
    /* renamed from: b */
    public HmsScan mo111139b(C27758s6 c27758s6) {
        String str;
        String strM112118a = AbstractC27767t6.m112118a(c27758s6);
        if (TextUtils.isEmpty(strM112118a)) {
            return null;
        }
        Matcher matcher = f104393b.matcher(strM112118a);
        if (matcher.find() && matcher.start() == 0) {
            String strSubstring = strM112118a.substring(5);
            if (!strSubstring.endsWith(";")) {
                strSubstring = strSubstring + ";";
            }
            String strM111610b = m111610b("S:", strSubstring, ';', false);
            if (strM111610b != null && !strM111610b.isEmpty()) {
                String strM111610b2 = m111610b("P:", strSubstring, ';', false);
                String strM111610b3 = m111610b("T:", strSubstring, ';', false);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strM111610b);
                if (strM111610b2 == null || strM111610b2.isEmpty()) {
                    str = "";
                } else {
                    str = " " + strM111610b2;
                }
                sb2.append(str);
                return new HmsScan(c27758s6.m112045k(), AbstractC27767t6.m112117a(c27758s6.m112036c()), sb2.toString(), HmsScan.WIFI_CONNECT_INFO_FORM, c27758s6.m112043i(), AbstractC27767t6.m112120a(c27758s6.m112044j()), null, new C27821z6(new HmsScan.WiFiConnectionInfo(strM111610b, strM111610b2, m111611c(strM111610b3))));
            }
        }
        return null;
    }

    /* renamed from: a */
    private static int m111608a(CharSequence charSequence, int i11) {
        int i12 = 0;
        for (int i13 = i11 - 1; i13 >= 0 && charSequence.charAt(i13) == '\\'; i13--) {
            i12++;
        }
        return i12;
    }

    /* renamed from: b */
    private String m111610b(String str, String str2, char c11, boolean z11) {
        String str3;
        String[] strArrM111609a = m111609a(str, str2, c11, z11);
        return (strArrM111609a == null || strArrM111609a.length == 0 || (str3 = strArrM111609a[0]) == null) ? "" : str3;
    }
}
