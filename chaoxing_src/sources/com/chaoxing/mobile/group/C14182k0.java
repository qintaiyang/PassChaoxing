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
/* renamed from: com.chaoxing.mobile.group.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14182k0 {

    /* renamed from: c */
    public static final int f48954c = 1080;

    /* renamed from: a */
    public Context f48955a;

    /* renamed from: b */
    public InterfaceC40497b<TData<TopicEditResult>> f48956b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.k0$a */
    public class a implements InterfaceC40498c<TData<TopicEditResult>> {

        /* renamed from: a */
        public final /* synthetic */ TopicUploadParam f48957a;

        public a(final TopicUploadParam val$topicUploadParam) {
            this.f48957a = val$topicUploadParam;
        }

        /* renamed from: a */
        public TData<TopicEditResult> m54784a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicUploadParam topicUploadParam = this.f48957a;
            topicUploadParam.getFiles();
            TData<TopicEditResult> tDataM54782i = C14182k0.this.m54782i(topicUploadParam);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM54782i;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TData<TopicEditResult> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TData<TopicEditResult> tDataM54784a = m54784a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM54784a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.k0$b */
    public class b implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f48959a;

        /* renamed from: b */
        public final /* synthetic */ Class f48960b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public b(final Type[] val$args, final Class val$raw) {
            this.f48959a = val$args;
            this.f48960b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f48959a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f48960b;
        }
    }

    /* renamed from: k */
    public static ParameterizedType m54774k(final Class raw, final Type... args) {
        return new b(args, raw);
    }

    /* renamed from: b */
    public final ByteArrayOutputStream m54775b(Bitmap photoBM) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        photoBM.compress(Bitmap.CompressFormat.JPEG, 45, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Bitmap m54776c(String path) {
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

    /* renamed from: d */
    public final List<NameValuePair> m54777d(TopicUploadParam param) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("uuid", param.getUuid()));
        if (!C26117w.m106865q(param.getGroupBBSId())) {
            arrayList.add(new BasicNameValuePair("bbsid", param.getGroupBBSId()));
        }
        if (!C26115u.m106829l(param.getPuid())) {
            arrayList.add(new BasicNameValuePair("puid", param.getPuid()));
        }
        if (!C26115u.m106829l(param.getFolder_uuid())) {
            arrayList.add(new BasicNameValuePair("folder_uuid", param.getFolderId()));
            return arrayList;
        }
        if (!C26115u.m106829l(param.getFolderId())) {
            arrayList.add(new BasicNameValuePair("folderId", param.getFolderId()));
        }
        return arrayList;
    }

    /* renamed from: f */
    public final TData<TopicEditResult> m54779f(String serverResponse) {
        TData<TopicEditResult> tData = new TData<>();
        if (C26115u.m106829l(serverResponse)) {
            tData.setResult(0);
            tData.setErrorMsg("抱歉，话题发表失败~~(>_<)~~，请稍后再试");
        } else {
            try {
                tData = (TData) C41243d.m166798a().m107936s(serverResponse, m54774k(TData.class, TopicEditResult.class));
            } catch (Exception unused) {
                tData.setResult(0);
                tData.setErrorMsg(this.f48955a.getString(C25727R.string.exception_data_json_error));
            }
        }
        if (tData != null) {
            tData.setJson(serverResponse);
        }
        return tData;
    }

    /* renamed from: h */
    public final Bitmap m54781h(Bitmap photoBM) {
        if (photoBM == null || photoBM.isRecycled()) {
            return null;
        }
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        return height < width ? height > 1080 ? C26097c.m106592r(photoBM, 1080) : photoBM : width > 1080 ? C26097c.m106594t(photoBM, 1080) : photoBM;
    }

    /* renamed from: i */
    public final TData<TopicEditResult> m54782i(TopicUploadParam param) {
        String strM135960h = null;
        if (this.f48956b.isCanceled()) {
            return null;
        }
        String strM86689G3 = C21883s.m86689G3(m54777d(param), "");
        try {
            HashMap map = new HashMap();
            if (!C26115u.m106829l(param.getContent())) {
                map.put(C14138b0.f48526h, param.getContent());
            }
            if (!C26115u.m106829l(param.getTitle())) {
                map.put(C14138b0.f48525g, param.getTitle());
            }
            if (!C26117w.m106867s(param.getFilesUrl())) {
                map.put("files_url", param.getFilesUrl() + "");
            }
            if (!C26117w.m106867s(param.getAttachment())) {
                map.put("attachment", param.getAttachment());
            }
            map.put("remind", param.getRemind() + "");
            if (param.getTop() != 0) {
                map.put("top", param.getTop() + "");
            }
            if (!C26117w.m106865q(param.getTags())) {
                map.put("tags", param.getTags());
            }
            strM135960h = C33627c.m135960h(strM86689G3, map);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return m54779f(strM135960h);
    }

    /* renamed from: j */
    public final ContentBody m54783j(String str) {
        try {
            return new StringBody(str, Charset.forName("UTF-8"));
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public C14182k0(Context mContext) {
        this.f48955a = mContext;
    }

    /* renamed from: e */
    public void m54778e(LifecycleOwner owner, TopicUploadParam topicUploadParam, InterfaceC40499d callback) {
        InterfaceC40497b<TData<TopicEditResult>> interfaceC40497bMo31222a = C40496a.m164887c().mo31222a(new a(topicUploadParam));
        this.f48956b = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(owner, callback);
    }

    /* renamed from: g */
    public final Bitmap m54780g(String path, Bitmap bmp) {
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
}
