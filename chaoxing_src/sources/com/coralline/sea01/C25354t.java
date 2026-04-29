package com.coralline.sea01;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.coralline.sea01.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25354t {
    /* renamed from: a */
    public static String m103632a(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        try {
            inputStreamOpen = context.getApplicationContext().getAssets().open(str);
            try {
                byte[] bArr = new byte[inputStreamOpen.available()];
                inputStreamOpen.read(bArr);
                String str2 = new String(bArr);
                try {
                    inputStreamOpen.close();
                } catch (IOException unused) {
                }
                return str2;
            } catch (Exception unused2) {
                if (inputStreamOpen == null) {
                    return null;
                }
                try {
                    inputStreamOpen.close();
                    return null;
                } catch (IOException unused3) {
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpen;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        } catch (Exception unused5) {
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: b */
    public static String m103643b() {
        StringBuilder sbM103473a = C25291a.m103473a(".RiskStub");
        sbM103473a.append(C25348r.m103603d());
        return sbM103473a.toString();
    }

    /* renamed from: a */
    public static String m103633a(Context context, String[] strArr) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("tmp_d2", 0);
            for (String str : strArr) {
                String string = sharedPreferences.getString(str, null);
                if (string != null) {
                    return C25325j0.m103543a(string);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: b */
    public static String m103644b(Context context) {
        try {
            String string = context.getSharedPreferences("tmp_d2", 0).getString("null_h", "");
            if (!TextUtils.isEmpty(string)) {
                return C25325j0.m103543a(string);
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: c */
    public static boolean m103647c() throws NumberFormatException {
        JSONObject jSONObjectM103571a = C25337n0.m103571a("K_FLOW_CONTROL_V1", (JSONObject) null);
        if (jSONObjectM103571a == null || TextUtils.isEmpty(jSONObjectM103571a.optString(MapBundleKey.OfflineMapKey.OFFLINE_RATION, ""))) {
            return false;
        }
        try {
            float f11 = Float.parseFloat(jSONObjectM103571a.getString(MapBundleKey.OfflineMapKey.OFFLINE_RATION));
            jSONObjectM103571a.getInt("count");
            return f11 == 0.0f;
        } catch (JSONException | Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static String m103634a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            char[] cArr2 = new char[bArr.length * 2];
            int i11 = 0;
            for (byte b11 : bArr) {
                int i12 = i11 + 1;
                cArr2[i11] = cArr[(b11 >>> 4) & 15];
                i11 += 2;
                cArr2[i12] = cArr[b11 & 15];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m103646b(Context context, String str) {
        try {
            context.getSharedPreferences("tmp_d2", 0).edit().putString("null_h", C25325j0.m103544b(str)).apply();
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public static synchronized JSONObject m103635a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            Iterator itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                jSONObject.put(str, jSONObject2.get(str));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* renamed from: b */
    public static String m103645b(byte[] bArr) {
        try {
            Object obj = C25340o0.m103578a("java.security.MessageDigest").m103582a("getInstance", "MD5").f96447b;
            C25340o0.m103577a(obj).m103582a("update", bArr);
            return m103634a((byte[]) C25340o0.m103577a(obj).m103582a("digest", new Object[0]).f96447b);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m103636a(Context context) {
        try {
            context.startActivity(Intent.makeRestartActivityTask(context.getPackageManager().getLaunchIntentForPackage(context.getPackageName()).getComponent()));
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setFlags(335544320);
            intent.addCategory("android.intent.category.HOME");
            context.startActivity(intent);
        } catch (Exception unused) {
        } catch (Throwable th2) {
            System.exit(0);
            throw th2;
        }
        System.exit(0);
    }

    /* renamed from: a */
    public static void m103637a(String str) {
        File file = new File(str);
        if (file.isFile() && !file.delete()) {
            file.getAbsolutePath();
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    m103637a(file2.getAbsolutePath());
                }
            }
            if (file.delete()) {
                return;
            }
            file.getAbsolutePath();
        }
    }

    /* renamed from: a */
    public static boolean m103640a(Context context, JSONObject jSONObject, Intent intent) {
        try {
            new Handler(Looper.getMainLooper()).post(new RunnableC25346q0(intent, context, jSONObject));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m103641a(String str, String str2) throws Throwable {
        Throwable th2;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                fileOutputStream = new FileOutputStream(str2);
            } catch (Exception unused) {
                fileOutputStream = null;
            } catch (Throwable th3) {
                th2 = th3;
                fileOutputStream = null;
            }
        } catch (Exception unused2) {
            fileOutputStream = null;
        } catch (Throwable th4) {
            th2 = th4;
            fileOutputStream = null;
        }
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = fileInputStream.read(bArr);
                if (i11 <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i11);
            }
            try {
                fileInputStream.close();
                fileOutputStream.close();
            } catch (Exception unused3) {
            }
            return true;
        } catch (Exception unused4) {
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Exception unused5) {
                    return false;
                }
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            return false;
        } catch (Throwable th5) {
            th2 = th5;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (Exception unused6) {
                    throw th2;
                }
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public static boolean m103642a(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has("flow-control") && jSONObject.getJSONObject("flow-control").length() > 0) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("flow-control");
            String string = jSONObject2.getString(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
            int i11 = jSONObject2.getInt("count");
            if (!TextUtils.isEmpty(string)) {
                if (new Random().nextFloat() < Float.parseFloat(string)) {
                    return true;
                }
                m103638a(string, i11);
                return false;
            }
        } else if (jSONObject.has(MapBundleKey.OfflineMapKey.OFFLINE_RATION)) {
            String string2 = jSONObject.getString(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
            int iOptInt = jSONObject.has("count") ? jSONObject.optInt("count") : 0;
            if (!TextUtils.isEmpty(string2)) {
                if (new Random().nextFloat() >= Float.parseFloat(string2)) {
                    m103638a(string2, iOptInt);
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: a */
    public static int m103631a() {
        JSONObject jSONObjectM103571a = C25337n0.m103571a("K_FLOW_CONTROL_V1", (JSONObject) null);
        int i11 = -2;
        if (jSONObjectM103571a == null) {
            return -2;
        }
        try {
            jSONObjectM103571a.getString(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
            i11 = jSONObjectM103571a.getInt("count");
        } catch (JSONException | Exception unused) {
        }
        if (i11 <= 0) {
            if (i11 == 0) {
                C25337n0.m103572a("K_FLOW_CONTROL_V1");
            }
            return i11;
        }
        jSONObjectM103571a.remove("count");
        jSONObjectM103571a.put("count", i11 - 1);
        C25337n0.m103575a("K_FLOW_CONTROL_V1", jSONObjectM103571a.toString(), true);
        return i11;
    }

    /* renamed from: a */
    public static boolean m103639a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            new Handler(Looper.getMainLooper()).post(new RunnableC25346q0(null, context, jSONObject));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static void m103638a(String str, int i11) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MapBundleKey.OfflineMapKey.OFFLINE_RATION, str);
            jSONObject.put("count", i11);
            C25337n0.m103575a("K_FLOW_CONTROL_V1", jSONObject.toString(), true);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }
}
