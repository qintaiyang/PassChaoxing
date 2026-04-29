package kotlin.p721io.path;

import java.nio.file.Path;
import java.nio.file.Paths;
import kotlin.jvm.internal.C35645f0;
import kotlin.text.C36670g0;
import kotlin.text.C36694s0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.path.f0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35539f0 {

    /* renamed from: a */
    @NotNull
    public static final C35539f0 f133589a = new C35539f0();

    /* renamed from: b */
    public static final Path f133590b = Paths.get("", new String[0]);

    /* renamed from: c */
    public static final Path f133591c = Paths.get("..", new String[0]);

    @NotNull
    /* renamed from: a */
    public final Path m143968a(@NotNull Path path, @NotNull Path base) {
        C35645f0.m144276p(path, "path");
        C35645f0.m144276p(base, "base");
        Path pathNormalize = base.normalize();
        Path pathNormalize2 = path.normalize();
        Path pathRelativize = pathNormalize.relativize(pathNormalize2);
        int iMin = Math.min(pathNormalize.getNameCount(), pathNormalize2.getNameCount());
        for (int i11 = 0; i11 < iMin; i11++) {
            Path name = pathNormalize.getName(i11);
            Path path2 = f133591c;
            if (!C35645f0.m144267g(name, path2)) {
                break;
            }
            if (!C35645f0.m144267g(pathNormalize2.getName(i11), path2)) {
                throw new IllegalArgumentException("Unable to compute relative path");
            }
        }
        if (C35645f0.m144267g(pathNormalize2, pathNormalize) || !C35645f0.m144267g(pathNormalize, f133590b)) {
            String string = pathRelativize.toString();
            String separator = pathRelativize.getFileSystem().getSeparator();
            C35645f0.m144275o(separator, "getSeparator(...)");
            pathNormalize2 = C36670g0.m149919b2(string, separator, false, 2, null) ? pathRelativize.getFileSystem().getPath(C36694s0.m150413f7(string, pathRelativize.getFileSystem().getSeparator().length()), new String[0]) : pathRelativize;
        }
        C35645f0.m144273m(pathNormalize2);
        return pathNormalize2;
    }
}
