package cn.com.chinatelecom.account.api.p038d;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.baidu.platform.comapi.map.MapController;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.UUID;
import java.util.regex.Pattern;

/* renamed from: cn.com.chinatelecom.account.api.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2736d {

    /* renamed from: a */
    private static final String f2446a = "cn.com.chinatelecom.account.api.d.d";

    /* renamed from: b */
    private static String f2447b = "";

    /* renamed from: c */
    private static final Pattern f2448c = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* renamed from: d */
    private static String f2449d = "";

    /* renamed from: a */
    public static String m2496a() {
        String string = UUID.randomUUID().toString();
        try {
            string = UUID.nameUUIDFromBytes((string + System.currentTimeMillis() + Math.random()).getBytes("utf8")).toString();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return !TextUtils.isEmpty(string) ? string.replace("-", "") : string;
    }

    /* renamed from: b */
    private static String m2501b(Context context, String str) throws ClassNotFoundException {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass(C2744l.m2580a(new byte[]{13, 2, 8, 30, 3, 5, 8, 66, 3, 31, 66, 28, 30, 3, 28, 9, 30, 24, 5, 9, 31}));
            return (String) clsLoadClass.getMethod("get", String.class).invoke(clsLoadClass, str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static boolean m2505c() {
        String strM2580a = C2744l.m2580a(new byte[]{67, 31, 21, 31, 24, 9, 1, 67, 14, 5, 2, 67, 31, 25});
        String strM2580a2 = C2744l.m2580a(new byte[]{67, 31, 21, 31, 24, 9, 1, 67, 20, 14, 5, 2, 67, 31, 25});
        if (new File(strM2580a).exists() && m2507c(strM2580a)) {
            return true;
        }
        return new File(strM2580a2).exists() && m2507c(strM2580a2);
    }

    /* renamed from: d */
    public static boolean m2508d() throws SocketException {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        if (networkInterfaces == null) {
            return false;
        }
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.getInterfaceAddresses().isEmpty()) {
                String strM2580a = C2744l.m2580a(new byte[]{24, 25, 2, 92});
                String strM2580a2 = C2744l.m2580a(new byte[]{28, 28, 28, 92});
                if (strM2580a.equals(networkInterfaceNextElement.getName()) || strM2580a2.equals(networkInterfaceNextElement.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    private static boolean m2513h(Context context) throws Throwable {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        try {
            String strM2580a = C2744l.m2580a(new byte[]{67, 28, 30, 3, 15, 67});
            String strM2580a2 = C2744l.m2580a(new byte[]{67, 1, 13, 28, 31});
            String strM2580a3 = C2744l.m2580a(new byte[]{15, 3, 1, 66, 31, 13, 25, 30, 5, 7, 66, 31, 25, 14, 31, 24, 30, 13, 24, 9});
            String strM2580a4 = C2744l.m2580a(new byte[]{52, 28, 3, 31, 9, 8, 46, 30, 5, 8, JSONReader.f5906I, 9, 66, 6, 13, 30});
            HashSet<String> hashSet = new HashSet();
            fileReader = new FileReader(strM2580a + Process.myPid() + strM2580a2);
            try {
                bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.endsWith(".so") || line.endsWith(".jar")) {
                            hashSet.add(line.substring(line.lastIndexOf(" ") + 1));
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e10) {
                                e10.printStackTrace();
                            }
                        }
                        if (fileReader == null) {
                            throw th;
                        }
                        try {
                            fileReader.close();
                            throw th;
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            throw th;
                        }
                    }
                }
                for (String str : hashSet) {
                    if (str.contains(strM2580a3)) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                        try {
                            fileReader.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                        return true;
                    }
                    if (str.contains(strM2580a4)) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e14) {
                            e14.printStackTrace();
                        }
                        try {
                            fileReader.close();
                        } catch (Exception e15) {
                            e15.printStackTrace();
                        }
                        return true;
                    }
                }
                try {
                    bufferedReader.close();
                } catch (Exception e16) {
                    e16.printStackTrace();
                }
                try {
                    fileReader.close();
                    return false;
                } catch (Exception e17) {
                    e17.printStackTrace();
                    return false;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            fileReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    /* renamed from: a */
    public static String m2497a(Context context) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(f2449d)) {
            String strM2510e = m2510e(context);
            f2449d = strM2510e;
            if (TextUtils.isEmpty(strM2510e)) {
                String strM2511f = m2511f(context);
                f2449d = strM2511f;
                m2498a(context, strM2511f);
            }
        }
        return f2449d;
    }

    /* renamed from: b */
    private static String m2502b(String str) throws NoSuchAlgorithmException {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i9 = 0;
            for (byte b2 : bArrDigest) {
                int i10 = i9 + 1;
                cArr2[i9] = cArr[(b2 >>> 4) & 15];
                i9 += 2;
                cArr2[i10] = cArr[b2 & 15];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m2506c(Context context) {
        return m2512g(context) || m2513h(context) || m2514i(context);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e8, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e9, code lost:
    
        r13.printStackTrace();
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m2509d(Context context) throws Throwable {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        String line;
        try {
            String strM2580a = C2744l.m2580a(new byte[]{JSONReader.f5906I, 3, 0, 8, 10, 5, 31, 4});
            String strM2580a2 = C2744l.m2580a(new byte[]{30, 3, 66, 4, 13, 30, 8, 27, 13, 30, 9});
            String strM2580a3 = C2744l.m2580a(new byte[]{30, 3, 66, 7, 9, 30, 2, 9, 0, 66, 29, 9, 1, 25});
            String strM2580a4 = C2744l.m2580a(new byte[]{JSONReader.f5906I, 9, 2, 9, 30, 5, 15});
            String strM2580a5 = C2744l.m2580a(new byte[]{30, 3, 66, 28, 30, 3, 8, 25, 15, 24, 66, 8, 9, 26, 5, 15, 9});
            if (strM2580a.equals(m2501b(context, strM2580a2)) || "1".equals(m2501b(context, strM2580a3)) || strM2580a4.equals(m2501b(context, strM2580a5))) {
                return true;
            }
            String str = Build.BRAND;
            String str2 = Build.DEVICE;
            String str3 = Build.HARDWARE;
            String str4 = Build.MODEL;
            String str5 = Build.PRODUCT;
            String strM2580a6 = C2744l.m2580a(new byte[]{43, 9, 2, 21, 1, 3, 24, 5, 3, 2});
            String strM2580a7 = C2744l.m2580a(new byte[]{JSONReader.f5906I, 9, 2, 9, 30, 5, 15});
            String strM2580a8 = C2744l.m2580a(new byte[]{31, 8, 7});
            if (!Build.MANUFACTURER.contains(strM2580a6) && !str2.startsWith(strM2580a7) && !str4.contains(strM2580a8) && str.compareTo(strM2580a7) != 0 && str2.compareTo(strM2580a7) != 0 && str4.compareTo(strM2580a8) != 0 && str5.compareTo(strM2580a8) != 0 && str3.compareTo(strM2580a) != 0) {
                String strM2580a9 = C2744l.m2580a(new byte[]{67, 28, 30, 3, 15, 67, 15, 28, 25, 5, 2, 10, 3});
                String strM2580a10 = C2744l.m2580a(new byte[]{43, 3, 0, 8, 10, 5, 31, 4});
                fileReader = new FileReader(strM2580a9);
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    do {
                        try {
                            line = bufferedReader.readLine();
                            if (line == null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                                try {
                                    fileReader.close();
                                    return false;
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                    return false;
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
                            if (fileReader == null) {
                                throw th;
                            }
                            try {
                                fileReader.close();
                                throw th;
                            } catch (IOException e13) {
                                e13.printStackTrace();
                                throw th;
                            }
                        }
                    } while (!line.contains(strM2580a10));
                    bufferedReader.close();
                    try {
                        fileReader.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                    return true;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                }
            }
            return true;
        } catch (Throwable th4) {
            fileReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    /* renamed from: e */
    private static String m2510e(Context context) {
        return C2735c.m2495b(context, "key_d_i_u", "");
    }

    /* renamed from: f */
    private static String m2511f(Context context) throws NoSuchAlgorithmException {
        String strM2502b = m2502b(UUID.randomUUID().toString() + MapController.DEFAULT_LAYER_TAG);
        return TextUtils.isEmpty(strM2502b) ? MapController.DEFAULT_LAYER_TAG : strM2502b;
    }

    /* renamed from: g */
    private static boolean m2512g(Context context) {
        String strM2580a = C2744l.m2580a(new byte[]{8, 9, 66, 30, 3, 14, 26, 66, 13, 2, 8, 30, 3, 5, 8, 66, 20, 28, 3, 31, 9, 8, 66, 5, 2, 31, 24, 13, 0, 0, 9, 30});
        String strM2580a2 = C2744l.m2580a(new byte[]{15, 3, 1, 66, 31, 13, 25, 30, 5, 7, 66, 31, 25, 14, 31, 24, 30, 13, 24, 9});
        boolean z9 = context.createPackageContext(strM2580a, 2) != null;
        boolean z10 = context.createPackageContext(strM2580a2, 2) != null;
        return z9 || z10;
    }

    /* renamed from: i */
    private static boolean m2514i(Context context) throws Exception {
        try {
            throw new Exception("we have exception");
        } catch (Exception e10) {
            String strM2580a = C2744l.m2580a(new byte[]{15, 3, 1, 66, 13, 2, 8, 30, 3, 5, 8, 66, 5, 2, 24, 9, 30, 2, 13, 0, 66, 3, 31, 66, 54, 21, JSONReader.f5906I, 3, 24, 9, 37, 2, 5, 24});
            String strM2580a2 = C2744l.m2580a(new byte[]{8, 9, 66, 30, 3, 14, 26, 66, 13, 2, 8, 30, 3, 5, 8, 66, 20, 28, 3, 31, 9, 8, 66, 52, 28, 3, 31, 9, 8, 46, 30, 5, 8, JSONReader.f5906I, 9});
            String strM2580a3 = C2744l.m2580a(new byte[]{8, 9, 66, 30, 3, 14, 26, 66, 13, 2, 8, 30, 3, 5, 8, 66, 20, 28, 3, 31, 9, 8, 66, 52, 28, 3, 31, 9, 8, 46, 30, 5, 8, JSONReader.f5906I, 9});
            String strM2580a4 = C2744l.m2580a(new byte[]{5, 2, 26, 3, 7, 9, 8});
            String strM2580a5 = C2744l.m2580a(new byte[]{1, 13, 5, 2});
            String strM2580a6 = C2744l.m2580a(new byte[]{4, 13, 2, 8, 0, 9, 36, 3, 3, 7, 9, 8, 33, 9, 24, 4, 3, 8});
            String strM2580a7 = C2744l.m2580a(new byte[]{15, 3, 1, 66, 31, 13, 25, 30, 5, 7, 66, 31, 25, 14, 31, 24, 30, 13, 24, 9, 66, 33, InterfaceC3351j.a.f6103f0, InterfaceC3351j.a.f6111j0, 94});
            int i9 = 0;
            for (StackTraceElement stackTraceElement : e10.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(strM2580a) && (i9 = i9 + 1) == 2) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals(strM2580a7) && stackTraceElement.getMethodName().equals(strM2580a4)) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals(strM2580a2) && stackTraceElement.getMethodName().equals(strM2580a5)) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals(strM2580a3) && stackTraceElement.getMethodName().equals(strM2580a6)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    private static void m2498a(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        C2735c.m2490a(context, "key_d_i_u", str);
    }

    /* renamed from: b */
    public static StringBuffer m2503b() throws SocketException {
        StringBuffer stringBuffer = new StringBuffer();
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            String name = networkInterfaceNextElement.getName();
            if (name == null || (!name.contains("wlan") && !name.equals("eth0"))) {
                Enumeration<InetAddress> inetAddresses = networkInterfaceNextElement.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        String hostAddress = inetAddressNextElement.getHostAddress();
                        if (!TextUtils.isEmpty(hostAddress)) {
                            if (stringBuffer.length() > 0) {
                                stringBuffer.append(",");
                            }
                            stringBuffer.append(hostAddress);
                        }
                    }
                }
            }
        }
        return stringBuffer;
    }

    /* renamed from: c */
    private static boolean m2507c(String str) {
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec("ls -l " + str);
            String line = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine();
            if (line != null && line.length() >= 4) {
                char cCharAt = line.charAt(3);
                if (cCharAt == 's' || cCharAt == 'x') {
                    processExec.destroy();
                    return true;
                }
            }
            processExec.destroy();
            return false;
        } catch (Throwable th) {
            if (processExec != null) {
                processExec.destroy();
            }
            throw th;
        }
    }

    /* renamed from: a */
    public static boolean m2499a(Object obj, String str) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        declaredMethod.setAccessible(true);
        return ((Boolean) declaredMethod.invoke(obj, null)).booleanValue();
    }

    /* renamed from: b */
    public static boolean m2504b(Context context) {
        String strM2580a = C2744l.m2580a(new byte[]{4, 24, 24, 28, 66, 28, 30, 3, 20, 21, 36, 3, 31, 24});
        String strM2580a2 = C2744l.m2580a(new byte[]{4, 24, 24, 28, 66, 28, 30, 3, 20, 21, 60, 3, 30, 24});
        String property = System.getProperty(strM2580a);
        String property2 = System.getProperty(strM2580a2);
        if (property2 == null) {
            property2 = "-1";
        }
        return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
    }

    /* renamed from: a */
    public static boolean m2500a(String str) {
        return str != null && f2448c.matcher(str).matches();
    }
}
