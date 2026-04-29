package kotlinx.coroutines.internal;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.jar.JarFile;
import java.util.zip.ZipEntry;
import kotlin.C36585s;
import kotlin.collections.C35384i0;
import kotlin.collections.C35396m0;
import kotlin.collections.C35411r0;
import kotlin.jvm.internal.C35639c0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFastServiceLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FastServiceLoader.kt\nkotlinx/coroutines/internal/FastServiceLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,161:1\n77#1,5:162\n77#1,5:168\n131#1,13:183\n1#2:167\n1360#3:173\n1446#3,5:174\n1549#3:179\n1620#3,3:180\n1064#4,2:196\n*S KotlinDebug\n*F\n+ 1 FastServiceLoader.kt\nkotlinx/coroutines/internal/FastServiceLoader\n*L\n60#1:162,5\n61#1:168,5\n117#1:183,13\n99#1:173\n99#1:174,5\n101#1:179\n101#1:180,3\n153#1:196,2\n*E\n"})
/* renamed from: kotlinx.coroutines.internal.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37058n {

    /* renamed from: a */
    @NotNull
    public static final C37058n f137212a = new C37058n();

    /* renamed from: b */
    @NotNull
    public static final String f137213b = "META-INF/services/";

    /* renamed from: a */
    public final InterfaceC37031a0 m152506a(Class<InterfaceC37031a0> cls, String str) {
        try {
            return cls.cast(Class.forName(str, true, cls.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public final <S> S m152507b(String str, ClassLoader classLoader, Class<S> cls) throws ClassNotFoundException {
        Class<?> cls2 = Class.forName(str, false, classLoader);
        if (cls.isAssignableFrom(cls2)) {
            return cls.cast(cls2.getDeclaredConstructor(null).newInstance(null));
        }
        throw new IllegalArgumentException(("Expected service of class " + cls + ", but found " + cls2).toString());
    }

    /* renamed from: h */
    public final <R> R m152513h(JarFile jarFile, InterfaceC39210l<? super JarFile, ? extends R> interfaceC39210l) throws IOException {
        try {
            R rInvoke = interfaceC39210l.invoke(jarFile);
            C35639c0.m144233d(1);
            jarFile.close();
            C35639c0.m144232c(1);
            return rInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C35639c0.m144233d(1);
                try {
                    jarFile.close();
                    C35639c0.m144232c(1);
                    throw th3;
                } catch (Throwable th4) {
                    C36585s.m149258a(th2, th4);
                    throw th2;
                }
            }
        }
    }

    @NotNull
    /* renamed from: e */
    public final <S> List<S> m152510e(@NotNull Class<S> cls, @NotNull ClassLoader classLoader) {
        ArrayList list = Collections.list(classLoader.getResources(f137213b + cls.getName()));
        C35645f0.m144275o(list, "list(this)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C35396m0.m142729s0(arrayList, f137212a.m152511f((URL) it.next()));
        }
        Set setM143313f6 = C35411r0.m143313f6(arrayList);
        if (setM143313f6.isEmpty()) {
            throw new IllegalArgumentException("No providers were loaded with FastServiceLoader");
        }
        ArrayList arrayList2 = new ArrayList(C35384i0.m142570d0(setM143313f6, 10));
        Iterator it2 = setM143313f6.iterator();
        while (it2.hasNext()) {
            arrayList2.add(f137212a.m152507b((String) it2.next(), classLoader, cls));
        }
        return arrayList2;
    }

    /* renamed from: g */
    public final List<String> m152512g(BufferedReader bufferedReader) throws IOException {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return C35411r0.m143288a6(linkedHashSet);
            }
            String string = C36680l0.m150164b6(C36680l0.m150142U5(line, "#", null, 2, null)).toString();
            for (int i11 = 0; i11 < string.length(); i11++) {
                char cCharAt = string.charAt(i11);
                if (cCharAt != '.' && !Character.isJavaIdentifierPart(cCharAt)) {
                    throw new IllegalArgumentException(("Illegal service provider class name: " + string).toString());
                }
            }
            if (string.length() > 0) {
                linkedHashSet.add(string);
            }
        }
    }

    /* renamed from: c */
    public final <S> List<S> m152508c(Class<S> cls, ClassLoader classLoader) {
        try {
            return m152510e(cls, classLoader);
        } catch (Throwable unused) {
            return C35411r0.m143288a6(ServiceLoader.load(cls, classLoader));
        }
    }

    @NotNull
    /* renamed from: d */
    public final List<InterfaceC37031a0> m152509d() {
        InterfaceC37031a0 interfaceC37031a0;
        if (!C37060o.m152524a()) {
            return m152508c(InterfaceC37031a0.class, InterfaceC37031a0.class.getClassLoader());
        }
        try {
            ArrayList arrayList = new ArrayList(2);
            InterfaceC37031a0 interfaceC37031a02 = null;
            try {
                interfaceC37031a0 = (InterfaceC37031a0) InterfaceC37031a0.class.cast(Class.forName("kotlinx.coroutines.android.a", true, InterfaceC37031a0.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
            } catch (ClassNotFoundException unused) {
                interfaceC37031a0 = null;
            }
            if (interfaceC37031a0 != null) {
                arrayList.add(interfaceC37031a0);
            }
            try {
                interfaceC37031a02 = (InterfaceC37031a0) InterfaceC37031a0.class.cast(Class.forName("kotlinx.coroutines.test.internal.TestMainDispatcherFactory", true, InterfaceC37031a0.class.getClassLoader()).getDeclaredConstructor(null).newInstance(null));
            } catch (ClassNotFoundException unused2) {
            }
            if (interfaceC37031a02 != null) {
                arrayList.add(interfaceC37031a02);
                return arrayList;
            }
            return arrayList;
        } catch (Throwable unused3) {
            return m152508c(InterfaceC37031a0.class, InterfaceC37031a0.class.getClassLoader());
        }
    }

    /* renamed from: f */
    public final List<String> m152511f(URL url) throws IOException {
        BufferedReader bufferedReader;
        String string = url.toString();
        if (C36670g0.m149884J2(string, "jar", false, 2, null)) {
            String strM150139T5 = C36680l0.m150139T5(C36680l0.m150118M5(string, "jar:file:", null, 2, null), '!', null, 2, null);
            String strM150118M5 = C36680l0.m150118M5(string, "!/", null, 2, null);
            JarFile jarFile = new JarFile(strM150139T5, false);
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(jarFile.getInputStream(new ZipEntry(strM150118M5)), "UTF-8"));
                try {
                    List<String> listM152512g = f137212a.m152512g(bufferedReader);
                    C35493b.m143717a(bufferedReader, null);
                    jarFile.close();
                    return listM152512g;
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        jarFile.close();
                        throw th3;
                    } catch (Throwable th4) {
                        C36585s.m149258a(th2, th4);
                        throw th2;
                    }
                }
            }
        } else {
            bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
            try {
                List<String> listM152512g2 = f137212a.m152512g(bufferedReader);
                C35493b.m143717a(bufferedReader, null);
                return listM152512g2;
            } catch (Throwable th5) {
                try {
                    throw th5;
                } finally {
                }
            }
        }
    }
}
