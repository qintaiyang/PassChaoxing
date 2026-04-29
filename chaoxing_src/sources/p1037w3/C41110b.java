package p1037w3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.bitmap.C5512e0;
import p058c4.C3114l;
import p758m3.C37615e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41110b implements InterfaceC41113e<Bitmap, BitmapDrawable> {

    /* renamed from: a */
    public final Resources f149280a;

    public C41110b(@NonNull Context context) {
        this(context.getResources());
    }

    @Deprecated
    public C41110b(@NonNull Resources resources, InterfaceC5447e interfaceC5447e) {
        this(resources);
    }

    @Override // p1037w3.InterfaceC41113e
    @Nullable
    /* renamed from: a */
    public InterfaceC5482s<BitmapDrawable> mo166210a(@NonNull InterfaceC5482s<Bitmap> interfaceC5482s, @NonNull C37615e c37615e) {
        return C5512e0.m17992c(this.f149280a, interfaceC5482s);
    }

    public C41110b(@NonNull Resources resources) {
        this.f149280a = (Resources) C3114l.m5082d(resources);
    }
}
