package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ActivityComponentInfo;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nMatcherUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MatcherUtils.kt\nandroidx/window/embedding/MatcherUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,136:1\n1#2:137\n*E\n"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class MatcherUtils {

    @NotNull
    public static final MatcherUtils INSTANCE = new MatcherUtils();
    public static final boolean sDebugMatchers = false;

    @NotNull
    public static final String sMatchersTag = "SplitRuleResolution";

    private final boolean wildcardMatch(String str, String str2) {
        if (!C36680l0.m150209n3(str2, "*", false, 2, null)) {
            return false;
        }
        if (C35645f0.m144267g(str2, "*")) {
            return true;
        }
        if (C36680l0.m150107J3(str2, "*", 0, false, 6, null) != C36680l0.m150152Y3(str2, "*", 0, false, 6, null) || !C36670g0.m149919b2(str2, "*", false, 2, null)) {
            throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end");
        }
        String strSubstring = str2.substring(0, str2.length() - 1);
        C35645f0.m144275o(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return C36670g0.m149884J2(str, strSubstring, false, 2, null);
    }

    public final boolean areComponentsMatching$window_release(@Nullable ActivityComponentInfo activityComponentInfo, @NotNull ActivityComponentInfo ruleComponent) {
        C35645f0.m144276p(ruleComponent, "ruleComponent");
        if (activityComponentInfo == null) {
            return C35645f0.m144267g(ruleComponent.getPackageName(), "*") && C35645f0.m144267g(ruleComponent.getClassName(), "*");
        }
        if (C36680l0.m150209n3(activityComponentInfo.toString(), "*", false, 2, null)) {
            throw new IllegalArgumentException("Wildcard can only be part of the rule.");
        }
        return (C35645f0.m144267g(activityComponentInfo.getPackageName(), ruleComponent.getPackageName()) || wildcardMatch(activityComponentInfo.getPackageName(), ruleComponent.getPackageName())) && (C35645f0.m144267g(activityComponentInfo.getClassName(), ruleComponent.getClassName()) || wildcardMatch(activityComponentInfo.getClassName(), ruleComponent.getClassName()));
    }

    public final boolean isActivityMatching$window_release(@NotNull Activity activity, @NotNull ActivityComponentInfo ruleComponent) {
        C35645f0.m144276p(activity, "activity");
        C35645f0.m144276p(ruleComponent, "ruleComponent");
        ComponentName componentName = activity.getComponentName();
        C35645f0.m144275o(componentName, "activity.componentName");
        if (areComponentsMatching$window_release(new ActivityComponentInfo(componentName), ruleComponent)) {
            return true;
        }
        Intent intent = activity.getIntent();
        if (intent != null) {
            return INSTANCE.isIntentMatching$window_release(intent, ruleComponent);
        }
        return false;
    }

    public final boolean isIntentMatching$window_release(@NotNull Intent intent, @NotNull ActivityComponentInfo ruleComponent) {
        String str;
        C35645f0.m144276p(intent, "intent");
        C35645f0.m144276p(ruleComponent, "ruleComponent");
        ComponentName component = intent.getComponent();
        if (areComponentsMatching$window_release(component != null ? new ActivityComponentInfo(component) : null, ruleComponent)) {
            return true;
        }
        if (intent.getComponent() == null && (str = intent.getPackage()) != null) {
            return (C35645f0.m144267g(str, ruleComponent.getPackageName()) || wildcardMatch(str, ruleComponent.getPackageName())) && C35645f0.m144267g(ruleComponent.getClassName(), "*");
        }
        return false;
    }

    public final void validateComponentName$window_release(@NotNull String packageName, @NotNull String className) {
        C35645f0.m144276p(packageName, "packageName");
        C35645f0.m144276p(className, "className");
        if (packageName.length() <= 0) {
            throw new IllegalArgumentException("Package name must not be empty");
        }
        if (className.length() <= 0) {
            throw new IllegalArgumentException("Activity class name must not be empty");
        }
        if (C36680l0.m150209n3(packageName, "*", false, 2, null) && C36680l0.m150107J3(packageName, "*", 0, false, 6, null) != packageName.length() - 1) {
            throw new IllegalArgumentException("Wildcard in package name is only allowed at the end.");
        }
        if (C36680l0.m150209n3(className, "*", false, 2, null) && C36680l0.m150107J3(className, "*", 0, false, 6, null) != className.length() - 1) {
            throw new IllegalArgumentException("Wildcard in class name is only allowed at the end.");
        }
    }

    private MatcherUtils() {
    }
}
