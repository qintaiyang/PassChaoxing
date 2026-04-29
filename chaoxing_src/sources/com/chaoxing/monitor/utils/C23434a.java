package com.chaoxing.monitor.utils;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RequiresPermission;
import androidx.core.content.ContextCompat;
import com.chaoxing.mobile.chat.util.C10018h0;
import com.chaoxing.monitor.bean.DeviceInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import mm.C37784b;
import p050bq.C3011a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.monitor.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23434a {

    /* renamed from: a */
    public static String f86706a = "1.0.0";

    /* renamed from: b */
    public static DeviceInfo f86707b = new DeviceInfo();

    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m94058f(Context context) {
        ConnectivityManager connectivityManager;
        int i11 = 0;
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Exception e11) {
            e = e11;
        }
        if (connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null) {
            return 0;
        }
        NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
        if (networkInfo != null) {
            int i12 = networkInfo.isConnected() ? 1 : 0;
            try {
                NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
                return (networkInfo2 != null && networkInfo2.isConnected() && ContextCompat.checkSelfPermission(context, "android.permission.READ_PHONE_STATE") == 0) ? m94057e(context) : i12;
            } catch (Exception e12) {
                e = e12;
                i11 = i12;
            }
        }
        e.printStackTrace();
        return i11;
    }

    /* renamed from: a */
    public static byte[] m94053a(byte[] srcBytes) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(srcBytes);
            gZIPOutputStream.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static DeviceInfo m94054b() {
        DeviceInfo deviceInfo = new DeviceInfo();
        deviceInfo.setDid(f86707b.did);
        deviceInfo.setOs(f86707b.f86702os);
        deviceInfo.setDm(f86707b.f86699dm);
        deviceInfo.setRoot(f86707b.root);
        deviceInfo.setCpu("0");
        try {
            HashMap<String, Float> mapM94056d = m94056d(C3011a.f3257d);
            float fFloatValue = mapM94056d.get("totalMemory").floatValue();
            float fFloatValue2 = mapM94056d.get("freeMemory").floatValue();
            if (fFloatValue != 0.0f) {
                deviceInfo.setM(fFloatValue + "");
            }
            if (fFloatValue2 != 0.0f) {
                deviceInfo.setFs(fFloatValue2 + "");
            }
        } catch (Exception unused) {
            deviceInfo.setM("0");
            deviceInfo.setFs("0");
        }
        deviceInfo.setAid(m94058f(C3011a.f3257d));
        return deviceInfo;
    }

    /* renamed from: c */
    public static String m94055c() throws SocketException {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "0.0.0.0";
        } catch (SocketException e11) {
            e11.printStackTrace();
            return "0.0.0.0";
        }
    }

    /* renamed from: d */
    public static HashMap<String, Float> m94056d(Context context) {
        HashMap<String, Float> map = new HashMap<>();
        try {
            Runtime.getRuntime().maxMemory();
            map.put("totalMemory", Float.valueOf((float) ((Runtime.getRuntime().totalMemory() * 1.0d) / 1048576.0d)));
            map.put("freeMemory", Float.valueOf((float) ((Runtime.getRuntime().freeMemory() * 1.0d) / 1048576.0d)));
            return map;
        } catch (Exception e11) {
            e11.printStackTrace();
            return map;
        }
    }

    @RequiresPermission("android.permission.READ_PHONE_STATE")
    /* renamed from: e */
    public static int m94057e(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return 0;
        }
        switch (telephonyManager.getNetworkType()) {
        }
        return 0;
    }

    /* renamed from: g */
    public static int m94059g(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return 0;
        }
        String simOperator = telephonyManager.getSimOperator();
        if (simOperator.length() <= 0) {
            return 0;
        }
        if ("46000".equals(simOperator) || "46002".equals(simOperator) || "46004".equals(simOperator) || "46007".equals(simOperator)) {
            return 1;
        }
        if ("46001".equals(simOperator) || "46006".equals(simOperator) || "46009".equals(simOperator)) {
            return 2;
        }
        return ("46003".equals(simOperator) || "46005".equals(simOperator) || "46011".equals(simOperator)) ? 3 : 0;
    }

    /* renamed from: i */
    public static String m94061i(Application mApplication) {
        String string = mApplication.getSharedPreferences(C37784b.f139484a, 0).getString("uniqueId", "");
        return TextUtils.isEmpty(string) ? "" : string;
    }

    /* renamed from: j */
    public static void m94062j(Application application) {
        try {
            f86707b.setDid(m94061i(application));
            f86707b.setOs("android");
            f86707b.setDm(Build.MODEL);
            f86707b.setRoot(m94063k() ? 1 : 0);
            f86706a = application.getPackageManager().getPackageInfo(application.getPackageName(), 0).versionName;
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: k */
    public static boolean m94063k() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/", "/su/bin/"};
        for (int i11 = 0; i11 < 6; i11++) {
            try {
                String str = strArr[i11];
                File file = new File(str + C10018h0.f33502a);
                if (file.exists() && file.canExecute()) {
                    Log.i("ContentValues", "find su in : " + str);
                    return true;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: l */
    public static float m94064l() throws InterruptedException, NumberFormatException, IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile("/proc/stat", "r");
            String[] strArrSplit = randomAccessFile.readLine().split(" +");
            long j11 = Long.parseLong(strArrSplit[4]);
            long j12 = Long.parseLong(strArrSplit[2]) + Long.parseLong(strArrSplit[3]) + Long.parseLong(strArrSplit[5]) + Long.parseLong(strArrSplit[6]) + Long.parseLong(strArrSplit[7]) + Long.parseLong(strArrSplit[8]);
            try {
                Thread.sleep(360L);
            } catch (Exception unused) {
            }
            randomAccessFile.seek(0L);
            String line = randomAccessFile.readLine();
            randomAccessFile.close();
            String[] strArrSplit2 = line.split(" +");
            long j13 = Long.parseLong(strArrSplit2[4]);
            long j14 = Long.parseLong(strArrSplit2[2]) + Long.parseLong(strArrSplit2[3]) + Long.parseLong(strArrSplit2[5]) + Long.parseLong(strArrSplit2[6]) + Long.parseLong(strArrSplit2[7]) + Long.parseLong(strArrSplit2[8]);
            return (j14 - j12) / ((j14 + j13) - (j12 + j11));
        } catch (IOException e11) {
            e11.printStackTrace();
            return 0.0f;
        }
    }

    /* renamed from: m */
    public static byte[] m94065m(byte[] bytes) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bytes));
            byte[] bArr = new byte[2048];
            while (true) {
                int i11 = gZIPInputStream.read(bArr);
                if (i11 < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: h */
    public static String m94060h() {
        String str = "";
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            str = str + stackTraceElement.toString();
        }
        return str;
    }
}
