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
import p650i9.C33890d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i9.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33890d implements InterfaceC33893e0<Uri> {

    /* renamed from: a */
    public final Context f129263a;

    /* renamed from: b */
    public final Uri f129264b;

    /* renamed from: c */
    public String f129265c;

    /* renamed from: d */
    public String f129266d;

    /* renamed from: e */
    public String f129267e;

    /* renamed from: f */
    public String f129268f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: i9.d$a */
    public class a extends LiveData<Uri> {

        /* renamed from: a */
        public final AtomicBoolean f129269a = new AtomicBoolean(false);

        public a() {
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f129269a.compareAndSet(false, true)) {
                new Thread(new Runnable() { // from class: i9.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        C33890d.a aVar = this.f129252a;
                        aVar.postValue(C33890d.this.execute());
                    }
                }).start();
            }
        }
    }

    /* renamed from: b */
    public InterfaceC33893e0<LiveData<Uri>> m136952b() {
        return new InterfaceC33893e0() { // from class: i9.b
            @Override // p650i9.InterfaceC33893e0
            public final Object execute() {
                return C33890d.m136951a(this.f129249a);
            }
        };
    }

    /* renamed from: c */
    public final ContentValues m136953c(String str, String str2) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m136954d(str, str2);
        }
        ContentValues contentValues = new ContentValues();
        String str3 = this.f129266d;
        File file = str3 != null ? this.f129267e != null ? new File(Environment.getExternalStoragePublicDirectory(this.f129266d), this.f129267e) : Environment.getExternalStoragePublicDirectory(str3) : this.f129267e != null ? new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC), this.f129267e) : Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC);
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
    public final ContentValues m136954d(String str, String str2) {
        String str3;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        if (this.f129266d == null) {
            String str4 = Build.VERSION.SDK_INT >= 31 ? Environment.DIRECTORY_RECORDINGS : Environment.DIRECTORY_MUSIC;
            if (this.f129267e != null) {
                str4 = str4 + File.separator + this.f129267e;
            }
            contentValues.put("relative_path", str4);
            return contentValues;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f129266d);
        if (this.f129267e != null) {
            str3 = File.separator + this.f129267e;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        contentValues.put("relative_path", sb2.toString());
        return contentValues;
    }

    @Override // p650i9.InterfaceC33893e0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Uri execute() {
        Uri uriInsert;
        String strM22560c = this.f129268f;
        if (strM22560c == null) {
            strM22560c = C6239c.m22560c(this.f129263a, this.f129264b);
        }
        String strM22557a = strM22560c != null ? C6238b.m22557a(strM22560c) : null;
        if (strM22557a == null) {
            return null;
        }
        String strM22562e = this.f129268f;
        if (strM22562e == null) {
            strM22562e = C6239c.m22562e(strM22557a);
        }
        String str = this.f129268f;
        ContentValues contentValuesM136953c = m136953c(strM22562e, str != null ? MimeTypes.m22555c(str) : C6239c.m22561d(this.f129263a, this.f129264b));
        ContentResolver contentResolver = this.f129263a.getContentResolver();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 29) {
            String str2 = this.f129265c;
            if (str2 == null) {
                str2 = "external";
            }
            uriInsert = contentResolver.insert(MediaStore.Audio.Media.getContentUri(str2), contentValuesM136953c);
        } else {
            uriInsert = contentResolver.insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValuesM136953c);
        }
        if (uriInsert == null) {
            return null;
        }
        try {
            C33929w0.m137050c(this.f129263a, this.f129264b, uriInsert);
            if (i11 < 29) {
                return uriInsert;
            }
            new ContentValues().put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValuesM136953c, null, null);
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
    public C33890d m136956f(String str) {
        this.f129268f = str;
        return this;
    }

    /* renamed from: g */
    public C33890d m136957g(String str) {
        this.f129267e = str;
        return this;
    }

    /* renamed from: h */
    public C33890d m136958h(String str) {
        this.f129266d = str;
        return this;
    }

    @RequiresApi(api = 29)
    /* renamed from: i */
    public C33890d m136959i(String str) {
        this.f129265c = str;
        return this;
    }

    public C33890d(@NonNull Context context, @NonNull Uri uri) {
        this.f129263a = context;
        this.f129264b = uri;
    }

    /* renamed from: a */
    public static /* synthetic */ LiveData m136951a(C33890d c33890d) {
        c33890d.getClass();
        return c33890d.new a();
    }
}
