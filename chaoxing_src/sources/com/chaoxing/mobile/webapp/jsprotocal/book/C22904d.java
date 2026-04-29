package com.chaoxing.mobile.webapp.jsprotocal.book;

import android.app.Activity;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.dao.InterfaceC6834g;
import com.chaoxing.document.Book;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_BOOKS_ON_SHELF")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.book.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22904d extends AbstractC22898a {

    /* renamed from: k */
    public InterfaceC6834g f84557k;

    /* renamed from: G */
    public JSONObject m91938G() {
        List<Book> allshelfbooks = this.f84557k.getAllshelfbooks();
        JSONArray jSONArray = new JSONArray();
        if (allshelfbooks != null) {
            Iterator<Book> it = allshelfbooks.iterator();
            while (it.hasNext()) {
                jSONArray.put(String.valueOf(it.next().getSsid()));
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ids", jSONArray);
            return jSONObject;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    public C22904d(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84557k = new C6619i(m91909j());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m91916q(m91938G().toString());
    }
}
