package androidx.test.internal.runner;

import android.app.Instrumentation;
import com.alibaba.android.arouter.utils.C3734b;
import dalvik.system.DexFile;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class ClassPathScanner {
    private static final String[] DEFAULT_EXCLUDED_PACKAGES = {"junit", "org.junit", "org.hamcrest", "org.mockito", "androidx.test.internal.runner.junit3", "androidx.test.runner.suites", "org.jacoco", "net.bytebuddy"};
    private static final String TAG = "ClassPathScanner";
    private final Set<String> classPath;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class AcceptAllFilter implements ClassNameFilter {
        @Override // androidx.test.internal.runner.ClassPathScanner.ClassNameFilter
        public boolean accept(String className) {
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ChainedClassNameFilter implements ClassNameFilter {
        private final List<ClassNameFilter> filters = new ArrayList();

        @Override // androidx.test.internal.runner.ClassPathScanner.ClassNameFilter
        public boolean accept(String className) {
            Iterator<ClassNameFilter> it = this.filters.iterator();
            while (it.hasNext()) {
                if (!it.next().accept(className)) {
                    return false;
                }
            }
            return true;
        }

        public void add(ClassNameFilter filter) {
            this.filters.add(filter);
        }

        public void addAll(ClassNameFilter... filters) {
            this.filters.addAll(Arrays.asList(filters));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ClassNameFilter {
        boolean accept(String className);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ExcludeClassNamesFilter implements ClassNameFilter {
        private final Set<String> excludedClassNames;

        @Override // androidx.test.internal.runner.ClassPathScanner.ClassNameFilter
        public boolean accept(String className) {
            return !this.excludedClassNames.contains(className);
        }

        public ExcludeClassNamesFilter(Set<String> excludedClassNames) {
            this.excludedClassNames = excludedClassNames;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ExcludePackageNameFilter implements ClassNameFilter {
        private final String pkgName;

        @Override // androidx.test.internal.runner.ClassPathScanner.ClassNameFilter
        public boolean accept(String pathName) {
            return !pathName.startsWith(this.pkgName);
        }

        public ExcludePackageNameFilter(String pkgName) {
            if (!pkgName.endsWith(C3734b.f7400h)) {
                this.pkgName = String.format("%s.", pkgName);
            } else {
                this.pkgName = pkgName;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ExternalClassNameFilter implements ClassNameFilter {
        @Override // androidx.test.internal.runner.ClassPathScanner.ClassNameFilter
        public boolean accept(String pathName) {
            return !pathName.contains("$");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class InclusivePackageNamesFilter implements ClassNameFilter {
        private final Collection<String> pkgNames;

        @Override // androidx.test.internal.runner.ClassPathScanner.ClassNameFilter
        public boolean accept(String pathName) {
            Iterator<String> it = this.pkgNames.iterator();
            while (it.hasNext()) {
                if (pathName.startsWith(it.next())) {
                    return true;
                }
            }
            return false;
        }

        public InclusivePackageNamesFilter(Collection<String> pkgNames) {
            this.pkgNames = new ArrayList(pkgNames.size());
            for (String str : pkgNames) {
                if (!str.endsWith(C3734b.f7400h)) {
                    this.pkgNames.add(String.format("%s.", str));
                } else {
                    this.pkgNames.add(str);
                }
            }
        }
    }

    public ClassPathScanner(String... paths) {
        this(Arrays.asList(paths));
    }

    private void addEntriesFromPath(Set<String> entryNames, String path, ClassNameFilter filter) throws IOException {
        DexFile dexFileLoadDex;
        DexFile dexFile = null;
        try {
            try {
                dexFileLoadDex = new DexFile(path);
            } catch (IOException e11) {
                if (!path.endsWith(".zip")) {
                    throw e11;
                }
                dexFileLoadDex = DexFile.loadDex(path, path.substring(0, path.length() - 3) + "dex", 0);
            }
            Enumeration<String> enumerationEntries = dexFileLoadDex.entries();
            while (enumerationEntries.hasMoreElements()) {
                String strNextElement = enumerationEntries.nextElement();
                if (filter.accept(strNextElement)) {
                    entryNames.add(strNextElement);
                }
            }
            dexFileLoadDex.close();
        } catch (Throwable th2) {
            if (0 != 0) {
                dexFile.close();
            }
            throw th2;
        }
    }

    public Set<String> getClassPathEntries() throws IOException {
        ChainedClassNameFilter chainedClassNameFilter = new ChainedClassNameFilter();
        for (String str : DEFAULT_EXCLUDED_PACKAGES) {
            chainedClassNameFilter.add(new ExcludePackageNameFilter(str));
        }
        chainedClassNameFilter.add(new ExternalClassNameFilter());
        return getClassPathEntries(chainedClassNameFilter);
    }

    public ClassPathScanner(Collection<String> paths) {
        HashSet hashSet = new HashSet();
        this.classPath = hashSet;
        hashSet.addAll(paths);
    }

    public static Collection<String> getDefaultClasspaths(Instrumentation instrumentation) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(instrumentation.getContext().getPackageCodePath());
        return arrayList;
    }

    public static List<String> getDefaultExcludedPackages() {
        return Arrays.asList(DEFAULT_EXCLUDED_PACKAGES);
    }

    public Set<String> getClassPathEntries(ClassNameFilter filter) throws IOException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<String> it = this.classPath.iterator();
        while (it.hasNext()) {
            addEntriesFromPath(linkedHashSet, it.next(), filter);
        }
        return linkedHashSet;
    }
}
