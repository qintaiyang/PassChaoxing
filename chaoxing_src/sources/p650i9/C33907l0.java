package p650i9;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33907l0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.l0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33907l0 implements InterfaceC33908m<Integer> {

    /* renamed from: a */
    public final Context f129306a;

    /* renamed from: b */
    public final Uri f129307b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.l0$a */
    public class a extends LiveData<Integer> {

        /* renamed from: a */
        public final AtomicBoolean f129308a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129308a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33907l0.a aVar = this.f129304a;
                        aVar.postValue(C33907l0.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: b */
    public InterfaceC33908m<LiveData<Integer>> m137003b() {
        return new InterfaceC33908m() { // from class: i9.j0
            @Override // p650i9.InterfaceC33908m
            public final Object execute() {
                return C33907l0.m137002a(this.f129303a);
            }
        };
    }

    @Override // p650i9.InterfaceC33908m
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Integer execute() {
        try {
            return Integer.valueOf(this.f129306a.getContentResolver().delete(this.f129307b, null, null));
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public C33907l0(@NonNull Context context, @Nullable Uri uri) {
        this.f129306a = context;
        this.f129307b = uri;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m137002a(C33907l0 c33907l0) {
        c33907l0.getClass();
        return c33907l0.new a();
    }
}
