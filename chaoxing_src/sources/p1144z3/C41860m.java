package p1144z3;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.request.InterfaceC5573e;
import p005a4.InterfaceC0070f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C41860m<Z> extends AbstractC41852e<Z> {

    /* renamed from: e */
    public static final int f151935e = 1;

    /* renamed from: f */
    public static final Handler f151936f = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: d */
    public final ComponentCallbacks2C5415k f151937d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z3.m$a */
    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((C41860m) message.obj).m169276a();
            return true;
        }
    }

    /* renamed from: c */
    public static <Z> C41860m<Z> m169275c(ComponentCallbacks2C5415k componentCallbacks2C5415k, int i11, int i12) {
        return new C41860m<>(componentCallbacks2C5415k, i11, i12);
    }

    /* renamed from: a */
    public void m169276a() {
        this.f151937d.m17597y(this);
    }

    public C41860m(ComponentCallbacks2C5415k componentCallbacks2C5415k, int i11, int i12) {
        super(i11, i12);
        this.f151937d = componentCallbacks2C5415k;
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: b */
    public void mo5112b(@NonNull Z z11, @Nullable InterfaceC0070f<? super Z> interfaceC0070f) {
        InterfaceC5573e interfaceC5573eMo17498e = mo17498e();
        if (interfaceC5573eMo17498e != null && interfaceC5573eMo17498e.isComplete()) {
            f151936f.obtainMessage(1, this).sendToTarget();
        }
    }

    @Override // p1144z3.InterfaceC41863p
    /* renamed from: f */
    public void mo17499f(@Nullable Drawable drawable) {
    }
}
