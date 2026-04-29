package com.chaoxing.mobile.study.home.mainpage2.videodetail.viewmodel;

import android.app.Application;
import android.content.ContentValues;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import bw.C3029b;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.PraiseData;
import com.chaoxing.mobile.study.home.mainpage2.video.bean.VideoItem;
import com.chaoxing.mobile.study.home.mainpage2.video.repository.C22514a;
import com.chaoxing.mobile.study.home.mainpage2.videodetail.viewmodel.ZhiVideoDetailViewModel;
import com.chaoxing.study.account.AccountManager;
import de.C32518b;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import p1119yd.C41628a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ZhiVideoDetailViewModel extends AndroidViewModel {
    /* renamed from: f */
    public LiveData<Boolean> m90149f(final Bitmap bitmap) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new Runnable() { // from class: wn.a
            @Override // java.lang.Runnable
            public final void run() {
                ZhiVideoDetailViewModel.m90145b(this.f149650a, bitmap, mutableLiveData);
            }
        }).start();
        return mutableLiveData;
    }

    public ZhiVideoDetailViewModel(@NonNull Application application) {
        super(application);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static /* synthetic */ DataModel m90144a(C32518b c32518b) {
        if (c32518b.m132373d()) {
            DataModel dataModel = new DataModel();
            dataModel.setErrorMsg(C41628a.m168537a(c32518b.f125856d));
            return dataModel;
        }
        return (DataModel) c32518b.f125855c;
    }

    /* renamed from: b */
    public static /* synthetic */ void m90145b(ZhiVideoDetailViewModel zhiVideoDetailViewModel, Bitmap bitmap, MutableLiveData mutableLiveData) {
        zhiVideoDetailViewModel.getClass();
        try {
            File fileM4686e = C3029b.m4691j().m4686e("images");
            if (!fileM4686e.exists()) {
                fileM4686e.mkdirs();
            }
            File file = new File(fileM4686e, System.currentTimeMillis() + C19747o.f72588d);
            if (!file.exists()) {
                file.createNewFile();
            }
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            ContentValues contentValues = new ContentValues();
            contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("mime_type", "image/jpeg");
            contentValues.put("_data", file.getAbsolutePath());
            zhiVideoDetailViewModel.getApplication().getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            mutableLiveData.postValue(Boolean.TRUE);
        } catch (Throwable th2) {
            th2.printStackTrace();
            mutableLiveData.postValue(Boolean.FALSE);
        }
    }

    /* renamed from: c */
    public LiveData<C32518b<DataModel<PraiseData>>> m90146c(String uuid) {
        return C22514a.m89906d().m89909c(AccountManager.m97946E().m97969F().getPuid(), uuid);
    }

    /* renamed from: d */
    public LiveData<DataModel<VideoItem>> m90147d(String bbsid, String uuid) {
        return Transformations.map(C22514a.m89906d().m89910e(AccountManager.m97946E().m97969F().getPuid(), bbsid, uuid), new InterfaceC39210l() { // from class: wn.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return ZhiVideoDetailViewModel.m90144a((C32518b) obj);
            }
        });
    }

    /* renamed from: e */
    public LiveData<C32518b<DataModel<PraiseData>>> m90148e(String uuid) {
        return C22514a.m89906d().m89915l(AccountManager.m97946E().m97969F().getPuid(), uuid);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
