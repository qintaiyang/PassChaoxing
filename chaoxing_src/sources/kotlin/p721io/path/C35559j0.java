package kotlin.p721io.path;

import cn.fly.tools.utils.C3529n;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Arrays;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.io.path.j0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35559j0 {
    /* renamed from: d */
    public static final Object m144075d(Path path, LinkOption[] linkOptionArr) {
        try {
            LinkOption[] linkOptionArr2 = (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length);
            BasicFileAttributes attributes = Files.readAttributes(path, (Class<BasicFileAttributes>) C3529n.m8336a(), (LinkOption[]) Arrays.copyOf(linkOptionArr2, linkOptionArr2.length));
            C35645f0.m144275o(attributes, "readAttributes(...)");
            return attributes.fileKey();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static final boolean m144074c(C35618y c35618y) {
        for (C35618y c35618yM144177c = c35618y.m144177c(); c35618yM144177c != null; c35618yM144177c = c35618yM144177c.m144177c()) {
            if (c35618yM144177c.m144176b() != null && c35618y.m144176b() != null) {
                if (C35645f0.m144267g(c35618yM144177c.m144176b(), c35618y.m144176b())) {
                    return true;
                }
            } else {
                try {
                    if (Files.isSameFile(c35618yM144177c.m144178d(), c35618y.m144178d())) {
                        return true;
                    }
                } catch (IOException | SecurityException unused) {
                    continue;
                }
            }
        }
        return false;
    }
}
