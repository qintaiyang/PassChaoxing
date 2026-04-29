package androidx.test.services.events;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.test.services.events.internal.StackTrimmer;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.junit.runner.Description;
import org.junit.runner.notification.Failure;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ParcelableConverter {
    private static final String TAG = "ParcelableConverter";

    @NonNull
    public static AnnotationInfo getAnnotation(@NonNull Annotation javaAnnotation) throws SecurityException {
        ArrayList arrayList = new ArrayList();
        for (Method method : javaAnnotation.annotationType().getDeclaredMethods()) {
            arrayList.add(getAnnotationValue(javaAnnotation, method));
        }
        return new AnnotationInfo(javaAnnotation.annotationType().getName(), arrayList);
    }

    @NonNull
    public static List<AnnotationInfo> getAnnotationsFromArray(@NonNull Annotation[] annotations) {
        ArrayList arrayList = new ArrayList(annotations.length);
        for (Annotation annotation : annotations) {
            arrayList.add(getAnnotation(annotation));
        }
        return arrayList;
    }

    @NonNull
    public static List<AnnotationInfo> getAnnotationsFromCollection(@NonNull Collection<Annotation> annotations) {
        ArrayList arrayList = new ArrayList(annotations.size());
        Iterator<Annotation> it = annotations.iterator();
        while (it.hasNext()) {
            arrayList.add(getAnnotation(it.next()));
        }
        return arrayList;
    }

    @NonNull
    public static List<String> getArrayElements(@Nullable Object obj) {
        ArrayList arrayList = new ArrayList();
        if (obj == null) {
            arrayList.add("<null>");
            return arrayList;
        }
        if (obj.getClass().isArray()) {
            for (int i11 = 0; i11 < Array.getLength(obj); i11++) {
                arrayList.add(Array.get(obj, i11).toString());
            }
        } else {
            if (!(obj instanceof Iterable)) {
                arrayList.add(obj.toString());
                return arrayList;
            }
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
        }
        return arrayList;
    }

    @NonNull
    public static FailureInfo getFailure(@NonNull Failure junitFailure) throws TestEventException {
        return new FailureInfo(junitFailure.getMessage(), junitFailure.getTestHeader(), StackTrimmer.getTrimmedStackTrace(junitFailure), getTestCaseFromDescription(junitFailure.getDescription()));
    }

    @NonNull
    public static List<FailureInfo> getFailuresFromList(@NonNull List<Failure> failures) throws TestEventException {
        ArrayList arrayList = new ArrayList();
        Iterator<Failure> it = failures.iterator();
        while (it.hasNext()) {
            arrayList.add(getFailure(it.next()));
        }
        return arrayList;
    }

    public static boolean isValidJUnitDescription(@NonNull Description description) {
        return !description.equals(Description.TEST_MECHANISM);
    }

    private ParcelableConverter() {
    }

    @NonNull
    private static AnnotationValue getAnnotationValue(@NonNull Annotation javaAnnotation, @NonNull Method annotationField) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        List arrayList;
        String name = annotationField.getName();
        String fieldValuesType = "NULL";
        try {
            Object objInvoke = annotationField.invoke(javaAnnotation, null);
            fieldValuesType = getFieldValuesType(objInvoke);
            arrayList = getArrayElements(objInvoke);
        } catch (Exception e11) {
            Log.e(TAG, "Unable to get annotation values for field '" + name + "': [" + String.valueOf(javaAnnotation) + "]", e11);
            arrayList = new ArrayList();
        }
        return new AnnotationValue(name, arrayList, fieldValuesType);
    }

    @NonNull
    private static String getFieldValuesType(Object fieldValues) {
        return fieldValues.getClass().getSimpleName().replace("[", "").replace("]", "");
    }

    @NonNull
    public static TestCaseInfo getTestCaseFromDescription(@NonNull Description description) throws TestEventException {
        List<AnnotationInfo> annotationsFromArray;
        String methodName;
        if (isValidJUnitDescription(description)) {
            List<AnnotationInfo> annotationsFromCollection = getAnnotationsFromCollection(description.getAnnotations());
            if (description.getTestClass() != null) {
                annotationsFromArray = getAnnotationsFromArray(description.getTestClass().getAnnotations());
            } else {
                annotationsFromArray = Collections.EMPTY_LIST;
            }
            String className = description.getClassName();
            if (description.getMethodName() != null) {
                methodName = description.getMethodName();
            } else {
                methodName = "";
            }
            return new TestCaseInfo(className, methodName, annotationsFromCollection, annotationsFromArray);
        }
        throw new TestEventException("Unexpected description instance: " + String.valueOf(description));
    }
}
