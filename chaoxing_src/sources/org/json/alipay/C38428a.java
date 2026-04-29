package org.json.alipay;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: org.json.alipay.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C38428a {

    /* renamed from: a */
    public ArrayList f141329a;

    public C38428a() {
        this.f141329a = new ArrayList();
    }

    /* renamed from: a */
    public final int m158125a() {
        return this.f141329a.size();
    }

    public C38428a(Object obj) throws JSONException, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        this();
        if (!obj.getClass().isArray()) {
            throw new JSONException("JSONArray initial value should be a string or collection or array.");
        }
        int length = Array.getLength(obj);
        for (int i11 = 0; i11 < length; i11++) {
            this.f141329a.add(Array.get(obj, i11));
        }
    }

    /* renamed from: a */
    public final Object m158126a(int i11) throws JSONException {
        Object obj = (i11 < 0 || i11 >= this.f141329a.size()) ? null : this.f141329a.get(i11);
        if (obj != null) {
            return obj;
        }
        throw new JSONException("JSONArray[" + i11 + "] not found.");
    }

    public String toString() {
        try {
            return "[" + m158124a(",") + ']';
        } catch (Exception unused) {
            return null;
        }
    }

    public C38428a(String str) {
        this(new C38430c(str));
    }

    /* renamed from: a */
    private String m158124a(String str) {
        int size = this.f141329a.size();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                stringBuffer.append(str);
            }
            stringBuffer.append(C38429b.m158127a(this.f141329a.get(i11)));
        }
        return stringBuffer.toString();
    }

    public C38428a(Collection collection) {
        this.f141329a = collection == null ? new ArrayList() : new ArrayList(collection);
    }

    public C38428a(C38430c c38430c) throws JSONException {
        char c11;
        ArrayList arrayList;
        Object objM158138d;
        this();
        char cM158137c = c38430c.m158137c();
        if (cM158137c == '[') {
            c11 = ']';
        } else {
            if (cM158137c != '(') {
                throw c38430c.m158134a("A JSONArray text must start with '['");
            }
            c11 = ')';
        }
        if (c38430c.m158137c() == ']') {
            return;
        }
        do {
            c38430c.m158135a();
            char cM158137c2 = c38430c.m158137c();
            c38430c.m158135a();
            if (cM158137c2 == ',') {
                arrayList = this.f141329a;
                objM158138d = null;
            } else {
                arrayList = this.f141329a;
                objM158138d = c38430c.m158138d();
            }
            arrayList.add(objM158138d);
            char cM158137c3 = c38430c.m158137c();
            if (cM158137c3 != ')') {
                if (cM158137c3 != ',' && cM158137c3 != ';') {
                    if (cM158137c3 != ']') {
                        throw c38430c.m158134a("Expected a ',' or ']'");
                    }
                }
            }
            if (c11 == cM158137c3) {
                return;
            }
            throw c38430c.m158134a("Expected a '" + new Character(c11) + "'");
        } while (c38430c.m158137c() != ']');
    }
}
