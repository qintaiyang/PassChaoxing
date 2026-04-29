package kotlin.enums;

import kotlin.InterfaceC35332b1;
import kotlin.InterfaceC35689k2;
import kotlin.InterfaceC36742u;
import kotlin.InterfaceC36762y0;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.enums.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35475c {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC35332b1(version = "2.0")
    @InterfaceC35689k2(markerClass = {InterfaceC36742u.class})
    /* renamed from: a */
    public static final /* synthetic */ <T extends Enum<T>> InterfaceC35473a<T> m143650a() {
        throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: b */
    public static final <E extends Enum<E>> InterfaceC35473a<E> m143651b(@NotNull InterfaceC39199a<E[]> entriesProvider) {
        C35645f0.m144276p(entriesProvider, "entriesProvider");
        return new EnumEntriesList(entriesProvider.invoke());
    }

    @InterfaceC35332b1(version = "1.8")
    @InterfaceC36762y0
    @NotNull
    /* renamed from: c */
    public static final <E extends Enum<E>> InterfaceC35473a<E> m143652c(@NotNull E[] entries) {
        C35645f0.m144276p(entries, "entries");
        return new EnumEntriesList(entries);
    }
}
