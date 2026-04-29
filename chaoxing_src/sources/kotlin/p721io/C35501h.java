package kotlin.p721io;

import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.C35487h2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.AbstractC35364c;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.sequences.InterfaceC36625m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35501h implements InterfaceC36625m<File> {

    /* renamed from: a */
    @NotNull
    public final File f133549a;

    /* renamed from: b */
    @NotNull
    public final FileWalkDirection f133550b;

    /* renamed from: c */
    @Nullable
    public final InterfaceC39210l<File, Boolean> f133551c;

    /* renamed from: d */
    @Nullable
    public final InterfaceC39210l<File, C35487h2> f133552d;

    /* renamed from: e */
    @Nullable
    public final InterfaceC39214p<File, IOException, C35487h2> f133553e;

    /* renamed from: f */
    public final int f133554f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$DirectoryState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
    /* renamed from: kotlin.io.h$a */
    public static abstract class a extends c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull File rootDir) {
            super(rootDir);
            C35645f0.m144276p(rootDir, "rootDir");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.io.h$b */
    public final class b extends AbstractC35364c<File> {

        /* renamed from: c */
        @NotNull
        public final ArrayDeque<c> f133555c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.io.h$b$a */
        public final class a extends a {

            /* renamed from: b */
            public boolean f133557b;

            /* renamed from: c */
            @Nullable
            public File[] f133558c;

            /* renamed from: d */
            public int f133559d;

            /* renamed from: e */
            public boolean f133560e;

            /* renamed from: f */
            public final /* synthetic */ b f133561f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@NotNull b bVar, File rootDir) {
                super(rootDir);
                C35645f0.m144276p(rootDir, "rootDir");
                this.f133561f = bVar;
            }

            @Override // kotlin.p721io.C35501h.c
            @Nullable
            /* renamed from: b */
            public File mo143814b() {
                if (!this.f133560e && this.f133558c == null) {
                    InterfaceC39210l interfaceC39210l = C35501h.this.f133551c;
                    if (interfaceC39210l != null && !((Boolean) interfaceC39210l.invoke(m143815a())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = m143815a().listFiles();
                    this.f133558c = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        InterfaceC39214p interfaceC39214p = C35501h.this.f133553e;
                        if (interfaceC39214p != null) {
                            interfaceC39214p.invoke(m143815a(), new AccessDeniedException(m143815a(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.f133560e = true;
                    }
                }
                File[] fileArr = this.f133558c;
                if (fileArr != null) {
                    int i11 = this.f133559d;
                    C35645f0.m144273m(fileArr);
                    if (i11 < fileArr.length) {
                        File[] fileArr2 = this.f133558c;
                        C35645f0.m144273m(fileArr2);
                        int i12 = this.f133559d;
                        this.f133559d = i12 + 1;
                        return fileArr2[i12];
                    }
                }
                if (!this.f133557b) {
                    this.f133557b = true;
                    return m143815a();
                }
                InterfaceC39210l interfaceC39210l2 = C35501h.this.f133552d;
                if (interfaceC39210l2 != null) {
                    interfaceC39210l2.invoke(m143815a());
                }
                return null;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$FileTreeWalkIterator$SingleFileState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
        /* renamed from: kotlin.io.h$b$b, reason: collision with other inner class name */
        public final class C42251b extends c {

            /* renamed from: b */
            public boolean f133562b;

            /* renamed from: c */
            public final /* synthetic */ b f133563c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C42251b(@NotNull b bVar, File rootFile) {
                super(rootFile);
                C35645f0.m144276p(rootFile, "rootFile");
                this.f133563c = bVar;
            }

            @Override // kotlin.p721io.C35501h.c
            @Nullable
            /* renamed from: b */
            public File mo143814b() {
                if (this.f133562b) {
                    return null;
                }
                this.f133562b = true;
                return m143815a();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.io.h$b$c */
        public final class c extends a {

            /* renamed from: b */
            public boolean f133564b;

            /* renamed from: c */
            @Nullable
            public File[] f133565c;

            /* renamed from: d */
            public int f133566d;

            /* renamed from: e */
            public final /* synthetic */ b f133567e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(@NotNull b bVar, File rootDir) {
                super(rootDir);
                C35645f0.m144276p(rootDir, "rootDir");
                this.f133567e = bVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // kotlin.p721io.C35501h.c
            @Nullable
            /* renamed from: b */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public File mo143814b() {
                InterfaceC39214p interfaceC39214p;
                if (!this.f133564b) {
                    InterfaceC39210l interfaceC39210l = C35501h.this.f133551c;
                    if (interfaceC39210l != null && !((Boolean) interfaceC39210l.invoke(m143815a())).booleanValue()) {
                        return null;
                    }
                    this.f133564b = true;
                    return m143815a();
                }
                File[] fileArr = this.f133565c;
                if (fileArr != null) {
                    int i11 = this.f133566d;
                    C35645f0.m144273m(fileArr);
                    if (i11 >= fileArr.length) {
                        InterfaceC39210l interfaceC39210l2 = C35501h.this.f133552d;
                        if (interfaceC39210l2 != null) {
                            interfaceC39210l2.invoke(m143815a());
                        }
                        return null;
                    }
                }
                if (this.f133565c == null) {
                    File[] fileArrListFiles = m143815a().listFiles();
                    this.f133565c = fileArrListFiles;
                    if (fileArrListFiles == null && (interfaceC39214p = C35501h.this.f133553e) != null) {
                        interfaceC39214p.invoke(m143815a(), new AccessDeniedException(m143815a(), null, "Cannot list files in a directory", 2, null));
                    }
                    File[] fileArr2 = this.f133565c;
                    if (fileArr2 != null) {
                        C35645f0.m144273m(fileArr2);
                    }
                    InterfaceC39210l interfaceC39210l3 = C35501h.this.f133552d;
                    if (interfaceC39210l3 != null) {
                        interfaceC39210l3.invoke(m143815a());
                    }
                    return null;
                }
                File[] fileArr3 = this.f133565c;
                C35645f0.m144273m(fileArr3);
                int i12 = this.f133566d;
                this.f133566d = i12 + 1;
                return fileArr3[i12];
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: kotlin.io.h$b$d */
        public static final /* synthetic */ class d {

            /* renamed from: a */
            public static final /* synthetic */ int[] f133568a;

            static {
                int[] iArr = new int[FileWalkDirection.values().length];
                try {
                    iArr[FileWalkDirection.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileWalkDirection.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f133568a = iArr;
            }
        }

        public b() {
            ArrayDeque<c> arrayDeque = new ArrayDeque<>();
            this.f133555c = arrayDeque;
            if (C35501h.this.f133549a.isDirectory()) {
                arrayDeque.push(m143812i(C35501h.this.f133549a));
            } else if (C35501h.this.f133549a.isFile()) {
                arrayDeque.push(new C42251b(this, C35501h.this.f133549a));
            } else {
                m142464c();
            }
        }

        /* renamed from: i */
        public final a m143812i(File file) {
            int i11 = d.f133568a[C35501h.this.f133550b.ordinal()];
            if (i11 == 1) {
                return new c(this, file);
            }
            if (i11 == 2) {
                return new a(this, file);
            }
            throw new NoWhenBranchMatchedException();
        }

        /* renamed from: j */
        public final File m143813j() {
            File fileMo143814b;
            while (true) {
                c cVarPeek = this.f133555c.peek();
                if (cVarPeek == null) {
                    return null;
                }
                fileMo143814b = cVarPeek.mo143814b();
                if (fileMo143814b == null) {
                    this.f133555c.pop();
                } else {
                    if (C35645f0.m144267g(fileMo143814b, cVarPeek.m143815a()) || !fileMo143814b.isDirectory() || this.f133555c.size() >= C35501h.this.f133554f) {
                        break;
                    }
                    this.f133555c.push(m143812i(fileMo143814b));
                }
            }
            return fileMo143814b;
        }

        @Override // kotlin.collections.AbstractC35364c
        /* renamed from: a */
        public void mo142463a() {
            File fileM143813j = m143813j();
            if (fileM143813j != null) {
                m142465d(fileM143813j);
            } else {
                m142464c();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.io.h$c */
    public static abstract class c {

        /* renamed from: a */
        @NotNull
        public final File f133569a;

        @Nullable
        /* renamed from: b */
        public abstract File mo143814b();

        public c(@NotNull File root) {
            C35645f0.m144276p(root, "root");
            this.f133569a = root;
        }

        @NotNull
        /* renamed from: a */
        public final File m143815a() {
            return this.f133569a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C35501h(File file, FileWalkDirection fileWalkDirection, InterfaceC39210l<? super File, Boolean> interfaceC39210l, InterfaceC39210l<? super File, C35487h2> interfaceC39210l2, InterfaceC39214p<? super File, ? super IOException, C35487h2> interfaceC39214p, int i11) {
        this.f133549a = file;
        this.f133550b = fileWalkDirection;
        this.f133551c = interfaceC39210l;
        this.f133552d = interfaceC39210l2;
        this.f133553e = interfaceC39214p;
        this.f133554f = i11;
    }

    @NotNull
    /* renamed from: i */
    public final C35501h m143808i(int i11) {
        if (i11 > 0) {
            return new C35501h(this.f133549a, this.f133550b, this.f133551c, this.f133552d, this.f133553e, i11);
        }
        throw new IllegalArgumentException("depth must be positive, but was " + i11 + '.');
    }

    @Override // kotlin.sequences.InterfaceC36625m
    @NotNull
    public Iterator<File> iterator() {
        return new b();
    }

    @NotNull
    /* renamed from: j */
    public final C35501h m143809j(@NotNull InterfaceC39210l<? super File, Boolean> function) {
        C35645f0.m144276p(function, "function");
        return new C35501h(this.f133549a, this.f133550b, function, this.f133552d, this.f133553e, this.f133554f);
    }

    @NotNull
    /* renamed from: k */
    public final C35501h m143810k(@NotNull InterfaceC39214p<? super File, ? super IOException, C35487h2> function) {
        C35645f0.m144276p(function, "function");
        return new C35501h(this.f133549a, this.f133550b, this.f133551c, this.f133552d, function, this.f133554f);
    }

    @NotNull
    /* renamed from: l */
    public final C35501h m143811l(@NotNull InterfaceC39210l<? super File, C35487h2> function) {
        C35645f0.m144276p(function, "function");
        return new C35501h(this.f133549a, this.f133550b, this.f133551c, function, this.f133553e, this.f133554f);
    }

    public /* synthetic */ C35501h(File file, FileWalkDirection fileWalkDirection, InterfaceC39210l interfaceC39210l, InterfaceC39210l interfaceC39210l2, InterfaceC39214p interfaceC39214p, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i12 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection, interfaceC39210l, interfaceC39210l2, interfaceC39214p, (i12 & 32) != 0 ? Integer.MAX_VALUE : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C35501h(@NotNull File start, @NotNull FileWalkDirection direction) {
        this(start, direction, null, null, null, 0, 32, null);
        C35645f0.m144276p(start, "start");
        C35645f0.m144276p(direction, "direction");
    }

    public /* synthetic */ C35501h(File file, FileWalkDirection fileWalkDirection, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i11 & 2) != 0 ? FileWalkDirection.TOP_DOWN : fileWalkDirection);
    }
}
