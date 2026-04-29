package okio.internal;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.C35328a1;
import kotlin.C35487h2;
import kotlin.C36585s;
import kotlin.collections.C35381h0;
import kotlin.collections.C35395m;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.AbstractC36629o;
import kotlin.sequences.C36633q;
import kotlin.sequences.InterfaceC36625m;
import okio.AbstractC38240t;
import okio.C38238s;
import okio.C38239s0;
import okio.C38249x0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,155:1\n52#2,5:156\n52#2,21:161\n60#2,10:182\n57#2,2:192\n71#2,2:194\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/internal/-FileSystem\n*L\n65#1:156,5\n66#1:161,21\n65#1:182,10\n65#1:192,2\n65#1:194,2\n*E\n"})
@InterfaceC38925j(name = "-FileSystem")
/* renamed from: okio.internal.-FileSystem, reason: invalid class name */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class FileSystem {
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009f, code lost:
    
        if (r15.mo149569a(r1, r4) == r5) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e8, code lost:
    
        if (r0 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ea, code lost:
    
        if (r11 != 0) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ec, code lost:
    
        r6.addLast(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ef, code lost:
    
        r3 = r3.iterator();
        r3 = r1;
        r1 = r2;
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x013a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x013b, code lost:
    
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0162, code lost:
    
        if (r10.mo149569a(r1, r4) == r5) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd A[Catch: all -> 0x013a, TRY_LEAVE, TryCatch #2 {all -> 0x013a, blocks: (B:48:0x00f7, B:50:0x00fd, B:47:0x00ef), top: B:77:0x00ef }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x0132 -> B:19:0x005e). Please report as a decompilation issue!!! */
    @Nullable
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m157335a(@NotNull AbstractC36629o<? super C38249x0> abstractC36629o, @NotNull AbstractC38240t abstractC38240t, @NotNull C35395m<C38249x0> c35395m, @NotNull C38249x0 c38249x0, boolean z11, boolean z12, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) throws Throwable {
        FileSystem$collectRecursively$1 fileSystem$collectRecursively$1;
        AbstractC38240t abstractC38240t2;
        C35395m<C38249x0> c35395m2;
        boolean z13;
        AbstractC38240t abstractC38240t3;
        boolean z14;
        AbstractC36629o<? super C38249x0> abstractC36629o2;
        boolean z15;
        boolean z16;
        FileSystem$collectRecursively$1 fileSystem$collectRecursively$12;
        C35395m<C38249x0> c35395m3;
        AbstractC38240t abstractC38240t4;
        AbstractC36629o<? super C38249x0> abstractC36629o3;
        C38249x0 c38249x02 = c38249x0;
        boolean z17 = z12;
        if (interfaceC35446e instanceof FileSystem$collectRecursively$1) {
            fileSystem$collectRecursively$1 = (FileSystem$collectRecursively$1) interfaceC35446e;
            int i11 = fileSystem$collectRecursively$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                fileSystem$collectRecursively$1.label = i11 - Integer.MIN_VALUE;
            } else {
                fileSystem$collectRecursively$1 = new FileSystem$collectRecursively$1(interfaceC35446e);
            }
        }
        Object obj = fileSystem$collectRecursively$1.result;
        Object objM143544l = C35460b.m143544l();
        int i12 = fileSystem$collectRecursively$1.label;
        if (i12 == 0) {
            C35328a1.m140697n(obj);
            if (z17) {
                abstractC38240t2 = abstractC38240t;
                c35395m2 = c35395m;
                z13 = z11;
            } else {
                fileSystem$collectRecursively$1.L$0 = abstractC36629o;
                abstractC38240t2 = abstractC38240t;
                fileSystem$collectRecursively$1.L$1 = abstractC38240t2;
                c35395m2 = c35395m;
                fileSystem$collectRecursively$1.L$2 = c35395m2;
                fileSystem$collectRecursively$1.L$3 = c38249x02;
                z13 = z11;
                fileSystem$collectRecursively$1.Z$0 = z13;
                fileSystem$collectRecursively$1.Z$1 = z17;
                fileSystem$collectRecursively$1.label = 1;
            }
            abstractC38240t3 = abstractC38240t2;
            z14 = z13;
            abstractC36629o2 = abstractC36629o;
        } else if (i12 == 1) {
            boolean z18 = fileSystem$collectRecursively$1.Z$1;
            boolean z19 = fileSystem$collectRecursively$1.Z$0;
            C38249x0 c38249x03 = (C38249x0) fileSystem$collectRecursively$1.L$3;
            c35395m2 = (C35395m) fileSystem$collectRecursively$1.L$2;
            abstractC38240t3 = (AbstractC38240t) fileSystem$collectRecursively$1.L$1;
            abstractC36629o2 = (AbstractC36629o) fileSystem$collectRecursively$1.L$0;
            C35328a1.m140697n(obj);
            z17 = z18;
            z14 = z19;
            c38249x02 = c38249x03;
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C35328a1.m140697n(obj);
                return C35487h2.f133515a;
            }
            boolean z21 = fileSystem$collectRecursively$1.Z$1;
            boolean z22 = fileSystem$collectRecursively$1.Z$0;
            Iterator<C38249x0> it = (Iterator) fileSystem$collectRecursively$1.L$4;
            C38249x0 c38249x04 = (C38249x0) fileSystem$collectRecursively$1.L$3;
            C35395m<C38249x0> c35395m4 = (C35395m) fileSystem$collectRecursively$1.L$2;
            AbstractC38240t abstractC38240t5 = (AbstractC38240t) fileSystem$collectRecursively$1.L$1;
            AbstractC36629o<? super C38249x0> abstractC36629o4 = (AbstractC36629o) fileSystem$collectRecursively$1.L$0;
            try {
                C35328a1.m140697n(obj);
                boolean z23 = z21;
                z14 = z22;
                C38249x0 c38249x05 = c38249x04;
                c35395m2 = c35395m4;
                abstractC38240t3 = abstractC38240t5;
                abstractC36629o2 = abstractC36629o4;
                if (!it.hasNext()) {
                    try {
                        C38249x0 next = it.next();
                        fileSystem$collectRecursively$1.L$0 = abstractC36629o2;
                        fileSystem$collectRecursively$1.L$1 = abstractC38240t3;
                        fileSystem$collectRecursively$1.L$2 = c35395m2;
                        fileSystem$collectRecursively$1.L$3 = c38249x05;
                        fileSystem$collectRecursively$1.L$4 = it;
                        fileSystem$collectRecursively$1.Z$0 = z14;
                        fileSystem$collectRecursively$1.Z$1 = z23;
                        fileSystem$collectRecursively$1.label = 2;
                        Object objM157335a = m157335a(abstractC36629o3, abstractC38240t4, c35395m3, next, z15, z16, fileSystem$collectRecursively$12);
                        abstractC36629o4 = abstractC36629o3;
                        abstractC38240t5 = abstractC38240t4;
                        c35395m4 = c35395m3;
                        z23 = z16;
                        if (objM157335a != objM143544l) {
                            z14 = z15;
                            fileSystem$collectRecursively$1 = fileSystem$collectRecursively$12;
                            c35395m2 = c35395m4;
                            abstractC38240t3 = abstractC38240t5;
                            abstractC36629o2 = abstractC36629o4;
                            if (!it.hasNext()) {
                                c35395m2.removeLast();
                                z17 = z23;
                                c38249x02 = c38249x05;
                                if (z17) {
                                    return C35487h2.f133515a;
                                }
                                fileSystem$collectRecursively$1.L$0 = null;
                                fileSystem$collectRecursively$1.L$1 = null;
                                fileSystem$collectRecursively$1.L$2 = null;
                                fileSystem$collectRecursively$1.L$3 = null;
                                fileSystem$collectRecursively$1.L$4 = null;
                                fileSystem$collectRecursively$1.label = 3;
                            }
                        }
                        return objM143544l;
                    } catch (Throwable th2) {
                        th = th2;
                        c35395m4 = c35395m3;
                        c35395m4.removeLast();
                        throw th;
                    }
                    z15 = z14;
                    z16 = z23;
                    fileSystem$collectRecursively$12 = fileSystem$collectRecursively$1;
                    c35395m3 = c35395m2;
                    abstractC38240t4 = abstractC38240t3;
                    abstractC36629o3 = abstractC36629o2;
                }
            } catch (Throwable th3) {
                th = th3;
                c35395m4.removeLast();
                throw th;
            }
        }
        List<C38249x0> listMo157204z = abstractC38240t3.mo157204z(c38249x02);
        if (listMo157204z == null) {
            listMo157204z = C35381h0.m142535J();
        }
        if (!listMo157204z.isEmpty()) {
            int i13 = 0;
            C38249x0 c38249x06 = c38249x02;
            while (true) {
                if (z14 && c35395m2.contains(c38249x06)) {
                    throw new IOException("symlink cycle at " + c38249x02);
                }
                C38249x0 c38249x0M157342h = m157342h(abstractC38240t3, c38249x06);
                if (c38249x0M157342h == null) {
                    break;
                }
                i13++;
                c38249x06 = c38249x0M157342h;
            }
        }
        if (z17) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0043 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #5 {all -> 0x003d, blocks: (B:3:0x0017, B:21:0x0043, B:27:0x0056, B:16:0x0039, B:4:0x001f, B:13:0x0034), top: B:48:0x0017, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0056 A[Catch: all -> 0x003d, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x003d, blocks: (B:3:0x0017, B:21:0x0043, B:27:0x0056, B:16:0x0039, B:4:0x001f, B:13:0x0034), top: B:48:0x0017, inners: #0, #2 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m157336b(@NotNull AbstractC38240t abstractC38240t, @NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        Long lValueOf;
        Throwable th2;
        Long lValueOf2;
        C35645f0.m144276p(abstractC38240t, "<this>");
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        InterfaceC38198g1 interfaceC38198g1Mo157193M = abstractC38240t.mo157193M(source);
        Throwable th3 = null;
        try {
            InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(abstractC38240t.m157803J(target));
            try {
                lValueOf2 = Long.valueOf(interfaceC38226mM157769d.mo157239X(interfaceC38198g1Mo157193M));
            } catch (Throwable th4) {
                if (interfaceC38226mM157769d != null) {
                    try {
                        interfaceC38226mM157769d.close();
                    } catch (Throwable th5) {
                        C36585s.m149258a(th4, th5);
                    }
                }
                th2 = th4;
                lValueOf2 = null;
            }
            if (interfaceC38226mM157769d != null) {
                try {
                    interfaceC38226mM157769d.close();
                    th2 = null;
                } catch (Throwable th6) {
                    th2 = th6;
                }
                if (th2 == null) {
                    throw th2;
                }
                C35645f0.m144273m(lValueOf2);
                lValueOf = Long.valueOf(lValueOf2.longValue());
                if (interfaceC38198g1Mo157193M != null) {
                    try {
                        interfaceC38198g1Mo157193M.close();
                    } catch (Throwable th7) {
                        th3 = th7;
                    }
                }
            } else {
                th2 = null;
                if (th2 == null) {
                }
            }
        } catch (Throwable th8) {
            if (interfaceC38198g1Mo157193M != null) {
                try {
                    interfaceC38198g1Mo157193M.close();
                } catch (Throwable th9) {
                    C36585s.m149258a(th8, th9);
                }
            }
            th3 = th8;
            lValueOf = null;
        }
        if (th3 != null) {
            throw th3;
        }
        C35645f0.m144273m(lValueOf);
    }

    /* renamed from: c */
    public static final void m157337c(@NotNull AbstractC38240t abstractC38240t, @NotNull C38249x0 dir, boolean z11) throws IOException {
        C35645f0.m144276p(abstractC38240t, "<this>");
        C35645f0.m144276p(dir, "dir");
        C35395m c35395m = new C35395m();
        for (C38249x0 c38249x0M157881t = dir; c38249x0M157881t != null && !abstractC38240t.m157814w(c38249x0M157881t); c38249x0M157881t = c38249x0M157881t.m157881t()) {
            c35395m.addFirst(c38249x0M157881t);
        }
        if (z11 && c35395m.isEmpty()) {
            throw new IOException(dir + " already exists.");
        }
        Iterator<E> it = c35395m.iterator();
        while (it.hasNext()) {
            abstractC38240t.m157810m((C38249x0) it.next());
        }
    }

    /* renamed from: d */
    public static final void m157338d(@NotNull AbstractC38240t abstractC38240t, @NotNull C38249x0 fileOrDirectory, boolean z11) throws IOException {
        C35645f0.m144276p(abstractC38240t, "<this>");
        C35645f0.m144276p(fileOrDirectory, "fileOrDirectory");
        Iterator it = C36633q.m149599b(new FileSystem$commonDeleteRecursively$sequence$1(abstractC38240t, fileOrDirectory, null)).iterator();
        while (it.hasNext()) {
            abstractC38240t.mo157202r((C38249x0) it.next(), z11 && !it.hasNext());
        }
    }

    /* renamed from: e */
    public static final boolean m157339e(@NotNull AbstractC38240t abstractC38240t, @NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(abstractC38240t, "<this>");
        C35645f0.m144276p(path, "path");
        return abstractC38240t.mo157189E(path) != null;
    }

    @NotNull
    /* renamed from: f */
    public static final InterfaceC36625m<C38249x0> m157340f(@NotNull AbstractC38240t abstractC38240t, @NotNull C38249x0 dir, boolean z11) throws IOException {
        C35645f0.m144276p(abstractC38240t, "<this>");
        C35645f0.m144276p(dir, "dir");
        return C36633q.m149599b(new FileSystem$commonListRecursively$1(dir, abstractC38240t, z11, null));
    }

    @NotNull
    /* renamed from: g */
    public static final C38238s m157341g(@NotNull AbstractC38240t abstractC38240t, @NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(abstractC38240t, "<this>");
        C35645f0.m144276p(path, "path");
        C38238s c38238sMo157189E = abstractC38240t.mo157189E(path);
        if (c38238sMo157189E != null) {
            return c38238sMo157189E;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    @Nullable
    /* renamed from: h */
    public static final C38249x0 m157342h(@NotNull AbstractC38240t abstractC38240t, @NotNull C38249x0 path) throws IOException {
        C35645f0.m144276p(abstractC38240t, "<this>");
        C35645f0.m144276p(path, "path");
        C38249x0 c38249x0M157763i = abstractC38240t.m157801D(path).m157763i();
        if (c38249x0M157763i == null) {
            return null;
        }
        C38249x0 c38249x0M157881t = path.m157881t();
        C35645f0.m144273m(c38249x0M157881t);
        return c38249x0M157881t.m157887z(c38249x0M157763i);
    }
}
