package p179d1;

import androidx.constraintlayout.core.motion.utils.TypedValues;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d1.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5690u {

    /* renamed from: A */
    public static final C5690u f17618A;

    /* renamed from: B */
    public static final C5690u f17619B;

    /* renamed from: C */
    public static final C5690u f17620C;

    /* renamed from: D */
    public static final C5690u f17621D;

    /* renamed from: E */
    public static final C5690u f17622E;

    /* renamed from: F */
    public static final C5690u f17623F;

    /* renamed from: G */
    public static final C5690u f17624G;

    /* renamed from: H */
    public static final C5690u f17625H;

    /* renamed from: I */
    public static final C5690u[] f17626I;

    /* renamed from: J */
    public static final C5690u[] f17627J;

    /* renamed from: K */
    public static final C5690u[] f17628K;

    /* renamed from: L */
    public static final C5690u[] f17629L;

    /* renamed from: M */
    public static final C5690u[] f17630M;

    /* renamed from: e */
    public static final int f17631e = 0;

    /* renamed from: f */
    public static final int f17632f = 1;

    /* renamed from: g */
    public static final int f17633g = 2;

    /* renamed from: h */
    public static final int f17634h = 3;

    /* renamed from: i */
    public static final int f17635i = 4;

    /* renamed from: j */
    public static final int f17636j = 5;

    /* renamed from: k */
    public static final int f17637k = 6;

    /* renamed from: l */
    public static final int f17638l = 7;

    /* renamed from: m */
    public static final int f17639m = 8;

    /* renamed from: n */
    public static final int f17640n = 9;

    /* renamed from: o */
    public static final int f17641o = 10;

    /* renamed from: p */
    public static final int f17642p = 11;

    /* renamed from: q */
    public static final int f17643q = 12;

    /* renamed from: r */
    public static final C5690u f17644r = new C5690u(0, "VZCBSIFJD", 0, 1);

    /* renamed from: s */
    public static final C5690u f17645s = new C5690u(1, "VZCBSIFJD", 1, 2);

    /* renamed from: t */
    public static final C5690u f17646t = new C5690u(2, "VZCBSIFJD", 2, 3);

    /* renamed from: u */
    public static final C5690u f17647u = new C5690u(3, "VZCBSIFJD", 3, 4);

    /* renamed from: v */
    public static final C5690u f17648v = new C5690u(4, "VZCBSIFJD", 4, 5);

    /* renamed from: w */
    public static final C5690u f17649w = new C5690u(5, "VZCBSIFJD", 5, 6);

    /* renamed from: x */
    public static final C5690u f17650x = new C5690u(6, "VZCBSIFJD", 6, 7);

    /* renamed from: y */
    public static final C5690u f17651y;

    /* renamed from: z */
    public static final C5690u f17652z;

    /* renamed from: a */
    public final int f17653a;

    /* renamed from: b */
    public final String f17654b;

    /* renamed from: c */
    public final int f17655c;

    /* renamed from: d */
    public final int f17656d;

    /* renamed from: e */
    public int m19178e() {
        int i9 = 1;
        while (this.f17654b.charAt(this.f17655c + i9) == '[') {
            i9++;
        }
        return i9;
    }

    static {
        C5690u c5690u = new C5690u(7, "VZCBSIFJD", 7, 8);
        f17651y = c5690u;
        f17652z = new C5690u(8, "VZCBSIFJD", 8, 9);
        C5690u c5690u2 = new C5690u(10, "Ljava/lang/Class;", 1, 16);
        f17618A = c5690u2;
        C5690u c5690u3 = new C5690u(10, "Ljava/lang/reflect/Type;", 1, 23);
        f17619B = c5690u3;
        C5690u c5690u4 = new C5690u(10, "Ljava/lang/Object;", 1, 17);
        f17620C = c5690u4;
        C5690u c5690u5 = new C5690u(10, "Ljava/lang/String;", 1, 17);
        f17621D = c5690u5;
        C5690u c5690u6 = new C5690u(10, "Ljava/util/List;", 1, 15);
        f17622E = c5690u6;
        C5690u c5690u7 = new C5690u(10, "Lcom/alibaba/fastjson2/JSONReader;", 1, 33);
        f17623F = c5690u7;
        C5690u c5690u8 = new C5690u(10, "Lcom/alibaba/fastjson2/JSONWriter;", 1, 33);
        f17624G = c5690u8;
        C5690u c5690u9 = new C5690u(10, "Ljava/util/function/Supplier;", 1, 28);
        f17625H = c5690u9;
        f17626I = new C5690u[]{c5690u2, c5690u5, c5690u5, c5690u, c5690u6};
        f17627J = new C5690u[]{c5690u8, c5690u4, c5690u4, c5690u3, c5690u};
        f17628K = new C5690u[]{c5690u2, c5690u9, c5690u7};
        f17629L = new C5690u[]{c5690u};
        f17630M = new C5690u[]{c5690u7, c5690u3, c5690u4, c5690u};
    }

    /* renamed from: b */
    public static int m19174b(String str) {
        str.getClass();
        switch (str) {
            case "(Ljava/lang/Enum;)V":
            case "(Ljava/lang/String;)V":
            case "(I)V":
            case "(Lcom/alibaba/fastjson2/JSONWriter;)V":
            case "(Ljava/lang/Object;)V":
                return 8;
            case "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLcom/alibaba/fastjson2/schema/JSONSchema;Ljava/util/function/Supplier;Ljava/util/function/Function;[Lcom/alibaba/fastjson2/reader/FieldReader;)V":
                return 40;
            case "(Lcom/alibaba/fastjson2/JSONReader;)Ljava/lang/Object;":
            case "(Lcom/alibaba/fastjson2/JSONReader;)Lcom/alibaba/fastjson2/reader/ObjectReader;":
            case "(C)Z":
            case "(Lcom/alibaba/fastjson2/JSONWriter;)Z":
            case "(I)Ljava/lang/Object;":
            case "(Ljava/lang/Object;)Z":
            case "(I)Ljava/lang/Integer;":
                return 9;
            case "(Ljava/lang/Object;JLjava/lang/Object;)V":
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/util/List;ILjava/lang/String;)V":
                return 20;
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Class;J)Lcom/alibaba/fastjson2/reader/ObjectReader;":
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Class;J)Ljava/lang/Object;":
                return 21;
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/reflect/Type;Ljava/lang/Object;J)Ljava/lang/Object;":
                return 25;
            case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;J)V":
            case "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V":
                return 28;
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Object;Ljava/lang/String;)V":
            case "(Lcom/alibaba/fastjson2/JSONWriter;ZLjava/util/List;)V":
            case "(Ljava/lang/Class;Ljava/util/function/Supplier;[Lcom/alibaba/fastjson2/reader/FieldReader;)V":
            case "(Lcom/alibaba/fastjson2/JSONWriter;J)V":
                return 16;
            case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson2/writer/ObjectWriter;":
            case "(J)Z":
            case "(Lcom/alibaba/fastjson2/writer/FieldWriter;Ljava/lang/Object;)Ljava/lang/String;":
            case "(Ljava/lang/Object;Ljava/lang/reflect/Type;)Z":
            case "(J)Lcom/alibaba/fastjson2/reader/FieldReader;":
            case "(J)Ljava/lang/Object;":
            case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Class;)Lcom/alibaba/fastjson2/writer/ObjectWriter;":
                return 13;
            case "(Ljava/util/List;Ljava/lang/reflect/Type;)V":
            case "(J)V":
            case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Enum;)V":
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/Object;)V":
            case "(Lcom/alibaba/fastjson2/JSONWriter;I)V":
                return 12;
            case "()Ljava/lang/Class;":
            case "()I":
            case "()Z":
            case "()Ljava/lang/String;":
                return 5;
            case "()J":
                return 6;
            case "()V":
                return 4;
            default:
                char cCharAt = str.charAt(1);
                int i9 = 1;
                int i10 = 1;
                while (cCharAt != ')') {
                    if (cCharAt == 'J' || cCharAt == 'D') {
                        i9++;
                        i10 += 2;
                    } else {
                        while (str.charAt(i9) == '[') {
                            i9++;
                        }
                        int iMax = i9 + 1;
                        if (str.charAt(i9) == 'L') {
                            iMax = Math.max(iMax, str.indexOf(59, iMax) + 1);
                        }
                        i10++;
                        i9 = iMax;
                    }
                    cCharAt = str.charAt(i9);
                }
                char cCharAt2 = str.charAt(i9 + 1);
                if (cCharAt2 == 'V') {
                    return i10 << 2;
                }
                return (i10 << 2) | ((cCharAt2 == 'J' || cCharAt2 == 'D') ? 2 : 1);
        }
    }

    /* renamed from: c */
    public String m19176c() {
        switch (this.f17653a) {
            case 0:
                return "void";
            case 1:
                return TypedValues.Custom.S_BOOLEAN;
            case 2:
                return "char";
            case 3:
                return "byte";
            case 4:
                return "short";
            case 5:
                return "int";
            case 6:
                return TypedValues.Custom.S_FLOAT;
            case 7:
                return "long";
            case 8:
                return "double";
            case 9:
                StringBuilder sb = new StringBuilder(m19175f(this.f17654b, this.f17655c + m19178e(), this.f17656d).m19176c());
                for (int iM19178e = m19178e(); iM19178e > 0; iM19178e--) {
                    sb.append("[]");
                }
                return sb.toString();
            case 10:
            case 12:
                return this.f17654b.substring(this.f17655c, this.f17656d).replace('/', '.');
            case 11:
            default:
                throw new AssertionError();
        }
    }

    /* renamed from: d */
    public String m19177d() {
        int i9 = this.f17653a;
        if (i9 != 10) {
            if (i9 == 12) {
                return 'L' + this.f17654b.substring(this.f17655c, this.f17656d) + ';';
            }
            String str = this.f17654b;
            str.getClass();
            if (str.equals("VZCBSIFJD")) {
                if (this.f17655c == 7 && this.f17656d == 8) {
                    return "J";
                }
            } else if (str.equals("(Ljava/lang/Class;Ljava/util/function/Supplier;[Lcom/alibaba/fastjson2/reader/FieldReader;)V") && this.f17655c == 47 && this.f17656d == 90) {
                return "[Lcom/alibaba/fastjson2/reader/FieldReader;";
            }
            return this.f17654b.substring(this.f17655c, this.f17656d);
        }
        String str2 = this.f17654b;
        str2.getClass();
        switch (str2) {
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/reflect/Type;Ljava/lang/Object;J)Ljava/lang/Object;":
                int i10 = this.f17655c;
                if (i10 == 2 && this.f17656d == 34) {
                    return "Lcom/alibaba/fastjson2/JSONReader;";
                }
                if (i10 == 36 && this.f17656d == 58) {
                    return "Ljava/lang/reflect/Type;";
                }
                if (i10 == 60 && this.f17656d == 76) {
                    return "Ljava/lang/Object;";
                }
                break;
            case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;J)V":
                int i11 = this.f17655c;
                if (i11 == 2 && this.f17656d == 34) {
                    return "Lcom/alibaba/fastjson2/JSONWriter;";
                }
                if (i11 == 36 && this.f17656d == 52) {
                    return "Ljava/lang/Object;";
                }
                if (i11 == 54 && this.f17656d == 70) {
                    return "Ljava/lang/Object;";
                }
                if (i11 == 72 && this.f17656d == 94) {
                    return "Ljava/lang/reflect/Type;";
                }
                break;
            case "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V":
                int i12 = this.f17655c;
                if (i12 == 2 && this.f17656d == 17) {
                    return "Ljava/lang/Class;";
                }
                if (i12 == 19 && this.f17656d == 35) {
                    return "Ljava/lang/String;";
                }
                if (i12 == 37 && this.f17656d == 53) {
                    return "Ljava/lang/String;";
                }
                if (i12 == 56 && this.f17656d == 70) {
                    return "Ljava/util/List;";
                }
                break;
            case "(Ljava/lang/Class;Ljava/util/function/Supplier;[Lcom/alibaba/fastjson2/reader/FieldReader;)V":
                int i13 = this.f17655c;
                if (i13 == 2 && this.f17656d == 17) {
                    return "Ljava/lang/Class;";
                }
                if (i13 == 19 && this.f17656d == 46) {
                    return "Ljava/util/function/Supplier;";
                }
                break;
        }
        return (this.f17655c == 1 && this.f17656d + 1 == this.f17654b.length()) ? this.f17654b : this.f17654b.substring(this.f17655c - 1, this.f17656d + 1);
    }

    public C5690u(int i9, String str, int i10, int i11) {
        this.f17653a = i9;
        this.f17654b = str;
        this.f17655c = i10;
        this.f17656d = i11;
    }

    /* renamed from: a */
    public static C5690u[] m19173a(String str) {
        int i9;
        str.getClass();
        i9 = 0;
        switch (str) {
            case "(Lcom/alibaba/fastjson2/JSONReader;Ljava/lang/reflect/Type;Ljava/lang/Object;J)Ljava/lang/Object;":
                return f17630M;
            case "(Lcom/alibaba/fastjson2/JSONWriter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;J)V":
                return f17627J;
            case "(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V":
                return f17626I;
            case "()V":
                return new C5690u[0];
            case "(J)Lcom/alibaba/fastjson2/reader/FieldReader;":
            case "(J)Ljava/lang/Object;":
                return f17629L;
            case "(Ljava/lang/Class;Ljava/util/function/Supplier;[Lcom/alibaba/fastjson2/reader/FieldReader;)V":
                return f17628K;
            default:
                int iMax = 1;
                int i10 = 0;
                while (str.charAt(iMax) != ')') {
                    while (str.charAt(iMax) == '[') {
                        iMax++;
                    }
                    int i11 = iMax + 1;
                    if (str.charAt(iMax) == 'L') {
                        iMax = Math.max(i11, str.indexOf(59, i11) + 1);
                    } else {
                        iMax = i11;
                    }
                    i10++;
                }
                C5690u[] c5690uArr = new C5690u[i10];
                int i12 = 1;
                while (str.charAt(i12) != ')') {
                    int i13 = i12;
                    while (str.charAt(i13) == '[') {
                        i13++;
                    }
                    int iMax2 = i13 + 1;
                    if (str.charAt(i13) == 'L') {
                        iMax2 = Math.max(iMax2, str.indexOf(59, iMax2) + 1);
                    }
                    c5690uArr[i9] = m19175f(str, i12, iMax2);
                    i9++;
                    i12 = iMax2;
                }
                return c5690uArr;
        }
    }

    /* renamed from: f */
    public static C5690u m19175f(String str, int i9, int i10) {
        char cCharAt = str.charAt(i9);
        if (cCharAt != '(') {
            if (cCharAt != 'F') {
                if (cCharAt != 'L') {
                    if (cCharAt != 'S') {
                        if (cCharAt != 'V') {
                            if (cCharAt != 'I') {
                                if (cCharAt != 'J') {
                                    if (cCharAt != 'Z') {
                                        if (cCharAt != '[') {
                                            switch (cCharAt) {
                                                case 'B':
                                                    return f17647u;
                                                case 'C':
                                                    return f17646t;
                                                case 'D':
                                                    return f17652z;
                                                default:
                                                    throw new IllegalArgumentException();
                                            }
                                        }
                                        return new C5690u(9, str, i9, i10);
                                    }
                                    return f17645s;
                                }
                                return f17651y;
                            }
                            return f17649w;
                        }
                        return f17644r;
                    }
                    return f17648v;
                }
                int i11 = i10 - i9;
                if (i11 != 24) {
                    if (i11 != 29) {
                        if (i11 != 34) {
                            switch (i11) {
                                case 16:
                                    C5690u c5690u = f17622E;
                                    if (str.regionMatches(i9, c5690u.f17654b, 0, i11)) {
                                        return c5690u;
                                    }
                                    break;
                                case 17:
                                    C5690u c5690u2 = f17618A;
                                    if (str.regionMatches(i9, c5690u2.f17654b, 0, i11)) {
                                        return c5690u2;
                                    }
                                    break;
                                case 18:
                                    C5690u c5690u3 = f17621D;
                                    if (str.regionMatches(i9, c5690u3.f17654b, 0, i11)) {
                                        return c5690u3;
                                    }
                                    C5690u c5690u4 = f17620C;
                                    if (str.regionMatches(i9, c5690u4.f17654b, 0, i11)) {
                                        return c5690u4;
                                    }
                                    break;
                            }
                        } else {
                            C5690u c5690u5 = f17624G;
                            if (str.regionMatches(i9, c5690u5.f17654b, 0, i11)) {
                                return c5690u5;
                            }
                            C5690u c5690u6 = f17623F;
                            if (str.regionMatches(i9, c5690u6.f17654b, 0, i11)) {
                                return c5690u6;
                            }
                        }
                    } else {
                        C5690u c5690u7 = f17625H;
                        if (str.regionMatches(i9, c5690u7.f17654b, 0, i11)) {
                            return c5690u7;
                        }
                    }
                } else {
                    C5690u c5690u8 = f17619B;
                    if (str.regionMatches(i9, c5690u8.f17654b, 0, i11)) {
                        return c5690u8;
                    }
                }
                return new C5690u(10, str, i9 + 1, i10 - 1);
            }
            return f17650x;
        }
        return new C5690u(11, str, i9, i10);
    }
}
