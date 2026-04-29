package com.networkbench.agent.impl.plugin.p422g.p423a.p424a;

import com.alibaba.android.arouter.utils.C3734b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.IDN;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.plugin.g.a.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29605b {

    /* renamed from: a */
    public static a f111792a = a.NO_ERROR;

    /* renamed from: b */
    private static Map<Integer, String> f111793b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.agent.impl.plugin.g.a.a.b$a */
    public enum a {
        NO_ERROR(0),
        FORMAT_ERR(1),
        SERVER_FAIL(2),
        NX_DOMAIN(3),
        NO_IMP(4),
        REFUSED(5),
        YXDOMAIN(6),
        YXRRSET(7),
        NXRRSET(8),
        NOT_AUTH(9),
        NOT_ZONE(10),
        BADVERS_BADSIG(16),
        BADKEY(17),
        BADTIME(18),
        BADMODE(19),
        BADNAME(20),
        BADALG(21),
        BADTRUNC(22),
        BADCOOKIE(23);


        /* renamed from: t */
        private static final Map<Integer, a> f111813t = new HashMap(values().length);

        /* renamed from: u */
        private final byte f111815u;

        /* renamed from: a */
        public byte m119106a() {
            return this.f111815u;
        }

        static {
            for (a aVar : values()) {
                f111813t.put(Integer.valueOf(aVar.f111815u), aVar);
            }
        }

        /* renamed from: a */
        public static a m119105a(int i11) throws IllegalArgumentException {
            if (i11 < 0 || i11 > 65535) {
                throw new IllegalArgumentException();
            }
            return f111813t.get(Integer.valueOf(i11));
        }

        a(int i11) {
            this.f111815u = (byte) i11;
        }
    }

    /* renamed from: a */
    public static byte[] m119100a(String str, int i11) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort((short) i11);
            dataOutputStream.writeShort((short) 256);
            dataOutputStream.writeShort(1);
            dataOutputStream.writeShort(0);
            dataOutputStream.writeShort(0);
            dataOutputStream.writeShort(0);
            dataOutputStream.flush();
            m119103b(byteArrayOutputStream, str);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    /* renamed from: b */
    private static void m119103b(OutputStream outputStream, String str) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        m119099a(outputStream, str);
        dataOutputStream.writeShort(1);
        dataOutputStream.writeShort(1);
    }

    static {
        HashMap map = new HashMap();
        f111793b = map;
        map.put(1, "Format Error");
        f111793b.put(2, "Server Failure");
        f111793b.put(3, "Non-Existent Domain");
        f111793b.put(4, "Not Implemented");
        f111793b.put(5, "Query Refused");
        f111793b.put(6, "Name Exists when it should not");
        f111793b.put(7, "RR Set Exists when it should not");
        f111793b.put(8, "RR Set that should exist does not");
        f111793b.put(9, "Not Authorized");
        f111793b.put(10, "Name not contained in zone");
        f111793b.put(11, "Bad OPT Version");
        f111793b.put(16, "Bad OPT Version or TSIG Signature Failure");
        f111793b.put(17, "Key not recognized");
        f111793b.put(18, "Signature out of time window");
        f111793b.put(19, "Bad TKEY Mode");
        f111793b.put(20, "Duplicate key name");
        f111793b.put(21, "Algorithm not supported");
        f111793b.put(22, "Bad Truncation");
        f111793b.put(23, "Bad cookie");
    }

    /* renamed from: b */
    private static C29606c[] m119104b(DataInputStream dataInputStream, byte[] bArr, int i11) throws IOException {
        C29606c[] c29606cArr = new C29606c[i11];
        int i12 = 0;
        while (true) {
            int i13 = i11 - 1;
            if (i11 <= 0) {
                return c29606cArr;
            }
            c29606cArr[i12] = m119102b(dataInputStream, bArr);
            i12++;
            i11 = i13;
        }
    }

    /* renamed from: b */
    private static C29606c m119102b(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        String hostAddress;
        m119096a(dataInputStream, bArr);
        int unsignedShort = dataInputStream.readUnsignedShort();
        dataInputStream.readUnsignedShort();
        long unsignedShort2 = (dataInputStream.readUnsignedShort() << 16) + dataInputStream.readUnsignedShort();
        int unsignedShort3 = dataInputStream.readUnsignedShort();
        if (unsignedShort == 1) {
            byte[] bArr2 = new byte[4];
            dataInputStream.readFully(bArr2);
            hostAddress = InetAddress.getByAddress(bArr2).getHostAddress();
        } else if (unsignedShort != 5) {
            for (int i11 = 0; i11 < unsignedShort3; i11++) {
                dataInputStream.readByte();
            }
            hostAddress = null;
        } else {
            hostAddress = m119096a(dataInputStream, bArr);
        }
        if (hostAddress != null) {
            return new C29606c(hostAddress, unsignedShort, (int) unsignedShort2, System.currentTimeMillis() / 1000);
        }
        throw new UnknownHostException("no record");
    }

    /* renamed from: a */
    private static void m119099a(OutputStream outputStream, String str) throws IOException {
        for (String str2 : str.split("[.。．｡]")) {
            byte[] bytes = IDN.toASCII(str2).getBytes();
            outputStream.write(bytes.length);
            outputStream.write(bytes, 0, bytes.length);
        }
        outputStream.write(0);
    }

    /* renamed from: a */
    public static String m119095a(int i11) {
        return f111793b.get(Integer.valueOf(i11)) == null ? "" : f111793b.get(Integer.valueOf(i11));
    }

    /* renamed from: a */
    public static C29606c[] m119101a(byte[] bArr, int i11, String str) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
        int unsignedShort = dataInputStream.readUnsignedShort();
        if (unsignedShort == i11) {
            int unsignedShort2 = dataInputStream.readUnsignedShort();
            boolean z11 = ((unsignedShort2 >> 8) & 1) == 1;
            if (((unsignedShort2 >> 7) & 1) == 1 && z11) {
                f111792a = a.m119105a(unsignedShort2 & 15);
                int unsignedShort3 = dataInputStream.readUnsignedShort();
                int unsignedShort4 = dataInputStream.readUnsignedShort();
                dataInputStream.readUnsignedShort();
                dataInputStream.readUnsignedShort();
                m119098a(dataInputStream, bArr, unsignedShort3);
                return m119104b(dataInputStream, bArr, unsignedShort4);
            }
            throw new C29604a(str, "the dns server cant support recursion ");
        }
        throw new C29604a(str, "the answer id " + unsignedShort + " is not match " + i11);
    }

    /* renamed from: a */
    private static String m119096a(DataInputStream dataInputStream, byte[] bArr) throws IOException {
        int unsignedByte = dataInputStream.readUnsignedByte();
        if ((unsignedByte & 192) == 192) {
            int unsignedByte2 = ((unsignedByte & 63) << 8) + dataInputStream.readUnsignedByte();
            HashSet hashSet = new HashSet();
            hashSet.add(Integer.valueOf(unsignedByte2));
            return m119097a(bArr, unsignedByte2, (HashSet<Integer>) hashSet);
        }
        if (unsignedByte == 0) {
            return "";
        }
        byte[] bArr2 = new byte[unsignedByte];
        dataInputStream.readFully(bArr2);
        String unicode = IDN.toUnicode(new String(bArr2));
        String strM119096a = m119096a(dataInputStream, bArr);
        if (strM119096a.length() <= 0) {
            return unicode;
        }
        return unicode + C3734b.f7400h + strM119096a;
    }

    /* renamed from: a */
    private static String m119097a(byte[] bArr, int i11, HashSet<Integer> hashSet) throws IOException {
        int i12 = bArr[i11];
        int i13 = i12 & 255;
        if ((i12 & 192) == 192) {
            int i14 = ((i12 & 63) << 8) + (bArr[i11 + 1] & 255);
            if (!hashSet.contains(Integer.valueOf(i14))) {
                hashSet.add(Integer.valueOf(i14));
                return m119097a(bArr, i14, hashSet);
            }
            throw new C29604a("", "Cyclic offsets detected.");
        }
        if (i13 == 0) {
            return "";
        }
        int i15 = i11 + 1;
        String str = new String(bArr, i15, i13);
        String strM119097a = m119097a(bArr, i15 + i13, hashSet);
        if (strM119097a.length() <= 0) {
            return str;
        }
        return str + C3734b.f7400h + strM119097a;
    }

    /* renamed from: a */
    private static void m119098a(DataInputStream dataInputStream, byte[] bArr, int i11) throws IOException {
        while (true) {
            int i12 = i11 - 1;
            if (i11 <= 0) {
                return;
            }
            m119096a(dataInputStream, bArr);
            dataInputStream.readUnsignedShort();
            dataInputStream.readUnsignedShort();
            i11 = i12;
        }
    }
}
