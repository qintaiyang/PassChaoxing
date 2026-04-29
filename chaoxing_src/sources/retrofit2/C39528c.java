package retrofit2;

import android.annotation.TargetApi;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import retrofit2.InterfaceC39532e;
import retrofit2.InterfaceC39540i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C39528c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(24)
    /* renamed from: retrofit2.c$a */
    public static final class a extends C39528c {
        @Override // retrofit2.C39528c
        /* renamed from: a */
        public List<? extends InterfaceC39532e.a> mo160377a(@Nullable Executor executor) {
            return Arrays.asList(new C39538h(), new C39542j(executor));
        }

        @Override // retrofit2.C39528c
        /* renamed from: b */
        public List<? extends InterfaceC39540i.a> mo160378b() {
            return Collections.singletonList(new C39557w());
        }
    }

    /* renamed from: a */
    public List<? extends InterfaceC39532e.a> mo160377a(@Nullable Executor executor) {
        return Collections.singletonList(new C39542j(executor));
    }

    /* renamed from: b */
    public List<? extends InterfaceC39540i.a> mo160378b() {
        return Collections.EMPTY_LIST;
    }
}
