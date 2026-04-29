package androidx.room.util;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class ForeignKeyWithSequence implements Comparable<ForeignKeyWithSequence> {

    @NotNull
    private final String from;

    /* renamed from: id */
    private final int f1809id;
    private final int sequence;

    /* renamed from: to */
    @NotNull
    private final String f1810to;

    public ForeignKeyWithSequence(int i11, int i12, @NotNull String from, @NotNull String to2) {
        C35645f0.m144276p(from, "from");
        C35645f0.m144276p(to2, "to");
        this.f1809id = i11;
        this.sequence = i12;
        this.from = from;
        this.f1810to = to2;
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull ForeignKeyWithSequence other) {
        C35645f0.m144276p(other, "other");
        int i11 = this.f1809id - other.f1809id;
        return i11 == 0 ? this.sequence - other.sequence : i11;
    }

    @NotNull
    public final String getFrom() {
        return this.from;
    }

    public final int getId() {
        return this.f1809id;
    }

    public final int getSequence() {
        return this.sequence;
    }

    @NotNull
    public final String getTo() {
        return this.f1810to;
    }
}
