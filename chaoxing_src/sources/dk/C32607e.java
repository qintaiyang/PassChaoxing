package dk;

import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dk.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32607e {

    /* renamed from: a */
    public ArrayList<NoteInfo> f125977a;

    /* renamed from: b */
    public ArrayList<NoteBook> f125978b;

    /* renamed from: a */
    public ArrayList<NoteInfo> m132555a() {
        return this.f125977a;
    }

    /* renamed from: b */
    public ArrayList<NoteBook> m132556b() {
        return this.f125978b;
    }

    /* renamed from: c */
    public void m132557c(ArrayList<NoteInfo> note) {
        this.f125977a = note;
    }

    /* renamed from: d */
    public void m132558d(ArrayList<NoteBook> noteBookInfos) {
        this.f125978b = noteBookInfos;
    }

    public C32607e(ArrayList<NoteInfo> notes, ArrayList<NoteBook> noteBookInfos) {
        this.f125977a = notes;
        this.f125978b = noteBookInfos;
    }
}
