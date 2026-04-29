package kotlin.p721io.path;

import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Arrays;
import kotlin.C35487h2;
import kotlin.jvm.internal.C35645f0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35590r
/* renamed from: kotlin.io.path.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35533e implements InterfaceC35513a {

    /* renamed from: a */
    @NotNull
    public static final C35533e f133588a = new C35533e();

    @Override // kotlin.p721io.path.InterfaceC35513a
    @NotNull
    /* renamed from: a */
    public CopyActionResult mo143943a(@NotNull Path path, @NotNull Path target, boolean z11) {
        C35645f0.m144276p(path, "<this>");
        C35645f0.m144276p(target, "target");
        LinkOption[] linkOptionArrM144171a = C35614x.f133616a.m144171a(z11);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptionArrM144171a, linkOptionArrM144171a.length);
        if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) && Files.isDirectory(target, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            C35487h2 c35487h2 = C35487h2.f133515a;
        } else {
            CopyOption[] copyOptionArr = (CopyOption[]) Arrays.copyOf(linkOptionArrM144171a, linkOptionArrM144171a.length);
            C35645f0.m144275o(Files.copy(path, target, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "copy(...)");
        }
        return CopyActionResult.CONTINUE;
    }
}
