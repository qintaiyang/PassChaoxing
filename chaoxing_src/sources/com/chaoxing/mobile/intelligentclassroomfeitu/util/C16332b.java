package com.chaoxing.mobile.intelligentclassroomfeitu.util;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.util.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C16332b {

    /* renamed from: a */
    public static final String f58354a = "((\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3})";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.util.b$b */
    public static final class b {

        /* renamed from: a */
        public final String f58355a;

        /* renamed from: b */
        public final String f58356b;

        public b(String ip2, String mask) {
            this.f58355a = ip2;
            this.f58356b = mask;
        }

        /* renamed from: c */
        public String m63102c() {
            return this.f58355a;
        }

        /* renamed from: d */
        public String m63103d() {
            return this.f58356b;
        }
    }

    /* renamed from: a */
    public static String m63093a(int length) {
        int i11 = (-1) << (32 - length);
        int[] iArr = new int[4];
        for (int i12 = 0; i12 < 4; i12++) {
            iArr[3 - i12] = (i11 >> (i12 * 8)) & 255;
        }
        return iArr[0] + C3734b.f7400h + iArr[1] + C3734b.f7400h + iArr[2] + C3734b.f7400h + iArr[3];
    }

    /* renamed from: d */
    public static List<b> m63096d() throws SocketException {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                List<InterfaceAddress> interfaceAddresses = networkInterfaces.nextElement().getInterfaceAddresses();
                if (interfaceAddresses != null && !interfaceAddresses.isEmpty()) {
                    for (InterfaceAddress interfaceAddress : interfaceAddresses) {
                        InetAddress address = interfaceAddress.getAddress();
                        if (!address.isLoopbackAddress() && !address.getHostAddress().contains(Constants.COLON_SEPARATOR) && !(address instanceof Inet6Address)) {
                            arrayList.add(new b(address.getHostAddress(), m63093a(interfaceAddress.getNetworkPrefixLength())));
                        }
                    }
                }
            }
        } catch (SocketException e11) {
            e11.printStackTrace();
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: e */
    public static byte[] m63097e(String ipOrMask) {
        try {
            String[] strArrSplit = ipOrMask.split("\\.");
            int length = strArrSplit.length;
            byte[] bArr = new byte[length];
            for (int i11 = 0; i11 < length; i11++) {
                bArr[i11] = (byte) (Integer.parseInt(strArrSplit[i11]) & 255);
            }
            return bArr;
        } catch (Exception e11) {
            e11.printStackTrace();
            return new byte[4];
        }
    }

    public C16332b() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public static boolean m63094b(String ip1, String ip2, String mask) {
        if (!TextUtils.isEmpty(ip1) && !TextUtils.isEmpty(ip2) && !TextUtils.isEmpty(mask)) {
            String strTrim = ip1.trim();
            String strTrim2 = ip2.trim();
            String strTrim3 = mask.trim();
            if (m63099g(strTrim) && m63099g(strTrim2)) {
                int iM63098f = m63098f(strTrim);
                int iM63098f2 = m63098f(strTrim2);
                int iM63098f3 = m63098f(strTrim3);
                if ((iM63098f & iM63098f3) == (iM63098f2 & iM63098f3)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m63095c(String ip2) {
        if (TextUtils.isEmpty(ip2)) {
            return false;
        }
        String strTrim = ip2.trim();
        if (!m63099g(strTrim)) {
            return false;
        }
        for (b bVar : m63096d()) {
            if (m63094b(strTrim, bVar.f58355a, bVar.f58356b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static int m63098f(String ipOrMask) {
        byte[] bArrM63097e = m63097e(ipOrMask);
        return ((bArrM63097e[0] << 24) & (-16777216)) | (bArrM63097e[3] & 255) | ((bArrM63097e[2] << 8) & 65280) | ((bArrM63097e[1] << 16) & 16711680);
    }

    /* renamed from: g */
    public static boolean m63099g(String ip2) {
        if (TextUtils.isEmpty(ip2)) {
            return false;
        }
        return Pattern.matches("((\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3})", ip2.trim());
    }
}
