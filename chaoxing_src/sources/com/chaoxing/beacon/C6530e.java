package com.chaoxing.beacon;

import android.os.ParcelUuid;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.HashSet;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.beacon.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public final class C6530e {

    /* renamed from: a */
    public static final ParcelUuid f20083a;

    /* renamed from: b */
    public static final ParcelUuid f20084b;

    /* renamed from: c */
    public static final ParcelUuid f20085c;

    /* renamed from: d */
    public static final ParcelUuid f20086d;

    /* renamed from: e */
    public static final ParcelUuid f20087e;

    /* renamed from: f */
    public static final ParcelUuid f20088f;

    /* renamed from: g */
    public static final ParcelUuid f20089g;

    /* renamed from: h */
    public static final ParcelUuid f20090h;

    /* renamed from: i */
    public static final ParcelUuid f20091i;

    /* renamed from: j */
    public static final ParcelUuid f20092j;

    /* renamed from: k */
    public static final ParcelUuid f20093k;

    /* renamed from: l */
    public static final ParcelUuid f20094l;

    /* renamed from: m */
    public static final ParcelUuid f20095m;

    /* renamed from: n */
    public static final ParcelUuid f20096n;

    /* renamed from: o */
    public static final ParcelUuid f20097o;

    /* renamed from: p */
    public static final ParcelUuid f20098p;

    /* renamed from: q */
    public static final ParcelUuid f20099q;

    /* renamed from: r */
    public static final ParcelUuid f20100r;

    /* renamed from: s */
    public static final ParcelUuid f20101s;

    /* renamed from: t */
    public static final ParcelUuid f20102t;

    /* renamed from: u */
    public static final ParcelUuid f20103u;

    /* renamed from: v */
    public static final ParcelUuid f20104v;

    /* renamed from: w */
    public static final int f20105w = 2;

    /* renamed from: x */
    public static final int f20106x = 4;

    /* renamed from: y */
    public static final int f20107y = 16;

    /* renamed from: z */
    public static final ParcelUuid[] f20108z;

    /* renamed from: a */
    public static boolean m23673a(ParcelUuid[] parcelUuidArr, ParcelUuid[] parcelUuidArr2) {
        if (parcelUuidArr == null && parcelUuidArr2 == null) {
            return true;
        }
        if (parcelUuidArr == null) {
            return parcelUuidArr2.length == 0;
        }
        if (parcelUuidArr2 == null) {
            return true;
        }
        HashSet hashSet = new HashSet(Arrays.asList(parcelUuidArr));
        for (ParcelUuid parcelUuid : parcelUuidArr2) {
            if (!hashSet.contains(parcelUuid)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static boolean m23674b(ParcelUuid[] parcelUuidArr, ParcelUuid[] parcelUuidArr2) {
        if (parcelUuidArr == null && parcelUuidArr2 == null) {
            return true;
        }
        if (parcelUuidArr == null) {
            return parcelUuidArr2.length == 0;
        }
        if (parcelUuidArr2 == null) {
            return parcelUuidArr.length == 0;
        }
        HashSet hashSet = new HashSet(Arrays.asList(parcelUuidArr));
        for (ParcelUuid parcelUuid : parcelUuidArr2) {
            if (hashSet.contains(parcelUuid)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public static boolean m23693u(ParcelUuid[] parcelUuidArr, ParcelUuid parcelUuid) {
        if ((parcelUuidArr == null || parcelUuidArr.length == 0) && parcelUuid == null) {
            return true;
        }
        if (parcelUuidArr == null) {
            return false;
        }
        for (ParcelUuid parcelUuid2 : parcelUuidArr) {
            if (parcelUuid2.equals(parcelUuid)) {
                return true;
            }
        }
        return false;
    }

    static {
        ParcelUuid parcelUuidFromString = ParcelUuid.fromString("0000110B-0000-1000-8000-00805F9B34FB");
        f20083a = parcelUuidFromString;
        ParcelUuid parcelUuidFromString2 = ParcelUuid.fromString("0000110A-0000-1000-8000-00805F9B34FB");
        f20084b = parcelUuidFromString2;
        ParcelUuid parcelUuidFromString3 = ParcelUuid.fromString("0000110D-0000-1000-8000-00805F9B34FB");
        f20085c = parcelUuidFromString3;
        ParcelUuid parcelUuidFromString4 = ParcelUuid.fromString("00001108-0000-1000-8000-00805F9B34FB");
        f20086d = parcelUuidFromString4;
        f20087e = ParcelUuid.fromString("00001112-0000-1000-8000-00805F9B34FB");
        ParcelUuid parcelUuidFromString5 = ParcelUuid.fromString("0000111E-0000-1000-8000-00805F9B34FB");
        f20088f = parcelUuidFromString5;
        f20089g = ParcelUuid.fromString("0000111F-0000-1000-8000-00805F9B34FB");
        ParcelUuid parcelUuidFromString6 = ParcelUuid.fromString("0000110E-0000-1000-8000-00805F9B34FB");
        f20090h = parcelUuidFromString6;
        ParcelUuid parcelUuidFromString7 = ParcelUuid.fromString("0000110C-0000-1000-8000-00805F9B34FB");
        f20091i = parcelUuidFromString7;
        ParcelUuid parcelUuidFromString8 = ParcelUuid.fromString("00001105-0000-1000-8000-00805f9b34fb");
        f20092j = parcelUuidFromString8;
        f20093k = ParcelUuid.fromString("00001124-0000-1000-8000-00805f9b34fb");
        f20094l = ParcelUuid.fromString("00001812-0000-1000-8000-00805f9b34fb");
        ParcelUuid parcelUuidFromString9 = ParcelUuid.fromString("00001115-0000-1000-8000-00805F9B34FB");
        f20095m = parcelUuidFromString9;
        ParcelUuid parcelUuidFromString10 = ParcelUuid.fromString("00001116-0000-1000-8000-00805F9B34FB");
        f20096n = parcelUuidFromString10;
        f20097o = ParcelUuid.fromString("0000000f-0000-1000-8000-00805F9B34FB");
        f20098p = ParcelUuid.fromString("0000112e-0000-1000-8000-00805F9B34FB");
        f20099q = ParcelUuid.fromString("0000112f-0000-1000-8000-00805F9B34FB");
        ParcelUuid parcelUuidFromString11 = ParcelUuid.fromString("00001134-0000-1000-8000-00805F9B34FB");
        f20100r = parcelUuidFromString11;
        ParcelUuid parcelUuidFromString12 = ParcelUuid.fromString("00001133-0000-1000-8000-00805F9B34FB");
        f20101s = parcelUuidFromString12;
        ParcelUuid parcelUuidFromString13 = ParcelUuid.fromString("00001132-0000-1000-8000-00805F9B34FB");
        f20102t = parcelUuidFromString13;
        ParcelUuid parcelUuidFromString14 = ParcelUuid.fromString("0000112D-0000-1000-8000-00805F9B34FB");
        f20103u = parcelUuidFromString14;
        f20104v = ParcelUuid.fromString("00000000-0000-1000-8000-00805F9B34FB");
        f20108z = new ParcelUuid[]{parcelUuidFromString, parcelUuidFromString2, parcelUuidFromString3, parcelUuidFromString4, parcelUuidFromString5, parcelUuidFromString6, parcelUuidFromString7, parcelUuidFromString8, parcelUuidFromString9, parcelUuidFromString10, parcelUuidFromString11, parcelUuidFromString12, parcelUuidFromString13, parcelUuidFromString14};
    }

    /* renamed from: f */
    public static boolean m23678f(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20085c);
    }

    /* renamed from: g */
    public static boolean m23679g(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20083a);
    }

    /* renamed from: h */
    public static boolean m23680h(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20084b);
    }

    /* renamed from: i */
    public static boolean m23681i(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20090h);
    }

    /* renamed from: j */
    public static boolean m23682j(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20091i);
    }

    /* renamed from: k */
    public static boolean m23683k(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20097o);
    }

    /* renamed from: l */
    public static boolean m23684l(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20088f);
    }

    /* renamed from: m */
    public static boolean m23685m(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20086d);
    }

    /* renamed from: n */
    public static boolean m23686n(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20093k);
    }

    /* renamed from: o */
    public static boolean m23687o(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20100r);
    }

    /* renamed from: p */
    public static boolean m23688p(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20102t);
    }

    /* renamed from: q */
    public static boolean m23689q(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20101s);
    }

    /* renamed from: r */
    public static boolean m23690r(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20096n);
    }

    /* renamed from: s */
    public static boolean m23691s(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20095m);
    }

    /* renamed from: t */
    public static boolean m23692t(ParcelUuid parcelUuid) {
        return parcelUuid.equals(f20103u);
    }

    /* renamed from: v */
    public static ParcelUuid m23694v(byte[] bArr) {
        long j11;
        if (bArr == null) {
            throw new IllegalArgumentException("uuidBytes cannot be null");
        }
        int length = bArr.length;
        if (length != 2 && length != 4 && length != 16) {
            throw new IllegalArgumentException("uuidBytes length invalid - " + length);
        }
        if (length == 16) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            return new ParcelUuid(new UUID(byteBufferOrder.getLong(8), byteBufferOrder.getLong(0)));
        }
        if (length == 2) {
            j11 = (bArr[0] & 255) + ((bArr[1] & 255) << 8);
        } else {
            j11 = ((bArr[3] & 255) << 24) + (bArr[0] & 255) + ((bArr[1] & 255) << 8) + ((bArr[2] & 255) << 16);
        }
        ParcelUuid parcelUuid = f20104v;
        return new ParcelUuid(new UUID(parcelUuid.getUuid().getMostSignificantBits() + (j11 << 32), parcelUuid.getUuid().getLeastSignificantBits()));
    }

    /* renamed from: c */
    public static int m23675c(ParcelUuid parcelUuid) {
        return (int) ((parcelUuid.getUuid().getMostSignificantBits() & 281470681743360L) >>> 32);
    }

    /* renamed from: d */
    public static boolean m23676d(ParcelUuid parcelUuid) {
        UUID uuid = parcelUuid.getUuid();
        if (uuid.getLeastSignificantBits() != f20104v.getUuid().getLeastSignificantBits() || (uuid.getMostSignificantBits() & (-281470681743361L)) != 4096) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m23677e(ParcelUuid parcelUuid) {
        UUID uuid = parcelUuid.getUuid();
        if (uuid.getLeastSignificantBits() != f20104v.getUuid().getLeastSignificantBits() || m23676d(parcelUuid) || (uuid.getMostSignificantBits() & 4294967295L) != 4096) {
            return false;
        }
        return true;
    }
}
