package p588fx;

import com.google.zxing.common.CharacterSetECI;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import p501d1.InterfaceC32369r;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fx.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33174d {

    /* renamed from: d */
    public static final int f127534d = 0;

    /* renamed from: e */
    public static final int f127535e = 1;

    /* renamed from: f */
    public static final int f127536f = 2;

    /* renamed from: g */
    public static final int f127537g = 3;

    /* renamed from: h */
    public static final int f127538h = 4;

    /* renamed from: j */
    public static final int[][] f127540j;

    /* renamed from: k */
    public static final int[][] f127541k;

    /* renamed from: a */
    public final byte[] f127542a;

    /* renamed from: b */
    public final Charset f127543b;

    /* renamed from: c */
    public static final String[] f127533c = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* renamed from: i */
    public static final int[][] f127539i = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fx.d$a */
    public class a implements Comparator<C33176f> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C33176f c33176f, C33176f c33176f2) {
            return c33176f.m134813f() - c33176f2.m134813f();
        }
    }

    public C33174d(byte[] bArr) {
        this.f127542a = bArr;
        this.f127543b = null;
    }

    static {
        Class cls = Integer.TYPE;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, 5, 256);
        f127540j = iArr;
        iArr[0][32] = 1;
        for (int i11 = 65; i11 <= 90; i11++) {
            f127540j[0][i11] = i11 - 63;
        }
        f127540j[1][32] = 1;
        for (int i12 = 97; i12 <= 122; i12++) {
            f127540j[1][i12] = i12 - 95;
        }
        f127540j[2][32] = 1;
        for (int i13 = 48; i13 <= 57; i13++) {
            f127540j[2][i13] = i13 - 46;
        }
        int[] iArr2 = f127540j[2];
        iArr2[44] = 12;
        iArr2[46] = 13;
        int[] iArr3 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, InterfaceC32369r.f125218l0, 126, 127};
        for (int i14 = 0; i14 < 28; i14++) {
            f127540j[3][iArr3[i14]] = i14;
        }
        int[] iArr4 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i15 = 0; i15 < 31; i15++) {
            int i16 = iArr4[i15];
            if (i16 > 0) {
                f127540j[4][i16] = i15;
            }
        }
        int[][] iArr5 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        f127541k = iArr5;
        for (int[] iArr6 : iArr5) {
            Arrays.fill(iArr6, -1);
        }
        int[][] iArr7 = f127541k;
        iArr7[0][4] = 0;
        int[] iArr8 = iArr7[1];
        iArr8[4] = 0;
        iArr8[0] = 28;
        iArr7[3][4] = 0;
        int[] iArr9 = iArr7[2];
        iArr9[4] = 0;
        iArr9[0] = 15;
    }

    /* renamed from: b */
    public static Collection<C33176f> m134801b(Iterable<C33176f> iterable) {
        LinkedList linkedList = new LinkedList();
        for (C33176f c33176f : iterable) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedList.addFirst(c33176f);
                    break;
                }
                C33176f c33176f2 = (C33176f) it.next();
                if (c33176f2.m134816i(c33176f)) {
                    break;
                }
                if (c33176f.m134816i(c33176f2)) {
                    it.remove();
                }
            }
        }
        return linkedList;
    }

    /* renamed from: f */
    public static Collection<C33176f> m134803f(Iterable<C33176f> iterable, int i11, int i12) {
        LinkedList linkedList = new LinkedList();
        Iterator<C33176f> it = iterable.iterator();
        while (it.hasNext()) {
            m134802d(it.next(), i11, i12, linkedList);
        }
        return m134801b(linkedList);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C33701a m134804a() {
        int i11;
        C33176f c33176fM134810b = C33176f.f127547f;
        Charset charset = this.f127543b;
        if (charset != null) {
            CharacterSetECI characterSetECI = CharacterSetECI.getCharacterSetECI(charset);
            if (characterSetECI == null) {
                throw new IllegalArgumentException("No ECI code for character set " + this.f127543b);
            }
            c33176fM134810b = c33176fM134810b.m134810b(characterSetECI.getValue());
        }
        Collection<C33176f> collectionSingletonList = Collections.singletonList(c33176fM134810b);
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f127542a;
            if (i12 >= bArr.length) {
                return ((C33176f) Collections.min(collectionSingletonList, new a())).m134819l(this.f127542a);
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
                collectionSingletonList = m134803f(collectionSingletonList, i12, i11);
                i12 = i13;
            } else {
                collectionSingletonList = m134806e(collectionSingletonList, i12);
            }
            i12++;
        }
    }

    /* renamed from: c */
    public final void m134805c(C33176f c33176f, int i11, Collection<C33176f> collection) {
        char c11 = (char) (this.f127542a[i11] & 255);
        boolean z11 = f127540j[c33176f.m134814g()][c11] > 0;
        C33176f c33176fM134811d = null;
        for (int i12 = 0; i12 <= 4; i12++) {
            int i13 = f127540j[i12][c11];
            if (i13 > 0) {
                if (c33176fM134811d == null) {
                    c33176fM134811d = c33176f.m134811d(i11);
                }
                if (!z11 || i12 == c33176f.m134814g() || i12 == 2) {
                    collection.add(c33176fM134811d.m134817j(i12, i13));
                }
                if (!z11 && f127541k[c33176f.m134814g()][i12] >= 0) {
                    collection.add(c33176fM134811d.m134818k(i12, i13));
                }
            }
        }
        if (c33176f.m134812e() > 0 || f127540j[c33176f.m134814g()][c11] == 0) {
            collection.add(c33176f.m134809a(i11));
        }
    }

    /* renamed from: e */
    public final Collection<C33176f> m134806e(Iterable<C33176f> iterable, int i11) {
        LinkedList linkedList = new LinkedList();
        Iterator<C33176f> it = iterable.iterator();
        while (it.hasNext()) {
            m134805c(it.next(), i11, linkedList);
        }
        return m134801b(linkedList);
    }

    /* renamed from: d */
    public static void m134802d(C33176f c33176f, int i11, int i12, Collection<C33176f> collection) {
        C33176f c33176fM134811d = c33176f.m134811d(i11);
        collection.add(c33176fM134811d.m134817j(4, i12));
        if (c33176f.m134814g() != 4) {
            collection.add(c33176fM134811d.m134818k(4, i12));
        }
        if (i12 == 3 || i12 == 4) {
            collection.add(c33176fM134811d.m134817j(2, 16 - i12).m134817j(2, 1));
        }
        if (c33176f.m134812e() > 0) {
            collection.add(c33176f.m134809a(i11).m134809a(i11 + 1));
        }
    }

    public C33174d(byte[] bArr, Charset charset) {
        this.f127542a = bArr;
        this.f127543b = charset;
    }
}
