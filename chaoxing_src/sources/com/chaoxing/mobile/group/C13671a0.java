package com.chaoxing.mobile.group;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.http.NameValuePair;
import org.apache.http.entity.mime.content.ContentBody;
import org.apache.http.entity.mime.content.StringBody;
import org.apache.http.message.BasicNameValuePair;
import p1063wv.C41243d;
import p1063wv.C41244e;
import p624he.C33627c;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.group.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13671a0 {

    /* renamed from: c */
    public static final int f46896c = 1080;

    /* renamed from: a */
    public Context f46897a;

    /* renamed from: b */
    public InterfaceC40497b<TData<TopicEditResult>> f46898b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.a0$a */
    public class a implements InterfaceC40498c<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ TopicUploadParam f46899a;

        public a(final TopicUploadParam val$topicUploadParam) {
            this.f46899a = val$topicUploadParam;
        }

        /* renamed from: a */
        public TData<TopicEditResult> m52565a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicUploadParam topicUploadParam = this.f46899a;
            topicUploadParam.getFiles();
            String strM135960h = null;
            if (C13671a0.this.f46898b.isCanceled()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            String strM87080h4 = C21883s.m87080h4(C13671a0.this.m52559e(topicUploadParam), topicUploadParam.getGroupBBSId());
            try {
                HashMap map = new HashMap();
                map.put(C14138b0.f48525g, topicUploadParam.getTitle());
                map.put(C14138b0.f48526h, topicUploadParam.getContent());
                String filesUrl = topicUploadParam.getFilesUrl();
                if (C26117w.m106867s(filesUrl)) {
                    map.put("files_url", "");
                } else {
                    map.put("files_url", filesUrl);
                }
                String attachment = topicUploadParam.getAttachment();
                if (C26117w.m106867s(attachment)) {
                    map.put("attachment", "");
                } else {
                    map.put("attachment", attachment);
                }
                strM135960h = C33627c.m135960h(strM87080h4, map);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            TData<TopicEditResult> tDataM52561g = C13671a0.this.m52561g(strM135960h);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM52561g;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<TopicEditResult> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<TopicEditResult> tDataM52565a = m52565a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM52565a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.a0$b */
    public class b implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f46901a;

        /* renamed from: b */
        public final /* synthetic */ Class f46902b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public b(final Type[] val$args, final Class val$raw) {
            this.f46901a = val$args;
            this.f46902b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f46901a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f46902b;
        }
    }

    /* renamed from: k */
    public static ParameterizedType m52556k(final Class raw, final Type... args) {
        return new b(args, raw);
    }

    /* renamed from: c */
    public final ByteArrayOutputStream m52557c(Bitmap photoBM) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        photoBM.compress(Bitmap.CompressFormat.JPEG, 45, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m52558d(String path) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > 1080 ? i13 / 1080 : 1;
        } else if (i12 > 1080) {
            i11 = i12 / 1080;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* renamed from: e */
    public final List<NameValuePair> m52559e(TopicUploadParam param) {
        ArrayList arrayList = new ArrayList();
        int maxW = param.getMaxW();
        arrayList.add(new BasicNameValuePair("uuid", param.getUuid()));
        if (!C26117w.m106865q(param.getGroupBBSId())) {
            arrayList.add(new BasicNameValuePair("bbsid", param.getGroupBBSId()));
        }
        if (!C26115u.m106829l(param.getPuid())) {
            arrayList.add(new BasicNameValuePair("puid", param.getPuid()));
        }
        if (maxW > 0) {
            arrayList.add(new BasicNameValuePair("maxW", maxW + ""));
        }
        if (!C26115u.m106829l(param.getFolderId())) {
            arrayList.add(new BasicNameValuePair("folderId", param.getFolderId()));
        }
        return arrayList;
    }

    /* renamed from: g */
    public final TData<TopicEditResult> m52561g(String serverResponse) {
        TData<TopicEditResult> tData = new TData<>();
        if (C26115u.m106829l(serverResponse)) {
            tData.setResult(0);
            tData.setErrorMsg("抱歉，话题修改失败~~(>_<)~~，请稍后再试");
        } else {
            try {
                return (TData) C41243d.m166798a().m107936s(serverResponse, m52556k(TData.class, TopicEditResult.class));
            } catch (Exception unused) {
                tData.setResult(0);
                tData.setErrorMsg(this.f46897a.getString(C25727R.string.exception_data_get_error));
            }
        }
        return tData;
    }

    /* renamed from: j */
    public final ContentBody m52564j(String str) {
        try {
            return new StringBody(str, Charset.forName("UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public C13671a0(Context mContext) {
        this.f46897a = mContext;
    }

    /* renamed from: f */
    public void m52560f(LifecycleOwner owner, TopicUploadParam topicUploadParam, InterfaceC40499d callback) {
        InterfaceC40497b<TData<TopicEditResult>> interfaceC40497bMo31222a = C40496a.m164887c().mo31222a(new a(topicUploadParam));
        this.f46898b = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(owner, callback);
    }

    /* renamed from: h */
    public final Bitmap m52562h(String path, Bitmap bmp) {
        int iM166802d = C41244e.m166802d(path);
        if (iM166802d > 0) {
            Matrix matrix = new Matrix();
            matrix.postRotate(iM166802d);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bmp, 0, 0, bmp.getWidth(), bmp.getHeight(), matrix, true);
            bmp.recycle();
            return bitmapCreateBitmap;
        }
        return bmp;
    }

    /* renamed from: i */
    public final Bitmap m52563i(Bitmap photoBM) {
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        if (height < width) {
            if (height > 1080) {
                return C26097c.m106592r(photoBM, 1080);
            }
            return photoBM;
        }
        if (width > 1080) {
            return C26097c.m106594t(photoBM, 1080);
        }
        return photoBM;
    }
}
