package com.alibaba.sdk.android.crashdefend.p058c;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.crashdefend.p056a.C3776a;
import com.alibaba.sdk.android.crashdefend.p056a.C3777b;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.alibaba.sdk.android.crashdefend.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3779a {
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m8029a() throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        String strTrim;
        BufferedReader bufferedReader2 = null;
        try {
            File file = new File("/proc/" + Process.myPid() + "/cmdline");
            if (file.exists()) {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    try {
                        bufferedReader2 = bufferedReader;
                        strTrim = bufferedReader.readLine().trim();
                    } catch (Exception e10) {
                        e = e10;
                        Log.d("CrashUtils", "getProcessNameByPid error: " + e);
                        if (bufferedReader == null) {
                            return null;
                        }
                        try {
                            bufferedReader.close();
                            return null;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            return null;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    throw th;
                }
            } else {
                strTrim = null;
            }
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e13) {
                    e13.printStackTrace();
                }
            }
            return strTrim;
        } catch (Exception e14) {
            e = e14;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            if (bufferedReader != null) {
            }
            throw th;
        }
    }

    /* renamed from: b */
    private static String m8032b(Context context) throws Throwable {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                return Application.getProcessName();
            }
        } catch (Throwable th) {
            Log.e("CrashUtils", "Application gerProcessName error: " + Log.getStackTraceString(th));
        }
        String strM8035d = m8035d(context);
        if (!TextUtils.isEmpty(strM8035d)) {
            return strM8035d;
        }
        String strM8029a = m8029a();
        return !TextUtils.isEmpty(strM8029a) ? strM8029a : m8034c(context);
    }

    /* renamed from: d */
    private static String m8035d(Context context) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, context.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, null);
        } catch (Exception e10) {
            Log.d("CrashUtils", "getProcessNameByActivityThread error: " + e10);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m8030a(Context context, C3776a c3776a, List<C3777b> list) {
        String str;
        if (context == null || list == null) {
            return;
        }
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                if (c3776a != null) {
                    jSONObject.put("startSerialNumber", c3776a.f7283a);
                }
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (C3777b c3777b : list) {
                        if (c3777b != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("sdkId", c3777b.f7287a);
                            jSONObject2.put("sdkVersion", c3777b.f7288b);
                            jSONObject2.put("crashLimit", c3777b.f7289c);
                            jSONObject2.put("crashCount", c3777b.f7290d);
                            jSONObject2.put("waitTime", c3777b.f7291e);
                            jSONObject2.put("registerSerialNumber", c3777b.f7292f);
                            jSONObject2.put("startSerialNumber", c3777b.f7293g);
                            jSONObject2.put("restoreCount", c3777b.f7294h);
                            jSONObject2.put("nextRestoreInterval", c3777b.f7295i);
                            jSONArray.put(jSONObject2);
                        }
                    }
                    jSONObject.put("sdkList", jSONArray);
                } catch (JSONException e10) {
                    Log.e("CrashUtils", "save sdk json fail:", e10);
                }
                String string = jSONObject.toString();
                fileOutputStreamOpenFileOutput = context.openFileOutput(m8031a(context) ? "com_alibaba_aliyun_crash_defend_sdk_info" : "com_alibaba_aliyun_crash_defend_sdk_info_" + m8032b(context), 0);
                fileOutputStreamOpenFileOutput.write(string.getBytes());
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e11) {
                    e = e11;
                    str = "CrashUtils";
                    Log.e(str, "save sdk io fail:", e);
                }
            } catch (IOException e12) {
                C3780b.m8037a("CrashUtils", "save sdk io fail:", e12);
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e13) {
                        e = e13;
                        str = "CrashUtils";
                        Log.e(str, "save sdk io fail:", e);
                    }
                }
            } catch (Exception e14) {
                C3780b.m8037a("CrashUtils", "save sdk exception:", e14);
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e15) {
                        e = e15;
                        str = "CrashUtils";
                        Log.e(str, "save sdk io fail:", e);
                    }
                }
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e0 A[DONT_GENERATE] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized boolean m8033b(Context context, C3776a c3776a, List<C3777b> list) {
        String str;
        String str2;
        String str3;
        File filesDir;
        if (context == null || list == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        FileInputStream fileInputStreamOpenFileInput = null;
        try {
            try {
                try {
                    filesDir = context.getFilesDir();
                } finally {
                }
            } catch (FileNotFoundException e10) {
                C3780b.m8037a("CrashUtils", "load sdk file fail:", e10);
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException e11) {
                        e = e11;
                        str = "CrashUtils";
                        Log.e(str, "load sdk io fail:", e);
                        if (sb.length() == 0) {
                        }
                    }
                }
            }
        } catch (IOException e12) {
            C3780b.m8037a("CrashUtils", "load sdk io fail:", e12);
            if (fileInputStreamOpenFileInput != null) {
                try {
                    fileInputStreamOpenFileInput.close();
                } catch (IOException e13) {
                    e = e13;
                    str = "CrashUtils";
                    Log.e(str, "load sdk io fail:", e);
                    if (sb.length() == 0) {
                    }
                }
            }
        } catch (Exception e14) {
            C3780b.m8037a("CrashUtils", "load sdk exception:", e14);
            if (fileInputStreamOpenFileInput != null) {
                try {
                    fileInputStreamOpenFileInput.close();
                } catch (IOException e15) {
                    e = e15;
                    str = "CrashUtils";
                    Log.e(str, "load sdk io fail:", e);
                    if (sb.length() == 0) {
                    }
                }
            }
        }
        if (!(m8031a(context) ? new File(filesDir, "com_alibaba_aliyun_crash_defend_sdk_info") : new File(filesDir, "com_alibaba_aliyun_crash_defend_sdk_info_" + m8032b(context))).exists()) {
            return false;
        }
        fileInputStreamOpenFileInput = context.openFileInput(m8031a(context) ? "com_alibaba_aliyun_crash_defend_sdk_info" : "com_alibaba_aliyun_crash_defend_sdk_info_" + m8032b(context));
        byte[] bArr = new byte[512];
        while (true) {
            int i9 = fileInputStreamOpenFileInput.read(bArr);
            if (i9 != -1) {
                sb.append(new String(bArr, 0, i9));
            } else {
                try {
                    break;
                } catch (IOException e16) {
                    e = e16;
                    str = "CrashUtils";
                    Log.e(str, "load sdk io fail:", e);
                    if (sb.length() == 0) {
                    }
                }
            }
        }
        fileInputStreamOpenFileInput.close();
        if (sb.length() == 0) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(sb.toString());
            c3776a.f7283a = jSONObject.optLong("startSerialNumber", 1L);
            JSONArray jSONArray = jSONObject.getJSONArray("sdkList");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2 != null) {
                    C3777b c3777b = new C3777b();
                    c3777b.f7287a = jSONObject2.optString("sdkId", "");
                    c3777b.f7288b = jSONObject2.optString("sdkVersion", "");
                    c3777b.f7289c = jSONObject2.optInt("crashLimit", -1);
                    c3777b.f7290d = jSONObject2.optInt("crashCount", 0);
                    c3777b.f7291e = jSONObject2.optInt("waitTime", 0);
                    c3777b.f7292f = jSONObject2.optLong("registerSerialNumber", 0L);
                    c3777b.f7293g = jSONObject2.optLong("startSerialNumber", 0L);
                    c3777b.f7294h = jSONObject2.optInt("restoreCount", 0);
                    c3777b.f7295i = jSONObject2.optInt("nextRestoreInterval", 0);
                    if (!TextUtils.isEmpty(c3777b.f7287a)) {
                        list.add(c3777b);
                    }
                }
            }
        } catch (JSONException e17) {
            e = e17;
            str2 = "CrashUtils";
            str3 = "load sdk json fail:";
            C3780b.m8037a(str2, str3, e);
            return true;
        } catch (Exception e18) {
            e = e18;
            str2 = "CrashUtils";
            str3 = "load sdk exception:";
            C3780b.m8037a(str2, str3, e);
            return true;
        }
        return true;
    }

    /* renamed from: c */
    private static String m8034c(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return "";
        }
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    /* renamed from: a */
    private static boolean m8031a(Context context) {
        return context.getPackageName().equalsIgnoreCase(m8032b(context));
    }
}
