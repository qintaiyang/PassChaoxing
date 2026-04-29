package androidx.test.services.events.internal;

import com.alibaba.android.arouter.utils.C3734b;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
final class Throwables {
    private static final String[] TEST_FRAMEWORK_METHOD_NAME_PREFIXES = {"org.junit.runner.", "org.junit.runners.", "org.junit.experimental.runners.", "org.junit.internal.", "junit."};
    private static final String[] TEST_FRAMEWORK_TEST_METHOD_NAME_PREFIXES = {"org.junit.internal.StackTracesTest"};
    private static final String[] REFLECTION_METHOD_NAME_PREFIXES = {"sun.reflect.", "java.lang.reflect.", "jdk.internal.reflect.", "org.junit.rules.RunRules.<init>(", "org.junit.rules.RunRules.applyAll(", "org.junit.runners.BlockJUnit4ClassRunner.withMethodRules(", "junit.framework.TestCase.runBare("};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static abstract class State {
        public static final State PROCESSING_OTHER_CODE = new C23331("PROCESSING_OTHER_CODE", 0);
        public static final State PROCESSING_TEST_FRAMEWORK_CODE = new C23342("PROCESSING_TEST_FRAMEWORK_CODE", 1);
        public static final State PROCESSING_REFLECTION_CODE = new C23353("PROCESSING_REFLECTION_CODE", 2);
        public static final State DONE = new C23364("DONE", 3);
        private static final /* synthetic */ State[] $VALUES = $values();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.test.services.events.internal.Throwables$State$1 */
        public enum C23331 extends State {
            private C23331(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // androidx.test.services.events.internal.Throwables.State
            public State processLine(String methodName) {
                if (Throwables.isTestFrameworkMethod(methodName)) {
                    return State.PROCESSING_TEST_FRAMEWORK_CODE;
                }
                return this;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.test.services.events.internal.Throwables$State$2 */
        public enum C23342 extends State {
            private C23342(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // androidx.test.services.events.internal.Throwables.State
            public State processLine(String methodName) {
                if (Throwables.isReflectionMethod(methodName)) {
                    return State.PROCESSING_REFLECTION_CODE;
                }
                if (Throwables.isTestFrameworkMethod(methodName)) {
                    return this;
                }
                return State.PROCESSING_OTHER_CODE;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.test.services.events.internal.Throwables$State$3 */
        public enum C23353 extends State {
            private C23353(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // androidx.test.services.events.internal.Throwables.State
            public State processLine(String methodName) {
                if (Throwables.isReflectionMethod(methodName)) {
                    return this;
                }
                if (Throwables.isTestFrameworkMethod(methodName)) {
                    return State.PROCESSING_TEST_FRAMEWORK_CODE;
                }
                return State.DONE;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: androidx.test.services.events.internal.Throwables$State$4 */
        public enum C23364 extends State {
            private C23364(String $enum$name, int $enum$ordinal) {
                super($enum$name, $enum$ordinal);
            }

            @Override // androidx.test.services.events.internal.Throwables.State
            public State processLine(String methodName) {
                return this;
            }
        }

        private static /* synthetic */ State[] $values() {
            return new State[]{PROCESSING_OTHER_CODE, PROCESSING_TEST_FRAMEWORK_CODE, PROCESSING_REFLECTION_CODE, DONE};
        }

        public abstract State processLine(String methodName);

        private State(String $enum$name, int $enum$ordinal) {
        }

        public static State valueOf(String name) {
            return (State) Enum.valueOf(State.class, name);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        public final State processStackTraceElement(StackTraceElement element) {
            return processLine(element.getClassName() + C3734b.f7400h + element.getMethodName() + "()");
        }
    }

    private static boolean isMatchingMethod(String methodName, String[] methodNamePrefixes) {
        for (String str : methodNamePrefixes) {
            if (methodName.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    private static <T> List<T> asReversedList(final List<T> list) {
        return new AbstractList<T>() { // from class: androidx.test.services.events.internal.Throwables.1
            @Override // java.util.AbstractList, java.util.List
            public T get(int i11) {
                return (T) list.get((r0.size() - i11) - 1);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return list.size();
            }
        };
    }

    private static String getFullStackTrace(Throwable exception) {
        StringWriter stringWriter = new StringWriter();
        exception.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isReflectionMethod(String methodName) {
        return isMatchingMethod(methodName, REFLECTION_METHOD_NAME_PREFIXES);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isTestFrameworkMethod(String methodName) {
        return isMatchingMethod(methodName, TEST_FRAMEWORK_METHOD_NAME_PREFIXES) && !isMatchingMethod(methodName, TEST_FRAMEWORK_TEST_METHOD_NAME_PREFIXES);
    }

    private Throwables() {
    }

    private static void appendStackTraceLines(List<String> stackTraceLines, StringBuilder destBuilder) {
        Iterator<String> it = stackTraceLines.iterator();
        while (it.hasNext()) {
            destBuilder.append(String.format("%s%n", it.next()));
        }
    }

    private static List<String> getCauseStackTraceLines(Throwable exception) throws IOException {
        String line;
        if (exception.getCause() != null) {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(getFullStackTrace(exception).substring(exception.toString().length())));
            ArrayList arrayList = new ArrayList();
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line != null) {
                    }
                } catch (IOException unused) {
                }
            } while (!line.startsWith("Caused by: "));
            arrayList.add(line);
            while (true) {
                String line2 = bufferedReader.readLine();
                if (line2 != null) {
                    arrayList.add(line2);
                } else {
                    return arrayList;
                }
            }
        }
        return Collections.EMPTY_LIST;
    }

    public static String getTrimmedStackTrace(Throwable exception) {
        List<String> trimmedStackTraceLines = getTrimmedStackTraceLines(exception);
        if (trimmedStackTraceLines.isEmpty()) {
            return getFullStackTrace(exception);
        }
        StringBuilder sb2 = new StringBuilder(exception.toString());
        appendStackTraceLines(trimmedStackTraceLines, sb2);
        appendStackTraceLines(getCauseStackTraceLines(exception), sb2);
        return sb2.toString();
    }

    private static List<String> getTrimmedStackTraceLines(Throwable exception) {
        List listAsList = Arrays.asList(exception.getStackTrace());
        int size = listAsList.size();
        State stateProcessStackTraceElement = State.PROCESSING_OTHER_CODE;
        Iterator it = asReversedList(listAsList).iterator();
        while (it.hasNext()) {
            stateProcessStackTraceElement = stateProcessStackTraceElement.processStackTraceElement((StackTraceElement) it.next());
            if (stateProcessStackTraceElement == State.DONE) {
                ArrayList arrayList = new ArrayList(size + 2);
                arrayList.add("");
                Iterator it2 = listAsList.subList(0, size).iterator();
                while (it2.hasNext()) {
                    arrayList.add("\tat " + String.valueOf((StackTraceElement) it2.next()));
                }
                if (exception.getCause() != null) {
                    arrayList.add("\t... " + (listAsList.size() - arrayList.size()) + " trimmed");
                }
                return arrayList;
            }
            size--;
        }
        return Collections.EMPTY_LIST;
    }
}
