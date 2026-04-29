package com.chaoxing.imageeditlibrary.watermark;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.chaoxing.imageeditlibrary.watermark.bean.WaterMarkUploadResult;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkData;
import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFontData;
import com.chaoxing.library.data.DataModel;
import de.C32518b;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.imageeditlibrary.watermark.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC7576a {
    /* renamed from: a */
    void mo28408a(Activity activity, int i11);

    /* renamed from: b */
    LiveData<WaterMarkUploadResult> mo28409b(LifecycleOwner lifecycleOwner, File file);

    /* renamed from: c */
    LiveData<C32518b<DataModel<WatermarkFontData>>> mo28410c();

    /* renamed from: d */
    LiveData<DataModel> mo28411d(LifecycleOwner lifecycleOwner, WatermarkData watermarkData);

    /* renamed from: e */
    Uri mo28412e(Intent intent);
}
