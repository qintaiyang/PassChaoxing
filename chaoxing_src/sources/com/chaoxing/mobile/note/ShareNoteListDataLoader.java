package com.chaoxing.mobile.note;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.mobile.note.bean.TShareNoteDataList;
import com.chaoxing.mobile.note.bean.TShareNoteList;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import p1063wv.C41243d;
import p624he.C33627c;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareNoteListDataLoader extends AsyncTaskLoader<TShareNoteDataList> {

    /* renamed from: e */
    public static final String f61836e = "url";

    /* renamed from: f */
    public static final String f61837f = "fieldsMap";

    /* renamed from: a */
    public C40302u f61838a;

    /* renamed from: b */
    public Context f61839b;

    /* renamed from: c */
    public String f61840c;

    /* renamed from: d */
    public Map<String, String> f61841d;

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public TShareNoteDataList loadInBackground() {
        try {
            if (C26117w.m106865q(this.f61840c)) {
                Context context = this.f61839b;
                return m66981a(context, null, context.getString(C25727R.string.exception_url_is_empty));
            }
            String strM135960h = !this.f61841d.isEmpty() ? C33627c.m135960h(this.f61840c, this.f61841d) : C33627c.m135959g(this.f61840c);
            if (C26115u.m106829l(strM135960h)) {
                Context context2 = this.f61839b;
                return m66981a(context2, null, context2.getString(C25727R.string.exception_data_get_error));
            }
            TShareNoteDataList tShareNoteDataList = (TShareNoteDataList) C41243d.m166798a().m107935r(strM135960h, TShareNoteDataList.class);
            if (tShareNoteDataList.getData() == null) {
                tShareNoteDataList.setData(new TShareNoteList());
            }
            if (tShareNoteDataList.getData().getList() == null) {
                tShareNoteDataList.getData().setList(new ArrayList());
            }
            return tShareNoteDataList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return m66981a(this.f61839b, e11, null);
        }
    }

    /* renamed from: a */
    public TShareNoteDataList m66981a(Context context, Exception e11, String errorMsg) {
        TShareNoteDataList tShareNoteDataList = new TShareNoteDataList();
        tShareNoteDataList.setResult(0);
        if (e11 != null) {
            tShareNoteDataList.setErrorMsg(C26119y.m106895L(context, e11));
            return tShareNoteDataList;
        }
        tShareNoteDataList.setErrorMsg(errorMsg);
        return tShareNoteDataList;
    }

    public ShareNoteListDataLoader(Context context, Bundle paramBundle) {
        super(context);
        this.f61841d = new LinkedHashMap();
        this.f61839b = context;
        if (paramBundle != null) {
            this.f61840c = paramBundle.getString("url");
            Map<? extends String, ? extends String> map = (Map) paramBundle.getSerializable("fieldsMap");
            if (map != null) {
                this.f61841d.putAll(map);
            }
        }
        this.f61838a = C40302u.m163653k(context);
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
