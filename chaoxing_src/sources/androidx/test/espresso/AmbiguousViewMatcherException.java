package androidx.test.espresso;

import android.view.View;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.collect.ImmutableSet;
import androidx.test.espresso.core.internal.deps.guava.collect.Lists;
import androidx.test.espresso.util.HumanReadables;
import androidx.test.internal.platform.util.TestOutputEmitter;
import java.util.ArrayList;
import java.util.Locale;
import org.hamcrest.Matcher;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class AmbiguousViewMatcherException extends RuntimeException implements RootViewException {
    private View[] others;
    private View rootView;
    private View view1;
    private View view2;
    private Matcher<? super View> viewMatcher;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private View[] others;
        private View rootView;
        private View view1;
        private View view2;
        private Matcher<? super View> viewMatcher;
        private boolean includeViewHierarchy = true;
        private int maxMsgLen = Integer.MAX_VALUE;
        private String viewHierarchyFile = null;

        public AmbiguousViewMatcherException build() {
            Preconditions.checkNotNull(this.viewMatcher);
            Preconditions.checkNotNull(this.rootView);
            Preconditions.checkNotNull(this.view1);
            Preconditions.checkNotNull(this.view2);
            Preconditions.checkNotNull(this.others);
            return new AmbiguousViewMatcherException(this);
        }

        public Builder includeViewHierarchy(boolean z11) {
            this.includeViewHierarchy = z11;
            return this;
        }

        public Builder withMaxMsgLen(int i11) {
            this.maxMsgLen = i11;
            return this;
        }

        public Builder withOtherAmbiguousViews(View... viewArr) {
            this.others = viewArr;
            return this;
        }

        public Builder withRootView(View view) {
            this.rootView = view;
            return this;
        }

        public Builder withView1(View view) {
            this.view1 = view;
            return this;
        }

        public Builder withView2(View view) {
            this.view2 = view;
            return this;
        }

        public Builder withViewHierarchyFile(String str) {
            this.viewHierarchyFile = str;
            return this;
        }

        public Builder withViewMatcher(Matcher<? super View> matcher) {
            this.viewMatcher = matcher;
            return this;
        }

        public Builder from(AmbiguousViewMatcherException ambiguousViewMatcherException) {
            this.viewMatcher = ambiguousViewMatcherException.viewMatcher;
            this.rootView = ambiguousViewMatcherException.rootView;
            this.view1 = ambiguousViewMatcherException.view1;
            this.view2 = ambiguousViewMatcherException.view2;
            this.others = ambiguousViewMatcherException.others;
            return this;
        }
    }

    private AmbiguousViewMatcherException(Builder builder) {
        this(getErrorMessage(builder));
        this.viewMatcher = builder.viewMatcher;
        this.rootView = builder.rootView;
        this.view1 = builder.view1;
        this.view2 = builder.view2;
        this.others = builder.others;
    }

    @Override // androidx.test.espresso.RootViewException
    public View getRootView() {
        return this.rootView;
    }

    private static String getErrorMessage(Builder builder) {
        if (builder.includeViewHierarchy) {
            ArrayList arrayListNewArrayList = Lists.newArrayList(ImmutableSet.builder().add((Object[]) new View[]{builder.view1, builder.view2}).add((Object[]) builder.others).build());
            StringBuilder sb2 = new StringBuilder();
            int size = arrayListNewArrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 < size) {
                    if (i11 < 5) {
                        int i12 = i11 + 1;
                        sb2.append(String.format(Locale.ROOT, "\n- [%d] %s", Integer.valueOf(i12), HumanReadables.describe((View) arrayListNewArrayList.get(i11))));
                        i11 = i12;
                    } else {
                        sb2.append(String.format(Locale.ROOT, "\n- [truncated, listing 5 out of %d views].", Integer.valueOf(size)));
                        break;
                    }
                } else {
                    break;
                }
            }
            String viewHierarchyErrorMessage = HumanReadables.getViewHierarchyErrorMessage(builder.rootView, arrayListNewArrayList, String.format(Locale.ROOT, "'%s' matches %d views in the hierarchy:%s", builder.viewMatcher, Integer.valueOf(size), sb2), "****MATCHES****", builder.maxMsgLen);
            if (builder.viewHierarchyFile != null) {
                return viewHierarchyErrorMessage + String.format("\nThe complete view hierarchy is available in artifact file '%s'.", builder.viewHierarchyFile);
            }
            return viewHierarchyErrorMessage;
        }
        return String.format(Locale.ROOT, "Multiple ambiguous views found for matcher %s", builder.viewMatcher);
    }

    private AmbiguousViewMatcherException(String str) {
        super(str);
        TestOutputEmitter.dumpThreadStates("ThreadState-AmbiguousViewMatcherException.txt");
    }
}
