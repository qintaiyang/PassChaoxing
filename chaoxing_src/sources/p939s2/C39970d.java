package p939s2;

import com.bumptech.glide.load.engine.executor.C5464b;
import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s2.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C39970d implements FileFilter {

    /* renamed from: a */
    public final /* synthetic */ C39969c f145764a;

    public C39970d(C39969c c39969c) {
        this.f145764a = c39969c;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        if (Pattern.matches(C5464b.f15974b, file.getName())) {
            return true;
        }
        return false;
    }
}
