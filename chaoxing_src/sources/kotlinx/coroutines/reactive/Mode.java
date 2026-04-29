package kotlinx.coroutines.reactive;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
enum Mode {
    FIRST("awaitFirst"),
    FIRST_OR_DEFAULT("awaitFirstOrDefault"),
    LAST("awaitLast"),
    SINGLE("awaitSingle"),
    SINGLE_OR_DEFAULT("awaitSingleOrDefault");


    /* renamed from: s */
    @NotNull
    private final String f137343s;

    @NotNull
    public final String getS() {
        return this.f137343s;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.f137343s;
    }

    Mode(String str) {
        this.f137343s = str;
    }
}
