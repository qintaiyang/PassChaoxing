package p005a4;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.load.DataSource;
import p005a4.C0075k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a4.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0072h<R> implements InterfaceC0071g<R> {

    /* renamed from: a */
    public final C0075k.a f233a;

    /* renamed from: b */
    public InterfaceC0070f<R> f234b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a4.h$a */
    public static class a implements C0075k.a {

        /* renamed from: a */
        public final Animation f235a;

        @Override // p005a4.C0075k.a
        /* renamed from: a */
        public Animation mo267a(Context context) {
            return this.f235a;
        }

        public a(Animation animation) {
            this.f235a = animation;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a4.h$b */
    public static class b implements C0075k.a {

        /* renamed from: a */
        public final int f236a;

        @Override // p005a4.C0075k.a
        /* renamed from: a */
        public Animation mo267a(Context context) {
            return AnimationUtils.loadAnimation(context, this.f236a);
        }

        public b(int i11) {
            this.f236a = i11;
        }
    }

    public C0072h(Animation animation) {
        this(new a(animation));
    }

    public C0072h(int i11) {
        this(new b(i11));
    }

    @Override // p005a4.InterfaceC0071g
    /* renamed from: a */
    public InterfaceC0070f<R> mo255a(DataSource dataSource, boolean z11) {
        if (dataSource == DataSource.MEMORY_CACHE || !z11) {
            return C0069e.m263b();
        }
        if (this.f234b == null) {
            this.f234b = new C0075k(this.f233a);
        }
        return this.f234b;
    }

    public C0072h(C0075k.a aVar) {
        this.f233a = aVar;
    }
}
