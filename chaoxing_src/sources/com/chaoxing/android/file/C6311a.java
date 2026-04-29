package com.chaoxing.android.file;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.android.file.C6311a;
import com.chaoxing.android.file.UriFile;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.file.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6311a implements UriFile.InterfaceC6308b {
    /* renamed from: d */
    public static /* synthetic */ List m22844d(List list, Context context, MediatorLiveData mediatorLiveData) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            UriFile uriFileM22845f = C6312b.m22845f(context, (Uri) it.next());
            if (uriFileM22845f != null) {
                arrayList.add(uriFileM22845f);
            }
        }
        mediatorLiveData.postValue(arrayList);
        return arrayList;
    }

    /* renamed from: c */
    public static /* synthetic */ UriFile m22843c(Context context, Uri uri, MediatorLiveData mediatorLiveData) {
        UriFile uriFileM22845f = C6312b.m22845f(context, uri);
        mediatorLiveData.postValue(uriFileM22845f);
        return uriFileM22845f;
    }

    @Override // com.chaoxing.android.file.UriFile.InterfaceC6308b
    /* renamed from: a */
    public LiveData<UriFile> mo22828a(@NonNull Context context, @NonNull final Uri uri) {
        final Context applicationContext = context.getApplicationContext();
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: q9.g
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C6311a.m22843c(applicationContext, uri, mediatorLiveData);
            }
        }).execute();
        return mediatorLiveData;
    }

    @Override // com.chaoxing.android.file.UriFile.InterfaceC6308b
    /* renamed from: b */
    public LiveData<List<UriFile>> mo22829b(@NonNull Context context, @NonNull List<Uri> uriList) {
        final Context applicationContext = context.getApplicationContext();
        final ArrayList arrayList = new ArrayList(uriList);
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164887c().mo31222a(new InterfaceC40498c() { // from class: q9.f
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return C6311a.m22844d(arrayList, applicationContext, mediatorLiveData);
            }
        }).execute();
        return mediatorLiveData;
    }
}
