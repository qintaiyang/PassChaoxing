package androidx.test.core.content.p004pm;

import android.content.pm.ApplicationInfo;
import androidx.annotation.Nullable;
import androidx.test.internal.util.Checks;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ApplicationInfoBuilder {

    @Nullable
    private String name;

    @Nullable
    private String packageName;

    public static ApplicationInfoBuilder newBuilder() {
        return new ApplicationInfoBuilder();
    }

    public ApplicationInfo build() {
        Checks.checkNotNull(this.packageName, "Mandatory field 'packageName' missing.");
        ApplicationInfo applicationInfo = new ApplicationInfo();
        applicationInfo.name = this.name;
        applicationInfo.packageName = this.packageName;
        return applicationInfo;
    }

    public ApplicationInfoBuilder setName(@Nullable String name) {
        this.name = name;
        return this;
    }

    public ApplicationInfoBuilder setPackageName(String packageName) {
        this.packageName = packageName;
        return this;
    }

    private ApplicationInfoBuilder() {
    }
}
