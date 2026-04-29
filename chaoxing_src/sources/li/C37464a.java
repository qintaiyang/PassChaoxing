package li;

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
/* renamed from: li.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public final class C37464a {

    /* renamed from: a */
    public static final String f138311a = "((\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3})";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: li.a$b */
    public static final class b {

        /* renamed from: a */
        public final String f138312a;

        /* renamed from: b */
        public final String f138313b;

        public b(String ip2, String mask) {
            this.f138312a = ip2;
            this.f138313b = mask;
        }

        /* renamed from: c */
        public String m153945c() {
            return this.f138312a;
        }

        /* renamed from: d */
        public String m153946d() {
            return this.f138313b;
        }
    }

    /* renamed from: a */
    public static String m153936a(int length) {
        int i11 = (-1) << (32 - length);
        int[] iArr = new int[4];
        for (int i12 = 0; i12 < 4; i12++) {
            iArr[3 - i12] = (i11 >> (i12 * 8)) & 255;
        }
        return iArr[0] + C3734b.f7400h + iArr[1] + C3734b.f7400h + iArr[2] + C3734b.f7400h + iArr[3];
    }

    /* renamed from: d */
    public static List<b> m153939d() throws SocketException {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                List<InterfaceAddress> interfaceAddresses = networkInterfaces.nextElement().getInterfaceAddresses();
                if (interfaceAddresses != null && !interfaceAddresses.isEmpty()) {
                    for (InterfaceAddress interfaceAddress : interfaceAddresses) {
                        InetAddress address = interfaceAddress.getAddress();
                        if (!address.isLoopbackAddress() && !address.getHostAddress().contains(Constants.COLON_SEPARATOR) && !(address instanceof Inet6Address)) {
                            arrayList.add(new b(address.getHostAddress(), m153936a(interfaceAddress.getNetworkPrefixLength())));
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
    public static byte[] m153940e(String ipOrMask) {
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

    public C37464a() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: b */
    public static boolean m153937b(String ip1, String ip2, String mask) {
        if (!TextUtils.isEmpty(ip1) && !TextUtils.isEmpty(ip2) && !TextUtils.isEmpty(mask)) {
            String strTrim = ip1.trim();
            String strTrim2 = ip2.trim();
            String strTrim3 = mask.trim();
            if (m153942g(strTrim) && m153942g(strTrim2)) {
                int iM153941f = m153941f(strTrim);
                int iM153941f2 = m153941f(strTrim2);
                int iM153941f3 = m153941f(strTrim3);
                if ((iM153941f & iM153941f3) == (iM153941f2 & iM153941f3)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m153938c(String ip2) {
        if (TextUtils.isEmpty(ip2)) {
            return false;
        }
        String strTrim = ip2.trim();
        if (!m153942g(strTrim)) {
            return false;
        }
        for (b bVar : m153939d()) {
            if (m153937b(strTrim, bVar.f138312a, bVar.f138313b)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public static int m153941f(String ipOrMask) {
        byte[] bArrM153940e = m153940e(ipOrMask);
        return ((bArrM153940e[0] << 24) & (-16777216)) | (bArrM153940e[3] & 255) | ((bArrM153940e[2] << 8) & 65280) | ((bArrM153940e[1] << 16) & 16711680);
    }

    /* renamed from: g */
    public static boolean m153942g(String ip2) {
        if (TextUtils.isEmpty(ip2)) {
            return false;
        }
        return Pattern.matches("((\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])(\\.(\\d|[1-9]\\d|1\\d{2}|2[0-4]\\d|25[0-5])){3})", ip2.trim());
    }
}
