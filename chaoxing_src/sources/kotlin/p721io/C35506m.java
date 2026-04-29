package kotlin.p721io;

import java.io.File;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35506m extends C35505l {
    @NotNull
    /* renamed from: O */
    public static final C35501h m143856O(@NotNull File file, @NotNull FileWalkDirection direction) {
        C35645f0.m144276p(file, "<this>");
        C35645f0.m144276p(direction, "direction");
        return new C35501h(file, direction);
    }

    /* renamed from: P */
    public static /* synthetic */ C35501h m143857P(File file, FileWalkDirection fileWalkDirection, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            fileWalkDirection = FileWalkDirection.TOP_DOWN;
        }
        return m143856O(file, fileWalkDirection);
    }

    @NotNull
    /* renamed from: Q */
    public static final C35501h m143858Q(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        return m143856O(file, FileWalkDirection.BOTTOM_UP);
    }

    @NotNull
    /* renamed from: R */
    public static final C35501h m143859R(@NotNull File file) {
        C35645f0.m144276p(file, "<this>");
        return m143856O(file, FileWalkDirection.TOP_DOWN);
    }
}
