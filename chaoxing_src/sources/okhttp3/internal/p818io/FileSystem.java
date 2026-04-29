package okhttp3.internal.p818io;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.jvm.internal.C35645f0;
import okio.C38239s0;
import okio.C38241t0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38198g1;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface FileSystem {

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    @InterfaceC38922g
    @NotNull
    public static final FileSystem SYSTEM = new Companion.SystemFileSystem();

    @NotNull
    InterfaceC38192e1 appendingSink(@NotNull File file) throws FileNotFoundException;

    void delete(@NotNull File file) throws IOException;

    void deleteContents(@NotNull File file) throws IOException;

    boolean exists(@NotNull File file);

    void rename(@NotNull File file, @NotNull File file2) throws IOException;

    @NotNull
    InterfaceC38192e1 sink(@NotNull File file) throws FileNotFoundException;

    long size(@NotNull File file);

    @NotNull
    InterfaceC38198g1 source(@NotNull File file) throws FileNotFoundException;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class SystemFileSystem implements FileSystem {
            @Override // okhttp3.internal.p818io.FileSystem
            @NotNull
            public InterfaceC38192e1 appendingSink(@NotNull File file) throws FileNotFoundException {
                C35645f0.m144276p(file, "file");
                try {
                    return C38239s0.m157766a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return C38239s0.m157766a(file);
                }
            }

            @Override // okhttp3.internal.p818io.FileSystem
            public void delete(@NotNull File file) throws IOException {
                C35645f0.m144276p(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            @Override // okhttp3.internal.p818io.FileSystem
            public void deleteContents(@NotNull File directory) throws IOException {
                C35645f0.m144276p(directory, "directory");
                File[] fileArrListFiles = directory.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException("not a readable directory: " + directory);
                }
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        C35645f0.m144275o(file, "file");
                        deleteContents(file);
                    }
                    if (!file.delete()) {
                        throw new IOException("failed to delete " + file);
                    }
                }
            }

            @Override // okhttp3.internal.p818io.FileSystem
            public boolean exists(@NotNull File file) {
                C35645f0.m144276p(file, "file");
                return file.exists();
            }

            @Override // okhttp3.internal.p818io.FileSystem
            public void rename(@NotNull File from, @NotNull File to2) throws IOException {
                C35645f0.m144276p(from, "from");
                C35645f0.m144276p(to2, "to");
                delete(to2);
                if (from.renameTo(to2)) {
                    return;
                }
                throw new IOException("failed to rename " + from + " to " + to2);
            }

            @Override // okhttp3.internal.p818io.FileSystem
            @NotNull
            public InterfaceC38192e1 sink(@NotNull File file) throws FileNotFoundException {
                C35645f0.m144276p(file, "file");
                try {
                    return C38241t0.m157832q(file, false, 1, null);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return C38241t0.m157832q(file, false, 1, null);
                }
            }

            @Override // okhttp3.internal.p818io.FileSystem
            public long size(@NotNull File file) {
                C35645f0.m144276p(file, "file");
                return file.length();
            }

            @Override // okhttp3.internal.p818io.FileSystem
            @NotNull
            public InterfaceC38198g1 source(@NotNull File file) throws FileNotFoundException {
                C35645f0.m144276p(file, "file");
                return C38239s0.m157785t(file);
            }

            @NotNull
            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private Companion() {
        }
    }
}
