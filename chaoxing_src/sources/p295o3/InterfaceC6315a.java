package p295o3;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC6315a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.a$a */
    public interface a {

        /* renamed from: a */
        public static final int f19479a = 262144000;

        /* renamed from: b */
        public static final String f19480b = "image_manager_disk_cache";

        @Nullable
        InterfaceC6315a build();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.a$b */
    public interface b {
        /* renamed from: a */
        boolean mo14512a(@NonNull File file);
    }

    @Nullable
    /* renamed from: a */
    File mo21071a(InterfaceC6223b interfaceC6223b);

    /* renamed from: b */
    void mo21072b(InterfaceC6223b interfaceC6223b, b bVar);

    /* renamed from: c */
    void mo21073c(InterfaceC6223b interfaceC6223b);

    void clear();
}
