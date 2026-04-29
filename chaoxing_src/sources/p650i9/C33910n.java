package p650i9;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.chaoxing.android.cxfile.C6239c;
import com.chaoxing.android.cxfile.MimeTypes;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 29)
/* renamed from: i9.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33910n implements InterfaceC33893e0<Uri> {

    /* renamed from: a */
    public final Context f129312a;

    /* renamed from: b */
    public final Uri f129313b;

    /* renamed from: c */
    public String f129314c;

    /* renamed from: d */
    public String f129315d;

    /* renamed from: e */
    public String f129316e;

    @Override // p650i9.InterfaceC33893e0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Uri execute() {
        String str;
        String strM22560c = this.f129316e;
        if (strM22560c == null) {
            strM22560c = C6239c.m22560c(this.f129312a, this.f129313b);
        }
        String str2 = this.f129316e;
        String strM22555c = str2 != null ? MimeTypes.m22555c(str2) : C6239c.m22561d(this.f129312a, this.f129313b);
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", strM22560c);
        contentValues.put("mime_type", strM22555c);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Environment.DIRECTORY_DOWNLOADS);
        if (this.f129315d != null) {
            str = File.separator + this.f129315d;
        } else {
            str = "";
        }
        sb2.append(str);
        contentValues.put("relative_path", sb2.toString());
        ContentResolver contentResolver = this.f129312a.getContentResolver();
        String str3 = this.f129314c;
        if (str3 == null) {
            str3 = "external";
        }
        Uri uriInsert = contentResolver.insert(MediaStore.Files.getContentUri(str3), contentValues);
        if (uriInsert == null) {
            return null;
        }
        try {
            C33929w0.m137050c(this.f129312a, this.f129313b, uriInsert);
            new ContentValues().put("is_pending", (Integer) 0);
            contentResolver.update(uriInsert, contentValues, null, null);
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

    /* renamed from: b */
    public C33910n m137012b(String str) {
        this.f129316e = str;
        return this;
    }

    /* renamed from: c */
    public C33910n m137013c(String str) {
        this.f129315d = str;
        return this;
    }

    /* renamed from: d */
    public C33910n m137014d(String str) {
        this.f129314c = str;
        return this;
    }

    public C33910n(@NonNull Context context, @NonNull Uri uri) {
        this.f129312a = context;
        this.f129313b = uri;
    }
}
