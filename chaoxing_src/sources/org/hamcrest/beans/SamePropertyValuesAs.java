package org.hamcrest.beans;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.hamcrest.Description;
import org.hamcrest.DiagnosingMatcher;
import org.hamcrest.Factory;
import org.hamcrest.Matcher;
import org.hamcrest.TypeSafeDiagnosingMatcher;
import org.hamcrest.core.IsEqual;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class SamePropertyValuesAs<T> extends TypeSafeDiagnosingMatcher<T> {
    private final T expectedBean;
    private final List<PropertyMatcher> propertyMatchers;
    private final Set<String> propertyNames;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class PropertyMatcher extends DiagnosingMatcher<Object> {
        private final Matcher<Object> matcher;
        private final String propertyName;
        private final Method readMethod;

        @Override // org.hamcrest.SelfDescribing
        public void describeTo(Description description) {
            description.appendText(this.propertyName + ": ").appendDescriptionOf(this.matcher);
        }

        @Override // org.hamcrest.DiagnosingMatcher
        public boolean matches(Object obj, Description description) {
            Object property = SamePropertyValuesAs.readProperty(this.readMethod, obj);
            if (this.matcher.matches(property)) {
                return true;
            }
            description.appendText(this.propertyName + " ");
            this.matcher.describeMismatch(property, description);
            return false;
        }

        public PropertyMatcher(PropertyDescriptor propertyDescriptor, Object obj) {
            this.propertyName = propertyDescriptor.getDisplayName();
            Method readMethod = propertyDescriptor.getReadMethod();
            this.readMethod = readMethod;
            this.matcher = IsEqual.equalTo(SamePropertyValuesAs.readProperty(readMethod, obj));
        }
    }

    private boolean hasMatchingValues(T t11, Description description) {
        for (PropertyMatcher propertyMatcher : this.propertyMatchers) {
            if (!propertyMatcher.matches(t11)) {
                propertyMatcher.describeMismatch(t11, description);
                return false;
            }
        }
        return true;
    }

    private boolean hasNoExtraProperties(T t11, Description description) {
        Set<String> setPropertyNamesFrom = propertyNamesFrom(PropertyUtil.propertyDescriptorsFor(t11, Object.class));
        setPropertyNamesFrom.removeAll(this.propertyNames);
        if (setPropertyNamesFrom.isEmpty()) {
            return true;
        }
        description.appendText("has extra properties called " + setPropertyNamesFrom);
        return false;
    }

    private boolean isCompatibleType(T t11, Description description) {
        if (this.expectedBean.getClass().isAssignableFrom(t11.getClass())) {
            return true;
        }
        description.appendText("is incompatible type: " + t11.getClass().getSimpleName());
        return false;
    }

    private static <T> List<PropertyMatcher> propertyMatchersFor(T t11, PropertyDescriptor[] propertyDescriptorArr) {
        ArrayList arrayList = new ArrayList(propertyDescriptorArr.length);
        for (PropertyDescriptor propertyDescriptor : propertyDescriptorArr) {
            arrayList.add(new PropertyMatcher(propertyDescriptor, t11));
        }
        return arrayList;
    }

    private static Set<String> propertyNamesFrom(PropertyDescriptor[] propertyDescriptorArr) {
        HashSet hashSet = new HashSet();
        for (PropertyDescriptor propertyDescriptor : propertyDescriptorArr) {
            hashSet.add(propertyDescriptor.getDisplayName());
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Object readProperty(Method method, Object obj) {
        try {
            return method.invoke(obj, PropertyUtil.NO_ARGUMENTS);
        } catch (Exception e11) {
            throw new IllegalArgumentException("Could not invoke " + method + " on " + obj, e11);
        }
    }

    @Factory
    public static <T> Matcher<T> samePropertyValuesAs(T t11) {
        return new SamePropertyValuesAs(t11);
    }

    @Override // org.hamcrest.SelfDescribing
    public void describeTo(Description description) {
        description.appendText("same property values as " + this.expectedBean.getClass().getSimpleName()).appendList(" [", ", ", "]", this.propertyMatchers);
    }

    public SamePropertyValuesAs(T t11) throws IllegalArgumentException {
        PropertyDescriptor[] propertyDescriptorArrPropertyDescriptorsFor = PropertyUtil.propertyDescriptorsFor(t11, Object.class);
        this.expectedBean = t11;
        this.propertyNames = propertyNamesFrom(propertyDescriptorArrPropertyDescriptorsFor);
        this.propertyMatchers = propertyMatchersFor(t11, propertyDescriptorArrPropertyDescriptorsFor);
    }

    @Override // org.hamcrest.TypeSafeDiagnosingMatcher
    public boolean matchesSafely(T t11, Description description) {
        if (isCompatibleType(t11, description) && hasNoExtraProperties(t11, description) && hasMatchingValues(t11, description)) {
            return true;
        }
        return false;
    }
}
