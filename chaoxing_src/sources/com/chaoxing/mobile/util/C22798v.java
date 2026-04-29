package com.chaoxing.mobile.util;

import ae.C0133a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ExifInterface;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.library.network.ServerException;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TList;
import com.fanzhou.task.AsyncTaskC26059c;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32535s;
import ee.C32807b;
import ge.InterfaceC33338a;
import ie.C33960f;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.C38239s0;
import org.json.JSONObject;
import p047bk.C2987b;
import p1063wv.C41243d;
import p624he.C33627c;
import p716kf.C35309e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import tg.C40302u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.util.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22798v {

    /* renamed from: a */
    public static final int f84223a = 720;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.v$a */
    public class a implements InterfaceC40499d<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ m f84224a;

        public a(final m val$listener) {
            this.f84224a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataList<String> tDataList) {
            if (tDataList.getResult() == 1) {
                m mVar = this.f84224a;
                if (mVar != null) {
                    mVar.mo29109b(tDataList.getData().getList());
                    return;
                }
                return;
            }
            m mVar2 = this.f84224a;
            if (mVar2 != null) {
                mVar2.mo29108a(tDataList.getErrorMsg());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.v$b */
    public class b implements InterfaceC40498c<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f84225a;

        /* renamed from: b */
        public final /* synthetic */ Context f84226b;

        /* renamed from: c */
        public final /* synthetic */ Context f84227c;

        /* renamed from: d */
        public final /* synthetic */ MirrorConfig f84228d;

        public b(final Bitmap val$bitmap, final Context val$context, final Context val$appContext, final MirrorConfig val$mirror) {
            this.f84225a = val$bitmap;
            this.f84226b = val$context;
            this.f84227c = val$appContext;
            this.f84228d = val$mirror;
        }

        /* renamed from: a */
        public TDataList<String> m91510a() {
            TDataList<String> tDataList;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM91542g = C22802x.m91542g(this.f84225a, UUID.randomUUID().toString());
                if (!TextUtils.isEmpty(strM91542g)) {
                    File file = new File(strM91542g);
                    if (file.exists()) {
                        String strM91503t = C22798v.m91503t(this.f84227c, file, this.f84228d);
                        if (!TextUtils.isEmpty(strM91503t)) {
                            tDataList = new TDataList<>();
                            tDataList.setResult(1);
                            TList<String> tList = new TList<>();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(strM91503t);
                            tList.setList(arrayList);
                            tDataList.setData(tList);
                        } else {
                            tDataList = new TDataList<>();
                            tDataList.setResult(1);
                            TList<String> tList2 = new TList<>();
                            tList2.setList(new ArrayList());
                            tDataList.setData(tList2);
                        }
                        file.delete();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return tDataList;
                    }
                    Context context = this.f84226b;
                    TDataList<String> tDataListGenerateErrorResult = AsyncTaskC26059c.generateErrorResult(context, null, context.getString(C25727R.string.exception_data_is_empty));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return tDataListGenerateErrorResult;
                }
                C22798v.m91496m(this.f84227c, "----------uploadImages-----------" + this.f84226b.getString(C25727R.string.exception_data_json_error));
                Context context2 = this.f84226b;
                TDataList<String> tDataListGenerateErrorResult2 = AsyncTaskC26059c.generateErrorResult(context2, null, context2.getString(C25727R.string.exception_data_json_error));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataListGenerateErrorResult2;
            } catch (Exception e11) {
                e11.printStackTrace();
                TDataList<String> tDataListGenerateErrorResult3 = AsyncTaskC26059c.generateErrorResult(this.f84226b, e11, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataListGenerateErrorResult3;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<String> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<String> tDataListM91510a = m91510a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM91510a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.v$c */
    public class c implements InterfaceC40499d<TDataList<NoteImage>> {

        /* renamed from: a */
        public final /* synthetic */ m f84229a;

        public c(final m val$listener) {
            this.f84229a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataList<NoteImage> noteImageTDataList) {
            m mVar = this.f84229a;
            if (mVar != null) {
                mVar.mo29109b(null);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            m mVar = this.f84229a;
            if (mVar != null) {
                mVar.mo29109b(null);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.v$d */
    public class d implements InterfaceC40498c<TDataList<NoteImage>> {

        /* renamed from: a */
        public final /* synthetic */ List f84230a;

        /* renamed from: b */
        public final /* synthetic */ Context f84231b;

        public d(final List val$listEditorImg, final Context val$appContext) {
            this.f84230a = val$listEditorImg;
            this.f84231b = val$appContext;
        }

        /* renamed from: a */
        public TDataList<NoteImage> m91512a() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (NoteImage noteImage : this.f84230a) {
                C22798v.m91496m(this.f84231b, "---ImageUploadUtil----uploadEditorImages=====url===" + noteImage.getLocalPath());
                C22798v.m91501r(this.f84231b, noteImage, null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<NoteImage> doInBackground() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<NoteImage> tDataListM91512a = m91512a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM91512a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.v$e */
    public class e implements InterfaceC22771h0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC22771h0 f84232a;

        public e(final InterfaceC22771h0 val$listener) {
            this.f84232a = val$listener;
        }

        @Override // com.chaoxing.mobile.util.InterfaceC22771h0
        /* renamed from: a */
        public void mo67568a(long bytesWritten, long contentLength, boolean done) {
            InterfaceC22771h0 interfaceC22771h0 = this.f84232a;
            if (interfaceC22771h0 != null) {
                interfaceC22771h0.mo67568a(bytesWritten, contentLength, done);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.v$f */
    public class f implements InterfaceC40499d<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ m f84233a;

        public f(final m val$listener) {
            this.f84233a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataList<String> tDataList) {
            if (tDataList.getResult() == 1) {
                m mVar = this.f84233a;
                if (mVar != null) {
                    mVar.mo29109b(tDataList.getData().getList());
                    return;
                }
                return;
            }
            m mVar2 = this.f84233a;
            if (mVar2 != null) {
                mVar2.mo29108a(tDataList.getErrorMsg());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.v$g */
    public class g implements InterfaceC40498c<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ Context f84234a;

        /* renamed from: b */
        public final /* synthetic */ List f84235b;

        /* renamed from: c */
        public final /* synthetic */ List f84236c;

        /* renamed from: d */
        public final /* synthetic */ List f84237d;

        /* renamed from: e */
        public final /* synthetic */ Context f84238e;

        public g(final Context val$appContext, final List val$albumItems, final List val$listNoteImage, final List val$listNeedUpload, final Context val$context) {
            this.f84234a = val$appContext;
            this.f84235b = val$albumItems;
            this.f84236c = val$listNoteImage;
            this.f84237d = val$listNeedUpload;
            this.f84238e = val$context;
        }

        /* renamed from: a */
        public TDataList<String> m91514a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22798v.m91494k(this.f84234a, this.f84235b, this.f84236c, this.f84237d);
            ArrayList arrayList = new ArrayList();
            if (!this.f84237d.isEmpty()) {
                for (String str : this.f84237d) {
                    if (TextUtils.isEmpty(str)) {
                        TDataList<String> tDataListGenerateErrorResult = AsyncTaskC26059c.generateErrorResult(this.f84234a, null, this.f84238e.getString(C25727R.string.exception_data_json_error));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return tDataListGenerateErrorResult;
                    }
                    File file = new File(str);
                    if (file.isFile()) {
                        String strM91502s = C22798v.m91502s(this.f84234a, file);
                        if (TextUtils.isEmpty(strM91502s)) {
                            TDataList<String> tDataListGenerateErrorResult2 = AsyncTaskC26059c.generateErrorResult(this.f84234a, null, this.f84238e.getString(C25727R.string.exception_data_is_empty));
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return tDataListGenerateErrorResult2;
                        }
                        arrayList.add(strM91502s);
                    } else {
                        TDataList<String> tDataListGenerateErrorResult3 = AsyncTaskC26059c.generateErrorResult(this.f84234a, null, this.f84238e.getString(C25727R.string.exception_data_json_error));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return tDataListGenerateErrorResult3;
                    }
                }
            }
            TDataList<String> tDataList = new TDataList<>();
            tDataList.setResult(1);
            TList<String> tList = new TList<>();
            tList.setList(arrayList);
            tDataList.setData(tList);
            tDataList.getData().setList(C22798v.m91492i(this.f84238e, this.f84236c, tDataList.getData().getList()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<String> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<String> tDataListM91514a = m91514a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM91514a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.v$h */
    public class h implements InterfaceC40499d<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ m f84239a;

        public h(final m val$listener) {
            this.f84239a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataList<String> tDataList) {
            if (tDataList.getResult() == 1) {
                m mVar = this.f84239a;
                if (mVar != null) {
                    mVar.mo29109b(tDataList.getData().getList());
                    return;
                }
                return;
            }
            m mVar2 = this.f84239a;
            if (mVar2 != null) {
                mVar2.mo29108a(tDataList.getErrorMsg());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.v$i */
    public class i implements InterfaceC40498c<TDataList<String>> {

        /* renamed from: a */
        public final /* synthetic */ Context f84240a;

        /* renamed from: b */
        public final /* synthetic */ List f84241b;

        /* renamed from: c */
        public final /* synthetic */ List f84242c;

        /* renamed from: d */
        public final /* synthetic */ List f84243d;

        /* renamed from: e */
        public final /* synthetic */ Context f84244e;

        public i(final Context val$appContext, final List val$albumItems, final List val$listNoteImage, final List val$listNeedUpload, final Context val$context) {
            this.f84240a = val$appContext;
            this.f84241b = val$albumItems;
            this.f84242c = val$listNoteImage;
            this.f84243d = val$listNeedUpload;
            this.f84244e = val$context;
        }

        /* renamed from: a */
        public TDataList<String> m91516a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C22798v.m91495l(this.f84240a, this.f84241b, this.f84242c, this.f84243d);
            ArrayList arrayList = new ArrayList();
            if (!this.f84243d.isEmpty()) {
                for (String str : this.f84243d) {
                    if (TextUtils.isEmpty(str)) {
                        TDataList<String> tDataListGenerateErrorResult = AsyncTaskC26059c.generateErrorResult(this.f84240a, null, this.f84244e.getString(C25727R.string.exception_data_json_error));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return tDataListGenerateErrorResult;
                    }
                    File file = new File(str);
                    if (file.isFile()) {
                        String strM91502s = C22798v.m91502s(this.f84240a, file);
                        if (TextUtils.isEmpty(strM91502s)) {
                            TDataList<String> tDataListGenerateErrorResult2 = AsyncTaskC26059c.generateErrorResult(this.f84240a, null, this.f84244e.getString(C25727R.string.exception_data_is_empty));
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return tDataListGenerateErrorResult2;
                        }
                        arrayList.add(strM91502s);
                    } else {
                        TDataList<String> tDataListGenerateErrorResult3 = AsyncTaskC26059c.generateErrorResult(this.f84240a, null, this.f84244e.getString(C25727R.string.exception_data_json_error));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return tDataListGenerateErrorResult3;
                    }
                }
            }
            TDataList<String> tDataList = new TDataList<>();
            tDataList.setResult(1);
            TList<String> tList = new TList<>();
            tList.setList(arrayList);
            tDataList.setData(tList);
            tDataList.getData().setList(C22798v.m91492i(this.f84244e, this.f84242c, tDataList.getData().getList()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataList<String> doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataList<String> tDataListM91516a = m91516a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataListM91516a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.v$j */
    public class j implements InterfaceC40499d<Result<Map<String, String>>> {

        /* renamed from: a */
        public final /* synthetic */ l f84245a;

        public j(final l val$listener) {
            this.f84245a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Result<Map<String, String>> result) {
            if (result.getResult() == 1) {
                l lVar = this.f84245a;
                if (lVar != null) {
                    lVar.mo57049b(result.getData());
                    return;
                }
                return;
            }
            l lVar2 = this.f84245a;
            if (lVar2 != null) {
                lVar2.mo57048a(result.getMessage());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.util.v$k */
    public class k implements InterfaceC40498c<Result<Map<String, String>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f84246a;

        /* renamed from: b */
        public final /* synthetic */ List f84247b;

        /* renamed from: c */
        public final /* synthetic */ List f84248c;

        /* renamed from: d */
        public final /* synthetic */ List f84249d;

        /* renamed from: e */
        public final /* synthetic */ Context f84250e;

        public k(final Context val$appContext, final List val$albumItems, final List val$listNoteImage, final List val$listNeedUpload, final Context val$context) {
            this.f84246a = val$appContext;
            this.f84247b = val$albumItems;
            this.f84248c = val$listNoteImage;
            this.f84249d = val$listNeedUpload;
            this.f84250e = val$context;
        }

        /* renamed from: a */
        public Result<Map<String, String>> m91518a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result<Map<String, String>> result = new Result<>();
            C22798v.m91495l(this.f84246a, this.f84247b, this.f84248c, this.f84249d);
            HashMap map = new HashMap();
            if (!this.f84247b.isEmpty()) {
                for (AlbumItem albumItem : this.f84247b) {
                    if (TextUtils.isEmpty(albumItem.getMediaUrl())) {
                        result.setMessage(this.f84250e.getString(C25727R.string.exception_data_json_error));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return result;
                    }
                    File file = new File(albumItem.getMediaUrl());
                    if (file.isFile()) {
                        String strM91502s = C22798v.m91502s(this.f84246a, file);
                        if (TextUtils.isEmpty(strM91502s)) {
                            result.setMessage(this.f84250e.getString(C25727R.string.exception_data_json_error));
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return result;
                        }
                        map.put(albumItem.getMediaPath(), strM91502s);
                    } else {
                        result.setMessage(this.f84250e.getString(C25727R.string.exception_data_json_error));
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return result;
                    }
                }
            }
            if (!map.isEmpty()) {
                result.setResult(1);
                result.setData(map);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return result;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Result<Map<String, String>> doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Result<Map<String, String>> resultM91518a = m91518a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return resultM91518a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.v$l */
    public interface l {
        /* renamed from: a */
        void mo57048a(String errorMsg);

        /* renamed from: b */
        void mo57049b(Map<String, String> itemList);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.util.v$m */
    public interface m {
        /* renamed from: a */
        void mo29108a(String errorMsg);

        /* renamed from: b */
        void mo29109b(List<String> listUrl);
    }

    /* renamed from: s */
    public static String m91502s(Context context, File file) {
        return m91503t(context, file, null);
    }

    /* renamed from: u */
    public static void m91504u(final Context context, final Bitmap bitmap, final m listener) {
        m91505v(context, null, bitmap, listener);
    }

    /* renamed from: d */
    public static ByteArrayOutputStream m91487d(Bitmap photoBM) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        photoBM.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        return byteArrayOutputStream;
    }

    /* renamed from: e */
    public static byte[] m91488e(InputStream is2) throws Exception {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        int iAvailable = is2.available();
        BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157786u(is2));
        try {
            if (iAvailable > 1048576) {
                messageDigest.update(bufferedSourceM157770e.mo157149a0(524288L));
                bufferedSourceM157770e.skip(iAvailable - 1048576);
                messageDigest.update(bufferedSourceM157770e.mo157149a0(524288L));
            } else {
                messageDigest.update(bufferedSourceM157770e.mo157136B());
            }
            if (bufferedSourceM157770e != null) {
                bufferedSourceM157770e.close();
            }
            messageDigest.update(Long.toHexString(iAvailable).getBytes());
            try {
                is2.close();
            } catch (Exception unused) {
            }
            return messageDigest.digest();
        } catch (Throwable th2) {
            if (bufferedSourceM157770e != null) {
                try {
                    bufferedSourceM157770e.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m91489f(String path) {
        int i11;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(path, options);
        int i12 = options.outWidth;
        int i13 = options.outHeight;
        if (i13 < i12) {
            i11 = i13 > 720 ? i13 / 720 : 1;
        } else if (i12 > 720) {
            i11 = i12 / 720;
        }
        options.inJustDecodeBounds = false;
        options.inSampleSize = i11;
        options.inPurgeable = true;
        options.inInputShareable = true;
        return NBSBitmapFactoryInstrumentation.decodeFile(path, options);
    }

    /* renamed from: g */
    public static int m91490g(String filepath) {
        ExifInterface exifInterface;
        int attributeInt;
        try {
            exifInterface = new ExifInterface(filepath);
        } catch (IOException unused) {
            exifInterface = null;
        }
        if (exifInterface != null && (attributeInt = exifInterface.getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, -1)) != -1) {
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt == 8) {
                return 270;
            }
        }
        return 0;
    }

    /* renamed from: h */
    public static String m91491h(File file) throws IOException {
        String strM91493j;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            strM91493j = m91493j(fileInputStream);
            try {
                fileInputStream.close();
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            strM91493j = "";
        }
        return C26117w.m106865q(strM91493j) ? "" : strM91493j;
    }

    /* renamed from: n */
    public static Bitmap m91497n(Bitmap photoBM, int degree) {
        return m91498o(photoBM, 720, degree);
    }

    /* renamed from: p */
    public static String m91499p(@NonNull String url, @NonNull Map<String, String> fields, @NonNull Map<String, File> files, InterfaceC22771h0 listener) throws Exception {
        MultipartBody.Builder builder = new MultipartBody.Builder();
        builder.setType(MultipartBody.FORM);
        if (fields != null) {
            for (Map.Entry<String, String> entry : fields.entrySet()) {
                if (entry.getKey() != null && entry.getValue() != null) {
                    builder.addFormDataPart(entry.getKey().trim(), entry.getValue());
                }
            }
        }
        if (files != null) {
            for (Map.Entry<String, File> entry2 : files.entrySet()) {
                if (entry2.getKey() != null && entry2.getValue() != null) {
                    builder.addFormDataPart(entry2.getKey().trim(), entry2.getValue().getName(), new C22791r0(entry2.getValue(), new e(listener)));
                }
            }
        }
        C39533e0<ResponseBody> c39533e0Execute = ((InterfaceC33338a) C32535s.m132429a().m135180o(C32807b.f126445i).m135168c(InterfaceC33338a.f127875a).m160426g(InterfaceC33338a.class)).m135148a(url, builder.build()).execute();
        if (!c39533e0Execute.m160417g()) {
            throw new ServerException(c39533e0Execute.m160414b());
        }
        ResponseBody responseBodyM160413a = c39533e0Execute.m160413a();
        if (responseBodyM160413a != null) {
            return responseBodyM160413a.string();
        }
        return null;
    }

    /* renamed from: q */
    public static void m91500q(final Context context, final List<NoteImage> listEditorImg, final m listener) {
        if (listEditorImg != null && !listEditorImg.isEmpty()) {
            C40496a.m164887c().mo31222a(new d(listEditorImg, context.getApplicationContext())).mo31205b(new c(listener));
        } else if (listener != null) {
            listener.mo29108a("图片列表为空");
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: r */
    public static String m91501r(Context context, NoteImage editorImgData, InterfaceC22771h0 listener) throws IOException {
        boolean z11;
        File file;
        boolean z12;
        String str;
        File file2;
        CloudDiskFile1 cloudDiskFile1;
        String str2;
        CloudDiskFile1 cloudDiskFile12;
        String str3;
        File file3 = new File(editorImgData.getLocalPath());
        if (!file3.isFile()) {
            return editorImgData.getLocalPath();
        }
        m91496m(context, "---ImageUploadUtil----uploadEditorImg2Cloud=====path===" + editorImgData.getLocalPath());
        C40302u c40302uM163653k = C40302u.m163653k(context);
        NoteImage noteImageM163669p = c40302uM163653k.m163669p(editorImgData.getLocalPath());
        editorImgData.setLocalFileTime(file3.lastModified());
        if (noteImageM163669p != null && !TextUtils.isEmpty(noteImageM163669p.getImgUrl()) && noteImageM163669p.getImgUrl().startsWith("http")) {
            if (file3.lastModified() == noteImageM163669p.getLocalFileTime()) {
                editorImgData.setImgUrl(noteImageM163669p.getImgUrl());
                m91496m(context, "---ImageUploadUtil----uploadEditorImg2Cloud=====url===" + editorImgData.getImgUrl());
                return editorImgData.getImgUrl();
            }
            c40302uM163653k.m163656A(editorImgData.getCode());
        }
        if (C22800w.m91530e(file3.getName().toLowerCase())) {
            z11 = false;
        } else {
            File file4 = new File(file3.getPath() + C19747o.f72588d);
            if (file4.isFile()) {
                file3 = file4;
                z11 = false;
            } else {
                C26099e.m106603a(file3, file4);
                if (!file4.isFile()) {
                    m91496m(context, "---ImageUploadUtil----uploadEditorImg2Cloud=====copy failed===");
                    return null;
                }
                file3 = file4;
                z11 = true;
            }
        }
        String strM140625h = C35309e.m140620e().m140625h();
        m91496m(context, "---ImageUploadUtil----uploadEditorImg2Cloud=====token===" + strM140625h);
        if (TextUtils.isEmpty(strM140625h)) {
            if (z11) {
                file3.delete();
            }
            return null;
        }
        String strM91491h = m91491h(file3);
        try {
            String strM135959g = C33627c.m135959g(C21883s.m86628C2(AccountManager.m97946E().m97969F().getPuid(), strM91491h, strM140625h));
            m91496m(context, "---ImageUploadUtil----uploadEditorImg2Cloud=====crc_response===" + strM135959g);
            if (TextUtils.isEmpty(strM135959g)) {
                if (z11) {
                    file3.delete();
                }
                return null;
            }
            JSONObject jSONObject = new JSONObject(strM135959g);
            str = null;
            if (!jSONObject.getBoolean("exist")) {
                File file5 = file3;
                boolean z13 = z11;
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                String strM87153m2 = C21883s.m87153m2();
                try {
                    map.put("file", file5);
                    map2.put("puid", AccountManager.m97946E().m97969F().getPuid());
                    map2.put("_token", strM140625h);
                    String strM91499p = m91499p(strM87153m2, map2, map, listener);
                    m91496m(context, "---ImageUploadUtil----uploadEditorImg2Cloud=====serverResponse===" + strM91499p);
                    JSONObject jSONObject2 = new JSONObject(strM91499p);
                    if (jSONObject2.optBoolean("result") && (cloudDiskFile12 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject2.optJSONObject("data").toString(), CloudDiskFile1.class)) != null && !TextUtils.isEmpty(cloudDiskFile12.getObjectId())) {
                        if (editorImgData.getWidth() <= 0 || editorImgData.getHeight() <= 0) {
                            int[] iArrM91549n = C22802x.m91549n(file5.getPath());
                            editorImgData.setWidth(iArrM91549n[0]);
                            editorImgData.setHeight(iArrM91549n[1]);
                        }
                        if (C33960f.m137137m(cloudDiskFile12.getPreviewUrl())) {
                            str3 = String.format(cloudDiskFile12.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%d&_orientation=1", Integer.valueOf(editorImgData.getWidth()), Integer.valueOf(editorImgData.getHeight()), Long.valueOf(file5.length()));
                            editorImgData.setImgUrl(str3);
                            c40302uM163653k.m163676y(editorImgData);
                        } else {
                            str3 = null;
                        }
                        if (z13) {
                            file5.delete();
                        }
                        return str3;
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (z13) {
                    file5.delete();
                }
                return null;
            }
            try {
                String strM87079h3 = C21883s.m87079h3();
                HashMap map3 = new HashMap();
                z12 = z11;
                try {
                    map3.put("puid", AccountManager.m97946E().m97969F().getPuid());
                    StringBuilder sb2 = new StringBuilder();
                    file2 = file3;
                    try {
                        sb2.append(file2.length());
                        sb2.append("");
                        map3.put("fs", sb2.toString());
                        map3.put("date", System.currentTimeMillis() + "");
                        map3.put("crc", strM91491h);
                        map3.put("fnorigin", file2.getName());
                        map3.put("_token", strM140625h);
                        JSONObject jSONObject3 = new JSONObject(C33627c.m135960h(strM87079h3, map3));
                        if (!jSONObject.getBoolean("result") || (cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(jSONObject3.optString("data"), CloudDiskFile1.class)) == null || TextUtils.isEmpty(cloudDiskFile1.getObjectId())) {
                            if (z12) {
                                file2.delete();
                            }
                            return null;
                        }
                        if (editorImgData.getWidth() <= 0 || editorImgData.getHeight() <= 0) {
                            int[] iArrM91549n2 = C22802x.m91549n(file2.getPath());
                            editorImgData.setWidth(iArrM91549n2[0]);
                            editorImgData.setHeight(iArrM91549n2[1]);
                        }
                        if (C33960f.m137137m(cloudDiskFile1.getPreviewUrl())) {
                            str2 = String.format(cloudDiskFile1.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%d&_orientation=1", Integer.valueOf(editorImgData.getWidth()), Integer.valueOf(editorImgData.getHeight()), Long.valueOf(file2.length()));
                            editorImgData.setImgUrl(str2);
                            c40302uM163653k.m163676y(editorImgData);
                        } else {
                            str2 = null;
                        }
                        if (z12) {
                            file2.delete();
                        }
                        return str2;
                    } catch (Exception e12) {
                        e = e12;
                        file = file2;
                        e.printStackTrace();
                        if (z12) {
                            file.delete();
                        }
                        return str;
                    }
                } catch (Exception e13) {
                    e = e13;
                    file2 = file3;
                }
            } catch (Exception e14) {
                e = e14;
                file2 = file3;
                z12 = z11;
            }
        } catch (Exception e15) {
            e = e15;
            file = file3;
            z12 = z11;
            str = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bb  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m91503t(Context context, File file, MirrorConfig mirror) throws IOException {
        File file2;
        boolean z11;
        int isMirror;
        String strM140625h;
        String str;
        CloudDiskFile1 cloudDiskFile1;
        String str2;
        CloudDiskFile1 cloudDiskFile12;
        String str3;
        if (file == null || !file.isFile()) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        if (C22800w.m91530e(file.getName().toLowerCase())) {
            file2 = file;
        } else {
            file2 = new File(file.getPath() + C19747o.f72588d);
            if (!file2.isFile()) {
                C26099e.m106603a(file, file2);
                if (!file2.isFile()) {
                    m91496m(context, "---ImageUploadUtil----uploadEditorImgFile2Cloud=====copy failed===");
                    return null;
                }
                z11 = true;
            }
            if (mirror == null) {
                isMirror = mirror.getIsMirror();
                C35309e.m140620e().m140628k(isMirror);
                C35309e.m140620e().m140627j(mirror.getFid());
                C35309e.m140620e().m140626i(C2987b.m4497r(mirror.getFid(), isMirror, ""));
            } else {
                isMirror = 0;
            }
            String strM4497r = C2987b.m4497r(mirror != null ? "" : mirror.getFid(), isMirror, "");
            strM140625h = C35309e.m140620e().m140625h();
            m91496m(context, "---ImageUploadUtil----uploadEditorImgFile2Cloud=====token===" + strM140625h);
            if (!TextUtils.isEmpty(strM140625h)) {
                if (z11) {
                    file2.delete();
                }
                return null;
            }
            String strM91491h = m91491h(file2);
            try {
                String strM135959g = C33627c.m135959g(C21883s.m86643D2(strM4497r, AccountManager.m97946E().m97969F().getPuid(), strM91491h, strM140625h));
                m91496m(applicationContext, "---ImageUploadUtil----uploadEditorImgFile2Cloud=====crc_response===" + strM135959g);
                if (TextUtils.isEmpty(strM135959g)) {
                    if (z11) {
                        file2.delete();
                    }
                    return null;
                }
                JSONObject jSONObject = new JSONObject(strM135959g);
                str = null;
                if (!jSONObject.getBoolean("exist")) {
                    HashMap map = new HashMap();
                    HashMap map2 = new HashMap();
                    String strM87168n2 = C21883s.m87168n2(strM4497r);
                    try {
                        map.put("file", file2);
                        map2.put("puid", AccountManager.m97946E().m97969F().getPuid());
                        map2.put("_token", strM140625h);
                        String strM135963k = C33627c.m135963k(strM87168n2, map2, map);
                        m91496m(applicationContext, "---ImageUploadUtil----uploadEditorImgFile2Cloud=====serverResponse===" + strM135963k);
                        JSONObject jSONObject2 = new JSONObject(strM135963k);
                        if (jSONObject2.optBoolean("result") && (cloudDiskFile12 = (CloudDiskFile1) C41243d.m166798a().m107935r(jSONObject2.optJSONObject("data").toString(), CloudDiskFile1.class)) != null && !TextUtils.isEmpty(cloudDiskFile12.getObjectId())) {
                            int[] iArrM91549n = C22802x.m91549n(file2.getPath());
                            int i11 = iArrM91549n[0];
                            int i12 = iArrM91549n[1];
                            if (C33960f.m137137m(cloudDiskFile12.getPreviewUrl())) {
                                str3 = String.format(cloudDiskFile12.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%d&_orientation=1", Integer.valueOf(i11), Integer.valueOf(i12), Long.valueOf(file2.length()));
                            } else {
                                str3 = null;
                            }
                            if (z11) {
                                file2.delete();
                            }
                            return str3;
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (z11) {
                        file2.delete();
                    }
                    return null;
                }
                try {
                    String strM87094i3 = C21883s.m87094i3(strM4497r);
                    HashMap map3 = new HashMap();
                    map3.put("puid", AccountManager.m97946E().m97969F().getPuid());
                    map3.put("fs", file2.length() + "");
                    map3.put("date", System.currentTimeMillis() + "");
                    map3.put("crc", strM91491h);
                    map3.put("fnorigin", file2.getName());
                    map3.put("_token", strM140625h);
                    JSONObject jSONObject3 = new JSONObject(C33627c.m135960h(strM87094i3, map3));
                    if (!jSONObject.getBoolean("result") || (cloudDiskFile1 = (CloudDiskFile1) C0133a.m637b(jSONObject3.optString("data"), CloudDiskFile1.class)) == null || TextUtils.isEmpty(cloudDiskFile1.getObjectId())) {
                        if (z11) {
                            file2.delete();
                        }
                        return null;
                    }
                    int[] iArrM91549n2 = C22802x.m91549n(file2.getPath());
                    int i13 = iArrM91549n2[0];
                    int i14 = iArrM91549n2[1];
                    if (C33960f.m137137m(cloudDiskFile1.getPreviewUrl())) {
                        str2 = String.format(cloudDiskFile1.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%d&_orientation=1", Integer.valueOf(i13), Integer.valueOf(i14), Long.valueOf(file2.length()));
                    } else {
                        str2 = null;
                    }
                    if (z11) {
                        file2.delete();
                    }
                    return str2;
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (!z11) {
                        return str;
                    }
                    file2.delete();
                    return str;
                }
            } catch (Exception e13) {
                e = e13;
                str = null;
            }
        }
        z11 = false;
        if (mirror == null) {
        }
        String strM4497r2 = C2987b.m4497r(mirror != null ? "" : mirror.getFid(), isMirror, "");
        strM140625h = C35309e.m140620e().m140625h();
        m91496m(context, "---ImageUploadUtil----uploadEditorImgFile2Cloud=====token===" + strM140625h);
        if (!TextUtils.isEmpty(strM140625h)) {
        }
    }

    /* renamed from: v */
    public static void m91505v(final Context context, MirrorConfig mirror, final Bitmap bitmap, final m listener) {
        if (bitmap == null) {
            return;
        }
        C40496a.m164887c().mo31222a(new b(bitmap, context, context.getApplicationContext(), mirror)).mo31205b(new a(listener));
    }

    /* renamed from: w */
    public static void m91506w(final Context context, final List<AlbumItem> albumItems, final m listener) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C40496a.m164887c().mo31222a(new g(context.getApplicationContext(), albumItems, arrayList, arrayList2, context)).mo31205b(new f(listener));
    }

    /* renamed from: x */
    public static void m91507x(final Context context, final List<AlbumItem> albumItems, final m listener) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C40496a.m164887c().mo31222a(new i(context.getApplicationContext(), albumItems, arrayList, arrayList2, context)).mo31205b(new h(listener));
    }

    /* renamed from: y */
    public static void m91508y(final Context context, final List<AlbumItem> albumItems, final l listener) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        C40496a.m164887c().mo31222a(new k(context.getApplicationContext(), albumItems, arrayList, arrayList2, context)).mo31205b(new j(listener));
    }

    /* renamed from: i */
    public static List<String> m91492i(Context context, List<NoteImage> listNoteImage, List<String> listUploadUrl) throws InterruptedException {
        C40302u c40302uM163653k = C40302u.m163653k(context);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (NoteImage noteImage : listNoteImage) {
            if (TextUtils.isEmpty(noteImage.getImgUrl())) {
                if (i11 < listUploadUrl.size()) {
                    noteImage.setImgUrl(listUploadUrl.get(i11));
                    arrayList.add(noteImage.getImgUrl());
                    c40302uM163653k.m163659D(noteImage);
                    i11++;
                }
            } else {
                arrayList.add(noteImage.getImgUrl());
            }
        }
        return arrayList;
    }

    /* renamed from: j */
    public static String m91493j(InputStream fis) throws Exception {
        byte[] bArrM91488e = m91488e(fis);
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b11 : bArrM91488e) {
            stringBuffer.append(Integer.toString((b11 & 255) + 256, 16).substring(1));
        }
        return stringBuffer.toString();
    }

    /* renamed from: k */
    public static void m91494k(Context context, List<AlbumItem> listLocalPath, List<NoteImage> listNoteImage, List<String> listNeedUpload) throws Throwable {
        String strM91552q;
        C40302u c40302uM163653k = C40302u.m163653k(context);
        for (AlbumItem albumItem : listLocalPath) {
            if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                String mediaPath = albumItem.getMediaPath();
                if (!TextUtils.isEmpty(mediaPath)) {
                    File file = new File(mediaPath);
                    if (file.isFile()) {
                        if (!albumItem.isUploadOriginal() && file.length() >= 204800) {
                            strM91552q = C22802x.m91543h(mediaPath);
                        } else {
                            strM91552q = C22802x.m91552q(mediaPath);
                        }
                        albumItem.setMediaUrl(strM91552q);
                        NoteImage noteImageM163669p = c40302uM163653k.m163669p(strM91552q);
                        if (noteImageM163669p != null) {
                            listNoteImage.add(noteImageM163669p);
                        } else {
                            NoteImage noteImage = new NoteImage();
                            noteImage.setLocalPath(strM91552q);
                            noteImage.setCode(UUID.randomUUID().toString());
                            c40302uM163653k.m163673v(noteImage);
                            listNoteImage.add(noteImage);
                        }
                    }
                }
            }
        }
        for (NoteImage noteImage2 : listNoteImage) {
            if (TextUtils.isEmpty(noteImage2.getImgUrl())) {
                listNeedUpload.add(noteImage2.getLocalPath());
            }
        }
    }

    /* renamed from: l */
    public static void m91495l(Context context, List<AlbumItem> listLocalUri, List<NoteImage> listNoteImage, List<String> listNeedUpload) throws InterruptedException {
        Uri uriFromFile;
        String strM91531f;
        C40302u c40302uM163653k = C40302u.m163653k(context);
        for (AlbumItem albumItem : listLocalUri) {
            if (albumItem.getMediaType() == AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal()) {
                String mediaPath = albumItem.getMediaPath();
                if (!TextUtils.isEmpty(mediaPath)) {
                    File file = new File(mediaPath);
                    if (file.exists()) {
                        uriFromFile = Uri.fromFile(file);
                    } else {
                        uriFromFile = Uri.parse(mediaPath);
                    }
                    UriFile uriFileMo22838a = UriFile.factory().mo22838a(context, uriFromFile);
                    if (uriFileMo22838a != null) {
                        if (!albumItem.isUploadOriginal() && uriFileMo22838a.length() >= 204800) {
                            strM91531f = C22800w.m91527b(context, uriFileMo22838a);
                        } else {
                            strM91531f = C22800w.m91531f(context, uriFileMo22838a);
                        }
                        if (!TextUtils.isEmpty(strM91531f)) {
                            albumItem.setMediaPath(strM91531f);
                            albumItem.setMediaUrl(strM91531f);
                            NoteImage noteImageM163669p = c40302uM163653k.m163669p(strM91531f);
                            if (noteImageM163669p != null) {
                                listNoteImage.add(noteImageM163669p);
                            } else {
                                NoteImage noteImage = new NoteImage();
                                noteImage.setLocalPath(strM91531f);
                                noteImage.setCode(UUID.randomUUID().toString());
                                c40302uM163653k.m163673v(noteImage);
                                listNoteImage.add(noteImage);
                            }
                        }
                    }
                }
            }
        }
        for (NoteImage noteImage2 : listNoteImage) {
            if (TextUtils.isEmpty(noteImage2.getImgUrl())) {
                listNeedUpload.add(noteImage2.getLocalPath());
            }
        }
    }

    /* renamed from: m */
    public static void m91496m(Context context, String msg) {
        C6335d.m22919d().m23008u().mo22935D(msg);
    }

    /* renamed from: o */
    public static Bitmap m91498o(Bitmap photoBM, int size, int degree) {
        int width = photoBM.getWidth();
        int height = photoBM.getHeight();
        if (height < width) {
            if (height > size) {
                return C26097c.m106593s(photoBM, size, degree);
            }
            return photoBM;
        }
        if (width > size) {
            return C26097c.m106595u(photoBM, size, degree);
        }
        return photoBM;
    }
}
