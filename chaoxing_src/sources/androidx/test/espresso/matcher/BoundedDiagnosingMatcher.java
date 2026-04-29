package androidx.test.espresso.matcher;

import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import java.util.ArrayList;
import org.hamcrest.BaseMatcher;
import org.hamcrest.Description;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;
import org.hamcrest.StringDescription;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class BoundedDiagnosingMatcher<S, T extends S> extends BaseMatcher<S> {
    private final Matcher<Class<?>> matcher;

    public BoundedDiagnosingMatcher(Class<? extends S> cls) {
        this.matcher = Matchers.instanceOf((Class) Preconditions.checkNotNull(cls));
    }

    public abstract void describeMoreTo(Description description);

    public abstract boolean matchesSafely(T t11, Description description);

    @Override // org.hamcrest.BaseMatcher, org.hamcrest.Matcher
    public final void describeMismatch(Object obj, Description description) {
        if (obj == null) {
            description.appendText("was null");
        } else if (this.matcher.matches(obj)) {
            matchesSafely(obj, description);
        } else {
            this.matcher.describeMismatch(obj, description);
        }
    }

    @Override // org.hamcrest.SelfDescribing
    public final void describeTo(Description description) {
        this.matcher.describeTo(description);
        StringDescription stringDescription = new StringDescription();
        describeMoreTo(stringDescription);
        String string = stringDescription.toString();
        if (string.isEmpty()) {
            return;
        }
        description.appendText(" and ").appendText(string);
    }

    @Override // org.hamcrest.Matcher
    public final boolean matches(Object obj) {
        return obj != null && this.matcher.matches(obj) && matchesSafely(obj, Description.NONE);
    }

    public BoundedDiagnosingMatcher(Class<? extends S> cls, Class<?> cls2, Class<?>... clsArr) {
        ArrayList arrayList = new ArrayList(clsArr.length + 2);
        arrayList.add(Matchers.instanceOf((Class) Preconditions.checkNotNull(cls)));
        Preconditions.checkNotNull(clsArr);
        arrayList.add(Matchers.instanceOf((Class) Preconditions.checkNotNull(cls2)));
        Preconditions.checkArgument(cls2.isInterface());
        for (Class<?> cls3 : clsArr) {
            arrayList.add(Matchers.instanceOf((Class) Preconditions.checkNotNull(cls3)));
            Preconditions.checkArgument(cls3.isInterface());
        }
        this.matcher = Matchers.allOf(arrayList);
    }
}
