package com.chaoxing.mobile.note;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.note.bean.NoteRecyclebinResouceCount;
import com.fanzhou.p294to.TData;
import de.C32518b;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC17299a {

    /* renamed from: a */
    public static final String f61842a = "https://sharewh.chaoxing.com/";

    /* renamed from: b */
    public static final String f61843b = "https://cooperateyd.chaoxing.com/";

    @InterfaceC40242f("")
    /* renamed from: a */
    LiveData<C32518b<String>> m66983a(@InterfaceC40261y String url);

    @InterfaceC40242f("apis/resource/getCooperatorResNum")
    /* renamed from: b */
    LiveData<C32518b<TData<Integer>>> m66984b(@InterfaceC40256t("cooperatorPuid") String puid);

    @InterfaceC40242f("")
    /* renamed from: c */
    LiveData<C32518b<TData<NoteBook>>> m66985c(@InterfaceC40261y String puid);

    @InterfaceC40242f("apis/recyclebin/getResourceCount")
    /* renamed from: d */
    LiveData<C32518b<TData<NoteRecyclebinResouceCount>>> m66986d(@InterfaceC40256t("puid") String puid);
}
