package com.chaoxing.mobile.group;

import android.content.Context;
import android.os.Bundle;
import androidx.loader.content.AsyncTaskLoader;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicListDataLoader<T> extends AsyncTaskLoader<TTopicDataList<T>> {

    /* renamed from: d */
    public static final String f46771d = "url";

    /* renamed from: a */
    public Context f46772a;

    /* renamed from: b */
    public String f46773b;

    /* renamed from: c */
    public Class f46774c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.TopicListDataLoader$a */
    public class C13636a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f46775a;

        /* renamed from: b */
        public final /* synthetic */ Class f46776b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public C13636a(final Type[] val$args, final Class val$raw) {
            this.f46775a = val$args;
            this.f46776b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f46775a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f46776b;
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public TTopicDataList<T> loadInBackground() throws ApiDataEmptyException {
        try {
            if (C26117w.m106865q(this.f46773b)) {
                Context context = this.f46772a;
                return m52456a(context, null, context.getString(C25727R.string.exception_url_is_empty));
            }
            String strM135959g = C33627c.m135959g(this.f46773b);
            if (C26115u.m106829l(strM135959g)) {
                throw new ApiDataEmptyException();
            }
            TTopicDataList<T> tTopicDataList = (TTopicDataList) C41243d.m166798a().m107936s(strM135959g, type(TTopicDataList.class, this.f46774c));
            if (tTopicDataList.getData() == null) {
                tTopicDataList.setData(new TTopicList<>());
            }
            if (tTopicDataList.getData().getList() == null) {
                tTopicDataList.getData().setList(new ArrayList());
            }
            return tTopicDataList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return m52456a(this.f46772a, e11, null);
        }
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new C13636a(args, raw);
    }

    /* renamed from: a */
    public final TTopicDataList<T> m52456a(Context context, Exception e11, String errorMsg) {
        TTopicDataList<T> tTopicDataList = new TTopicDataList<>();
        tTopicDataList.setResult(0);
        if (e11 != null) {
            tTopicDataList.setErrorMsg(C41628a.m168537a(e11));
            return tTopicDataList;
        }
        tTopicDataList.setErrorMsg(errorMsg);
        return tTopicDataList;
    }

    public TopicListDataLoader(Context context, Bundle args, Class clazz) {
        super(context);
        this.f46772a = context;
        if (args != null) {
            this.f46773b = args.getString("url");
        }
        this.f46774c = clazz;
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
