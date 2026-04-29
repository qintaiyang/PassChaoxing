package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bw.C3029b;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.theartofdev.edmodo.cropper.CropImageOptions;
import com.theartofdev.edmodo.cropper.CropImageView;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import p1063wv.C41240a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.ui.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15916q {

    /* renamed from: a */
    public static final int f56480a = 180;

    /* renamed from: b */
    public static final int f56481b = 1080;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.q$a */
    public class a implements InterfaceC40499d<Integer> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f56482a;

        public a(final MutableLiveData val$cutLiveData) {
            this.f56482a = val$cutLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Integer integer) {
            this.f56482a.postValue(integer);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            throwable.printStackTrace();
            this.f56482a.postValue(-1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0042 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Integer m61435a(Context context, Uri uri) throws Throwable {
        int i11;
        int i12;
        int i13;
        int i14;
        InputStream inputStreamOpenInputStream;
        int i15 = 0;
        try {
            inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
        } catch (IOException e11) {
            e = e11;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            NBSBitmapFactoryInstrumentation.decodeStream(inputStreamOpenInputStream, null, options);
            i12 = options.outWidth;
            try {
                i13 = options.outHeight;
                if (inputStreamOpenInputStream != null) {
                    try {
                        inputStreamOpenInputStream.close();
                    } catch (IOException e12) {
                        e = e12;
                        i11 = i13;
                        i15 = i12;
                        e.printStackTrace();
                        i12 = i15;
                        i13 = i11;
                        i14 = 1080;
                        if (i12 < 1080) {
                        }
                        return Integer.valueOf(i14);
                    }
                }
                i14 = 1080;
                if (i12 < 1080 || i13 < 1080) {
                    if (i12 <= i13) {
                        i13 = i12;
                    }
                    i14 = 180;
                    if (i13 >= 180) {
                        i14 = i13;
                    }
                }
                return Integer.valueOf(i14);
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    }
                    throw th;
                } catch (IOException e13) {
                    e = e13;
                    i15 = i12;
                    i11 = 0;
                    e.printStackTrace();
                    i12 = i15;
                    i13 = i11;
                    i14 = 1080;
                    if (i12 < 1080) {
                        if (i12 <= i13) {
                        }
                        i14 = 180;
                        if (i13 >= 180) {
                        }
                    }
                    return Integer.valueOf(i14);
                }
            }
        } catch (Throwable th4) {
            th = th4;
            i12 = 0;
        }
    }

    /* renamed from: b */
    public static void m61436b(Activity mActivity, String imageUri, int aspectX, int aspectY, int requestCode) {
        m61437c(mActivity, imageUri, aspectX, aspectY, 0, requestCode);
    }

    /* renamed from: d */
    public static void m61438d(Activity mActivity, String imageUri, int aspectX, int aspectY, int outputX, int outputY, int requestCode) {
        m61439e(mActivity, imageUri, aspectX, aspectY, outputX, outputY, 0, requestCode);
    }

    /* renamed from: f */
    public static void m61440f(Fragment fragment, String imageUri, int aspectX, int aspectY, int requestCode) {
        m61441g(fragment, imageUri, aspectX, aspectY, 0, requestCode);
    }

    /* renamed from: j */
    public static Intent m61444j(Activity mActivity, String imageUri, int aspectX, int aspectY, int fitScreenWidth, Uri destinationUri) {
        return m61443i(mActivity, imageUri, aspectX, aspectY, -1, -1, fitScreenWidth, destinationUri);
    }

    /* renamed from: i */
    public static Intent m61443i(Activity mActivity, String imageUri, int aspectX, int aspectY, int outX, int outY, int fitScreenWidth, Uri destinationUri) {
        CropImageOptions cropImageOptions = new CropImageOptions();
        cropImageOptions.outputUri = destinationUri;
        cropImageOptions.allowFlipping = false;
        cropImageOptions.aspectRatioX = aspectX;
        if (outX > 0) {
            cropImageOptions.outputRequestWidth = outX;
        }
        if (outY > 0) {
            cropImageOptions.outputRequestHeight = outY;
        }
        cropImageOptions.aspectRatioY = aspectY;
        cropImageOptions.fixAspectRatio = aspectX > 0 && aspectY > 0;
        cropImageOptions.allowRotation = false;
        cropImageOptions.activityTitle = "裁剪";
        cropImageOptions.guidelines = CropImageView.Guidelines.OFF;
        cropImageOptions.cropShape = CropImageView.CropShape.RECTANGLE;
        cropImageOptions.validate();
        Intent intent = new Intent(mActivity, (Class<?>) CxCropImageActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("CROP_IMAGE_EXTRA_SOURCE", Uri.parse(imageUri));
        bundle.putParcelable("CROP_IMAGE_EXTRA_OPTIONS", cropImageOptions);
        intent.putExtra("CROP_IMAGE_EXTRA_BUNDLE", bundle);
        intent.putExtra(C41240a.f149745h, fitScreenWidth);
        return intent;
    }

    /* renamed from: l */
    public static LiveData<Integer> m61446l(Context context, final Uri uri) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        final Context applicationContext = context.getApplicationContext();
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.group.ui.p
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C15916q.m61435a(applicationContext, uri);
            }
        }).mo31205b(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: c */
    public static void m61437c(Activity mActivity, String imageUri, int aspectX, int aspectY, int fitScreenWidth, int requestCode) {
        String strM61442h = m61442h();
        if (strM61442h == null) {
            C6518a.m23606k(mActivity, mActivity.getString(C8207R.string.no_sdcard)).m23623s();
            return;
        }
        mActivity.startActivityForResult(m61444j(mActivity, imageUri, aspectX, aspectY, fitScreenWidth, Uri.fromFile(new File(strM61442h, System.currentTimeMillis() + C19747o.f72588d))), requestCode);
    }

    /* renamed from: e */
    public static void m61439e(Activity mActivity, String imageUri, int aspectX, int aspectY, int outputX, int outputY, int fitScreenWidth, int requestCode) {
        String strM61442h = m61442h();
        if (strM61442h == null) {
            C6518a.m23606k(mActivity, mActivity.getString(C8207R.string.no_sdcard)).m23623s();
            return;
        }
        mActivity.startActivityForResult(m61443i(mActivity, imageUri, aspectX, aspectY, outputX, outputY, fitScreenWidth, Uri.fromFile(new File(strM61442h, System.currentTimeMillis() + C19747o.f72588d))), requestCode);
    }

    /* renamed from: g */
    public static void m61441g(Fragment fragment, String imageUri, int aspectX, int aspectY, int fitScreenWidth, int requestCode) {
        String strM61442h = m61442h();
        if (strM61442h == null) {
            C6518a.m23606k(fragment.getContext(), fragment.getResources().getString(C8207R.string.no_sdcard)).m23623s();
            return;
        }
        fragment.startActivityForResult(m61445k(fragment, imageUri, aspectX, aspectY, fitScreenWidth, Uri.fromFile(new File(strM61442h, System.currentTimeMillis() + C19747o.f72588d))), requestCode);
    }

    /* renamed from: h */
    public static String m61442h() {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        return fileM4686e.toString();
    }

    /* renamed from: k */
    public static Intent m61445k(Fragment fragment, String imageUri, int aspectX, int aspectY, int fitScreenWidth, Uri destinationUri) {
        return m61443i(fragment.getActivity(), imageUri, aspectX, aspectY, -1, -1, fitScreenWidth, destinationUri);
    }
}
