package com.networkbench.agent.impl.p412j;

import android.text.TextUtils;
import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.harvest.InitUrlConnection;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29705p;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.Socket;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.j.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29471e {

    /* renamed from: a */
    public static final int f111274a = 1000;

    /* renamed from: b */
    public static final int f111275b = 1001;

    /* renamed from: c */
    public static final int f111276c = 1002;

    /* renamed from: d */
    private static String f111277d = null;

    /* renamed from: e */
    private static final int f111278e = 40026;

    /* renamed from: f */
    private static Socket f111279f;

    /* renamed from: a */
    public static void m118634a() throws IOException {
        Socket socket = f111279f;
        if (socket != null && socket.isConnected()) {
            f111279f.close();
        }
        f111279f = null;
    }

    /* renamed from: b */
    public static final void m118641b() throws Exception {
        Socket socketM118648d;
        if (TextUtils.isEmpty(f111277d) || (socketM118648d = m118648d()) == null) {
            return;
        }
        socketM118648d.setSoTimeout(20000);
    }

    /* renamed from: c */
    public static byte[] m118645c() throws Exception {
        Socket socket = f111279f;
        if (socket == null) {
            return C29682ag.m119610a(1002, 2);
        }
        if (socket.isClosed()) {
            C29705p.f112214B.mo117454a("client is closed and init Socket");
            return C29682ag.m119610a(1002, 2);
        }
        InterfaceC29242e interfaceC29242e = C29705p.f112214B;
        interfaceC29242e.mo117454a("begin read input Stream");
        DataInputStream dataInputStream = new DataInputStream(f111279f.getInputStream());
        byte[] bArr = new byte[2];
        interfaceC29242e.mo117454a("input Stream returnVal:" + dataInputStream.read(bArr));
        int iM119580a = C29682ag.m119580a(bArr);
        interfaceC29242e.mo117454a("input Stream len:" + iM119580a);
        if (iM119580a == 0) {
            interfaceC29242e.mo117460d("input Stream len is 0");
            return C29682ag.m119610a(1002, 2);
        }
        byte[] bArr2 = new byte[iM119580a];
        dataInputStream.read(bArr2);
        C29467a c29467aM118617a = C29467a.m118617a(bArr2[0]);
        byte[] bArr3 = {bArr2[1], bArr2[2]};
        int i11 = iM119580a - 3;
        byte[] bArrM118632d = new byte[i11];
        System.arraycopy(bArr2, 3, bArrM118632d, 0, i11);
        if (c29467aM118617a.m118620c() == 1) {
            bArrM118632d = C29469c.m118630b(bArrM118632d);
            if (bArrM118632d.length == 2 && C29682ag.m119580a(bArrM118632d) == 1001) {
                return bArrM118632d;
            }
        }
        if (c29467aM118617a.m118619b() == 1) {
            bArrM118632d = C29469c.m118632d(bArrM118632d);
        }
        byte[] bArr4 = new byte[bArrM118632d.length + 2];
        bArr4[0] = bArr3[0];
        bArr4[1] = bArr3[1];
        System.arraycopy(bArrM118632d, 0, bArr4, 2, bArrM118632d.length);
        return bArr4;
    }

    /* renamed from: d */
    private static final Socket m118648d() throws Exception {
        Socket socket = f111279f;
        if (socket == null || socket.isClosed()) {
            synchronized (C29471e.class) {
                try {
                    Socket socket2 = f111279f;
                    if (socket2 == null || socket2.isClosed()) {
                        f111279f = null;
                        f111279f = new Socket(f111277d, f111278e);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f111279f;
    }

    /* renamed from: e */
    private static byte[] m118650e(byte[] bArr) {
        if (bArr != null && bArr.length > 0) {
            try {
                InterfaceC29242e interfaceC29242e = C29705p.f112214B;
                interfaceC29242e.mo117454a("process byte arr--before compress!length is:" + bArr.length);
                byte[] bArrM118631c = C29469c.m118631c(bArr);
                interfaceC29242e.mo117454a("process byte arr--after compress! length is:" + bArrM118631c.length);
                return C29469c.m118628a(bArrM118631c);
            } catch (Throwable th2) {
                C29705p.f112214B.mo117461e("encrypt array data error!" + th2.toString());
            }
        }
        return bArr;
    }

    /* renamed from: a */
    public static void m118635a(String str) {
        f111277d = str;
    }

    /* renamed from: b */
    private static byte[] m118642b(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        byte[] bytes = zIsEmpty ? new byte[0] : str.getBytes();
        if (!zIsEmpty) {
            try {
                return C29469c.m118628a(bytes);
            } catch (Throwable th2) {
                C29705p.f112214B.mo117461e("encrypt array params error!" + th2.toString());
            }
        }
        return bytes;
    }

    /* renamed from: a */
    public static void m118636a(byte[] bArr) throws Exception {
        if (bArr != null) {
            m118637a(bArr, 0, bArr.length);
        }
    }

    /* renamed from: a */
    private static void m118637a(byte[] bArr, int i11, int i12) throws Exception {
        Socket socket;
        if (bArr == null || (socket = f111279f) == null) {
            return;
        }
        try {
            socket.sendUrgentData(255);
        } catch (Exception unused) {
            f111279f.close();
            m118641b();
        }
        if (i12 > 0 && i11 >= 0 && i11 < bArr.length) {
            DataOutputStream dataOutputStream = new DataOutputStream(f111279f.getOutputStream());
            dataOutputStream.write(bArr, i11, i12);
            dataOutputStream.flush();
        } else {
            throw new IndexOutOfBoundsException("my SocketProcess sendBytes Out of bounds: " + i11);
        }
    }

    /* renamed from: b */
    public static byte[] m118643b(byte[] bArr) {
        int length = bArr.length - 2;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 2, bArr2, 0, length);
        return bArr2;
    }

    /* renamed from: d */
    public static JSONObject m118649d(byte[] bArr) {
        try {
            return new JSONObject(new String(m118643b(bArr), "UTF-8"));
        } catch (UnsupportedEncodingException | JSONException unused) {
            return null;
        }
    }

    /* renamed from: d */
    private static String m118647d(String str) {
        return str + "&protocol=2&" + InitUrlConnection.X_APP_PROCESS + "=" + InitUrlConnection.isMainProcess();
    }

    /* renamed from: a */
    public static byte[] m118640a(byte[] bArr, int i11, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && bArr != null) {
            InterfaceC29242e interfaceC29242e = C29705p.f112214B;
            interfaceC29242e.mo117454a("methodtype:" + i11 + ", params:" + str + ", licenseKey:" + str2 + ", data_ver:" + str3);
            byte[] bArrM118650e = m118650e(bArr);
            byte[] bArrM118642b = m118642b(str);
            byte[] bArrM118646c = m118646c(str2);
            byte[] bArrM119643d = TextUtils.isEmpty(C29469c.m118626a()) ? new byte[8] : C29682ag.m119643d(C29469c.m118626a());
            interfaceC29242e.mo117454a("accessKey:" + C29469c.m118626a());
            byte[] bArrM119610a = C29682ag.m119610a(i11, 1);
            interfaceC29242e.mo117454a("method byte:" + ((int) bArrM119610a[0]) + ", methodtype:" + i11);
            byte[] bArrM118625a = new C29468b((byte) 1, (byte) 1, (byte) 0, bArrM118650e.length, bArrM118642b.length, bArrM118646c.length).m118625a();
            byte[] bArrM119611a = C29682ag.m119611a(str3, 4);
            interfaceC29242e.mo117454a("versionBytes:" + ((int) bArrM119611a[0]) + ((int) bArrM119611a[1]) + ((int) bArrM119611a[2]) + ((int) bArrM119611a[3]));
            int length = bArrM119611a.length + bArrM118625a.length + 1 + bArrM119643d.length + bArrM118646c.length + bArrM118642b.length + bArrM118650e.length;
            byte[] bArrM119610a2 = C29682ag.m119610a(length, 4);
            interfaceC29242e.mo117454a("lengthBytes:" + ((int) bArrM119610a2[0]) + ((int) bArrM119610a2[1]) + ((int) bArrM119610a2[2]) + ((int) bArrM119610a2[3]));
            byte[] bArr2 = new byte[bArrM119610a2.length + length];
            interfaceC29242e.mo117454a("total:" + length + ", len:" + bArrM119610a2.length);
            m118638a(bArrM119610a2, bArr2, 0);
            m118638a(bArrM119611a, bArr2, bArrM119610a2.length);
            m118638a(bArrM118625a, bArr2, bArrM119610a2.length + bArrM119611a.length);
            m118638a(bArrM119610a, bArr2, bArrM119610a2.length + bArrM118625a.length + bArrM119611a.length);
            m118638a(bArrM119643d, bArr2, bArrM119610a2.length + bArrM118625a.length + 1 + bArrM119611a.length);
            m118638a(bArrM118646c, bArr2, bArrM119610a2.length + bArrM118625a.length + 1 + bArrM119643d.length + bArrM119611a.length);
            m118638a(bArrM118642b, bArr2, bArrM119610a2.length + bArrM118625a.length + 1 + bArrM118646c.length + bArrM119643d.length + bArrM119611a.length);
            System.arraycopy(bArrM118650e, 0, bArr2, bArrM119610a2.length + bArrM119611a.length + bArrM118625a.length + 1 + bArrM119643d.length + bArrM118646c.length + bArrM118642b.length, bArrM118650e.length);
            return bArr2;
        }
        C29705p.f112214B.mo117454a("processByteArr param is error !");
        return null;
    }

    /* renamed from: c */
    private static byte[] m118646c(String str) {
        byte[] bArrM119643d = C29682ag.m119643d(str);
        try {
            bArrM119643d = C29469c.m118628a(bArrM119643d);
            C29705p.f112214B.mo117454a("licenseBytes:" + C29682ag.m119619b(C29469c.m118630b(bArrM119643d)) + ", len:" + bArrM119643d.length);
            return bArrM119643d;
        } catch (Throwable unused) {
            return bArrM119643d;
        }
    }

    /* renamed from: c */
    public static int m118644c(byte[] bArr) {
        byte b11 = bArr[0];
        if (b11 == 255 && bArr[1] == 255) {
            return -1;
        }
        return C29682ag.m119580a(b11, bArr[1]);
    }

    /* renamed from: a */
    private static void m118638a(byte[] bArr, byte[] bArr2, int i11) {
        if (bArr.length > bArr2.length) {
            return;
        }
        int length = bArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            bArr2[i12 + i11] = bArr[i12];
        }
    }

    /* renamed from: a */
    public static byte[] m118639a(byte[] bArr, int i11, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            str = str2 + str;
        }
        byte[] bArrM118640a = m118640a(bArr, i11, m118647d(str), C29705p.m119822v().m119823A(), NBSAgent.getSocketDataVersion());
        try {
            m118641b();
            m118636a(bArrM118640a);
            return m118645c();
        } catch (Exception unused) {
            return C29682ag.m119610a(1000, 2);
        }
    }
}
