package com.chaoxing.reader;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.bookshelf.RenameBookActivity;
import com.chaoxing.reader.C23906w;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.EpubDocument;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.reader.util.C23896u;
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
import org.json.JSONArray;
import org.json.JSONObject;
import p1083xe.C41381a;
import p789nq.C37993e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23906w {

    /* renamed from: f */
    public static final int f89836f = 100;

    /* renamed from: g */
    public static final int f89837g = 1;

    /* renamed from: h */
    public static final String f89838h = "w";

    /* renamed from: b */
    public boolean f89840b;

    /* renamed from: d */
    public final C37993e f89842d;

    /* renamed from: e */
    public int f89843e;

    /* renamed from: a */
    public long f89839a = -1;

    /* renamed from: c */
    public final List<LabelVersions> f89841c = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.w$a */
    public class a implements Callback {

        /* renamed from: a */
        public final /* synthetic */ String f89844a;

        /* renamed from: b */
        public final /* synthetic */ Context f89845b;

        /* renamed from: c */
        public final /* synthetic */ Handler f89846c;

        public a(final String val$bookId, final Context val$context, final Handler val$handler) {
            this.f89844a = val$bookId;
            this.f89845b = val$context;
            this.f89846c = val$handler;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
            C23906w.this.f89840b = true;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            ResponseBody responseBodyBody;
            if (!response.isSuccessful() || (responseBodyBody = response.body()) == null) {
                return;
            }
            try {
                try {
                    JSONObject jSONObject = new JSONObject(responseBodyBody.string());
                    if (jSONObject.getInt("result") == 1) {
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray = new JSONArray(new JSONObject(jSONObject.getString("data")).getString("list"));
                        if (jSONArray.length() > 0) {
                            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i11);
                                BookMarks bookMarks = new BookMarks();
                                String string = jSONObject2.getString(RenameBookActivity.f20441j);
                                String string2 = jSONObject2.getString("puid");
                                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && string.equalsIgnoreCase(this.f89844a) && string2.equalsIgnoreCase(CReader.get().getUserPuid())) {
                                    bookMarks.setBookId(string);
                                    bookMarks.setContentId(jSONObject2.getInt("contentId"));
                                    bookMarks.setCreateTime(jSONObject2.getLong(C41381a.f150575i));
                                    bookMarks.setOperation(jSONObject2.getInt(LabelVersions.DELETED));
                                    bookMarks.setFileId(jSONObject2.getInt("fileId"));
                                    bookMarks.setUuid(jSONObject2.getString("uuid"));
                                    bookMarks.setVersion(jSONObject2.getInt("version"));
                                    bookMarks.setOffset(jSONObject2.getInt("offset"));
                                    bookMarks.setUserId(string2);
                                    arrayList.add(bookMarks);
                                }
                            }
                        }
                        if (!C23893r.m97227e(arrayList)) {
                            C23906w.this.m97395t(arrayList);
                        }
                    }
                    if (C23906w.this.f89843e != 1) {
                        Log.i(C23906w.f89838h, "continue async");
                        C23906w c23906w = C23906w.this;
                        c23906w.m97386B(this.f89845b, String.valueOf(c23906w.f89839a), this.f89844a, this.f89846c);
                    } else {
                        C23906w.this.m97399y(this.f89845b, this.f89844a);
                        C23906w.this.m97387C(this.f89846c);
                        C23906w.this.f89843e = 0;
                        Log.i(C23906w.f89838h, "async complete");
                    }
                } catch (Exception e11) {
                    C23906w.this.f89840b = true;
                    Log.e(C23906w.f89838h, Log.getStackTraceString(e11));
                    if (C23906w.this.f89843e != 1) {
                        Log.i(C23906w.f89838h, "continue async");
                        C23906w c23906w2 = C23906w.this;
                        c23906w2.m97386B(this.f89845b, String.valueOf(c23906w2.f89839a), this.f89844a, this.f89846c);
                    } else {
                        C23906w.this.m97399y(this.f89845b, this.f89844a);
                        C23906w.this.m97387C(this.f89846c);
                        C23906w.this.f89843e = 0;
                        Log.i(C23906w.f89838h, "async complete");
                    }
                }
            } catch (Throwable th2) {
                if (C23906w.this.f89843e == 1) {
                    C23906w.this.m97399y(this.f89845b, this.f89844a);
                    C23906w.this.m97387C(this.f89846c);
                    C23906w.this.f89843e = 0;
                    Log.i(C23906w.f89838h, "async complete");
                } else {
                    Log.i(C23906w.f89838h, "continue async");
                    C23906w c23906w3 = C23906w.this;
                    c23906w3.m97386B(this.f89845b, String.valueOf(c23906w3.f89839a), this.f89844a, this.f89846c);
                }
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.w$b */
    public class b implements Callback {

        /* renamed from: a */
        public final /* synthetic */ Context f89848a;

        /* renamed from: b */
        public final /* synthetic */ String f89849b;

        /* renamed from: c */
        public final /* synthetic */ Handler f89850c;

        public b(final Context val$context, final String val$bookId, final Handler val$handler) {
            this.f89848a = val$context;
            this.f89849b = val$bookId;
            this.f89850c = val$handler;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
            C23906w.this.f89840b = true;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            ResponseBody responseBodyBody;
            if (!response.isSuccessful() || (responseBodyBody = response.body()) == null) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(responseBodyBody.string());
                if (jSONObject.getInt("result") == 1) {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.getString("data"));
                    JSONArray jSONArray = new JSONArray(jSONObject2.getString("list"));
                    if (jSONObject2.has("lastValue")) {
                        C23906w.this.f89839a = jSONObject2.getLong("lastValue");
                    }
                    C23906w.this.f89843e = jSONObject2.getInt("lastPage");
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i11);
                        LabelVersions labelVersions = new LabelVersions();
                        labelVersions.setDeleted(jSONObject3.getInt(LabelVersions.DELETED));
                        labelVersions.setId(jSONObject3.getInt("id"));
                        labelVersions.setModifyTime(jSONObject3.getLong(LabelVersions.MODIFY_TIME));
                        labelVersions.setVersion(jSONObject3.getInt("version"));
                        labelVersions.setUuid(jSONObject3.getString("uuid"));
                        C23906w.this.f89841c.add(labelVersions);
                    }
                }
                C23906w c23906w = C23906w.this;
                c23906w.m97391p(c23906w.f89841c, this.f89848a, this.f89849b, this.f89850c);
            } catch (Exception e11) {
                C23906w.this.f89840b = true;
                Log.e(C23906w.f89838h, Log.getStackTraceString(e11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.w$c */
    public class c implements Callback {

        /* renamed from: a */
        public final /* synthetic */ BookMarks f89852a;

        /* renamed from: b */
        public final /* synthetic */ String f89853b;

        public c(final BookMarks val$bookMarks, final String val$bookId) {
            this.f89852a = val$bookMarks;
            this.f89853b = val$bookId;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
            C23906w.this.f89840b = true;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            ResponseBody responseBodyBody;
            if (response.isSuccessful() && (responseBodyBody = response.body()) != null) {
                try {
                    if (new JSONObject(responseBodyBody.string()).getInt("result") == 1) {
                        if (this.f89852a.getOperation() == BookMarks.OPERATION.DELETE.ordinal()) {
                            C23906w.this.m97392q(this.f89853b, this.f89852a);
                        } else if (this.f89852a.getOperation() == BookMarks.OPERATION.MODIFY.ordinal()) {
                            this.f89852a.setOperation(BookMarks.OPERATION.DEFAULT.ordinal());
                            C23906w.this.f89842d.m156493q(this.f89852a);
                        }
                    }
                } catch (Exception e11) {
                    C23906w.this.f89840b = true;
                    Log.e(C23906w.f89838h, Log.getStackTraceString(e11));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.w$d */
    public class d implements Callback {

        /* renamed from: a */
        public final /* synthetic */ Handler f89855a;

        /* renamed from: b */
        public final /* synthetic */ BookMarks f89856b;

        public d(final Handler val$handler, final BookMarks val$bookMarks) {
            this.f89855a = val$handler;
            this.f89856b = val$bookMarks;
        }

        /* renamed from: a */
        public static /* synthetic */ void m97401a(d dVar, ResponseBody responseBody, Handler handler, BookMarks bookMarks) {
            int iOrdinal;
            dVar.getClass();
            if (responseBody != null) {
                try {
                    JSONObject jSONObject = new JSONObject(responseBody.string());
                    Message messageObtainMessage = handler.obtainMessage();
                    if (jSONObject.getInt("result") == 1) {
                        int operation = bookMarks.getOperation();
                        BookMarks.OPERATION operation2 = BookMarks.OPERATION.DEFAULT;
                        if (operation == operation2.ordinal()) {
                            JSONObject jSONObject2 = new JSONObject(jSONObject.getString("data"));
                            int i11 = jSONObject2.getInt("version");
                            int i12 = jSONObject2.getInt(LabelVersions.DELETED);
                            String string = jSONObject2.getString("uuid");
                            bookMarks.setVersion(i11);
                            if (i12 == 1) {
                                iOrdinal = BookMarks.OPERATION.DELETE.ordinal();
                            } else {
                                iOrdinal = operation2.ordinal();
                            }
                            bookMarks.setOperation(iOrdinal);
                            bookMarks.setUuid(string);
                            messageObtainMessage.arg1 = 1;
                        } else if (bookMarks.getOperation() == BookMarks.OPERATION.DELETE.ordinal()) {
                            messageObtainMessage.arg1 = 2;
                            C23906w.this.m97393r(bookMarks);
                        }
                        messageObtainMessage.obj = bookMarks;
                        messageObtainMessage.sendToTarget();
                        return;
                    }
                    messageObtainMessage.arg1 = 0;
                    messageObtainMessage.obj = bookMarks;
                    messageObtainMessage.sendToTarget();
                } catch (Exception e11) {
                    Message messageObtainMessage2 = handler.obtainMessage();
                    messageObtainMessage2.arg1 = 0;
                    messageObtainMessage2.obj = bookMarks;
                    messageObtainMessage2.sendToTarget();
                    Log.e(C23906w.f89838h, Log.getStackTraceString(e11));
                }
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            if (response.isSuccessful()) {
                final ResponseBody responseBodyBody = response.body();
                final Handler handler = this.f89855a;
                final BookMarks bookMarks = this.f89856b;
                handler.post(new Runnable() { // from class: com.chaoxing.reader.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        C23906w.d.m97401a(this.f89858a, responseBodyBody, handler, bookMarks);
                    }
                });
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
        }
    }

    /* renamed from: v */
    public static C23906w m97384v(Context context) {
        return new C23906w(context);
    }

    /* renamed from: B */
    public void m97386B(Context context, String lastSyncTime, String bookId, Handler handler) {
        this.f89841c.clear();
        C37803b.m155472a().m155473b(C37802a.m155469f(CReader.get().getUserPuid(), lastSyncTime, "", 100, 1), new b(context, bookId, handler));
    }

    /* renamed from: C */
    public final void m97387C(Handler handler) {
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.arg1 = 3;
            messageObtainMessage.obj = new BookMarks();
            messageObtainMessage.sendToTarget();
        }
    }

    /* renamed from: D */
    public void m97388D(BookMarks bookMarks, Handler handler) {
        if (bookMarks == null) {
            return;
        }
        C37803b.m155472a().m155474c(C37802a.f139532e, C37802a.m155470g(bookMarks, CReader.get().getUserPuid()), new d(handler, bookMarks));
    }

    /* renamed from: E */
    public final void m97389E(String bookId, BookMarks bookMarks) {
        if (bookMarks == null) {
            return;
        }
        C37803b.m155472a().m155474c(C37802a.f139532e, C37802a.m155470g(bookMarks, CReader.get().getUserPuid()), new c(bookMarks, bookId));
    }

    /* renamed from: o */
    public final List<BookMarks> m97390o(String bookId) {
        List<BookMarks> listM156483f = this.f89842d.m156483f(bookId);
        if (C23893r.m97227e(listM156483f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (BookMarks bookMarks : listM156483f) {
            if (bookMarks.getOperation() != BookMarks.OPERATION.DEFAULT.ordinal()) {
                arrayList.add(bookMarks);
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public final void m97391p(List<LabelVersions> list, Context context, String bookId, Handler handler) {
        List<BookMarks> listM97397w = m97397w(bookId);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!C23893r.m97227e(list) && !C23893r.m97227e(listM97397w)) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                LabelVersions labelVersions = list.get(i11);
                int i12 = 0;
                while (true) {
                    if (i12 < listM97397w.size()) {
                        BookMarks bookMarks = listM97397w.get(i12);
                        if (!bookMarks.getUuid().equalsIgnoreCase(labelVersions.getUuid())) {
                            if (labelVersions.getDeleted() != 1) {
                                arrayList.add(String.valueOf(labelVersions.getId()));
                                break;
                            }
                            i12++;
                        } else if (labelVersions.getDeleted() == 1) {
                            arrayList2.add(labelVersions.getUuid());
                            break;
                        } else {
                            if (labelVersions.getVersion() > bookMarks.getVersion()) {
                                arrayList.add(String.valueOf(labelVersions.getId()));
                                break;
                            }
                            i12++;
                        }
                    }
                }
            }
        } else if (!C23893r.m97227e(list) && C23893r.m97227e(listM97397w)) {
            for (int i13 = 0; i13 < list.size(); i13++) {
                LabelVersions labelVersions2 = list.get(i13);
                if (labelVersions2.getDeleted() != 1) {
                    arrayList.add(String.valueOf(labelVersions2.getId()));
                }
            }
        }
        m97394s(bookId, arrayList2);
        m97396u(bookId);
        m97400z(context, arrayList, bookId, handler);
    }

    /* renamed from: q */
    public final void m97392q(String bookId, BookMarks bookMarks) {
        this.f89842d.m156479b(bookId, bookMarks.getUuid());
    }

    /* renamed from: r */
    public final void m97393r(BookMarks bookMarks) {
        this.f89842d.m156478a(bookMarks);
    }

    /* renamed from: w */
    public final List<BookMarks> m97397w(String bookId) {
        return this.f89842d.m156484h(bookId);
    }

    /* renamed from: y */
    public final void m97399y(Context context, String bookId) {
        if (this.f89840b) {
            return;
        }
        long j11 = this.f89839a;
        if (j11 != -1) {
            C23896u.m97251k(context, bookId, j11);
        }
    }

    public C23906w(Context context) {
        this.f89842d = C37993e.m156477g(context.getApplicationContext());
    }

    /* renamed from: A */
    public final void m97385A(Context context, String needModifyIds, String bookId, Handler handler) {
        C37803b.m155472a().m155474c(C37802a.f139533f, C37802a.m155468e(CReader.get().getUserPuid(), needModifyIds, ""), new a(bookId, context, handler));
    }

    /* renamed from: s */
    public final void m97394s(String bookId, List<String> needDeleteUUIDs) {
        if (!C23893r.m97227e(needDeleteUUIDs)) {
            Iterator<String> it = needDeleteUUIDs.iterator();
            while (it.hasNext()) {
                this.f89842d.m156479b(bookId, it.next());
            }
        }
    }

    /* renamed from: t */
    public final void m97395t(List<BookMarks> updateBookMarkList) {
        if (!C23893r.m97227e(updateBookMarkList)) {
            for (BookMarks bookMarks : updateBookMarkList) {
                Bookmark bookmark = new Bookmark();
                bookmark.offset = bookMarks.getOffset();
                bookmark.contentId = bookMarks.getContentId();
                bookmark.fileId = bookMarks.getFileId();
                String strNativeGetContentByBookmark = EpubDocument.get().nativeGetContentByBookmark(bookmark, 30);
                if (!TextUtils.isEmpty(strNativeGetContentByBookmark)) {
                    bookMarks.setContent(strNativeGetContentByBookmark);
                }
                this.f89842d.m156490n(bookMarks);
            }
        }
    }

    /* renamed from: u */
    public final void m97396u(String bookId) {
        List<BookMarks> listM97390o = m97390o(bookId);
        if (!C23893r.m97227e(listM97390o)) {
            Iterator<BookMarks> it = listM97390o.iterator();
            while (it.hasNext()) {
                m97389E(bookId, it.next());
            }
        }
    }

    /* renamed from: x */
    public final String m97398x(List<String> needModifyIDs) {
        if (C23893r.m97227e(needModifyIDs)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < needModifyIDs.size(); i11++) {
            if (i11 != needModifyIDs.size() - 1) {
                sb2.append(needModifyIDs.get(i11));
                sb2.append(",");
            } else {
                sb2.append(needModifyIDs.get(i11));
            }
        }
        return sb2.toString();
    }

    /* renamed from: z */
    public final void m97400z(Context context, List<String> needModifyIdList, String bookId, Handler handler) {
        try {
            m97385A(context, m97398x(needModifyIdList), bookId, handler);
        } catch (Exception e11) {
            this.f89840b = true;
            Log.e(f89838h, Log.getStackTraceString(e11));
        }
    }
}
