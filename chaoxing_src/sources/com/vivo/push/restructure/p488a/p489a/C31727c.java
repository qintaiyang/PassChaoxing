package com.vivo.push.restructure.p488a.p489a;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.vivo.push.p485e.C31669b;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.restructure.p488a.InterfaceC31724a;
import com.vivo.push.sdk.C31764a;
import com.vivo.push.util.C31774a;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31777ab;
import com.vivo.push.util.C31782ag;
import com.vivo.push.util.C31802u;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.restructure.a.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31727c extends AbstractC31725a<InterfaceC31724a> {

    /* renamed from: b */
    private static final List<Integer> f121538b = Arrays.asList(3);

    @Override // com.vivo.push.restructure.p488a.p489a.AbstractC31725a
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ int mo127933a(InterfaceC31724a interfaceC31724a) {
        return a2(interfaceC31724a);
    }

    public C31727c(InterfaceC31724a interfaceC31724a, InterfaceC31733i interfaceC31733i) {
        super("CheckNode", interfaceC31724a, interfaceC31733i);
    }

    /* renamed from: b */
    private static boolean m127940b(Intent intent) {
        try {
            Context contextM127912b = C31723a.m127910a().m127912b();
            String strM128059b = C31782ag.m128059b(contextM127912b, "com.vivo.pushservice");
            C31802u.m128151d("CheckNode", " 配置的验签参数 = ".concat(String.valueOf(strM128059b)));
            if (!TextUtils.equals(strM128059b, "1")) {
                return true;
            }
            String stringExtra = intent.getStringExtra("security_avoid_pull_rsa");
            String stringExtra2 = intent.getStringExtra("security_avoid_rsa_public_key");
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                if (!TextUtils.equals(stringExtra, "com.vivo.pushservice") && !TextUtils.equals(stringExtra2, "com.vivo.pushservice")) {
                    if (C31669b.m127784a().m127785a(contextM127912b).mo127783a("com.vivo.pushservice".getBytes("UTF-8"), C31777ab.m128035a(stringExtra2), Base64.decode(stringExtra, 2))) {
                        C31802u.m128151d("CheckNode", " RSA验签通过  ");
                        return true;
                    }
                    C31802u.m128151d("CheckNode", " RSA验签 不通过  ");
                    return false;
                }
                C31802u.m128134a("CheckNode", " 验签参数传入错误 securityContent = " + stringExtra + " publickKey= " + stringExtra2);
                return true;
            }
            C31802u.m128134a("CheckNode", "!decrypt.equals, so securityContent == " + stringExtra + " or publickKey isempty ");
            return false;
        } catch (Exception e11) {
            C31802u.m128134a("CheckNode", "checkIntentIsSecurity Exception: " + e11.getMessage());
            return true;
        }
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    private static int a2(InterfaceC31724a interfaceC31724a) {
        try {
            if (!C31723a.m127910a().m127915e().mo127971l().isAgreePrivacyStatement()) {
                C31802u.m128151d("CheckNode", " checkNeedReportByPrivacyStatement is false  ");
                return 2809;
            }
            Intent intentMo127920b = interfaceC31724a.mo127920b();
            String strM128007b = C31764a.m128004a().m128007b();
            if (!TextUtils.isEmpty(strM128007b) && strM128007b.contains("CommandService") && (intentMo127920b == null || !m127939a(intentMo127920b) || !m127940b(intentMo127920b))) {
                C31802u.m128134a("CheckNode", " !checkIntentIsSecurity(intent)");
                return 2801;
            }
            Context contextM127912b = C31723a.m127910a().m127912b();
            String packageName = contextM127912b.getPackageName();
            String stringExtra = intentMo127920b.getStringExtra("command_type");
            if (!TextUtils.isEmpty(stringExtra) && stringExtra.equals("reflect_receiver")) {
                int intExtra = intentMo127920b.getIntExtra("command", -1);
                if (intExtra < 0) {
                    intExtra = intentMo127920b.getIntExtra("method", -1);
                }
                if (f121538b.contains(Integer.valueOf(intExtra)) && C31776aa.m128029c(contextM127912b, packageName) && !C31776aa.m128027b(contextM127912b)) {
                    C31802u.m128134a("CheckNode", "METHOD_ON_MESSAGE is not support");
                    return 2803;
                }
                String action = intentMo127920b.getAction();
                if (!TextUtils.isEmpty(C31723a.m127910a().m127915e().mo127954a(contextM127912b, action))) {
                    return 0;
                }
                C31802u.m128151d("CheckNode", " reflectReceiver error: receiver for: " + action + " not found, package: " + packageName);
                intentMo127920b.setPackage(packageName);
                contextM127912b.sendBroadcast(intentMo127920b);
                return 2802;
            }
            C31802u.m128134a("CheckNode", "commandTypeStr is not satisfy == ".concat(String.valueOf(stringExtra)));
            return 2801;
        } catch (Exception e11) {
            C31802u.m128136a("CheckNode", e11);
            return 0;
        }
    }

    /* renamed from: a */
    private static boolean m127939a(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("security_avoid_pull");
            if (TextUtils.isEmpty(stringExtra)) {
                C31802u.m128134a("CheckNode", "checkIntentIsSecurityTextUtils.isEmpty");
                return true;
            }
            try {
                String strM128019b = C31774a.m128015a(C31723a.m127910a().m127912b()).m128019b(stringExtra);
                if ("com.vivo.pushservice".equals(strM128019b)) {
                    return true;
                }
                C31802u.m128134a("CheckNode", "!decrypt.equals, so decrypt == ".concat(String.valueOf(strM128019b)));
                return false;
            } catch (Exception e11) {
                C31802u.m128134a("CheckNode", "checkIntentIsSecurity Exception: " + e11.getMessage());
                return false;
            }
        } catch (Exception unused) {
            C31802u.m128134a("CheckNode", "getStringExtra error");
            return true;
        }
    }
}
