package p650i9;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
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
import p650i9.C33902j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33902j implements InterfaceC33893e0<Uri> {

    /* renamed from: a */
    public final Context f129293a;

    /* renamed from: b */
    public final Bitmap f129294b;

    /* renamed from: c */
    public String f129295c;

    /* renamed from: d */
    public String f129296d;

    /* renamed from: e */
    public String f129297e;

    /* renamed from: f */
    public Bitmap.CompressFormat f129298f = Bitmap.CompressFormat.JPEG;

    /* renamed from: g */
    public int f129299g = 100;

    /* renamed from: h */
    public String f129300h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.j$a */
    public class a extends LiveData<Uri> {

        /* renamed from: a */
        public final AtomicBoolean f129301a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129301a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33902j.a aVar = this.f129292a;
                        aVar.postValue(C33902j.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: c */
    private ContentValues m136976c(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m136977d(str, str2);
        }
        ContentValues contentValues = new ContentValues();
        String str3 = this.f129296d;
        File file = str3 != null ? this.f129297e != null ? new File(Environment.getExternalStoragePublicDirectory(this.f129296d), this.f129297e) : Environment.getExternalStoragePublicDirectory(str3) : this.f129297e != null ? new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), this.f129297e) : new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "Camera");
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
    private ContentValues m136977d(String str, String str2) {
        StringBuilder sb2;
        String str3;
        String str4;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        if (this.f129296d != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f129296d);
            if (this.f129297e != null) {
                str4 = File.separator + this.f129297e;
            } else {
                str4 = "";
            }
            sb3.append(str4);
            contentValues.put("relative_path", sb3.toString());
        } else {
            if (this.f129297e != null) {
                sb2 = new StringBuilder();
                sb2.append(Environment.DIRECTORY_PICTURES);
                sb2.append(File.separator);
                str3 = this.f129297e;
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
    public InterfaceC33893e0<LiveData<Uri>> m136978b() {
        return new InterfaceC33893e0() { // from class: i9.h
            @Override // p650i9.InterfaceC33893e0
            public final Object execute() {
                return C33902j.m136975a(this.f129291a);
            }
        };
    }

    @Override // p650i9.InterfaceC33893e0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Uri execute() {
        Uri uriInsert;
        String strM22563f = this.f129300h;
        if (strM22563f == null) {
            strM22563f = C6239c.m22563f(this.f129298f);
        }
        String strM22555c = MimeTypes.m22555c(strM22563f);
        Bitmap.CompressFormat compressFormatM22558a = this.f129300h != null ? C6239c.m22558a(strM22563f) : this.f129298f;
        if (compressFormatM22558a == null) {
            return null;
        }
        ContentValues contentValuesM136976c = m136976c(strM22563f, strM22555c);
        ContentResolver contentResolver = this.f129293a.getContentResolver();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            String str = this.f129295c;
            if (str == null) {
                str = "external";
            }
            uriInsert = contentResolver.insert(MediaStore.Images.Media.getContentUri(str), contentValuesM136976c);
        } else {
            uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValuesM136976c);
        }
        if (uriInsert == null) {
            return null;
        }
        try {
            C33929w0.m137049b(this.f129293a, this.f129294b, uriInsert, compressFormatM22558a, this.f129299g);
            if (i11 < 29) {
                return uriInsert;
            }
            new ContentValues().put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValuesM136976c, null, null);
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
    public C33902j m136980f(@NonNull Bitmap.CompressFormat compressFormat) {
        this.f129298f = compressFormat;
        return this;
    }

    /* renamed from: g */
    public C33902j m136981g(String str) {
        this.f129300h = str;
        return this;
    }

    /* renamed from: h */
    public C33902j m136982h(String str) {
        this.f129297e = str;
        return this;
    }

    /* renamed from: i */
    public C33902j m136983i(String str) {
        this.f129296d = str;
        return this;
    }

    /* renamed from: j */
    public C33902j m136984j(int i11) {
        this.f129299g = i11;
        return this;
    }

    @RequiresApi(api = 29)
    /* renamed from: k */
    public C33902j m136985k(String str) {
        this.f129295c = str;
        return this;
    }

    public C33902j(@NonNull Context context, @NonNull Bitmap bitmap) {
        this.f129293a = context;
        this.f129294b = bitmap;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m136975a(C33902j c33902j) {
        c33902j.getClass();
        return c33902j.new a();
    }
}
