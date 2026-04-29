package com.baidu.mshield.utility;

import android.accounts.NetworkErrorException;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.core.C5051b;
import com.baidu.mshield.p154ac.C5026F;
import com.baidu.mshield.p155b.p156a.AbstractC5030c;
import com.baidu.mshield.p155b.p156a.C5031d;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p159d.C5038b;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.rongkecloud.chat.p437db.table.ChatRequests;
import java.net.URLEncoder;
import java.util.Date;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.utility.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5067d {
    /* renamed from: a */
    public static String m15548a(Context context, String str, boolean z11, boolean z12) throws Throwable {
        return m15547a(context, str, "", z11, z12, true, null);
    }

    /* renamed from: a */
    public static String m15545a(Context context, String str, String str2, boolean z11, boolean z12) throws Throwable {
        return m15547a(context, str, str2, z11, z12, false, "");
    }

    /* renamed from: b */
    public static byte[] m15552b(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m15553c(bArr, bArr2);
    }

    /* renamed from: a */
    public static String m15546a(Context context, String str, String str2, boolean z11, boolean z12, String str3) throws Throwable {
        return m15547a(context, str, str2, z11, z12, false, str3);
    }

    /* renamed from: c */
    public static byte[] m15553c(byte[] bArr, byte[] bArr2) {
        byte[] bArrM15550a = m15550a(bArr2);
        byte[] bArr3 = new byte[bArr.length];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < bArr.length; i13++) {
            i11 = (i11 + 1) & 255;
            byte b11 = bArrM15550a[i11];
            i12 = ((b11 & 255) + i12) & 255;
            bArrM15550a[i11] = bArrM15550a[i12];
            bArrM15550a[i12] = b11;
            int i14 = ((bArrM15550a[i11] & 255) + (b11 & 255)) & 255;
            byte b12 = (byte) (bArrM15550a[i14] ^ bArr[i13]);
            bArr3[i13] = b12;
            bArr3[i13] = (byte) (b12 ^ 42);
        }
        return bArr3;
    }

    /* renamed from: a */
    public static String m15547a(Context context, String str, String str2, boolean z11, boolean z12, boolean z13, String str3) throws Throwable {
        byte[] bytes;
        String strM15299a;
        String str4 = "";
        if (!C5041a.m15321d(context)) {
            return "";
        }
        String[] strArrM15519i = C5064a.m15519i(context);
        String str5 = strArrM15519i[0];
        String str6 = strArrM15519i[1];
        String strValueOf = String.valueOf(new Date().getTime() / 1000);
        String strM15340a = C5048e.m15340a(str5 + strValueOf + str6);
        byte[] bArrM15359a = C5051b.m15359a();
        C5036a.m15291b("after get aesKey:" + new String(bArrM15359a));
        C5036a.m15291b("after get aesKey:base64:" + Base64.encode(bArrM15359a, 0));
        if (!TextUtils.isEmpty(str2)) {
            byte[] bArrM15266a = AbstractC5030c.m15266a(str2.getBytes());
            C5036a.m15291b("afterGzipPostBody,length=" + bArrM15266a.length);
            bytes = C5026F.getInstance().mo15251ae(bArrM15266a, bArrM15359a);
        } else {
            bytes = "".getBytes();
        }
        C5036a.m15291b("afterEncryptPostBody length=" + bytes.length + "," + new String(bytes));
        byte[] bytes2 = C5048e.m15340a(C5066c.m15536b(context)).getBytes();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("afterLoadRc4Key:");
        sb2.append(new String(bytes2));
        C5036a.m15291b(sb2.toString());
        byte[] bArrMo15257re = C5026F.getInstance().mo15257re(bArrM15359a, bytes2);
        C5036a.m15291b("after ar:sKey length=" + bArrMo15257re.length);
        String strEncodeToString = Base64.encodeToString(bArrMo15257re, 0);
        C5036a.m15291b("after Base64:sKey=" + strEncodeToString);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append("/");
        sb3.append("250");
        sb3.append("/");
        sb3.append(str5);
        sb3.append("/");
        sb3.append(strValueOf);
        sb3.append("/");
        sb3.append(strM15340a);
        if (!TextUtils.isEmpty(strEncodeToString)) {
            sb3.append("?skey=");
            sb3.append(URLEncoder.encode(strEncodeToString, "utf-8"));
        }
        C5036a.m15291b(sb3.toString());
        try {
            if (z13) {
                strM15299a = new C5038b(context, null).m15297a(sb3.toString());
            } else {
                strM15299a = new C5038b(context, null).m15299a(sb3.toString(), bytes);
            }
            str4 = strM15299a;
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
        C5036a.m15291b("r:" + str4);
        if (z11 && TextUtils.isEmpty(str4)) {
            m15549a(context);
            throw new NetworkErrorException("response is empty");
        }
        if (!z12) {
            return str4;
        }
        JSONObject jSONObject = new JSONObject(str4);
        String strOptString = jSONObject.optString("skey");
        C5036a.m15291b("base sKey from server:" + strOptString);
        byte[] bArrDecode = Base64.decode(strOptString, 0);
        C5036a.m15291b("after Base64 decode:server aeskey size=" + bArrDecode.length);
        byte[] bArrMo15256rd = C5026F.getInstance().mo15256rd(bArrDecode, bytes2);
        C5036a.m15291b("after dr aes key:size=" + new String(bArrMo15256rd));
        String strOptString2 = jSONObject.optString("response");
        C5036a.m15291b("plugins:requestId:" + jSONObject.optString(ChatRequests.REQUEST_ID));
        C5036a.m15291b("plugins:response Base64:" + strOptString2);
        byte[] bArrDecode2 = Base64.decode(strOptString2, 0);
        C5036a.m15291b("after Base64 decode:server aeskey size=" + bArrDecode2.length);
        byte[] bArrMo15250ad = C5026F.getInstance().mo15250ad(bArrDecode2, bArrMo15256rd);
        if (bArrDecode2.length > 0 && (bArrMo15250ad == null || bArrMo15250ad.length == 0)) {
            C5064a.m15517g(context);
            throw new NetworkErrorException("aes is fail");
        }
        String str7 = new String(bArrMo15250ad);
        C5036a.m15291b("sdk res:" + str7);
        return str7;
    }

    /* renamed from: a */
    public static void m15549a(Context context) {
        try {
            C5061a c5061aM15413a = C5061a.m15413a(context);
            if (System.currentTimeMillis() - c5061aM15413a.m15491y() > 86400000) {
                HashMap map = new HashMap();
                if (C5031d.m15271c(context)) {
                    map.put("0", Integer.valueOf(c5061aM15413a.m15414A() + 1));
                    map.put("1", Integer.valueOf(c5061aM15413a.m15492z()));
                } else {
                    map.put("0", Integer.valueOf(c5061aM15413a.m15414A()));
                    map.put("1", Integer.valueOf(c5061aM15413a.m15492z() + 1));
                }
                c5061aM15413a.m15446d(0);
                c5061aM15413a.m15450e(0);
                c5061aM15413a.m15464j();
                C5064a.m15507a(context, "1067112", map);
                return;
            }
            if (C5031d.m15271c(context)) {
                c5061aM15413a.m15441c(c5061aM15413a.m15414A() + 1);
            } else {
                c5061aM15413a.m15436b(c5061aM15413a.m15492z() + 1);
            }
        } catch (Throwable th2) {
            C5064a.m15510a(th2);
        }
    }

    /* renamed from: a */
    public static byte[] m15551a(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        return m15553c(bArr, bArr2);
    }

    /* renamed from: a */
    public static byte[] m15550a(byte[] bArr) {
        byte[] bArr2 = new byte[256];
        for (int i11 = 0; i11 < 256; i11++) {
            bArr2[i11] = (byte) i11;
        }
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int length = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < 256; i13++) {
            int i14 = bArr[length] & 255;
            byte b11 = bArr2[i13];
            i12 = (i14 + (b11 & 255) + i12) & 255;
            bArr2[i13] = bArr2[i12];
            bArr2[i12] = b11;
            length = (length + 1) % bArr.length;
        }
        return bArr2;
    }
}
