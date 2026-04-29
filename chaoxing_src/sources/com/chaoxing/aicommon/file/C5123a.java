package com.chaoxing.aicommon.file;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicommon.file.AiUriFile;
import com.chaoxing.aicommon.file.C5123a;
import com.chaoxing.aicommon.file.C5124b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import q50.l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.file.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5123a implements AiUriFile.InterfaceC5120b {
    /* renamed from: d */
    public static /* synthetic */ List m15496d(List list, Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AiUriFile aiUriFileM15497f = C5124b.m15497f(context, (Uri) it.next());
            if (aiUriFileM15497f != null) {
                arrayList.add(aiUriFileM15497f);
            }
        }
        return arrayList;
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5120b
    /* renamed from: a */
    public LiveData<AiUriFile> mo15480a(@NonNull Context context, @NonNull final Uri uri) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s4.f
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5124b.m15497f(applicationContext, uri);
            }
        }).execute(), new l() { // from class: s4.g
            public final Object invoke(Object obj) {
                return (AiUriFile) ((AiCallData) obj).getData();
            }
        });
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5120b
    /* renamed from: b */
    public LiveData<List<AiUriFile>> mo15481b(@NonNull Context context, @NonNull List<Uri> uriList) {
        final Context applicationContext = context.getApplicationContext();
        final ArrayList arrayList = new ArrayList(uriList);
        return Transformations.map(C6610a.m21747c(new InterfaceC6612c() { // from class: s4.h
            @Override // p311p4.InterfaceC6612c
            public final Object doInBackground() {
                return C5123a.m15496d(arrayList, applicationContext);
            }
        }).execute(), new l() { // from class: s4.i
            public final Object invoke(Object obj) {
                return (List) ((AiCallData) obj).getData();
            }
        });
    }
}
