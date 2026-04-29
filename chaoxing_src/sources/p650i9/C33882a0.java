package p650i9;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.cxfile.C6238b;
import com.chaoxing.android.cxfile.C6239c;
import com.chaoxing.android.cxfile.MimeTypes;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import p650i9.C33882a0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: i9.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33882a0 implements InterfaceC33893e0<Object> {

    /* renamed from: a */
    public final Context f129240a;

    /* renamed from: b */
    public final Uri f129241b;

    /* renamed from: c */
    public String f129242c;

    /* renamed from: d */
    public String f129243d;

    /* renamed from: e */
    public String f129244e;

    /* renamed from: f */
    public String f129245f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.a0$a */
    public class a extends LiveData<Uri> {

        /* renamed from: a */
        public final AtomicBoolean f129246a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129246a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33882a0.a aVar = this.f129371a;
                        aVar.postValue(C33882a0.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: c */
    private ContentValues m136936c(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m136938d(str, str2);
        }
        String str3 = this.f129243d;
        File file = str3 != null ? this.f129244e != null ? new File(Environment.getExternalStoragePublicDirectory(this.f129243d), this.f129244e) : Environment.getExternalStoragePublicDirectory(str3) : this.f129244e != null ? new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), this.f129244e) : new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "Camera");
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        File file2 = new File(file, str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", file2.getAbsolutePath());
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        return contentValues;
    }

    /* renamed from: b */
    public InterfaceC33893e0<LiveData<Uri>> m136937b() {
        return new InterfaceC33893e0() { // from class: i9.y
            @Override // p650i9.InterfaceC33893e0
            public final Object execute() {
                return C33882a0.m136935a(this.f129369a);
            }
        };
    }

    @RequiresApi(api = 29)
    /* renamed from: d */
    public final ContentValues m136938d(String str, String str2) {
        StringBuilder sb2;
        String str3;
        String str4;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        if (this.f129243d != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(this.f129243d);
            if (this.f129244e != null) {
                str4 = File.separator + this.f129244e;
            } else {
                str4 = "";
            }
            sb3.append(str4);
            contentValues.put("relative_path", sb3.toString());
        } else {
            if (this.f129244e != null) {
                sb2 = new StringBuilder();
                sb2.append(Environment.DIRECTORY_PICTURES);
                sb2.append(File.separator);
                str3 = this.f129244e;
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

    @Override // p650i9.InterfaceC33893e0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Uri execute() {
        Uri uriInsert;
        String strM22560c = this.f129245f;
        if (strM22560c == null) {
            strM22560c = C6239c.m22560c(this.f129240a, this.f129241b);
        }
        String strM22557a = strM22560c != null ? C6238b.m22557a(strM22560c) : null;
        if (strM22557a == null) {
            return m136940f();
        }
        String strM22564g = this.f129245f;
        if (strM22564g == null) {
            strM22564g = C6239c.m22564g(strM22557a);
        }
        String str = this.f129245f;
        ContentValues contentValuesM136936c = m136936c(strM22564g, str != null ? MimeTypes.m22555c(str) : C6239c.m22561d(this.f129240a, this.f129241b));
        ContentResolver contentResolver = this.f129240a.getContentResolver();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            String str2 = this.f129242c;
            if (str2 == null) {
                str2 = "external";
            }
            uriInsert = contentResolver.insert(MediaStore.Images.Media.getContentUri(str2), contentValuesM136936c);
        } else {
            uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValuesM136936c);
        }
        if (uriInsert == null) {
            return null;
        }
        try {
            C33929w0.m137050c(this.f129240a, this.f129241b, uriInsert);
            if (i11 < 29) {
                return uriInsert;
            }
            new ContentValues().put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValuesM136936c, null, null);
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
    public final Uri m136940f() throws IOException {
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f129240a.getContentResolver().openFileDescriptor(this.f129241b, "r");
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    return null;
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            try {
                Bitmap bitmapDecodeFileDescriptor = NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                Uri uriExecute = Build.VERSION.SDK_INT >= 29 ? new C33902j(this.f129240a, bitmapDecodeFileDescriptor).m136985k(this.f129242c).m136983i(this.f129243d).m136982h(this.f129244e).execute() : new C33902j(this.f129240a, bitmapDecodeFileDescriptor).m136983i(this.f129243d).m136982h(this.f129244e).execute();
                parcelFileDescriptorOpenFileDescriptor.close();
                return uriExecute;
            } finally {
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: g */
    public C33882a0 m136941g(String str) {
        this.f129245f = str;
        return this;
    }

    /* renamed from: h */
    public C33882a0 m136942h(String str) {
        this.f129244e = str;
        return this;
    }

    /* renamed from: i */
    public C33882a0 m136943i(String str) {
        this.f129243d = str;
        return this;
    }

    @RequiresApi(api = 29)
    /* renamed from: j */
    public C33882a0 m136944j(String str) {
        this.f129242c = str;
        return this;
    }

    public C33882a0(@NonNull Context context, @NonNull Uri uri) {
        this.f129240a = context;
        this.f129241b = uri;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m136935a(C33882a0 c33882a0) {
        c33882a0.getClass();
        return c33882a0.new a();
    }
}
