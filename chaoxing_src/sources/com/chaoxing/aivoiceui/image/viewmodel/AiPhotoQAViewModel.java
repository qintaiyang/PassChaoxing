package com.chaoxing.aivoiceui.image.viewmodel;

import android.app.Application;
import android.content.ClipData;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.data.AiOcrItemResult;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.image.viewmodel.AiPhotoQAViewModel;
import com.chaoxing.mobile.C19747o;
import java.util.ArrayList;
import java.util.List;
import p041b5.C2870a;
import p041b5.C2873d;
import p1147z6.C41879b;
import p1149z8.C41895b;
import p568f7.C32984b;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiPhotoQAViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<List<AiOcrItemResult>> f17690a;

    /* renamed from: d */
    public Rect m20501d(List<AiOcrItemResult> list, Rect rect) {
        Rect rect2 = null;
        if (list != null && !list.isEmpty()) {
            ArrayList<Rect> arrayList = new ArrayList();
            for (AiOcrItemResult aiOcrItemResult : list) {
                aiOcrItemResult.getLocation().sort();
                if (aiOcrItemResult.getLocation().intersect(rect)) {
                    arrayList.add(aiOcrItemResult.getLocation());
                }
            }
            for (Rect rect3 : arrayList) {
                if (rect2 == null) {
                    rect2 = new Rect();
                    rect2.set(rect3);
                }
                int i11 = rect3.left;
                if (i11 < rect2.left) {
                    rect2.left = i11;
                }
                int i12 = rect3.top;
                if (i12 < rect2.top) {
                    rect2.top = i12;
                }
                int i13 = rect3.right;
                if (i13 > rect2.right) {
                    rect2.right = i13;
                }
                int i14 = rect3.bottom;
                if (i14 > rect2.bottom) {
                    rect2.bottom = i14;
                }
            }
            if (rect2 != null) {
                rect2.left -= 10;
                rect2.top -= 10;
                rect2.right += 10;
                rect2.bottom += 10;
            }
        }
        return rect2;
    }

    /* renamed from: a */
    public static /* synthetic */ void m20498a(AiPhotoQAViewModel aiPhotoQAViewModel, LiveData liveData, CozeDataModel cozeDataModel) {
        aiPhotoQAViewModel.f17690a.removeSource(liveData);
        aiPhotoQAViewModel.f17690a.postValue((List) cozeDataModel.getData());
    }

    /* renamed from: f */
    public final List<Uri> m20503f(Intent intent) {
        ArrayList arrayList = new ArrayList();
        if (intent.getData() != null) {
            arrayList.add(intent.getData());
            return arrayList;
        }
        if (intent.getClipData() != null) {
            ClipData clipData = intent.getClipData();
            int itemCount = clipData.getItemCount();
            for (int i11 = 0; i11 < itemCount; i11++) {
                ClipData.Item itemAt = clipData.getItemAt(i11);
                if (itemAt.getUri() != null) {
                    arrayList.add(itemAt.getUri());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public LiveData<List<AiOcrItemResult>> m20504g() {
        return this.f17690a;
    }

    /* renamed from: h */
    public LiveData<List<AiAnalysisFile>> m20505h(Intent intent) {
        if (intent != null) {
            return C2873d.m3210c(getApplication(), m20503f(intent), AiPlatform.coze);
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.postValue(new ArrayList());
        return mutableLiveData;
    }

    public AiPhotoQAViewModel(@NonNull Application application) {
        super(application);
        this.f17690a = new MediatorLiveData<>();
    }

    /* renamed from: e */
    public LiveData<AiAgentImage> m20502e(final Uri uri, final Rect rect, final int i11) {
        final String strM3207d = C2870a.m3207d(getApplication());
        final String str = "crop_" + System.currentTimeMillis() + C19747o.f72588d;
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: f7.d
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C41895b.m169421a(uri, rect, i11, strM3207d, str);
            }
        }).execute(), new C32984b());
    }

    /* renamed from: i */
    public void m20506i(Uri uri) {
        final LiveData<CozeDataModel<List<AiOcrItemResult>>> liveDataMo91635g = C41879b.m169325b().mo91635g(getApplication(), uri);
        if (liveDataMo91635g == null) {
            return;
        }
        this.f17690a.addSource(liveDataMo91635g, new Observer() { // from class: f7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiPhotoQAViewModel.m20498a(this.f127089a, liveDataMo91635g, (CozeDataModel) obj);
            }
        });
    }

    /* renamed from: j */
    public LiveData<AiAgentImage> m20507j(final byte[] bArr) {
        final String strM3207d = C2870a.m3207d(getApplication());
        final String str = System.currentTimeMillis() + C19747o.f72588d;
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: f7.a
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C41895b.m169422b(bArr, strM3207d, str);
            }
        }).execute(), new C32984b());
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
