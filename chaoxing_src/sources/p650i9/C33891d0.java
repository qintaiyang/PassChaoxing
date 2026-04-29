package p650i9;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import ba.C2934b;
import com.chaoxing.android.cxfile.mediastore.Image;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33891d0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33891d0 implements InterfaceC33919r0<List<Image>> {

    /* renamed from: g */
    public static final String[] f129271g = {"_id", "_data", "_display_name", "title", "_size", "mime_type", "date_added", "date_modified", "width", "height", "orientation", "volume_name", "datetaken", "is_pending"};

    /* renamed from: a */
    public final Context f129272a;

    /* renamed from: b */
    public final String f129273b;

    /* renamed from: c */
    public final String f129274c;

    /* renamed from: d */
    public final String[] f129275d;

    /* renamed from: e */
    public final String f129276e;

    /* renamed from: f */
    public String[] f129277f = f129271g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.d0$a */
    public class a extends LiveData<List<Image>> {

        /* renamed from: a */
        public final AtomicBoolean f129278a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129278a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33891d0.a aVar = this.f129253a;
                        aVar.postValue(C33891d0.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: b */
    public InterfaceC33919r0<LiveData<List<Image>>> m136962b() {
        return new InterfaceC33919r0() { // from class: i9.b0
            @Override // p650i9.InterfaceC33919r0
            public final Object execute() {
                return C33891d0.m136961a(this.f129250a);
            }
        };
    }

    @Override // p650i9.InterfaceC33919r0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<Image> execute() {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.f129272a.getContentResolver().query(MediaStore.Images.Media.getContentUri(this.f129273b), (Build.VERSION.SDK_INT < 29 || (strArr = this.f129277f) == null) ? null : C33904k.m136987a((String[]) Arrays.copyOf(strArr, strArr.length)), this.f129274c, this.f129275d, this.f129276e);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(C33904k.m136991e(cursorQuery));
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
    public C33891d0 m136964d(String[] strArr) {
        this.f129277f = strArr;
        return this;
    }

    public C33891d0(@NonNull Context context, @NonNull String str, @Nullable String str2, @Nullable String[] strArr, @Nullable String str3) {
        this.f129272a = context;
        this.f129273b = str;
        this.f129274c = str2;
        this.f129275d = strArr;
        this.f129276e = str3;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m136961a(C33891d0 c33891d0) {
        c33891d0.getClass();
        return c33891d0.new a();
    }
}
