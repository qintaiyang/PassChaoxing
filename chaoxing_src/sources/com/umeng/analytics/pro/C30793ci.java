package com.umeng.analytics.pro;

import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import junit.framework.C35212b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.ci */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30793ci {

    /* renamed from: a */
    private static final Comparator f118172a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.ci$a */
    public static class a implements Comparator {
        private a() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            return obj instanceof List ? C30793ci.m125448a((List) obj, (List) obj2) : obj instanceof Set ? C30793ci.m125450a((Set) obj, (Set) obj2) : obj instanceof Map ? C30793ci.m125449a((Map) obj, (Map) obj2) : obj instanceof byte[] ? C30793ci.m125453a((byte[]) obj, (byte[]) obj2) : C30793ci.m125444a((Comparable) obj, (Comparable) obj2);
        }
    }

    /* renamed from: a */
    public static int m125440a(byte b11, byte b12) {
        if (b11 < b12) {
            return -1;
        }
        return b12 < b11 ? 1 : 0;
    }

    /* renamed from: a */
    public static int m125441a(double d11, double d12) {
        if (d11 < d12) {
            return -1;
        }
        return d12 < d11 ? 1 : 0;
    }

    /* renamed from: c */
    public static ByteBuffer m125459c(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        return m125458b(byteBuffer) ? byteBuffer : ByteBuffer.wrap(m125456a(byteBuffer));
    }

    /* renamed from: d */
    public static ByteBuffer m125460d(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[byteBuffer.remaining()]);
        if (byteBuffer.hasArray()) {
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBufferWrap.array(), 0, byteBuffer.remaining());
            return byteBufferWrap;
        }
        byteBuffer.slice().get(byteBufferWrap.array());
        return byteBufferWrap;
    }

    private C30793ci() {
    }

    /* renamed from: a */
    public static int m125442a(int i11, int i12) {
        if (i11 < i12) {
            return -1;
        }
        return i12 < i11 ? 1 : 0;
    }

    /* renamed from: b */
    public static boolean m125458b(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray() && byteBuffer.position() == 0 && byteBuffer.arrayOffset() == 0 && byteBuffer.remaining() == byteBuffer.capacity()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public static int m125443a(long j11, long j12) {
        if (j11 < j12) {
            return -1;
        }
        return j12 < j11 ? 1 : 0;
    }

    /* renamed from: a */
    public static int m125451a(short s11, short s12) {
        if (s11 < s12) {
            return -1;
        }
        return s12 < s11 ? 1 : 0;
    }

    /* renamed from: a */
    public static int m125445a(Object obj, Object obj2) {
        if (obj instanceof Comparable) {
            return m125444a((Comparable) obj, (Comparable) obj2);
        }
        if (obj instanceof List) {
            return m125448a((List) obj, (List) obj2);
        }
        if (obj instanceof Set) {
            return m125450a((Set) obj, (Set) obj2);
        }
        if (obj instanceof Map) {
            return m125449a((Map) obj, (Map) obj2);
        }
        if (obj instanceof byte[]) {
            return m125453a((byte[]) obj, (byte[]) obj2);
        }
        throw new IllegalArgumentException("Cannot compare objects of type " + obj.getClass());
    }

    /* renamed from: a */
    public static int m125452a(boolean z11, boolean z12) {
        return Boolean.valueOf(z11).compareTo(Boolean.valueOf(z12));
    }

    /* renamed from: a */
    public static int m125446a(String str, String str2) {
        return str.compareTo(str2);
    }

    /* renamed from: a */
    public static int m125453a(byte[] bArr, byte[] bArr2) {
        int iM125442a = m125442a(bArr.length, bArr2.length);
        if (iM125442a != 0) {
            return iM125442a;
        }
        for (int i11 = 0; i11 < bArr.length; i11++) {
            int iM125440a = m125440a(bArr[i11], bArr2[i11]);
            if (iM125440a != 0) {
                return iM125440a;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m125444a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* renamed from: a */
    public static int m125448a(List list, List list2) {
        int iM125442a = m125442a(list.size(), list2.size());
        if (iM125442a != 0) {
            return iM125442a;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            int iCompare = f118172a.compare(list.get(i11), list2.get(i11));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m125450a(Set set, Set set2) {
        int iM125442a = m125442a(set.size(), set2.size());
        if (iM125442a != 0) {
            return iM125442a;
        }
        Comparator comparator = f118172a;
        TreeSet treeSet = new TreeSet(comparator);
        treeSet.addAll(set);
        TreeSet treeSet2 = new TreeSet(comparator);
        treeSet2.addAll(set2);
        Iterator it = treeSet.iterator();
        Iterator it2 = treeSet2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int iCompare = f118172a.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m125449a(Map map, Map map2) {
        int iM125442a = m125442a(map.size(), map2.size());
        if (iM125442a != 0) {
            return iM125442a;
        }
        Comparator comparator = f118172a;
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        Iterator it = treeMap.entrySet().iterator();
        TreeMap treeMap2 = new TreeMap(comparator);
        treeMap2.putAll(map2);
        Iterator it2 = treeMap2.entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            Comparator comparator2 = f118172a;
            int iCompare = comparator2.compare(entry.getKey(), entry2.getKey());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = comparator2.compare(entry.getValue(), entry2.getValue());
            if (iCompare2 != 0) {
                return iCompare2;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static void m125455a(ByteBuffer byteBuffer, StringBuilder sb2) {
        byte[] bArrArray = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset();
        int iPosition = byteBuffer.position() + iArrayOffset;
        int iLimit = iArrayOffset + byteBuffer.limit();
        int i11 = iLimit - iPosition > 128 ? iPosition + 128 : iLimit;
        for (int i12 = iPosition; i12 < i11; i12++) {
            if (i12 > iPosition) {
                sb2.append(" ");
            }
            sb2.append(m125454a(bArrArray[i12]));
        }
        if (iLimit != i11) {
            sb2.append(C35212b.f133044f);
        }
    }

    /* renamed from: a */
    public static String m125454a(byte b11) {
        return Integer.toHexString((b11 | 256) & 511).toUpperCase().substring(1);
    }

    /* renamed from: a */
    public static byte[] m125456a(ByteBuffer byteBuffer) {
        if (m125458b(byteBuffer)) {
            return byteBuffer.array();
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        m125447a(byteBuffer, bArr, 0);
        return bArr;
    }

    /* renamed from: a */
    public static int m125447a(ByteBuffer byteBuffer, byte[] bArr, int i11) {
        int iRemaining = byteBuffer.remaining();
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), bArr, i11, iRemaining);
        return iRemaining;
    }

    /* renamed from: a */
    public static byte[] m125457a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
