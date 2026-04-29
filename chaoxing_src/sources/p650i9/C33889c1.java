package p650i9;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import ba.C2934b;
import com.chaoxing.android.cxfile.mediastore.Video;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33889c1;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.c1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33889c1 implements InterfaceC33919r0<List<Video>> {

    /* renamed from: g */
    public static final String[] f129254g = {"_id", "_data", "_display_name", "title", "_size", "mime_type", "date_added", "date_modified", "width", "height", "orientation", "bitrate", "duration", "is_drm", "volume_name", "datetaken", "is_pending"};

    /* renamed from: a */
    public final Context f129255a;

    /* renamed from: b */
    public final String f129256b;

    /* renamed from: c */
    public final String f129257c;

    /* renamed from: d */
    public final String[] f129258d;

    /* renamed from: e */
    public final String f129259e;

    /* renamed from: f */
    public String[] f129260f = f129254g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.c1$a */
    public class a extends LiveData<List<Video>> {

        /* renamed from: a */
        public final AtomicBoolean f129261a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129261a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.b1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33889c1.a aVar = this.f129251a;
                        aVar.postValue(C33889c1.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: b */
    public InterfaceC33919r0<LiveData<List<Video>>> m136947b() {
        return new InterfaceC33919r0() { // from class: i9.a1
            @Override // p650i9.InterfaceC33919r0
            public final Object execute() {
                return C33889c1.m136946a(this.f129248a);
            }
        };
    }

    @Override // p650i9.InterfaceC33919r0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<Video> execute() {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.f129255a.getContentResolver().query(MediaStore.Video.Media.getContentUri(this.f129256b), (Build.VERSION.SDK_INT < 29 || (strArr = this.f129260f) == null) ? null : C33904k.m136987a((String[]) Arrays.copyOf(strArr, strArr.length)), this.f129257c, this.f129258d, this.f129259e);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(C33904k.m136992f(cursorQuery));
                    } finally {
                    }
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return arrayList;
        } catch (Exception e11) {
            C2934b.m4126j().m4157d("CX-FILE", e11);
            return arrayList;
        }
    }

    /* renamed from: d */
    public C33889c1 m136949d(String[] strArr) {
        this.f129260f = strArr;
        return this;
    }

    public C33889c1(@NonNull Context context, @NonNull String str, @Nullable String str2, @Nullable String[] strArr, @Nullable String str3) {
        this.f129255a = context;
        this.f129256b = str;
        this.f129257c = str2;
        this.f129258d = strArr;
        this.f129259e = str3;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m136946a(C33889c1 c33889c1) {
        c33889c1.getClass();
        return c33889c1.new a();
    }
}
