package com.chaoxing.reader;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.reader.util.C23896u;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mq.C37802a;
import mq.C37803b;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;
import p789nq.C37993e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23506a0 {

    /* renamed from: g */
    public static final String f87308g = "a0";

    /* renamed from: h */
    public static final int f87309h = 1;

    /* renamed from: i */
    public static final int f87310i = 100;

    /* renamed from: a */
    public final C37993e f87311a;

    /* renamed from: c */
    public int f87313c;

    /* renamed from: e */
    public boolean f87315e;

    /* renamed from: f */
    public final Context f87316f;

    /* renamed from: b */
    public long f87312b = -1;

    /* renamed from: d */
    public final List<PageMark> f87314d = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.a0$a */
    public class a implements Callback {

        /* renamed from: a */
        public final /* synthetic */ String f87317a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reader.a0$a$a, reason: collision with other inner class name */
        public class C42170a extends C2815a<List<PageMark>> {
            public C42170a() {
            }
        }

        public a(final String val$bookId) {
            this.f87317a = val$bookId;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
            C23506a0.this.f87315e = true;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            ResponseBody responseBodyBody;
            if (!response.isSuccessful() || (responseBodyBody = response.body()) == null) {
                return;
            }
            try {
                try {
                    String strString = responseBodyBody.string();
                    if (!TextUtils.isEmpty(strString)) {
                        JSONObject jSONObject = new JSONObject(strString);
                        if (jSONObject.getInt("result") == 1) {
                            C23506a0.this.f87314d.clear();
                            JSONObject jSONObject2 = new JSONObject(jSONObject.getString("data"));
                            if (jSONObject2.has("lastValue")) {
                                C23506a0.this.f87312b = jSONObject2.getLong("lastValue");
                            }
                            C23506a0.this.f87313c = jSONObject2.getInt("lastPage");
                            List<PageMark> list = (List) new Gson().m107936s(jSONObject2.getString("list"), new C42170a().m2969g());
                            if (!C23893r.m97227e(list)) {
                                for (PageMark pageMark : list) {
                                    if (!pageMark.getPuid().equalsIgnoreCase(CReader.get().getUserPuid())) {
                                        C23506a0.this.f87314d.add(pageMark);
                                    }
                                }
                            }
                            C23506a0.this.m94585o(list);
                        }
                    }
                    if (C23506a0.this.f87313c == 1) {
                        if (!C23506a0.this.f87315e && C23506a0.this.f87312b != -1) {
                            C23896u.m97252l(C23506a0.this.f87316f, this.f87317a, C23506a0.this.f87312b);
                        }
                        C6335d.m22919d().mo22909i(C23506a0.f87308g, "async complete");
                        return;
                    }
                    C6335d.m22919d().mo22909i(C23506a0.f87308g, "continue async");
                    C23506a0.this.f87315e = false;
                    C23506a0 c23506a0 = C23506a0.this;
                    c23506a0.m94584n(this.f87317a, String.valueOf(c23506a0.f87312b));
                } catch (Exception e11) {
                    C23506a0.this.f87315e = true;
                    Log.e(C23506a0.f87308g, Log.getStackTraceString(e11));
                    if (C23506a0.this.f87313c == 1) {
                        if (!C23506a0.this.f87315e && C23506a0.this.f87312b != -1) {
                            C23896u.m97252l(C23506a0.this.f87316f, this.f87317a, C23506a0.this.f87312b);
                        }
                        C6335d.m22919d().mo22909i(C23506a0.f87308g, "async complete");
                        return;
                    }
                    C6335d.m22919d().mo22909i(C23506a0.f87308g, "continue async");
                    C23506a0.this.f87315e = false;
                    C23506a0 c23506a02 = C23506a0.this;
                    c23506a02.m94584n(this.f87317a, String.valueOf(c23506a02.f87312b));
                }
            } catch (Throwable th2) {
                if (C23506a0.this.f87313c == 1) {
                    if (!C23506a0.this.f87315e && C23506a0.this.f87312b != -1) {
                        C23896u.m97252l(C23506a0.this.f87316f, this.f87317a, C23506a0.this.f87312b);
                    }
                    C6335d.m22919d().mo22909i(C23506a0.f87308g, "async complete");
                } else {
                    C6335d.m22919d().mo22909i(C23506a0.f87308g, "continue async");
                    C23506a0.this.f87315e = false;
                    C23506a0 c23506a03 = C23506a0.this;
                    c23506a03.m94584n(this.f87317a, String.valueOf(c23506a03.f87312b));
                }
                throw th2;
            }
        }
    }

    /* renamed from: m */
    public static C23506a0 m94581m(Context context) {
        return new C23506a0(context);
    }

    public C23506a0(Context context) {
        this.f87316f = context.getApplicationContext();
        this.f87311a = C37993e.m156477g(context.getApplicationContext());
    }

    /* renamed from: k */
    public final void m94582k(List<PageMark> needDeleteList) {
        if (!C23893r.m97227e(needDeleteList)) {
            Iterator<PageMark> it = needDeleteList.iterator();
            while (it.hasNext()) {
                this.f87311a.m156480c(it.next());
            }
        }
    }

    /* renamed from: l */
    public final void m94583l(List<PageMark> needInsertList) {
        if (!C23893r.m97227e(needInsertList)) {
            Iterator<PageMark> it = needInsertList.iterator();
            while (it.hasNext()) {
                this.f87311a.m156491o(it.next());
            }
        }
    }

    /* renamed from: n */
    public void m94584n(String bookId, String modifyTime) {
        C37803b.m155472a().m155473b(C37802a.m155465b(CReader.get().getUserPuid(), bookId, modifyTime, 100), new a(bookId));
    }

    /* renamed from: o */
    public final void m94585o(List<PageMark> list) {
        if (C23893r.m97227e(list)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (PageMark pageMark : list) {
            if (pageMark.getDeleted() == 1) {
                arrayList.add(pageMark);
            }
        }
        m94582k(arrayList);
        if (!C23893r.m97227e(arrayList) && this.f87314d.size() >= arrayList.size()) {
            this.f87314d.removeAll(arrayList);
        }
        m94583l(this.f87314d);
    }
}
