package p650i9;

import android.content.Context;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import ba.C2934b;
import com.chaoxing.android.cxfile.mediastore.Audio;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33896g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33896g implements InterfaceC33919r0<List<Audio>> {

    /* renamed from: g */
    public static final String[] f129282g = {"_id", "_data", "_display_name", "title", "_size", "mime_type", "date_added", "date_modified", "bitrate", "duration", "is_drm", "volume_name", "datetaken", "is_pending"};

    /* renamed from: a */
    public final Context f129283a;

    /* renamed from: b */
    public final String f129284b;

    /* renamed from: c */
    public final String f129285c;

    /* renamed from: d */
    public final String[] f129286d;

    /* renamed from: e */
    public final String f129287e;

    /* renamed from: f */
    public String[] f129288f = f129282g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.g$a */
    public class a extends LiveData<List<Audio>> {

        /* renamed from: a */
        public final AtomicBoolean f129289a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129289a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33896g.a aVar = this.f129281a;
                        aVar.postValue(C33896g.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: b */
    public InterfaceC33919r0<LiveData<List<Audio>>> m136968b() {
        return new InterfaceC33919r0() { // from class: i9.e
            @Override // p650i9.InterfaceC33919r0
            public final Object execute() {
                return C33896g.m136967a(this.f129280a);
            }
        };
    }

    @Override // p650i9.InterfaceC33919r0
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<Audio> execute() {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.f129283a.getContentResolver().query(MediaStore.Audio.Media.getContentUri(this.f129284b), (Build.VERSION.SDK_INT < 29 || (strArr = this.f129288f) == null) ? null : C33904k.m136987a((String[]) Arrays.copyOf(strArr, strArr.length)), this.f129285c, this.f129286d, this.f129287e);
            if (cursorQuery != null) {
                while (cursorQuery.moveToNext()) {
                    try {
                        arrayList.add(C33904k.m136988b(cursorQuery));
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
    public C33896g m136970d(String[] strArr) {
        this.f129288f = strArr;
        return this;
    }

    public C33896g(@NonNull Context context, @NonNull String str, @Nullable String str2, @Nullable String[] strArr, @Nullable String str3) {
        this.f129283a = context;
        this.f129284b = str;
        this.f129285c = str2;
        this.f129286d = strArr;
        this.f129287e = str3;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m136967a(C33896g c33896g) {
        c33896g.getClass();
        return c33896g.new a();
    }
}
