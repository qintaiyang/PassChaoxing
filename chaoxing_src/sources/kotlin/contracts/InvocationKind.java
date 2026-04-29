package kotlin.contracts;

import f50.InterfaceC32972f;
import j50.InterfaceC35059b;
import kotlin.InterfaceC35332b1;
import kotlin.enums.C35475c;
import kotlin.enums.InterfaceC35473a;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35332b1(version = "1.3")
@InterfaceC32972f
@InterfaceC35059b
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class InvocationKind {
    private static final /* synthetic */ InterfaceC35473a $ENTRIES;
    private static final /* synthetic */ InvocationKind[] $VALUES;

    @InterfaceC35059b
    public static final InvocationKind AT_MOST_ONCE = new InvocationKind("AT_MOST_ONCE", 0);

    @InterfaceC35059b
    public static final InvocationKind AT_LEAST_ONCE = new InvocationKind("AT_LEAST_ONCE", 1);

    @InterfaceC35059b
    public static final InvocationKind EXACTLY_ONCE = new InvocationKind("EXACTLY_ONCE", 2);

    @InterfaceC35059b
    public static final InvocationKind UNKNOWN = new InvocationKind("UNKNOWN", 3);

    private static final /* synthetic */ InvocationKind[] $values() {
        return new InvocationKind[]{AT_MOST_ONCE, AT_LEAST_ONCE, EXACTLY_ONCE, UNKNOWN};
    }

    static {
        InvocationKind[] invocationKindArr$values = $values();
        $VALUES = invocationKindArr$values;
        $ENTRIES = C35475c.m143652c(invocationKindArr$values);
    }

    @NotNull
    public static InterfaceC35473a<InvocationKind> getEntries() {
        return $ENTRIES;
    }

    public static InvocationKind valueOf(String str) {
        return (InvocationKind) Enum.valueOf(InvocationKind.class, str);
    }

    public static InvocationKind[] values() {
        return (InvocationKind[]) $VALUES.clone();
    }

    private InvocationKind(String str, int i11) {
    }
}
