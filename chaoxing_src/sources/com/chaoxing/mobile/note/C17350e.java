package com.chaoxing.mobile.note;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.ForwardFrom;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.C15936v;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import hk.C33654c;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.entity.mime.content.ContentBody;
import org.apache.http.entity.mime.content.StringBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17350e {

    /* renamed from: h */
    public static C17350e f62049h = null;

    /* renamed from: i */
    public static final int f62050i = 65299;

    /* renamed from: a */
    public C15936v.b f62051a;

    /* renamed from: b */
    public FragmentActivity f62052b;

    /* renamed from: c */
    public LoaderManager f62053c;

    /* renamed from: d */
    public String f62054d;

    /* renamed from: e */
    public String f62055e;

    /* renamed from: f */
    public ForwardFrom f62056f;

    /* renamed from: g */
    public int f62057g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.e$a */
    public final class a implements LoaderManager.LoaderCallbacks<TData<JSONObject>> {

        /* renamed from: a */
        public HashMap<String, String> f62058a;

        /* renamed from: b */
        public List<NoteBook> f62059b;

        public a(HashMap<String, String> fieldsMap, List<NoteBook> noteBookList) {
            this.f62058a = fieldsMap;
            this.f62059b = noteBookList;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<JSONObject>> loader, TData<JSONObject> data) {
            C17350e.this.f62053c.destroyLoader(65299);
            C15936v.b bVar = C17350e.this.f62051a;
            if (bVar != null) {
                bVar.onComplete();
            }
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = C17350e.this.f62052b.getString(C8207R.string.forward_failed);
                }
                C6518a.m23606k(C17350e.this.f62052b, errorMsg).m23623s();
                return;
            }
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = C17350e.this.f62052b.getString(C8207R.string.forward_successful);
            }
            C6518a.m23606k(C17350e.this.f62052b, msg).m23623s();
            new C15932u().m61540h(C17350e.this.f62052b, this.f62059b.get(0));
            C15936v.b bVar2 = C17350e.this.f62051a;
            if (bVar2 != null) {
                bVar2.onSuccess();
            }
            C17373o.m67576n(C17350e.this.f62052b).m67591w();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<JSONObject>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65299) {
                args.putSerializable("fieldsMap", this.f62058a);
                return new DepDataLoader(C17350e.this.f62052b, args, JSONObject.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<JSONObject>> loader) {
        }
    }

    public C17350e() {
    }

    public C17350e(FragmentActivity activity, Bundle args) {
        this.f62052b = activity;
        this.f62053c = activity.getSupportLoaderManager();
        this.f62054d = args.getString("title");
        this.f62055e = args.getString("content");
        this.f62056f = (ForwardFrom) args.getParcelable("forwardFrom");
        this.f62057g = args.getInt("from");
    }

    /* renamed from: e */
    public static C17350e m67357e() {
        if (f62049h == null) {
            synchronized (C17350e.class) {
                try {
                    if (f62049h == null) {
                        f62049h = new C17350e();
                    }
                } finally {
                }
            }
        }
        return f62049h;
    }

    /* renamed from: c */
    public void m67358c(NoteBook noteBook, String uuid) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(noteBook);
        HashMap map = new HashMap();
        map.put(noteBook.getCid(), uuid);
        m67359d(arrayList, map);
    }

    /* renamed from: d */
    public void m67359d(List<NoteBook> noteBookList, Map<String, String> uuidMap) {
        this.f62053c.destroyLoader(65299);
        C15936v.b bVar = this.f62051a;
        if (bVar != null) {
            bVar.onStart();
        }
        HashMap map = new HashMap();
        try {
            this.f62056f.setType(2);
            JSONObject jSONObject = new JSONObject(C41243d.m166798a().m107913D(this.f62056f));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C33654c.a.f128542f, this.f62056f.getSource_type());
            jSONObject2.put("type", 2);
            JSONArray jSONArray = new JSONArray();
            for (int i11 = 0; i11 < noteBookList.size(); i11++) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("notebookCid", noteBookList.get(i11).getCid());
                jSONObject3.put("uuid", uuidMap.get(noteBookList.get(i11).getCid()));
                jSONArray.put(jSONObject3);
            }
            jSONObject2.put("source_circles", jSONArray.toString());
            if (this.f62057g == 11) {
                jSONObject2.put("attachment", this.f62056f.getAttachment().get(0).getAtt_resource());
            }
            map.put("sourceInfo", jSONObject.toString());
            map.put("destinationInfo", jSONObject2.toString());
            if (!C26117w.m106865q(this.f62054d)) {
                map.put("title", this.f62054d);
            }
            if (!C26117w.m106865q(this.f62055e)) {
                map.put("content", this.f62055e);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86776M1(AccountManager.m97946E().m97969F().getUid(), 1));
        this.f62053c.initLoader(65299, bundle, new a(map, noteBookList));
    }

    /* renamed from: f */
    public void m67360f(C15936v.b onForwardListener) {
        this.f62051a = onForwardListener;
    }

    /* renamed from: g */
    public final ContentBody m67361g(String str) {
        try {
            return new StringBody(str, Charset.forName("UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
