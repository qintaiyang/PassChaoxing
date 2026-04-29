package com.ksyun.media.player.p330e;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import com.ksyun.media.player.util.C28289c;
import java.net.URLEncoder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.e.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28267b {

    /* renamed from: a */
    public static final String f106664a = "Data";

    /* renamed from: b */
    public static final String f106665b = "RetCode";

    /* renamed from: c */
    public static final String f106666c = "Intval";

    /* renamed from: d */
    public static final String f106667d = "HwDec264";

    /* renamed from: e */
    public static final String f106668e = "HwDec265";

    /* renamed from: f */
    private static final String f106669f = "Model";

    /* renamed from: g */
    private static final String f106670g = "OsVer";

    /* renamed from: h */
    private static final String f106671h = "DeviceID";

    /* renamed from: i */
    private static final String f106672i = "Pkg";

    /* renamed from: j */
    private static final String f106673j = "AvcInfo";

    /* renamed from: k */
    private static final String f106674k = "HevcInfo";

    /* renamed from: l */
    private static final String f106675l = "RomInfo";

    /* renamed from: m */
    private static final String f106676m = "RetMsg";

    /* renamed from: a */
    public static String m113649a(Context context) {
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put("Model", Build.MODEL);
            jSONObject.put(f106670g, Build.VERSION.RELEASE);
            jSONObject.put(f106671h, C28289c.m113720a(context));
            jSONObject.put(f106672i, context.getPackageName());
            JSONArray jSONArrayM113653c = m113653c();
            if (jSONArrayM113653c != null) {
                jSONObject.put(f106673j, jSONArrayM113653c);
            } else {
                jSONObject.put(f106673j, jSONArray);
            }
            JSONArray jSONArrayM113652b = m113652b();
            if (jSONArrayM113652b != null) {
                jSONObject.put(f106674k, jSONArrayM113652b);
            } else {
                jSONObject.put(f106674k, jSONArray);
            }
            jSONObject.put(f106675l, m113648a());
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    private static String m113651b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return URLEncoder.encode(new String(str.getBytes(), "UTF-8"), "UTF-8");
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    private static JSONArray m113653c() {
        return m113654c("video/avc");
    }

    @TargetApi(16)
    /* renamed from: c */
    private static JSONArray m113654c(String str) {
        String[] supportedTypes;
        int codecCount = MediaCodecList.getCodecCount();
        JSONArray jSONArray = null;
        int i11 = 0;
        for (int i12 = 0; i12 < codecCount; i12++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i12);
            if (!codecInfoAt.isEncoder() && (supportedTypes = codecInfoAt.getSupportedTypes()) != null) {
                for (String str2 : supportedTypes) {
                    if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase(str)) {
                        String name = codecInfoAt.getName();
                        if (!name.contains("ffmpeg") && !name.contains("avcodec") && !name.contains("google") && !name.contains(".sw") && !name.startsWith("omx.pv")) {
                            if (jSONArray == null) {
                                jSONArray = new JSONArray();
                            }
                            try {
                                jSONArray.put(i11, name);
                                i11++;
                            } catch (JSONException e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
        return jSONArray;
    }

    /* renamed from: b */
    private static JSONArray m113652b() {
        return m113654c("video/hevc");
    }

    /* renamed from: a */
    private static String m113648a() throws ClassNotFoundException {
        String strM113650a;
        String str = Build.DISPLAY;
        String lowerCase = Build.BRAND.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "huawei":
                strM113650a = m113650a("ro.build.version.emui");
                break;
            case "xiaomi":
                strM113650a = Build.VERSION.INCREMENTAL;
                break;
            case "letv":
                strM113650a = m113650a("ro.letv.release.version");
                break;
            case "oppo":
                strM113650a = m113650a("ro.build.version.opporom");
                break;
            case "vivo":
                strM113650a = m113650a("ro.vivo.os.build.display.id");
                break;
            default:
                strM113650a = null;
                break;
        }
        if (!TextUtils.isEmpty(strM113650a)) {
            str = strM113650a;
        }
        return m113651b(str);
    }

    /* renamed from: a */
    private static String m113650a(String str) throws ClassNotFoundException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod(C40592d.f148095f, String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception unused) {
            return null;
        }
    }
}
