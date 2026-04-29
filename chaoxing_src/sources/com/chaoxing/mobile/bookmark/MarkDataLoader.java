package com.chaoxing.mobile.bookmark;

import android.content.Context;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.fanzhou.util.C26117w;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MarkDataLoader extends AsyncTaskLoader<List<Bookmark>> {

    /* renamed from: c */
    public static final String f28000c = "author";

    /* renamed from: d */
    public static final String f28001d = "cover";

    /* renamed from: a */
    public final C12049g f28002a;

    /* renamed from: b */
    public C41381a f28003b;

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<Bookmark> loadInBackground() {
        List<Bookmark> listM167633f0 = this.f28003b.m167633f0();
        if (listM167633f0 != null && !listM167633f0.isEmpty()) {
            for (int i11 = 0; i11 < listM167633f0.size(); i11++) {
                Bookmark bookmark = listM167633f0.get(i11);
                if (bookmark.getType() == 4 && this.f28002a.m46450u(bookmark.getCourseId()) != null) {
                    bookmark.setAttach("1");
                }
                String jsonInfo = bookmark.getJsonInfo();
                if (!C26117w.m106867s(jsonInfo)) {
                    try {
                        JSONObject jSONObject = new JSONObject(jsonInfo);
                        String strOptString = jSONObject.optString("author");
                        String strOptString2 = jSONObject.optString("cover");
                        bookmark.setAuthor(strOptString);
                        bookmark.setCover(strOptString2);
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        return listM167633f0;
    }

    public MarkDataLoader(Context context) {
        super(context);
        this.f28003b = new C41381a(context);
        this.f28002a = C12049g.m46431n(context);
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onCanceled(List<Bookmark> data) {
        super.onCanceled(data);
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public List<Bookmark> onLoadInBackground() {
        return (List) super.onLoadInBackground();
    }

    @Override // androidx.loader.content.Loader
    public void onReset() {
        super.onReset();
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }

    @Override // androidx.loader.content.Loader
    public void onStopLoading() {
        super.onStopLoading();
    }
}
