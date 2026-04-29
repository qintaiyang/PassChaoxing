package androidx.test.espresso.matcher;

import android.app.Activity;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import android.view.View;
import androidx.test.espresso.Root;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.collect.Lists;
import androidx.test.espresso.remote.annotation.RemoteMsgConstructor;
import androidx.test.espresso.remote.annotation.RemoteMsgField;
import androidx.test.runner.lifecycle.ActivityLifecycleMonitorRegistry;
import androidx.test.runner.lifecycle.Stage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.hamcrest.TypeSafeMatcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RootMatchers {
    public static final Matcher<Root> DEFAULT = Matchers.allOf(hasWindowLayoutParams(), Matchers.allOf(Matchers.anyOf(Matchers.allOf(isDialog(), withDecorView(hasWindowFocus())), isSubwindowOfCurrentActivity()), isFocusable()));
    private static final String TAG = "RootMatchers";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasWindowFocus extends TypeSafeMatcher<View> {
        @Override // org.hamcrest.TypeSafeMatcher
        public boolean matchesSafely(View view) {
            return view.hasWindowFocus();
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("has window focus");
        }

        @RemoteMsgConstructor
        public HasWindowFocus() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasWindowLayoutParams extends TypeSafeMatcher<Root> {
        @Override // org.hamcrest.TypeSafeMatcher
        public boolean matchesSafely(Root root) {
            return root.getWindowLayoutParams().isPresent();
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("has window layout params");
        }

        @RemoteMsgConstructor
        public HasWindowLayoutParams() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsDialog extends TypeSafeMatcher<Root> {
        @Override // org.hamcrest.TypeSafeMatcher
        public boolean matchesSafely(Root root) {
            int i11 = root.getWindowLayoutParams().get().type;
            return i11 != 1 && i11 < 99 && root.getDecorView().getWindowToken() == root.getDecorView().getApplicationWindowToken();
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("is dialog");
        }

        @RemoteMsgConstructor
        public IsDialog() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsFocusable extends TypeSafeMatcher<Root> {
        @Override // org.hamcrest.TypeSafeMatcher
        public boolean matchesSafely(Root root) {
            return (root.getWindowLayoutParams().get().flags & 8) != 8;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("is focusable");
        }

        @RemoteMsgConstructor
        public IsFocusable() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsPlatformPopup extends TypeSafeMatcher<Root> {
        @Override // org.hamcrest.TypeSafeMatcher
        public boolean matchesSafely(Root root) {
            return RootMatchers.withDecorView(ViewMatchers.withClassName(Matchers.m158112is(Build.VERSION.SDK_INT >= 23 ? "android.widget.PopupWindow$PopupDecorView" : "android.widget.PopupWindow$PopupViewContainer"))).matches(root);
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("with decor view of type PopupWindow$PopupViewContainer");
        }

        @RemoteMsgConstructor
        public IsPlatformPopup() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsSubwindowOfCurrentActivity extends TypeSafeMatcher<Root> {
        @Override // org.hamcrest.TypeSafeMatcher
        public boolean matchesSafely(Root root) {
            return RootMatchers.getResumedActivityTokens().contains(root.getDecorView().getApplicationWindowToken());
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("is subwindow of current activity");
        }

        @RemoteMsgConstructor
        public IsSubwindowOfCurrentActivity() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsSystemAlertWindow extends TypeSafeMatcher<Root> {
        @Override // org.hamcrest.TypeSafeMatcher
        public boolean matchesSafely(Root root) {
            int i11 = root.getWindowLayoutParams().get().type;
            return i11 > 2000 && i11 < 2999 && root.getDecorView().getWindowToken() == root.getDecorView().getApplicationWindowToken();
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("is system alert window");
        }

        @RemoteMsgConstructor
        public IsSystemAlertWindow() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsTouchable extends TypeSafeMatcher<Root> {
        @Override // org.hamcrest.TypeSafeMatcher
        public boolean matchesSafely(Root root) {
            return (root.getWindowLayoutParams().get().flags & 16) != 16;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("is touchable");
        }

        @RemoteMsgConstructor
        public IsTouchable() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithDecorView extends TypeSafeMatcher<Root> {

        @RemoteMsgField(order = 0)
        private final Matcher<View> decorViewMatcher;

        @Override // org.hamcrest.TypeSafeMatcher
        public boolean matchesSafely(Root root) {
            return this.decorViewMatcher.matches(root.getDecorView());
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("with decor view ");
            this.decorViewMatcher.describeTo(description);
        }

        @RemoteMsgConstructor
        public WithDecorView(Matcher<View> matcher) {
            this.decorViewMatcher = matcher;
        }
    }

    private static Matcher<View> hasWindowFocus() {
        return new HasWindowFocus();
    }

    public static Matcher<Root> hasWindowLayoutParams() {
        return new HasWindowLayoutParams();
    }

    public static Matcher<Root> isDialog() {
        return new IsDialog();
    }

    public static Matcher<Root> isFocusable() {
        return new IsFocusable();
    }

    public static Matcher<Root> isPlatformPopup() {
        return new IsPlatformPopup();
    }

    private static Matcher<Root> isSubwindowOfCurrentActivity() {
        return new IsSubwindowOfCurrentActivity();
    }

    public static Matcher<Root> isSystemAlertWindow() {
        return new IsSystemAlertWindow();
    }

    public static Matcher<Root> isTouchable() {
        return new IsTouchable();
    }

    private RootMatchers() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<IBinder> getResumedActivityTokens() {
        Collection<Activity> activitiesInStage = ActivityLifecycleMonitorRegistry.getInstance().getActivitiesInStage(Stage.RESUMED);
        if (activitiesInStage.isEmpty()) {
            Log.w(TAG, "suppressed: NoActivityResumedException(\"At least one activity should be in RESUMED stage.\"");
        }
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        Iterator<Activity> it = activitiesInStage.iterator();
        while (it.hasNext()) {
            arrayListNewArrayList.add(it.next().getWindow().getDecorView().getApplicationWindowToken());
        }
        return arrayListNewArrayList;
    }

    public static Matcher<Root> withDecorView(Matcher<View> matcher) {
        Preconditions.checkNotNull(matcher);
        return new WithDecorView(matcher);
    }
}
