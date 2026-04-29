package com.alibaba.sdk.android.crashdefend.p091c;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.crashdefend.p089a.C4302a;
import com.alibaba.sdk.android.crashdefend.p089a.C4303b;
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

/* renamed from: com.alibaba.sdk.android.crashdefend.c.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4305a {
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String m11311a() throws Throwable {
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

    /* renamed from: b */
    private static String m11314b(Context context) throws Throwable {
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                return Application.getProcessName();
            }
        } catch (Throwable th2) {
            Log.e("CrashUtils", "Application gerProcessName error: " + Log.getStackTraceString(th2));
        }
        String strM11317d = m11317d(context);
        if (!TextUtils.isEmpty(strM11317d)) {
            return strM11317d;
        }
        String strM11311a = m11311a();
        return !TextUtils.isEmpty(strM11311a) ? strM11311a : m11316c(context);
    }

    /* renamed from: d */
    private static String m11317d(Context context) throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread", false, context.getClassLoader()).getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            return (String) declaredMethod.invoke(null, null);
        } catch (Exception e11) {
            Log.d("CrashUtils", "getProcessNameByActivityThread error: " + e11);
            return null;
        }
    }

    /* renamed from: a */
    public static synchronized void m11312a(Context context, C4302a c4302a, List<C4303b> list) {
        String str;
        if (context == null || list == null) {
            return;
        }
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                if (c4302a != null) {
                    jSONObject.put("startSerialNumber", c4302a.f9010a);
                }
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (C4303b c4303b : list) {
                        if (c4303b != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("sdkId", c4303b.f9014a);
                            jSONObject2.put("sdkVersion", c4303b.f9015b);
                            jSONObject2.put("crashLimit", c4303b.f9016c);
                            jSONObject2.put("crashCount", c4303b.f9017d);
                            jSONObject2.put(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, c4303b.f9018e);
                            jSONObject2.put("registerSerialNumber", c4303b.f9019f);
                            jSONObject2.put("startSerialNumber", c4303b.f9020g);
                            jSONObject2.put("restoreCount", c4303b.f9021h);
                            jSONObject2.put("nextRestoreInterval", c4303b.f9022i);
                            jSONArray.put(jSONObject2);
                        }
                    }
                    jSONObject.put("sdkList", jSONArray);
                } catch (JSONException e11) {
                    Log.e("CrashUtils", "save sdk json fail:", e11);
                }
                String string = jSONObject.toString();
                fileOutputStreamOpenFileOutput = context.openFileOutput(m11313a(context) ? "com_alibaba_aliyun_crash_defend_sdk_info" : "com_alibaba_aliyun_crash_defend_sdk_info_" + m11314b(context), 0);
                fileOutputStreamOpenFileOutput.write(string.getBytes());
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e12) {
                    e = e12;
                    str = "CrashUtils";
                    Log.e(str, "save sdk io fail:", e);
                }
            } catch (IOException e13) {
                C4306b.m11319a("CrashUtils", "save sdk io fail:", e13);
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e14) {
                        e = e14;
                        str = "CrashUtils";
                        Log.e(str, "save sdk io fail:", e);
                    }
                }
            } catch (Exception e15) {
                C4306b.m11319a("CrashUtils", "save sdk exception:", e15);
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e16) {
                        e = e16;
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
    public static synchronized boolean m11315b(Context context, C4302a c4302a, List<C4303b> list) {
        String str;
        String str2;
        String str3;
        File filesDir;
        if (context == null || list == null) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        FileInputStream fileInputStreamOpenFileInput = null;
        try {
            try {
                try {
                    filesDir = context.getFilesDir();
                } finally {
                }
            } catch (FileNotFoundException e11) {
                C4306b.m11319a("CrashUtils", "load sdk file fail:", e11);
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException e12) {
                        e = e12;
                        str = "CrashUtils";
                        Log.e(str, "load sdk io fail:", e);
                        if (sb2.length() == 0) {
                        }
                    }
                }
            }
        } catch (IOException e13) {
            C4306b.m11319a("CrashUtils", "load sdk io fail:", e13);
            if (fileInputStreamOpenFileInput != null) {
                try {
                    fileInputStreamOpenFileInput.close();
                } catch (IOException e14) {
                    e = e14;
                    str = "CrashUtils";
                    Log.e(str, "load sdk io fail:", e);
                    if (sb2.length() == 0) {
                    }
                }
            }
        } catch (Exception e15) {
            C4306b.m11319a("CrashUtils", "load sdk exception:", e15);
            if (fileInputStreamOpenFileInput != null) {
                try {
                    fileInputStreamOpenFileInput.close();
                } catch (IOException e16) {
                    e = e16;
                    str = "CrashUtils";
                    Log.e(str, "load sdk io fail:", e);
                    if (sb2.length() == 0) {
                    }
                }
            }
        }
        if (!(m11313a(context) ? new File(filesDir, "com_alibaba_aliyun_crash_defend_sdk_info") : new File(filesDir, "com_alibaba_aliyun_crash_defend_sdk_info_" + m11314b(context))).exists()) {
            return false;
        }
        fileInputStreamOpenFileInput = context.openFileInput(m11313a(context) ? "com_alibaba_aliyun_crash_defend_sdk_info" : "com_alibaba_aliyun_crash_defend_sdk_info_" + m11314b(context));
        byte[] bArr = new byte[512];
        while (true) {
            int i11 = fileInputStreamOpenFileInput.read(bArr);
            if (i11 != -1) {
                sb2.append(new String(bArr, 0, i11));
            } else {
                try {
                    break;
                } catch (IOException e17) {
                    e = e17;
                    str = "CrashUtils";
                    Log.e(str, "load sdk io fail:", e);
                    if (sb2.length() == 0) {
                    }
                }
            }
        }
        fileInputStreamOpenFileInput.close();
        if (sb2.length() == 0) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(sb2.toString());
            c4302a.f9010a = jSONObject.optLong("startSerialNumber", 1L);
            JSONArray jSONArray = jSONObject.getJSONArray("sdkList");
            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i12);
                if (jSONObject2 != null) {
                    C4303b c4303b = new C4303b();
                    c4303b.f9014a = jSONObject2.optString("sdkId", "");
                    c4303b.f9015b = jSONObject2.optString("sdkVersion", "");
                    c4303b.f9016c = jSONObject2.optInt("crashLimit", -1);
                    c4303b.f9017d = jSONObject2.optInt("crashCount", 0);
                    c4303b.f9018e = jSONObject2.optInt(HiAnalyticsConstant.HaKey.BI_KEY_WAITTIME, 0);
                    c4303b.f9019f = jSONObject2.optLong("registerSerialNumber", 0L);
                    c4303b.f9020g = jSONObject2.optLong("startSerialNumber", 0L);
                    c4303b.f9021h = jSONObject2.optInt("restoreCount", 0);
                    c4303b.f9022i = jSONObject2.optInt("nextRestoreInterval", 0);
                    if (!TextUtils.isEmpty(c4303b.f9014a)) {
                        list.add(c4303b);
                    }
                }
            }
        } catch (JSONException e18) {
            e = e18;
            str2 = "CrashUtils";
            str3 = "load sdk json fail:";
            C4306b.m11319a(str2, str3, e);
            return true;
        } catch (Exception e19) {
            e = e19;
            str2 = "CrashUtils";
            str3 = "load sdk exception:";
            C4306b.m11319a(str2, str3, e);
            return true;
        }
        return true;
    }

    /* renamed from: c */
    private static String m11316c(Context context) {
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
    private static boolean m11313a(Context context) {
        return context.getPackageName().equalsIgnoreCase(m11314b(context));
    }
}
