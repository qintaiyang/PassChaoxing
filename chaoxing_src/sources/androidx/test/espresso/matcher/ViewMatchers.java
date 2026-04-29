package androidx.test.espresso.matcher;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.webkit.WebView;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.base.Predicate;
import androidx.test.espresso.core.internal.deps.guava.collect.Iterables;
import androidx.test.espresso.remote.annotation.RemoteMsgConstructor;
import androidx.test.espresso.remote.annotation.RemoteMsgField;
import androidx.test.espresso.util.HumanReadables;
import androidx.test.espresso.util.TreeIterables;
import java.util.Locale;
import java.util.regex.Pattern;
import junit.framework.AssertionFailedError;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.hamcrest.StringDescription;
import org.hamcrest.TypeSafeDiagnosingMatcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ViewMatchers {
    private static final Pattern RESOURCE_ID_PATTERN = Pattern.compile("\\d+");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasChildCountMatcher extends BoundedDiagnosingMatcher<View, ViewGroup> {

        @RemoteMsgField(order = 0)
        private final int childCount;

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(ViewGroup viewGroup, Description description) {
            description.appendText("viewGroup.getChildCount() was ").appendValue(Integer.valueOf(viewGroup.getChildCount()));
            return viewGroup.getChildCount() == this.childCount;
        }

        @RemoteMsgConstructor
        private HasChildCountMatcher(int i11) {
            super(ViewGroup.class);
            this.childCount = i11;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("viewGroup.getChildCount() to be ").appendValue(Integer.valueOf(this.childCount));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasContentDescriptionMatcher extends TypeSafeDiagnosingMatcher<View> {
        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            if (view.getContentDescription() != null) {
                return true;
            }
            description.appendText("view.getContentDescription() was null");
            return false;
        }

        @RemoteMsgConstructor
        private HasContentDescriptionMatcher() {
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getContentDescription() is not null");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasDescendantMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Matcher<View> descendantMatcher;
        private final Matcher<ViewGroup> isViewGroupMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(final View view, Description description) {
            if (!this.isViewGroupMatcher.matches(view)) {
                description.appendText("view ");
                this.isViewGroupMatcher.describeMismatch(view, description);
                return false;
            }
            if (Iterables.filter(TreeIterables.breadthFirstViewTraversal(view), new Predicate() { // from class: androidx.test.espresso.matcher.ViewMatchers$HasDescendantMatcher$$ExternalSyntheticLambda0
                @Override // androidx.test.espresso.core.internal.deps.guava.base.Predicate
                public final boolean apply(Object obj) {
                    return this.f$0.m2187xe0b846ea(view, (View) obj);
                }
            }).iterator().hasNext()) {
                return true;
            }
            description.appendText("no descendant matching ").appendDescriptionOf(this.descendantMatcher).appendText(" was found");
            return false;
        }

        @RemoteMsgConstructor
        private HasDescendantMatcher(Matcher<View> matcher) {
            this.isViewGroupMatcher = Matchers.isA(ViewGroup.class);
            this.descendantMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("(view ").appendDescriptionOf(this.isViewGroupMatcher).appendText(" and has descendant matching ").appendDescriptionOf(this.descendantMatcher).appendText(")");
        }

        /* renamed from: lambda$matchesSafely$0$androidx-test-espresso-matcher-ViewMatchers$HasDescendantMatcher */
        public /* synthetic */ boolean m2187xe0b846ea(View view, View view2) {
            return view2 != view && this.descendantMatcher.matches(view2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasErrorTextMatcher extends BoundedDiagnosingMatcher<View, EditText> {

        @RemoteMsgField(order = 0)
        private final Matcher<String> stringMatcher;

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(EditText editText, Description description) {
            description.appendText("editText.getError() was ").appendValue(editText.getError());
            return this.stringMatcher.matches(editText.getError());
        }

        @RemoteMsgConstructor
        private HasErrorTextMatcher(Matcher<String> matcher) {
            super(EditText.class);
            this.stringMatcher = matcher;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("editText.getError() to match ").appendDescriptionOf(this.stringMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasFocusMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final boolean hasFocus;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            boolean zHasFocus = view.hasFocus();
            if (zHasFocus == this.hasFocus) {
                return true;
            }
            description.appendText("view.hasFocus() is ").appendValue(Boolean.valueOf(zHasFocus));
            return false;
        }

        @RemoteMsgConstructor
        private HasFocusMatcher(boolean z11) {
            this.hasFocus = z11;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.hasFocus() is ").appendValue(Boolean.valueOf(this.hasFocus));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasImeActionMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Matcher<Integer> imeActionMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            EditorInfo editorInfo = new EditorInfo();
            if (view.onCreateInputConnection(editorInfo) == null) {
                description.appendText("view.onCreateInputConnection() was null");
                return false;
            }
            int i11 = editorInfo.actionId;
            if (i11 == 0) {
                i11 = editorInfo.imeOptions & 255;
            }
            if (this.imeActionMatcher.matches(Integer.valueOf(i11))) {
                return true;
            }
            description.appendText("editorInfo.actionId ");
            this.imeActionMatcher.describeMismatch(Integer.valueOf(i11), description);
            return false;
        }

        @RemoteMsgConstructor
        private HasImeActionMatcher(Matcher<Integer> matcher) {
            this.imeActionMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("(view.onCreateInputConnection() is not null and editorInfo.actionId ").appendDescriptionOf(this.imeActionMatcher).appendText(")");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasLinksMatcher extends BoundedDiagnosingMatcher<View, TextView> {
        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(TextView textView, Description description) {
            description.appendText("textView.getUrls().length was ").appendValue(Integer.valueOf(textView.getUrls().length));
            return textView.getUrls().length > 0;
        }

        @RemoteMsgConstructor
        private HasLinksMatcher() {
            super(TextView.class);
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("textView.getUrls().length > 0");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasMinimumChildCountMatcher extends BoundedDiagnosingMatcher<View, ViewGroup> {

        @RemoteMsgField(order = 0)
        private final int minChildCount;

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(ViewGroup viewGroup, Description description) {
            description.appendText("viewGroup.getChildCount() was ").appendValue(Integer.valueOf(viewGroup.getChildCount()));
            return viewGroup.getChildCount() >= this.minChildCount;
        }

        @RemoteMsgConstructor
        private HasMinimumChildCountMatcher(int i11) {
            super(ViewGroup.class);
            this.minChildCount = i11;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("viewGroup.getChildCount() to be at least ").appendValue(Integer.valueOf(this.minChildCount));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class HasSiblingMatcher extends TypeSafeDiagnosingMatcher<View> {
        private final Matcher<ViewGroup> parentMatcher;

        @RemoteMsgField(order = 0)
        private final Matcher<View> siblingMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            ViewParent parent = view.getParent();
            if (!this.parentMatcher.matches(parent)) {
                description.appendText("view.getParent() ");
                this.parentMatcher.describeMismatch(parent, description);
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.getChildCount() == 1) {
                description.appendText("no siblings found");
                return false;
            }
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View childAt = viewGroup.getChildAt(i11);
                if (view != childAt && this.siblingMatcher.matches(childAt)) {
                    return true;
                }
            }
            description.appendText("none of the ").appendValue(Integer.valueOf(viewGroup.getChildCount() - 1)).appendText(" siblings match");
            return false;
        }

        @RemoteMsgConstructor
        private HasSiblingMatcher(Matcher<View> matcher) {
            this.parentMatcher = Matchers.isA(ViewGroup.class);
            this.siblingMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("(view.getParent() ").appendDescriptionOf(this.parentMatcher).appendText(" and has a sibling matching ").appendDescriptionOf(this.siblingMatcher).appendText(")");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsAssignableFromMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Class<?> clazz;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            if (this.clazz.isAssignableFrom(view.getClass())) {
                return true;
            }
            description.appendText("view.getClass() was ").appendValue(view.getClass());
            return false;
        }

        @RemoteMsgConstructor
        private IsAssignableFromMatcher(Class<?> cls) {
            this.clazz = (Class) Preconditions.checkNotNull(cls);
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("is assignable from class ").appendValue(this.clazz);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsClickableMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final boolean isClickable;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            boolean zIsClickable = view.isClickable();
            if (zIsClickable == this.isClickable) {
                return true;
            }
            description.appendText("view.isClickable() was ").appendValue(Boolean.valueOf(zIsClickable));
            return false;
        }

        @RemoteMsgConstructor
        private IsClickableMatcher(boolean z11) {
            this.isClickable = z11;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.isClickable() is ").appendValue(Boolean.valueOf(this.isClickable));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsDescendantOfAMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Matcher<View> ancestorMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            boolean zCheckAncestors = checkAncestors(view.getParent());
            if (!zCheckAncestors) {
                description.appendText("none of the ancestors match ").appendDescriptionOf(this.ancestorMatcher);
            }
            return zCheckAncestors;
        }

        @RemoteMsgConstructor
        private IsDescendantOfAMatcher(Matcher<View> matcher) {
            this.ancestorMatcher = matcher;
        }

        private boolean checkAncestors(ViewParent viewParent) {
            if (!(viewParent instanceof View)) {
                return false;
            }
            if (this.ancestorMatcher.matches(viewParent)) {
                return true;
            }
            return checkAncestors(viewParent.getParent());
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("is descendant of a view matching ").appendDescriptionOf(this.ancestorMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsDisplayedMatcher extends TypeSafeDiagnosingMatcher<View> {
        private final Matcher<View> visibilityMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            if (!this.visibilityMatcher.matches(view)) {
                this.visibilityMatcher.describeMismatch(view, description);
                return false;
            }
            if (view.getGlobalVisibleRect(new Rect())) {
                return true;
            }
            description.appendText("view.getGlobalVisibleRect() returned empty rectangle");
            return false;
        }

        @RemoteMsgConstructor
        private IsDisplayedMatcher() {
            this.visibilityMatcher = ViewMatchers.withEffectiveVisibility(Visibility.VISIBLE);
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("(").appendDescriptionOf(this.visibilityMatcher).appendText(" and view.getGlobalVisibleRect() to return non-empty rectangle)");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsDisplayingAtLeastMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        final int areaPercentage;
        private final Matcher<View> visibilityMatchers;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            if (!this.visibilityMatchers.matches(view)) {
                this.visibilityMatchers.describeMismatch(view, description);
                return false;
            }
            if (!view.getGlobalVisibleRect(new Rect())) {
                description.appendText("view was ").appendValue(0).appendText(" percent visible to the user");
                return false;
            }
            Rect screenWithoutStatusBarActionBar = getScreenWithoutStatusBarActionBar(view);
            if (view.getHeight() > screenWithoutStatusBarActionBar.height()) {
                screenWithoutStatusBarActionBar.height();
            } else {
                view.getHeight();
            }
            if (view.getWidth() > screenWithoutStatusBarActionBar.width()) {
                screenWithoutStatusBarActionBar.width();
            } else {
                view.getWidth();
            }
            int iHeight = (int) (((r0.height() * r0.width()) / (Math.min(view.getHeight() * Math.abs(view.getScaleY()), screenWithoutStatusBarActionBar.height()) * Math.min(view.getWidth() * Math.abs(view.getScaleX()), screenWithoutStatusBarActionBar.width()))) * 100.0d);
            if (iHeight >= this.areaPercentage) {
                return true;
            }
            description.appendText("view was ").appendValue(Integer.valueOf(iHeight)).appendText(" percent visible to the user");
            return false;
        }

        @RemoteMsgConstructor
        private IsDisplayingAtLeastMatcher(int i11) {
            this.visibilityMatchers = ViewMatchers.withEffectiveVisibility(Visibility.VISIBLE);
            this.areaPercentage = i11;
        }

        private Rect getScreenWithoutStatusBarActionBar(View view) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) view.getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            int identifier = view.getContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier > 0 ? view.getContext().getResources().getDimensionPixelSize(identifier) : 0;
            TypedValue typedValue = new TypedValue();
            return new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels - (dimensionPixelSize + (view.getContext().getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true) ? TypedValue.complexToDimensionPixelSize(typedValue.data, view.getContext().getResources().getDisplayMetrics()) : 0)));
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("(").appendDescriptionOf(this.visibilityMatchers).appendText(" and view.getGlobalVisibleRect() covers at least ").appendValue(Integer.valueOf(this.areaPercentage)).appendText(" percent of the view's area)");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsEnabledMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final boolean isEnabled;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            boolean zIsEnabled = view.isEnabled();
            if (zIsEnabled == this.isEnabled) {
                return true;
            }
            description.appendText("view.isEnabled() was ").appendValue(Boolean.valueOf(zIsEnabled));
            return false;
        }

        @RemoteMsgConstructor
        private IsEnabledMatcher(boolean z11) {
            this.isEnabled = z11;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.isEnabled() is ").appendValue(Boolean.valueOf(this.isEnabled));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsFocusableMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final boolean isFocusable;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            boolean zIsFocusable = view.isFocusable();
            if (zIsFocusable == this.isFocusable) {
                return true;
            }
            description.appendText("view.isFocusable() was ").appendValue(Boolean.valueOf(zIsFocusable));
            return false;
        }

        @RemoteMsgConstructor
        private IsFocusableMatcher(boolean z11) {
            this.isFocusable = z11;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.isFocusable() is ").appendValue(Boolean.valueOf(this.isFocusable));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsFocusedMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final boolean isFocused;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            boolean zIsFocused = view.isFocused();
            if (zIsFocused == this.isFocused) {
                return true;
            }
            description.appendText("view.isFocused() was ").appendValue(Boolean.valueOf(zIsFocused));
            return false;
        }

        @RemoteMsgConstructor
        private IsFocusedMatcher(boolean z11) {
            this.isFocused = z11;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.isFocused() is ").appendValue(Boolean.valueOf(this.isFocused));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsJavascriptEnabledMatcher extends BoundedDiagnosingMatcher<View, WebView> {
        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(WebView webView, Description description) {
            description.appendText("webView.getSettings().getJavaScriptEnabled() was ").appendValue(Boolean.valueOf(webView.getSettings().getJavaScriptEnabled()));
            return webView.getSettings().getJavaScriptEnabled();
        }

        @RemoteMsgConstructor
        private IsJavascriptEnabledMatcher() {
            super(WebView.class);
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("webView.getSettings().getJavaScriptEnabled() is ").appendValue(Boolean.TRUE);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsRootMatcher extends TypeSafeDiagnosingMatcher<View> {
        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            View rootView = view.getRootView();
            if (rootView == view) {
                return true;
            }
            description.appendText("view.getRootView() was ").appendValue(rootView);
            return false;
        }

        @RemoteMsgConstructor
        private IsRootMatcher() {
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getRootView() to equal view");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class IsSelectedMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final boolean isSelected;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            boolean zIsSelected = view.isSelected();
            if (zIsSelected == this.isSelected) {
                return true;
            }
            description.appendText("view.isSelected() was ").appendValue(Boolean.valueOf(zIsSelected));
            return false;
        }

        @RemoteMsgConstructor
        private IsSelectedMatcher(boolean z11) {
            this.isSelected = z11;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.isSelected() is ").appendValue(Boolean.valueOf(this.isSelected));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class SupportsInputMethodsMatcher extends TypeSafeDiagnosingMatcher<View> {
        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            if (view.onCreateInputConnection(new EditorInfo()) != null) {
                return true;
            }
            description.appendText("view.onCreateInputConnection() was null");
            return false;
        }

        @RemoteMsgConstructor
        private SupportsInputMethodsMatcher() {
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.onCreateInputConnection() is not null");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Visibility {
        VISIBLE(0),
        INVISIBLE(4),
        GONE(8);

        private final int value;

        public static Visibility forViewVisibility(int i11) {
            if (i11 == 0) {
                return VISIBLE;
            }
            if (i11 == 4) {
                return INVISIBLE;
            }
            if (i11 == 8) {
                return GONE;
            }
            throw new IllegalArgumentException("Invalid visibility value <" + i11 + ">");
        }

        public int getValue() {
            return this.value;
        }

        Visibility(int i11) {
            this.value = i11;
        }

        public static Visibility forViewVisibility(View view) {
            return forViewVisibility(view.getVisibility());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithAlphaMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final float alpha;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            float alpha = view.getAlpha();
            if (alpha == this.alpha) {
                return true;
            }
            description.appendText("view.getAlpha() was ").appendValue(Float.valueOf(alpha));
            return false;
        }

        @RemoteMsgConstructor
        private WithAlphaMatcher(float f11) {
            this.alpha = f11;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getAlpha() is ").appendValue(Float.valueOf(this.alpha));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithCharSequenceMatcher extends BoundedDiagnosingMatcher<View, TextView> {
        private String expectedText;

        @RemoteMsgField(order = 1)
        private final TextViewMethod method;

        @RemoteMsgField(order = 0)
        private final int resourceId;
        private String resourceName;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum TextViewMethod {
            GET_TEXT,
            GET_HINT
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(TextView textView, Description description) {
            CharSequence text;
            if (this.expectedText == null) {
                try {
                    this.expectedText = textView.getResources().getString(this.resourceId);
                } catch (Resources.NotFoundException unused) {
                }
                this.resourceName = ViewMatchers.safeGetResourceEntryName(textView.getResources(), this.resourceId);
            }
            int i11 = C22822.f1853x6a05bebb[this.method.ordinal()];
            if (i11 == 1) {
                text = textView.getText();
                description.appendText("view.getText() was ");
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("Unexpected TextView method: " + String.valueOf(this.method));
                }
                text = textView.getHint();
                description.appendText("view.getHint() was ");
            }
            description.appendValue(text);
            String str = this.expectedText;
            return (str == null || text == null || !str.contentEquals(text)) ? false : true;
        }

        @RemoteMsgConstructor
        private WithCharSequenceMatcher(int i11, TextViewMethod textViewMethod) {
            super(TextView.class);
            this.resourceId = i11;
            this.method = textViewMethod;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            int i11 = C22822.f1853x6a05bebb[this.method.ordinal()];
            if (i11 == 1) {
                description.appendText("view.getText()");
            } else if (i11 == 2) {
                description.appendText("view.getHint()");
            }
            description.appendText(" equals string from resource id: ").appendValue(Integer.valueOf(this.resourceId));
            if (this.resourceName != null) {
                description.appendText(" [").appendText(this.resourceName).appendText("]");
            }
            if (this.expectedText != null) {
                description.appendText(" value: ").appendText(this.expectedText);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithCheckBoxStateMatcher<E extends View & Checkable> extends BoundedDiagnosingMatcher<View, E> {

        @RemoteMsgField(order = 0)
        private final Matcher<Boolean> checkStateMatcher;

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(E e11, Description description) {
            boolean zIsChecked = e11.isChecked();
            description.appendText("view.isChecked() was ").appendValue(Boolean.valueOf(zIsChecked));
            return this.checkStateMatcher.matches(Boolean.valueOf(zIsChecked));
        }

        @RemoteMsgConstructor
        private WithCheckBoxStateMatcher(Matcher<Boolean> matcher) {
            super(View.class, Checkable.class, new Class[0]);
            this.checkStateMatcher = matcher;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("view.isChecked() matching: ").appendDescriptionOf(this.checkStateMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithChildMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Matcher<View> childMatcher;
        private final Matcher<ViewGroup> viewGroupMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            if (!this.viewGroupMatcher.matches(view)) {
                description.appendText("view ");
                this.viewGroupMatcher.describeMismatch(view, description);
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                if (this.childMatcher.matches(viewGroup.getChildAt(i11))) {
                    return true;
                }
            }
            description.appendText("All ").appendValue(Integer.valueOf(viewGroup.getChildCount())).appendText(" children did not match");
            return false;
        }

        @RemoteMsgConstructor
        private WithChildMatcher(Matcher<View> matcher) {
            this.viewGroupMatcher = Matchers.isA(ViewGroup.class);
            this.childMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("(view ").appendDescriptionOf(this.viewGroupMatcher).appendText(" and has child matching: ").appendDescriptionOf(this.childMatcher).appendText(")");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithClassNameMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        final Matcher<String> classNameMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            String name = view.getClass().getName();
            if (this.classNameMatcher.matches(name)) {
                return true;
            }
            description.appendText("view.getClass().getName() ");
            this.classNameMatcher.describeMismatch(name, description);
            return false;
        }

        @RemoteMsgConstructor
        private WithClassNameMatcher(Matcher<String> matcher) {
            this.classNameMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getClass().getName() matches: ").appendDescriptionOf(this.classNameMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithContentDescriptionFromIdMatcher extends TypeSafeDiagnosingMatcher<View> {
        private String expectedText;

        @RemoteMsgField(order = 0)
        private final int resourceId;
        private String resourceName;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            if (this.expectedText == null) {
                try {
                    this.expectedText = view.getResources().getString(this.resourceId);
                } catch (Resources.NotFoundException unused) {
                }
                this.resourceName = ViewMatchers.safeGetResourceEntryName(view.getResources(), this.resourceId);
            }
            if (this.expectedText == null) {
                description.appendText("Failed to resolve resource id ").appendValue(Integer.valueOf(this.resourceId));
                return false;
            }
            CharSequence contentDescription = view.getContentDescription();
            if (contentDescription != null && this.expectedText.contentEquals(contentDescription)) {
                return true;
            }
            description.appendText("view.getContentDescription() was ").appendValue(contentDescription);
            return false;
        }

        @RemoteMsgConstructor
        private WithContentDescriptionFromIdMatcher(int i11) {
            this.resourceName = null;
            this.expectedText = null;
            this.resourceId = i11;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getContentDescription() to match resource id ").appendValue(Integer.valueOf(this.resourceId));
            if (this.resourceName != null) {
                description.appendText("[").appendText(this.resourceName).appendText("]");
            }
            if (this.expectedText != null) {
                description.appendText(" with value ").appendValue(this.expectedText);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithContentDescriptionMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Matcher<? extends CharSequence> charSequenceMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            CharSequence contentDescription = view.getContentDescription();
            if (this.charSequenceMatcher.matches(contentDescription)) {
                return true;
            }
            description.appendText("view.getContentDescription() ");
            this.charSequenceMatcher.describeMismatch(contentDescription, description);
            return false;
        }

        @RemoteMsgConstructor
        private WithContentDescriptionMatcher(Matcher<? extends CharSequence> matcher) {
            this.charSequenceMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getContentDescription() ").appendDescriptionOf(this.charSequenceMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithContentDescriptionTextMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Matcher<String> textMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            String string = view.getContentDescription() != null ? view.getContentDescription().toString() : null;
            if (this.textMatcher.matches(string)) {
                return true;
            }
            description.appendText("view.getContentDescription() ");
            this.textMatcher.describeMismatch(string, description);
            return false;
        }

        @RemoteMsgConstructor
        private WithContentDescriptionTextMatcher(Matcher<String> matcher) {
            this.textMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getContentDescription() ").appendDescriptionOf(this.textMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithEffectiveVisibilityMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Visibility visibility;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            if (this.visibility.getValue() != 0) {
                if (view.getVisibility() == this.visibility.getValue()) {
                    return true;
                }
                while (view.getParent() instanceof View) {
                    view = (View) view.getParent();
                    if (view.getVisibility() == this.visibility.getValue()) {
                        return true;
                    }
                }
                description.appendText("neither view nor its ancestors have getVisibility() set to ").appendValue(this.visibility);
                return false;
            }
            if (view.getVisibility() != this.visibility.getValue()) {
                description.appendText("view.getVisibility() was ").appendValue(Visibility.forViewVisibility(view));
                return false;
            }
            while (view.getParent() instanceof View) {
                view = (View) view.getParent();
                if (view.getVisibility() != this.visibility.getValue()) {
                    description.appendText("ancestor ").appendValue(view).appendText("'s getVisibility() was ").appendValue(Visibility.forViewVisibility(view));
                    return false;
                }
            }
            return true;
        }

        @RemoteMsgConstructor
        private WithEffectiveVisibilityMatcher(Visibility visibility) {
            this.visibility = visibility;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view has effective visibility ").appendValue(this.visibility);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithHintMatcher extends BoundedDiagnosingMatcher<View, TextView> {

        @RemoteMsgField(order = 0)
        private final Matcher<String> stringMatcher;

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(TextView textView, Description description) {
            CharSequence hint = textView.getHint();
            description.appendText("view.getHint() was ").appendValue(hint);
            return this.stringMatcher.matches(hint);
        }

        @RemoteMsgConstructor
        private WithHintMatcher(Matcher<String> matcher) {
            super(TextView.class);
            this.stringMatcher = matcher;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("view.getHint() matching: ");
            this.stringMatcher.describeTo(description);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithIdMatcher extends TypeSafeDiagnosingMatcher<View> {
        private Resources resources;

        @RemoteMsgField(order = 0)
        Matcher<Integer> viewIdMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            this.resources = view.getResources();
            boolean zMatches = this.viewIdMatcher.matches(Integer.valueOf(view.getId()));
            if (!zMatches && !(description instanceof Description.NullDescription)) {
                description.appendText("view.getId() was ").appendText(getViewIdString("<" + view.getId() + ">"));
            }
            return zMatches;
        }

        @RemoteMsgConstructor
        private WithIdMatcher(Matcher<Integer> matcher) {
            this.viewIdMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getId() ").appendText(getViewIdString(this.viewIdMatcher.toString()));
        }

        private String getViewIdString(String str) {
            java.util.regex.Matcher matcher = ViewMatchers.RESOURCE_ID_PATTERN.matcher(str);
            StringBuffer stringBuffer = new StringBuffer(str.length());
            while (matcher.find()) {
                if (this.resources != null) {
                    String strGroup = matcher.group();
                    String strSafeGetResourceName = ViewMatchers.safeGetResourceName(this.resources, Integer.parseInt(strGroup));
                    if (strSafeGetResourceName != null) {
                        matcher.appendReplacement(stringBuffer, strGroup + "/" + strSafeGetResourceName);
                    } else {
                        matcher.appendReplacement(stringBuffer, String.format(Locale.ROOT, "%s (resource name not found)", strGroup));
                    }
                }
            }
            matcher.appendTail(stringBuffer);
            return stringBuffer.toString();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithInputTypeMatcher extends BoundedDiagnosingMatcher<View, EditText> {

        @RemoteMsgField(order = 0)
        private final int inputType;

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(EditText editText, Description description) {
            description.appendText("editText.getInputType() was ").appendValue(Integer.valueOf(editText.getInputType()));
            return editText.getInputType() == this.inputType;
        }

        @RemoteMsgConstructor
        private WithInputTypeMatcher(int i11) {
            super(EditText.class);
            this.inputType = i11;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("editText.getInputType() is ").appendValue(Integer.valueOf(this.inputType));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithParentIndexMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final int index;
        private final Matcher<ViewGroup> parentViewGroupMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            ViewParent parent = view.getParent();
            if (!this.parentViewGroupMatcher.matches(parent)) {
                description.appendText("view.getParent() ");
                this.parentViewGroupMatcher.describeMismatch(parent, description);
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            int childCount = viewGroup.getChildCount();
            int i11 = this.index;
            if (childCount <= i11) {
                description.appendText("parent only has ").appendValue(Integer.valueOf(viewGroup.getChildCount())).appendText(" children");
                return false;
            }
            View childAt = viewGroup.getChildAt(i11);
            if (childAt == view) {
                return true;
            }
            description.appendText("child view at index ").appendValue(Integer.valueOf(this.index)).appendText(" was ").appendValue(childAt);
            return false;
        }

        @RemoteMsgConstructor
        private WithParentIndexMatcher(int i11) {
            this.parentViewGroupMatcher = Matchers.isA(ViewGroup.class);
            this.index = i11;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("(view.getParent() ").appendDescriptionOf(this.parentViewGroupMatcher).appendText(" and is at child index ").appendValue(Integer.valueOf(this.index)).appendText(")");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithParentMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Matcher<View> parentMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            ViewParent parent = view.getParent();
            if (this.parentMatcher.matches(parent)) {
                return true;
            }
            description.appendText("view.getParent() ");
            this.parentMatcher.describeMismatch(parent, description);
            return false;
        }

        @RemoteMsgConstructor
        private WithParentMatcher(Matcher<View> matcher) {
            this.parentMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getParent() ").appendDescriptionOf(this.parentMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithResourceNameMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Matcher<String> stringMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            int id2 = view.getId();
            if (id2 == -1) {
                description.appendText("view.getId() was View.NO_ID");
                return false;
            }
            if (view.getResources() == null) {
                description.appendText("view.getResources() was null, can't resolve resource name");
                return false;
            }
            if (ViewMatchers.isViewIdGenerated(id2)) {
                description.appendText("view.getId() was generated by a call to View.generateViewId()");
                return false;
            }
            String strSafeGetResourceEntryName = ViewMatchers.safeGetResourceEntryName(view.getResources(), view.getId());
            if (strSafeGetResourceEntryName == null) {
                description.appendText("view.getId() was ").appendValue(Integer.valueOf(id2)).appendText(" which fails to resolve resource name");
                return false;
            }
            if (this.stringMatcher.matches(strSafeGetResourceEntryName)) {
                return true;
            }
            description.appendText("view.getId() was <").appendText(strSafeGetResourceEntryName).appendText(">");
            return false;
        }

        @RemoteMsgConstructor
        private WithResourceNameMatcher(Matcher<String> matcher) {
            this.stringMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getId()'s resource name should match ").appendDescriptionOf(this.stringMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithSpinnerTextIdMatcher extends BoundedDiagnosingMatcher<View, Spinner> {
        private String expectedText;

        @RemoteMsgField(order = 0)
        private final int resourceId;
        private String resourceName;

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(Spinner spinner, Description description) {
            if (this.expectedText == null) {
                try {
                    this.expectedText = spinner.getResources().getString(this.resourceId);
                } catch (Resources.NotFoundException unused) {
                }
                this.resourceName = ViewMatchers.safeGetResourceEntryName(spinner.getResources(), this.resourceId);
            }
            if (this.expectedText == null) {
                description.appendText("failure to resolve resourceId ").appendValue(Integer.valueOf(this.resourceId));
                return false;
            }
            Object selectedItem = spinner.getSelectedItem();
            if (selectedItem == null) {
                description.appendText("spinner.getSelectedItem() was null");
                return false;
            }
            description.appendText("spinner.getSelectedItem().toString() was ").appendValue(selectedItem.toString());
            return this.expectedText.equals(selectedItem.toString());
        }

        @RemoteMsgConstructor
        private WithSpinnerTextIdMatcher(int i11) {
            super(Spinner.class);
            this.resourceName = null;
            this.expectedText = null;
            this.resourceId = i11;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("spinner.getSelectedItem().toString() to match string from resource id: ").appendValue(Integer.valueOf(this.resourceId));
            if (this.resourceName != null) {
                description.appendText(" [").appendText(this.resourceName).appendText("]");
            }
            if (this.expectedText != null) {
                description.appendText(" value: ").appendText(this.expectedText);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithSpinnerTextMatcher extends BoundedDiagnosingMatcher<View, Spinner> {

        @RemoteMsgField(order = 0)
        private final Matcher<String> stringMatcher;

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(Spinner spinner, Description description) {
            Object selectedItem = spinner.getSelectedItem();
            if (selectedItem == null) {
                description.appendText("spinner.getSelectedItem() was null");
                return false;
            }
            description.appendText("spinner.getSelectedItem().toString() was ").appendValue(selectedItem.toString());
            return this.stringMatcher.matches(spinner.getSelectedItem().toString());
        }

        @RemoteMsgConstructor
        private WithSpinnerTextMatcher(Matcher<String> matcher) {
            super(Spinner.class);
            this.stringMatcher = matcher;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("spinner.getSelectedItem().toString() to match ").appendDescriptionOf(this.stringMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithTagKeyMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final int key;

        @RemoteMsgField(order = 1)
        private final Matcher<?> objectMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            Object tag = view.getTag(this.key);
            if (this.objectMatcher.matches(tag)) {
                return true;
            }
            description.appendText("view.getTag(" + this.key + ") ");
            this.objectMatcher.describeMismatch(tag, description);
            return false;
        }

        @RemoteMsgConstructor
        private WithTagKeyMatcher(int i11, Matcher<?> matcher) {
            this.key = i11;
            this.objectMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getTag(" + this.key + ") ").appendDescriptionOf(this.objectMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithTagValueMatcher extends TypeSafeDiagnosingMatcher<View> {

        @RemoteMsgField(order = 0)
        private final Matcher<Object> tagValueMatcher;

        @Override // org.hamcrest.TypeSafeDiagnosingMatcher
        public boolean matchesSafely(View view, Description description) {
            Object tag = view.getTag();
            if (this.tagValueMatcher.matches(tag)) {
                return true;
            }
            description.appendText("view.getTag() ");
            this.tagValueMatcher.describeMismatch(tag, description);
            return false;
        }

        @RemoteMsgConstructor
        private WithTagValueMatcher(Matcher<Object> matcher) {
            this.tagValueMatcher = matcher;
        }

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText("view.getTag() ").appendDescriptionOf(this.tagValueMatcher);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class WithTextMatcher extends BoundedDiagnosingMatcher<View, TextView> {

        @RemoteMsgField(order = 0)
        private final Matcher<String> stringMatcher;

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public boolean matchesSafely(TextView textView, Description description) {
            String string = textView.getText().toString();
            if (this.stringMatcher.matches(string)) {
                return true;
            }
            description.appendText("view.getText() was ").appendValue(string);
            if (textView.getTransformationMethod() == null) {
                return false;
            }
            CharSequence transformation = textView.getTransformationMethod().getTransformation(string, textView);
            description.appendText(" transformed text was ").appendValue(transformation);
            if (transformation != null) {
                return this.stringMatcher.matches(transformation.toString());
            }
            return false;
        }

        @RemoteMsgConstructor
        private WithTextMatcher(Matcher<String> matcher) {
            super(TextView.class);
            this.stringMatcher = matcher;
        }

        @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
        public void describeMoreTo(Description description) {
            description.appendText("view.getText() with or without transformation to match: ");
            this.stringMatcher.describeTo(description);
        }
    }

    public static <T> void assertThat(T t11, Matcher<T> matcher) {
        assertThat("", t11, matcher);
    }

    public static Matcher<View> hasErrorText(String str) {
        return hasErrorText((Matcher<String>) Matchers.m158112is(str));
    }

    public static Matcher<View> hasImeAction(int i11) {
        return hasImeAction((Matcher<Integer>) Matchers.m158112is(Integer.valueOf(i11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String safeGetResourceEntryName(Resources resources, int i11) {
        try {
            if (isViewIdGenerated(i11)) {
                return null;
            }
            return resources.getResourceEntryName(i11);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String safeGetResourceName(Resources resources, int i11) {
        try {
            if (isViewIdGenerated(i11)) {
                return null;
            }
            return resources.getResourceName(i11);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public static Matcher<View> withContentDescription(int i11) {
        return new WithContentDescriptionFromIdMatcher(i11);
    }

    public static Matcher<View> withHint(int i11) {
        return new WithCharSequenceMatcher(i11, WithCharSequenceMatcher.TextViewMethod.GET_HINT);
    }

    public static Matcher<View> withId(int i11) {
        return withId((Matcher<Integer>) Matchers.m158112is(Integer.valueOf(i11)));
    }

    public static Matcher<View> withResourceName(String str) {
        return withResourceName((Matcher<String>) Matchers.m158112is(str));
    }

    public static Matcher<View> withSpinnerText(int i11) {
        return new WithSpinnerTextIdMatcher(i11);
    }

    public static Matcher<View> withTagKey(int i11) {
        return withTagKey(i11, Matchers.notNullValue());
    }

    public static Matcher<View> withText(int i11) {
        return new WithCharSequenceMatcher(i11, WithCharSequenceMatcher.TextViewMethod.GET_TEXT);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: androidx.test.espresso.matcher.ViewMatchers$2 */
    public static /* synthetic */ class C22822 {

        /* renamed from: $SwitchMap$androidx$test$espresso$matcher$ViewMatchers$WithCharSequenceMatcher$TextViewMethod */
        static final /* synthetic */ int[] f1853x6a05bebb;

        static {
            int[] iArr = new int[WithCharSequenceMatcher.TextViewMethod.values().length];
            f1853x6a05bebb = iArr;
            try {
                iArr[WithCharSequenceMatcher.TextViewMethod.GET_TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1853x6a05bebb[WithCharSequenceMatcher.TextViewMethod.GET_HINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void assertThat(String str, T t11, Matcher<T> matcher) {
        if (matcher.matches(t11)) {
            return;
        }
        StringDescription stringDescription = new StringDescription();
        stringDescription.appendText(str).appendText("\nExpected: ").appendDescriptionOf(matcher).appendText("\n     Got: ").appendText(getMismatchDescriptionString(t11, matcher));
        if (t11 instanceof View) {
            stringDescription.appendText("\nView Details: ").appendText(HumanReadables.describe((View) t11));
        }
        stringDescription.appendText("\n");
        throw new AssertionFailedError(stringDescription.toString());
    }

    public static Matcher<View> doesNotHaveFocus() {
        return new HasFocusMatcher(false);
    }

    private static <T> String getMismatchDescriptionString(T t11, Matcher<T> matcher) {
        StringDescription stringDescription = new StringDescription();
        matcher.describeMismatch(t11, stringDescription);
        String strTrim = stringDescription.toString().trim();
        return strTrim.isEmpty() ? t11.toString() : strTrim;
    }

    public static Matcher<View> hasBackground(int i11) {
        return new HasBackgroundMatcher(i11);
    }

    public static Matcher<View> hasChildCount(int i11) {
        return new HasChildCountMatcher(i11);
    }

    public static Matcher<View> hasContentDescription() {
        return new HasContentDescriptionMatcher();
    }

    public static Matcher<View> hasDescendant(Matcher<View> matcher) {
        return new HasDescendantMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> hasErrorText(Matcher<String> matcher) {
        return new HasErrorTextMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> hasFocus() {
        return new HasFocusMatcher(true);
    }

    public static Matcher<View> hasImeAction(Matcher<Integer> matcher) {
        return new HasImeActionMatcher(matcher);
    }

    public static Matcher<View> hasLinks() {
        return new HasLinksMatcher();
    }

    public static Matcher<View> hasMinimumChildCount(int i11) {
        return new HasMinimumChildCountMatcher(i11);
    }

    public static Matcher<View> hasSibling(Matcher<View> matcher) {
        return new HasSiblingMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> hasTextColor(final int i11) {
        return new BoundedDiagnosingMatcher<View, TextView>(TextView.class) { // from class: androidx.test.espresso.matcher.ViewMatchers.1
            private Context context;

            @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
            public boolean matchesSafely(TextView textView, Description description) {
                this.context = textView.getContext();
                int currentTextColor = textView.getCurrentTextColor();
                int color = Build.VERSION.SDK_INT <= 22 ? this.context.getResources().getColor(i11) : this.context.getColor(i11);
                description.appendText("textView.getCurrentTextColor() was ").appendText(getColorHex(currentTextColor));
                return currentTextColor == color;
            }

            private String getColorHex(int i12) {
                return String.format(Locale.ROOT, "#%02X%06X", Integer.valueOf(Color.alpha(i12) & 255), Integer.valueOf(i12 & 16777215));
            }

            @Override // androidx.test.espresso.matcher.BoundedDiagnosingMatcher
            public void describeMoreTo(Description description) {
                description.appendText("textView.getCurrentTextColor() is color with ");
                Context context = this.context;
                if (context == null) {
                    description.appendText("ID ").appendValue(Integer.valueOf(i11));
                    return;
                }
                description.appendText("value " + getColorHex(Build.VERSION.SDK_INT <= 22 ? context.getResources().getColor(i11) : context.getColor(i11)));
            }
        };
    }

    public static Matcher<View> isAssignableFrom(Class<? extends View> cls) {
        return new IsAssignableFromMatcher(cls);
    }

    public static Matcher<View> isChecked() {
        return withCheckBoxState(Matchers.m158112is(Boolean.TRUE));
    }

    public static Matcher<View> isClickable() {
        return new IsClickableMatcher(true);
    }

    public static Matcher<View> isCompletelyDisplayed() {
        return isDisplayingAtLeast(100);
    }

    public static Matcher<View> isDescendantOfA(Matcher<View> matcher) {
        return new IsDescendantOfAMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> isDisplayed() {
        return new IsDisplayedMatcher();
    }

    public static Matcher<View> isDisplayingAtLeast(int i11) {
        Preconditions.checkArgument(i11 <= 100, "Cannot have over 100 percent: %s", i11);
        Preconditions.checkArgument(i11 > 0, "Must have a positive, non-zero value: %s", i11);
        return new IsDisplayingAtLeastMatcher(i11);
    }

    public static Matcher<View> isEnabled() {
        return new IsEnabledMatcher(true);
    }

    public static Matcher<View> isFocusable() {
        return new IsFocusableMatcher(true);
    }

    public static Matcher<View> isFocused() {
        return new IsFocusedMatcher(true);
    }

    public static Matcher<View> isJavascriptEnabled() {
        return new IsJavascriptEnabledMatcher();
    }

    public static Matcher<View> isNotChecked() {
        return withCheckBoxState(Matchers.m158112is(Boolean.FALSE));
    }

    public static Matcher<View> isNotClickable() {
        return new IsClickableMatcher(false);
    }

    public static Matcher<View> isNotEnabled() {
        return new IsEnabledMatcher(false);
    }

    public static Matcher<View> isNotFocusable() {
        return new IsFocusableMatcher(false);
    }

    public static Matcher<View> isNotFocused() {
        return new IsFocusedMatcher(false);
    }

    public static Matcher<View> isNotSelected() {
        return new IsSelectedMatcher(false);
    }

    public static Matcher<View> isRoot() {
        return new IsRootMatcher();
    }

    public static Matcher<View> isSelected() {
        return new IsSelectedMatcher(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isViewIdGenerated(int i11) {
        return ((-16777216) & i11) == 0 && (i11 & 16777215) != 0;
    }

    public static Matcher<View> supportsInputMethods() {
        return new SupportsInputMethodsMatcher();
    }

    public static Matcher<View> withAlpha(float f11) {
        return new WithAlphaMatcher(f11);
    }

    private static <E extends View & Checkable> Matcher<View> withCheckBoxState(Matcher<Boolean> matcher) {
        return new WithCheckBoxStateMatcher(matcher);
    }

    public static Matcher<View> withChild(Matcher<View> matcher) {
        return new WithChildMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withClassName(Matcher<String> matcher) {
        return new WithClassNameMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withContentDescription(String str) {
        return new WithContentDescriptionTextMatcher(Matchers.m158112is(str));
    }

    public static Matcher<View> withEffectiveVisibility(Visibility visibility) {
        return new WithEffectiveVisibilityMatcher(visibility);
    }

    public static Matcher<View> withHint(String str) {
        return withHint((Matcher<String>) Matchers.m158112is((String) Preconditions.checkNotNull(str)));
    }

    public static Matcher<View> withId(Matcher<Integer> matcher) {
        return new WithIdMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withInputType(int i11) {
        return new WithInputTypeMatcher(i11);
    }

    public static Matcher<View> withParent(Matcher<View> matcher) {
        return new WithParentMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withParentIndex(int i11) {
        Preconditions.checkArgument(i11 >= 0, "Index %s must be >= 0", i11);
        return new WithParentIndexMatcher(i11);
    }

    public static Matcher<View> withResourceName(Matcher<String> matcher) {
        return new WithResourceNameMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withSpinnerText(String str) {
        return withSpinnerText((Matcher<String>) Matchers.m158112is(str));
    }

    public static Matcher<View> withTagKey(int i11, Matcher<?> matcher) {
        return new WithTagKeyMatcher(i11, (Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withTagValue(Matcher<Object> matcher) {
        return new WithTagValueMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withText(String str) {
        return withText((Matcher<String>) Matchers.m158112is(str));
    }

    private ViewMatchers() {
    }

    public static Matcher<View> withContentDescription(Matcher<? extends CharSequence> matcher) {
        return new WithContentDescriptionMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withHint(Matcher<String> matcher) {
        return new WithHintMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withSpinnerText(Matcher<String> matcher) {
        return new WithSpinnerTextMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }

    public static Matcher<View> withSubstring(String str) {
        return withText(Matchers.containsString(str));
    }

    public static Matcher<View> withText(Matcher<String> matcher) {
        return new WithTextMatcher((Matcher) Preconditions.checkNotNull(matcher));
    }
}
