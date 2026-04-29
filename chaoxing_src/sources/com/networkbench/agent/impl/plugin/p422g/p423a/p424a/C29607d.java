package com.networkbench.agent.impl.plugin.p422g.p423a.p424a;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.security.SecureRandom;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.g.a.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29607d {

    /* renamed from: b */
    private static final SecureRandom f111822b = new SecureRandom();

    /* renamed from: a */
    final InetAddress f111823a;

    /* renamed from: a */
    public C29606c[] m119109a(String str) throws Throwable {
        int iNextInt;
        SecureRandom secureRandom = f111822b;
        synchronized (secureRandom) {
            iNextInt = secureRandom.nextInt() & 255;
        }
        byte[] bArrM119108a = m119108a(C29605b.m119100a(str, iNextInt));
        if (bArrM119108a != null) {
            return C29605b.m119101a(bArrM119108a, iNextInt, str);
        }
        throw new C29604a(str, "cant get answer");
    }

    public C29607d(InetAddress inetAddress) {
        this.f111823a = inetAddress;
    }

    /* renamed from: a */
    private byte[] m119108a(byte[] bArr) throws Throwable {
        DatagramSocket datagramSocket = null;
        try {
            DatagramSocket datagramSocket2 = new DatagramSocket();
            try {
                DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length, this.f111823a, 53);
                datagramSocket2.setSoTimeout(3000);
                datagramSocket2.send(datagramPacket);
                DatagramPacket datagramPacket2 = new DatagramPacket(new byte[1500], 1500);
                datagramSocket2.receive(datagramPacket2);
                byte[] data = datagramPacket2.getData();
                datagramSocket2.close();
                return data;
            } catch (Throwable th2) {
                th = th2;
                datagramSocket = datagramSocket2;
                if (datagramSocket != null) {
                    datagramSocket.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
