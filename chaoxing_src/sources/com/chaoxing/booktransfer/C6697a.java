package com.chaoxing.booktransfer;

import com.chaoxing.document.Book;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.booktransfer.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6697a {
    /* renamed from: a */
    public static Book m24501a(String str) throws JSONException {
        Book book = new Book();
        JSONObject jSONObject = new JSONObject(str);
        book.title = m24503c(jSONObject, "title");
        book.ssid = m24503c(jSONObject, "ssid");
        book.author = m24503c(jSONObject, "author");
        book.bookType = m24502b(jSONObject, "bookType");
        book.bookPath = m24503c(jSONObject, "bookPath");
        book.classify = m24503c(jSONObject, "classify");
        return book;
    }

    /* renamed from: d */
    public static String m24504d(Book book) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("title", book.title);
        jSONObject.put("ssid", book.ssid);
        jSONObject.put("author", book.author);
        jSONObject.put("bookType", book.bookType);
        jSONObject.put("bookPath", book.bookPath);
        jSONObject.put("classify", book.classify);
        return jSONObject.toString();
    }

    /* renamed from: b */
    public static int m24502b(JSONObject json, String name) {
        try {
            return json.getInt(name);
        } catch (JSONException unused) {
            return 0;
        }
    }

    /* renamed from: c */
    public static String m24503c(JSONObject json, String name) {
        try {
            return json.getString(name);
        } catch (JSONException unused) {
            return null;
        }
    }
}
