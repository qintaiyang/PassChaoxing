package cn.fly.commons.p031cc;

import android.location.GnssStatus;
import android.os.Build;
import android.text.TextUtils;
import cn.bingoogolapple.swipebacklayout.C2623d;
import cn.fly.commons.C2787m;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.Data;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: cn.fly.commons.cc.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2764q implements InterfaceC2766s<C2764q> {
    /* renamed from: b */
    public String m3109b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(b2)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static void m3101a(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* renamed from: c */
    public byte[] m3111c(String str, String str2, byte[] bArr, byte[] bArr2) throws Throwable {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr, 0, bArr3, 0, Math.min(bArr.length, 16));
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr3, C2787m.m3318a("003Xhfikgn"));
        Cipher cipher = Data.getCipher(str, str2);
        cipher.init(2, secretKeySpec);
        return cipher.doFinal(bArr2);
    }

    /* renamed from: a */
    public String m3105a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr, 0, bArr.length);
            String strM3104a = m3104a(byteArrayInputStream);
            byteArrayInputStream.close();
            return strM3104a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public byte[] m3110b(String str, String str2, byte[] bArr, byte[] bArr2) throws Throwable {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr, 0, bArr3, 0, Math.min(bArr.length, 16));
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr3, C2787m.m3318a("003Rhfikgn"));
        Cipher cipher = Data.getCipher(str, str2);
        cipher.init(2, secretKeySpec);
        byte[] bArr4 = new byte[cipher.getOutputSize(bArr2.length)];
        cipher.doFinal(bArr4, cipher.update(bArr2, 0, bArr2.length, bArr4, 0));
        return bArr4;
    }

    /* renamed from: a */
    public String m3104a(InputStream inputStream) {
        byte[] bArrDigest = null;
        if (inputStream == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[1024];
            MessageDigest messageDigest = MessageDigest.getInstance(C2787m.m3318a("003Mjehnjk"));
            int i2 = inputStream.read(bArr);
            while (i2 != -1) {
                messageDigest.update(bArr, 0, i2);
                i2 = inputStream.read(bArr);
            }
            bArrDigest = messageDigest.digest();
        } catch (Throwable unused) {
        }
        return m3109b(bArrDigest);
    }

    /* renamed from: a */
    public ArrayList<HashMap<String, String>> m3106a(ArrayList<HashMap<String, String>> arrayList, ArrayList<HashMap<String, String>> arrayList2, String str) {
        ArrayList<HashMap<String, String>> arrayList3 = new ArrayList<>();
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            HashMap<String, String> next = it.next();
            String str2 = next.get(str);
            if (!TextUtils.isEmpty(str2)) {
                Iterator<HashMap<String, String>> it2 = arrayList2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (str2.equals(it2.next().get(str))) {
                            break;
                        }
                    } else {
                        arrayList3.add(next);
                        break;
                    }
                }
            }
        }
        return arrayList3;
    }

    /* renamed from: a */
    public byte[] m3108a(String str, String str2, byte[] bArr, byte[] bArr2) throws Throwable {
        if (bArr == null || bArr2 == null) {
            return null;
        }
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr, 0, bArr3, 0, Math.min(bArr.length, 16));
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr3, C2787m.m3318a("003=hfikgn"));
        Cipher cipher = Data.getCipher(str, str2);
        cipher.init(1, secretKeySpec);
        byte[] bArr4 = new byte[cipher.getOutputSize(bArr2.length)];
        cipher.doFinal(bArr4, cipher.update(bArr2, 0, bArr2.length, bArr4, 0));
        return bArr4;
    }

    /* renamed from: a */
    public byte[] m3107a(int i2, byte[] bArr, BigInteger bigInteger, BigInteger bigInteger2) throws Throwable {
        Throwable th;
        int i3 = i2 / 8;
        int i4 = i3 - 11;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = null;
        try {
            DataOutputStream dataOutputStream2 = new DataOutputStream(byteArrayOutputStream);
            int i5 = 0;
            while (bArr.length > i5) {
                try {
                    int iMin = Math.min(bArr.length - i5, i4);
                    byte[] bArr2 = bArr;
                    BigInteger bigInteger3 = bigInteger;
                    BigInteger bigInteger4 = bigInteger2;
                    byte[] bArrM3103a = m3103a(bArr2, i5, iMin, bigInteger3, bigInteger4, i3);
                    dataOutputStream2.writeInt(bArrM3103a.length);
                    dataOutputStream2.write(bArrM3103a);
                    i5 += iMin;
                    bArr = bArr2;
                    bigInteger = bigInteger3;
                    bigInteger2 = bigInteger4;
                } catch (Throwable th2) {
                    th = th2;
                    dataOutputStream = dataOutputStream2;
                    m3101a(dataOutputStream);
                    throw th;
                }
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            m3101a(dataOutputStream2);
            return byteArray;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    private byte[] m3103a(byte[] bArr, int i2, int i3, BigInteger bigInteger, BigInteger bigInteger2, int i4) throws Throwable {
        if (bArr.length != i3 || i2 != 0) {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i2, bArr2, 0, i3);
            bArr = bArr2;
        }
        BigInteger bigInteger3 = new BigInteger(m3102a(bArr, i4));
        if (bigInteger3.compareTo(bigInteger2) <= 0) {
            return bigInteger3.modPow(bigInteger, bigInteger2).toByteArray();
        }
        throw new Throwable("the message must be smaller than the modulue");
    }

    /* renamed from: a */
    private byte[] m3102a(byte[] bArr, int i2) throws Throwable {
        if (bArr.length <= i2 - 1) {
            byte[] bArr2 = new byte[i2];
            bArr2[0] = 1;
            int length = bArr.length;
            bArr2[1] = (byte) (length >> 24);
            bArr2[2] = (byte) (length >> 16);
            bArr2[3] = (byte) (length >> 8);
            bArr2[4] = (byte) length;
            System.arraycopy(bArr, 0, bArr2, i2 - length, length);
            return bArr2;
        }
        throw new Throwable("Message too large");
    }

    @Override // cn.fly.commons.p031cc.InterfaceC2766s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3078a(C2764q c2764q, Class<C2764q> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if ("bm5".equals(str) && objArr.length == 1) {
            objArr2[0] = c2764q.m3105a((byte[]) objArr[0]);
            return true;
        }
        if ("sm5".equals(str)) {
            objArr2[0] = c2764q.m3104a((InputStream) objArr[0]);
            return true;
        }
        if ("thx".equals(str)) {
            objArr2[0] = c2764q.m3109b((byte[]) objArr[0]);
            return true;
        }
        if ("fnil".equals(str) && objArr.length == 3) {
            objArr2[0] = c2764q.m3106a((ArrayList) objArr[0], (ArrayList) objArr[1], (String) objArr[2]);
            return true;
        }
        if ("aesen".equals(str) && objArr.length == 4) {
            try {
                objArr2[0] = m3108a((String) objArr[0], (String) objArr[1], (byte[]) objArr[2], (byte[]) objArr[3]);
            } catch (Throwable th) {
                objArr2[0] = null;
                thArr[0] = th;
            }
            return true;
        }
        if (C2787m.m3318a("005fh(hkfe_h").equals(str) && objArr.length == 4) {
            try {
                objArr2[0] = m3110b((String) objArr[0], (String) objArr[1], (byte[]) objArr[2], (byte[]) objArr[3]);
            } catch (Throwable th2) {
                objArr2[0] = null;
                thArr[0] = th2;
            }
            return true;
        }
        if (C2787m.m3318a("006fhLhkfehiDl").equals(str) && objArr.length == 4) {
            try {
                objArr2[0] = m3111c((String) objArr[0], (String) objArr[1], (byte[]) objArr[2], (byte[]) objArr[3]);
            } catch (Throwable th3) {
                objArr2[0] = null;
                thArr[0] = th3;
            }
            return true;
        }
        if ("enc".equals(str) && objArr.length == 4) {
            try {
                objArr2[0] = m3107a(((Integer) objArr[0]).intValue(), (byte[]) objArr[1], (BigInteger) objArr[2], (BigInteger) objArr[3]);
            } catch (Throwable th4) {
                objArr2[0] = null;
                thArr[0] = th4;
            }
            return true;
        }
        if (C2623d.f2053l.equals(str)) {
            if (objArr.length == 1 && (objArr[0] instanceof String)) {
                FlyLog.getInstance().d("%s", new Object[]{"[sasa] " + objArr[0]});
            } else if (objArr.length == 1 && (objArr[0] instanceof Throwable)) {
                FlyLog.getInstance().d((Throwable) objArr[0], "%s", new Object[]{"[sasa]"});
            }
            return true;
        }
        if (!"ngck".equals(str) || objArr.length != 1) {
            return false;
        }
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                final Runnable runnable = (Runnable) objArr[0];
                objArr2[0] = new GnssStatus.Callback() { // from class: cn.fly.commons.cc.q.1
                    @Override // android.location.GnssStatus.Callback
                    public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
                        try {
                            runnable.run();
                        } catch (Throwable unused) {
                        }
                    }
                };
            } else {
                objArr2[0] = null;
            }
        } catch (Throwable th5) {
            objArr2[0] = null;
            thArr[0] = th5;
        }
        return true;
    }
}
