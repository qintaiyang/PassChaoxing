package p416z8;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import p185d7.C5720r;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p342s4.C7183e;
import p382w4.C7687j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z8.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7924d {

    /* renamed from: a */
    public Uri f24808a;

    /* renamed from: b */
    public File f24809b;

    /* renamed from: c */
    @SuppressLint({"SimpleDateFormat"})
    public final SimpleDateFormat f24810c = new SimpleDateFormat("yyyyMMddHHmmssSSS");

    /* renamed from: a */
    public static /* synthetic */ Uri m26261a(C7924d c7924d, Context context) {
        File file = c7924d.f24809b;
        return C7687j.m25167v(context, file, file.getName());
    }

    /* renamed from: b */
    public LiveData<Uri> m26262b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 29) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.postValue(this.f24808a);
            return mutableLiveData;
        }
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: z8.c
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C7924d.m26261a(this.f24806a, applicationContext);
            }
        }).execute(), new C5720r());
    }

    /* renamed from: c */
    public void m26263c(Fragment fragment, int i9) {
        Uri uriForFile;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", this.f24810c.format(new Date()) + ".jpg");
            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + File.separator + C7687j.m25163r(applicationContext));
            contentValues.put("mime_type", C7183e.f22580h);
            uriForFile = applicationContext.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            this.f24808a = uriForFile;
        } else {
            String str = this.f24810c.format(new Date()) + ".jpg";
            File file = new File(applicationContext.getCacheDir(), "camera");
            if (!file.exists()) {
                file.mkdirs();
            }
            this.f24809b = new File(file, str);
            uriForFile = FileProvider.getUriForFile(applicationContext, applicationContext.getPackageName() + ".AiStarFileProvider", this.f24809b);
        }
        if (uriForFile != null) {
            intent.putExtra("orientation", 0);
            intent.putExtra("output", uriForFile);
            intent.addFlags(2);
            fragment.startActivityForResult(intent, i9);
        }
    }
}
