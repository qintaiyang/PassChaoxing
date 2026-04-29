package com.xiaomi.push;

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
/* renamed from: com.xiaomi.push.hr */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C32075hr {

    /* renamed from: a */
    private static final Comparator f123732a = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.push.hr$a */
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
            return obj instanceof List ? C32075hr.m130455a((List) obj, (List) obj2) : obj instanceof Set ? C32075hr.m130457a((Set) obj, (Set) obj2) : obj instanceof Map ? C32075hr.m130456a((Map) obj, (Map) obj2) : obj instanceof byte[] ? C32075hr.m130460a((byte[]) obj, (byte[]) obj2) : C32075hr.m130452a((Comparable) obj, (Comparable) obj2);
        }
    }

    /* renamed from: a */
    public static int m130449a(byte b11, byte b12) {
        if (b11 < b12) {
            return -1;
        }
        return b12 < b11 ? 1 : 0;
    }

    /* renamed from: a */
    public static int m130450a(int i11, int i12) {
        if (i11 < i12) {
            return -1;
        }
        return i12 < i11 ? 1 : 0;
    }

    /* renamed from: a */
    public static int m130451a(long j11, long j12) {
        if (j11 < j12) {
            return -1;
        }
        return j12 < j11 ? 1 : 0;
    }

    /* renamed from: a */
    public static int m130458a(short s11, short s12) {
        if (s11 < s12) {
            return -1;
        }
        return s12 < s11 ? 1 : 0;
    }

    /* renamed from: a */
    public static int m130459a(boolean z11, boolean z12) {
        return Boolean.valueOf(z11).compareTo(Boolean.valueOf(z12));
    }

    /* renamed from: a */
    public static int m130453a(String str, String str2) {
        return str.compareTo(str2);
    }

    /* renamed from: a */
    public static int m130460a(byte[] bArr, byte[] bArr2) {
        int iM130450a = m130450a(bArr.length, bArr2.length);
        if (iM130450a != 0) {
            return iM130450a;
        }
        for (int i11 = 0; i11 < bArr.length; i11++) {
            int iM130449a = m130449a(bArr[i11], bArr2[i11]);
            if (iM130449a != 0) {
                return iM130449a;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m130452a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* renamed from: a */
    public static int m130455a(List list, List list2) {
        int iM130450a = m130450a(list.size(), list2.size());
        if (iM130450a != 0) {
            return iM130450a;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            int iCompare = f123732a.compare(list.get(i11), list2.get(i11));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m130457a(Set set, Set set2) {
        int iM130450a = m130450a(set.size(), set2.size());
        if (iM130450a != 0) {
            return iM130450a;
        }
        Comparator comparator = f123732a;
        TreeSet treeSet = new TreeSet(comparator);
        treeSet.addAll(set);
        TreeSet treeSet2 = new TreeSet(comparator);
        treeSet2.addAll(set2);
        Iterator it = treeSet.iterator();
        Iterator it2 = treeSet2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int iCompare = f123732a.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    /* renamed from: a */
    public static int m130456a(Map map, Map map2) {
        int iM130450a = m130450a(map.size(), map2.size());
        if (iM130450a != 0) {
            return iM130450a;
        }
        Comparator comparator = f123732a;
        TreeMap treeMap = new TreeMap(comparator);
        treeMap.putAll(map);
        Iterator it = treeMap.entrySet().iterator();
        TreeMap treeMap2 = new TreeMap(comparator);
        treeMap2.putAll(map2);
        Iterator it2 = treeMap2.entrySet().iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map.Entry entry2 = (Map.Entry) it2.next();
            Comparator comparator2 = f123732a;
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
    public static void m130463a(ByteBuffer byteBuffer, StringBuilder sb2) {
        byte[] bArrArray = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset();
        int iLimit = byteBuffer.limit();
        int i11 = iLimit - iArrayOffset > 128 ? iArrayOffset + 128 : iLimit;
        for (int i12 = iArrayOffset; i12 < i11; i12++) {
            if (i12 > iArrayOffset) {
                sb2.append(" ");
            }
            sb2.append(m130461a(bArrArray[i12]));
        }
        if (iLimit != i11) {
            sb2.append(C35212b.f133044f);
        }
    }

    /* renamed from: a */
    public static String m130461a(byte b11) {
        return Integer.toHexString((b11 | 256) & 511).toUpperCase().substring(1);
    }

    /* renamed from: a */
    public static byte[] m130465a(ByteBuffer byteBuffer) {
        if (m130464a(byteBuffer)) {
            return byteBuffer.array();
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        m130454a(byteBuffer, bArr, 0);
        return bArr;
    }

    /* renamed from: a */
    public static boolean m130464a(ByteBuffer byteBuffer) {
        return byteBuffer.hasArray() && byteBuffer.position() == 0 && byteBuffer.arrayOffset() == 0 && byteBuffer.remaining() == byteBuffer.capacity();
    }

    /* renamed from: a */
    public static int m130454a(ByteBuffer byteBuffer, byte[] bArr, int i11) {
        int iRemaining = byteBuffer.remaining();
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), bArr, i11, iRemaining);
        return iRemaining;
    }

    /* renamed from: a */
    public static ByteBuffer m130462a(ByteBuffer byteBuffer) {
        return m130464a(byteBuffer) ? byteBuffer : ByteBuffer.wrap(m130465a(byteBuffer));
    }
}
