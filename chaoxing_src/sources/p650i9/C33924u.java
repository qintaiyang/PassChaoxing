package p650i9;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.cxfile.C6239c;
import com.chaoxing.android.cxfile.MimeTypes;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33924u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33924u implements InterfaceC33893e0<Uri> {

    /* renamed from: a */
    public final Context f129343a;

    /* renamed from: b */
    public final Uri f129344b;

    /* renamed from: c */
    public String f129345c;

    /* renamed from: d */
    public String f129346d;

    /* renamed from: e */
    public String f129347e;

    /* renamed from: f */
    public String f129348f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.u$a */
    public class a extends LiveData<Uri> {

        /* renamed from: a */
        public final AtomicBoolean f129349a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129349a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33924u.a aVar = this.f129341a;
                        aVar.postValue(C33924u.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: c */
    private ContentValues m137034c(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m137035d(str, str2);
        }
        ContentValues contentValues = new ContentValues();
        String str3 = this.f129346d;
        File file = str3 != null ? this.f129347e != null ? new File(Environment.getExternalStoragePublicDirectory(this.f129346d), this.f129347e) : Environment.getExternalStoragePublicDirectory(str3) : this.f129347e != null ? new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), this.f129347e) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        contentValues.put("_data", new File(file, str).getAbsolutePath());
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        contentValues.put("is_pending", (Integer) 1);
        return contentValues;
    }

    @RequiresApi(api = 29)
    /* renamed from: d */
    private ContentValues m137035d(String str, String str2) {
        String str3;
        String str4;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        if (this.f129346d == null) {
            if (this.f129347e != null) {
                str3 = Environment.DIRECTORY_DOWNLOADS + File.separator + this.f129347e;
            } else {
                str3 = Environment.DIRECTORY_DOWNLOADS;
            }
            contentValues.put("relative_path", str3);
            return contentValues;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f129346d);
        if (this.f129347e != null) {
            str4 = File.separator + this.f129347e;
        } else {
            str4 = "";
        }
        sb2.append(str4);
        contentValues.put("relative_path", sb2.toString());
        return contentValues;
    }

    /* renamed from: b */
    public InterfaceC33893e0<LiveData<Uri>> m137036b() {
        return new InterfaceC33893e0() { // from class: i9.s
            @Override // p650i9.InterfaceC33893e0
            public final Object execute() {
                return C33924u.m137033a(this.f129340a);
            }
        };
    }

    @Override // p650i9.InterfaceC33893e0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Uri execute() {
        Uri uriInsert;
        String strM22560c = this.f129348f;
        if (strM22560c == null) {
            strM22560c = C6239c.m22560c(this.f129343a, this.f129344b);
        }
        String str = this.f129348f;
        ContentValues contentValuesM137034c = m137034c(strM22560c, str != null ? MimeTypes.m22555c(str) : C6239c.m22561d(this.f129343a, this.f129344b));
        ContentResolver contentResolver = this.f129343a.getContentResolver();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            String str2 = this.f129345c;
            uriInsert = contentResolver.insert(MediaStore.Files.getContentUri(str2 != null ? str2 : "external"), contentValuesM137034c);
        } else {
            uriInsert = contentResolver.insert(MediaStore.Files.getContentUri("external"), contentValuesM137034c);
        }
        if (uriInsert == null) {
            return null;
        }
        try {
            C33929w0.m137050c(this.f129343a, this.f129344b, uriInsert);
            if (i11 < 29) {
                return uriInsert;
            }
            new ContentValues().put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValuesM137034c, null, null);
            return uriInsert;
        } catch (Exception e11) {
            e11.printStackTrace();
            try {
                contentResolver.delete(uriInsert, null, null);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: f */
    public C33924u m137038f(String str) {
        this.f129348f = str;
        return this;
    }

    /* renamed from: g */
    public C33924u m137039g(String str) {
        this.f129347e = str;
        return this;
    }

    /* renamed from: h */
    public C33924u m137040h(String str) {
        this.f129346d = str;
        return this;
    }

    @RequiresApi(api = 29)
    /* renamed from: i */
    public C33924u m137041i(String str) {
        this.f129345c = str;
        return this;
    }

    public C33924u(@NonNull Context context, @NonNull Uri uri) {
        this.f129343a = context;
        this.f129344b = uri;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m137033a(C33924u c33924u) {
        c33924u.getClass();
        return c33924u.new a();
    }
}
