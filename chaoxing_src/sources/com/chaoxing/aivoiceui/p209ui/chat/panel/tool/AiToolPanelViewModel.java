package com.chaoxing.aivoiceui.p209ui.chat.panel.tool;

import android.app.Application;
import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.file.AiUriFile;
import com.chaoxing.aicore.analysis.AiAnalysisFile;
import com.chaoxing.aicore.analysis.AnalysisFileType;
import com.chaoxing.aicore.config.AiToolItem;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aivoiceui.p209ui.chat.panel.tool.AiToolPanelViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p006a5.C0094d;
import p041b5.C2873d;
import p566f5.C32965a;
import p941s4.C39983e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolPanelViewModel extends AndroidViewModel {
    /* renamed from: b */
    public final List<Uri> m21272b(ClipData clipData) {
        ArrayList arrayList = new ArrayList();
        int itemCount = clipData.getItemCount();
        for (int i11 = 0; i11 < itemCount; i11++) {
            ClipData.Item itemAt = clipData.getItemAt(i11);
            if (itemAt.getUri() != null) {
                arrayList.add(itemAt.getUri());
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public LiveData<List<AiAnalysisFile>> m21276f(Uri uri, AiPlatform aiPlatform) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (uri == null) {
            mutableLiveData.postValue(new ArrayList());
            return mutableLiveData;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(uri);
        return C2873d.m3210c(getApplication(), arrayList, aiPlatform);
    }

    /* renamed from: g */
    public LiveData<List<AiAnalysisFile>> m21277g(Intent intent) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (intent == null) {
            mediatorLiveData.postValue(new ArrayList());
            return mediatorLiveData;
        }
        List<Uri> arrayList = new ArrayList<>();
        if (intent.getClipData() != null) {
            arrayList = m21272b(intent.getClipData());
        } else if (intent.getData() != null) {
            arrayList.add(intent.getData());
        }
        if (arrayList.isEmpty()) {
            mediatorLiveData.postValue(new ArrayList());
            return mediatorLiveData;
        }
        final LiveData<List<AiUriFile>> liveDataMo18751b = AiUriFile.factory().mo18763d().mo18751b(getApplication(), arrayList);
        mediatorLiveData.addSource(liveDataMo18751b, new Observer() { // from class: v7.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiToolPanelViewModel.m21271a(mediatorLiveData, liveDataMo18751b, (List) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: h */
    public LiveData<List<AiAnalysisFile>> m21278h(Intent intent, AiPlatform aiPlatform) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (intent == null) {
            mutableLiveData.postValue(new ArrayList());
            return mutableLiveData;
        }
        List<Uri> arrayList = new ArrayList<>();
        if (intent.getClipData() != null) {
            arrayList = m21272b(intent.getClipData());
        } else if (intent.getData() != null) {
            arrayList.add(intent.getData());
        }
        if (!arrayList.isEmpty()) {
            return C2873d.m3210c(getApplication(), arrayList, aiPlatform);
        }
        mutableLiveData.postValue(new ArrayList());
        return mutableLiveData;
    }

    public AiToolPanelViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public static /* synthetic */ void m21271a(MediatorLiveData mediatorLiveData, LiveData liveData, List list) {
        mediatorLiveData.removeSource(liveData);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new AiAnalysisFile((AiUriFile) it.next(), AnalysisFileType.file));
        }
        mediatorLiveData.postValue(arrayList);
    }

    /* renamed from: c */
    public List<String> m21273c(AiPlatform aiPlatform) {
        C32965a c32965aM19002d = C0094d.m405e().m19002d(aiPlatform);
        if (c32965aM19002d.m134014h() != null) {
            return Arrays.asList(c32965aM19002d.m134014h());
        }
        return new ArrayList();
    }

    /* renamed from: d */
    public String[] m21274d(AiPlatform aiPlatform) {
        C32965a c32965aM19002d = C0094d.m405e().m19002d(aiPlatform);
        if (c32965aM19002d.m134014h() == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (String str : c32965aM19002d.m134014h()) {
            String strM162612e = C39983e.m162612e(str);
            if (!arrayList.contains(strM162612e)) {
                arrayList.add(strM162612e);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: e */
    public List<AiToolItem> m21275e(AiPlatform aiPlatform) {
        C32965a c32965aM19002d = C0094d.m405e().m19002d(aiPlatform);
        if (c32965aM19002d.m134018l() != null) {
            return Arrays.asList(c32965aM19002d.m134018l());
        }
        return new ArrayList();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
