package androidx.activity;

import android.content.res.Resources;
import androidx.annotation.ColorInt;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class SystemBarStyle {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final int darkScrim;

    @NotNull
    private final InterfaceC39210l<Resources, Boolean> detectDarkMode;
    private final int lightScrim;
    private final int nightMode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @InterfaceC38926k
        @InterfaceC38930o
        @NotNull
        public final SystemBarStyle auto(@ColorInt int i11, @ColorInt int i12) {
            return auto$default(this, i11, i12, null, 4, null);
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SystemBarStyle auto$default(Companion companion, int i11, int i12, InterfaceC39210l interfaceC39210l, int i13, Object obj) {
            if ((i13 & 4) != 0) {
                interfaceC39210l = new InterfaceC39210l<Resources, Boolean>() { // from class: androidx.activity.SystemBarStyle$Companion$auto$1
                    @Override // q50.InterfaceC39210l
                    @NotNull
                    public final Boolean invoke(@NotNull Resources resources) {
                        C35645f0.m144276p(resources, "resources");
                        return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
                    }
                };
            }
            return companion.auto(i11, i12, interfaceC39210l);
        }

        @InterfaceC38926k
        @InterfaceC38930o
        @NotNull
        public final SystemBarStyle auto(@ColorInt int i11, @ColorInt int i12, @NotNull InterfaceC39210l<? super Resources, Boolean> detectDarkMode) {
            C35645f0.m144276p(detectDarkMode, "detectDarkMode");
            return new SystemBarStyle(i11, i12, 0, detectDarkMode, null);
        }

        @InterfaceC38930o
        @NotNull
        public final SystemBarStyle dark(@ColorInt int i11) {
            return new SystemBarStyle(i11, i11, 2, new InterfaceC39210l<Resources, Boolean>() { // from class: androidx.activity.SystemBarStyle$Companion$dark$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull Resources resources) {
                    C35645f0.m144276p(resources, "<anonymous parameter 0>");
                    return Boolean.TRUE;
                }
            }, null);
        }

        @InterfaceC38930o
        @NotNull
        public final SystemBarStyle light(@ColorInt int i11, @ColorInt int i12) {
            return new SystemBarStyle(i11, i12, 1, new InterfaceC39210l<Resources, Boolean>() { // from class: androidx.activity.SystemBarStyle$Companion$light$1
                @Override // q50.InterfaceC39210l
                @NotNull
                public final Boolean invoke(@NotNull Resources resources) {
                    C35645f0.m144276p(resources, "<anonymous parameter 0>");
                    return Boolean.FALSE;
                }
            }, null);
        }
    }

    public /* synthetic */ SystemBarStyle(int i11, int i12, int i13, InterfaceC39210l interfaceC39210l, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, i12, i13, interfaceC39210l);
    }

    @InterfaceC38926k
    @InterfaceC38930o
    @NotNull
    public static final SystemBarStyle auto(@ColorInt int i11, @ColorInt int i12) {
        return Companion.auto(i11, i12);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private SystemBarStyle(int i11, int i12, int i13, InterfaceC39210l<? super Resources, Boolean> interfaceC39210l) {
        this.lightScrim = i11;
        this.darkScrim = i12;
        this.nightMode = i13;
        this.detectDarkMode = interfaceC39210l;
    }

    @InterfaceC38926k
    @InterfaceC38930o
    @NotNull
    public static final SystemBarStyle auto(@ColorInt int i11, @ColorInt int i12, @NotNull InterfaceC39210l<? super Resources, Boolean> interfaceC39210l) {
        return Companion.auto(i11, i12, interfaceC39210l);
    }

    @InterfaceC38930o
    @NotNull
    public static final SystemBarStyle dark(@ColorInt int i11) {
        return Companion.dark(i11);
    }

    @InterfaceC38930o
    @NotNull
    public static final SystemBarStyle light(@ColorInt int i11, @ColorInt int i12) {
        return Companion.light(i11, i12);
    }

    public final int getDarkScrim$activity_release() {
        return this.darkScrim;
    }

    @NotNull
    public final InterfaceC39210l<Resources, Boolean> getDetectDarkMode$activity_release() {
        return this.detectDarkMode;
    }

    public final int getNightMode$activity_release() {
        return this.nightMode;
    }

    public final int getScrim$activity_release(boolean z11) {
        return z11 ? this.darkScrim : this.lightScrim;
    }

    public final int getScrimWithEnforcedContrast$activity_release(boolean z11) {
        if (this.nightMode == 0) {
            return 0;
        }
        return z11 ? this.darkScrim : this.lightScrim;
    }
}
