package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36202b;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'UBYTE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class UnsignedType {
    private static final /* synthetic */ UnsignedType[] $VALUES;
    public static final UnsignedType UBYTE;
    public static final UnsignedType UINT;
    public static final UnsignedType ULONG;
    public static final UnsignedType USHORT;

    @NotNull
    private final C36202b arrayClassId;

    @NotNull
    private final C36202b classId;

    @NotNull
    private final C36206f typeName;

    private static final /* synthetic */ UnsignedType[] $values() {
        return new UnsignedType[]{UBYTE, USHORT, UINT, ULONG};
    }

    static {
        C36202b c36202bM147289e = C36202b.m147289e("kotlin/UByte");
        C35645f0.m144275o(c36202bM147289e, "fromString(\"kotlin/UByte\")");
        UBYTE = new UnsignedType("UBYTE", 0, c36202bM147289e);
        C36202b c36202bM147289e2 = C36202b.m147289e("kotlin/UShort");
        C35645f0.m144275o(c36202bM147289e2, "fromString(\"kotlin/UShort\")");
        USHORT = new UnsignedType("USHORT", 1, c36202bM147289e2);
        C36202b c36202bM147289e3 = C36202b.m147289e("kotlin/UInt");
        C35645f0.m144275o(c36202bM147289e3, "fromString(\"kotlin/UInt\")");
        UINT = new UnsignedType("UINT", 2, c36202bM147289e3);
        C36202b c36202bM147289e4 = C36202b.m147289e("kotlin/ULong");
        C35645f0.m144275o(c36202bM147289e4, "fromString(\"kotlin/ULong\")");
        ULONG = new UnsignedType("ULONG", 3, c36202bM147289e4);
        $VALUES = $values();
    }

    public static UnsignedType valueOf(String str) {
        return (UnsignedType) Enum.valueOf(UnsignedType.class, str);
    }

    public static UnsignedType[] values() {
        return (UnsignedType[]) $VALUES.clone();
    }

    @NotNull
    public final C36202b getArrayClassId() {
        return this.arrayClassId;
    }

    @NotNull
    public final C36202b getClassId() {
        return this.classId;
    }

    @NotNull
    public final C36206f getTypeName() {
        return this.typeName;
    }

    private UnsignedType(String str, int i11, C36202b c36202b) {
        this.classId = c36202b;
        C36206f c36206fM147298j = c36202b.m147298j();
        C35645f0.m144275o(c36206fM147298j, "classId.shortClassName");
        this.typeName = c36206fM147298j;
        this.arrayClassId = new C36202b(c36202b.m147296h(), C36206f.m147335h(c36206fM147298j.m147338b() + "Array"));
    }
}
