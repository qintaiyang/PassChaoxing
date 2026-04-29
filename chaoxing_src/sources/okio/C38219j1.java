package okio;

import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nUtf8.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Utf8.kt\nokio/Utf8\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,559:1\n397#1,9:563\n127#1:572\n406#1,20:574\n440#1,4:595\n127#1:599\n446#1,10:601\n127#1:611\n456#1,5:612\n127#1:617\n461#1,24:618\n500#1,4:643\n127#1:647\n506#1,2:649\n127#1:651\n510#1,10:652\n127#1:662\n520#1,5:663\n127#1:668\n525#1,5:669\n127#1:674\n530#1,28:675\n397#1,9:704\n127#1:713\n406#1,20:715\n440#1,4:736\n127#1:740\n446#1,10:742\n127#1:752\n456#1,5:753\n127#1:758\n461#1,24:759\n500#1,4:784\n127#1:788\n506#1,2:790\n127#1:792\n510#1,10:793\n127#1:803\n520#1,5:804\n127#1:809\n525#1,5:810\n127#1:815\n530#1,28:816\n127#1:844\n127#1:846\n127#1:848\n127#1:850\n127#1:852\n127#1:854\n127#1:856\n127#1:858\n127#1:860\n1#2:560\n74#3:561\n68#3:562\n74#3:573\n68#3:594\n74#3:600\n68#3:642\n74#3:648\n68#3:703\n74#3:714\n68#3:735\n74#3:741\n68#3:783\n74#3:789\n74#3:845\n74#3:847\n74#3:849\n74#3:851\n74#3:853\n74#3:855\n74#3:857\n74#3:859\n74#3:861\n*S KotlinDebug\n*F\n+ 1 Utf8.kt\nokio/Utf8\n*L\n228#1:563,9\n228#1:572\n228#1:574,20\n232#1:595,4\n232#1:599\n232#1:601,10\n232#1:611\n232#1:612,5\n232#1:617\n232#1:618,24\n236#1:643,4\n236#1:647\n236#1:649,2\n236#1:651\n236#1:652,10\n236#1:662\n236#1:663,5\n236#1:668\n236#1:669,5\n236#1:674\n236#1:675,28\n277#1:704,9\n277#1:713\n277#1:715,20\n281#1:736,4\n281#1:740\n281#1:742,10\n281#1:752\n281#1:753,5\n281#1:758\n281#1:759,24\n285#1:784,4\n285#1:788\n285#1:790,2\n285#1:792\n285#1:793,10\n285#1:803\n285#1:804,5\n285#1:809\n285#1:810,5\n285#1:815\n285#1:816,28\n405#1:844\n443#1:846\n455#1:848\n460#1:850\n503#1:852\n507#1:854\n519#1:856\n524#1:858\n529#1:860\n127#1:561\n226#1:562\n228#1:573\n230#1:594\n232#1:600\n234#1:642\n236#1:648\n275#1:703\n277#1:714\n279#1:735\n281#1:741\n283#1:783\n285#1:789\n405#1:845\n443#1:847\n455#1:849\n460#1:851\n503#1:853\n507#1:855\n519#1:857\n524#1:859\n529#1:861\n*E\n"})
@InterfaceC38925j(name = "Utf8")
/* renamed from: okio.j1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C38219j1 {

    /* renamed from: a */
    public static final byte f141060a = 63;

    /* renamed from: b */
    public static final char f141061b = 65533;

    /* renamed from: c */
    public static final int f141062c = 65533;

    /* renamed from: d */
    public static final int f141063d = 55232;

    /* renamed from: e */
    public static final int f141064e = 56320;

    /* renamed from: f */
    public static final int f141065f = 3968;

    /* renamed from: g */
    public static final int f141066g = -123008;

    /* renamed from: h */
    public static final int f141067h = 3678080;

    /* renamed from: a */
    public static final boolean m157617a(int i11) {
        if (i11 < 0 || i11 >= 32) {
            return 127 <= i11 && i11 < 160;
        }
        return true;
    }

    /* renamed from: b */
    public static final boolean m157618b(byte b11) {
        return (b11 & 192) == 128;
    }

    /* renamed from: g */
    public static final void m157623g(@NotNull String str, int i11, int i12, @NotNull InterfaceC39210l<? super Byte, C35487h2> yield) {
        int i13;
        char cCharAt;
        C35645f0.m144276p(str, "<this>");
        C35645f0.m144276p(yield, "yield");
        while (i11 < i12) {
            char cCharAt2 = str.charAt(i11);
            if (C35645f0.m144280t(cCharAt2, 128) < 0) {
                yield.invoke(Byte.valueOf((byte) cCharAt2));
                i11++;
                while (i11 < i12 && C35645f0.m144280t(str.charAt(i11), 128) < 0) {
                    yield.invoke(Byte.valueOf((byte) str.charAt(i11)));
                    i11++;
                }
            } else {
                if (C35645f0.m144280t(cCharAt2, 2048) < 0) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | 192)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || cCharAt2 >= 57344) {
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    yield.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (C35645f0.m144280t(cCharAt2, 56319) > 0 || i12 <= (i13 = i11 + 1) || 56320 > (cCharAt = str.charAt(i13)) || cCharAt >= 57344) {
                    yield.invoke((byte) 63);
                } else {
                    int iCharAt = ((cCharAt2 << '\n') + str.charAt(i13)) - 56613888;
                    yield.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | 240)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    yield.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i11 += 2;
                }
                i11++;
            }
        }
    }

    @InterfaceC38925j(name = "size")
    @InterfaceC38926k
    /* renamed from: i */
    public static final long m157625i(@NotNull String str) {
        C35645f0.m144276p(str, "<this>");
        return m157628l(str, 0, 0, 3, null);
    }

    @InterfaceC38925j(name = "size")
    @InterfaceC38926k
    /* renamed from: j */
    public static final long m157626j(@NotNull String str, int i11) {
        C35645f0.m144276p(str, "<this>");
        return m157628l(str, i11, 0, 2, null);
    }

    @InterfaceC38925j(name = "size")
    @InterfaceC38926k
    /* renamed from: k */
    public static final long m157627k(@NotNull String str, int i11, int i12) {
        int i13;
        C35645f0.m144276p(str, "<this>");
        if (i11 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i11).toString());
        }
        if (i12 < i11) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i12 + " < " + i11).toString());
        }
        if (i12 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i12 + " > " + str.length()).toString());
        }
        long j11 = 0;
        while (i11 < i12) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                j11++;
            } else {
                if (cCharAt < 2048) {
                    i13 = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    i13 = 3;
                } else {
                    int i14 = i11 + 1;
                    char cCharAt2 = i14 < i12 ? str.charAt(i14) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j11++;
                        i11 = i14;
                    } else {
                        j11 += 4;
                        i11 += 2;
                    }
                }
                j11 += i13;
            }
            i11++;
        }
        return j11;
    }

    /* renamed from: l */
    public static /* synthetic */ long m157628l(String str, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = str.length();
        }
        return m157627k(str, i11, i12);
    }

    /* renamed from: c */
    public static final int m157619c(@NotNull byte[] bArr, int i11, int i12, @NotNull InterfaceC39210l<? super Integer, C35487h2> yield) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(yield, "yield");
        int i13 = i11 + 1;
        if (i12 <= i13) {
            yield.invoke(65533);
            return 1;
        }
        byte b11 = bArr[i11];
        byte b12 = bArr[i13];
        if ((b12 & 192) == 128) {
            int i14 = (b12 ^ 3968) ^ (b11 << 6);
            if (i14 < 128) {
                yield.invoke(65533);
                return 2;
            }
            yield.invoke(Integer.valueOf(i14));
            return 2;
        }
        yield.invoke(65533);
        return 1;
    }

    /* renamed from: d */
    public static final int m157620d(@NotNull byte[] bArr, int i11, int i12, @NotNull InterfaceC39210l<? super Integer, C35487h2> yield) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(yield, "yield");
        int i13 = i11 + 2;
        if (i12 <= i13) {
            yield.invoke(65533);
            int i14 = i11 + 1;
            if (i12 <= i14 || (bArr[i14] & 192) != 128) {
                return 1;
            }
            return 2;
        }
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        if ((b12 & 192) == 128) {
            byte b13 = bArr[i13];
            if ((b13 & 192) == 128) {
                int i15 = ((b13 ^ (-123008)) ^ (b12 << 6)) ^ (b11 << 12);
                if (i15 < 2048) {
                    yield.invoke(65533);
                    return 3;
                }
                if (55296 <= i15 && i15 < 57344) {
                    yield.invoke(65533);
                    return 3;
                }
                yield.invoke(Integer.valueOf(i15));
                return 3;
            }
            yield.invoke(65533);
            return 2;
        }
        yield.invoke(65533);
        return 1;
    }

    /* renamed from: e */
    public static final int m157621e(@NotNull byte[] bArr, int i11, int i12, @NotNull InterfaceC39210l<? super Integer, C35487h2> yield) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(yield, "yield");
        int i13 = i11 + 3;
        if (i12 <= i13) {
            yield.invoke(65533);
            int i14 = i11 + 1;
            if (i12 <= i14 || (bArr[i14] & 192) != 128) {
                return 1;
            }
            int i15 = i11 + 2;
            if (i12 <= i15 || (bArr[i15] & 192) != 128) {
                return 2;
            }
            return 3;
        }
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        if ((b12 & 192) == 128) {
            byte b13 = bArr[i11 + 2];
            if ((b13 & 192) == 128) {
                byte b14 = bArr[i13];
                if ((b14 & 192) == 128) {
                    int i16 = (((b14 ^ 3678080) ^ (b13 << 6)) ^ (b12 << 12)) ^ (b11 << 18);
                    if (i16 > 1114111) {
                        yield.invoke(65533);
                        return 4;
                    }
                    if (55296 <= i16 && i16 < 57344) {
                        yield.invoke(65533);
                        return 4;
                    }
                    if (i16 < 65536) {
                        yield.invoke(65533);
                        return 4;
                    }
                    yield.invoke(Integer.valueOf(i16));
                    return 4;
                }
                yield.invoke(65533);
                return 3;
            }
            yield.invoke(65533);
            return 2;
        }
        yield.invoke(65533);
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m157622f(@NotNull byte[] bArr, int i11, int i12, @NotNull InterfaceC39210l<? super Character, C35487h2> yield) {
        char c11;
        char c12;
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(yield, "yield");
        while (i11 < i12) {
            byte b11 = bArr[i11];
            if (b11 >= 0) {
                yield.invoke(Character.valueOf((char) b11));
                i11++;
                while (i11 < i12) {
                    byte b12 = bArr[i11];
                    if (b12 >= 0) {
                        i11++;
                        yield.invoke(Character.valueOf((char) b12));
                    }
                }
            } else {
                int i13 = 2;
                if ((b11 >> 5) == -2) {
                    int i14 = i11 + 1;
                    if (i12 > i14) {
                        byte b13 = bArr[i14];
                        if ((b13 & 192) == 128) {
                            int i15 = (b11 << 6) ^ (b13 ^ 3968);
                            if (i15 < 128) {
                                c11 = (char) 65533;
                            } else {
                                c11 = (char) i15;
                            }
                            yield.invoke(Character.valueOf(c11));
                            C35487h2 c35487h2 = C35487h2.f133515a;
                            i11 += i13;
                        }
                    }
                    yield.invoke(Character.valueOf((char) 65533));
                    C35487h2 c35487h22 = C35487h2.f133515a;
                    i13 = 1;
                    i11 += i13;
                } else if ((b11 >> 4) == -2) {
                    int i16 = i11 + 2;
                    if (i12 <= i16) {
                        yield.invoke(Character.valueOf((char) 65533));
                        C35487h2 c35487h23 = C35487h2.f133515a;
                        int i17 = i11 + 1;
                        if (i12 <= i17 || (bArr[i17] & 192) != 128) {
                            i13 = 1;
                        }
                        i11 += i13;
                    } else {
                        byte b14 = bArr[i11 + 1];
                        if ((b14 & 192) == 128) {
                            byte b15 = bArr[i16];
                            if ((b15 & 192) == 128) {
                                int i18 = (b11 << 12) ^ ((b15 ^ (-123008)) ^ (b14 << 6));
                                if (i18 < 2048 || (55296 <= i18 && i18 < 57344)) {
                                    c12 = (char) 65533;
                                } else {
                                    c12 = (char) i18;
                                }
                                yield.invoke(Character.valueOf(c12));
                                C35487h2 c35487h24 = C35487h2.f133515a;
                                i13 = 3;
                                i11 += i13;
                            } else {
                                yield.invoke(Character.valueOf((char) 65533));
                                C35487h2 c35487h25 = C35487h2.f133515a;
                                i11 += i13;
                            }
                        } else {
                            yield.invoke(Character.valueOf((char) 65533));
                            C35487h2 c35487h26 = C35487h2.f133515a;
                            i13 = 1;
                            i11 += i13;
                        }
                    }
                } else if ((b11 >> 3) == -2) {
                    int i19 = i11 + 3;
                    if (i12 <= i19) {
                        yield.invoke((char) 65533);
                        C35487h2 c35487h27 = C35487h2.f133515a;
                        int i21 = i11 + 1;
                        if (i12 > i21 && (bArr[i21] & 192) == 128) {
                            int i22 = i11 + 2;
                            if (i12 > i22 && (bArr[i22] & 192) == 128) {
                                i13 = 3;
                            }
                        }
                        i11 += i13;
                    } else {
                        byte b16 = bArr[i11 + 1];
                        if ((b16 & 192) == 128) {
                            byte b17 = bArr[i11 + 2];
                            if ((b17 & 192) == 128) {
                                byte b18 = bArr[i19];
                                if ((b18 & 192) == 128) {
                                    int i23 = (b11 << 18) ^ (((b18 ^ 3678080) ^ (b17 << 6)) ^ (b16 << 12));
                                    if (i23 > 1114111 || ((55296 <= i23 && i23 < 57344) || i23 < 65536 || i23 == 65533)) {
                                        yield.invoke((char) 65533);
                                    } else {
                                        yield.invoke(Character.valueOf((char) ((i23 >>> 10) + f141063d)));
                                        yield.invoke(Character.valueOf((char) ((i23 & 1023) + f141064e)));
                                    }
                                    C35487h2 c35487h28 = C35487h2.f133515a;
                                    i13 = 4;
                                } else {
                                    yield.invoke((char) 65533);
                                    C35487h2 c35487h29 = C35487h2.f133515a;
                                    i13 = 3;
                                }
                            } else {
                                yield.invoke((char) 65533);
                                C35487h2 c35487h210 = C35487h2.f133515a;
                            }
                            i11 += i13;
                        } else {
                            yield.invoke((char) 65533);
                            C35487h2 c35487h211 = C35487h2.f133515a;
                            i13 = 1;
                            i11 += i13;
                        }
                    }
                } else {
                    yield.invoke((char) 65533);
                    i11++;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m157624h(@NotNull byte[] bArr, int i11, int i12, @NotNull InterfaceC39210l<? super Integer, C35487h2> yield) {
        C35645f0.m144276p(bArr, "<this>");
        C35645f0.m144276p(yield, "yield");
        while (i11 < i12) {
            byte b11 = bArr[i11];
            if (b11 >= 0) {
                yield.invoke(Integer.valueOf(b11));
                i11++;
                while (i11 < i12) {
                    byte b12 = bArr[i11];
                    if (b12 >= 0) {
                        i11++;
                        yield.invoke(Integer.valueOf(b12));
                    }
                }
            } else {
                int i13 = 2;
                if ((b11 >> 5) == -2) {
                    int i14 = i11 + 1;
                    if (i12 > i14) {
                        byte b13 = bArr[i14];
                        if ((b13 & 192) == 128) {
                            int i15 = (b11 << 6) ^ (b13 ^ 3968);
                            if (i15 < 128) {
                                yield.invoke(65533);
                            } else {
                                yield.invoke(Integer.valueOf(i15));
                            }
                            C35487h2 c35487h2 = C35487h2.f133515a;
                            i11 += i13;
                        }
                    }
                    yield.invoke(65533);
                    C35487h2 c35487h22 = C35487h2.f133515a;
                    i13 = 1;
                    i11 += i13;
                } else if ((b11 >> 4) == -2) {
                    int i16 = i11 + 2;
                    if (i12 <= i16) {
                        yield.invoke(65533);
                        C35487h2 c35487h23 = C35487h2.f133515a;
                        int i17 = i11 + 1;
                        if (i12 <= i17 || (bArr[i17] & 192) != 128) {
                            i13 = 1;
                        }
                        i11 += i13;
                    } else {
                        byte b14 = bArr[i11 + 1];
                        if ((b14 & 192) == 128) {
                            byte b15 = bArr[i16];
                            if ((b15 & 192) == 128) {
                                int i18 = (b11 << 12) ^ ((b15 ^ (-123008)) ^ (b14 << 6));
                                if (i18 < 2048 || (55296 <= i18 && i18 < 57344)) {
                                    yield.invoke(65533);
                                } else {
                                    yield.invoke(Integer.valueOf(i18));
                                }
                                C35487h2 c35487h24 = C35487h2.f133515a;
                                i13 = 3;
                                i11 += i13;
                            } else {
                                yield.invoke(65533);
                                C35487h2 c35487h25 = C35487h2.f133515a;
                                i11 += i13;
                            }
                        } else {
                            yield.invoke(65533);
                            C35487h2 c35487h26 = C35487h2.f133515a;
                            i13 = 1;
                            i11 += i13;
                        }
                    }
                } else if ((b11 >> 3) == -2) {
                    int i19 = i11 + 3;
                    if (i12 <= i19) {
                        yield.invoke(65533);
                        C35487h2 c35487h27 = C35487h2.f133515a;
                        int i21 = i11 + 1;
                        if (i12 > i21 && (bArr[i21] & 192) == 128) {
                            int i22 = i11 + 2;
                            if (i12 > i22 && (bArr[i22] & 192) == 128) {
                                i13 = 3;
                            }
                        }
                        i11 += i13;
                    } else {
                        byte b16 = bArr[i11 + 1];
                        if ((b16 & 192) == 128) {
                            byte b17 = bArr[i11 + 2];
                            if ((b17 & 192) == 128) {
                                byte b18 = bArr[i19];
                                if ((b18 & 192) == 128) {
                                    int i23 = (b11 << 18) ^ (((b18 ^ 3678080) ^ (b17 << 6)) ^ (b16 << 12));
                                    if (i23 > 1114111 || ((55296 <= i23 && i23 < 57344) || i23 < 65536)) {
                                        yield.invoke(65533);
                                    } else {
                                        yield.invoke(Integer.valueOf(i23));
                                    }
                                    C35487h2 c35487h28 = C35487h2.f133515a;
                                    i13 = 4;
                                } else {
                                    yield.invoke(65533);
                                    C35487h2 c35487h29 = C35487h2.f133515a;
                                    i13 = 3;
                                }
                            } else {
                                yield.invoke(65533);
                                C35487h2 c35487h210 = C35487h2.f133515a;
                            }
                            i11 += i13;
                        } else {
                            yield.invoke(65533);
                            C35487h2 c35487h211 = C35487h2.f133515a;
                            i13 = 1;
                            i11 += i13;
                        }
                    }
                } else {
                    yield.invoke(65533);
                    i11++;
                }
            }
        }
    }
}
