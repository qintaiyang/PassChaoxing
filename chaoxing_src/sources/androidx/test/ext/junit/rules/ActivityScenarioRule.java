package androidx.test.ext.junit.rules;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.test.core.app.ActivityScenario;
import androidx.test.internal.util.Checks;
import org.junit.rules.ExternalResource;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActivityScenarioRule<A extends Activity> extends ExternalResource {

    @Nullable
    private ActivityScenario<A> scenario;
    private final Supplier<ActivityScenario<A>> scenarioSupplier;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public interface Supplier<T> {
        T get();
    }

    public ActivityScenarioRule(final Class<A> activityClass) {
        this.scenarioSupplier = new Supplier() { // from class: androidx.test.ext.junit.rules.ActivityScenarioRule$$ExternalSyntheticLambda1
            @Override // androidx.test.ext.junit.rules.ActivityScenarioRule.Supplier
            public final Object get() {
                return ActivityScenario.launch((Class) Checks.checkNotNull(activityClass));
            }
        };
    }

    @Override // org.junit.rules.ExternalResource
    public void after() {
        this.scenario.close();
    }

    @Override // org.junit.rules.ExternalResource
    public void before() throws Throwable {
        this.scenario = this.scenarioSupplier.get();
    }

    public ActivityScenario<A> getScenario() {
        return (ActivityScenario) Checks.checkNotNull(this.scenario);
    }

    public ActivityScenarioRule(final Class<A> activityClass, @Nullable final Bundle activityOptions) {
        this.scenarioSupplier = new Supplier() { // from class: androidx.test.ext.junit.rules.ActivityScenarioRule$$ExternalSyntheticLambda2
            @Override // androidx.test.ext.junit.rules.ActivityScenarioRule.Supplier
            public final Object get() {
                return ActivityScenario.launch((Class) Checks.checkNotNull(activityClass), activityOptions);
            }
        };
    }

    public ActivityScenarioRule(final Intent startActivityIntent) {
        this.scenarioSupplier = new Supplier() { // from class: androidx.test.ext.junit.rules.ActivityScenarioRule$$ExternalSyntheticLambda0
            @Override // androidx.test.ext.junit.rules.ActivityScenarioRule.Supplier
            public final Object get() {
                return ActivityScenario.launch((Intent) Checks.checkNotNull(startActivityIntent));
            }
        };
    }

    public ActivityScenarioRule(final Intent startActivityIntent, @Nullable final Bundle activityOptions) {
        this.scenarioSupplier = new Supplier() { // from class: androidx.test.ext.junit.rules.ActivityScenarioRule$$ExternalSyntheticLambda3
            @Override // androidx.test.ext.junit.rules.ActivityScenarioRule.Supplier
            public final Object get() {
                return ActivityScenario.launch((Intent) Checks.checkNotNull(startActivityIntent), activityOptions);
            }
        };
    }
}
