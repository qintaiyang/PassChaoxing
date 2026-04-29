package kotlin.p721io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.path.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35606v extends SimpleFileVisitor<Path> {

    /* renamed from: a */
    @Nullable
    public final InterfaceC39214p<Path, BasicFileAttributes, FileVisitResult> f133605a;

    /* renamed from: b */
    @Nullable
    public final InterfaceC39214p<Path, BasicFileAttributes, FileVisitResult> f133606b;

    /* renamed from: c */
    @Nullable
    public final InterfaceC39214p<Path, IOException, FileVisitResult> f133607c;

    /* renamed from: d */
    @Nullable
    public final InterfaceC39214p<Path, IOException, FileVisitResult> f133608d;

    @NotNull
    /* renamed from: a */
    public FileVisitResult m144162a(@NotNull Path dir, @Nullable IOException iOException) throws IOException {
        FileVisitResult fileVisitResultM144159a;
        C35645f0.m144276p(dir, "dir");
        InterfaceC39214p<Path, IOException, FileVisitResult> interfaceC39214p = this.f133608d;
        if (interfaceC39214p != null && (fileVisitResultM144159a = C35602u.m144159a(interfaceC39214p.invoke(dir, iOException))) != null) {
            return fileVisitResultM144159a;
        }
        FileVisitResult fileVisitResultPostVisitDirectory = super.postVisitDirectory(dir, iOException);
        C35645f0.m144275o(fileVisitResultPostVisitDirectory, "postVisitDirectory(...)");
        return fileVisitResultPostVisitDirectory;
    }

    @NotNull
    /* renamed from: b */
    public FileVisitResult m144163b(@NotNull Path dir, @NotNull BasicFileAttributes attrs) throws IOException {
        FileVisitResult fileVisitResultM144159a;
        C35645f0.m144276p(dir, "dir");
        C35645f0.m144276p(attrs, "attrs");
        InterfaceC39214p<Path, BasicFileAttributes, FileVisitResult> interfaceC39214p = this.f133605a;
        if (interfaceC39214p != null && (fileVisitResultM144159a = C35602u.m144159a(interfaceC39214p.invoke(dir, attrs))) != null) {
            return fileVisitResultM144159a;
        }
        FileVisitResult fileVisitResultPreVisitDirectory = super.preVisitDirectory(dir, attrs);
        C35645f0.m144275o(fileVisitResultPreVisitDirectory, "preVisitDirectory(...)");
        return fileVisitResultPreVisitDirectory;
    }

    @NotNull
    /* renamed from: c */
    public FileVisitResult m144164c(@NotNull Path file, @NotNull BasicFileAttributes attrs) throws IOException {
        FileVisitResult fileVisitResultM144159a;
        C35645f0.m144276p(file, "file");
        C35645f0.m144276p(attrs, "attrs");
        InterfaceC39214p<Path, BasicFileAttributes, FileVisitResult> interfaceC39214p = this.f133606b;
        if (interfaceC39214p != null && (fileVisitResultM144159a = C35602u.m144159a(interfaceC39214p.invoke(file, attrs))) != null) {
            return fileVisitResultM144159a;
        }
        FileVisitResult fileVisitResultVisitFile = super.visitFile(file, attrs);
        C35645f0.m144275o(fileVisitResultVisitFile, "visitFile(...)");
        return fileVisitResultVisitFile;
    }

    @NotNull
    /* renamed from: d */
    public FileVisitResult m144165d(@NotNull Path file, @NotNull IOException exc) throws IOException {
        FileVisitResult fileVisitResultM144159a;
        C35645f0.m144276p(file, "file");
        C35645f0.m144276p(exc, "exc");
        InterfaceC39214p<Path, IOException, FileVisitResult> interfaceC39214p = this.f133607c;
        if (interfaceC39214p != null && (fileVisitResultM144159a = C35602u.m144159a(interfaceC39214p.invoke(file, exc))) != null) {
            return fileVisitResultM144159a;
        }
        FileVisitResult fileVisitResultVisitFileFailed = super.visitFileFailed(file, exc);
        C35645f0.m144275o(fileVisitResultVisitFileFailed, "visitFileFailed(...)");
        return fileVisitResultVisitFileFailed;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C35606v(@Nullable InterfaceC39214p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> interfaceC39214p, @Nullable InterfaceC39214p<? super Path, ? super BasicFileAttributes, ? extends FileVisitResult> interfaceC39214p2, @Nullable InterfaceC39214p<? super Path, ? super IOException, ? extends FileVisitResult> interfaceC39214p3, @Nullable InterfaceC39214p<? super Path, ? super IOException, ? extends FileVisitResult> interfaceC39214p4) {
        this.f133605a = interfaceC39214p;
        this.f133606b = interfaceC39214p2;
        this.f133607c = interfaceC39214p3;
        this.f133608d = interfaceC39214p4;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
        return m144162a(C35543g.m143972a(obj), iOException);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
        return m144163b(C35543g.m143972a(obj), basicFileAttributes);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
        return m144164c(C35543g.m143972a(obj), basicFileAttributes);
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public /* bridge */ /* synthetic */ FileVisitResult visitFileFailed(Object obj, IOException iOException) {
        return m144165d(C35543g.m143972a(obj), iOException);
    }
}
