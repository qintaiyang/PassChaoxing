package p1051wi;

import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.DynamicRecommendTypeAdapter;
import com.chaoxing.mobile.json.ListJsonDeserializer;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.NoteInfoTypeAdapter;
import com.chaoxing.mobile.note.NoteTypeAdapter;
import com.chaoxing.mobile.notify.SelPersonInfoTypeAdapter;
import com.chaoxing.study.contacts.SelPersonInfo;
import java.util.List;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wi.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C41205a {

    /* renamed from: a */
    public static final ListJsonDeserializer f149631a = new ListJsonDeserializer();

    /* renamed from: b */
    public static final DynamicRecommendTypeAdapter f149632b = new DynamicRecommendTypeAdapter();

    /* renamed from: c */
    public static final SelPersonInfoTypeAdapter f149633c = new SelPersonInfoTypeAdapter();

    /* renamed from: d */
    public static final NoteTypeAdapter f149634d = new NoteTypeAdapter();

    /* renamed from: e */
    public static final NoteInfoTypeAdapter f149635e = new NoteInfoTypeAdapter();

    /* renamed from: a */
    public static void m166588a() {
        C40262a.m163453f(List.class, f149631a);
        C40262a.m163452e(DynamicRecommend.class, f149632b);
        C40262a.m163452e(SelPersonInfo.class, f149633c);
        C40262a.m163452e(Note.class, f149634d);
        C40262a.m163452e(NoteInfo.class, f149635e);
    }
}
