package com.alibaba.sdk.android.utils.crashdefend;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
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
class C3897e {
    /* renamed from: a */
    public static void m8499a(Context context, C3893a c3893a, List<C3895c> list) {
        if (context == null) {
            return;
        }
        synchronized (list) {
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (c3893a != null) {
                            jSONObject.put("startSerialNumber", c3893a.f7747a);
                        }
                        try {
                            JSONArray jSONArray = new JSONArray();
                            for (C3895c c3895c : list) {
                                if (c3895c != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("sdkId", c3895c.f7761a);
                                    jSONObject2.put("sdkVersion", c3895c.f7764b);
                                    jSONObject2.put("crashLimit", c3895c.f7758a);
                                    jSONObject2.put("crashCount", c3895c.crashCount);
                                    jSONObject2.put("waitTime", c3895c.f7762b);
                                    jSONObject2.put("registerSerialNumber", c3895c.f7763b);
                                    jSONObject2.put("startSerialNumber", c3895c.f7759a);
                                    jSONObject2.put("restoreCount", c3895c.f7765c);
                                    jSONArray.put(jSONObject2);
                                }
                            }
                            jSONObject.put("sdkList", jSONArray);
                        } catch (JSONException e10) {
                            Log.w("CrashUtils", "save sdk json fail:", e10);
                        }
                        String string = jSONObject.toString();
                        fileOutputStreamOpenFileOutput = m8500a(context) ? context.openFileOutput("com_alibaba_aliyun_crash_defend_sdk_info", 0) : context.openFileOutput("com_alibaba_aliyun_crash_defend_sdk_info_" + m8498a(context), 0);
                        fileOutputStreamOpenFileOutput.write(string.getBytes());
                    } catch (Exception e11) {
                        Log.w("CrashUtils", "save sdk exception:", e11);
                        if (fileOutputStreamOpenFileOutput != null) {
                        }
                    }
                } catch (IOException e12) {
                    Log.w("CrashUtils", "save sdk io fail:", e12);
                    if (fileOutputStreamOpenFileOutput != null) {
                    }
                }
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException unused) {
                }
            } catch (Throwable th) {
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        }
    }

    /* renamed from: c */
    private static String m8503c(Context context) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, context.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, null);
        } catch (Exception e10) {
            Log.d("CrashUtils", "getProcessNameByActivityThread error: " + e10);
            return null;
        }
    }

    /* renamed from: b */
    private static String m8502b(Context context) {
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
    public static boolean m8501a(Context context, C3893a c3893a, List<C3895c> list) {
        byte[] bArr;
        if (context == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        synchronized (list) {
            FileInputStream fileInputStreamOpenFileInput = null;
            try {
                try {
                    fileInputStreamOpenFileInput = m8500a(context) ? context.openFileInput("com_alibaba_aliyun_crash_defend_sdk_info") : context.openFileInput("com_alibaba_aliyun_crash_defend_sdk_info_" + m8498a(context));
                    bArr = new byte[512];
                } catch (FileNotFoundException e10) {
                    Log.d("CrashUtils", "load sdk file fail:" + e10.getMessage());
                    if (fileInputStreamOpenFileInput != null) {
                        break;
                    }
                } catch (IOException e11) {
                    Log.w("CrashUtils", "load sdk io fail:", e11);
                    if (fileInputStreamOpenFileInput != null) {
                    }
                } catch (Exception e12) {
                    Log.w("CrashUtils", "load sdk exception:", e12);
                    if (fileInputStreamOpenFileInput != null) {
                    }
                }
                while (true) {
                    int i9 = fileInputStreamOpenFileInput.read(bArr);
                    if (i9 != -1) {
                        sb.append(new String(bArr, 0, i9));
                    }
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
                fileInputStreamOpenFileInput.close();
                if (sb.length() == 0) {
                    return false;
                }
                try {
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    c3893a.f7747a = jSONObject.optLong("startSerialNumber", 1L);
                    JSONArray jSONArray = jSONObject.getJSONArray("sdkList");
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                        if (jSONObject2 != null) {
                            C3895c c3895c = new C3895c();
                            c3895c.f7761a = jSONObject2.optString("sdkId", "");
                            c3895c.f7764b = jSONObject2.optString("sdkVersion", "");
                            c3895c.f7758a = jSONObject2.optInt("crashLimit", -1);
                            c3895c.crashCount = jSONObject2.optInt("crashCount", 0);
                            c3895c.f7762b = jSONObject2.optInt("waitTime", 0);
                            c3895c.f7763b = jSONObject2.optLong("registerSerialNumber", 0L);
                            c3895c.f7759a = jSONObject2.optLong("startSerialNumber", 0L);
                            c3895c.f7765c = jSONObject2.optInt("restoreCount", 0);
                            if (!TextUtils.isEmpty(c3895c.f7761a)) {
                                list.add(c3895c);
                            }
                        }
                    }
                } catch (JSONException e13) {
                    Log.w("CrashUtils", "load sdk json fail:", e13);
                } catch (Exception e14) {
                    Log.w("CrashUtils", "load sdk exception:", e14);
                }
                return true;
            } catch (Throwable th) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused2) {
                    }
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    private static boolean m8500a(Context context) {
        return context.getPackageName().equalsIgnoreCase(m8498a(context));
    }

    /* renamed from: a */
    private static String m8498a(Context context) throws Throwable {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        String strM8503c = m8503c(context);
        if (!TextUtils.isEmpty(strM8503c)) {
            return strM8503c;
        }
        String strM8497a = m8497a();
        return !TextUtils.isEmpty(strM8497a) ? strM8497a : m8502b(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m8497a() throws Throwable {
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
}
