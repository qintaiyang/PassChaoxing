package kotlin.p721io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import kotlin.collections.C35395m;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nPathTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathTreeWalk.kt\nkotlin/io/path/DirectoryEntriesReader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1#2:181\n*E\n"})
/* renamed from: kotlin.io.path.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35558j extends SimpleFileVisitor<Path> {

    /* renamed from: a */
    public final boolean f133592a;

    /* renamed from: b */
    @Nullable
    public C35618y f133593b;

    /* renamed from: c */
    @NotNull
    public C35395m<C35618y> f133594c = new C35395m<>();

    /* renamed from: a */
    public final boolean m144068a() {
        return this.f133592a;
    }

    @NotNull
    /* renamed from: b */
    public FileVisitResult m144069b(@NotNull Path dir, @NotNull BasicFileAttributes attrs) throws IOException {
        C35645f0.m144276p(dir, "dir");
        C35645f0.m144276p(attrs, "attrs");
        this.f133594c.add(new C35618y(dir, attrs.fileKey(), this.f133593b));
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(dir, attrs);
        C35645f0.m144275o(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    @NotNull
    /* renamed from: c */
    public final List<C35618y> m144070c(@NotNull C35618y directoryNode) throws IOException {
        C35645f0.m144276p(directoryNode, "directoryNode");
        this.f133593b = directoryNode;
        Files.walkFileTree(directoryNode.m144178d(), C35614x.f133616a.m144172b(this.f133592a), 1, C35548h.m143977a(this));
        this.f133594c.removeFirst();
        C35395m<C35618y> c35395m = this.f133594c;
        this.f133594c = new C35395m<>();
        return c35395m;
    }

    @NotNull
    /* renamed from: d */
    public FileVisitResult m144071d(@NotNull Path file, @NotNull BasicFileAttributes attrs) throws IOException {
        C35645f0.m144276p(file, "file");
        C35645f0.m144276p(attrs, "attrs");
        this.f133594c.add(new C35618y(file, null, this.f133593b));
        FileVisitResult fileVisitResultVisitFile = super.visitFile(file, attrs);
        C35645f0.m144275o(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }

    public C35558j(boolean z11) {
        this.f133592a = z11;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        return m144069b(C35543g.m143972a(obj), basicFileAttributes);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        return m144071d(C35543g.m143972a(obj), basicFileAttributes);
    }
}
