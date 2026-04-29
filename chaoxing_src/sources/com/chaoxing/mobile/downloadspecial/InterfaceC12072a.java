package com.chaoxing.mobile.downloadspecial;

import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.downloadspecial.bean.SubjectChapterItem;
import de.C32518b;
import java.util.List;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.downloadspecial.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public interface InterfaceC12072a {

    /* renamed from: a */
    public static final String f41569a = "https://special.chaoxing.com/";

    @InterfaceC40242f("apis/special/getSpecialChapterFavList")
    /* renamed from: a */
    LiveData<C32518b<List<SubjectChapterItem>>> m46559a(@InterfaceC40256t("courseId") String subjectId);
}
