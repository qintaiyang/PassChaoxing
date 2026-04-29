package cn.com.chinatelecom.account.api.p071d;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import com.xiaomi.mipush.sdk.Constants;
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
import uz.C40592d;

/* renamed from: cn.com.chinatelecom.account.api.d.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3249d {

    /* renamed from: a */
    private static final String f4147a = "cn.com.chinatelecom.account.api.d.d";

    /* renamed from: b */
    private static String f4148b = "";

    /* renamed from: c */
    private static final Pattern f4149c = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* renamed from: d */
    private static String f4150d = "";

    /* renamed from: a */
    public static String m5787a() {
        String string = UUID.randomUUID().toString();
        try {
            string = UUID.nameUUIDFromBytes((string + System.currentTimeMillis() + Math.random()).getBytes("utf8")).toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return !TextUtils.isEmpty(string) ? string.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "") : string;
    }

    /* renamed from: b */
    private static String m5792b(Context context, String str) throws ClassNotFoundException {
        try {
            Class<?> clsLoadClass = context.getClassLoader().loadClass(C3257l.m5871a(new byte[]{13, 2, 8, 30, 3, 5, 8, 66, 3, 31, 66, 28, 30, 3, 28, 9, 30, 24, 5, 9, 31}));
            return (String) clsLoadClass.getMethod(C40592d.f148095f, String.class).invoke(clsLoadClass, str);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: c */
    public static boolean m5796c() {
        String strM5871a = C3257l.m5871a(new byte[]{67, 31, 21, 31, 24, 9, 1, 67, 14, 5, 2, 67, 31, 25});
        String strM5871a2 = C3257l.m5871a(new byte[]{67, 31, 21, 31, 24, 9, 1, 67, 20, 14, 5, 2, 67, 31, 25});
        if (new File(strM5871a).exists() && m5798c(strM5871a)) {
            return true;
        }
        return new File(strM5871a2).exists() && m5798c(strM5871a2);
    }

    /* renamed from: d */
    public static boolean m5799d() throws SocketException {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        if (networkInterfaces == null) {
            return false;
        }
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            if (networkInterfaceNextElement.isUp() && !networkInterfaceNextElement.getInterfaceAddresses().isEmpty()) {
                String strM5871a = C3257l.m5871a(new byte[]{24, 25, 2, 92});
                String strM5871a2 = C3257l.m5871a(new byte[]{28, 28, 28, 92});
                if (strM5871a.equals(networkInterfaceNextElement.getName()) || strM5871a2.equals(networkInterfaceNextElement.getName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: h */
    private static boolean m5804h(Context context) throws Throwable {
        FileReader fileReader;
        Throwable th2;
        BufferedReader bufferedReader;
        try {
            String strM5871a = C3257l.m5871a(new byte[]{67, 28, 30, 3, 15, 67});
            String strM5871a2 = C3257l.m5871a(new byte[]{67, 1, 13, 28, 31});
            String strM5871a3 = C3257l.m5871a(new byte[]{15, 3, 1, 66, 31, 13, 25, 30, 5, 7, 66, 31, 25, 14, 31, 24, 30, 13, 24, 9});
            String strM5871a4 = C3257l.m5871a(new byte[]{52, 28, 3, 31, 9, 8, 46, 30, 5, 8, 11, 9, 66, 6, 13, 30});
            HashSet<String> hashSet = new HashSet();
            fileReader = new FileReader(strM5871a + Process.myPid() + strM5871a2);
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
                    } catch (Throwable th3) {
                        th2 = th3;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                        if (fileReader == null) {
                            throw th2;
                        }
                        try {
                            fileReader.close();
                            throw th2;
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            throw th2;
                        }
                    }
                }
                for (String str : hashSet) {
                    if (str.contains(strM5871a3)) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                        try {
                            fileReader.close();
                        } catch (Exception e14) {
                            e14.printStackTrace();
                        }
                        return true;
                    }
                    if (str.contains(strM5871a4)) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e15) {
                            e15.printStackTrace();
                        }
                        try {
                            fileReader.close();
                        } catch (Exception e16) {
                            e16.printStackTrace();
                        }
                        return true;
                    }
                }
                try {
                    bufferedReader.close();
                } catch (Exception e17) {
                    e17.printStackTrace();
                }
                try {
                    fileReader.close();
                    return false;
                } catch (Exception e18) {
                    e18.printStackTrace();
                    return false;
                }
            } catch (Throwable th4) {
                th2 = th4;
                bufferedReader = null;
            }
        } catch (Throwable th5) {
            fileReader = null;
            th2 = th5;
            bufferedReader = null;
        }
    }

    /* renamed from: a */
    public static String m5788a(Context context) throws NoSuchAlgorithmException {
        if (TextUtils.isEmpty(f4150d)) {
            String strM5801e = m5801e(context);
            f4150d = strM5801e;
            if (TextUtils.isEmpty(strM5801e)) {
                String strM5802f = m5802f(context);
                f4150d = strM5802f;
                m5789a(context, strM5802f);
            }
        }
        return f4150d;
    }

    /* renamed from: b */
    private static String m5793b(String str) throws NoSuchAlgorithmException {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i11 = 0;
            for (byte b11 : bArrDigest) {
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

    /* renamed from: c */
    public static boolean m5797c(Context context) {
        return m5803g(context) || m5804h(context) || m5805i(context);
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
    public static boolean m5800d(Context context) throws Throwable {
        FileReader fileReader;
        Throwable th2;
        BufferedReader bufferedReader;
        String line;
        try {
            String strM5871a = C3257l.m5871a(new byte[]{11, 3, 0, 8, 10, 5, 31, 4});
            String strM5871a2 = C3257l.m5871a(new byte[]{30, 3, 66, 4, 13, 30, 8, 27, 13, 30, 9});
            String strM5871a3 = C3257l.m5871a(new byte[]{30, 3, 66, 7, 9, 30, 2, 9, 0, 66, 29, 9, 1, 25});
            String strM5871a4 = C3257l.m5871a(new byte[]{11, 9, 2, 9, 30, 5, 15});
            String strM5871a5 = C3257l.m5871a(new byte[]{30, 3, 66, 28, 30, 3, 8, 25, 15, 24, 66, 8, 9, 26, 5, 15, 9});
            if (strM5871a.equals(m5792b(context, strM5871a2)) || "1".equals(m5792b(context, strM5871a3)) || strM5871a4.equals(m5792b(context, strM5871a5))) {
                return true;
            }
            String str = Build.BRAND;
            String str2 = Build.DEVICE;
            String str3 = Build.HARDWARE;
            String str4 = Build.MODEL;
            String str5 = Build.PRODUCT;
            String strM5871a6 = C3257l.m5871a(new byte[]{43, 9, 2, 21, 1, 3, 24, 5, 3, 2});
            String strM5871a7 = C3257l.m5871a(new byte[]{11, 9, 2, 9, 30, 5, 15});
            String strM5871a8 = C3257l.m5871a(new byte[]{31, 8, 7});
            if (!Build.MANUFACTURER.contains(strM5871a6) && !str2.startsWith(strM5871a7) && !str4.contains(strM5871a8) && str.compareTo(strM5871a7) != 0 && str2.compareTo(strM5871a7) != 0 && str4.compareTo(strM5871a8) != 0 && str5.compareTo(strM5871a8) != 0 && str3.compareTo(strM5871a) != 0) {
                String strM5871a9 = C3257l.m5871a(new byte[]{67, 28, 30, 3, 15, 67, 15, 28, 25, 5, 2, 10, 3});
                String strM5871a10 = C3257l.m5871a(new byte[]{43, 3, 0, 8, 10, 5, 31, 4});
                fileReader = new FileReader(strM5871a9);
                try {
                    bufferedReader = new BufferedReader(fileReader);
                    do {
                        try {
                            line = bufferedReader.readLine();
                            if (line == null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                                try {
                                    fileReader.close();
                                    return false;
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                    return false;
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
                            if (fileReader == null) {
                                throw th2;
                            }
                            try {
                                fileReader.close();
                                throw th2;
                            } catch (IOException e14) {
                                e14.printStackTrace();
                                throw th2;
                            }
                        }
                    } while (!line.contains(strM5871a10));
                    bufferedReader.close();
                    try {
                        fileReader.close();
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                    return true;
                } catch (Throwable th4) {
                    th2 = th4;
                    bufferedReader = null;
                }
            }
            return true;
        } catch (Throwable th5) {
            fileReader = null;
            th2 = th5;
            bufferedReader = null;
        }
    }

    /* renamed from: e */
    private static String m5801e(Context context) {
        return C3248c.m5786b(context, "key_d_i_u", "");
    }

    /* renamed from: f */
    private static String m5802f(Context context) throws NoSuchAlgorithmException {
        String strM5793b = m5793b(UUID.randomUUID().toString() + "default");
        return TextUtils.isEmpty(strM5793b) ? "default" : strM5793b;
    }

    /* renamed from: g */
    private static boolean m5803g(Context context) {
        String strM5871a = C3257l.m5871a(new byte[]{8, 9, 66, 30, 3, 14, 26, 66, 13, 2, 8, 30, 3, 5, 8, 66, 20, 28, 3, 31, 9, 8, 66, 5, 2, 31, 24, 13, 0, 0, 9, 30});
        String strM5871a2 = C3257l.m5871a(new byte[]{15, 3, 1, 66, 31, 13, 25, 30, 5, 7, 66, 31, 25, 14, 31, 24, 30, 13, 24, 9});
        boolean z11 = context.createPackageContext(strM5871a, 2) != null;
        boolean z12 = context.createPackageContext(strM5871a2, 2) != null;
        return z11 || z12;
    }

    /* renamed from: i */
    private static boolean m5805i(Context context) throws Exception {
        try {
            throw new Exception("we have exception");
        } catch (Exception e11) {
            String strM5871a = C3257l.m5871a(new byte[]{15, 3, 1, 66, 13, 2, 8, 30, 3, 5, 8, 66, 5, 2, 24, 9, 30, 2, 13, 0, 66, 3, 31, 66, 54, 21, 11, 3, 24, 9, 37, 2, 5, 24});
            String strM5871a2 = C3257l.m5871a(new byte[]{8, 9, 66, 30, 3, 14, 26, 66, 13, 2, 8, 30, 3, 5, 8, 66, 20, 28, 3, 31, 9, 8, 66, 52, 28, 3, 31, 9, 8, 46, 30, 5, 8, 11, 9});
            String strM5871a3 = C3257l.m5871a(new byte[]{8, 9, 66, 30, 3, 14, 26, 66, 13, 2, 8, 30, 3, 5, 8, 66, 20, 28, 3, 31, 9, 8, 66, 52, 28, 3, 31, 9, 8, 46, 30, 5, 8, 11, 9});
            String strM5871a4 = C3257l.m5871a(new byte[]{5, 2, 26, 3, 7, 9, 8});
            String strM5871a5 = C3257l.m5871a(new byte[]{1, 13, 5, 2});
            String strM5871a6 = C3257l.m5871a(new byte[]{4, 13, 2, 8, 0, 9, ISO7816.INS_CHANGE_REF_DATA, 3, 3, 7, 9, 8, ISO7816.INS_VERIFY_21, 9, 24, 4, 3, 8});
            String strM5871a7 = C3257l.m5871a(new byte[]{15, 3, 1, 66, 31, 13, 25, 30, 5, 7, 66, 31, 25, 14, 31, 24, 30, 13, 24, 9, 66, ISO7816.INS_VERIFY_21, 63, InterfaceC3877j.a.f7838j0, 94});
            int i11 = 0;
            for (StackTraceElement stackTraceElement : e11.getStackTrace()) {
                if (stackTraceElement.getClassName().equals(strM5871a) && (i11 = i11 + 1) == 2) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals(strM5871a7) && stackTraceElement.getMethodName().equals(strM5871a4)) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals(strM5871a2) && stackTraceElement.getMethodName().equals(strM5871a5)) {
                    return true;
                }
                if (stackTraceElement.getClassName().equals(strM5871a3) && stackTraceElement.getMethodName().equals(strM5871a6)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: a */
    private static void m5789a(Context context, String str) {
        if (TextUtils.isEmpty(str) || context == null) {
            return;
        }
        C3248c.m5781a(context, "key_d_i_u", str);
    }

    /* renamed from: b */
    public static StringBuffer m5794b() throws SocketException {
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
    private static boolean m5798c(String str) {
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
        } catch (Throwable th2) {
            if (processExec != null) {
                processExec.destroy();
            }
            throw th2;
        }
    }

    /* renamed from: a */
    public static boolean m5790a(Object obj, String str) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = obj.getClass().getDeclaredMethod(str, null);
        declaredMethod.setAccessible(true);
        return ((Boolean) declaredMethod.invoke(obj, null)).booleanValue();
    }

    /* renamed from: b */
    public static boolean m5795b(Context context) {
        String strM5871a = C3257l.m5871a(new byte[]{4, 24, 24, 28, 66, 28, 30, 3, 20, 21, ISO7816.INS_CHANGE_REF_DATA, 3, 31, 24});
        String strM5871a2 = C3257l.m5871a(new byte[]{4, 24, 24, 28, 66, 28, 30, 3, 20, 21, 60, 3, 30, 24});
        String property = System.getProperty(strM5871a);
        String property2 = System.getProperty(strM5871a2);
        if (property2 == null) {
            property2 = "-1";
        }
        return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
    }

    /* renamed from: a */
    public static boolean m5791a(String str) {
        return str != null && f4149c.matcher(str).matches();
    }
}
