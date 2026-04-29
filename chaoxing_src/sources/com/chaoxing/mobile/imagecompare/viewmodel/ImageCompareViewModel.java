package com.chaoxing.mobile.imagecompare.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.chaoxing.mobile.imagecompare.model.ImageItem;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImageCompareViewModel extends AndroidViewModel {

    /* renamed from: a */
    public ArrayList<ImageItem> f57560a;

    /* renamed from: b */
    public ImageItem f57561b;

    /* renamed from: c */
    public ImageItem f57562c;

    /* renamed from: a */
    public ArrayList<ImageItem> m62274a() {
        return this.f57560a;
    }

    /* renamed from: b */
    public ImageItem m62275b() {
        return this.f57561b;
    }

    /* renamed from: c */
    public ImageItem m62276c() {
        return this.f57562c;
    }

    /* renamed from: d */
    public int m62277d() {
        int i11 = this.f57561b != null ? 1 : 0;
        return this.f57562c != null ? i11 + 1 : i11;
    }

    /* renamed from: e */
    public void m62278e(ImageItem selectImage1) {
        this.f57561b = selectImage1;
    }

    /* renamed from: f */
    public void m62279f(ImageItem selectImage2) {
        this.f57562c = selectImage2;
    }

    public ImageCompareViewModel(@NonNull Application application) {
        super(application);
        this.f57560a = new ArrayList<>();
    }
}
