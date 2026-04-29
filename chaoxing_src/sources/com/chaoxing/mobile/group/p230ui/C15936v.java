package com.chaoxing.mobile.group.p230ui;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.ForwardFrom;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import hk.C33654c;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1063wv.C41244e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15936v {

    /* renamed from: i */
    public static final int f56709i = 65297;

    /* renamed from: j */
    public static final float f56710j = 850.0f;

    /* renamed from: k */
    public static final String f56711k = "from";

    /* renamed from: a */
    public final int f56712a;

    /* renamed from: b */
    public FragmentActivity f56713b;

    /* renamed from: c */
    public LoaderManager f56714c;

    /* renamed from: d */
    public String f56715d;

    /* renamed from: e */
    public String f56716e;

    /* renamed from: f */
    public ForwardFrom f56717f;

    /* renamed from: g */
    public ArrayList<AlbumItem> f56718g;

    /* renamed from: h */
    public b f56719h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.v$a */
    public final class a implements LoaderManager.LoaderCallbacks<TData<JSONObject>> {

        /* renamed from: a */
        public HashMap<String, String> f56720a;

        /* renamed from: b */
        public HashMap<String, File> f56721b;

        /* renamed from: c */
        public List<Group> f56722c;

        public a(HashMap<String, String> fieldsMap, HashMap<String, File> filesMap, List<Group> groupList) {
            this.f56720a = fieldsMap;
            this.f56721b = filesMap;
            this.f56722c = groupList;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<JSONObject>> loader, TData<JSONObject> data) {
            C15936v.this.f56714c.destroyLoader(65297);
            b bVar = C15936v.this.f56719h;
            if (bVar != null) {
                bVar.onComplete();
            }
            if (data.getResult() != 1) {
                String errorMsg = data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = C15936v.this.f56713b.getString(C8207R.string.forward_failed);
                }
                C6518a.m23606k(C15936v.this.f56713b, errorMsg).m23623s();
                return;
            }
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = C15936v.this.f56713b.getString(C8207R.string.forward_successful);
            }
            C6518a.m23606k(C15936v.this.f56713b, msg).m23623s();
            new C15932u().m61536d(C15936v.this.f56713b, this.f56722c);
            b bVar2 = C15936v.this.f56719h;
            if (bVar2 != null) {
                bVar2.onSuccess();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<JSONObject>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65297) {
                args.putSerializable("fieldsMap", this.f56720a);
                args.putSerializable("filesMap", this.f56721b);
                return new DepDataLoader(C15936v.this.f56713b, args, JSONObject.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<JSONObject>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.v$b */
    public interface b {
        void onComplete();

        void onStart();

        void onSuccess();
    }

    /* renamed from: d */
    public void m61568d(Group group, String uuid) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(group);
        HashMap map = new HashMap();
        map.put(group.getId(), uuid);
        m61569e(arrayList, map);
    }

    /* renamed from: e */
    public void m61569e(List<Group> groupList, Map<String, String> uuidMap) throws Throwable {
        this.f56714c.destroyLoader(65297);
        b bVar = this.f56719h;
        if (bVar != null) {
            bVar.onStart();
        }
        ArrayList<NameValuePair> arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap<String, File> map2 = new HashMap<>();
        try {
            this.f56717f.setType(1);
            JSONObject jSONObject = new JSONObject(C41243d.m166798a().m107913D(this.f56717f));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", 1);
            jSONObject2.put(C33654c.a.f128542f, this.f56717f.getSource_type());
            JSONArray jSONArray = new JSONArray();
            for (int i11 = 0; i11 < groupList.size(); i11++) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("circleId", groupList.get(i11).getId());
                jSONObject3.put("uuid", uuidMap.get(groupList.get(i11).getId()));
                jSONArray.put(jSONObject3);
            }
            jSONObject2.put("source_circles", jSONArray.toString());
            arrayList.add(new BasicNameValuePair("sourceInfo", jSONObject.toString()));
            arrayList.add(new BasicNameValuePair("destinationInfo", jSONObject2.toString()));
            if (!C26117w.m106865q(this.f56715d)) {
                arrayList.add(new BasicNameValuePair("title", this.f56715d));
            }
            if (!C26117w.m106865q(this.f56716e)) {
                arrayList.add(new BasicNameValuePair("content", this.f56716e));
            }
            ArrayList<AlbumItem> arrayList2 = this.f56718g;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                m61567c(this.f56718g, map2);
            }
            for (NameValuePair nameValuePair : arrayList) {
                map.put(nameValuePair.getName(), nameValuePair.getValue());
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", C21883s.m86776M1(AccountManager.m97946E().m97969F().getUid(), 1));
        this.f56714c.initLoader(65297, bundle, new a(map, map2, groupList));
    }

    /* renamed from: f */
    public void m61570f(b onForwardListener) {
        this.f56719h = onForwardListener;
    }

    public C15936v(FragmentActivity activity, Bundle args) {
        this.f56713b = activity;
        this.f56714c = activity.getSupportLoaderManager();
        this.f56715d = args.getString("title");
        this.f56718g = args.getParcelableArrayList("imgList");
        this.f56716e = args.getString("content");
        this.f56717f = (ForwardFrom) args.getParcelable("forwardFrom");
        this.f56712a = args.getInt("from");
    }

    /* renamed from: c */
    public final void m61567c(ArrayList<AlbumItem> imgList, HashMap<String, File> filesMap) throws Throwable {
        Iterator<AlbumItem> it = imgList.iterator();
        while (it.hasNext()) {
            String strM166806h = C41244e.m166806h(this.f56713b, it.next().getMediaPath());
            if (!C26117w.m106865q(strM166806h) || new File(strM166806h).exists()) {
                filesMap.put("files", new File(strM166806h));
            }
        }
    }
}
