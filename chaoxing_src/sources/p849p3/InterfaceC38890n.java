package p849p3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.InterfaceC5423d;
import java.util.Collections;
import java.util.List;
import p058c4.C3114l;
import p758m3.C37615e;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC38890n<Model, Data> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.n$a */
    public static class a<Data> {

        /* renamed from: a */
        public final InterfaceC37612b f141841a;

        /* renamed from: b */
        public final List<InterfaceC37612b> f141842b;

        /* renamed from: c */
        public final InterfaceC5423d<Data> f141843c;

        public a(@NonNull InterfaceC37612b interfaceC37612b, @NonNull InterfaceC5423d<Data> interfaceC5423d) {
            this(interfaceC37612b, Collections.EMPTY_LIST, interfaceC5423d);
        }

        public a(@NonNull InterfaceC37612b interfaceC37612b, @NonNull List<InterfaceC37612b> list, @NonNull InterfaceC5423d<Data> interfaceC5423d) {
            this.f141841a = (InterfaceC37612b) C3114l.m5082d(interfaceC37612b);
            this.f141842b = (List) C3114l.m5082d(list);
            this.f141843c = (InterfaceC5423d) C3114l.m5082d(interfaceC5423d);
        }
    }

    @Nullable
    /* renamed from: a */
    a<Data> mo105579a(@NonNull Model model, int i11, int i12, @NonNull C37615e c37615e);

    /* renamed from: b */
    boolean mo105580b(@NonNull Model model);
}
