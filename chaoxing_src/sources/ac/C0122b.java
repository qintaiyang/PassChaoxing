package ac;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.chaoxing.gallery.C7443a;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import p620ha.C33617e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ac.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0122b {

    /* renamed from: a */
    public Uri f368a;

    /* renamed from: b */
    public File f369b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ac.b$a */
    public class a implements InterfaceC40499d<Uri> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f370a;

        public a(MutableLiveData mutableLiveData) {
            this.f370a = mutableLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Uri uri) {
            this.f370a.postValue(uri);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
            this.f370a.postValue(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ac.b$b */
    public class b implements InterfaceC40498c<Uri> {

        /* renamed from: a */
        public final /* synthetic */ Context f372a;

        public b(Context context) {
            this.f372a = context;
        }

        /* renamed from: a */
        public Uri m619a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Uri uriM135922q = C33617e.m135922q(this.f372a, C0122b.this.f369b, C0122b.this.f369b.getName());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uriM135922q;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Uri doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Uri uriM619a = m619a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uriM619a;
        }
    }

    /* renamed from: b */
    public LiveData<Uri> m616b(Context context) {
        Context applicationContext = context.getApplicationContext();
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (Build.VERSION.SDK_INT >= 29) {
            mutableLiveData.postValue(this.f368a);
            return mutableLiveData;
        }
        C40496a.m164886b().mo31222a(new b(applicationContext)).mo31205b(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: c */
    public void m617c(Activity activity, int i11) {
        Uri uriForFile;
        Context applicationContext = activity.getApplicationContext();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(activity.getPackageManager()) != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + C19747o.f72588d);
                contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + File.separator + C33617e.m135918m(applicationContext));
                contentValues.put("mime_type", "image/jpeg");
                uriForFile = applicationContext.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                this.f368a = uriForFile;
            } else {
                String str = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + C19747o.f72588d;
                File file = new File(applicationContext.getCacheDir(), "camera");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.f369b = new File(file, str);
                if (C7443a.m27615a() != null) {
                    uriForFile = C7443a.m27615a().getUriForFile(applicationContext, this.f369b);
                } else {
                    uriForFile = null;
                }
            }
            if (uriForFile != null) {
                intent.putExtra("orientation", 0);
                intent.putExtra("output", uriForFile);
                intent.addFlags(2);
                activity.startActivityForResult(intent, i11);
            }
        }
    }
}
