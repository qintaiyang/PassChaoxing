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
import com.chaoxing.android.cxfile.C6238b;
import com.chaoxing.android.cxfile.C6239c;
import com.chaoxing.android.cxfile.MimeTypes;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33935z0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33935z0 implements InterfaceC33893e0<Uri> {

    /* renamed from: a */
    public final Context f129372a;

    /* renamed from: b */
    public final Uri f129373b;

    /* renamed from: c */
    public String f129374c;

    /* renamed from: d */
    public String f129375d;

    /* renamed from: e */
    public String f129376e;

    /* renamed from: f */
    public String f129377f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.z0$a */
    public class a extends LiveData<Uri> {

        /* renamed from: a */
        public final AtomicBoolean f129378a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129378a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33935z0.a aVar = this.f129370a;
                        aVar.postValue(C33935z0.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: c */
    private ContentValues m137059c(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m137060d(str, str2);
        }
        ContentValues contentValues = new ContentValues();
        String str3 = this.f129375d;
        File file = str3 != null ? this.f129376e != null ? new File(Environment.getExternalStoragePublicDirectory(this.f129375d), this.f129376e) : Environment.getExternalStoragePublicDirectory(str3) : this.f129376e != null ? new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), this.f129376e) : new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "Camera");
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        contentValues.put("_data", new File(file, str).getAbsolutePath());
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        return contentValues;
    }

    @RequiresApi(api = 29)
    /* renamed from: d */
    private ContentValues m137060d(String str, String str2) {
        StringBuilder sb2;
        String str3;
        String str4;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        if (this.f129375d != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f129375d);
            if (this.f129376e != null) {
                str4 = File.separator + this.f129376e;
            } else {
                str4 = "";
            }
            sb3.append(str4);
            contentValues.put("relative_path", sb3.toString());
        } else {
            if (this.f129376e != null) {
                sb2 = new StringBuilder();
                sb2.append(Environment.DIRECTORY_PICTURES);
                sb2.append(File.separator);
                str3 = this.f129376e;
            } else {
                sb2 = new StringBuilder();
                sb2.append(Environment.DIRECTORY_DCIM);
                sb2.append(File.separator);
                str3 = "Camera";
            }
            sb2.append(str3);
            contentValues.put("relative_path", sb2.toString());
        }
        contentValues.put("is_pending", (Integer) 1);
        return contentValues;
    }

    /* renamed from: b */
    public InterfaceC33893e0<LiveData<Uri>> m137061b() {
        return new InterfaceC33893e0() { // from class: i9.x0
            @Override // p650i9.InterfaceC33893e0
            public final Object execute() {
                return C33935z0.m137058a(this.f129368a);
            }
        };
    }

    @Override // p650i9.InterfaceC33893e0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Uri execute() {
        Uri uriInsert;
        String strM22560c = this.f129377f;
        if (strM22560c == null) {
            strM22560c = C6239c.m22560c(this.f129372a, this.f129373b);
        }
        String strM22557a = strM22560c != null ? C6238b.m22557a(strM22560c) : null;
        if (strM22557a == null) {
            return null;
        }
        String strM22565h = this.f129377f;
        if (strM22565h == null) {
            strM22565h = C6239c.m22565h(strM22557a);
        }
        String str = this.f129377f;
        ContentValues contentValuesM137059c = m137059c(strM22565h, str != null ? MimeTypes.m22555c(str) : C6239c.m22561d(this.f129372a, this.f129373b));
        ContentResolver contentResolver = this.f129372a.getContentResolver();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            String str2 = this.f129374c;
            if (str2 == null) {
                str2 = "external";
            }
            uriInsert = contentResolver.insert(MediaStore.Video.Media.getContentUri(str2), contentValuesM137059c);
        } else {
            uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValuesM137059c);
        }
        if (uriInsert == null) {
            return null;
        }
        try {
            C33929w0.m137050c(this.f129372a, this.f129373b, uriInsert);
            if (i11 < 29) {
                return uriInsert;
            }
            new ContentValues().put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValuesM137059c, null, null);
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
    public C33935z0 m137063f(String str) {
        this.f129377f = str;
        return this;
    }

    /* renamed from: g */
    public C33935z0 m137064g(String str) {
        this.f129376e = str;
        return this;
    }

    /* renamed from: h */
    public C33935z0 m137065h(String str) {
        this.f129375d = str;
        return this;
    }

    @RequiresApi(api = 29)
    /* renamed from: i */
    public C33935z0 m137066i(String str) {
        this.f129374c = str;
        return this;
    }

    public C33935z0(@NonNull Context context, @NonNull Uri uri) {
        this.f129372a = context;
        this.f129373b = uri;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m137058a(C33935z0 c33935z0) {
        c33935z0.getClass();
        return c33935z0.new a();
    }
}
