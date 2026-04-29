package junit.framework;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import org.junit.internal.MethodSorter;
import org.junit.internal.Throwables;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: junit.framework.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C35221k implements InterfaceC35216f {
    private String fName;
    private Vector<InterfaceC35216f> fTests;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: junit.framework.k$a */
    public static class a extends AbstractC35217g {

        /* renamed from: b */
        public final /* synthetic */ String f133061b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2) {
            super(str);
            this.f133061b = str2;
        }

        @Override // junit.framework.AbstractC35217g
        /* renamed from: Q */
        public void mo140135Q() {
            AbstractC35217g.m140100H(this.f133061b);
        }
    }

    public C35221k() {
        this.fTests = new Vector<>(10);
    }

    public static Constructor<?> getTestConstructor(Class<?> cls) throws NoSuchMethodException {
        try {
            return cls.getConstructor(String.class);
        } catch (NoSuchMethodException unused) {
            return cls.getConstructor(null);
        }
    }

    public static InterfaceC35216f createTest(Class<?> cls, String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object objNewInstance;
        try {
            Constructor<?> testConstructor = getTestConstructor(cls);
            try {
                if (testConstructor.getParameterTypes().length == 0) {
                    objNewInstance = testConstructor.newInstance(null);
                    if (objNewInstance instanceof AbstractC35217g) {
                        ((AbstractC35217g) objNewInstance).m140136R(str);
                    }
                } else {
                    objNewInstance = testConstructor.newInstance(str);
                }
                return (InterfaceC35216f) objNewInstance;
            } catch (IllegalAccessException e11) {
                return warning("Cannot access test case: " + str + " (" + Throwables.getStacktrace(e11) + ")");
            } catch (InstantiationException e12) {
                return warning("Cannot instantiate test case: " + str + " (" + Throwables.getStacktrace(e12) + ")");
            } catch (InvocationTargetException e13) {
                return warning("Exception in constructor: " + str + " (" + Throwables.getStacktrace(e13.getTargetException()) + ")");
            }
        } catch (NoSuchMethodException unused) {
            return warning("Class " + cls.getName() + " has no public constructor TestCase(String name) or TestCase()");
        }
    }

    public static InterfaceC35216f warning(String str) {
        return new a("warning", str);
    }

    public void addTest(InterfaceC35216f interfaceC35216f) {
        this.fTests.add(interfaceC35216f);
    }

    public void addTestSuite(Class<? extends AbstractC35217g> cls) {
        addTest(new C35221k(cls));
    }

    /* renamed from: b */
    public final void m140146b(Class<?> cls) throws SecurityException {
        this.fName = cls.getName();
        try {
            getTestConstructor(cls);
            if (!Modifier.isPublic(cls.getModifiers())) {
                addTest(warning("Class " + cls.getName() + " is not public"));
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Class<?> superclass = cls; InterfaceC35216f.class.isAssignableFrom(superclass); superclass = superclass.getSuperclass()) {
                for (Method method : MethodSorter.getDeclaredMethods(superclass)) {
                    m140145a(method, arrayList, cls);
                }
            }
            if (this.fTests.size() == 0) {
                addTest(warning("No tests found in " + cls.getName()));
            }
        } catch (NoSuchMethodException unused) {
            addTest(warning("Class " + cls.getName() + " has no public constructor TestCase(String name) or TestCase()"));
        }
    }

    @Override // junit.framework.InterfaceC35216f
    public int countTestCases() {
        Iterator<InterfaceC35216f> it = this.fTests.iterator();
        int iCountTestCases = 0;
        while (it.hasNext()) {
            iCountTestCases += it.next().countTestCases();
        }
        return iCountTestCases;
    }

    /* renamed from: e */
    public final InterfaceC35216f m140149e(Class<?> cls) {
        if (AbstractC35217g.class.isAssignableFrom(cls)) {
            return new C35221k(cls.asSubclass(AbstractC35217g.class));
        }
        return warning(cls.getCanonicalName() + " does not extend TestCase");
    }

    public String getName() {
        return this.fName;
    }

    @Override // junit.framework.InterfaceC35216f
    public void run(C35220j c35220j) {
        Iterator<InterfaceC35216f> it = this.fTests.iterator();
        while (it.hasNext()) {
            InterfaceC35216f next = it.next();
            if (c35220j.shouldStop()) {
                return;
            } else {
                runTest(next, c35220j);
            }
        }
    }

    public void setName(String str) {
        this.fName = str;
    }

    public InterfaceC35216f testAt(int i11) {
        return this.fTests.get(i11);
    }

    public int testCount() {
        return this.fTests.size();
    }

    public Enumeration<InterfaceC35216f> tests() {
        return this.fTests.elements();
    }

    public C35221k(Class<?> cls) throws SecurityException {
        this.fTests = new Vector<>(10);
        m140146b(cls);
    }

    /* renamed from: a */
    public final void m140145a(Method method, List<String> list, Class<?> cls) {
        String name = method.getName();
        if (!list.contains(name)) {
            if (!m140147c(method)) {
                if (m140148d(method)) {
                    addTest(warning("Test method isn't public: " + method.getName() + "(" + cls.getCanonicalName() + ")"));
                    return;
                }
                return;
            }
            list.add(name);
            addTest(createTest(cls, name));
        }
    }

    /* renamed from: c */
    public final boolean m140147c(Method method) {
        if (m140148d(method) && Modifier.isPublic(method.getModifiers())) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m140148d(Method method) {
        if (method.getParameterTypes().length == 0 && method.getName().startsWith("test") && method.getReturnType().equals(Void.TYPE)) {
            return true;
        }
        return false;
    }

    public void runTest(InterfaceC35216f interfaceC35216f, C35220j c35220j) {
        interfaceC35216f.run(c35220j);
    }

    public String toString() {
        if (getName() != null) {
            return getName();
        }
        return super.toString();
    }

    public C35221k(Class<? extends AbstractC35217g> cls, String str) {
        this(cls);
        setName(str);
    }

    public C35221k(String str) {
        this.fTests = new Vector<>(10);
        setName(str);
    }

    public C35221k(Class<?>... clsArr) {
        this.fTests = new Vector<>(10);
        for (Class<?> cls : clsArr) {
            addTest(m140149e(cls));
        }
    }

    public C35221k(Class<? extends AbstractC35217g>[] clsArr, String str) {
        this(clsArr);
        setName(str);
    }
}
