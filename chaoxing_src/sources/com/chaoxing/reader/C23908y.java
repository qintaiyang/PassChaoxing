package com.chaoxing.reader;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.chaoxing.bookshelf.RenameBookActivity;
import com.chaoxing.reader.C23908y;
import com.chaoxing.reader.epub.mark.LabelVersions;
import com.chaoxing.reader.epub.mark.PageMark;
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
/* renamed from: com.chaoxing.reader.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23908y {

    /* renamed from: f */
    public static final int f89862f = 100;

    /* renamed from: g */
    public static final int f89863g = 1;

    /* renamed from: h */
    public static final String f89864h = "y";

    /* renamed from: b */
    public boolean f89866b;

    /* renamed from: d */
    public final C37993e f89868d;

    /* renamed from: e */
    public int f89869e;

    /* renamed from: a */
    public long f89865a = -1;

    /* renamed from: c */
    public final List<LabelVersions> f89867c = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.y$a */
    public class a implements Callback {

        /* renamed from: a */
        public final /* synthetic */ String f89870a;

        /* renamed from: b */
        public final /* synthetic */ Context f89871b;

        /* renamed from: c */
        public final /* synthetic */ Handler f89872c;

        public a(final String val$bookId, final Context val$context, final Handler val$handler) {
            this.f89870a = val$bookId;
            this.f89871b = val$context;
            this.f89872c = val$handler;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
            C23908y.this.f89866b = true;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            ResponseBody responseBodyBody;
            String str;
            JSONArray jSONArray;
            String str2 = RenameBookActivity.f20441j;
            if (!response.isSuccessful() || (responseBodyBody = response.body()) == null) {
                return;
            }
            try {
                try {
                    JSONObject jSONObject = new JSONObject(responseBodyBody.string());
                    if (jSONObject.getInt("result") == 1) {
                        ArrayList arrayList = new ArrayList();
                        JSONArray jSONArray2 = new JSONArray(new JSONObject(jSONObject.getString("data")).getString("list"));
                        if (jSONArray2.length() > 0) {
                            int i11 = 0;
                            while (i11 < jSONArray2.length()) {
                                JSONObject jSONObject2 = jSONArray2.getJSONObject(i11);
                                PageMark pageMark = new PageMark();
                                if (jSONObject2.has(str2)) {
                                    String string = jSONObject2.getString(str2);
                                    str = str2;
                                    String string2 = jSONObject2.getString("puid");
                                    if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                                        jSONArray = jSONArray2;
                                        if (string.equalsIgnoreCase(this.f89870a) && string2.equalsIgnoreCase(CReader.get().getUserPuid())) {
                                            pageMark.setBookId(string);
                                            pageMark.setCreateTime(jSONObject2.getLong(C41381a.f150575i));
                                            pageMark.setModifyTime(jSONObject2.getLong(LabelVersions.MODIFY_TIME));
                                            pageMark.setOperation(jSONObject2.getInt(LabelVersions.DELETED));
                                            pageMark.setUuid(jSONObject2.getString("uuid"));
                                            pageMark.setVersion(jSONObject2.getInt("version"));
                                            pageMark.setPuid(string2);
                                            if (jSONObject2.has("type")) {
                                                pageMark.setType(jSONObject2.getInt("type"));
                                            }
                                            if (jSONObject2.has("noteCid")) {
                                                pageMark.setNoteCid(jSONObject2.getString("noteCid"));
                                            }
                                            if (jSONObject2.has("mark")) {
                                                pageMark.setMark(jSONObject2.getString("mark"));
                                            }
                                            if (jSONObject2.has("contentId2")) {
                                                pageMark.setContentId2(jSONObject2.getInt("contentId2"));
                                                pageMark.setContentId(jSONObject2.getInt("contentId"));
                                            }
                                            if (jSONObject2.has("fileId2")) {
                                                pageMark.setFileId2(jSONObject2.getInt("fileId2"));
                                                pageMark.setFileId(jSONObject2.getInt("fileId"));
                                            }
                                            if (jSONObject2.has("offset2")) {
                                                pageMark.setOffset2(jSONObject2.getInt("offset2"));
                                                pageMark.setOffset(jSONObject2.getInt("offset"));
                                            }
                                            if (jSONObject2.has("contentId2") && jSONObject2.has("offset2") && jSONObject2.has("fileId2")) {
                                                Bookmark bookmark = new Bookmark();
                                                bookmark.fileId = pageMark.getFileId();
                                                bookmark.contentId = pageMark.getContentId();
                                                bookmark.offset = pageMark.getOffset();
                                                Bookmark bookmark2 = new Bookmark();
                                                bookmark2.fileId = pageMark.getFileId2();
                                                bookmark2.contentId = pageMark.getContentId2();
                                                bookmark2.offset = pageMark.getOffset2();
                                                String strNativeGetTextByBookmark = EpubDocument.get().nativeGetTextByBookmark(bookmark, bookmark2);
                                                if (!TextUtils.isEmpty(strNativeGetTextByBookmark)) {
                                                    pageMark.setContent(strNativeGetTextByBookmark);
                                                }
                                            }
                                            arrayList.add(pageMark);
                                        }
                                    }
                                    i11++;
                                    str2 = str;
                                    jSONArray2 = jSONArray;
                                } else {
                                    str = str2;
                                }
                                jSONArray = jSONArray2;
                                i11++;
                                str2 = str;
                                jSONArray2 = jSONArray;
                            }
                        }
                        if (!C23893r.m97227e(arrayList)) {
                            C23908y.this.m97427t(arrayList);
                        }
                    }
                    if (C23908y.this.f89869e != 1) {
                        Log.i(C23908y.f89864h, "continue async");
                        C23908y c23908y = C23908y.this;
                        c23908y.m97418B(this.f89871b, String.valueOf(c23908y.f89865a), this.f89870a, this.f89872c);
                    } else {
                        C23908y.this.m97431y(this.f89871b, this.f89870a);
                        C23908y.this.m97419C(this.f89872c);
                        C23908y.this.f89869e = 0;
                        Log.i(C23908y.f89864h, "async complete");
                    }
                } catch (Exception e11) {
                    C23908y.this.f89866b = true;
                    Log.e(C23908y.f89864h, Log.getStackTraceString(e11));
                    if (C23908y.this.f89869e != 1) {
                        Log.i(C23908y.f89864h, "continue async");
                        C23908y c23908y2 = C23908y.this;
                        c23908y2.m97418B(this.f89871b, String.valueOf(c23908y2.f89865a), this.f89870a, this.f89872c);
                    } else {
                        C23908y.this.m97431y(this.f89871b, this.f89870a);
                        C23908y.this.m97419C(this.f89872c);
                        C23908y.this.f89869e = 0;
                        Log.i(C23908y.f89864h, "async complete");
                    }
                }
            } catch (Throwable th2) {
                if (C23908y.this.f89869e == 1) {
                    C23908y.this.m97431y(this.f89871b, this.f89870a);
                    C23908y.this.m97419C(this.f89872c);
                    C23908y.this.f89869e = 0;
                    Log.i(C23908y.f89864h, "async complete");
                } else {
                    Log.i(C23908y.f89864h, "continue async");
                    C23908y c23908y3 = C23908y.this;
                    c23908y3.m97418B(this.f89871b, String.valueOf(c23908y3.f89865a), this.f89870a, this.f89872c);
                }
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.y$b */
    public class b implements Callback {

        /* renamed from: a */
        public final /* synthetic */ Context f89874a;

        /* renamed from: b */
        public final /* synthetic */ String f89875b;

        /* renamed from: c */
        public final /* synthetic */ Handler f89876c;

        public b(final Context val$context, final String val$bookId, final Handler val$handler) {
            this.f89874a = val$context;
            this.f89875b = val$bookId;
            this.f89876c = val$handler;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
            C23908y.this.f89866b = true;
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
                        C23908y.this.f89865a = jSONObject2.getLong("lastValue");
                    }
                    C23908y.this.f89869e = jSONObject2.getInt("lastPage");
                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i11);
                        LabelVersions labelVersions = new LabelVersions();
                        labelVersions.setDeleted(jSONObject3.getInt(LabelVersions.DELETED));
                        labelVersions.setId(jSONObject3.getInt("id"));
                        labelVersions.setModifyTime(jSONObject3.getLong(LabelVersions.MODIFY_TIME));
                        labelVersions.setVersion(jSONObject3.getInt("version"));
                        labelVersions.setUuid(jSONObject3.getString("uuid"));
                        C23908y.this.f89867c.add(labelVersions);
                    }
                }
                C23908y c23908y = C23908y.this;
                c23908y.m97423p(c23908y.f89867c, this.f89874a, this.f89875b, this.f89876c);
            } catch (Exception e11) {
                C23908y.this.f89866b = true;
                Log.e(C23908y.f89864h, Log.getStackTraceString(e11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.y$c */
    public class c implements Callback {

        /* renamed from: a */
        public final /* synthetic */ PageMark f89878a;

        /* renamed from: b */
        public final /* synthetic */ String f89879b;

        public c(final PageMark val$pageMark, final String val$bookId) {
            this.f89878a = val$pageMark;
            this.f89879b = val$bookId;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
            C23908y.this.f89866b = true;
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            ResponseBody responseBodyBody;
            if (response.isSuccessful() && (responseBodyBody = response.body()) != null) {
                try {
                    if (new JSONObject(responseBodyBody.string()).getInt("result") == 1) {
                        if (this.f89878a.getOperation() == PageMark.OPERATION.DELETE.ordinal()) {
                            C23908y.this.m97425r(this.f89879b, this.f89878a);
                        } else if (this.f89878a.getOperation() == PageMark.OPERATION.MODIFY.ordinal()) {
                            this.f89878a.setOperation(PageMark.OPERATION.DEFAULT.ordinal());
                            C23908y.this.f89868d.m156494r(this.f89878a);
                        }
                    }
                } catch (Exception e11) {
                    C23908y.this.f89866b = true;
                    Log.e(C23908y.f89864h, Log.getStackTraceString(e11));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.y$d */
    public class d implements Callback {

        /* renamed from: a */
        public final /* synthetic */ Handler f89881a;

        /* renamed from: b */
        public final /* synthetic */ PageMark f89882b;

        public d(final Handler val$handler, final PageMark val$pageMark) {
            this.f89881a = val$handler;
            this.f89882b = val$pageMark;
        }

        /* renamed from: a */
        public static /* synthetic */ void m97433a(d dVar, ResponseBody responseBody, Handler handler, PageMark pageMark) {
            int iOrdinal;
            dVar.getClass();
            if (responseBody != null) {
                try {
                    JSONObject jSONObject = new JSONObject(responseBody.string());
                    Message messageObtainMessage = handler.obtainMessage();
                    if (jSONObject.getInt("result") == 1) {
                        int operation = pageMark.getOperation();
                        PageMark.OPERATION operation2 = PageMark.OPERATION.DEFAULT;
                        if (operation == operation2.ordinal()) {
                            JSONObject jSONObject2 = new JSONObject(jSONObject.getString("data"));
                            long j11 = jSONObject2.getLong(LabelVersions.MODIFY_TIME);
                            int i11 = jSONObject2.getInt("version");
                            int i12 = jSONObject2.getInt(LabelVersions.DELETED);
                            String string = jSONObject2.getString("uuid");
                            pageMark.setModifyTime(j11);
                            pageMark.setVersion(i11);
                            if (i12 == 1) {
                                iOrdinal = PageMark.OPERATION.DELETE.ordinal();
                            } else {
                                iOrdinal = operation2.ordinal();
                            }
                            pageMark.setOperation(iOrdinal);
                            pageMark.setUuid(string);
                            messageObtainMessage.arg1 = 1;
                        } else if (pageMark.getOperation() == PageMark.OPERATION.DELETE.ordinal()) {
                            messageObtainMessage.arg1 = 2;
                            C23908y.this.m97424q(pageMark);
                        }
                        messageObtainMessage.obj = pageMark;
                        messageObtainMessage.sendToTarget();
                        return;
                    }
                    messageObtainMessage.arg1 = 0;
                    messageObtainMessage.obj = pageMark;
                    messageObtainMessage.sendToTarget();
                } catch (Exception e11) {
                    Message messageObtainMessage2 = handler.obtainMessage();
                    messageObtainMessage2.arg1 = 0;
                    messageObtainMessage2.obj = pageMark;
                    messageObtainMessage2.sendToTarget();
                    Log.e(C23908y.f89864h, Log.getStackTraceString(e11));
                }
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            if (response.isSuccessful()) {
                final ResponseBody responseBodyBody = response.body();
                final Handler handler = this.f89881a;
                final PageMark pageMark = this.f89882b;
                handler.post(new Runnable() { // from class: com.chaoxing.reader.z
                    @Override // java.lang.Runnable
                    public final void run() {
                        C23908y.d.m97433a(this.f89884a, responseBodyBody, handler, pageMark);
                    }
                });
            }
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e11) {
        }
    }

    /* renamed from: v */
    public static C23908y m97416v(Context context) {
        return new C23908y(context);
    }

    /* renamed from: B */
    public void m97418B(Context context, String lastSyncTime, String bookId, Handler handler) {
        this.f89867c.clear();
        C37803b.m155472a().m155473b(C37802a.m155467d(CReader.get().getUserPuid(), lastSyncTime, "", 100, 1), new b(context, bookId, handler));
    }

    /* renamed from: C */
    public final void m97419C(Handler handler) {
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.arg1 = 3;
            messageObtainMessage.obj = new PageMark();
            messageObtainMessage.sendToTarget();
        }
    }

    /* renamed from: D */
    public final void m97420D(String bookId, PageMark pageMark) {
        if (pageMark == null) {
            return;
        }
        C37803b.m155472a().m155474c(C37802a.f139528a, C37802a.m155471h(pageMark, CReader.get().getUserPuid()), new c(pageMark, bookId));
    }

    /* renamed from: E */
    public void m97421E(PageMark pageMark, Handler handler) {
        if (pageMark == null) {
            return;
        }
        C37803b.m155472a().m155474c(C37802a.f139528a, C37802a.m155471h(pageMark, CReader.get().getUserPuid()), new d(handler, pageMark));
    }

    /* renamed from: o */
    public final ArrayList<PageMark> m97422o(String bookId) {
        List<PageMark> listM156485i = this.f89868d.m156485i(bookId);
        if (C23893r.m97227e(listM156485i)) {
            return null;
        }
        ArrayList<PageMark> arrayList = new ArrayList<>();
        for (PageMark pageMark : listM156485i) {
            if (pageMark.getOperation() != PageMark.OPERATION.DEFAULT.ordinal()) {
                arrayList.add(pageMark);
            }
        }
        return arrayList;
    }

    /* renamed from: p */
    public final void m97423p(List<LabelVersions> list, Context context, String bookId, Handler handler) {
        List<PageMark> listM97429w = m97429w(bookId);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (!C23893r.m97227e(list) && !C23893r.m97227e(listM97429w)) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                LabelVersions labelVersions = list.get(i11);
                int i12 = 0;
                while (true) {
                    if (i12 < listM97429w.size()) {
                        PageMark pageMark = listM97429w.get(i12);
                        if (!pageMark.getUuid().equalsIgnoreCase(labelVersions.getUuid())) {
                            if (labelVersions.getDeleted() != 1) {
                                arrayList.add(String.valueOf(labelVersions.getId()));
                                break;
                            }
                            i12++;
                        } else if (labelVersions.getDeleted() == 1) {
                            arrayList2.add(labelVersions.getUuid());
                            break;
                        } else {
                            if (labelVersions.getVersion() > pageMark.getVersion()) {
                                arrayList.add(String.valueOf(labelVersions.getId()));
                                break;
                            }
                            i12++;
                        }
                    }
                }
            }
        } else if (!C23893r.m97227e(list) && C23893r.m97227e(listM97429w)) {
            for (int i13 = 0; i13 < list.size(); i13++) {
                LabelVersions labelVersions2 = list.get(i13);
                if (labelVersions2.getDeleted() != 1) {
                    arrayList.add(String.valueOf(labelVersions2.getId()));
                }
            }
        }
        m97426s(bookId, arrayList2);
        m97428u(bookId);
        m97432z(context, arrayList, bookId, handler);
    }

    /* renamed from: q */
    public final void m97424q(PageMark pageMark) {
        this.f89868d.m156480c(pageMark);
    }

    /* renamed from: r */
    public final void m97425r(String bookId, PageMark pageMark) {
        this.f89868d.m156481d(bookId, pageMark.getUuid());
    }

    /* renamed from: w */
    public final List<PageMark> m97429w(String bookId) {
        return this.f89868d.m156485i(bookId);
    }

    /* renamed from: y */
    public final void m97431y(Context context, String bookId) {
        if (this.f89866b) {
            return;
        }
        long j11 = this.f89865a;
        if (j11 != -1) {
            C23896u.m97250j(context, bookId, j11);
        }
    }

    public C23908y(Context context) {
        this.f89868d = C37993e.m156477g(context.getApplicationContext());
    }

    /* renamed from: A */
    public final void m97417A(Context context, String needModifyIds, String bookId, Handler handler) {
        C37803b.m155472a().m155474c(C37802a.f139530c, C37802a.m155466c(CReader.get().getUserPuid(), needModifyIds, ""), new a(bookId, context, handler));
    }

    /* renamed from: s */
    public final void m97426s(String bookId, List<String> needDeleteUUIDs) {
        if (!C23893r.m97227e(needDeleteUUIDs)) {
            Iterator<String> it = needDeleteUUIDs.iterator();
            while (it.hasNext()) {
                this.f89868d.m156479b(bookId, it.next());
            }
        }
    }

    /* renamed from: t */
    public final void m97427t(List<PageMark> updatePageMarkList) {
        if (!C23893r.m97227e(updatePageMarkList)) {
            Iterator<PageMark> it = updatePageMarkList.iterator();
            while (it.hasNext()) {
                this.f89868d.m156491o(it.next());
            }
        }
    }

    /* renamed from: u */
    public final void m97428u(String bookId) {
        ArrayList<PageMark> arrayListM97422o = m97422o(bookId);
        if (!C23893r.m97227e(arrayListM97422o)) {
            Iterator<PageMark> it = arrayListM97422o.iterator();
            while (it.hasNext()) {
                m97420D(bookId, it.next());
            }
        }
    }

    /* renamed from: x */
    public final String m97430x(List<String> needModifyIDs) {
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
    public final void m97432z(Context context, List<String> needModifyIdList, String bookId, Handler handler) {
        try {
            m97417A(context, m97430x(needModifyIdList), bookId, handler);
        } catch (Exception e11) {
            this.f89866b = true;
            Log.e(f89864h, Log.getStackTraceString(e11));
        }
    }
}
