package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.C31882an;
import com.xiaomi.push.C31887as;
import com.xiaomi.push.C31889au;
import com.xiaomi.push.C31897bb;
import com.xiaomi.push.C32084i;
import com.xiaomi.push.C32097j;
import com.xiaomi.push.C32098k;
import com.xiaomi.push.C32218x;
import com.xiaomi.push.EnumC32101n;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import org.json.JSONException;
import org.json.JSONObject;
import p731l2.C37307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32203q {

    /* renamed from: a */
    private static C32202p f124183a;

    /* renamed from: a */
    private static a f124184a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.service.q$a */
    public interface a {
        /* renamed from: a */
        void mo130696a();
    }

    /* renamed from: a */
    public static synchronized C32202p m131097a(Context context) {
        try {
            C32202p c32202p = f124183a;
            if (c32202p != null) {
                return c32202p;
            }
            SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_account", 0);
            String string = sharedPreferences.getString("uuid", null);
            String string2 = sharedPreferences.getString("token", null);
            String string3 = sharedPreferences.getString("security", null);
            String string4 = sharedPreferences.getString("app_id", null);
            String string5 = sharedPreferences.getString("app_token", null);
            String string6 = sharedPreferences.getString("package_name", null);
            String string7 = sharedPreferences.getString("device_id", null);
            int i11 = sharedPreferences.getInt("env_type", 1);
            if (!TextUtils.isEmpty(string7) && C32084i.m130521a(string7)) {
                string7 = C32084i.m130534g(context);
                sharedPreferences.edit().putString("device_id", string7).commit();
            }
            if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
                return null;
            }
            String strM130534g = C32084i.m130534g(context);
            if (!"com.xiaomi.xmsf".equals(context.getPackageName()) && !TextUtils.isEmpty(strM130534g) && !TextUtils.isEmpty(string7) && !string7.equals(strM130534g)) {
                AbstractC31818b.m128227a("read_phone_state permission changes.");
            }
            C32202p c32202p2 = new C32202p(string, string2, string3, string4, string5, string6, i11);
            f124183a = c32202p2;
            return c32202p2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized C32202p m131098a(Context context, String str, String str2, String str3) {
        String strSubstring;
        PackageInfo packageInfo;
        boolean z11;
        C31887as c31887asM128663a;
        try {
            TreeMap treeMap = new TreeMap();
            treeMap.put("devid", C32084i.m130516a(context, false));
            C32202p c32202p = f124183a;
            if (c32202p == null || TextUtils.isEmpty(c32202p.f124177a)) {
                strSubstring = null;
            } else {
                treeMap.put("uuid", f124183a.f124177a);
                int iLastIndexOf = f124183a.f124177a.lastIndexOf("/");
                if (iLastIndexOf != -1) {
                    strSubstring = f124183a.f124177a.substring(iLastIndexOf + 1);
                }
            }
            C31882an.m128636a(context).m128639a(treeMap);
            String str4 = m131106a(context) ? "1000271" : str2;
            String str5 = m131106a(context) ? "420100086271" : str3;
            String str6 = m131106a(context) ? "com.xiaomi.xmsf" : str;
            treeMap.put("appid", str4);
            treeMap.put("apptoken", str5);
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str6, 16384);
            } catch (Exception e11) {
                AbstractC31818b.m128231a(e11);
                packageInfo = null;
            }
            treeMap.put("appversion", packageInfo != null ? String.valueOf(packageInfo.versionCode) : "0");
            treeMap.put("sdkversion", Integer.toString(BuildConfig.VERSION_CODE));
            treeMap.put(NewHtcHomeBadger.f139265c, str6);
            treeMap.put(Constants.KEY_MODEL, C32098k.m130575a());
            treeMap.put("board", Build.BOARD);
            if (!C32097j.m130572d()) {
                String strM130528c = C32084i.m130528c(context);
                String str7 = TextUtils.isEmpty(strM130528c) ? "" : "" + C31897bb.m128760a(strM130528c);
                String strM130532e = C32084i.m130532e(context);
                if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(strM130532e)) {
                    str7 = str7 + "," + strM130532e;
                }
                if (!TextUtils.isEmpty(str7)) {
                    treeMap.put(com.xiaomi.mipush.sdk.Constants.EXTRA_KEY_IMEI_MD5, str7);
                }
            }
            treeMap.put("os", Build.VERSION.RELEASE + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + Build.VERSION.INCREMENTAL);
            int iM130511a = C32084i.m130511a();
            if (iM130511a >= 0) {
                treeMap.put("space_id", Integer.toString(iM130511a));
            }
            treeMap.put("brand", Build.BRAND + "");
            treeMap.put("ram", C32084i.m130513a());
            treeMap.put("rom", C32084i.m130523b());
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : treeMap.entrySet()) {
                try {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                } catch (JSONException e12) {
                    AbstractC31818b.m128241d("failed to add data in json format: k=" + ((String) entry.getKey()) + ",v=" + ((String) entry.getValue()) + ". " + e12);
                }
            }
            String strM130894a = C32168av.m130894a(jSONObject.toString());
            TreeMap treeMap2 = new TreeMap();
            treeMap2.put("requestData", strM130894a);
            treeMap2.put("keyPairVer", "1");
            if (m131096a(context) >= 2 || TextUtils.isEmpty(strM130894a)) {
                z11 = false;
            } else {
                AbstractC31818b.m128227a("r.data = " + strM130894a);
                z11 = true;
            }
            String strM131100a = m131100a(context, z11);
            if (TextUtils.isEmpty(strM131100a)) {
                return null;
            }
            if (z11) {
                treeMap = treeMap2;
            }
            try {
                c31887asM128663a = C31889au.m128663a(context, strM131100a, treeMap);
            } catch (IOException e13) {
                AbstractC31818b.m128241d("device registration request failed. " + e13);
                c31887asM128663a = null;
            }
            if (c31887asM128663a != null && c31887asM128663a.f121992a == 200) {
                String strM128660a = c31887asM128663a.m128660a();
                if (!TextUtils.isEmpty(strM128660a)) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(strM128660a);
                        if (jSONObject2.getInt("code") == 0) {
                            JSONObject jSONObject3 = jSONObject2.getJSONObject("data");
                            String string = jSONObject3.getString("ssecurity");
                            String string2 = jSONObject3.getString("token");
                            String string3 = jSONObject3.getString("userId");
                            if (TextUtils.isEmpty(strSubstring)) {
                                strSubstring = C37307a.f137773r + C31897bb.m128759a(6);
                            }
                            C32202p c32202p2 = new C32202p(string3 + "@xiaomi.com/" + strSubstring, string2, string, str4, str5, str6, C32218x.m131257a());
                            m131104a(context, c32202p2);
                            f124183a = c32202p2;
                            m131103a(context, 0);
                            AbstractC31818b.m128227a("device registration is successful. " + string3);
                            return c32202p2;
                        }
                        C32207t.m131120a(context, jSONObject2.getInt("code"), jSONObject2.optString("description"));
                        AbstractC31818b.m128227a("device registration resp: " + strM128660a);
                    } catch (JSONException e14) {
                        AbstractC31818b.m128241d("failed to parse respone json data. " + e14);
                    } catch (Throwable th2) {
                        AbstractC31818b.m128241d("unknow throwable. " + th2);
                    }
                }
            }
            if (z11 && C31889au.m128682b(context)) {
                m131103a(context, m131096a(context) + 1);
            }
            AbstractC31818b.m128227a("fail to register push account. meet error.");
            return null;
        } catch (Throwable th3) {
            throw th3;
        }
    }

    /* renamed from: a */
    private static String m131100a(Context context, boolean z11) {
        String strM130930a = C32173b.m130927a(context).m130930a();
        String str = z11 ? "/pass/v2/register/encrypt" : "/pass/v2/register";
        if (C32218x.m131260b()) {
            return "http://10.38.162.35:9085" + str;
        }
        if (!EnumC32101n.China.name().equals(strM130930a)) {
            return null;
        }
        return "https://cn.register.xmpush.xiaomi.com" + str;
    }

    /* renamed from: a */
    private static boolean m131106a(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    /* renamed from: a */
    private static void m131103a(Context context, int i11) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putInt("enc_req_fail_count", i11);
        editorEdit.commit();
    }

    /* renamed from: a */
    private static int m131096a(Context context) {
        return context.getSharedPreferences("mipush_account", 0).getInt("enc_req_fail_count", 0);
    }

    /* renamed from: a */
    public static void m131104a(Context context, C32202p c32202p) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("mipush_account", 0).edit();
        editorEdit.putString("uuid", c32202p.f124177a);
        editorEdit.putString("security", c32202p.f124179c);
        editorEdit.putString("token", c32202p.f124178b);
        editorEdit.putString("app_id", c32202p.f124180d);
        editorEdit.putString("package_name", c32202p.f124182f);
        editorEdit.putString("app_token", c32202p.f124181e);
        editorEdit.putString("device_id", C32084i.m130534g(context));
        editorEdit.putInt("env_type", c32202p.f124176a);
        editorEdit.commit();
        m131101a();
    }

    /* renamed from: a */
    public static void m131102a(Context context) {
        context.getSharedPreferences("mipush_account", 0).edit().clear().commit();
        f124183a = null;
        m131101a();
    }

    /* renamed from: a */
    public static void m131105a(a aVar) {
        f124184a = aVar;
    }

    /* renamed from: a */
    public static void m131101a() {
        a aVar = f124184a;
        if (aVar != null) {
            aVar.mo130696a();
        }
    }

    /* renamed from: a */
    public static String m131099a(Context context) {
        C32202p c32202pM131097a = m131097a(context);
        if (c32202pM131097a == null || TextUtils.isEmpty(c32202pM131097a.f124177a)) {
            return null;
        }
        String[] strArrSplit = c32202pM131097a.f124177a.split("@");
        if (strArrSplit.length > 0) {
            return strArrSplit[0];
        }
        return null;
    }
}
