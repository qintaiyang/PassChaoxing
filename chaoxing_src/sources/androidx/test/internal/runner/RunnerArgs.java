package androidx.test.internal.runner;

import android.app.Instrumentation;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.test.platform.p025io.PlatformTestStorage;
import androidx.test.platform.p025io.PlatformTestStorageRegistry;
import androidx.test.runner.lifecycle.ApplicationLifecycleCallback;
import androidx.test.runner.screenshot.ScreenCaptureProcessor;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.runner.manipulation.Filter;
import org.junit.runner.notification.RunListener;
import org.junit.runners.model.RunnerBuilder;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class RunnerArgs {
    static final String ARGUMENT_ANNOTATION = "annotation";
    static final String ARGUMENT_APP_LISTENER = "appListener";
    static final String ARGUMENT_CLASSPATH_TO_SCAN = "classpathToScan";
    static final String ARGUMENT_CLASS_LOADER = "classLoader";
    static final String ARGUMENT_COVERAGE = "coverage";
    static final String ARGUMENT_COVERAGE_PATH = "coverageFile";
    static final String ARGUMENT_DEBUG = "debug";
    static final String ARGUMENT_DELAY_IN_MILLIS = "delay_msec";
    static final String ARGUMENT_DISABLE_ANALYTICS = "disableAnalytics";
    static final String ARGUMENT_FILTER = "filter";
    static final String ARGUMENT_LISTENER = "listener";
    static final String ARGUMENT_LIST_TESTS_FOR_ORCHESTRATOR = "listTestsForOrchestrator";
    static final String ARGUMENT_LOG_ONLY = "log";
    static final String ARGUMENT_NOT_ANNOTATION = "notAnnotation";
    static final String ARGUMENT_NOT_TEST_CLASS = "notClass";
    static final String ARGUMENT_NOT_TEST_FILE = "notTestFile";
    static final String ARGUMENT_NOT_TEST_PACKAGE = "notPackage";
    static final String ARGUMENT_NUM_SHARDS = "numShards";
    static final String ARGUMENT_ORCHESTRATOR_DISCOVERY_SERVICE = "testDiscoveryService";
    static final String ARGUMENT_ORCHESTRATOR_RUN_EVENTS_SERVICE = "testRunEventsService";
    static final String ARGUMENT_ORCHESTRATOR_SERVICE = "orchestratorService";
    static final String ARGUMENT_REMOTE_INIT_METHOD = "remoteMethod";
    static final String ARGUMENT_RUNNER_BUILDER = "runnerBuilder";
    static final String ARGUMENT_RUN_LISTENER_NEW_ORDER = "newRunListenerMode";
    static final String ARGUMENT_SCREENSHOT_PROCESSORS = "screenCaptureProcessors";
    static final String ARGUMENT_SHARD_INDEX = "shardIndex";
    static final String ARGUMENT_SHELL_EXEC_BINDER_KEY = "shellExecBinderKey";
    static final String ARGUMENT_SUITE_ASSIGNMENT = "suiteAssignment";
    static final String ARGUMENT_TARGET_PROCESS = "targetProcess";
    static final String ARGUMENT_TESTS_REGEX = "tests_regex";
    static final String ARGUMENT_TEST_CLASS = "class";
    static final String ARGUMENT_TEST_FILE = "testFile";
    static final String ARGUMENT_TEST_PACKAGE = "package";
    static final String ARGUMENT_TEST_PLATFORM_MIGRATION = "temporary_testPlatformMigration";
    static final String ARGUMENT_TEST_SIZE = "size";
    static final String ARGUMENT_TIMEOUT = "timeout_msec";
    static final String ARGUMENT_USE_TEST_STORAGE_SERVICE = "useTestStorageService";
    private static final String CLASSPATH_SEPARATOR = ":";
    private static final String CLASS_SEPARATOR = ",";
    private static final String LOG_TAG = "RunnerArgs";
    private static final char METHOD_SEPARATOR = '#';
    public final List<String> annotations;
    public final List<ApplicationLifecycleCallback> appListeners;
    public final ClassLoader classLoader;
    public final Set<String> classpathToScan;
    public final boolean codeCoverage;
    public final String codeCoveragePath;
    public final boolean debug;
    public final int delayInMillis;
    public final boolean disableAnalytics;
    public final List<Filter> filters;
    public final boolean listTestsForOrchestrator;
    public final List<RunListener> listeners;
    public final boolean logOnly;
    public final boolean newRunListenerMode;
    public final List<String> notAnnotations;
    public final List<String> notTestPackages;
    public final List<TestArg> notTests;
    public final int numShards;
    public final String orchestratorService;
    public final TestArg remoteMethod;
    public final List<Class<? extends RunnerBuilder>> runnerBuilderClasses;
    public final List<ScreenCaptureProcessor> screenCaptureProcessors;
    public final int shardIndex;
    public final String shellExecBinderKey;
    public final boolean suiteAssignment;
    public final String targetProcess;
    public final String testDiscoveryService;
    public final List<String> testPackages;
    public final boolean testPlatformMigration;
    public final String testRunEventsService;
    public final String testSize;
    public final long testTimeout;
    public final List<TestArg> tests;
    public final String testsRegEx;
    public final boolean useTestStorageService;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder {
        private final List<String> annotations;
        private List<ApplicationLifecycleCallback> appListeners;
        private ClassLoader classLoader;
        private Set<String> classpathToScan;
        private boolean codeCoverage;
        private String codeCoveragePath;
        private boolean debug;
        private int delayInMillis;
        private boolean disableAnalytics;
        private List<Filter> filters;
        private boolean listTestsForOrchestrator;
        private List<RunListener> listeners;
        private boolean logOnly;
        private boolean newRunListenerMode;
        private final List<String> notAnnotations;
        private List<String> notTestPackages;
        private List<TestArg> notTests;
        private int numShards;
        private String orchestratorService;
        private TestArg remoteMethod;
        private List<Class<? extends RunnerBuilder>> runnerBuilderClasses;
        private List<ScreenCaptureProcessor> screenCaptureProcessors;
        private int shardIndex;
        public String shellExecBinderKey;
        private boolean suiteAssignment;
        private String targetProcess;
        private String testDiscoveryService;
        private List<String> testPackages;
        private boolean testPlatformMigration;
        private String testRunEventsService;
        private String testSize;
        private final PlatformTestStorage testStorage;
        private long testTimeout;
        private List<TestArg> tests;
        private String testsRegEx;
        private boolean useTestStorageService;

        public Builder() {
            this(PlatformTestStorageRegistry.getInstance());
        }

        @VisibleForTesting
        public static boolean isClassOrMethod(String line) {
            for (int i11 = 0; i11 < line.length(); i11++) {
                char cCharAt = line.charAt(i11);
                if (cCharAt == '#' || Character.isUpperCase(cCharAt)) {
                    return true;
                }
            }
            return false;
        }

        private <T> T parseLoadAndInstantiateClass(String classString, Class<T> type) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
            List<T> loadAndInstantiateClasses = parseLoadAndInstantiateClasses(classString, type, null);
            if (loadAndInstantiateClasses.isEmpty()) {
                return null;
            }
            if (loadAndInstantiateClasses.size() <= 1) {
                return loadAndInstantiateClasses.get(0);
            }
            throw new IllegalArgumentException(String.format("Expected 1 class loader, %d given", Integer.valueOf(loadAndInstantiateClasses.size())));
        }

        public Builder(PlatformTestStorage testStorage) {
            this.debug = false;
            this.suiteAssignment = false;
            this.codeCoverage = false;
            this.codeCoveragePath = null;
            this.delayInMillis = -1;
            this.logOnly = false;
            this.testPackages = new ArrayList();
            this.notTestPackages = new ArrayList();
            this.testSize = null;
            this.annotations = new ArrayList();
            this.notAnnotations = new ArrayList();
            this.testTimeout = -1L;
            this.listeners = new ArrayList();
            this.filters = new ArrayList();
            this.runnerBuilderClasses = new ArrayList();
            this.tests = new ArrayList();
            this.notTests = new ArrayList();
            this.numShards = 0;
            this.shardIndex = 0;
            this.disableAnalytics = false;
            this.appListeners = new ArrayList();
            this.classLoader = null;
            this.classpathToScan = new HashSet();
            this.remoteMethod = null;
            this.orchestratorService = null;
            this.listTestsForOrchestrator = false;
            this.testDiscoveryService = null;
            this.testRunEventsService = null;
            this.useTestStorageService = false;
            this.targetProcess = null;
            this.screenCaptureProcessors = new ArrayList();
            this.newRunListenerMode = false;
            this.testsRegEx = null;
            this.testPlatformMigration = false;
            this.testStorage = testStorage;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private <T> void loadClassByNameAndAdd(List<Class<? extends T>> classes, String className, Class<T> type) throws ClassNotFoundException {
            if (className == null || className.length() == 0) {
                return;
            }
            try {
                Class<?> cls = Class.forName(className);
                if (type.isAssignableFrom(cls)) {
                    classes.add(cls);
                    return;
                }
                throw new IllegalArgumentException(className + " does not extend " + type.getName());
            } catch (ClassCastException unused) {
                throw new IllegalArgumentException(className + " does not extend " + type.getName());
            } catch (ClassNotFoundException unused2) {
                throw new IllegalArgumentException("Could not find extra class " + className);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        private <T> void loadClassByNameInstantiateAndAdd(List<T> objects, String className, Class<T> type, Bundle bundle) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
            Constructor<?> constructor;
            Object[] objArr;
            if (className == null || className.length() == 0) {
                return;
            }
            try {
                try {
                    Class<?> cls = Class.forName(className);
                    try {
                        constructor = cls.getConstructor(null);
                        objArr = new Object[0];
                    } catch (NoSuchMethodException e11) {
                        if (bundle == null) {
                            throw e11;
                        }
                        try {
                            Object[] objArr2 = {bundle};
                            constructor = cls.getConstructor(Bundle.class);
                            objArr = objArr2;
                        } catch (NoSuchMethodException e12) {
                            e12.initCause(e11);
                            throw e12;
                        }
                    }
                    constructor.setAccessible(true);
                    objects.add(constructor.newInstance(objArr));
                } catch (NoSuchMethodException unused) {
                    throw new IllegalArgumentException("Must have no argument constructor for class " + className);
                }
            } catch (ClassCastException unused2) {
                throw new IllegalArgumentException(className + " does not extend " + type.getName());
            } catch (ClassNotFoundException unused3) {
                throw new IllegalArgumentException("Could not find extra class " + className);
            } catch (IllegalAccessException e13) {
                throw new IllegalArgumentException("Failed to create listener: " + className, e13);
            } catch (InstantiationException e14) {
                throw new IllegalArgumentException("Failed to create: " + className, e14);
            } catch (InvocationTargetException e15) {
                throw new IllegalArgumentException("Failed to create: " + className, e15);
            }
        }

        private BufferedReader openFile(Instrumentation instr, String filePath) throws IOException {
            Reader fileReader;
            if (Build.VERSION.SDK_INT >= 26 && instr.getContext().getPackageManager().isInstantApp()) {
                fileReader = new InputStreamReader(new ParcelFileDescriptor.AutoCloseInputStream(instr.getUiAutomation().executeShellCommand("cat " + filePath)));
            } else {
                fileReader = new FileReader(new File(filePath));
            }
            return new BufferedReader(fileReader);
        }

        private <T> List<Class<? extends T>> parseAndLoadClasses(String classString, Class<T> type) throws ClassNotFoundException {
            ArrayList arrayList = new ArrayList();
            if (classString != null) {
                for (String str : classString.split(",")) {
                    loadClassByNameAndAdd(arrayList, str, type);
                }
            }
            return arrayList;
        }

        private static boolean parseBoolean(String booleanValue) {
            return booleanValue != null && Boolean.parseBoolean(booleanValue);
        }

        private static Set<String> parseClasspath(String classpath) {
            return (classpath == null || classpath.isEmpty()) ? new HashSet() : new HashSet(Arrays.asList(classpath.split(":", -1)));
        }

        private TestFileArgs parseFromFileStream(BufferedReader reader) throws IOException {
            TestFileArgs testFileArgs = new TestFileArgs();
            while (true) {
                String line = reader.readLine();
                if (line == null) {
                    return testFileArgs;
                }
                if (isClassOrMethod(line)) {
                    testFileArgs.tests.add(parseTestClass(line));
                } else {
                    testFileArgs.packages.addAll(parseTestPackages(line));
                }
            }
        }

        private <T> List<T> parseLoadAndInstantiateClasses(String classString, Class<T> type, Bundle bundle) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
            ArrayList arrayList = new ArrayList();
            if (classString != null) {
                for (String str : classString.split(",")) {
                    loadClassByNameInstantiateAndAdd(arrayList, str, type, bundle);
                }
            }
            return arrayList;
        }

        private static List<String> parseStrings(String value) {
            return value == null ? Collections.EMPTY_LIST : Arrays.asList(value.split(","));
        }

        private TestFileArgs parseTestFile(Instrumentation instr, boolean useStorageService, String filePath) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            if (filePath == null) {
                return new TestFileArgs();
            }
            if (useStorageService) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.testStorage.openInputFile(filePath.startsWith("/") ? filePath.substring(1) : filePath)));
                    try {
                        TestFileArgs fromFileStream = parseFromFileStream(bufferedReader);
                        bufferedReader.close();
                        return fromFileStream;
                    } finally {
                    }
                } catch (IOException e11) {
                    Log.w(RunnerArgs.LOG_TAG, String.format("Could not read test file from TestStorage %s. Attempting to read from local file system", filePath), e11);
                }
            }
            try {
                BufferedReader bufferedReaderOpenFile = openFile(instr, filePath);
                try {
                    TestFileArgs fromFileStream2 = parseFromFileStream(bufferedReaderOpenFile);
                    if (bufferedReaderOpenFile != null) {
                        bufferedReaderOpenFile.close();
                    }
                    return fromFileStream2;
                } finally {
                }
            } catch (IOException e12) {
                throw new IllegalArgumentException("Could not read test file " + filePath, e12);
            }
        }

        private static List<String> parseTestPackages(String packagesArg) {
            ArrayList arrayList = new ArrayList();
            if (packagesArg != null) {
                for (String str : packagesArg.split(",")) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        }

        private static int parseUnsignedInt(Object value, String name) throws NumberFormatException {
            if (value == null) {
                return -1;
            }
            int i11 = Integer.parseInt(value.toString());
            if (i11 >= 0) {
                return i11;
            }
            throw new NumberFormatException(name + " can not be negative");
        }

        private static long parseUnsignedLong(Object value, String name) throws NumberFormatException {
            if (value == null) {
                return -1L;
            }
            long j11 = Long.parseLong(value.toString());
            if (j11 >= 0) {
                return j11;
            }
            throw new NumberFormatException(name + " can not be negative");
        }

        public RunnerArgs build() {
            return new RunnerArgs(this);
        }

        public Builder fromBundle(Instrumentation instr, Bundle bundle) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
            this.debug = parseBoolean(bundle.getString("debug"));
            this.useTestStorageService = parseBoolean(bundle.getString(RunnerArgs.ARGUMENT_USE_TEST_STORAGE_SERVICE));
            this.delayInMillis = parseUnsignedInt(bundle.get(RunnerArgs.ARGUMENT_DELAY_IN_MILLIS), RunnerArgs.ARGUMENT_DELAY_IN_MILLIS);
            this.tests.addAll(parseTestClasses(bundle.getString("class")));
            this.notTests.addAll(parseTestClasses(bundle.getString(RunnerArgs.ARGUMENT_NOT_TEST_CLASS)));
            this.testPackages.addAll(parseTestPackages(bundle.getString("package")));
            this.notTestPackages.addAll(parseTestPackages(bundle.getString(RunnerArgs.ARGUMENT_NOT_TEST_PACKAGE)));
            TestFileArgs testFile = parseTestFile(instr, this.useTestStorageService, bundle.getString(RunnerArgs.ARGUMENT_TEST_FILE));
            this.tests.addAll(testFile.tests);
            this.testPackages.addAll(testFile.packages);
            TestFileArgs testFile2 = parseTestFile(instr, this.useTestStorageService, bundle.getString(RunnerArgs.ARGUMENT_NOT_TEST_FILE));
            this.notTests.addAll(testFile2.tests);
            this.notTestPackages.addAll(testFile2.packages);
            this.listeners.addAll(parseLoadAndInstantiateClasses(bundle.getString("listener"), RunListener.class, null));
            this.filters.addAll(parseLoadAndInstantiateClasses(bundle.getString(RunnerArgs.ARGUMENT_FILTER), Filter.class, bundle));
            this.runnerBuilderClasses.addAll(parseAndLoadClasses(bundle.getString(RunnerArgs.ARGUMENT_RUNNER_BUILDER), RunnerBuilder.class));
            this.testSize = bundle.getString("size");
            this.annotations.addAll(parseStrings(bundle.getString(RunnerArgs.ARGUMENT_ANNOTATION)));
            this.notAnnotations.addAll(parseStrings(bundle.getString(RunnerArgs.ARGUMENT_NOT_ANNOTATION)));
            this.testTimeout = parseUnsignedLong(bundle.getString(RunnerArgs.ARGUMENT_TIMEOUT), RunnerArgs.ARGUMENT_TIMEOUT);
            this.numShards = parseUnsignedInt(bundle.get(RunnerArgs.ARGUMENT_NUM_SHARDS), RunnerArgs.ARGUMENT_NUM_SHARDS);
            this.shardIndex = parseUnsignedInt(bundle.get(RunnerArgs.ARGUMENT_SHARD_INDEX), RunnerArgs.ARGUMENT_SHARD_INDEX);
            this.logOnly = parseBoolean(bundle.getString("log"));
            this.disableAnalytics = parseBoolean(bundle.getString(RunnerArgs.ARGUMENT_DISABLE_ANALYTICS));
            this.appListeners.addAll(parseLoadAndInstantiateClasses(bundle.getString(RunnerArgs.ARGUMENT_APP_LISTENER), ApplicationLifecycleCallback.class, null));
            this.codeCoverage = parseBoolean(bundle.getString(RunnerArgs.ARGUMENT_COVERAGE));
            this.codeCoveragePath = bundle.getString(RunnerArgs.ARGUMENT_COVERAGE_PATH);
            this.suiteAssignment = parseBoolean(bundle.getString(RunnerArgs.ARGUMENT_SUITE_ASSIGNMENT));
            this.classLoader = (ClassLoader) parseLoadAndInstantiateClass(bundle.getString(RunnerArgs.ARGUMENT_CLASS_LOADER), ClassLoader.class);
            this.classpathToScan = parseClasspath(bundle.getString(RunnerArgs.ARGUMENT_CLASSPATH_TO_SCAN));
            if (bundle.containsKey(RunnerArgs.ARGUMENT_REMOTE_INIT_METHOD)) {
                this.remoteMethod = parseTestClass(bundle.getString(RunnerArgs.ARGUMENT_REMOTE_INIT_METHOD));
            }
            this.orchestratorService = bundle.getString(RunnerArgs.ARGUMENT_ORCHESTRATOR_SERVICE);
            this.listTestsForOrchestrator = parseBoolean(bundle.getString(RunnerArgs.ARGUMENT_LIST_TESTS_FOR_ORCHESTRATOR));
            this.testDiscoveryService = bundle.getString(RunnerArgs.ARGUMENT_ORCHESTRATOR_DISCOVERY_SERVICE);
            this.testRunEventsService = bundle.getString(RunnerArgs.ARGUMENT_ORCHESTRATOR_RUN_EVENTS_SERVICE);
            this.targetProcess = bundle.getString(RunnerArgs.ARGUMENT_TARGET_PROCESS);
            this.screenCaptureProcessors.addAll(parseLoadAndInstantiateClasses(bundle.getString(RunnerArgs.ARGUMENT_SCREENSHOT_PROCESSORS), ScreenCaptureProcessor.class, null));
            this.shellExecBinderKey = bundle.getString(RunnerArgs.ARGUMENT_SHELL_EXEC_BINDER_KEY);
            this.newRunListenerMode = parseBoolean(bundle.getString(RunnerArgs.ARGUMENT_RUN_LISTENER_NEW_ORDER));
            this.testsRegEx = bundle.getString(RunnerArgs.ARGUMENT_TESTS_REGEX);
            this.testPlatformMigration = parseBoolean(bundle.getString(RunnerArgs.ARGUMENT_TEST_PLATFORM_MIGRATION));
            return this;
        }

        private static TestArg parseTestClass(String testClassName) {
            if (TextUtils.isEmpty(testClassName)) {
                return null;
            }
            int iIndexOf = testClassName.indexOf(35);
            if (iIndexOf > 0) {
                return new TestArg(testClassName.substring(0, iIndexOf), testClassName.substring(iIndexOf + 1));
            }
            return new TestArg(testClassName);
        }

        private List<TestArg> parseTestClasses(String classesArg) {
            return ClassesArgTokenizer.parse(classesArg);
        }

        public Builder fromManifest(Instrumentation instr) {
            try {
                Bundle bundle = instr.getContext().getPackageManager().getInstrumentationInfo(instr.getComponentName(), 128).metaData;
                if (bundle == null) {
                    return this;
                }
                return fromBundle(instr, bundle);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.wtf(RunnerArgs.LOG_TAG, String.format("Could not find component %s", instr.getComponentName()));
                return this;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class TestArg {
        public final String methodName;
        public final String testClassName;

        public TestArg(String className, String methodName) {
            this.testClassName = className;
            this.methodName = methodName;
        }

        public String toString() {
            String str = this.methodName;
            if (str == null) {
                return this.testClassName;
            }
            return this.testClassName + "#" + str;
        }

        public TestArg(String className) {
            this(className, null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class TestFileArgs {
        private final List<String> packages;
        private final List<TestArg> tests;

        private TestFileArgs() {
            this.tests = new ArrayList();
            this.packages = new ArrayList();
        }
    }

    private RunnerArgs(Builder builder) {
        this.debug = builder.debug;
        this.suiteAssignment = builder.suiteAssignment;
        this.codeCoverage = builder.codeCoverage;
        this.codeCoveragePath = builder.codeCoveragePath;
        this.delayInMillis = builder.delayInMillis;
        this.logOnly = builder.logOnly;
        this.testPackages = builder.testPackages;
        this.notTestPackages = builder.notTestPackages;
        this.testSize = builder.testSize;
        this.annotations = Collections.unmodifiableList(builder.annotations);
        this.notAnnotations = Collections.unmodifiableList(builder.notAnnotations);
        this.testTimeout = builder.testTimeout;
        this.listeners = Collections.unmodifiableList(builder.listeners);
        this.filters = Collections.unmodifiableList(builder.filters);
        this.runnerBuilderClasses = Collections.unmodifiableList(builder.runnerBuilderClasses);
        this.tests = Collections.unmodifiableList(builder.tests);
        this.notTests = Collections.unmodifiableList(builder.notTests);
        this.numShards = builder.numShards;
        this.shardIndex = builder.shardIndex;
        this.disableAnalytics = builder.disableAnalytics;
        this.appListeners = Collections.unmodifiableList(builder.appListeners);
        this.classLoader = builder.classLoader;
        this.classpathToScan = builder.classpathToScan;
        this.remoteMethod = builder.remoteMethod;
        this.orchestratorService = builder.orchestratorService;
        this.listTestsForOrchestrator = builder.listTestsForOrchestrator;
        this.testDiscoveryService = builder.testDiscoveryService;
        this.testRunEventsService = builder.testRunEventsService;
        this.useTestStorageService = builder.useTestStorageService;
        this.screenCaptureProcessors = Collections.unmodifiableList(builder.screenCaptureProcessors);
        this.targetProcess = builder.targetProcess;
        this.shellExecBinderKey = builder.shellExecBinderKey;
        this.newRunListenerMode = builder.newRunListenerMode;
        this.testsRegEx = builder.testsRegEx;
        this.testPlatformMigration = builder.testPlatformMigration;
    }
}
