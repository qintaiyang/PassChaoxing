package com.huawei.hms.scankit.p319p;

import java.util.List;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.l1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class EnumC27685l1 {

    /* renamed from: b */
    public static final EnumC27685l1 f104398b;

    /* renamed from: c */
    public static final EnumC27685l1 f104399c;

    /* renamed from: d */
    public static final EnumC27685l1 f104400d;

    /* renamed from: e */
    public static final EnumC27685l1 f104401e;

    /* renamed from: f */
    public static final EnumC27685l1 f104402f;

    /* renamed from: g */
    public static final EnumC27685l1 f104403g;

    /* renamed from: h */
    public static final EnumC27685l1 f104404h;

    /* renamed from: i */
    public static final EnumC27685l1 f104405i;

    /* renamed from: j */
    public static final EnumC27685l1 f104406j;

    /* renamed from: k */
    public static final EnumC27685l1 f104407k;

    /* renamed from: l */
    private static final /* synthetic */ EnumC27685l1[] f104408l;

    /* renamed from: a */
    private final Class<?> f104409a;

    static {
        EnumC27685l1 enumC27685l1 = new EnumC27685l1("OTHER", 0, Object.class);
        f104398b = enumC27685l1;
        EnumC27685l1 enumC27685l12 = new EnumC27685l1("POSSIBLE_FORMATS", 1, List.class);
        f104399c = enumC27685l12;
        Class cls = Void.TYPE;
        EnumC27685l1 enumC27685l13 = new EnumC27685l1("PHOTO_MODE", 2, cls);
        f104400d = enumC27685l13;
        EnumC27685l1 enumC27685l14 = new EnumC27685l1("PHOTO_MODE_NUM", 3, Integer.TYPE);
        f104401e = enumC27685l14;
        EnumC27685l1 enumC27685l15 = new EnumC27685l1("NEED_JNI", 4, cls);
        f104402f = enumC27685l15;
        EnumC27685l1 enumC27685l16 = new EnumC27685l1("TRY_HARDER", 5, Void.class);
        f104403g = enumC27685l16;
        EnumC27685l1 enumC27685l17 = new EnumC27685l1("CHARACTER_SET", 6, String.class);
        f104404h = enumC27685l17;
        EnumC27685l1 enumC27685l18 = new EnumC27685l1("RETURN_CODABAR_START_END", 7, Void.class);
        f104405i = enumC27685l18;
        EnumC27685l1 enumC27685l19 = new EnumC27685l1("NEED_RESULT_POINT_CALLBACK", 8, InterfaceC27785v6.class);
        f104406j = enumC27685l19;
        EnumC27685l1 enumC27685l110 = new EnumC27685l1("ALLOWED_EAN_EXTENSIONS", 9, int[].class);
        f104407k = enumC27685l110;
        f104408l = new EnumC27685l1[]{enumC27685l1, enumC27685l12, enumC27685l13, enumC27685l14, enumC27685l15, enumC27685l16, enumC27685l17, enumC27685l18, enumC27685l19, enumC27685l110};
    }

    public static EnumC27685l1 valueOf(String str) {
        return (EnumC27685l1) Enum.valueOf(EnumC27685l1.class, str);
    }

    public static EnumC27685l1[] values() {
        return (EnumC27685l1[]) f104408l.clone();
    }

    private EnumC27685l1(String str, int i11, Class cls) {
        this.f104409a = cls;
    }
}
