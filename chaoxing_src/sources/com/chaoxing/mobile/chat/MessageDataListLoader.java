package com.chaoxing.mobile.chat;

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
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageDataListLoader extends AsyncTaskLoader<MessageTDataList> {

    /* renamed from: d */
    public static final String f28048d = "url";

    /* renamed from: a */
    public Context f28049a;

    /* renamed from: b */
    public String f28050b;

    /* renamed from: c */
    public Class f28051c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.MessageDataListLoader$a */
    public class C8550a implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f28052a;

        /* renamed from: b */
        public final /* synthetic */ Class f28053b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public C8550a(final Type[] val$args, final Class val$raw) {
            this.f28052a = val$args;
            this.f28053b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f28052a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f28053b;
        }
    }

    @Override // androidx.loader.content.AsyncTaskLoader
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public MessageTDataList loadInBackground() throws ApiDataEmptyException {
        try {
            if (C26117w.m106865q(this.f28050b)) {
                Context context = this.f28049a;
                return m32317a(context, null, context.getString(C25727R.string.exception_url_is_empty));
            }
            String strM135959g = C33627c.m135959g(this.f28050b);
            if (C26115u.m106829l(strM135959g)) {
                throw new ApiDataEmptyException();
            }
            MessageTDataList messageTDataList = (MessageTDataList) C41243d.m166798a().m107935r(strM135959g, MessageTDataList.class);
            if (messageTDataList.getData() == null) {
                messageTDataList.setData(new MessageTList());
            }
            if (messageTDataList.getData().getList() == null) {
                messageTDataList.getData().setList(new ArrayList());
            }
            return messageTDataList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return m32317a(this.f28049a, e11, null);
        }
    }

    public static ParameterizedType type(final Class raw, final Type... args) {
        return new C8550a(args, raw);
    }

    /* renamed from: a */
    public MessageTDataList m32317a(Context context, Exception e11, String errorMsg) {
        MessageTDataList messageTDataList = new MessageTDataList();
        messageTDataList.setResult(0);
        if (e11 != null) {
            messageTDataList.setErrorMsg(C41628a.m168537a(e11));
            return messageTDataList;
        }
        messageTDataList.setErrorMsg(errorMsg);
        return messageTDataList;
    }

    public MessageDataListLoader(Context context, Bundle args, Class clazz) {
        super(context);
        this.f28049a = context;
        if (args != null) {
            this.f28050b = args.getString("url");
        }
        this.f28051c = clazz;
    }

    @Override // androidx.loader.content.Loader
    public void onStartLoading() {
        forceLoad();
    }
}
