package com.chaoxing.android.cxcamera;

import android.hardware.Camera;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ba.C2934b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6213k implements InterfaceC6216n<byte[]> {

    /* renamed from: c */
    public static final String f19139c = "DataImageCapture";

    /* renamed from: a */
    public final C6212j f19140a;

    /* renamed from: b */
    public final boolean f19141b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.k$a */
    public class a implements Camera.PictureCallback {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f19142a;

        public a(MutableLiveData mutableLiveData) {
            this.f19142a = mutableLiveData;
        }

        @Override // android.hardware.Camera.PictureCallback
        public void onPictureTaken(byte[] bArr, Camera camera) {
            C6213k.this.m22508c();
            C2934b.m4126j().m4162i(C6213k.f19139c).m4159f("takePicture success");
            this.f19142a.postValue(C6211i.m22409c(CaptureType.PICTURE, bArr));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.k$b */
    public static class b {

        /* renamed from: a */
        public C6212j f19144a;

        /* renamed from: b */
        public boolean f19145b = true;

        /* renamed from: c */
        public C6213k m22511c() {
            return new C6213k(this, null);
        }

        /* renamed from: d */
        public b m22512d(boolean z11) {
            this.f19145b = z11;
            return this;
        }

        public b(@NonNull C6212j c6212j) {
            this.f19144a = c6212j;
        }
    }

    public /* synthetic */ C6213k(b bVar, a aVar) {
        this(bVar);
    }

    public C6213k(b bVar) {
        this.f19140a = bVar.f19144a;
        this.f19141b = bVar.f19145b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m22508c() {
        this.f19140a.m22429E0();
        if (this.f19141b && this.f19140a.m22438J() && !this.f19140a.m22448O()) {
            this.f19140a.m22441K0();
        }
    }

    @Override // com.chaoxing.android.cxcamera.InterfaceC6216n
    /* renamed from: a */
    public LiveData<C6211i<byte[]>> mo22383a() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (!this.f19140a.m22438J() || this.f19140a.m22446N() || (this.f19140a.m22448O() && !this.f19140a.m22450P())) {
            mutableLiveData.postValue(C6211i.m22408a(CaptureType.PICTURE, new IllegalStateException("拍摄失败")));
            return mutableLiveData;
        }
        try {
            this.f19140a.m22427D0();
            if (!this.f19140a.m22436I()) {
                this.f19140a.m22441K0();
            }
            this.f19140a.m22476k0(false);
            this.f19140a.m22451P0(null, null, new a(mutableLiveData));
            return mutableLiveData;
        } catch (Exception e11) {
            e11.printStackTrace();
            C2934b.m4126j().m4162i(f19139c).m4157d("takePicture error", e11);
            m22508c();
            mutableLiveData.postValue(C6211i.m22408a(CaptureType.PICTURE, e11));
            return mutableLiveData;
        }
    }
}
