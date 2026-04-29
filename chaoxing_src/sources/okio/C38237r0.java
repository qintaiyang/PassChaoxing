package okio;

import cn.fly.tools.utils.C3529n;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.FileSystemException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileTime;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import okio.C38249x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nNioSystemFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NioSystemFileSystem.kt\nokio/NioSystemFileSystem\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n1#2:93\n*E\n"})
/* renamed from: okio.r0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38237r0 extends C38191e0 {
    @Override // okio.C38191e0, okio.AbstractC38240t
    @Nullable
    /* renamed from: E */
    public C38238s mo157189E(@NotNull C38249x0 path) {
        C35645f0.m144276p(path, "path");
        return m157753Q(path.m157869G());
    }

    @Nullable
    /* renamed from: Q */
    public final C38238s m157753Q(@NotNull Path nioPath) throws IOException {
        C35645f0.m144276p(nioPath, "nioPath");
        try {
            BasicFileAttributes attributes = Files.readAttributes(nioPath, (Class<BasicFileAttributes>) C3529n.m8336a(), LinkOption.NOFOLLOW_LINKS);
            Path symbolicLink = attributes.isSymbolicLink() ? Files.readSymbolicLink(nioPath) : null;
            boolean zIsRegularFile = attributes.isRegularFile();
            boolean zIsDirectory = attributes.isDirectory();
            C38249x0 c38249x0M157890i = symbolicLink != null ? C38249x0.a.m157890i(C38249x0.f141133b, symbolicLink, false, 1, null) : null;
            Long lValueOf = Long.valueOf(attributes.size());
            FileTime fileTimeCreationTime = attributes.creationTime();
            Long lM157754R = fileTimeCreationTime != null ? m157754R(fileTimeCreationTime) : null;
            FileTime fileTimeLastModifiedTime = attributes.lastModifiedTime();
            Long lM157754R2 = fileTimeLastModifiedTime != null ? m157754R(fileTimeLastModifiedTime) : null;
            FileTime fileTimeLastAccessTime = attributes.lastAccessTime();
            return new C38238s(zIsRegularFile, zIsDirectory, c38249x0M157890i, lValueOf, lM157754R, lM157754R2, fileTimeLastAccessTime != null ? m157754R(fileTimeLastAccessTime) : null, null, 128, null);
        } catch (NoSuchFileException | FileSystemException unused) {
            return null;
        }
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    /* renamed from: g */
    public void mo157198g(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        try {
            Files.move(source.m157869G(), target.m157869G(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (UnsupportedOperationException unused) {
            throw new IOException("atomic move not supported");
        } catch (NoSuchFileException e11) {
            throw new FileNotFoundException(e11.getMessage());
        }
    }

    @Override // okio.C38191e0, okio.AbstractC38240t
    /* renamed from: p */
    public void mo157201p(@NotNull C38249x0 source, @NotNull C38249x0 target) throws IOException {
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(target, "target");
        Files.createSymbolicLink(source.m157869G(), target.m157869G(), new FileAttribute[0]);
    }

    @Override // okio.C38191e0
    @NotNull
    public String toString() {
        return "NioSystemFileSystem";
    }

    /* renamed from: R */
    public final Long m157754R(FileTime fileTime) {
        Long lValueOf = Long.valueOf(fileTime.toMillis());
        if (lValueOf.longValue() != 0) {
            return lValueOf;
        }
        return null;
    }
}
