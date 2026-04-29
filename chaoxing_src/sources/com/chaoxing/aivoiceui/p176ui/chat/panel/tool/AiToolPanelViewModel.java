package com.chaoxing.aivoiceui.p176ui.chat.panel.tool;

import a5.d;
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
import com.chaoxing.aivoiceui.p176ui.chat.panel.tool.AiToolPanelViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p018b5.C2603d;
import p206f5.C5843a;
import p342s4.C7183e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolPanelViewModel extends AndroidViewModel {
    /* renamed from: b */
    public final List<Uri> m18022b(ClipData clipData) {
        ArrayList arrayList = new ArrayList();
        int itemCount = clipData.getItemCount();
        for (int i9 = 0; i9 < itemCount; i9++) {
            ClipData.Item itemAt = clipData.getItemAt(i9);
            if (itemAt.getUri() != null) {
                arrayList.add(itemAt.getUri());
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public LiveData<List<AiAnalysisFile>> m18026f(Uri uri, AiPlatform aiPlatform) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (uri == null) {
            mutableLiveData.postValue(new ArrayList());
            return mutableLiveData;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(uri);
        return C2603d.m1945c(getApplication(), arrayList, aiPlatform);
    }

    /* renamed from: g */
    public LiveData<List<AiAnalysisFile>> m18027g(Intent intent) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (intent == null) {
            mediatorLiveData.postValue(new ArrayList());
            return mediatorLiveData;
        }
        List<Uri> arrayList = new ArrayList<>();
        if (intent.getClipData() != null) {
            arrayList = m18022b(intent.getClipData());
        } else if (intent.getData() != null) {
            arrayList.add(intent.getData());
        }
        if (arrayList.isEmpty()) {
            mediatorLiveData.postValue(new ArrayList());
            return mediatorLiveData;
        }
        final LiveData<List<AiUriFile>> liveDataMo15481b = AiUriFile.factory().mo15493d().mo15481b(getApplication(), arrayList);
        mediatorLiveData.addSource(liveDataMo15481b, new Observer() { // from class: v7.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiToolPanelViewModel.m18021a(mediatorLiveData, liveDataMo15481b, (List) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: h */
    public LiveData<List<AiAnalysisFile>> m18028h(Intent intent, AiPlatform aiPlatform) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (intent == null) {
            mutableLiveData.postValue(new ArrayList());
            return mutableLiveData;
        }
        List<Uri> arrayList = new ArrayList<>();
        if (intent.getClipData() != null) {
            arrayList = m18022b(intent.getClipData());
        } else if (intent.getData() != null) {
            arrayList.add(intent.getData());
        }
        if (!arrayList.isEmpty()) {
            return C2603d.m1945c(getApplication(), arrayList, aiPlatform);
        }
        mutableLiveData.postValue(new ArrayList());
        return mutableLiveData;
    }

    public AiToolPanelViewModel(@NonNull Application application) {
        super(application);
    }

    /* renamed from: a */
    public static /* synthetic */ void m18021a(MediatorLiveData mediatorLiveData, LiveData liveData, List list) {
        mediatorLiveData.removeSource(liveData);
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new AiAnalysisFile((AiUriFile) it.next(), AnalysisFileType.file));
        }
        mediatorLiveData.postValue(arrayList);
    }

    /* renamed from: c */
    public List<String> m18023c(AiPlatform aiPlatform) {
        C5843a c5843aM15742d = d.e().m15742d(aiPlatform);
        if (c5843aM15742d.m19685h() != null) {
            return Arrays.asList(c5843aM15742d.m19685h());
        }
        return new ArrayList();
    }

    /* renamed from: d */
    public String[] m18024d(AiPlatform aiPlatform) {
        C5843a c5843aM15742d = d.e().m15742d(aiPlatform);
        if (c5843aM15742d.m19685h() == null) {
            return new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (String str : c5843aM15742d.m19685h()) {
            String strM24100e = C7183e.m24100e(str);
            if (!arrayList.contains(strM24100e)) {
                arrayList.add(strM24100e);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: e */
    public List<AiToolItem> m18025e(AiPlatform aiPlatform) {
        C5843a c5843aM15742d = d.e().m15742d(aiPlatform);
        if (c5843aM15742d.m19689l() != null) {
            return Arrays.asList(c5843aM15742d.m19689l());
        }
        return new ArrayList();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
    }
}
