package anet.channel.util;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.monitor.C2653b;
import anet.channel.monitor.NetworkSpeed;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.status.NetworkStatusHelper;
import com.ta.utdid2.device.UTDevice;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class Utils {
    private static final String TAG = "awcn.Utils";
    public static Context context;

    public static Object invokeStaticMethodThrowException(String str, String str2, Class<?>[] clsArr, Object... objArr) throws Exception {
        if (str != null && str2 != null) {
            Class<?> cls = Class.forName(str);
            Method declaredMethod = clsArr != null ? cls.getDeclaredMethod(str2, clsArr) : cls.getDeclaredMethod(str2, null);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
                return objArr != null ? declaredMethod.invoke(cls, objArr) : declaredMethod.invoke(cls, null);
            }
        }
        return null;
    }

    public static Context getAppContext() {
        Context context2 = context;
        if (context2 != null) {
            return context2;
        }
        synchronized (Utils.class) {
            Context context3 = context;
            if (context3 != null) {
                return context3;
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(cls, null);
                context = (Context) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
            } catch (Exception e11) {
                ALog.m2656w(TAG, "getAppContext", null, e11, new Object[0]);
            }
            return context;
        }
    }

    public static String getMainProcessName(Context context2) {
        if (context2 == null) {
            return "";
        }
        try {
            return context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).applicationInfo.processName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getProcessName(Context context2, int i11) {
        String str = "";
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context2.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null || runningAppProcesses.size() <= 0) {
                AppMonitor.getInstance().commitStat(new ExceptionStatistic(ErrorConstant.ERROR_GET_PROCESS_NULL, ErrorConstant.formatMsg(ErrorConstant.ERROR_GET_PROCESS_NULL, "BuildVersion=" + String.valueOf(Build.VERSION.SDK_INT)), "rt"));
            } else {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (it.hasNext()) {
                        ActivityManager.RunningAppProcessInfo next = it.next();
                        if (next.pid == i11) {
                            str = next.processName;
                            break;
                        }
                    }
                }
            }
            break;
        } catch (Exception e11) {
            AppMonitor.getInstance().commitStat(new ExceptionStatistic(ErrorConstant.ERROR_GET_PROCESS_NULL, e11.toString(), "rt"));
        }
        return TextUtils.isEmpty(str) ? getProcessNameNew(i11) : str;
    }

    private static String getProcessNameNew(int i11) throws Throwable {
        BufferedReader bufferedReader;
        OutputStream outputStream;
        DataOutputStream dataOutputStream;
        Process processExec;
        String str = "ps  |  grep  " + i11;
        try {
            try {
                processExec = Runtime.getRuntime().exec("sh");
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                dataOutputStream = new DataOutputStream(processExec.getOutputStream());
                try {
                    dataOutputStream.writeBytes(str + "  &\n");
                    dataOutputStream.flush();
                    dataOutputStream.writeBytes("exit\n");
                    processExec.waitFor();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            try {
                                bufferedReader.close();
                                dataOutputStream.close();
                                return "";
                            } catch (IOException e11) {
                                ALog.m2653e(TAG, "getProcessNameNew ", null, e11, new Object[0]);
                                return "";
                            }
                        }
                        String[] strArrSplit = line.replaceAll("\\s+", "  ").split("  ");
                        if (strArrSplit.length >= 9 && !TextUtils.isEmpty(strArrSplit[1]) && strArrSplit[1].trim().equals(String.valueOf(i11))) {
                            String str2 = strArrSplit[8];
                            try {
                                bufferedReader.close();
                                dataOutputStream.close();
                                return str2;
                            } catch (IOException e12) {
                                ALog.m2653e(TAG, "getProcessNameNew ", null, e12, new Object[0]);
                                return str2;
                            }
                        }
                    }
                } catch (Exception e13) {
                    e = e13;
                    ALog.m2653e(TAG, "getProcessNameNew ", null, e, new Object[0]);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e14) {
                            ALog.m2653e(TAG, "getProcessNameNew ", null, e14, new Object[0]);
                            return "";
                        }
                    }
                    if (dataOutputStream == null) {
                        return "";
                    }
                    dataOutputStream.close();
                    return "";
                }
            } catch (Exception e15) {
                e = e15;
                dataOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e16) {
                        ALog.m2653e(TAG, "getProcessNameNew ", null, e16, new Object[0]);
                        throw th;
                    }
                }
                if (outputStream != null) {
                    outputStream.close();
                }
                throw th;
            }
        } catch (Exception e17) {
            e = e17;
            bufferedReader = null;
            dataOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
            outputStream = null;
        }
    }

    public static String getStackMsg(Throwable th2) {
        StringBuffer stringBuffer = new StringBuffer();
        try {
            StackTraceElement[] stackTrace = th2.getStackTrace();
            if (stackTrace != null && stackTrace.length > 0) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    stringBuffer.append(stackTraceElement.toString() + "\n");
                }
            }
        } catch (Exception e11) {
            ALog.m2653e(TAG, "getStackMsg", null, e11, new Object[0]);
        }
        return stringBuffer.toString();
    }

    public static String getDeviceId(Context context2) {
        return UTDevice.getUtdid(context2);
    }

    public static float getNetworkTimeFactor() {
        float f11;
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        if (status != NetworkStatusHelper.NetworkStatus.G4 && status != NetworkStatusHelper.NetworkStatus.WIFI) {
            f11 = 1.0f;
        } else {
            f11 = 0.8f;
        }
        if (C2653b.m2465a().m2471b() == NetworkSpeed.Fast.getCode()) {
            return f11 * 0.75f;
        }
        return f11;
    }
}
