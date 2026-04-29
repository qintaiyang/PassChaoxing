package com.baidu.mshield.key;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p128f.C4519b;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.sharedpreferences.C4535a;
import com.baidu.mshield.utility.C4538a;
import com.baidu.mshield.utility.C4541d;
import java.security.PublicKey;
import org.json.JSONObject;
import p024c0.C2641g;
import xcrash.TombstoneParser;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.key.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4526a {
    /* renamed from: a */
    public static boolean m12079a(Context context) {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        Signature signature;
        try {
            JSONObject jSONObject = new JSONObject();
            String packageName = context.getPackageName();
            jSONObject.put("pkg", packageName);
            try {
                packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
            } catch (Throwable th) {
                C4538a.m12229a(th);
                packageInfo = null;
            }
            if (packageInfo != null) {
                PublicKey publicKeyM12050a = C4519b.m12050a(packageInfo.applicationInfo.sourceDir);
                if (publicKeyM12050a == null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
                    try {
                        publicKeyM12050a = C4519b.m12049a(signature);
                    } catch (Throwable th2) {
                        C4538a.m12229a(th2);
                    }
                }
                if (publicKeyM12050a != null) {
                    byte[] encoded = publicKeyM12050a.getEncoded();
                    if (encoded != null) {
                        C4538a.m12227a(context, encoded);
                        jSONObject.put(DispatchConstants.SIGN, C4522e.m12059a(Base64.encodeToString(encoded, 0).replace("\n", "").replace(C2641g.f2054d, "")));
                    }
                } else {
                    jSONObject.put(DispatchConstants.SIGN, "");
                }
                jSONObject.put("app", packageName);
            } else {
                jSONObject.put(DispatchConstants.SIGN, "");
                jSONObject.put("app", "");
            }
            String strM12264a = C4541d.m12264a(context, C4538a.m12235f(context) + "p/1/auh", jSONObject.toString(), false, true);
            C4510a.m12010b("auh res:" + strM12264a);
            JSONObject jSONObject2 = new JSONObject(strM12264a);
            if (jSONObject2.length() <= 0 || jSONObject2.optInt(TombstoneParser.f24050v) != 200) {
                return false;
            }
            String strOptString = jSONObject2.optString("ak");
            String strOptString2 = jSONObject2.optString("sk");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
                return false;
            }
            C4538a.m12228a(strOptString, strOptString2);
            C4535a.m12132a(context).m12167d(strOptString, strOptString2);
            return true;
        } catch (Throwable th3) {
            C4538a.m12229a(th3);
            return false;
        }
    }
}
