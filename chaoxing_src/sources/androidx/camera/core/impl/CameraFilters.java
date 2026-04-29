package androidx.camera.core.impl;

import androidx.annotation.RequiresApi;
import androidx.camera.core.C0638e;
import androidx.camera.core.CameraFilter;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class CameraFilters {
    public static final CameraFilter ANY = new CameraFilter() { // from class: androidx.camera.core.impl.e
        @Override // androidx.camera.core.CameraFilter
        public final List filter(List list) {
            return CameraFilters.m1266a(list);
        }

        @Override // androidx.camera.core.CameraFilter
        public /* synthetic */ Identifier getIdentifier() {
            return C0638e.m1237a(this);
        }
    };
    public static final CameraFilter NONE = new CameraFilter() { // from class: androidx.camera.core.impl.f
        @Override // androidx.camera.core.CameraFilter
        public final List filter(List list) {
            return Collections.EMPTY_LIST;
        }

        @Override // androidx.camera.core.CameraFilter
        public /* synthetic */ Identifier getIdentifier() {
            return C0638e.m1237a(this);
        }
    };

    private CameraFilters() {
    }

    /* renamed from: a */
    public static /* synthetic */ List m1266a(List list) {
        return list;
    }
}
