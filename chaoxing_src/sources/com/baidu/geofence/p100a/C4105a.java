package com.baidu.geofence.p100a;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: com.baidu.geofence.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4105a {
    /* renamed from: a */
    private static String m9364a(String str) throws NoSuchAlgorithmException {
        String string = "";
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i9 = 0; i9 < bArrDigest.length; i9++) {
                int i10 = bArrDigest[i9];
                if (i10 < 0) {
                    i10 += 256;
                }
                if (i10 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i10));
            }
            string = stringBuffer.toString();
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            return string;
        }
    }

    /* renamed from: a */
    public static String m9365a(HashMap<String, String> map, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m9366b(map, str));
        return m9364a(stringBuffer.toString() + "99754106633f94d350db34d548d6091a");
    }

    /* renamed from: b */
    private static String m9366b(HashMap<String, String> map, String str) throws UnsupportedEncodingException {
        String strEncode;
        Iterator<String> it = map.keySet().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Collections.sort(arrayList);
        StringBuffer stringBuffer = new StringBuffer();
        int i9 = 0;
        while (i9 < arrayList.size()) {
            String str2 = (String) arrayList.get(i9);
            stringBuffer.append(str2);
            stringBuffer.append("=");
            if (str == null) {
                try {
                    strEncode = URLEncoder.encode(map.get(str2), "UTF-8");
                } catch (UnsupportedEncodingException | NullPointerException e10) {
                    e10.printStackTrace();
                    strEncode = null;
                }
            } else {
                strEncode = URLEncoder.encode(map.get(str2), "UTF-8").replaceAll("\\+", "%20").replaceAll("\\%7E", "~");
            }
            stringBuffer.append(strEncode);
            i9++;
            if (i9 < arrayList.size() && str != null) {
                stringBuffer.append(str);
            }
        }
        return stringBuffer.toString();
    }
}
