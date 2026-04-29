package com.chaoxing.mobile.office;

import android.annotation.SuppressLint;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.facedetection.InterfaceC6871b;
import com.chaoxing.facedetection.UploadResult;
import com.chaoxing.facedetection.bean.CollectFile;
import com.chaoxing.facedetection.bean.FaceInfo;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.exam.persistence.C12205a;
import com.chaoxing.mobile.office.apiresponse.CommonResponse;
import com.chaoxing.mobile.office.bean.ASQueryParams;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.office.utils.C20086d1;
import com.chaoxing.mobile.office.utils.C20143w1;
import com.chaoxing.mobile.util.C22762d;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import java.util.Objects;
import okio.BufferedSource;
import okio.C38239s0;
import p584ft.C33154n;
import pk.C39002a2;
import sk.C40070i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FaceMatchImageUploader implements InterfaceC6871b, LifecycleOwner {

    /* renamed from: h */
    public static final String f72778h = "FaceMatchImageUploader";

    /* renamed from: b */
    public final int f72780b;

    /* renamed from: c */
    public final FaceInfo f72781c;

    /* renamed from: d */
    public final LifecycleRegistry f72782d;

    /* renamed from: e */
    public final String f72783e;

    /* renamed from: g */
    public final Handler f72785g = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public final LifecycleOwner f72779a = this;

    /* renamed from: f */
    public int f72784f = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m77993g() {
        this.f72784f = 0;
        this.f72785g.removeCallbacksAndMessages(null);
    }

    /* renamed from: k */
    private LiveData<UploadResult> m77994k(LifecycleOwner lifecycleOwner, final UploadResult uploadResult) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        C12205a.m47133d().m47138g(uploadResult.getObjectIdStr()).observe(lifecycleOwner, new Observer() { // from class: com.chaoxing.mobile.office.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FaceMatchImageUploader.m77990d(uploadResult, mutableLiveData, (C32518b) obj);
            }
        });
        return mutableLiveData;
    }

    @Override // com.chaoxing.facedetection.InterfaceC6871b
    /* renamed from: a */
    public LiveData<UploadResult> mo25186a(CollectFile collectFile) {
        if (C20086d1.m79258a(this.f72779a) || this.f72779a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            UploadResult uploadResult = new UploadResult();
            uploadResult.setStatus(0);
            mutableLiveData.postValue(uploadResult);
            return mutableLiveData;
        }
        if (this.f72780b != 2) {
            return m77998l(collectFile);
        }
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        UploadResult uploadResult2 = new UploadResult();
        uploadResult2.setStatus(1);
        mutableLiveData2.postValue(uploadResult2);
        return mutableLiveData2;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f72782d;
    }

    /* renamed from: h */
    public final MediatorLiveData<UploadResult> m77995h(final File file) {
        final UploadResult uploadResult = new UploadResult();
        final MediatorLiveData<UploadResult> mediatorLiveData = new MediatorLiveData<>();
        try {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157785t(file));
            try {
                final String strM91317b = C22762d.m91317b(bufferedSourceM157770e.mo157136B());
                final LiveData liveDataM162849a = C40070i.m162848d().m162849a(m77996i(strM91317b), this.f72783e, strM91317b);
                mediatorLiveData.addSource(liveDataM162849a, new Observer() { // from class: com.chaoxing.mobile.office.d0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FaceMatchImageUploader.m77989c(this.f73555a, mediatorLiveData, liveDataM162849a, uploadResult, strM91317b, file, (C32518b) obj);
                    }
                });
                bufferedSourceM157770e.close();
                return mediatorLiveData;
            } finally {
            }
        } catch (Throwable th2) {
            uploadResult.setStatus(0);
            uploadResult.setRawData("");
            mediatorLiveData.postValue(uploadResult);
            C6335d.m22919d().mo22908e(f72778h, (String) null, th2);
            return mediatorLiveData;
        }
    }

    /* renamed from: i */
    public final ASQueryParams m77996i(String image) {
        ASQueryParams aSQueryParams = new ASQueryParams();
        aSQueryParams.setDateTime(C20143w1.m79499p(System.currentTimeMillis()));
        aSQueryParams.setDeptId(C39002a2.m159036a());
        aSQueryParams.setUid(AccountManager.m97946E().m97969F().getPuid());
        aSQueryParams.setEnc(C33154n.m134641f("[datetime=" + aSQueryParams.getDateTime() + "][deptId=" + aSQueryParams.getDeptId() + "][image=" + image + "][remoteImage=" + this.f72783e + "][sign=officeApp][uid=" + aSQueryParams.getUid() + "]" + C20077a2.m79228a()));
        return aSQueryParams;
    }

    /* renamed from: j */
    public final void m77997j(UploadResult uploadResult, final File file, MediatorLiveData<UploadResult> uploadResultLiveData) {
        int i11 = this.f72784f + 1;
        this.f72784f = i11;
        if (i11 < 3) {
            this.f72785g.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.office.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f73577a.m77995h(file);
                }
            }, 1000L);
        } else {
            uploadResultLiveData.postValue(uploadResult);
        }
    }

    @SuppressLint({"RestrictedApi"})
    public FaceMatchImageUploader(int funcType, String remoteImage, FaceInfo faceInfo) {
        this.f72780b = funcType;
        this.f72783e = remoteImage;
        this.f72781c = faceInfo;
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f72782d = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        lifecycleRegistry.addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.office.FaceMatchImageUploader.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    source.getLifecycle().removeObserver(this);
                    FaceMatchImageUploader.this.m77993g();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static /* synthetic */ void m77989c(FaceMatchImageUploader faceMatchImageUploader, MediatorLiveData mediatorLiveData, LiveData liveData, UploadResult uploadResult, String str, File file, C32518b c32518b) {
        faceMatchImageUploader.getClass();
        if (!C20086d1.m79259b(c32518b) || !c32518b.m132375f()) {
            mediatorLiveData.removeSource(liveData);
            if (C20086d1.m79259b(c32518b) && C20086d1.m79259b(c32518b.f125855c) && C20086d1.m79259b(((CommonResponse) c32518b.f125855c).getData())) {
                int errorCode = ((CommonResponse) c32518b.f125855c).getData().getErrorCode();
                if (errorCode == 0) {
                    if (((CommonResponse) c32518b.f125855c).getData().getResult() == 1) {
                        uploadResult.setStatus(1);
                        uploadResult.setRawData(str);
                    } else {
                        uploadResult.setStatus(0);
                        uploadResult.setRawData(((CommonResponse) c32518b.f125855c).getMsg());
                    }
                    mediatorLiveData.postValue(uploadResult);
                    return;
                }
                if (errorCode <= 111) {
                    uploadResult.setStatus(0);
                    uploadResult.setRawData(((CommonResponse) c32518b.f125855c).getMsg());
                    faceMatchImageUploader.m77997j(uploadResult, file, mediatorLiveData);
                    return;
                } else {
                    if (errorCode >= 222000) {
                        uploadResult.setStatus(0);
                        uploadResult.setRawData(((CommonResponse) c32518b.f125855c).getMsg());
                        mediatorLiveData.postValue(uploadResult);
                        return;
                    }
                    return;
                }
            }
            uploadResult.setStatus(0);
            faceMatchImageUploader.m77997j(uploadResult, file, mediatorLiveData);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static /* synthetic */ void m77990d(UploadResult uploadResult, MutableLiveData mutableLiveData, C32518b c32518b) {
        if (C20086d1.m79259b(c32518b) && c32518b.m132375f()) {
            return;
        }
        FaceInfo faceInfo = uploadResult.getFaceInfo();
        int i11 = 0;
        if (C20086d1.m79259b(c32518b) && c32518b.m132376g() && C20086d1.m79259b(c32518b.f125855c) && ((Result) c32518b.f125855c).getStatus() == 1) {
            i11 = 1;
        }
        if (i11 == 1) {
            faceInfo.setCollectedObjectStr(uploadResult.getObjectIdStr());
        } else {
            uploadResult.setRawData("上传人脸数据失败");
        }
        faceInfo.setUpdateFaceStatus(i11);
        mutableLiveData.postValue(uploadResult);
    }

    /* renamed from: e */
    public static /* synthetic */ void m77991e(FaceMatchImageUploader faceMatchImageUploader, final MediatorLiveData mediatorLiveData, CollectFile collectFile, Object obj) {
        faceMatchImageUploader.getClass();
        UploadResult uploadResult = new UploadResult();
        if (obj instanceof Result) {
            Result result = (Result) obj;
            if (result.getStatus() == 1) {
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (C20086d1.m79259b(cloudDiskFile1)) {
                    uploadResult.setStatus(1);
                    uploadResult.setObjectIdStr(cloudDiskFile1.getObjectId());
                }
            }
        }
        if (uploadResult.getStatus() == 0) {
            uploadResult.setStatus(0);
            uploadResult.setRawData("人脸采集成功,上传云盘失败");
            mediatorLiveData.postValue(uploadResult);
            return;
        }
        uploadResult.setFaceInfo(faceMatchImageUploader.f72781c);
        if (faceMatchImageUploader.f72781c.getOpenUpload() == 1 && collectFile.getCollectState() == 1) {
            LiveData<UploadResult> liveDataM77994k = faceMatchImageUploader.m77994k(faceMatchImageUploader.f72779a, uploadResult);
            Objects.requireNonNull(mediatorLiveData);
            mediatorLiveData.addSource(liveDataM77994k, new Observer() { // from class: com.chaoxing.mobile.office.c0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    mediatorLiveData.postValue((UploadResult) obj2);
                }
            });
        } else {
            mediatorLiveData.postValue(uploadResult);
            faceMatchImageUploader.f72782d.markState(Lifecycle.State.DESTROYED);
        }
    }

    /* renamed from: l */
    public final LiveData<UploadResult> m77998l(final CollectFile collectFile) {
        File file;
        if (C20086d1.m79259b(collectFile) && C33960f.m137137m(collectFile.getPath())) {
            file = new File(collectFile.getPath());
        } else {
            file = null;
        }
        if (!C20086d1.m79258a(file) && file.exists() && file.isFile()) {
            if (this.f72780b == 1 && C20086d1.m79259b(this.f72781c) && this.f72781c.getOpenUpload() == 1) {
                final MediatorLiveData mediatorLiveData = new MediatorLiveData();
                C10808c.m41099q().m41102C(this.f72779a, Uri.fromFile(file), new Observer() { // from class: com.chaoxing.mobile.office.g0
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        FaceMatchImageUploader.m77991e(this.f73583a, mediatorLiveData, collectFile, obj);
                    }
                });
                return mediatorLiveData;
            }
            return m77995h(file);
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        UploadResult uploadResult = new UploadResult();
        uploadResult.setStatus(0);
        mutableLiveData.postValue(uploadResult);
        return mutableLiveData;
    }
}
