package androidx.window.embedding;

import android.app.Activity;
import android.os.IBinder;
import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SplitInfo {

    @NotNull
    private final ActivityStack primaryActivityStack;

    @NotNull
    private final ActivityStack secondaryActivityStack;

    @NotNull
    private final SplitAttributes splitAttributes;

    @NotNull
    private final IBinder token;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitInfo)) {
            return false;
        }
        SplitInfo splitInfo = (SplitInfo) obj;
        return C35645f0.m144267g(this.primaryActivityStack, splitInfo.primaryActivityStack) && C35645f0.m144267g(this.secondaryActivityStack, splitInfo.secondaryActivityStack) && C35645f0.m144267g(this.splitAttributes, splitInfo.splitAttributes) && C35645f0.m144267g(this.token, splitInfo.token);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public SplitInfo(@NotNull ActivityStack primaryActivityStack, @NotNull ActivityStack secondaryActivityStack, @NotNull SplitAttributes splitAttributes, @NotNull IBinder token) {
        C35645f0.m144276p(primaryActivityStack, "primaryActivityStack");
        C35645f0.m144276p(secondaryActivityStack, "secondaryActivityStack");
        C35645f0.m144276p(splitAttributes, "splitAttributes");
        C35645f0.m144276p(token, "token");
        this.primaryActivityStack = primaryActivityStack;
        this.secondaryActivityStack = secondaryActivityStack;
        this.splitAttributes = splitAttributes;
        this.token = token;
    }

    public final boolean contains(@NotNull Activity activity) {
        C35645f0.m144276p(activity, "activity");
        return this.primaryActivityStack.contains(activity) || this.secondaryActivityStack.contains(activity);
    }

    @NotNull
    public final ActivityStack getPrimaryActivityStack() {
        return this.primaryActivityStack;
    }

    @NotNull
    public final ActivityStack getSecondaryActivityStack() {
        return this.secondaryActivityStack;
    }

    @NotNull
    public final SplitAttributes getSplitAttributes() {
        return this.splitAttributes;
    }

    @NotNull
    public final IBinder getToken$window_release() {
        return this.token;
    }

    public int hashCode() {
        return (((((this.primaryActivityStack.hashCode() * 31) + this.secondaryActivityStack.hashCode()) * 31) + this.splitAttributes.hashCode()) * 31) + this.token.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SplitInfo:{");
        sb2.append("primaryActivityStack=" + this.primaryActivityStack + ", ");
        sb2.append("secondaryActivityStack=" + this.secondaryActivityStack + ", ");
        sb2.append("splitAttributes=" + this.splitAttributes + ", ");
        StringBuilder sb3 = new StringBuilder();
        sb3.append("token=");
        sb3.append(this.token);
        sb2.append(sb3.toString());
        sb2.append(C37850f.f139769d);
        String string = sb2.toString();
        C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
