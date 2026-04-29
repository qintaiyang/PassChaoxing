package com.chaoxing.mobile.intelligentclassroomfeitu.feituutils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.chaoxing.mobile.intelligentclassroomfeitu.DemoApplication;
import com.toofifi.mobile.utils.C30685a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16265b {

    /* renamed from: a */
    public static final String f58201a = "b";

    /* renamed from: b */
    public static final /* synthetic */ boolean f58202b = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.b$a */
    public class a extends TimerTask {
        final /* synthetic */ EditText val$view;

        public a(final EditText val$view) {
            this.val$view = val$view;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.val$view.getContext().getSystemService("input_method")).showSoftInput(this.val$view, 0);
            Log.e("test_input", "showSoftInput");
        }
    }

    /* renamed from: j */
    public static void m62930j(final EditText view) {
        view.setFocusableInTouchMode(true);
        view.setFocusable(true);
        view.setClickable(true);
        view.requestFocus();
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
        new Timer().schedule(new a(view), 500L);
    }

    /* renamed from: b */
    public static int m62922b() {
        return (Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(DemoApplication.m62543a().getApplicationContext())) ? 0 : 1;
    }

    /* renamed from: c */
    public static int m62923c() {
        try {
            if (new URL("http://www.baidu.com").openStream() == null) {
                return 1;
            }
            Log.e(f58201a, "checkNet() network is ok");
            return 0;
        } catch (Exception e11) {
            Log.e(f58201a, "checkNet() network is bad, catch Exception=" + e11);
            return 2;
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: d */
    public static int m62924d(Activity activity) {
        if (Build.VERSION.SDK_INT >= 23) {
            i = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0 ? 1 : 0;
            if (activity.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                i = 2;
            }
            Log.e(f58201a, "checkReadExternalPermission() rstCode=" + i);
        }
        return i;
    }

    /* renamed from: e */
    public static void m62925e(Context context, View view) {
        if (context == null || view == null) {
            return;
        }
        ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: f */
    public static String m62926f(int time) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+0"));
        return simpleDateFormat.format(Integer.valueOf(time));
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0041: MOVE (r1 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:64), block:B:11:0x0041 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m62927g(String propName) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        BufferedReader bufferedReader3 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + propName).getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (IOException e11) {
                        Log.e(f58201a, "Exception while closing InputStream", e11);
                        return line;
                    }
                } catch (IOException e12) {
                    e = e12;
                    Log.e(f58201a, "Unable to read sysprop " + propName, e);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e13) {
                            Log.e(f58201a, "Exception while closing InputStream", e13);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader3 = bufferedReader2;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                    } catch (IOException e14) {
                        Log.e(f58201a, "Exception while closing InputStream", e14);
                    }
                }
                throw th;
            }
        } catch (IOException e15) {
            e = e15;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader3 != null) {
            }
            throw th;
        }
    }

    /* renamed from: h */
    public static Map<String, String> m62928h(String URL) {
        HashMap map = new HashMap();
        String strM62921a = m62921a(URL);
        if (strM62921a != null) {
            for (String str : strM62921a.split("[&]")) {
                String[] strArrSplit = str.split("[=]");
                if (strArrSplit.length > 1) {
                    map.put(strArrSplit[0], strArrSplit[1]);
                } else {
                    String str2 = strArrSplit[0];
                    if (str2 != "") {
                        map.put(str2, "");
                    }
                }
            }
        }
        return map;
    }

    /* renamed from: i */
    public static String m62929i(Context context) {
        String str = f58201a;
        Log.e(str, "getWIFISSID() enter. who=" + C30685a.m124451u(2));
        int i11 = Build.VERSION.SDK_INT;
        String strReplace = null;
        if (i11 <= 26 || i11 == 28) {
            Log.e(str, "getWIFISSID() SDK_INT<=26 || SDK_INT==28, SDK_INT=" + i11);
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            WifiInfo connectionInfo = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            if (connectionInfo != null) {
                strReplace = connectionInfo.getSSID().replace("\"", "");
            }
        } else if (i11 == 27) {
            Log.e(str, "getWIFISSID() SDK_INT==27");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getExtraInfo() != null) {
                strReplace = activeNetworkInfo.getExtraInfo().replace("\"", "");
            }
        } else {
            Log.e(str, "getWIFISSID() SDK_INT(else)==" + i11);
            WifiManager wifiManager2 = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            WifiInfo connectionInfo2 = wifiManager2 != null ? wifiManager2.getConnectionInfo() : null;
            if (connectionInfo2 != null) {
                strReplace = connectionInfo2.getSSID();
            }
        }
        if (strReplace == null) {
            strReplace = "NULL";
        }
        Log.e(str, "getWIFISSID() exit, ssid=" + strReplace);
        return strReplace;
    }

    /* renamed from: a */
    public static String m62921a(String strURL) {
        String str;
        String strTrim = strURL.trim();
        String[] strArrSplit = strTrim.split("[?]");
        if (strTrim.length() > 1 && strArrSplit.length > 1 && (str = strArrSplit[1]) != null) {
            return str;
        }
        return null;
    }
}
