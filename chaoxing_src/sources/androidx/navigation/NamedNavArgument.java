package androidx.navigation;

import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class NamedNavArgument {

    @NotNull
    private final NavArgument argument;

    @NotNull
    private final String name;

    public NamedNavArgument(@NotNull String name, @NotNull NavArgument argument) {
        C35645f0.m144276p(name, "name");
        C35645f0.m144276p(argument, "argument");
        this.name = name;
        this.argument = argument;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final NavArgument component2() {
        return this.argument;
    }

    @NotNull
    public final NavArgument getArgument() {
        return this.argument;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }
}
