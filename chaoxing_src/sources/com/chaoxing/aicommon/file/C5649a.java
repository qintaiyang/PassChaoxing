package com.chaoxing.aicommon.file;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicommon.file.AiUriFile;
import com.chaoxing.aicommon.file.C5649a;
import com.chaoxing.aicommon.file.C5650b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.file.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5649a implements AiUriFile.InterfaceC5646b {
    /* renamed from: d */
    public static /* synthetic */ List m18766d(List list, Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AiUriFile aiUriFileM18767f = C5650b.m18767f(context, (Uri) it.next());
            if (aiUriFileM18767f != null) {
                arrayList.add(aiUriFileM18767f);
            }
        }
        return arrayList;
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5646b
    /* renamed from: a */
    public LiveData<AiUriFile> mo18750a(@NonNull Context context, @NonNull final Uri uri) {
        final Context applicationContext = context.getApplicationContext();
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s4.f
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C5650b.m18767f(applicationContext, uri);
            }
        }).execute(), new InterfaceC39210l() { // from class: s4.g
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return (AiUriFile) ((AiCallData) obj).getData();
            }
        });
    }

    @Override // com.chaoxing.aicommon.file.AiUriFile.InterfaceC5646b
    /* renamed from: b */
    public LiveData<List<AiUriFile>> mo18751b(@NonNull Context context, @NonNull List<Uri> uriList) {
        final Context applicationContext = context.getApplicationContext();
        final ArrayList arrayList = new ArrayList(uriList);
        return Transformations.map(C38902a.m158854c(new InterfaceC38904c() { // from class: s4.h
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C5649a.m18766d(arrayList, applicationContext);
            }
        }).execute(), new InterfaceC39210l() { // from class: s4.i
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return (List) ((AiCallData) obj).getData();
            }
        });
    }
}
