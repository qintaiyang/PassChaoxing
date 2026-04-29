package com.efs.sdk.base.core.p280a;

import android.content.Context;
import android.text.TextUtils;
import com.efs.sdk.base.BuildConfig;
import com.efs.sdk.base.EfsConstant;
import com.efs.sdk.base.core.config.remote.C25520b;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.core.util.PackageUtil;
import com.efs.sdk.base.core.util.secure.C25546a;
import com.efs.sdk.base.core.util.secure.EncodeUtil;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import p056c2.C3087b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.efs.sdk.base.core.a.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C25490c {

    /* renamed from: a */
    String f97091a;

    /* renamed from: b */
    String f97092b;

    /* renamed from: c */
    String f97093c;

    /* renamed from: d */
    public String f97094d;

    /* renamed from: e */
    public int f97095e;

    /* renamed from: f */
    public String f97096f;

    /* renamed from: g */
    public byte f97097g;

    /* renamed from: h */
    public String f97098h;

    /* renamed from: i */
    String f97099i;

    /* renamed from: j */
    String f97100j;

    /* renamed from: k */
    String f97101k;

    /* renamed from: l */
    String f97102l;

    /* renamed from: m */
    String f97103m = "";

    /* renamed from: n */
    String f97104n = "";

    /* renamed from: o */
    public long f97105o = 0;

    /* renamed from: a */
    public static C25490c m104250a() {
        C25490c c25490c = new C25490c();
        c25490c.f97091a = ControllerCenter.getGlobalEnvStruct().getAppid();
        c25490c.f97092b = ControllerCenter.getGlobalEnvStruct().getSecret();
        c25490c.f97102l = ControllerCenter.getGlobalEnvStruct().getUid();
        c25490c.f97103m = ControllerCenter.getGlobalEnvStruct().getLogUid();
        c25490c.f97104n = ControllerCenter.getGlobalEnvStruct().getLogDid();
        c25490c.f97100j = BuildConfig.VERSION_NAME;
        c25490c.f97093c = PackageUtil.getAppVersionName(ControllerCenter.getGlobalEnvStruct().mAppContext);
        c25490c.f97099i = String.valueOf(C25520b.m104308a().f97192d.mConfigVersion);
        c25490c.f97101k = EfsConstant.UM_SDK_VERSION;
        return c25490c;
    }

    /* renamed from: b */
    public final String m104252b() {
        C25488a.m104239a();
        String strValueOf = String.valueOf(C25488a.m104242b() / 1000);
        String strBase64EncodeToStr = EncodeUtil.base64EncodeToStr(C25546a.m104401a(this.f97102l + strValueOf, this.f97092b));
        String strBase64EncodeToStr2 = EncodeUtil.base64EncodeToStr(C25546a.m104401a(EncodeUtil.base64DecodeToStr(this.f97103m.getBytes()) + "_" + strValueOf, this.f97092b));
        TreeMap treeMap = new TreeMap();
        treeMap.put("app", this.f97091a);
        treeMap.put("sd", strBase64EncodeToStr);
        treeMap.put("logud", strBase64EncodeToStr2);
        String strM104251a = m104251a(ControllerCenter.getGlobalEnvStruct().mAppContext);
        if (!TextUtils.isEmpty(strM104251a)) {
            String strBase64EncodeToStr3 = EncodeUtil.base64EncodeToStr(C25546a.m104401a(strM104251a + "_" + strValueOf, this.f97092b));
            treeMap.put("wl_dd", strBase64EncodeToStr3);
            treeMap.put("logdd", strBase64EncodeToStr3);
        }
        if (!TextUtils.isEmpty(this.f97094d)) {
            treeMap.put(C3087b.f3584m, this.f97094d);
        }
        if (this.f97097g != 0) {
            treeMap.put(SocializeProtocolConstants.PROTOCOL_KEY_DE, String.valueOf(this.f97095e));
            treeMap.put("type", this.f97098h);
            String str = this.f97096f;
            if (TextUtils.isEmpty(str)) {
                C25488a.m104239a();
                long jM104242b = C25488a.m104242b();
                str = String.format(Locale.SIMPLIFIED_CHINESE, "%d%04d", Long.valueOf(jM104242b), Integer.valueOf(new Random(jM104242b).nextInt(10000)));
            }
            treeMap.put("seq", str);
        }
        treeMap.put("cver", this.f97099i);
        treeMap.put("os", "android");
        treeMap.put("sver", this.f97099i);
        treeMap.put("tm", strValueOf);
        treeMap.put("ver", this.f97093c);
        treeMap.put("um_sdk_ver", this.f97101k);
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (Map.Entry entry : treeMap.entrySet()) {
            String str2 = ((String) entry.getKey()) + "=" + ((String) entry.getValue());
            sb3.append(str2);
            sb2.append(str2);
            sb2.append("&");
        }
        String strMd5 = EncodeUtil.md5(sb3.toString() + this.f97092b);
        sb2.append("sign=");
        sb2.append(strMd5);
        Log.m104351d("efs.config", sb2.toString());
        return EncodeUtil.urlEncode(sb2.toString());
    }

    /* renamed from: a */
    private static String m104251a(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Class<?> cls;
        Method method;
        if (context == null) {
            return null;
        }
        try {
            cls = Class.forName("com.umeng.commonsdk.UMConfigure");
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            method = cls.getMethod("getUMIDString", Context.class);
        } catch (NoSuchMethodException unused2) {
            method = null;
        }
        if (method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(null, context);
            if (objInvoke != null) {
                return objInvoke.toString();
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return null;
        }
    }
}
