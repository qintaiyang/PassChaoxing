package com.alibaba.sdk.android.utils.crashdefend;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.utils.crashdefend.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class C4423e {
    /* renamed from: a */
    public static void m11781a(Context context, C4419a c4419a, List<C4421c> list) {
        if (context == null) {
            return;
        }
        synchronized (list) {
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (c4419a != null) {
                            jSONObject.put("startSerialNumber", c4419a.f9474a);
                        }
                        try {
                            JSONArray jSONArray = new JSONArray();
                            for (C4421c c4421c : list) {
                                if (c4421c != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("sdkId", c4421c.f9488a);
                                    jSONObject2.put("sdkVersion", c4421c.f9491b);
                                    jSONObject2.put("crashLimit", c4421c.f9485a);
                                    jSONObject2.put("crashCount", c4421c.crashCount);
                                    jSONObject2.put(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, c4421c.f9489b);
                                    jSONObject2.put("registerSerialNumber", c4421c.f9490b);
                                    jSONObject2.put("startSerialNumber", c4421c.f9486a);
                                    jSONObject2.put("restoreCount", c4421c.f9492c);
                                    jSONArray.put(jSONObject2);
                                }
                            }
                            jSONObject.put("sdkList", jSONArray);
                        } catch (JSONException e11) {
                            Log.w("CrashUtils", "save sdk json fail:", e11);
                        }
                        String string = jSONObject.toString();
                        fileOutputStreamOpenFileOutput = m11782a(context) ? context.openFileOutput("com_alibaba_aliyun_crash_defend_sdk_info", 0) : context.openFileOutput("com_alibaba_aliyun_crash_defend_sdk_info_" + m11780a(context), 0);
                        fileOutputStreamOpenFileOutput.write(string.getBytes());
                    } catch (Exception e12) {
                        Log.w("CrashUtils", "save sdk exception:", e12);
                        if (fileOutputStreamOpenFileOutput != null) {
                        }
                    }
                } catch (IOException e13) {
                    Log.w("CrashUtils", "save sdk io fail:", e13);
                    if (fileOutputStreamOpenFileOutput != null) {
                    }
                }
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException unused) {
                }
            } catch (Throwable th2) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th2;
            }
        }
    }

    /* renamed from: c */
    private static String m11785c(Context context) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, context.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, null);
        } catch (Exception e11) {
            Log.d("CrashUtils", "getProcessNameByActivityThread error: " + e11);
            return null;
        }
    }

    /* renamed from: b */
    private static String m11784b(Context context) {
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
    public static boolean m11783a(Context context, C4419a c4419a, List<C4421c> list) {
        byte[] bArr;
        if (context == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        synchronized (list) {
            FileInputStream fileInputStreamOpenFileInput = null;
            try {
                try {
                    fileInputStreamOpenFileInput = m11782a(context) ? context.openFileInput("com_alibaba_aliyun_crash_defend_sdk_info") : context.openFileInput("com_alibaba_aliyun_crash_defend_sdk_info_" + m11780a(context));
                    bArr = new byte[512];
                } catch (FileNotFoundException e11) {
                    Log.d("CrashUtils", "load sdk file fail:" + e11.getMessage());
                    if (fileInputStreamOpenFileInput != null) {
                        break;
                    }
                } catch (IOException e12) {
                    Log.w("CrashUtils", "load sdk io fail:", e12);
                    if (fileInputStreamOpenFileInput != null) {
                    }
                } catch (Exception e13) {
                    Log.w("CrashUtils", "load sdk exception:", e13);
                    if (fileInputStreamOpenFileInput != null) {
                    }
                }
                while (true) {
                    int i11 = fileInputStreamOpenFileInput.read(bArr);
                    if (i11 != -1) {
                        sb2.append(new String(bArr, 0, i11));
                    }
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
                fileInputStreamOpenFileInput.close();
                if (sb2.length() == 0) {
                    return false;
                }
                try {
                    JSONObject jSONObject = new JSONObject(sb2.toString());
                    c4419a.f9474a = jSONObject.optLong("startSerialNumber", 1L);
                    JSONArray jSONArray = jSONObject.getJSONArray("sdkList");
                    for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i12);
                        if (jSONObject2 != null) {
                            C4421c c4421c = new C4421c();
                            c4421c.f9488a = jSONObject2.optString("sdkId", "");
                            c4421c.f9491b = jSONObject2.optString("sdkVersion", "");
                            c4421c.f9485a = jSONObject2.optInt("crashLimit", -1);
                            c4421c.crashCount = jSONObject2.optInt("crashCount", 0);
                            c4421c.f9489b = jSONObject2.optInt(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, 0);
                            c4421c.f9490b = jSONObject2.optLong("registerSerialNumber", 0L);
                            c4421c.f9486a = jSONObject2.optLong("startSerialNumber", 0L);
                            c4421c.f9492c = jSONObject2.optInt("restoreCount", 0);
                            if (!TextUtils.isEmpty(c4421c.f9488a)) {
                                list.add(c4421c);
                            }
                        }
                    }
                } catch (JSONException e14) {
                    Log.w("CrashUtils", "load sdk json fail:", e14);
                } catch (Exception e15) {
                    Log.w("CrashUtils", "load sdk exception:", e15);
                }
                return true;
            } catch (Throwable th2) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th2;
            }
        }
    }

    /* renamed from: a */
    private static boolean m11782a(Context context) {
        return context.getPackageName().equalsIgnoreCase(m11780a(context));
    }

    /* renamed from: a */
    private static String m11780a(Context context) throws Throwable {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        String strM11785c = m11785c(context);
        if (!TextUtils.isEmpty(strM11785c)) {
            return strM11785c;
        }
        String strM11779a = m11779a();
        return !TextUtils.isEmpty(strM11779a) ? strM11779a : m11784b(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m11779a() throws Throwable {
        Throwable th2;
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
                    } catch (Exception e11) {
                        e = e11;
                        Log.d("CrashUtils", "getProcessNameByPid error: " + e);
                        if (bufferedReader == null) {
                            return null;
                        }
                        try {
                            bufferedReader.close();
                            return null;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                            return null;
                        }
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e13) {
                            e13.printStackTrace();
                        }
                    }
                    throw th2;
                }
            } else {
                strTrim = null;
            }
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e14) {
                    e14.printStackTrace();
                }
            }
            return strTrim;
        } catch (Exception e15) {
            e = e15;
            bufferedReader = null;
        } catch (Throwable th4) {
            th2 = th4;
            bufferedReader = null;
            if (bufferedReader != null) {
            }
            throw th2;
        }
    }
}
