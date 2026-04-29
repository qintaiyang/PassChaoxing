package com.baidu.mshield.key;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p161f.C5045b;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.sharedpreferences.C5061a;
import com.baidu.mshield.utility.C5064a;
import com.baidu.mshield.utility.C5067d;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.security.PublicKey;
import org.json.JSONObject;
import p054c0.C3046g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.key.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5052a {
    /* renamed from: a */
    public static boolean m15360a(Context context) {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        Signature signature;
        try {
            JSONObject jSONObject = new JSONObject();
            String packageName = context.getPackageName();
            jSONObject.put("pkg", packageName);
            try {
                packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
            } catch (Throwable th2) {
                C5064a.m15510a(th2);
                packageInfo = null;
            }
            if (packageInfo != null) {
                PublicKey publicKeyM15331a = C5045b.m15331a(packageInfo.applicationInfo.sourceDir);
                if (publicKeyM15331a == null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                    try {
                        publicKeyM15331a = C5045b.m15330a(signature);
                    } catch (Throwable th3) {
                        C5064a.m15510a(th3);
                    }
                }
                if (publicKeyM15331a != null) {
                    byte[] encoded = publicKeyM15331a.getEncoded();
                    if (encoded != null) {
                        C5064a.m15508a(context, encoded);
                        jSONObject.put("sign", C5048e.m15340a(Base64.encodeToString(encoded, 0).replace("\n", "").replace(C3046g.f3414d, "")));
                    }
                } else {
                    jSONObject.put("sign", "");
                }
                jSONObject.put("app", packageName);
            } else {
                jSONObject.put("sign", "");
                jSONObject.put("app", "");
            }
            String strM15545a = C5067d.m15545a(context, C5064a.m15516f(context) + "p/1/auh", jSONObject.toString(), false, true);
            C5036a.m15291b("auh res:" + strM15545a);
            JSONObject jSONObject2 = new JSONObject(strM15545a);
            if (jSONObject2.length() <= 0 || jSONObject2.optInt("code") != 200) {
                return false;
            }
            String strOptString = jSONObject2.optString(SocializeProtocolConstants.PROTOCOL_KEY_AK);
            String strOptString2 = jSONObject2.optString("sk");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return false;
            }
            C5064a.m15509a(strOptString, strOptString2);
            C5061a.m15413a(context).m15448d(strOptString, strOptString2);
            return true;
        } catch (Throwable th4) {
            C5064a.m15510a(th4);
            return false;
        }
    }
}
