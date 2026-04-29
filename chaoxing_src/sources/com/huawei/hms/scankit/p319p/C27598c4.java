package com.huawei.hms.scankit.p319p;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.c4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27598c4 {

    /* renamed from: b */
    static final String[] f103975b = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* renamed from: c */
    static final int[][] f103976c = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* renamed from: d */
    private static final int[][] f103977d;

    /* renamed from: e */
    static final int[][] f103978e;

    /* renamed from: a */
    private final byte[] f103979a;

    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C27742r m111180a() {
        int i11;
        Collection<C27591b7> collectionSingletonList = Collections.singletonList(C27591b7.f103935e);
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f103979a;
            if (i12 >= bArr.length) {
                return ((C27591b7) Collections.min(collectionSingletonList, new a())).m111111a(this.f103979a);
            }
            int i13 = i12 + 1;
            byte b11 = i13 < bArr.length ? bArr[i13] : (byte) 0;
            byte b12 = bArr[i12];
            if (b12 != 13) {
                if (b12 != 44) {
                    if (b12 != 46) {
                        i11 = (b12 == 58 && b11 == 32) ? 5 : 0;
                    } else if (b11 == 32) {
                        i11 = 3;
                    }
                } else if (b11 == 32) {
                    i11 = 4;
                }
            } else if (b11 == 10) {
                i11 = 2;
            }
            if (i11 > 0) {
                collectionSingletonList = m111177a(collectionSingletonList, i12, i11);
                i12 = i13;
            } else {
                collectionSingletonList = m111176a(collectionSingletonList, i12);
            }
            i12++;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.scankit.p.c4$a */
    public static class a<State> implements Comparator<C27591b7> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C27591b7 c27591b7, C27591b7 c27591b72) {
            return c27591b7.m111113b() - c27591b72.m111113b();
        }
    }

    static {
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, 5, 256);
        f103977d = iArr;
        iArr[0][32] = 1;
        for (int i11 = 65; i11 <= 90; i11++) {
            f103977d[0][i11] = i11 - 63;
        }
        f103977d[1][32] = 1;
        for (int i12 = 97; i12 <= 122; i12++) {
            f103977d[1][i12] = i12 - 95;
        }
        f103977d[2][32] = 1;
        for (int i13 = 48; i13 <= 57; i13++) {
            f103977d[2][i13] = i13 - 46;
        }
        int[] iArr2 = f103977d[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, InterfaceC32369r.f125218l0, 126, 127};
        for (int i14 = 0; i14 < 28; i14++) {
            f103977d[3][iArr3[i14]] = i14;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i15 = 0; i15 < 31; i15++) {
            int i16 = iArr4[i15];
            if (i16 > 0) {
                f103977d[4][i16] = i15;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        f103978e = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f103978e;
        if (C27795w7.m112308a(iArr7, 0) && C27795w7.m112305a(iArr7[0], 4)) {
            iArr7[0][4] = 0;
        }
        if (C27795w7.m112308a(iArr7, 1) && C27795w7.m112305a(iArr7[1], 4)) {
            iArr7[1][4] = 0;
        }
        if (C27795w7.m112308a(iArr7, 1) && C27795w7.m112305a(iArr7[1], 0)) {
            iArr7[1][0] = 28;
        }
        if (C27795w7.m112308a(iArr7, 3) && C27795w7.m112305a(iArr7[3], 4)) {
            iArr7[3][4] = 0;
        }
        if (C27795w7.m112308a(iArr7, 2) && C27795w7.m112305a(iArr7[2], 4)) {
            iArr7[2][4] = 0;
        }
        if (C27795w7.m112308a(iArr7, 2) && C27795w7.m112305a(iArr7[2], 0)) {
            iArr7[2][0] = 15;
        }
    }

    public C27598c4(byte[] bArr) {
        this.f103979a = bArr;
    }

    /* renamed from: a */
    private Collection<C27591b7> m111176a(Iterable<C27591b7> iterable, int i11) {
        LinkedList linkedList = new LinkedList();
        Iterator<C27591b7> it = iterable.iterator();
        while (it.hasNext()) {
            m111179a(it.next(), i11, linkedList);
        }
        return m111175a(linkedList);
    }

    /* renamed from: a */
    private void m111179a(C27591b7 c27591b7, int i11, Collection<C27591b7> collection) {
        if (C27795w7.m112303a(this.f103979a, i11)) {
            char c11 = (char) (this.f103979a[i11] & 255);
            int[][] iArr = f103977d;
            boolean z11 = C27795w7.m112308a(iArr, c27591b7.m111116c()) && C27795w7.m112305a(iArr[c27591b7.m111116c()], (int) c11) && iArr[c27591b7.m111116c()][c11] > 0;
            C27591b7 c27591b7M111114b = null;
            for (int i12 = 0; i12 <= 4; i12++) {
                int[][] iArr2 = f103977d;
                int i13 = (C27795w7.m112308a(iArr2, i12) && C27795w7.m112305a(iArr2[i12], (int) c11)) ? iArr2[i12][c11] : 0;
                if (i13 > 0) {
                    if (c27591b7M111114b == null) {
                        c27591b7M111114b = c27591b7.m111114b(i11);
                    }
                    if (!z11 || i12 == c27591b7.m111116c() || i12 == 2) {
                        collection.add(c27591b7M111114b.m111110a(i12, i13));
                    }
                    if (!z11 && f103978e[c27591b7.m111116c()][i12] >= 0) {
                        collection.add(c27591b7M111114b.m111115b(i12, i13));
                    }
                }
            }
            int[][] iArr3 = f103977d;
            if (C27795w7.m112308a(iArr3, c27591b7.m111116c()) && C27795w7.m112305a(iArr3[c27591b7.m111116c()], (int) c11)) {
                if (c27591b7.m111108a() > 0 || iArr3[c27591b7.m111116c()][c11] == 0) {
                    collection.add(c27591b7.m111109a(i11));
                }
            }
        }
    }

    /* renamed from: a */
    private static Collection<C27591b7> m111177a(Iterable<C27591b7> iterable, int i11, int i12) {
        LinkedList linkedList = new LinkedList();
        Iterator<C27591b7> it = iterable.iterator();
        while (it.hasNext()) {
            m111178a(it.next(), i11, i12, linkedList);
        }
        return m111175a(linkedList);
    }

    /* renamed from: a */
    private static void m111178a(C27591b7 c27591b7, int i11, int i12, Collection<C27591b7> collection) {
        C27591b7 c27591b7M111114b = c27591b7.m111114b(i11);
        collection.add(c27591b7M111114b.m111110a(4, i12));
        if (c27591b7.m111116c() != 4) {
            collection.add(c27591b7M111114b.m111115b(4, i12));
        }
        if (i12 == 3 || i12 == 4) {
            collection.add(c27591b7M111114b.m111110a(2, 16 - i12).m111110a(2, 1));
        }
        if (c27591b7.m111108a() > 0) {
            collection.add(c27591b7.m111109a(i11).m111109a(i11 + 1));
        }
    }

    /* renamed from: a */
    private static Collection<C27591b7> m111175a(Iterable<C27591b7> iterable) {
        LinkedList linkedList = new LinkedList();
        for (C27591b7 c27591b7 : iterable) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (it.hasNext()) {
                    C27591b7 c27591b72 = (C27591b7) it.next();
                    if (c27591b72.m111112a(c27591b7)) {
                        break;
                    }
                    if (c27591b7.m111112a(c27591b72)) {
                        it.remove();
                    }
                } else {
                    linkedList.add(c27591b7);
                    break;
                }
            }
        }
        return linkedList;
    }
}
