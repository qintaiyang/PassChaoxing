package com.chaoxing.android.log;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;
import java.util.Iterator;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6334c<E> implements InterfaceC6349r<Collection<E>> {
    @Override // com.chaoxing.android.log.InterfaceC6349r
    @Nullable
    public String map(@NonNull Collection<E> collection) {
        if (collection.size() == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[\n");
        Iterator<E> it = collection.iterator();
        while (it.hasNext()) {
            E next = it.next();
            sb2.append("    ");
            sb2.append(mapElement(next));
            sb2.append(it.hasNext() ? ",\n" : "\n");
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Nullable
    public String mapElement(E e11) {
        if (e11 != null) {
            return e11.toString();
        }
        return null;
    }
}
