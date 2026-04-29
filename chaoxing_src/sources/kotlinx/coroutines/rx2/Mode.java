package kotlinx.coroutines.rx2;

import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
enum Mode {
    FIRST("awaitFirst"),
    FIRST_OR_DEFAULT("awaitFirstOrDefault"),
    LAST("awaitLast"),
    SINGLE("awaitSingle");


    /* renamed from: s */
    @NotNull
    private final String f137374s;

    @NotNull
    public final String getS() {
        return this.f137374s;
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.f137374s;
    }

    Mode(String str) {
        this.f137374s = str;
    }
}
