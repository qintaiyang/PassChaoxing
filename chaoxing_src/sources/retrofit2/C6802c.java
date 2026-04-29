package retrofit2;

import android.annotation.TargetApi;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import retrofit2.InterfaceC6806e;
import retrofit2.InterfaceC6814i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6802c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @TargetApi(24)
    /* renamed from: retrofit2.c$a */
    public static final class a extends C6802c {
        @Override // retrofit2.C6802c
        /* renamed from: a */
        public List<? extends InterfaceC6806e.a> mo22246a(@Nullable Executor executor) {
            return Arrays.asList(new C6812h(), new C6816j(executor));
        }

        @Override // retrofit2.C6802c
        /* renamed from: b */
        public List<? extends InterfaceC6814i.a> mo22247b() {
            return Collections.singletonList(new C6831w());
        }
    }

    /* renamed from: a */
    public List<? extends InterfaceC6806e.a> mo22246a(@Nullable Executor executor) {
        return Collections.singletonList(new C6816j(executor));
    }

    /* renamed from: b */
    public List<? extends InterfaceC6814i.a> mo22247b() {
        return Collections.EMPTY_LIST;
    }
}
