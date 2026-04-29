package com.chaoxing.mobile.forward;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;
import p1063wv.C41244e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13447k implements DataLoader.OnCompleteListener {

    /* renamed from: d */
    public static final int f46215d = 65297;

    /* renamed from: e */
    public static final float f46216e = 850.0f;

    /* renamed from: a */
    public FragmentActivity f46217a;

    /* renamed from: b */
    public LoaderManager f46218b;

    /* renamed from: c */
    public b f46219c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.k$a */
    public class a implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f46220a;

        /* renamed from: b */
        public HashMap<String, File> f46221b;

        public a(HashMap<String, String> fieldsMap, HashMap<String, File> filesMap) {
            this.f46220a = fieldsMap;
            this.f46221b = filesMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            C13447k.this.f46218b.destroyLoader(id2);
            if (id2 == 65297) {
                if (data.getStatus() == 1) {
                    b bVar = C13447k.this.f46219c;
                    if (bVar != null) {
                        bVar.mo51705W0(data);
                    }
                } else {
                    C13447k.this.f46219c.mo51704V3(data);
                }
                b bVar2 = C13447k.this.f46219c;
                if (bVar2 != null) {
                    bVar2.mo51693F2();
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 65297) {
                args.putSerializable("fieldsMap", this.f46220a);
                args.putSerializable("filesMap", this.f46221b);
                DataLoader dataLoader = new DataLoader(C13447k.this.f46217a, args);
                dataLoader.setOnCompleteListener(C13447k.this);
                return dataLoader;
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.forward.k$b */
    public interface b {
        /* renamed from: F2 */
        void mo51693F2();

        /* renamed from: V3 */
        void mo51704V3(Result result);

        /* renamed from: W0 */
        void mo51705W0(Result result);

        /* renamed from: q2 */
        void mo51706q2();
    }

    /* renamed from: c */
    public void m51806c(FormParams4Group params) throws Throwable {
        this.f46218b.destroyLoader(65297);
        b bVar = this.f46219c;
        if (bVar != null) {
            bVar.mo51706q2();
        }
        HashMap map = new HashMap();
        HashMap<String, File> map2 = new HashMap<>();
        try {
            if (!C26117w.m106867s(params.getTitle())) {
                map.put("title", params.getTitle());
            }
            if (!C26117w.m106867s(params.getContent())) {
                map.put("content", params.getContent());
            }
            if (!C26117w.m106867s(params.getFiles_url())) {
                map.put("files_url", params.getFiles_url());
            }
            m51807d(map2, params.getImages());
            Gson gsonM166798a = C41243d.m166798a();
            map.put("sourceInfo", gsonM166798a.m107913D(params.getSourceInfo()));
            map.put("destinationInfo", gsonM166798a.m107913D(params.getDestinationInfo()));
            map.put("remind", params.getRemind() + "");
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86776M1(AccountManager.m97946E().m97969F().getUid(), 1));
        this.f46218b.initLoader(65297, bundle, new a(map, map2));
    }

    /* renamed from: d */
    public final void m51807d(HashMap<String, File> filesMap, List<AlbumItem> images) throws Throwable {
        if (images == null || images.isEmpty()) {
            return;
        }
        Iterator<AlbumItem> it = images.iterator();
        while (it.hasNext()) {
            String strM166806h = C41244e.m166806h(this.f46217a, it.next().getMediaPath());
            if (!C26117w.m106865q(strM166806h) || new File(strM166806h).exists()) {
                filesMap.put("files", new File(strM166806h));
            }
        }
    }

    /* renamed from: e */
    public void m51808e(b onForwardListener) {
        this.f46219c = onForwardListener;
    }

    public C13447k(FragmentActivity activity) {
        this.f46217a = activity;
        this.f46218b = activity.getSupportLoaderManager();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (loaderId == 65297) {
            DataParser.parseResultStatus(context, result);
        }
    }
}
