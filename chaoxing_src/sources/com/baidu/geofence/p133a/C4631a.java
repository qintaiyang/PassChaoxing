package com.baidu.geofence.p133a;

import com.xiaomi.mipush.sdk.Constants;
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
public class C4631a {
    /* renamed from: a */
    private static String m12645a(String str) throws NoSuchAlgorithmException {
        String string = "";
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (int i11 = 0; i11 < bArrDigest.length; i11++) {
                int i12 = bArrDigest[i11];
                if (i12 < 0) {
                    i12 += 256;
                }
                if (i12 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i12));
            }
            string = stringBuffer.toString();
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e11) {
            e11.printStackTrace();
            return string;
        }
    }

    /* renamed from: a */
    public static String m12646a(HashMap<String, String> map, String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m12647b(map, str));
        return m12645a(stringBuffer.toString() + "99754106633f94d350db34d548d6091a");
    }

    /* renamed from: b */
    private static String m12647b(HashMap<String, String> map, String str) throws UnsupportedEncodingException {
        String strEncode;
        Iterator<String> it = map.keySet().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Collections.sort(arrayList);
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = 0;
        while (i11 < arrayList.size()) {
            String str2 = (String) arrayList.get(i11);
            stringBuffer.append(str2);
            stringBuffer.append("=");
            if (str == null) {
                try {
                    strEncode = URLEncoder.encode(map.get(str2), "UTF-8");
                } catch (UnsupportedEncodingException | NullPointerException e11) {
                    e11.printStackTrace();
                    strEncode = null;
                }
            } else {
                strEncode = URLEncoder.encode(map.get(str2), "UTF-8").replaceAll("\\+", "%20").replaceAll("\\%7E", Constants.WAVE_SEPARATOR);
            }
            stringBuffer.append(strEncode);
            i11++;
            if (i11 < arrayList.size() && str != null) {
                stringBuffer.append(str);
            }
        }
        return stringBuffer.toString();
    }
}
