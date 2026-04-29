package okio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.collections.AbstractC35368d;
import kotlin.collections.C35340a0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35393l0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: okio.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38245v0 extends AbstractC35368d<ByteString> implements RandomAccess {

    /* renamed from: c */
    @NotNull
    public static final a f141122c = new a(null);

    /* renamed from: a */
    @NotNull
    public final ByteString[] f141123a;

    /* renamed from: b */
    @NotNull
    public final int[] f141124b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Options.kt\nokio/Options$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,236:1\n11065#2:237\n11400#2,3:238\n13374#2,3:243\n37#3,2:241\n1#4:246\n74#5:247\n74#5:248\n*S KotlinDebug\n*F\n+ 1 Options.kt\nokio/Options$Companion\n*L\n43#1:237\n43#1:238,3\n44#1:243,3\n43#1:241,2\n151#1:247\n208#1:248\n*E\n"})
    /* renamed from: okio.v0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }

        /* renamed from: b */
        public static /* synthetic */ void m157848b(a aVar, long j11, C38223l c38223l, int i11, List list, int i12, int i13, List list2, int i14, Object obj) throws IOException {
            if ((i14 & 1) != 0) {
                j11 = 0;
            }
            aVar.m157849a(j11, c38223l, (i14 & 4) != 0 ? 0 : i11, list, (i14 & 16) != 0 ? 0 : i12, (i14 & 32) != 0 ? list.size() : i13, list2);
        }

        /* renamed from: a */
        public final void m157849a(long j11, C38223l c38223l, int i11, List<? extends ByteString> list, int i12, int i13, List<Integer> list2) throws IOException {
            int i14;
            int i15;
            int i16;
            long j12;
            int i17 = i11;
            if (i12 >= i13) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i18 = i12; i18 < i13; i18++) {
                if (list.get(i18).size() < i17) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            ByteString byteString = list.get(i12);
            ByteString byteString2 = list.get(i13 - 1);
            if (i17 == byteString.size()) {
                int iIntValue = list2.get(i12).intValue();
                int i19 = i12 + 1;
                ByteString byteString3 = list.get(i19);
                i14 = i19;
                i15 = iIntValue;
                byteString = byteString3;
            } else {
                i14 = i12;
                i15 = -1;
            }
            if (byteString.getByte(i17) == byteString2.getByte(i17)) {
                int iMin = Math.min(byteString.size(), byteString2.size());
                int i21 = 0;
                for (int i22 = i17; i22 < iMin && byteString.getByte(i22) == byteString2.getByte(i22); i22++) {
                    i21++;
                }
                long jM157850c = j11 + m157850c(c38223l) + 2 + i21 + 1;
                c38223l.writeInt(-i21);
                c38223l.writeInt(i15);
                int i23 = i17 + i21;
                while (i17 < i23) {
                    c38223l.writeInt(byteString.getByte(i17) & 255);
                    i17++;
                }
                if (i14 + 1 == i13) {
                    if (i23 != list.get(i14).size()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c38223l.writeInt(list2.get(i14).intValue());
                    return;
                } else {
                    C38223l c38223l2 = new C38223l();
                    c38223l.writeInt(((int) (m157850c(c38223l2) + jM157850c)) * (-1));
                    m157849a(jM157850c, c38223l2, i23, list, i14, i13, list2);
                    c38223l.mo157239X(c38223l2);
                    return;
                }
            }
            int i24 = 1;
            for (int i25 = i14 + 1; i25 < i13; i25++) {
                if (list.get(i25 - 1).getByte(i17) != list.get(i25).getByte(i17)) {
                    i24++;
                }
            }
            long jM157850c2 = j11 + m157850c(c38223l) + 2 + (i24 * 2);
            c38223l.writeInt(i24);
            c38223l.writeInt(i15);
            for (int i26 = i14; i26 < i13; i26++) {
                byte b11 = list.get(i26).getByte(i17);
                if (i26 == i14 || b11 != list.get(i26 - 1).getByte(i17)) {
                    c38223l.writeInt(b11 & 255);
                }
            }
            C38223l c38223l3 = new C38223l();
            while (i14 < i13) {
                byte b12 = list.get(i14).getByte(i17);
                int i27 = i14 + 1;
                int i28 = i27;
                while (true) {
                    if (i28 >= i13) {
                        i16 = i13;
                        break;
                    } else {
                        if (b12 != list.get(i28).getByte(i17)) {
                            i16 = i28;
                            break;
                        }
                        i28++;
                    }
                }
                if (i27 == i16 && i17 + 1 == list.get(i14).size()) {
                    c38223l.writeInt(list2.get(i14).intValue());
                    j12 = jM157850c2;
                } else {
                    c38223l.writeInt(((int) (m157850c(c38223l3) + jM157850c2)) * (-1));
                    j12 = jM157850c2;
                    m157849a(j12, c38223l3, i17 + 1, list, i14, i16, list2);
                }
                jM157850c2 = j12;
                i14 = i16;
            }
            c38223l.mo157239X(c38223l3);
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d8, code lost:
        
            continue;
         */
        @InterfaceC38930o
        @NotNull
        /* renamed from: d */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final C38245v0 m157851d(@NotNull ByteString... byteStrings) throws IOException {
            C35645f0.m144276p(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i11 = 0;
            if (byteStrings.length == 0) {
                return new C38245v0(new ByteString[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listM141739ez = C35340a0.m141739ez(byteStrings);
            C35393l0.m142675o0(listM141739ez);
            ArrayList arrayList = new ArrayList(byteStrings.length);
            for (ByteString byteString : byteStrings) {
                arrayList.add(-1);
            }
            Integer[] numArr = (Integer[]) arrayList.toArray(new Integer[0]);
            List listM142546U = C35381h0.m142546U(Arrays.copyOf(numArr, numArr.length));
            int length = byteStrings.length;
            int i12 = 0;
            int i13 = 0;
            while (i12 < length) {
                listM142546U.set(C35381h0.m142526A(listM141739ez, byteStrings[i12], 0, 0, 6, null), Integer.valueOf(i13));
                i12++;
                i13++;
            }
            if (((ByteString) listM141739ez.get(0)).size() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i14 = 0;
            while (i14 < listM141739ez.size()) {
                ByteString byteString2 = (ByteString) listM141739ez.get(i14);
                int i15 = i14 + 1;
                int i16 = i15;
                while (i16 < listM141739ez.size()) {
                    ByteString byteString3 = (ByteString) listM141739ez.get(i16);
                    if (byteString3.startsWith(byteString2)) {
                        if (byteString3.size() == byteString2.size()) {
                            throw new IllegalArgumentException(("duplicate option: " + byteString3).toString());
                        }
                        if (((Number) listM142546U.get(i16)).intValue() > ((Number) listM142546U.get(i14)).intValue()) {
                            listM141739ez.remove(i16);
                            listM142546U.remove(i16);
                        } else {
                            i16++;
                        }
                    }
                }
                i14 = i15;
            }
            C38223l c38223l = new C38223l();
            m157848b(this, 0L, c38223l, 0, listM141739ez, 0, 0, listM142546U, 53, null);
            int[] iArr = new int[(int) m157850c(c38223l)];
            while (!c38223l.mo157153d0()) {
                iArr[i11] = c38223l.readInt();
                i11++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            C35645f0.m144275o(objArrCopyOf, "copyOf(this, size)");
            return new C38245v0((ByteString[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }

        /* renamed from: c */
        public final long m157850c(C38223l c38223l) {
            return c38223l.size() / 4;
        }
    }

    public /* synthetic */ C38245v0(ByteString[] byteStringArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteStringArr, iArr);
    }

    public C38245v0(ByteString[] byteStringArr, int[] iArr) {
        this.f141123a = byteStringArr;
        this.f141124b = iArr;
    }

    @InterfaceC38930o
    @NotNull
    /* renamed from: n */
    public static final C38245v0 m157841n(@NotNull ByteString... byteStringArr) {
        return f141122c.m157851d(byteStringArr);
    }

    @Override // kotlin.collections.AbstractC35343b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return m157842d((ByteString) obj);
        }
        return false;
    }

    @Override // kotlin.collections.AbstractC35368d, kotlin.collections.AbstractC35343b
    public int getSize() {
        return this.f141123a.length;
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public ByteString get(int i11) {
        return this.f141123a[i11];
    }

    @NotNull
    /* renamed from: i */
    public final ByteString[] m157844i() {
        return this.f141123a;
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return m157846l((ByteString) obj);
        }
        return -1;
    }

    @NotNull
    /* renamed from: k */
    public final int[] m157845k() {
        return this.f141124b;
    }

    @Override // kotlin.collections.AbstractC35368d, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return m157847m((ByteString) obj);
        }
        return -1;
    }

    /* renamed from: d */
    public /* bridge */ boolean m157842d(ByteString byteString) {
        return super.contains(byteString);
    }

    /* renamed from: l */
    public /* bridge */ int m157846l(ByteString byteString) {
        return super.indexOf(byteString);
    }

    /* renamed from: m */
    public /* bridge */ int m157847m(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }
}
