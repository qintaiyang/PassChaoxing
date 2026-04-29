package androidx.window.embedding;

import java.util.Set;
import kotlin.collections.C35427w1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActivityRule extends EmbeddingRule {
    private final boolean alwaysExpand;

    @NotNull
    private final Set<ActivityFilter> filters;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nActivityRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityRule.kt\nandroidx/window/embedding/ActivityRule$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,109:1\n1#2:110\n*E\n"})
    public static final class Builder {
        private boolean alwaysExpand;

        @NotNull
        private final Set<ActivityFilter> filters;

        @Nullable
        private String tag;

        public Builder(@NotNull Set<ActivityFilter> filters) {
            C35645f0.m144276p(filters, "filters");
            this.filters = filters;
        }

        @NotNull
        public final ActivityRule build() {
            return new ActivityRule(this.tag, this.filters, this.alwaysExpand);
        }

        @NotNull
        public final Builder setAlwaysExpand(boolean z11) {
            this.alwaysExpand = z11;
            return this;
        }

        @NotNull
        public final Builder setTag(@Nullable String str) {
            this.tag = str;
            return this;
        }
    }

    public /* synthetic */ ActivityRule(String str, Set set, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, set, (i11 & 4) != 0 ? false : z11);
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityRule) || !super.equals(obj)) {
            return false;
        }
        ActivityRule activityRule = (ActivityRule) obj;
        return C35645f0.m144267g(this.filters, activityRule.filters) && this.alwaysExpand == activityRule.alwaysExpand;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivityRule(@Nullable String str, @NotNull Set<ActivityFilter> filters, boolean z11) {
        super(str);
        C35645f0.m144276p(filters, "filters");
        this.filters = filters;
        this.alwaysExpand = z11;
    }

    public final boolean getAlwaysExpand() {
        return this.alwaysExpand;
    }

    @NotNull
    public final Set<ActivityFilter> getFilters() {
        return this.filters;
    }

    @NotNull
    public final ActivityRule plus$window_release(@NotNull ActivityFilter filter) {
        C35645f0.m144276p(filter, "filter");
        return new ActivityRule(getTag(), C35427w1.m143452D(this.filters, filter), this.alwaysExpand);
    }

    @NotNull
    public String toString() {
        return "ActivityRule:{tag={" + getTag() + "},filters={" + this.filters + "}, alwaysExpand={" + this.alwaysExpand + "}}";
    }

    @Override // androidx.window.embedding.EmbeddingRule
    public int hashCode() {
        return (((super.hashCode() * 31) + this.filters.hashCode()) * 31) + C2556a.m2314a(this.alwaysExpand);
    }
}
