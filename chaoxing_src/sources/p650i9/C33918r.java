package p650i9;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.LiveData;
import ba.C2934b;
import com.chaoxing.android.cxfile.mediastore.Download;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33918r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 29)
/* renamed from: i9.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33918r implements InterfaceC33919r0<List<Download>> {

    /* renamed from: g */
    public static final String[] f129331g = {"_id", "_data", "_display_name", "title", "_size", "mime_type", "date_added", "date_modified", "datetaken", "download_uri", "referer_uri", "volume_name", "is_pending"};

    /* renamed from: a */
    public final Context f129332a;

    /* renamed from: b */
    public final String f129333b;

    /* renamed from: c */
    public final String f129334c;

    /* renamed from: d */
    public final String[] f129335d;

    /* renamed from: e */
    public final String f129336e;

    /* renamed from: f */
    public String[] f129337f = f129331g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.r$a */
    public class a extends LiveData<List<Download>> {

        /* renamed from: a */
        public final AtomicBoolean f129338a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129338a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33918r.a aVar = this.f129325a;
                        aVar.postValue(C33918r.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: b */
    public InterfaceC33919r0<LiveData<List<Download>>> m137029b() {
        return new InterfaceC33919r0() { // from class: i9.p
            @Override // p650i9.InterfaceC33919r0
            public final Object execute() {
                return C33918r.m137028a(this.f129323a);
            }
        };
    }

    @Override // p650i9.InterfaceC33919r0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<Download> execute() {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.f129332a.getContentResolver().query(MediaStore.Downloads.getContentUri(this.f129333b), (Build.VERSION.SDK_INT < 29 || (strArr = this.f129337f) == null) ? null : C33904k.m136987a((String[]) Arrays.copyOf(strArr, strArr.length)), this.f129334c, this.f129335d, this.f129336e);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(C33904k.m136989c(cursorQuery));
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
    public C33918r m137031d(String[] strArr) {
        this.f129337f = strArr;
        return this;
    }

    public C33918r(@NonNull Context context, @NonNull String str, @Nullable String str2, @Nullable String[] strArr, @Nullable String str3) {
        this.f129332a = context;
        this.f129333b = str;
        this.f129334c = str2;
        this.f129335d = strArr;
        this.f129336e = str3;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m137028a(C33918r c33918r) {
        c33918r.getClass();
        return c33918r.new a();
    }
}
