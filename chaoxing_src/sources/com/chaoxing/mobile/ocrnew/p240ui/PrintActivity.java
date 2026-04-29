package com.chaoxing.mobile.ocrnew.p240ui;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.print.PrintManager;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10362m;
import com.chaoxing.mobile.clouddisk.bean.CloudDetailsResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.ocrnew.p240ui.PrintActivity;
import com.chaoxing.mobile.ocrnew.p240ui.ViewOnClickListenerC19770a;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.InterfaceC28851d;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import de.C32518b;
import de.C32522f;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import lk.C37472a;
import okhttp3.ResponseBody;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.apache.http.HttpHeaders;
import p047bk.C2987b;
import p559ez.C32918c;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PrintActivity extends BaseActivity {

    /* renamed from: f */
    public static final String f72687f = "PrintActivity";

    /* renamed from: g */
    public static final int f72688g = 65353;

    /* renamed from: h */
    public static final int f72689h = 62242;

    /* renamed from: i */
    public static final int f72690i = 1;

    /* renamed from: j */
    public static final String[] f72691j = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* renamed from: a */
    public CToolbar f72692a;

    /* renamed from: b */
    public CloudDiskFile1 f72693b;

    /* renamed from: c */
    public Activity f72694c;

    /* renamed from: d */
    public TextView f72695d;

    /* renamed from: e */
    public final CToolbar.InterfaceC8173c f72696e = new C19763a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.ui.PrintActivity$a */
    public class C19763a implements CToolbar.InterfaceC8173c {
        public C19763a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == PrintActivity.this.f72692a.getLeftAction()) {
                PrintActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.ui.PrintActivity$b */
    public class C19764b implements ViewOnClickListenerC19770a.a {
        public C19764b() {
        }

        @Override // com.chaoxing.mobile.ocrnew.p240ui.ViewOnClickListenerC19770a.a
        /* renamed from: c */
        public void mo77878c() {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("application/pdf");
            intent.addCategory("android.intent.category.OPENABLE");
            PrintActivity.this.startActivityForResult(intent, 65353);
        }

        @Override // com.chaoxing.mobile.ocrnew.p240ui.ViewOnClickListenerC19770a.a
        /* renamed from: b */
        public void mo77877b() {
            AlbumSelector.m27593c().m27601d(0).m27604g(20).m27602e(20).m27605h(true).m27603f(new ArrayList()).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(PrintActivity.this, 62242);
        }

        @Override // com.chaoxing.mobile.ocrnew.p240ui.ViewOnClickListenerC19770a.a
        /* renamed from: d */
        public void mo77879d() {
            if (!AccountManager.m97946E().m98012c0()) {
                PrintActivity.this.m77864s5();
            } else {
                AccountManager.m97946E().m97988O0();
            }
        }

        @Override // com.chaoxing.mobile.ocrnew.p240ui.ViewOnClickListenerC19770a.a
        /* renamed from: a */
        public void mo77876a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.ui.PrintActivity$c */
    public class C19765c implements PopupWindow.OnDismissListener {
        public C19765c() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C8104e.m30969l().m30986t()) {
                C8163b.m31316i(PrintActivity.this.getWindow(), C8104e.m30969l().m30982p(), -1, true);
            } else {
                C8163b.m31317j(PrintActivity.this.getWindow(), -1, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.ui.PrintActivity$d */
    public class C19766d implements Observer<Object> {
        public C19766d() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object object) {
            if (object == null || !(object instanceof CloudDiskFile1)) {
                return;
            }
            PrintActivity.this.f72693b = (CloudDiskFile1) object;
            if (C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid()) || !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), PrintActivity.this.f72693b.getPuid()) || C26117w.m106865q(PrintActivity.this.f72693b.getResid())) {
                return;
            }
            PrintActivity.this.m77863l5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.ui.PrintActivity$e */
    public class C19767e implements Observer<C32518b<CloudDetailsResponse>> {
        public C19767e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDetailsResponse> apiResponse) {
            if (apiResponse.m132376g()) {
                PrintActivity.this.m77865t5(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.ui.PrintActivity$f */
    public class C19768f extends AbstractC33340c<CloudDetailsResponse> {
        public C19768f() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDetailsResponse mo879a(ResponseBody responseBody) throws IOException {
            return PrintActivity.this.m77867v5(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.ocrnew.ui.PrintActivity$g */
    public class C19769g implements InterfaceC28851d {

        /* renamed from: a */
        public final /* synthetic */ File f72703a;

        public C19769g(final File val$file) {
            this.f72703a = val$file;
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchProgress(@NonNull C28854g task, int blockIndex, long increaseBytes) {
            PrintActivity.this.f72695d.setVisibility(0);
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskEnd(@NonNull C28854g task, @NonNull EndCause cause, @Nullable Exception realCause) {
            String str;
            if (cause == EndCause.COMPLETED) {
                File file = this.f72703a;
                if (file == null || !file.exists()) {
                    return;
                }
                PrintActivity.this.f72695d.setVisibility(8);
                PrintActivity.this.m77873w5(this.f72703a.getPath(), null);
                return;
            }
            if (cause == EndCause.ERROR) {
                AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
                if (("---downLoadNewEditor--realCause==" + realCause) == null) {
                    str = "";
                } else {
                    str = realCause + "---cause==" + cause;
                }
                abstractC6346oM23008u.mo22909i(PrintActivity.f72687f, str);
            }
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskStart(@NonNull C28854g task) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialStart(@NonNull C28854g task, @NonNull Map<String, List<String>> requestHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBreakpoint(@NonNull C28854g task, @NonNull C32918c info) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectStart(@NonNull C28854g task, int blockIndex, @NonNull Map<String, List<String>> requestHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectTrialEnd(@NonNull C28854g task, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void downloadFromBeginning(@NonNull C28854g task, @NonNull C32918c info, @NonNull ResumeFailedCause cause) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchEnd(@NonNull C28854g task, int blockIndex, long contentLength) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void fetchStart(@NonNull C28854g task, int blockIndex, long contentLength) {
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void connectEnd(@NonNull C28854g task, int blockIndex, int responseCode, @NonNull Map<String, List<String>> responseHeaderFields) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095 A[Catch: Exception -> 0x0092, PHI: r3 r4
  0x0095: PHI (r3v5 java.io.FileOutputStream) = (r3v4 java.io.FileOutputStream), (r3v18 java.io.FileOutputStream), (r3v18 java.io.FileOutputStream) binds: [B:71:0x00d7, B:33:0x008c, B:34:0x008e] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r4v4 ??) = (r4v2 ??), (r4v10 ??), (r4v10 ??) binds: [B:71:0x00d7, B:33:0x008c, B:34:0x008e] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #8 {Exception -> 0x0092, blocks: (B:32:0x0089, B:34:0x008e, B:37:0x0095, B:68:0x00cf, B:70:0x00d4), top: B:102:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf A[Catch: Exception -> 0x0092, TRY_ENTER, TryCatch #8 {Exception -> 0x0092, blocks: (B:32:0x0089, B:34:0x008e, B:37:0x0095, B:68:0x00cf, B:70:0x00d4), top: B:102:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d4 A[Catch: Exception -> 0x0092, TRY_LEAVE, TryCatch #8 {Exception -> 0x0092, blocks: (B:32:0x0089, B:34:0x008e, B:37:0x0095, B:68:0x00cf, B:70:0x00d4), top: B:102:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00dc A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f2 A[Catch: Exception -> 0x00ee, TryCatch #2 {Exception -> 0x00ee, blocks: (B:80:0x00ea, B:84:0x00f2, B:86:0x00f7), top: B:92:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7 A[Catch: Exception -> 0x00ee, TRY_LEAVE, TryCatch #2 {Exception -> 0x00ee, blocks: (B:80:0x00ea, B:84:0x00f2, B:86:0x00f7), top: B:92:0x00ea }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* renamed from: n5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m77871n5(Uri uri) throws Throwable {
        Throwable th2;
        InputStream inputStreamOpenInputStream;
        FileOutputStream fileOutputStream;
        ?? file;
        Throwable th3;
        Cursor cursor = null;
        try {
            try {
                Cursor cursorQuery = this.f72694c.getContentResolver().query(uri, null, null, null, null);
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_display_name");
                    cursorQuery.getColumnIndex("_size");
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(columnIndex);
                    inputStreamOpenInputStream = this.f72694c.getContentResolver().openInputStream(uri);
                    try {
                        try {
                            File directory = C39258a.m159705g(this.f72694c, C39258a.f142641e, new String[0]).getDirectory();
                            if (!directory.exists()) {
                                directory.mkdirs();
                            }
                            file = new File(directory, string);
                            try {
                                if (file.exists()) {
                                    file.delete();
                                }
                                fileOutputStream = new FileOutputStream((File) file);
                            } catch (Exception e11) {
                                e = e11;
                                fileOutputStream = null;
                            }
                        } catch (Exception e12) {
                            e = e12;
                            fileOutputStream = null;
                            file = fileOutputStream;
                            cursor = cursorQuery;
                            file = file;
                            try {
                                e.printStackTrace();
                                if (cursor != null) {
                                    cursor.close();
                                }
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                if (file == 0) {
                                }
                            } catch (Throwable th4) {
                                th3 = th4;
                                th2 = th3;
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                        throw th2;
                                    }
                                }
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                                if (fileOutputStream == null) {
                                    throw th2;
                                }
                                fileOutputStream.close();
                                throw th2;
                            }
                        }
                    } catch (Throwable th5) {
                        th3 = th5;
                        fileOutputStream = null;
                    }
                    try {
                        InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157781p(fileOutputStream));
                        try {
                            InterfaceC38198g1 interfaceC38198g1M157786u = C38239s0.m157786u(inputStreamOpenInputStream);
                            try {
                                interfaceC38226mM157769d.mo157239X(interfaceC38198g1M157786u);
                                interfaceC38226mM157769d.flush();
                                if (interfaceC38198g1M157786u != null) {
                                    interfaceC38198g1M157786u.close();
                                }
                                interfaceC38226mM157769d.close();
                                cursorQuery.close();
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Exception e14) {
                        e = e14;
                        cursor = cursorQuery;
                        file = file;
                        e.printStackTrace();
                        if (cursor != null) {
                        }
                        if (inputStreamOpenInputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        if (file == 0) {
                        }
                    } catch (Throwable th6) {
                        th3 = th6;
                        cursor = cursorQuery;
                        th2 = th3;
                        if (cursor != null) {
                        }
                        if (inputStreamOpenInputStream != null) {
                        }
                        if (fileOutputStream == null) {
                        }
                    }
                } catch (Exception e15) {
                    e = e15;
                    inputStreamOpenInputStream = null;
                    fileOutputStream = null;
                } catch (Throwable th7) {
                    th3 = th7;
                    inputStreamOpenInputStream = null;
                    fileOutputStream = null;
                }
            } catch (Exception e16) {
                e16.printStackTrace();
            }
        } catch (Exception e17) {
            e = e17;
            inputStreamOpenInputStream = null;
            fileOutputStream = null;
            file = 0;
        } catch (Throwable th8) {
            th2 = th8;
            inputStreamOpenInputStream = null;
            fileOutputStream = null;
            if (cursor != null) {
            }
            if (inputStreamOpenInputStream != null) {
            }
            if (fileOutputStream == null) {
            }
        }
        fileOutputStream.close();
        return file == 0 ? "" : file.getAbsolutePath();
    }

    private void initView() {
        this.f72695d = (TextView) findViewById(C8207R.id.tvTip);
        ImageView imageView = (ImageView) findViewById(C8207R.id.select);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f72692a = cToolbar;
        cToolbar.getLeftAction().setContentDescription(getString(C8207R.string.accessibility_back_content_description));
        this.f72692a.setTitle(getResources().getString(C8207R.string.ocr_documents_printing));
        this.f72692a.setOnActionClickListener(this.f72696e);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: nk.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PrintActivity.m77853T4(this.f140334a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s5 */
    public void m77864s5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("pdf");
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setChooseResource(0);
        cloudSelectRules.setMaxCount(1);
        cloudSelectRules.setSupportExp(new ArrayList());
        cloudSelectRules.setSubscribeSupportExp(new ArrayList());
        cloudSelectRules.setSubscribeCloudSupportExp(arrayList);
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39765i(this, cloudSelectRules).observe(this, new C19766d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m77865t5(C32518b<CloudDetailsResponse> data) {
        CloudDetailsResponse cloudDetailsResponse = data.f125855c;
        if (cloudDetailsResponse == null) {
            C6518a.m23606k(this, "未获取到下载地址，请稍后再试[1002]").m23623s();
            return;
        }
        if (!cloudDetailsResponse.getResult()) {
            C6518a.m23606k(this, C33960f.m137137m(data.f125855c.getMsg()) ? data.f125855c.getMsg() : "未获取到下载地址，请稍后再试[1001]").m23623s();
            return;
        }
        CloudDiskFile1 data2 = data.f125855c.getData();
        if (data2 != null) {
            this.f72693b.setDownUrl(data2.getDownUrl());
            m77875y5();
        }
    }

    /* renamed from: u5 */
    public static void m77866u5(Context context) {
        context.startActivity(new Intent(context, (Class<?>) PrintActivity.class));
    }

    /* renamed from: j5 */
    public final Map<String, List<String>> m77870j5(File parentPath, String downFileName) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(C32522f.m132401h());
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(C32522f.m132397d());
        map.put("User-Agent", arrayList);
        map.put(HttpHeaders.ACCEPT_LANGUAGE, arrayList2);
        long jM77872q5 = m77872q5(parentPath, downFileName);
        if (jM77872q5 > 0) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add("bytes=" + jM77872q5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            map.put("rang", arrayList3);
        }
        return map;
    }

    /* renamed from: q5 */
    public final long m77872q5(File parentPath, String downFileName) {
        File file = new File(parentPath, downFileName);
        if (file.exists()) {
            return file.length();
        }
        return -1L;
    }

    /* renamed from: w5 */
    public final void m77873w5(String filePath, List<Bitmap> photoUris) {
        ((PrintManager) getSystemService("print")).print("MyPrintJob", new C37472a(this, filePath, photoUris), null);
    }

    /* renamed from: x5 */
    public final void m77874x5() {
        ViewOnClickListenerC19770a viewOnClickListenerC19770a = new ViewOnClickListenerC19770a(this);
        ViewOnClickListenerC19770a.m77885a(new C19764b());
        viewOnClickListenerC19770a.setOnDismissListener(new C19765c());
        viewOnClickListenerC19770a.showAtLocation(this.f72692a, 80, 0, 0);
        if (C8104e.m30969l().m30986t()) {
            C8163b.m31316i(getWindow(), C8104e.m30969l().m30982p(), -1, true);
        } else {
            C8163b.m31317j(getWindow(), -2137417319, true);
        }
    }

    /* renamed from: y5 */
    public void m77875y5() {
        if (ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(this, f72691j, 1);
        } else {
            m77868h5(this.f72694c, this.f72693b);
        }
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m77853T4(PrintActivity printActivity, View view) {
        printActivity.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        printActivity.m77874x5();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l5 */
    public void m77863l5() {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f72693b.getFid(), this.f72693b.getIsMirror(), this.f72693b.getMirrorConfig())).m135176k(new C19768f()).m135168c(C2987b.m4497r(this.f72693b.getFid(), this.f72693b.getIsMirror(), this.f72693b.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140558d1(this.f72693b.getPuid(), this.f72693b.getResid()).observe(this, new C19767e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public CloudDetailsResponse m77867v5(String raw) {
        if (C26117w.m106865q(raw)) {
            return null;
        }
        CloudDetailsResponse cloudDetailsResponse = (CloudDetailsResponse) C0133a.m637b(raw, CloudDetailsResponse.class);
        if (cloudDetailsResponse != null && cloudDetailsResponse.getResult()) {
            CloudDiskFile1 data = cloudDetailsResponse.getData();
            if (data != null && data.getDuration() > 0) {
                this.f72693b.setDuration(data.getDuration());
            }
            this.f72693b.setDownUrl(cloudDetailsResponse.getUrl());
            cloudDetailsResponse.setData(this.f72693b);
        }
        return cloudDetailsResponse;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h5 */
    public final void m77868h5(Context context, CloudDiskFile1 cloudFile) {
        File directory = C10362m.m39539b(context, cloudFile.getObjectId()).getDirectory();
        String name = cloudFile.getName();
        if (!directory.exists()) {
            directory.mkdirs();
            name = new File(directory, cloudFile.getName()).getName();
        }
        File fileM77869i5 = m77869i5(directory);
        if (!C26117w.m106867s(name)) {
            File file = new File(directory.getPath() + "/" + cloudFile.getName());
            if (file.exists()) {
                m77873w5(file.getPath(), null);
                return;
            }
            C28854g c28854gM115306b = new C28854g.a(cloudFile.getDownUrl(), fileM77869i5).m115309e(name).m115312h(m77870j5(fileM77869i5, name)).m115313i(30).m115314j(false).m115308d(1).m115306b();
            c28854gM115306b.m115288d0(cloudFile.getObjectId());
            c28854gM115306b.m115295p(new C19769g(file));
        }
    }

    /* renamed from: i5 */
    public final File m77869i5(File parentFile) {
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        return parentFile;
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws Throwable {
        String strM77871n5;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 62242) {
            if (data != null && resultCode == -1) {
                List<Uri> selectedList = AlbumSelector.m27595e(data).getSelectedList();
                ArrayList arrayList = new ArrayList();
                if (!selectedList.isEmpty()) {
                    Iterator<Uri> it = selectedList.iterator();
                    while (it.hasNext()) {
                        try {
                            arrayList.add(NBSBitmapFactoryInstrumentation.decodeFileDescriptor(getContentResolver().openFileDescriptor(it.next(), "r").getFileDescriptor()));
                        } catch (FileNotFoundException e11) {
                            e11.printStackTrace();
                        }
                    }
                    m77873w5(null, arrayList);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65353 && resultCode == -1 && data != null) {
            Uri data2 = data.getData();
            if (data2.toString().startsWith(CommonUtility.PREFIX_URI)) {
                try {
                    strM77871n5 = m77871n5(data2);
                } catch (Exception e12) {
                    e12.printStackTrace();
                    strM77871n5 = "";
                }
            } else {
                strM77871n5 = data2.getPath();
            }
            if (!strM77871n5.endsWith(BookFormat.FORMAT_PDF)) {
                Activity activity = this.f72694c;
                C6518a.m23606k(activity, activity.getResources().getString(C8207R.string.ocr_the_format_is_not_support)).m23623s();
            } else {
                m77873w5(strM77871n5, null);
            }
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_print);
        this.f72694c = this;
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
