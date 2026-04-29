package com.chaoxing.mobile;

import android.content.Context;
import androidx.annotation.NonNull;
import com.chaoxing.android.cxhttp.HttpException;
import com.chaoxing.android.cxhttp.ServerException;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.library.network.ApiDataEmptyException;
import com.google.gson.JsonSyntaxException;
import java.util.HashMap;
import java.util.Map;
import ma.InterfaceC37702a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C22838w implements InterfaceC37702a {

    /* renamed from: a */
    public static final Map<Class<? extends Throwable>, Integer> f84343a;

    static {
        HashMap map = new HashMap();
        f84343a = map;
        map.put(JsonSyntaxException.class, 3201);
        map.put(HttpException.class, 4001);
        map.put(ServerException.class, 4002);
        map.put(com.chaoxing.library.network.ServerException.class, 4002);
        map.put(ApiDataEmptyException.class, 4003);
    }

    /* renamed from: c */
    public final String m91728c(int code, String message) {
        return "[" + code + "]" + message;
    }

    /* renamed from: d */
    public final int m91729d(Class<? extends Throwable> trClass) {
        Integer num = f84343a.get(trClass);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ma.InterfaceC37702a
    /* renamed from: a */
    public boolean mo91726a(@NonNull Throwable tr2) {
        if (m91729d(tr2.getClass()) > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ma.InterfaceC37702a
    @NonNull
    /* renamed from: b */
    public String mo91727b(@NonNull Context context, @NonNull Throwable tr2) {
        Class<?> cls = tr2.getClass();
        int iM91729d = m91729d(cls);
        if (tr2 instanceof JsonSyntaxException) {
            return m91728c(iM91729d, context.getString(C6447R.string.cx_exception_json_exception));
        }
        if (cls == ServerException.class) {
            return m91728c(iM91729d, context.getString(C8207R.string.exception_http_server) + "(" + ((ServerException) tr2).code + ")");
        }
        if (cls == com.chaoxing.library.network.ServerException.class) {
            return m91728c(iM91729d, tr2.getMessage());
        }
        if (cls == ApiDataEmptyException.class) {
            return m91728c(iM91729d, context.getString(C8207R.string.exception_http_null_body));
        }
        return m91728c(iM91729d, context.getString(C6447R.string.cx_exception));
    }
}
