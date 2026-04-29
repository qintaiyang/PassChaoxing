package com.baidu.mshield.utility;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.core.C4525b;
import com.baidu.mshield.p121ac.C4500F;
import com.baidu.mshield.p122b.p123a.AbstractC4504c;
import com.baidu.mshield.p122b.p123a.C4505d;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p126d.C4512b;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.sharedpreferences.C4535a;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4541d {
    /* renamed from: a */
    public static String m12267a(Context context, String str, boolean z9, boolean z10) throws Throwable {
        return m12266a(context, str, "", z9, z10, true, null);
    }

    /* renamed from: a */
    public static String m12264a(Context context, String str, String str2, boolean z9, boolean z10) throws Throwable {
        return m12266a(context, str, str2, z9, z10, false, "");
    }

    /* renamed from: b */
    public static byte[] m12271b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m12272c(bArr, bArr2);
    }

    /* renamed from: a */
    public static String m12265a(Context context, String str, String str2, boolean z9, boolean z10, String str3) throws Throwable {
        return m12266a(context, str, str2, z9, z10, false, str3);
    }

    /* renamed from: c */
    public static byte[] m12272c(byte[] bArr, byte[] bArr2) {
        byte[] bArrM12269a = m12269a(bArr2);
        byte[] bArr3 = new byte[bArr.length];
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            i9 = (i9 + 1) & 255;
            byte b2 = bArrM12269a[i9];
            i10 = ((b2 & 255) + i10) & 255;
            bArrM12269a[i9] = bArrM12269a[i10];
            bArrM12269a[i10] = b2;
            int i12 = ((bArrM12269a[i9] & 255) + (b2 & 255)) & 255;
            byte b10 = (byte) (bArrM12269a[i12] ^ bArr[i11]);
            bArr3[i11] = b10;
            bArr3[i11] = (byte) (b10 ^ 42);
        }
        return bArr3;
    }

    /* renamed from: a */
    public static String m12266a(Context context, String str, String str2, boolean z9, boolean z10, boolean z11, String str3) throws Throwable {
        byte[] bytes;
        String strM12018a;
        String str4 = "";
        if (!C4515a.m12040d(context)) {
            return "";
        }
        String[] strArrM12238i = C4538a.m12238i(context);
        String str5 = strArrM12238i[0];
        String str6 = strArrM12238i[1];
        String strValueOf = String.valueOf(new Date().getTime() / 1000);
        String strM12059a = C4522e.m12059a(str5 + strValueOf + str6);
        byte[] bArrM12078a = C4525b.m12078a();
        C4510a.m12010b("after get aesKey:" + new String(bArrM12078a));
        C4510a.m12010b("after get aesKey:base64:" + Base64.encode(bArrM12078a, 0));
        if (!TextUtils.isEmpty(str2)) {
            byte[] bArrM11985a = AbstractC4504c.m11985a(str2.getBytes());
            C4510a.m12010b("afterGzipPostBody,length=" + bArrM11985a.length);
            bytes = C4500F.getInstance().mo11970ae(bArrM11985a, bArrM12078a);
        } else {
            bytes = "".getBytes();
        }
        C4510a.m12010b("afterEncryptPostBody length=" + bytes.length + "," + new String(bytes));
        byte[] bytes2 = C4522e.m12059a(C4540c.m12255b(context)).getBytes();
        StringBuilder sb = new StringBuilder();
        sb.append("afterLoadRc4Key:");
        sb.append(new String(bytes2));
        C4510a.m12010b(sb.toString());
        byte[] bArrMo11976re = C4500F.getInstance().mo11976re(bArrM12078a, bytes2);
        C4510a.m12010b("after ar:sKey length=" + bArrMo11976re.length);
        String strEncodeToString = Base64.encodeToString(bArrMo11976re, 0);
        C4510a.m12010b("after Base64:sKey=" + strEncodeToString);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("/");
        sb2.append("250");
        sb2.append("/");
        sb2.append(str5);
        sb2.append("/");
        sb2.append(strValueOf);
        sb2.append("/");
        sb2.append(strM12059a);
        if (!TextUtils.isEmpty(strEncodeToString)) {
            sb2.append("?skey=");
            sb2.append(URLEncoder.encode(strEncodeToString, "utf-8"));
        }
        C4510a.m12010b(sb2.toString());
        try {
            if (z11) {
                strM12018a = new C4512b(context, null).m12016a(sb2.toString());
            } else {
                strM12018a = new C4512b(context, null).m12018a(sb2.toString(), bytes);
            }
            str4 = strM12018a;
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
        C4510a.m12010b("r:" + str4);
        if (z9 && TextUtils.isEmpty(str4)) {
            m12268a(context);
            throw new NetworkErrorException("response is empty");
        }
        if (!z10) {
            return str4;
        }
        JSONObject jSONObject = new JSONObject(str4);
        String strOptString = jSONObject.optString("skey");
        C4510a.m12010b("base sKey from server:" + strOptString);
        byte[] bArrDecode = Base64.decode(strOptString, 0);
        C4510a.m12010b("after Base64 decode:server aeskey size=" + bArrDecode.length);
        byte[] bArrMo11975rd = C4500F.getInstance().mo11975rd(bArrDecode, bytes2);
        C4510a.m12010b("after dr aes key:size=" + new String(bArrMo11975rd));
        String strOptString2 = jSONObject.optString("response");
        C4510a.m12010b("plugins:requestId:" + jSONObject.optString("request_id"));
        C4510a.m12010b("plugins:response Base64:" + strOptString2);
        byte[] bArrDecode2 = Base64.decode(strOptString2, 0);
        C4510a.m12010b("after Base64 decode:server aeskey size=" + bArrDecode2.length);
        byte[] bArrMo11969ad = C4500F.getInstance().mo11969ad(bArrDecode2, bArrMo11975rd);
        if (bArrDecode2.length > 0 && (bArrMo11969ad == null || bArrMo11969ad.length == 0)) {
            C4538a.m12236g(context);
            throw new NetworkErrorException("aes is fail");
        }
        String str7 = new String(bArrMo11969ad);
        C4510a.m12010b("sdk res:" + str7);
        return str7;
    }

    /* renamed from: a */
    public static void m12268a(Context context) {
        try {
            C4535a c4535aM12132a = C4535a.m12132a(context);
            if (System.currentTimeMillis() - c4535aM12132a.m12210y() > 86400000) {
                HashMap map = new HashMap();
                if (C4505d.m11990c(context)) {
                    map.put("0", Integer.valueOf(c4535aM12132a.m12133A() + 1));
                    map.put("1", Integer.valueOf(c4535aM12132a.m12211z()));
                } else {
                    map.put("0", Integer.valueOf(c4535aM12132a.m12133A()));
                    map.put("1", Integer.valueOf(c4535aM12132a.m12211z() + 1));
                }
                c4535aM12132a.m12165d(0);
                c4535aM12132a.m12169e(0);
                c4535aM12132a.m12183j();
                C4538a.m12226a(context, "1067112", map);
                return;
            }
            if (C4505d.m11990c(context)) {
                c4535aM12132a.m12160c(c4535aM12132a.m12133A() + 1);
            } else {
                c4535aM12132a.m12155b(c4535aM12132a.m12211z() + 1);
            }
        } catch (Throwable th) {
            C4538a.m12229a(th);
        }
    }

    /* renamed from: a */
    public static byte[] m12270a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m12272c(bArr, bArr2);
    }

    /* renamed from: a */
    public static byte[] m12269a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        for (int i9 = 0; i9 < 256; i9++) {
            bArr2[i9] = (byte) i9;
        }
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            int i12 = bArr[length] & 255;
            byte b2 = bArr2[i11];
            i10 = (i12 + (b2 & 255) + i10) & 255;
            bArr2[i11] = bArr2[i10];
            bArr2[i10] = b2;
            length = (length + 1) % bArr.length;
        }
        return bArr2;
    }
}
