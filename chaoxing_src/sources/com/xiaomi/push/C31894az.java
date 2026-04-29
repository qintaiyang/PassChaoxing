package com.xiaomi.push;

import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.io.UnsupportedEncodingException;
import java.security.InvalidParameterException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Map;
import java.util.TreeMap;
import kotlin.text.C36700v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.az */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31894az {
    /* renamed from: a */
    public static String m128727a(String str) {
        try {
            return String.valueOf(C31893ay.m128724a(MessageDigest.getInstance("SHA1").digest(str.getBytes("UTF-8"))));
        } catch (UnsupportedEncodingException e11) {
            AbstractC31818b.m128229a("CloudCoder.hash4SHA1 ", e11);
            throw new IllegalStateException("failed to SHA1");
        } catch (NoSuchAlgorithmException e12) {
            AbstractC31818b.m128229a("CloudCoder.hash4SHA1 ", e12);
            throw new IllegalStateException("failed to SHA1");
        } catch (Exception e13) {
            AbstractC31818b.m128229a("CloudCoder.hash4SHA1 ", e13);
            throw new IllegalStateException("failed to SHA1");
        }
    }

    /* renamed from: a */
    public static String m128728a(String str, String str2, Map<String, String> map, String str3) {
        if (!TextUtils.isEmpty(str3)) {
            ArrayList<String> arrayList = new ArrayList();
            if (str != null) {
                arrayList.add(str.toUpperCase());
            }
            if (str2 != null) {
                arrayList.add(Uri.parse(str2).getEncodedPath());
            }
            boolean z11 = true;
            if (map != null && !map.isEmpty()) {
                for (Map.Entry entry : new TreeMap(map).entrySet()) {
                    arrayList.add(String.format("%s=%s", entry.getKey(), entry.getValue()));
                }
            }
            arrayList.add(str3);
            StringBuilder sb2 = new StringBuilder();
            for (String str4 : arrayList) {
                if (!z11) {
                    sb2.append(C36700v0.f136560d);
                }
                sb2.append(str4);
                z11 = false;
            }
            return m128727a(sb2.toString());
        }
        throw new InvalidParameterException("security is not nullable");
    }
}
