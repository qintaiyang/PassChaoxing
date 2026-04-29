package cn.com.chinatelecom.account.api.p023d;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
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
public class C2653d {

    /* renamed from: a */
    private static final String f2204a = "cn.com.chinatelecom.account.api.d.d";

    /* renamed from: b */
    private static String f2205b = "";

    /* renamed from: c */
    private static final Pattern f2206c = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* renamed from: d */
    private static String f2207d = "";

    /* renamed from: a */
    public static String m2191a() {
        String string = UUID.randomUUID().toString();
        try {
            string = UUID.nameUUIDFromBytes((string + System.currentTimeMillis() + Math.random()).getBytes("utf8")).toString();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return !TextUtils.isEmpty(string) ? string.replace("-", "") : string;
    }

    /* renamed from: b */
    private static String m2196b(Context context, String str) throws ClassNotFoundException {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass(C2661l.m2275a(new byte[]{13, 2, 8, 30, 3, 5, 8, 66, 3, 31, 66, 28, 30, 3, 28, 9, 30, 24, 5, 9, 31}));
            return (String) clsLoadClass.getMethod("get", String.class).invoke(clsLoadClass, str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static boolean m2200c() {
        String strM2275a = C2661l.m2275a(new byte[]{67, 31, 21, 31, 24, 9, 1, 67, 14, 5, 2, 67, 31, 25});
        String strM2275a2 = C2661l.m2275a(new byte[]{67, 31, 21, 31, 24, 9, 1, 67, 20, 14, 5, 2, 67, 31, 25});
        if (new File(strM2275a).exists() && m2202c(strM2275a)) {
            return true;
        }
        return new File(strM2275a2).exists() && m2202c(strM2275a2);
    }

    /* renamed from: d */
    public static boolean m2203d() throws SocketException {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        if (networkInterfaces == null) {
            return false;
        }
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.getInterfaceAddresses().isEmpty()) {
                String strM2275a = C2661l.m2275a(new byte[]{24, 25, 2, 92});
                String strM2275a2 = C2661l.m2275a(new byte[]{28, 28, 28, 92});
                if (strM2275a.equals(networkInterfaceNextElement.getName()) || strM2275a2.equals(networkInterfaceNextElement.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    private static boolean m2208h(Context context) throws Throwable {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        try {
            String strM2275a = C2661l.m2275a(new byte[]{67, 28, 30, 3, 15, 67});
            String strM2275a2 = C2661l.m2275a(new byte[]{67, 1, 13, 28, 31});
            String strM2275a3 = C2661l.m2275a(new byte[]{15, 3, 1, 66, 31, 13, 25, 30, 5, 7, 66, 31, 25, 14, 31, 24, 30, 13, 24, 9});
            String strM2275a4 = C2661l.m2275a(new byte[]{52, 28, 3, 31, 9, 8, 46, 30, 5, 8, 11, 9, 66, 6, 13, 30});
            HashSet<String> hashSet = new HashSet();
            fileReader = new FileReader(strM2275a + Process.myPid() + strM2275a2);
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
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        if (fileReader == null) {
                            throw th;
                        }
                        try {
                            fileReader.close();
                            throw th;
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            throw th;
                        }
                    }
                }
                for (String str : hashSet) {
                    if (str.contains(strM2275a3)) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        try {
                            fileReader.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                        return true;
                    }
                    if (str.contains(strM2275a4)) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                        try {
                            fileReader.close();
                        } catch (Exception e7) {
                            e7.printStackTrace();
                        }
                        return true;
                    }
                }
                try {
                    bufferedReader.close();
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
                try {
                    fileReader.close();
                    return false;
                } catch (Exception e10) {
                    e10.printStackTrace();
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
    public static String m2192a(Context context) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(f2207d)) {
            String strM2205e = m2205e(context);
            f2207d = strM2205e;
            if (TextUtils.isEmpty(strM2205e)) {
                String strM2206f = m2206f(context);
                f2207d = strM2206f;
                m2193a(context, strM2206f);
            }
        }
        return f2207d;
    }

    /* renamed from: b */
    private static String m2197b(String str) throws NoSuchAlgorithmException {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i2 = 0;
            for (byte b2 : bArrDigest) {
                int i3 = i2 + 1;
                cArr2[i2] = cArr[(b2 >>> 4) & 15];
                i2 += 2;
                cArr2[i3] = cArr[b2 & 15];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static boolean m2201c(Context context) {
        return m2207g(context) || m2208h(context) || m2209i(context);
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
    public static boolean m2204d(Context context) throws Throwable {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        String line;
        try {
            String strM2275a = C2661l.m2275a(new byte[]{11, 3, 0, 8, 10, 5, 31, 4});
            String strM2275a2 = C2661l.m2275a(new byte[]{30, 3, 66, 4, 13, 30, 8, 27, 13, 30, 9});
            String strM2275a3 = C2661l.m2275a(new byte[]{30, 3, 66, 7, 9, 30, 2, 9, 0, 66, 29, 9, 1, 25});
            String strM2275a4 = C2661l.m2275a(new byte[]{11, 9, 2, 9, 30, 5, 15});
            String strM2275a5 = C2661l.m2275a(new byte[]{30, 3, 66, 28, 30, 3, 8, 25, 15, 24, 66, 8, 9, 26, 5, 15, 9});
            if (strM2275a.equals(m2196b(context, strM2275a2)) || "1".equals(m2196b(context, strM2275a3)) || strM2275a4.equals(m2196b(context, strM2275a5))) {
                return true;
            }
            String str = Build.BRAND;
            String str2 = Build.DEVICE;
            String str3 = Build.HARDWARE;
            String str4 = Build.MODEL;
            String str5 = Build.PRODUCT;
            String strM2275a6 = C2661l.m2275a(new byte[]{43, 9, 2, 21, 1, 3, 24, 5, 3, 2});
            String strM2275a7 = C2661l.m2275a(new byte[]{11, 9, 2, 9, 30, 5, 15});
            String strM2275a8 = C2661l.m2275a(new byte[]{31, 8, 7});
            if (!Build.MANUFACTURER.contains(strM2275a6) && !str2.startsWith(strM2275a7) && !str4.contains(strM2275a8) && str.compareTo(strM2275a7) != 0 && str2.compareTo(strM2275a7) != 0 && str4.compareTo(strM2275a8) != 0 && str5.compareTo(strM2275a8) != 0 && str3.compareTo(strM2275a) != 0) {
                String strM2275a9 = C2661l.m2275a(new byte[]{67, 28, 30, 3, 15, 67, 15, 28, 25, 5, 2, 10, 3});
                String strM2275a10 = C2661l.m2275a(new byte[]{43, 3, 0, 8, 10, 5, 31, 4});
                fileReader = new FileReader(strM2275a9);
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    do {
                        try {
                            line = bufferedReader.readLine();
                            if (line == null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                                try {
                                    fileReader.close();
                                    return false;
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                    return false;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e4) {
                                    e4.printStackTrace();
                                }
                            }
                            if (fileReader == null) {
                                throw th;
                            }
                            try {
                                fileReader.close();
                                throw th;
                            } catch (IOException e5) {
                                e5.printStackTrace();
                                throw th;
                            }
                        }
                    } while (!line.contains(strM2275a10));
                    bufferedReader.close();
                    try {
                        fileReader.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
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
    private static String m2205e(Context context) {
        return C2652c.m2190b(context, "key_d_i_u", "");
    }

    /* renamed from: f */
    private static String m2206f(Context context) throws NoSuchAlgorithmException {
        String strM2197b = m2197b(UUID.randomUUID().toString() + "default");
        return TextUtils.isEmpty(strM2197b) ? "default" : strM2197b;
    }

    /* renamed from: g */
    private static boolean m2207g(Context context) {
        String strM2275a = C2661l.m2275a(new byte[]{8, 9, 66, 30, 3, 14, 26, 66, 13, 2, 8, 30, 3, 5, 8, 66, 20, 28, 3, 31, 9, 8, 66, 5, 2, 31, 24, 13, 0, 0, 9, 30});
        String strM2275a2 = C2661l.m2275a(new byte[]{15, 3, 1, 66, 31, 13, 25, 30, 5, 7, 66, 31, 25, 14, 31, 24, 30, 13, 24, 9});
        boolean z = context.createPackageContext(strM2275a, 2) != null;
        boolean z2 = context.createPackageContext(strM2275a2, 2) != null;
        return z || z2;
    }

    /* renamed from: i */
    private static boolean m2209i(Context context) throws Exception {
        try {
            throw new Exception("we have exception");
        } catch (Exception e2) {
            String strM2275a = C2661l.m2275a(new byte[]{15, 3, 1, 66, 13, 2, 8, 30, 3, 5, 8, 66, 5, 2, 24, 9, 30, 2, 13, 0, 66, 3, 31, 66, 54, 21, 11, 3, 24, 9, 37, 2, 5, 24});
            String strM2275a2 = C2661l.m2275a(new byte[]{8, 9, 66, 30, 3, 14, 26, 66, 13, 2, 8, 30, 3, 5, 8, 66, 20, 28, 3, 31, 9, 8, 66, 52, 28, 3, 31, 9, 8, 46, 30, 5, 8, 11, 9});
            String strM2275a3 = C2661l.m2275a(new byte[]{8, 9, 66, 30, 3, 14, 26, 66, 13, 2, 8, 30, 3, 5, 8, 66, 20, 28, 3, 31, 9, 8, 66, 52, 28, 3, 31, 9, 8, 46, 30, 5, 8, 11, 9});
            String strM2275a4 = C2661l.m2275a(new byte[]{5, 2, 26, 3, 7, 9, 8});
            String strM2275a5 = C2661l.m2275a(new byte[]{1, 13, 5, 2});
            String strM2275a6 = C2661l.m2275a(new byte[]{4, 13, 2, 8, 0, 9, 36, 3, 3, 7, 9, 8, 33, 9, 24, 4, 3, 8});
            String strM2275a7 = C2661l.m2275a(new byte[]{15, 3, 1, 66, 31, 13, 25, 30, 5, 7, 66, 31, 25, 14, 31, 24, 30, 13, 24, 9, 66, 33, 63, 72, 94});
            int i2 = 0;
            for (StackTraceElement stackTraceElement : e2.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(strM2275a) && (i2 = i2 + 1) == 2) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals(strM2275a7) && stackTraceElement.getMethodName().equals(strM2275a4)) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals(strM2275a2) && stackTraceElement.getMethodName().equals(strM2275a5)) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals(strM2275a3) && stackTraceElement.getMethodName().equals(strM2275a6)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    private static void m2193a(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        C2652c.m2185a(context, "key_d_i_u", str);
    }

    /* renamed from: b */
    public static StringBuffer m2198b() throws SocketException {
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
    private static boolean m2202c(String str) {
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
    public static boolean m2194a(Object obj, String str) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        declaredMethod.setAccessible(true);
        return ((Boolean) declaredMethod.invoke(obj, null)).booleanValue();
    }

    /* renamed from: b */
    public static boolean m2199b(Context context) {
        String strM2275a = C2661l.m2275a(new byte[]{4, 24, 24, 28, 66, 28, 30, 3, 20, 21, 36, 3, 31, 24});
        String strM2275a2 = C2661l.m2275a(new byte[]{4, 24, 24, 28, 66, 28, 30, 3, 20, 21, 60, 3, 30, 24});
        String property = System.getProperty(strM2275a);
        String property2 = System.getProperty(strM2275a2);
        if (property2 == null) {
            property2 = "-1";
        }
        return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
    }

    /* renamed from: a */
    public static boolean m2195a(String str) {
        return str != null && f2206c.matcher(str).matches();
    }
}
