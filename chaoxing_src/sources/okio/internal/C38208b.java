package okio.internal;

import com.landicorp.android.band.openmobileapi.SecureStorageProvider;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.util.Arrays;
import kotlin.C35487h2;
import kotlin.collections.C35407q;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import okio.ByteString;
import okio.C38178a;
import okio.C38202i;
import okio.C38223l;
import okio.C38225l1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p054c0.C3046g;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n+ 2 Util.kt\nokio/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Utf8.kt\nokio/Utf8\n*L\n1#1,363:1\n131#1,2:369\n133#1,9:372\n68#2:364\n74#2:365\n74#2:367\n74#2:368\n68#2:396\n74#2:408\n1#3:366\n1#3:371\n212#4,7:381\n122#4:388\n219#4,5:389\n122#4:394\n226#4:395\n228#4:397\n397#4,2:398\n122#4:400\n400#4,6:401\n127#4:407\n406#4:409\n122#4:410\n407#4,13:411\n122#4:424\n422#4:425\n122#4:426\n425#4:427\n230#4,3:428\n440#4,3:431\n122#4:434\n443#4:435\n127#4:436\n446#4,10:437\n127#4:447\n456#4:448\n122#4:449\n457#4,4:450\n127#4:454\n461#4:455\n122#4:456\n462#4,14:457\n122#4:471\n477#4,2:472\n122#4:474\n481#4:475\n122#4:476\n484#4:477\n234#4,3:478\n500#4,3:481\n122#4:484\n503#4:485\n127#4:486\n506#4,2:487\n127#4:489\n510#4,10:490\n127#4:500\n520#4:501\n122#4:502\n521#4,4:503\n127#4:507\n525#4:508\n122#4:509\n526#4,4:510\n127#4:514\n530#4:515\n122#4:516\n531#4,15:517\n122#4:532\n547#4,2:533\n122#4:535\n550#4,2:536\n122#4:538\n554#4:539\n122#4:540\n557#4:541\n241#4:542\n122#4:543\n242#4,5:544\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/internal/-ByteString\n*L\n329#1:369,2\n329#1:372,9\n67#1:364\n68#1:365\n258#1:367\n259#1:368\n348#1:396\n348#1:408\n329#1:371\n348#1:381,7\n353#1:388\n348#1:389,5\n353#1:394\n348#1:395\n348#1:397\n348#1:398,2\n353#1:400\n348#1:401,6\n348#1:407\n348#1:409\n353#1:410\n348#1:411,13\n353#1:424\n348#1:425\n353#1:426\n348#1:427\n348#1:428,3\n348#1:431,3\n353#1:434\n348#1:435\n348#1:436\n348#1:437,10\n348#1:447\n348#1:448\n353#1:449\n348#1:450,4\n348#1:454\n348#1:455\n353#1:456\n348#1:457,14\n353#1:471\n348#1:472,2\n353#1:474\n348#1:475\n353#1:476\n348#1:477\n348#1:478,3\n348#1:481,3\n353#1:484\n348#1:485\n348#1:486\n348#1:487,2\n348#1:489\n348#1:490,10\n348#1:500\n348#1:501\n353#1:502\n348#1:503,4\n348#1:507\n348#1:508\n353#1:509\n348#1:510,4\n348#1:514\n348#1:515\n353#1:516\n348#1:517,15\n353#1:532\n348#1:533,2\n353#1:535\n348#1:536,2\n353#1:538\n348#1:539\n353#1:540\n348#1:541\n348#1:542\n353#1:543\n348#1:544,5\n*E\n"})
@InterfaceC38925j(name = "-ByteString")
/* renamed from: okio.internal.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38208b {

    /* renamed from: a */
    @NotNull
    public static final char[] f141034a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    @NotNull
    /* renamed from: A */
    public static final ByteString m157434A(@NotNull ByteString byteString, int i11, int i12) {
        C35645f0.m144276p(byteString, "<this>");
        int iM157320l = C38202i.m157320l(byteString, i12);
        if (i11 < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        if (iM157320l <= byteString.getData$okio().length) {
            if (iM157320l - i11 >= 0) {
                return (i11 == 0 && iM157320l == byteString.getData$okio().length) ? byteString : new ByteString(C35407q.m143003f1(byteString.getData$okio(), i11, iM157320l));
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException(("endIndex > length(" + byteString.getData$okio().length + ')').toString());
    }

    @NotNull
    /* renamed from: B */
    public static final ByteString m157435B(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        for (int i11 = 0; i11 < byteString.getData$okio().length; i11++) {
            byte b11 = byteString.getData$okio()[i11];
            if (b11 >= 65 && b11 <= 90) {
                byte[] data$okio = byteString.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                C35645f0.m144275o(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i11] = (byte) (b11 + ISO7816.INS_VERIFY_20);
                for (int i12 = i11 + 1; i12 < bArrCopyOf.length; i12++) {
                    byte b12 = bArrCopyOf[i12];
                    if (b12 >= 65 && b12 <= 90) {
                        bArrCopyOf[i12] = (byte) (b12 + ISO7816.INS_VERIFY_20);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    @NotNull
    /* renamed from: C */
    public static final ByteString m157436C(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        for (int i11 = 0; i11 < byteString.getData$okio().length; i11++) {
            byte b11 = byteString.getData$okio()[i11];
            if (b11 >= 97 && b11 <= 122) {
                byte[] data$okio = byteString.getData$okio();
                byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
                C35645f0.m144275o(bArrCopyOf, "copyOf(this, size)");
                bArrCopyOf[i11] = (byte) (b11 + SecureStorageProvider.INS_CREATE_SS_ENTRY);
                for (int i12 = i11 + 1; i12 < bArrCopyOf.length; i12++) {
                    byte b12 = bArrCopyOf[i12];
                    if (b12 >= 97 && b12 <= 122) {
                        bArrCopyOf[i12] = (byte) (b12 + SecureStorageProvider.INS_CREATE_SS_ENTRY);
                    }
                }
                return new ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    @NotNull
    /* renamed from: D */
    public static final byte[] m157437D(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        byte[] data$okio = byteString.getData$okio();
        byte[] bArrCopyOf = Arrays.copyOf(data$okio, data$okio.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    @NotNull
    /* renamed from: E */
    public static final ByteString m157438E(@NotNull byte[] bArr, int i11, int i12) {
        C35645f0.m144276p(bArr, "<this>");
        int iM157321m = C38202i.m157321m(bArr, i12);
        C38202i.m157313e(bArr.length, i11, iM157321m);
        return new ByteString(C35407q.m143003f1(bArr, i11, iM157321m + i11));
    }

    @NotNull
    /* renamed from: F */
    public static final String m157439F(@NotNull ByteString byteString) {
        ByteString byteString2 = byteString;
        C35645f0.m144276p(byteString2, "<this>");
        if (byteString2.getData$okio().length == 0) {
            return "[size=0]";
        }
        int iM157447c = m157447c(byteString2.getData$okio(), 64);
        if (iM157447c != -1) {
            String strUtf8 = byteString2.utf8();
            String strSubstring = strUtf8.substring(0, iM157447c);
            C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String strM149948z2 = C36670g0.m149948z2(C36670g0.m149948z2(C36670g0.m149948z2(strSubstring, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), C3046g.f3414d, "\\r", false, 4, null);
            if (iM157447c >= strUtf8.length()) {
                return "[text=" + strM149948z2 + ']';
            }
            return "[size=" + byteString2.getData$okio().length + " text=" + strM149948z2 + "…]";
        }
        if (byteString2.getData$okio().length <= 64) {
            return "[hex=" + byteString2.hex() + ']';
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[size=");
        sb2.append(byteString2.getData$okio().length);
        sb2.append(" hex=");
        int iM157320l = C38202i.m157320l(byteString2, 64);
        if (iM157320l > byteString2.getData$okio().length) {
            throw new IllegalArgumentException(("endIndex > length(" + byteString2.getData$okio().length + ')').toString());
        }
        if (iM157320l < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (iM157320l != byteString2.getData$okio().length) {
            byteString2 = new ByteString(C35407q.m143003f1(byteString2.getData$okio(), 0, iM157320l));
        }
        sb2.append(byteString2.hex());
        sb2.append("…]");
        return sb2.toString();
    }

    @NotNull
    /* renamed from: G */
    public static final String m157440G(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        String utf8$okio = byteString.getUtf8$okio();
        if (utf8$okio != null) {
            return utf8$okio;
        }
        String strM157703c = C38225l1.m157703c(byteString.internalArray$okio());
        byteString.setUtf8$okio(strM157703c);
        return strM157703c;
    }

    /* renamed from: H */
    public static final void m157441H(@NotNull ByteString byteString, @NotNull C38223l buffer, int i11, int i12) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(buffer, "buffer");
        buffer.write(byteString.getData$okio(), i11, i12);
    }

    /* renamed from: I */
    public static final int m157442I(char c11) {
        if ('0' <= c11 && c11 < ':') {
            return c11 - '0';
        }
        if ('a' <= c11 && c11 < 'g') {
            return c11 - 'W';
        }
        if ('A' <= c11 && c11 < 'G') {
            return c11 - '7';
        }
        throw new IllegalArgumentException("Unexpected hex digit: " + c11);
    }

    @NotNull
    /* renamed from: J */
    public static final char[] m157443J() {
        return f141034a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x010c, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x01ac, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005d, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x009d, code lost:
    
        return -1;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int m157447c(byte[] bArr, int i11) {
        byte b11;
        int i12;
        int length = bArr.length;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        loop0: while (true) {
            if (i13 >= length) {
                break;
            }
            byte b12 = bArr[i13];
            if (b12 >= 0) {
                int i16 = i15 + 1;
                if (i15 != i11) {
                    if ((b12 != 10 && b12 != 13 && ((b12 >= 0 && b12 < 32) || (Byte.MAX_VALUE <= b12 && b12 < 160))) || b12 == 65533) {
                        break;
                    }
                    i14 += b12 < 65536 ? 1 : 2;
                    i13++;
                    while (true) {
                        i15 = i16;
                        if (i13 < length && (b11 = bArr[i13]) >= 0) {
                            i13++;
                            i16 = i15 + 1;
                            if (i15 != i11) {
                                if ((b11 != 10 && b11 != 13 && ((b11 >= 0 && b11 < 32) || (Byte.MAX_VALUE <= b11 && b11 < 160))) || b11 == 65533) {
                                    break loop0;
                                }
                                i14 += b11 < 65536 ? 1 : 2;
                            } else {
                                return i14;
                            }
                        } else {
                            break;
                        }
                    }
                } else {
                    break;
                }
            } else if ((b12 >> 5) == -2) {
                int i17 = i13 + 1;
                if (length <= i17) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                byte b13 = bArr[i17];
                if ((b13 & 192) != 128) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                int i18 = (b12 << 6) ^ (b13 ^ 3968);
                if (i18 >= 128) {
                    int i19 = i15 + 1;
                    if (i15 != i11) {
                        if ((i18 != 10 && i18 != 13 && ((i18 >= 0 && i18 < 32) || (127 <= i18 && i18 < 160))) || i18 == 65533) {
                            break;
                        }
                        i14 += i18 < 65536 ? 1 : 2;
                        C35487h2 c35487h2 = C35487h2.f133515a;
                        i13 += 2;
                        i15 = i19;
                    } else {
                        break;
                    }
                } else {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
            } else if ((b12 >> 4) == -2) {
                int i21 = i13 + 2;
                if (length <= i21) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                byte b14 = bArr[i13 + 1];
                if ((b14 & 192) != 128) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                byte b15 = bArr[i21];
                if ((b15 & 192) != 128) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                int i22 = (b12 << 12) ^ ((b15 ^ (-123008)) ^ (b14 << 6));
                if (i22 < 2048) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i22 && i22 < 57344) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                i12 = i15 + 1;
                if (i15 != i11) {
                    if ((i22 != 10 && i22 != 13 && ((i22 >= 0 && i22 < 32) || (127 <= i22 && i22 < 160))) || i22 == 65533) {
                        break;
                    }
                    i14 += i22 < 65536 ? 1 : 2;
                    C35487h2 c35487h22 = C35487h2.f133515a;
                    i13 += 3;
                    i15 = i12;
                } else {
                    break;
                }
            } else {
                if ((b12 >> 3) != -2) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                int i23 = i13 + 3;
                if (length <= i23) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                byte b16 = bArr[i13 + 1];
                if ((b16 & 192) != 128) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                byte b17 = bArr[i13 + 2];
                if ((b17 & 192) != 128) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                byte b18 = bArr[i23];
                if ((b18 & 192) != 128) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                int i24 = (b12 << 18) ^ (((b18 ^ 3678080) ^ (b17 << 6)) ^ (b16 << 12));
                if (i24 > 1114111) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i24 && i24 < 57344) {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
                if (i24 >= 65536) {
                    i12 = i15 + 1;
                    if (i15 != i11) {
                        if ((i24 != 10 && i24 != 13 && ((i24 >= 0 && i24 < 32) || (127 <= i24 && i24 < 160))) || i24 == 65533) {
                            break;
                        }
                        i14 += i24 < 65536 ? 1 : 2;
                        C35487h2 c35487h23 = C35487h2.f133515a;
                        i13 += 4;
                        i15 = i12;
                    } else {
                        break;
                    }
                } else {
                    if (i15 == i11) {
                        break;
                    }
                    return -1;
                }
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: d */
    public static final String m157448d(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        return C38178a.m157207c(byteString.getData$okio(), null, 1, null);
    }

    @NotNull
    /* renamed from: e */
    public static final String m157449e(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        return C38178a.m157206b(byteString.getData$okio(), C38178a.m157210f());
    }

    /* renamed from: f */
    public static final int m157450f(@NotNull ByteString byteString, @NotNull ByteString other) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(other, "other");
        int size = byteString.size();
        int size2 = other.size();
        int iMin = Math.min(size, size2);
        for (int i11 = 0; i11 < iMin; i11++) {
            int i12 = byteString.getByte(i11) & 255;
            int i13 = other.getByte(i11) & 255;
            if (i12 != i13) {
                return i12 < i13 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    /* renamed from: g */
    public static final void m157451g(@NotNull ByteString byteString, int i11, @NotNull byte[] target, int i12, int i13) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(target, "target");
        C35407q.m143091v0(byteString.getData$okio(), target, i12, i11, i13 + i11);
    }

    @Nullable
    /* renamed from: h */
    public static final ByteString m157452h(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        byte[] bArrM157205a = C38178a.m157205a(str);
        if (bArrM157205a != null) {
            return new ByteString(bArrM157205a);
        }
        return null;
    }

    @NotNull
    /* renamed from: i */
    public static final ByteString m157453i(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException(("Unexpected hex string: " + str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = (byte) ((m157442I(str.charAt(i12)) << 4) + m157442I(str.charAt(i12 + 1)));
        }
        return new ByteString(bArr);
    }

    @NotNull
    /* renamed from: j */
    public static final ByteString m157454j(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        ByteString byteString = new ByteString(C38225l1.m157701a(str));
        byteString.setUtf8$okio(str);
        return byteString;
    }

    /* renamed from: k */
    public static final boolean m157455k(@NotNull ByteString byteString, @NotNull ByteString suffix) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(suffix, "suffix");
        return byteString.rangeEquals(byteString.size() - suffix.size(), suffix, 0, suffix.size());
    }

    /* renamed from: l */
    public static final boolean m157456l(@NotNull ByteString byteString, @NotNull byte[] suffix) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(suffix, "suffix");
        return byteString.rangeEquals(byteString.size() - suffix.length, suffix, 0, suffix.length);
    }

    /* renamed from: m */
    public static final boolean m157457m(@NotNull ByteString byteString, @Nullable Object obj) {
        C35645f0.m144276p(byteString, "<this>");
        if (obj == byteString) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString2 = (ByteString) obj;
            if (byteString2.size() == byteString.getData$okio().length && byteString2.rangeEquals(0, byteString.getData$okio(), 0, byteString.getData$okio().length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: n */
    public static final byte m157458n(@NotNull ByteString byteString, int i11) {
        C35645f0.m144276p(byteString, "<this>");
        return byteString.getData$okio()[i11];
    }

    /* renamed from: o */
    public static final int m157459o(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        return byteString.getData$okio().length;
    }

    /* renamed from: p */
    public static final int m157460p(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        int hashCode$okio = byteString.getHashCode$okio();
        if (hashCode$okio != 0) {
            return hashCode$okio;
        }
        int iHashCode = Arrays.hashCode(byteString.getData$okio());
        byteString.setHashCode$okio(iHashCode);
        return iHashCode;
    }

    @NotNull
    /* renamed from: q */
    public static final String m157461q(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        char[] cArr = new char[byteString.getData$okio().length * 2];
        int i11 = 0;
        for (byte b11 : byteString.getData$okio()) {
            int i12 = i11 + 1;
            cArr[i11] = m157443J()[(b11 >> 4) & 15];
            i11 += 2;
            cArr[i12] = m157443J()[b11 & 15];
        }
        return C36670g0.m149887L1(cArr);
    }

    /* renamed from: r */
    public static final int m157462r(@NotNull ByteString byteString, @NotNull byte[] other, int i11) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(other, "other");
        int length = byteString.getData$okio().length - other.length;
        int iMax = Math.max(i11, 0);
        if (iMax > length) {
            return -1;
        }
        while (!C38202i.m157312d(byteString.getData$okio(), iMax, other, 0, other.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    @NotNull
    /* renamed from: s */
    public static final byte[] m157463s(@NotNull ByteString byteString) {
        C35645f0.m144276p(byteString, "<this>");
        return byteString.getData$okio();
    }

    /* renamed from: t */
    public static final int m157464t(@NotNull ByteString byteString, @NotNull ByteString other, int i11) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(other, "other");
        return byteString.lastIndexOf(other.internalArray$okio(), i11);
    }

    /* renamed from: u */
    public static final int m157465u(@NotNull ByteString byteString, @NotNull byte[] other, int i11) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(other, "other");
        for (int iMin = Math.min(C38202i.m157320l(byteString, i11), byteString.getData$okio().length - other.length); -1 < iMin; iMin--) {
            if (C38202i.m157312d(byteString.getData$okio(), iMin, other, 0, other.length)) {
                return iMin;
            }
        }
        return -1;
    }

    @NotNull
    /* renamed from: v */
    public static final ByteString m157466v(@NotNull byte[] data) {
        C35645f0.m144276p(data, "data");
        byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
        C35645f0.m144275o(bArrCopyOf, "copyOf(this, size)");
        return new ByteString(bArrCopyOf);
    }

    /* renamed from: w */
    public static final boolean m157467w(@NotNull ByteString byteString, int i11, @NotNull ByteString other, int i12, int i13) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(other, "other");
        return other.rangeEquals(i12, byteString.getData$okio(), i11, i13);
    }

    /* renamed from: x */
    public static final boolean m157468x(@NotNull ByteString byteString, int i11, @NotNull byte[] other, int i12, int i13) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(other, "other");
        return i11 >= 0 && i11 <= byteString.getData$okio().length - i13 && i12 >= 0 && i12 <= other.length - i13 && C38202i.m157312d(byteString.getData$okio(), i11, other, i12, i13);
    }

    /* renamed from: y */
    public static final boolean m157469y(@NotNull ByteString byteString, @NotNull ByteString prefix) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        return byteString.rangeEquals(0, prefix, 0, prefix.size());
    }

    /* renamed from: z */
    public static final boolean m157470z(@NotNull ByteString byteString, @NotNull byte[] prefix) {
        C35645f0.m144276p(byteString, "<this>");
        C35645f0.m144276p(prefix, "prefix");
        return byteString.rangeEquals(0, prefix, 0, prefix.length);
    }

    /* renamed from: K */
    public static /* synthetic */ void m157444K() {
    }
}
