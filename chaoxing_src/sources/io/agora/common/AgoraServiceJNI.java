package io.agora.common;

import com.xiaomi.mipush.sdk.Constants;
import io.agora.rtm.internal.RtmSdkContext;
import java.io.UnsupportedEncodingException;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class AgoraServiceJNI {
    private static final String TAG = "AgoraServiceJNI";
    private static boolean isNativeInitialized;

    public static native long createRtmService(String str, String str2, String str3, String str4, String str5, String str6, String str7);

    public static native void deleteCharArray(long j11);

    public static final native void deleteLongLongPointer(long j11);

    public static native void deletePointerArray(long j11);

    public static native void deleteRtmService(long j11);

    public static final native long dereferenceLongLongPointer(long j11);

    public static native Byte getCharArrayElement(long j11, int i11);

    public static native long getPointerArrayElement(long j11, int i11);

    private static native int nativeClassDestroy();

    private static native int nativeClassInit();

    public static native String nativeGetSdkVersion();

    public static native int nativeLog(int i11, String str);

    public static native long newCharArray(int i11);

    public static final native long newLongLongPointer();

    public static native long newPointerArray(int i11);

    public static native void setCharArrayElement(long j11, int i11, byte b11);

    public static native void setPointerArrayElement(long j11, int i11, long j12);

    public static boolean ensureNativeInitialized() {
        if (!isNativeInitialized) {
            System.loadLibrary(RtmSdkContext.getLibraryName());
            isNativeInitialized = nativeClassInit() == 0;
        }
        return isNativeInitialized;
    }

    public static byte[] stringToUtf8(String str) {
        if (str == null) {
            return null;
        }
        try {
            return str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e11) {
            Logging.m137341e(TAG, "failed to encode string to UTF-8: " + e11.getMessage());
            return null;
        }
    }

    public static String utf8ToString(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            Logging.m137341e(TAG, "failed to construct a string from UTF-8: " + e11.getMessage());
            return null;
        }
    }

    static {
        ensureNativeInitialized();
    }

    public static String getLocalHost() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (!networkInterface.getName().startsWith("usb")) {
                    Iterator it = Collections.list(networkInterface.getInetAddresses()).iterator();
                    while (it.hasNext()) {
                        String strInetAddressToIpAddress = inetAddressToIpAddress((InetAddress) it.next());
                        if (strInetAddressToIpAddress != null && !strInetAddressToIpAddress.isEmpty()) {
                            return strInetAddressToIpAddress;
                        }
                    }
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String[] getLocalHostList() {
        try {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            ArrayList arrayList = new ArrayList();
            for (NetworkInterface networkInterface : list) {
                if (!networkInterface.getName().startsWith("usb")) {
                    Iterator it = Collections.list(networkInterface.getInetAddresses()).iterator();
                    while (it.hasNext()) {
                        String strInetAddressToIpAddress = inetAddressToIpAddress((InetAddress) it.next());
                        if (strInetAddressToIpAddress != null) {
                            arrayList.add(strInetAddressToIpAddress);
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                String[] strArr = new String[arrayList.size()];
                Iterator it2 = arrayList.iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    strArr[i11] = (String) it2.next();
                    i11++;
                }
                return strArr;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String getRandomUUID() {
        return UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toUpperCase();
    }

    private static String inetAddressToIpAddress(InetAddress inetAddress) {
        if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
            return ((Inet4Address) inetAddress).getHostAddress();
        }
        return null;
    }
}
