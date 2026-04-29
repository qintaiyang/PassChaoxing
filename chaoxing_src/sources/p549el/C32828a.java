package p549el;

import android.content.Context;
import com.chaoxing.document.Book;
import com.chaoxing.download.C6843b;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: el.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C32828a extends C6843b {

    /* renamed from: a */
    public Context f126632a;

    /* renamed from: b */
    public Book f126633b;

    /* renamed from: c */
    public ArrayList<String> f126634c;

    public C32828a(Context mContext, Book book, ArrayList<String> mList) {
        this.f126632a = mContext;
        this.f126633b = book;
        this.f126634c = mList;
    }

    @Override // com.chaoxing.download.C6843b, com.chaoxing.download.InterfaceC6842a
    /* renamed from: d */
    public void mo23739d(String id2) {
        super.mo23739d(id2);
        ArrayList<String> arrayList = this.f126634c;
        if (arrayList != null && arrayList.contains(this.f126633b.ssid)) {
            this.f126634c.remove(this.f126633b.ssid);
        }
    }
}
