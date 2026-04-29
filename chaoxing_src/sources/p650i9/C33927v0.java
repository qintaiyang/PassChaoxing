package p650i9;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import ba.C2934b;
import com.chaoxing.android.cxfile.C6289h;
import com.chaoxing.android.cxfile.mediastore.Media;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33927v0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.v0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33927v0 implements InterfaceC33919r0<Media> {

    /* renamed from: a */
    public final Context f129353a;

    /* renamed from: b */
    public final Uri f129354b;

    /* renamed from: c */
    public String[] f129355c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.v0$a */
    public class a extends LiveData<Media> {

        /* renamed from: a */
        public final AtomicBoolean f129356a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129356a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.u0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33927v0.a aVar = this.f129351a;
                        aVar.postValue(C33927v0.this.execute());
                    }
                }).start();
            }
        }
    }

    @Override // p650i9.InterfaceC33919r0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Media execute() {
        Media mediaM136989c;
        String[] strArr;
        try {
        } catch (Exception e11) {
            C2934b.m4126j().m4157d("CX-FILE", e11);
        }
        if (!C6289h.m22766h(this.f129354b)) {
            return null;
        }
        int i11 = Build.VERSION.SDK_INT;
        Cursor cursorQuery = this.f129353a.getContentResolver().query(this.f129354b, (i11 < 29 || (strArr = this.f129355c) == null) ? null : C33904k.m136987a((String[]) Arrays.copyOf(strArr, strArr.length)), null, null, null);
        if (cursorQuery != null) {
            try {
                if (cursorQuery.moveToNext()) {
                    if (C6289h.m22765g(this.f129354b)) {
                        mediaM136989c = C33904k.m136991e(cursorQuery);
                    } else if (C6289h.m22768j(this.f129354b)) {
                        mediaM136989c = C33904k.m136992f(cursorQuery);
                    } else if (C6289h.m22759a(this.f129354b)) {
                        mediaM136989c = C33904k.m136988b(cursorQuery);
                    } else if (C6289h.m22764f(this.f129354b)) {
                        mediaM136989c = C33904k.m136990d(cursorQuery);
                    } else if (i11 >= 29 && C6289h.m22762d(this.f129354b)) {
                        mediaM136989c = C33904k.m136989c(cursorQuery);
                    }
                    cursorQuery.close();
                    return mediaM136989c;
                }
            } finally {
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* renamed from: b */
    public InterfaceC33919r0<LiveData<Media>> m137044b() {
        return new InterfaceC33919r0() { // from class: i9.t0
            @Override // p650i9.InterfaceC33919r0
            public final Object execute() {
                return C33927v0.m137043a(this.f129342a);
            }
        };
    }

    /* renamed from: d */
    public C33927v0 m137046d(String[] strArr) {
        this.f129355c = strArr;
        return this;
    }

    public C33927v0(@NonNull Context context, @NonNull Uri uri) {
        this.f129353a = context;
        this.f129354b = uri;
        if (C6289h.m22765g(uri)) {
            this.f129355c = C33891d0.f129271g;
        } else {
            if (C6289h.m22768j(uri)) {
                this.f129355c = C33889c1.f129254g;
                return;
            }
            throw new IllegalArgumentException("不是媒体类型Uri: " + uri);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m137043a(C33927v0 c33927v0) {
        c33927v0.getClass();
        return c33927v0.new a();
    }
}
