package com.alibaba.sdk.android.httpdns.utils;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.util.Pair;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.sdk.android.httpdns.Region;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p107p.C4396a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CommonUtil {
    public static final String SEP = ",&#";

    /* renamed from: a */
    private static final HashMap<String, Boolean> f9426a = new HashMap<>();

    /* renamed from: a */
    private static final Pattern f9427a = Pattern.compile("^(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)\\.(1\\d{2}|2[0-4]\\d|25[0-5]|[1-9]\\d|\\d)$");

    /* renamed from: b */
    private static final HashMap<String, Boolean> f9428b = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.utils.CommonUtil$a */
    public class C4402a implements Comparator<Pair<String, Integer>> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Pair<String, Integer> pair, Pair<String, Integer> pair2) {
            return ((Integer) pair.second).intValue() - ((Integer) pair2.second).intValue();
        }
    }

    /* renamed from: a */
    private static int m11728a(Context context, String str) {
        return context.getResources().getIdentifier(str, TypedValues.Custom.S_STRING, context.getPackageName());
    }

    public static int[] parseIntArray(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("")) {
            return new int[0];
        }
        String[] strArrSplit = str.split(SEP);
        int[] iArr = new int[strArrSplit.length];
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            try {
                iArr[i11] = Integer.parseInt(strArrSplit[i11]);
            } catch (Throwable unused) {
                return null;
            }
        }
        return iArr;
    }

    public static String toString(Object obj) {
        return obj == null ? "null" : obj.toString();
    }

    /* renamed from: a */
    private static boolean m11729a(String str) {
        if (str != null) {
            try {
                char[] charArray = str.toCharArray();
                if (charArray.length > 0 && charArray.length <= 255) {
                    for (char c11 : charArray) {
                        if ((c11 < 'A' || c11 > 'Z') && ((c11 < 'a' || c11 > 'z') && !((c11 >= '0' && c11 <= '9') || c11 == '.' || c11 == '-'))) {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    public static void cleanCache() {
        f9426a.clear();
        f9428b.clear();
    }

    public static boolean equals(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String fixRegion(String str) {
        if (str == null) {
            return "";
        }
        for (Region region : Region.values()) {
            if (TextUtils.equals(str, region.getRegion())) {
                return str;
            }
        }
        return "";
    }

    public static String getAccountId(Context context) {
        return getStringStr(context, "ams_accountId");
    }

    public static String getMD5String(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        messageDigest.update(str.getBytes());
        byte[] bArrDigest = messageDigest.digest();
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArrDigest) {
            String hexString = Integer.toHexString(b11 & 255);
            while (hexString.length() < 2) {
                hexString = "0" + hexString;
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static int getPort(int i11, String str) {
        return i11 > 0 ? i11 : str.equals("http://") ? 80 : 443;
    }

    public static String getSecretKey(Context context) {
        return getStringStr(context, "ams_httpdns_secretKey");
    }

    public static boolean isAHost(String str) {
        HashMap<String, Boolean> map = f9426a;
        Boolean bool = map.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean zM11729a = m11729a(str);
        map.put(str, Boolean.valueOf(zM11729a));
        return zM11729a;
    }

    public static boolean isAnIP(String str) {
        HashMap<String, Boolean> map = f9428b;
        Boolean bool = map.get(str);
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z11 = str != null && str.length() >= 7 && str.length() <= 15 && f9427a.matcher(str).matches();
        map.put(str, Boolean.valueOf(z11));
        return z11;
    }

    public static String[] parseStringArray(String str) {
        if (str == null) {
            return null;
        }
        return str.equals("") ? new String[0] : str.split(SEP);
    }

    public static boolean regionEquals(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        return equals(str, str2);
    }

    public static String[] sortIpsWithSpeeds(String[] strArr, int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            arrayList.add(new Pair(strArr[i11], Integer.valueOf(iArr[i11])));
        }
        Collections.sort(arrayList, new C4402a());
        String[] strArr2 = new String[arrayList.size()];
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            strArr2[i12] = (String) ((Pair) arrayList.get(i12)).first;
        }
        return strArr2;
    }

    public static Map<String, String> toMap(String str) {
        if (str == null || str.isEmpty()) {
            return C4396a.f9420a;
        }
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(Html.fromHtml(Html.fromHtml(str).toString()).toString());
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str2 = (String) itKeys.next();
                map.put(str2, jSONObject.get(str2) == null ? null : jSONObject.get(str2).toString());
            }
        } catch (Exception e11) {
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11668b("parse extras fail", e11);
            }
        }
        return map;
    }

    public static String toString(Map<String, String> map) {
        if (map == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
            sb2.append(",");
        }
        if (sb2.charAt(sb2.length() - 1) == ',') {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        sb2.append("]");
        return sb2.toString();
    }

    public static String translateIntArray(int[] iArr) {
        if (iArr == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < iArr.length; i11++) {
            if (i11 != 0) {
                sb2.append(SEP);
            }
            sb2.append(iArr[i11]);
        }
        return sb2.toString();
    }

    public static String translateStringArray(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < strArr.length; i11++) {
            if (i11 != 0) {
                sb2.append(SEP);
            }
            sb2.append(strArr[i11]);
        }
        return sb2.toString();
    }

    public static String getStringStr(Context context, String str) {
        try {
            return context.getResources().getString(m11728a(context, str));
        } catch (Exception unused) {
            HttpDnsLog.m11670d("AMSConfigUtils " + str + " is NULL");
            return null;
        }
    }

    public static boolean isSameServer(String[] strArr, int[] iArr, String[] strArr2, int[] iArr2) {
        if (Arrays.equals(strArr, strArr2) && Arrays.equals(iArr, iArr2)) {
            return true;
        }
        return false;
    }

    public static int[] parsePorts(String str) {
        int[] intArray = parseIntArray(str);
        if (intArray != null && intArray.length != 0) {
            return intArray;
        }
        return C4396a.f9421a;
    }
}
