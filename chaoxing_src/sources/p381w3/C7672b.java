package p381w3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.resource.bitmap.C4986e0;
import p028c4.C2669l;
import p275m3.C6226e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w3.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7672b implements InterfaceC7675e<Bitmap, BitmapDrawable> {

    /* renamed from: a */
    public final Resources f23592a;

    public C7672b(@NonNull Context context) {
        this(context.getResources());
    }

    @Deprecated
    public C7672b(@NonNull Resources resources, InterfaceC4921e interfaceC4921e) {
        this(resources);
    }

    @Override // p381w3.InterfaceC7675e
    @Nullable
    /* renamed from: a */
    public InterfaceC4956s<BitmapDrawable> mo25133a(@NonNull InterfaceC4956s<Bitmap> interfaceC4956s, @NonNull C6226e c6226e) {
        return C4986e0.m14722c(this.f23592a, interfaceC4956s);
    }

    public C7672b(@NonNull Resources resources) {
        this.f23592a = (Resources) C2669l.m2151d(resources);
    }
}
