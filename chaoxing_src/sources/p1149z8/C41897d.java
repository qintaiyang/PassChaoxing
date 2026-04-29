package p1149z8;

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
import com.chaoxing.mobile.C19747o;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import p1038w4.C41127j;
import p507d7.C32431r;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z8.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41897d {

    /* renamed from: a */
    public Uri f152100a;

    /* renamed from: b */
    public File f152101b;

    /* renamed from: c */
    @SuppressLint({"SimpleDateFormat"})
    public final SimpleDateFormat f152102c = new SimpleDateFormat("yyyyMMddHHmmssSSS");

    /* renamed from: a */
    public static /* synthetic */ Uri m169424a(C41897d c41897d, Context context) {
        File file = c41897d.f152101b;
        return C41127j.m166310v(context, file, file.getName());
    }

    /* renamed from: b */
    public LiveData<Uri> m169425b(Context context) {
        final Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 29) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.postValue(this.f152100a);
            return mutableLiveData;
        }
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: z8.c
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C41897d.m169424a(this.f152098a, applicationContext);
            }
        }).execute(), new C32431r());
    }

    /* renamed from: c */
    public void m169426c(Fragment fragment, int i11) {
        Uri uriForFile;
        Context applicationContext = fragment.requireContext().getApplicationContext();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", this.f152102c.format(new Date()) + C19747o.f72588d);
            contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + File.separator + C41127j.m166306r(applicationContext));
            contentValues.put("mime_type", "image/jpeg");
            uriForFile = applicationContext.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            this.f152100a = uriForFile;
        } else {
            String str = this.f152102c.format(new Date()) + C19747o.f72588d;
            File file = new File(applicationContext.getCacheDir(), "camera");
            if (!file.exists()) {
                file.mkdirs();
            }
            this.f152101b = new File(file, str);
            uriForFile = FileProvider.getUriForFile(applicationContext, applicationContext.getPackageName() + ".AiStarFileProvider", this.f152101b);
        }
        if (uriForFile != null) {
            intent.putExtra("orientation", 0);
            intent.putExtra("output", uriForFile);
            intent.addFlags(2);
            fragment.startActivityForResult(intent, i11);
        }
    }
}
