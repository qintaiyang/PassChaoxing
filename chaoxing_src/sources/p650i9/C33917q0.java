package p650i9;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33917q0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.q0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33917q0 implements InterfaceC33921s0<Integer> {

    /* renamed from: a */
    public final Context f129326a;

    /* renamed from: b */
    public final Uri f129327b;

    /* renamed from: c */
    public final ContentValues f129328c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.q0$a */
    public class a extends LiveData<Integer> {

        /* renamed from: a */
        public final AtomicBoolean f129329a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129329a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.p0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33917q0.a aVar = this.f129324a;
                        aVar.postValue(C33917q0.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: b */
    public InterfaceC33921s0<LiveData<Integer>> m137025b() {
        return new InterfaceC33921s0() { // from class: i9.o0
            @Override // p650i9.InterfaceC33921s0
            public final Object execute() {
                return C33917q0.m137024a(this.f129322a);
            }
        };
    }

    @Override // p650i9.InterfaceC33921s0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Integer execute() {
        try {
            return Integer.valueOf(this.f129326a.getContentResolver().update(this.f129327b, this.f129328c, null, null));
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public C33917q0(@NonNull Context context, @NonNull Uri uri, @NonNull ContentValues contentValues) {
        this.f129326a = context;
        this.f129327b = uri;
        this.f129328c = contentValues;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m137024a(C33917q0 c33917q0) {
        c33917q0.getClass();
        return c33917q0.new a();
    }
}
