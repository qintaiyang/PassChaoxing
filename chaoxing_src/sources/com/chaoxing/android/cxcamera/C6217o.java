package com.chaoxing.android.cxcamera;

import android.content.Context;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Size;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.fanzhou.document.SpeechInfo;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6217o implements InterfaceC6226y<Uri> {

    /* renamed from: a */
    public final Context f19153a;

    /* renamed from: b */
    public final C6212j f19154b;

    /* renamed from: c */
    public final MediaRecorder f19155c;

    /* renamed from: d */
    public final Uri f19156d;

    /* renamed from: e */
    public final AtomicBoolean f19157e;

    /* renamed from: f */
    public final AtomicBoolean f19158f;

    /* renamed from: g */
    public MediaRecorder f19159g;

    /* renamed from: h */
    public final MutableLiveData<C6211i<Uri>> f19160h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.o$a */
    public class a implements MediaRecorder.OnErrorListener {
        public a() {
        }

        @Override // android.media.MediaRecorder.OnErrorListener
        public void onError(MediaRecorder mediaRecorder, int i11, int i12) {
            C6217o.this.m22527e();
            C6217o.this.f19160h.postValue(C6211i.m22408a(CaptureType.VIDEO, new CameraException("拍摄视频错误(" + i11 + ", " + i12 + ")")));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.o$b */
    public static class b {

        /* renamed from: a */
        public Context f19162a;

        /* renamed from: b */
        public C6212j f19163b;

        /* renamed from: c */
        public MediaRecorder f19164c;

        /* renamed from: d */
        public Uri f19165d;

        /* renamed from: e */
        public C6217o m22532e() {
            return new C6217o(this, null);
        }

        /* renamed from: f */
        public b m22533f(@NonNull MediaRecorder mediaRecorder) {
            this.f19164c = mediaRecorder;
            return this;
        }

        public b(@NonNull Context context, @NonNull C6212j c6212j, @NonNull Uri uri) {
            this.f19162a = context.getApplicationContext();
            this.f19163b = c6212j;
            this.f19165d = uri;
        }
    }

    public /* synthetic */ C6217o(b bVar, a aVar) {
        this(bVar);
    }

    public C6217o(b bVar) {
        this.f19157e = new AtomicBoolean(false);
        this.f19158f = new AtomicBoolean(false);
        this.f19160h = new MutableLiveData<>();
        this.f19153a = bVar.f19162a;
        this.f19154b = bVar.f19163b;
        this.f19155c = bVar.f19164c;
        this.f19156d = bVar.f19165d;
    }

    @Override // com.chaoxing.android.cxcamera.InterfaceC6226y
    /* renamed from: a */
    public LiveData<C6211i<Uri>> mo22525a(@NonNull Surface surface) throws IllegalStateException, IOException {
        if (this.f19157e.compareAndSet(false, true)) {
            if (this.f19158f.get() || !this.f19154b.m22438J() || this.f19154b.m22444M()) {
                this.f19160h.postValue(C6211i.m22408a(CaptureType.VIDEO, new IllegalStateException("拍摄视频失败")));
                return this.f19160h;
            }
            try {
                this.f19154b.m22431F0();
                Size sizeChooseVideoSize = this.f19154b.m22501x().chooseVideoSize(this.f19154b.m22503y());
                if (!this.f19154b.m22436I()) {
                    this.f19154b.m22441K0();
                }
                this.f19154b.m22474j0("continuous-video");
                this.f19154b.m22455R0();
                MediaRecorder mediaRecorder = this.f19155c;
                this.f19159g = mediaRecorder;
                if (mediaRecorder == null) {
                    MediaRecorder mediaRecorder2 = new MediaRecorder();
                    this.f19159g = mediaRecorder2;
                    this.f19154b.m22482n0(mediaRecorder2);
                    this.f19159g.setAudioSource(5);
                    this.f19159g.setVideoSource(1);
                    this.f19159g.setOutputFormat(2);
                    this.f19159g.setVideoSize(sizeChooseVideoSize.getWidth(), sizeChooseVideoSize.getHeight());
                    this.f19159g.setAudioEncoder(3);
                    this.f19159g.setVideoEncoder(2);
                    this.f19159g.setVideoEncodingBitRate((int) (sizeChooseVideoSize.getWidth() * 3.0f * sizeChooseVideoSize.getHeight()));
                    this.f19159g.setPreviewDisplay(surface);
                }
                this.f19159g.setOrientationHint(C6202b.m22394b(this.f19154b.m22483o(), this.f19154b.m22430F() ? this.f19154b.m22485p() : C6202b.m22399g(this.f19153a)));
                this.f19159g.setOnErrorListener(new a());
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = this.f19153a.getContentResolver().openFileDescriptor(this.f19156d, SpeechInfo.WORD);
                try {
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        throw new CameraException("拍摄视频失败");
                    }
                    this.f19159g.setOutputFile(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    this.f19159g.prepare();
                    this.f19159g.start();
                    parcelFileDescriptorOpenFileDescriptor.close();
                } finally {
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                m22527e();
                this.f19160h.postValue(C6211i.m22408a(CaptureType.VIDEO, e11));
            }
        }
        return this.f19160h;
    }

    @Override // com.chaoxing.android.cxcamera.InterfaceC6226y
    /* renamed from: b */
    public boolean mo22526b() {
        return this.f19157e.get() || this.f19158f.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0047 A[DONT_GENERATE] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m22527e() {
        String str = "continuous-picture";
        MediaRecorder mediaRecorder = null;
        if (this.f19158f.compareAndSet(false, true)) {
            try {
                MediaRecorder mediaRecorder2 = this.f19159g;
                if (mediaRecorder2 != null) {
                    mediaRecorder = null;
                    try {
                        try {
                            mediaRecorder2.stop();
                            try {
                                this.f19159g.release();
                            } catch (Exception e11) {
                                e = e11;
                                e.printStackTrace();
                                this.f19159g = null;
                            }
                        } catch (Throwable th2) {
                            try {
                                this.f19159g.release();
                            } catch (Exception e12) {
                                e12.printStackTrace();
                            }
                            this.f19159g = mediaRecorder;
                            throw th2;
                        }
                    } catch (Exception e13) {
                        e13.printStackTrace();
                        try {
                            this.f19159g.release();
                        } catch (Exception e14) {
                            e = e14;
                            e.printStackTrace();
                            this.f19159g = null;
                        }
                    }
                    this.f19159g = null;
                }
            } finally {
                if (this.f19154b.m22438J()) {
                    this.f19154b.m22454R();
                    this.f19154b.m22469g0(str);
                    this.f19154b.m22433G0();
                }
            }
        }
    }

    @Override // com.chaoxing.android.cxcamera.InterfaceC6226y
    public void stop() {
        if (this.f19158f.get()) {
            return;
        }
        m22527e();
        this.f19160h.postValue(C6211i.m22409c(CaptureType.VIDEO, this.f19156d));
    }
}
