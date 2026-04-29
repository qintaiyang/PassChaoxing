package p310p3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.InterfaceC4897d;
import java.util.Collections;
import java.util.List;
import p028c4.C2669l;
import p275m3.C6226e;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC6599n<Model, Data> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.n$a */
    public static class a<Data> {

        /* renamed from: a */
        public final InterfaceC6223b f19941a;

        /* renamed from: b */
        public final List<InterfaceC6223b> f19942b;

        /* renamed from: c */
        public final InterfaceC4897d<Data> f19943c;

        public a(@NonNull InterfaceC6223b interfaceC6223b, @NonNull InterfaceC4897d<Data> interfaceC4897d) {
            this(interfaceC6223b, Collections.EMPTY_LIST, interfaceC4897d);
        }

        public a(@NonNull InterfaceC6223b interfaceC6223b, @NonNull List<InterfaceC6223b> list, @NonNull InterfaceC4897d<Data> interfaceC4897d) {
            this.f19941a = (InterfaceC6223b) C2669l.m2151d(interfaceC6223b);
            this.f19942b = (List) C2669l.m2151d(list);
            this.f19943c = (InterfaceC4897d) C2669l.m2151d(interfaceC4897d);
        }
    }

    @Nullable
    /* renamed from: a */
    a<Data> mo21645a(@NonNull Model model, int i9, int i10, @NonNull C6226e c6226e);

    /* renamed from: b */
    boolean mo21646b(@NonNull Model model);
}
