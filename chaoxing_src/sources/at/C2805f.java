package at;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.ComponentCallbacks2C5403c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: at.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2805f implements InterfaceC2801b, InterfaceC2803d {

    /* renamed from: a */
    public final Context f2779a;

    /* renamed from: b */
    public long f2780b;

    @Override // at.InterfaceC2801b
    /* renamed from: a */
    public long mo2937a(@Nullable MutableLiveData<C2804e> progress) {
        ComponentCallbacks2C5403c.m17360e(this.f2779a).m17373b();
        if (progress != null) {
            progress.postValue(progress.getValue().m2939a(this.f2780b));
        }
        return this.f2780b;
    }

    @Override // at.InterfaceC2803d
    /* renamed from: b */
    public void mo2938b(long cacheSize) {
        this.f2780b = cacheSize;
    }

    public C2805f(Context context, long cacheSize) {
        this.f2779a = context.getApplicationContext();
        this.f2780b = cacheSize;
    }
}
