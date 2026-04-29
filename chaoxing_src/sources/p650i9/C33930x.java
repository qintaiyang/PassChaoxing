package p650i9;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import ba.C2934b;
import com.chaoxing.android.cxfile.mediastore.MFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33930x;
import p921rh.C39569b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33930x implements InterfaceC33919r0<List<MFile>> {

    /* renamed from: g */
    public static final String[] f129359g = {"_id", "_data", "_display_name", "title", "_size", "mime_type", "date_added", "date_modified", "volume_name", "is_pending", "parent", C39569b.a.f143591d};

    /* renamed from: a */
    public final Context f129360a;

    /* renamed from: b */
    public final String f129361b;

    /* renamed from: c */
    public final String f129362c;

    /* renamed from: d */
    public final String[] f129363d;

    /* renamed from: e */
    public final String f129364e;

    /* renamed from: f */
    public String[] f129365f = f129359g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.x$a */
    public class a extends LiveData<List<MFile>> {

        /* renamed from: a */
        public final AtomicBoolean f129366a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129366a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.w
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33930x.a aVar = this.f129358a;
                        aVar.postValue(C33930x.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: b */
    public InterfaceC33919r0<LiveData<List<MFile>>> m137054b() {
        return new InterfaceC33919r0() { // from class: i9.v
            @Override // p650i9.InterfaceC33919r0
            public final Object execute() {
                return C33930x.m137053a(this.f129352a);
            }
        };
    }

    @Override // p650i9.InterfaceC33919r0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<MFile> execute() {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.f129360a.getContentResolver().query(MediaStore.Files.getContentUri(this.f129361b), (Build.VERSION.SDK_INT < 29 || (strArr = this.f129365f) == null) ? null : C33904k.m136987a((String[]) Arrays.copyOf(strArr, strArr.length)), this.f129362c, this.f129363d, this.f129364e);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(C33904k.m136990d(cursorQuery));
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
    public C33930x m137056d(String[] strArr) {
        this.f129365f = strArr;
        return this;
    }

    public C33930x(@NonNull Context context, @NonNull String str, @Nullable String str2, @Nullable String[] strArr, @Nullable String str3) {
        this.f129360a = context;
        this.f129361b = str;
        this.f129362c = str2;
        this.f129363d = strArr;
        this.f129364e = str3;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m137053a(C33930x c33930x) {
        c33930x.getClass();
        return c33930x.new a();
    }
}
