package p411z3;

import a4.f;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.ComponentCallbacks2C4889k;
import com.bumptech.glide.request.InterfaceC5047e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z3.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7899m<Z> extends AbstractC7891e<Z> {

    /* renamed from: e */
    public static final int f24661e = 1;

    /* renamed from: f */
    public static final Handler f24662f = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: d */
    public final ComponentCallbacks2C4889k f24663d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: z3.m$a */
    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((C7899m) message.obj).m26092a();
            return true;
        }
    }

    /* renamed from: c */
    public static <Z> C7899m<Z> m26091c(ComponentCallbacks2C4889k componentCallbacks2C4889k, int i9, int i10) {
        return new C7899m<>(componentCallbacks2C4889k, i9, i10);
    }

    /* renamed from: a */
    public void m26092a() {
        this.f24663d.m14327y(this);
    }

    public C7899m(ComponentCallbacks2C4889k componentCallbacks2C4889k, int i9, int i10) {
        super(i9, i10);
        this.f24663d = componentCallbacks2C4889k;
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: b */
    public void mo2181b(@NonNull Z z9, @Nullable f<? super Z> fVar) {
        InterfaceC5047e interfaceC5047eMo14228e = mo14228e();
        if (interfaceC5047eMo14228e != null && interfaceC5047eMo14228e.isComplete()) {
            f24662f.obtainMessage(1, this).sendToTarget();
        }
    }

    @Override // p411z3.InterfaceC7902p
    /* renamed from: f */
    public void mo14229f(@Nullable Drawable drawable) {
    }
}
