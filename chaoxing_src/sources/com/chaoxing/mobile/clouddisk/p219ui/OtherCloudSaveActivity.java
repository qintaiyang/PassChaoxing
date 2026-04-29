package com.chaoxing.mobile.clouddisk.p219ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10295a;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10363n;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.UploadParams;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.statistic.YunPanAnalysis;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import io.noties.markwon.image.C34306j;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import nf.C37949f;
import o40.C38092b;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p20.C38875b;
import p20.C38876c;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p878q9.C39258a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class OtherCloudSaveActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: w */
    public static final int f36116w = 22530;

    /* renamed from: x */
    public static final int f36117x = 22788;

    /* renamed from: a */
    public View f36118a;

    /* renamed from: b */
    public ImageView f36119b;

    /* renamed from: c */
    public ImageView f36120c;

    /* renamed from: d */
    public TextView f36121d;

    /* renamed from: e */
    public CToolbar f36122e;

    /* renamed from: f */
    public TextView f36123f;

    /* renamed from: g */
    public TextView f36124g;

    /* renamed from: h */
    public View f36125h;

    /* renamed from: i */
    public View f36126i;

    /* renamed from: j */
    public ProgressBar f36127j;

    /* renamed from: k */
    public TextView f36128k;

    /* renamed from: l */
    public TextView f36129l;

    /* renamed from: m */
    public View f36130m;

    /* renamed from: n */
    public View f36131n;

    /* renamed from: o */
    public View f36132o;

    /* renamed from: p */
    public TextView f36133p;

    /* renamed from: q */
    public TextView f36134q;

    /* renamed from: r */
    public String f36135r;

    /* renamed from: s */
    public CloudDiskFile1 f36136s;

    /* renamed from: t */
    public File f36137t;

    /* renamed from: u */
    public String f36138u;

    /* renamed from: v */
    public CToolbar.InterfaceC8173c f36139v = new C10716f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$a */
    public class C10711a implements C10365p.a {
        public C10711a() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            OtherCloudSaveActivity.this.f36136s = chooseFolder;
            OtherCloudSaveActivity.this.m40853R5(chooseFolder, rootFolder);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$b */
    public class C10712b implements C10400s.g0 {
        public C10712b() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            C6518a.m23606k(OtherCloudSaveActivity.this, "保存成功").m23623s();
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.g0
        /* renamed from: b */
        public void mo39701b(int code, CloudDiskFile1 cloudDiskFile1) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$c */
    public class C10713c implements InterfaceC24110v {
        public C10713c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            OtherCloudSaveActivity.this.m40882I5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$d */
    public class C10714d implements InterfaceC39432g<File> {
        public C10714d() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(File downloadedCloudFile) throws Exception {
            if (downloadedCloudFile == null || C26117w.m106867s(downloadedCloudFile.getAbsolutePath())) {
                return;
            }
            OtherCloudSaveActivity.this.m40878C5(downloadedCloudFile.getAbsolutePath());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$e */
    public class C10715e implements InterfaceC34336c0<File> {

        /* renamed from: a */
        public final /* synthetic */ Uri f36144a;

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<File> emitter) throws Exception {
            File file;
            InputStream inputStreamOpenInputStream;
            File file2 = null;
            try {
                try {
                    Cursor cursorQuery = OtherCloudSaveActivity.this.getContentResolver().query(this.f36144a, null, null, null, null);
                    try {
                        int columnIndex = cursorQuery.getColumnIndex("_display_name");
                        cursorQuery.getColumnIndex("_size");
                        cursorQuery.moveToFirst();
                        String string = cursorQuery.getString(columnIndex);
                        C6335d.m22917b().m22960c("third_content_file_name_" + string);
                        inputStreamOpenInputStream = OtherCloudSaveActivity.this.getContentResolver().openInputStream(this.f36144a);
                        File directory = C39258a.m159705g(OtherCloudSaveActivity.this, C39258a.f142641e, new String[0]).getDirectory();
                        if (!directory.exists()) {
                            directory.mkdirs();
                        }
                        file = new File(directory, string);
                    } catch (Throwable th2) {
                        th = th2;
                        file = null;
                    }
                    try {
                        if (file.exists()) {
                            file.delete();
                        }
                        InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(C38239s0.m157779n(file));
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
                            } finally {
                            }
                        } finally {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        Throwable th4 = th;
                        if (cursorQuery == null) {
                            throw th4;
                        }
                        try {
                            cursorQuery.close();
                            throw th4;
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                            throw th4;
                        }
                    }
                } catch (Exception e11) {
                    e = e11;
                    file2 = file;
                    e.printStackTrace();
                    file = file2;
                    emitter.onNext(file);
                    emitter.onComplete();
                }
            } catch (Exception e12) {
                e = e12;
                e.printStackTrace();
                file = file2;
                emitter.onNext(file);
                emitter.onComplete();
            }
            emitter.onNext(file);
            emitter.onComplete();
        }

        public C10715e(final Uri val$uri) {
            this.f36144a = val$uri;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$f */
    public class C10716f implements CToolbar.InterfaceC8173c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$f$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() throws IOException {
                OtherCloudSaveActivity.this.m40877A5();
            }
        }

        public C10716f() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == OtherCloudSaveActivity.this.f36122e.getLeftAction()) {
                OtherCloudSaveActivity.this.onBackPressed();
            } else if (actionView == OtherCloudSaveActivity.this.f36122e.getRightAction()) {
                AccountManager.m97946E().m98008Y0(OtherCloudSaveActivity.this, new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$g */
    public class C10717g implements InterfaceC24110v {
        public C10717g() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            OtherCloudSaveActivity.this.m40885L5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$h */
    public class DialogInterfaceOnClickListenerC10718h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10718h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            OtherCloudSaveActivity.this.m40891W5();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$i */
    public class C10719i implements Observer<C32518b<FileCrcResponse>> {
        public C10719i() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<FileCrcResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                OtherCloudSaveActivity.this.f36125h.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                OtherCloudSaveActivity.this.f36125h.setVisibility(8);
                FileCrcResponse fileCrcResponse = apiResponse.f125855c;
                if (fileCrcResponse == null || !fileCrcResponse.isExist()) {
                    OtherCloudSaveActivity.this.m40890V5();
                    return;
                }
                CloudObject data = apiResponse.f125855c.getData();
                if (data != null) {
                    OtherCloudSaveActivity.this.m40879E5(data);
                    return;
                } else {
                    OtherCloudSaveActivity.this.m40890V5();
                    return;
                }
            }
            if (apiResponse.m132373d()) {
                OtherCloudSaveActivity.this.f36125h.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$j */
    public class C10720j implements Observer<C32518b<CloudUploadResponse>> {
        public C10720j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            CloudUploadResponse cloudUploadResponse;
            if (apiResponse.m132376g() && (cloudUploadResponse = apiResponse.f125855c) != null) {
                OtherCloudSaveActivity.this.m40883J5(cloudUploadResponse);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$k */
    public class C10721k implements C10400s.i0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.OtherCloudSaveActivity$k$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                OtherCloudSaveActivity.this.f36126i.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C10721k() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.g0
        /* renamed from: b */
        public void mo39701b(int code, CloudDiskFile1 cloudDiskFile1) {
            if (OtherCloudSaveActivity.this.isFinishing() || cloudDiskFile1 == null) {
                return;
            }
            OtherCloudSaveActivity.this.f36130m.setVisibility(8);
            OtherCloudSaveActivity.this.f36132o.setVisibility(8);
            OtherCloudSaveActivity.this.f36131n.setVisibility(0);
            OtherCloudSaveActivity.this.f36126i.postDelayed(new a(), 1000L);
            OtherCloudSaveActivity.this.m40887P5(false);
            OtherCloudSaveActivity.this.f36138u = cloudDiskFile1.getObjectId();
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.i0
        public void onProgress(long upload, long total) {
            if (OtherCloudSaveActivity.this.isFinishing()) {
                return;
            }
            OtherCloudSaveActivity.this.f36127j.setMax((int) total);
            OtherCloudSaveActivity.this.f36127j.setProgress((int) upload);
            int i11 = (int) (((upload * 1.0d) / total) * 100.0d);
            OtherCloudSaveActivity.this.f36129l.setText(i11 + C34306j.f129810a);
            if (i11 == 100) {
                OtherCloudSaveActivity.this.f36128k.setVisibility(8);
                OtherCloudSaveActivity.this.f36134q.setText("正在转码");
            } else {
                OtherCloudSaveActivity.this.f36128k.setVisibility(0);
                OtherCloudSaveActivity.this.f36134q.setText("正在上传");
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.i0
        public void onStart() {
            if (OtherCloudSaveActivity.this.isFinishing()) {
                return;
            }
            OtherCloudSaveActivity.this.f36126i.setVisibility(0);
            OtherCloudSaveActivity.this.f36130m.setVisibility(0);
            OtherCloudSaveActivity.this.f36132o.setVisibility(8);
            OtherCloudSaveActivity.this.f36131n.setVisibility(8);
            OtherCloudSaveActivity.this.f36127j.setProgress(0);
            OtherCloudSaveActivity.this.f36129l.setText("");
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
        }
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f36122e = cToolbar;
        cToolbar.setOnActionClickListener(this.f36139v);
        this.f36118a = findViewById(C8207R.id.ll_content);
        this.f36119b = (ImageView) findViewById(C8207R.id.iv_image);
        this.f36120c = (ImageView) findViewById(C8207R.id.iv_icon);
        this.f36121d = (TextView) findViewById(C8207R.id.tv_name);
        TextView textView = (TextView) findViewById(C8207R.id.btn_save);
        this.f36123f = textView;
        textView.setOnClickListener(this);
        this.f36122e.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.mipmap.public_ic_share_blue_24dp, 0, 0, 0);
        this.f36122e.getRightAction().setVisibility(0);
        TextView textView2 = (TextView) findViewById(C8207R.id.btn_open);
        this.f36124g = textView2;
        textView2.setOnClickListener(this);
        View viewFindViewById = findViewById(C8207R.id.loading_transparent);
        this.f36125h = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.upload_view);
        this.f36126i = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f36127j = (ProgressBar) this.f36126i.findViewById(C8207R.id.progress_bar);
        TextView textView3 = (TextView) this.f36126i.findViewById(C8207R.id.btn_close);
        this.f36128k = textView3;
        textView3.setOnClickListener(this);
        this.f36129l = (TextView) this.f36126i.findViewById(C8207R.id.tv_progress);
        this.f36130m = this.f36126i.findViewById(C8207R.id.rl_upload);
        this.f36131n = this.f36126i.findViewById(C8207R.id.rl_upload_success);
        this.f36132o = this.f36126i.findViewById(C8207R.id.rl_upload_fail);
        TextView textView4 = (TextView) this.f36126i.findViewById(C8207R.id.tv_fail_reload);
        this.f36133p = textView4;
        textView4.setText("上传失败");
        this.f36134q = (TextView) this.f36126i.findViewById(C8207R.id.tv_upload);
        m40887P5(true);
    }

    /* renamed from: C5 */
    public final void m40878C5(final String path) {
        new C38876c(this).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.clouddisk.ui.y
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) {
                OtherCloudSaveActivity.m40854T4(this.f36319a, path, (C38875b) obj);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: G5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m40880G5() throws IOException {
        String strM39293b;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(this.f36137t);
            strM39293b = C10295a.m39293b(fileInputStream);
        } catch (Exception e11) {
            e = e11;
            strM39293b = "";
        }
        try {
            fileInputStream.close();
        } catch (Exception e12) {
            e = e12;
            e.printStackTrace();
            if (!C26117w.m106865q(strM39293b)) {
            }
        }
        return !C26117w.m106865q(strM39293b) ? "" : strM39293b;
    }

    /* renamed from: H5 */
    public final void m40881H5(Uri uri) throws Exception {
        AbstractC34882z.create(new C10715e(uri)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new C10714d());
    }

    /* renamed from: K5 */
    public final void m40884K5(String path) {
        this.f36135r = path;
        if (C26117w.m106867s(path)) {
            finish();
            return;
        }
        File file = new File(this.f36135r);
        this.f36137t = file;
        if (!file.exists()) {
            finish();
            return;
        }
        String name = this.f36137t.getName();
        this.f36122e.getTitleView().setText(name);
        this.f36121d.setText(name);
        String strM41368e = C10849w.m41368e(this.f36137t.getAbsolutePath());
        if (C26117w.m106852d(strM41368e, C10849w.m41372i(strM41368e))) {
            this.f36119b.setVisibility(0);
            this.f36120c.setVisibility(8);
            this.f36119b.setImageBitmap(ThumbnailUtils.extractThumbnail(ThumbnailUtils.createVideoThumbnail(this.f36137t.getAbsolutePath(), 3), 200, 200, 2));
        } else if (C26117w.m106852d(strM41368e, C10849w.m41370g(strM41368e))) {
            this.f36119b.setVisibility(8);
            this.f36120c.setVisibility(0);
            C26119y.m106940p(this, this.f36137t.getAbsolutePath(), this.f36120c);
        } else {
            int iM39446G = C10355f0.m39446G(this, this.f36137t);
            this.f36119b.setVisibility(8);
            this.f36120c.setVisibility(0);
            this.f36120c.setImageResource(iM39446G);
        }
        if (C26117w.m106852d(strM41368e, C10849w.m41371h(this.f36137t.getAbsolutePath()))) {
            this.f36124g.setVisibility(0);
        } else {
            this.f36124g.setVisibility(8);
        }
    }

    /* renamed from: L5 */
    public final void m40885L5() {
        C10365p.m39541a(this, new C10711a());
    }

    /* renamed from: O5 */
    public final void m40886O5() {
        File file = this.f36137t;
        if (file == null || !file.exists()) {
            return;
        }
        String name = this.f36137t.getName();
        String strSubstring = name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
        YunPanAnalysis yunPanAnalysis = new YunPanAnalysis();
        yunPanAnalysis.setObjectId(this.f36138u);
        C10355f0.m39443E0(this, this.f36137t.getAbsolutePath(), strSubstring, yunPanAnalysis);
    }

    /* renamed from: P5 */
    public final void m40887P5(boolean enable) {
        this.f36123f.setEnabled(enable);
        if (enable) {
            this.f36123f.setText(getString(C8207R.string.save_to_cloud));
            this.f36123f.setBackgroundResource(C8207R.drawable.cloud_file_btn_save);
        } else {
            this.f36123f.setText("已保存到云盘");
            this.f36123f.setBackgroundResource(C8207R.drawable.cloud_file_btn_saved);
        }
    }

    /* renamed from: T5 */
    public final void m40888T5(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
        File file = this.f36137t;
        if (file == null || !file.exists()) {
            return;
        }
        this.f36136s.getResid();
        C10400s.m39658n(this).m39687z(this, Uri.fromFile(this.f36137t), chooseFolder, rootFolder, new C10721k());
    }

    /* renamed from: U5 */
    public final void m40889U5(ArrayList<CloudDiskFile1> upList) {
        if (upList == null || upList.isEmpty()) {
            return;
        }
        CloudDiskFile1 cloudDiskFile1 = upList.get(0);
        try {
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(18);
            if (!C26117w.m106865q(cloudDiskFile1.getObjectId())) {
                String parentPath = cloudDiskFile1.getParentPath();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("objectId", cloudDiskFile1.getObjectId());
                if (C26117w.m106865q(parentPath) || !parentPath.contains("objectId")) {
                    cloudDiskFile1.setParentPath(jSONObject.toString());
                }
            }
            sourceData.setCloudDiskFile(cloudDiskFile1);
            sourceData.setUser(AccountManager.m97946E().m97969F());
            C13449m.m51823M(this, sourceData);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: V5 */
    public final void m40890V5() {
        try {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.setTitle(getString(C25727R.string.prompt));
            customerDialog.m24858C(getString(C8207R.string.transfer_need_upload_file));
            customerDialog.m24869N(getString(C8207R.string.btn_ok), new DialogInterfaceOnClickListenerC10718h());
            customerDialog.m24864I(getString(C8207R.string.btn_no), null);
            customerDialog.show();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: W5 */
    public final void m40891W5() {
        if (C26117w.m106867s(this.f36135r)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Uri.fromFile(new File(this.f36135r)));
        UploadParams uploadParams = new UploadParams();
        uploadParams.setDestination("/Upload-Files");
        uploadParams.setMode(2);
        startActivityForResult(C10363n.m39540a(this, arrayList, uploadParams), f36116w);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        View view = this.f36126i;
        if (view == null || view.getVisibility() != 0) {
            super.onBackPressed();
        } else {
            m40892z5();
            this.f36126i.setVisibility(8);
        }
    }

    /* renamed from: F5 */
    private void m40852F5() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m98008Y0(this, new C10713c());
        } else {
            m40882I5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R5 */
    public void m40853R5(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
        C10400s.m39658n(this).m39687z(this, Uri.fromFile(this.f36137t), chooseFolder, rootFolder, new C10712b());
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m40854T4(OtherCloudSaveActivity otherCloudSaveActivity, String str, C38875b c38875b) {
        otherCloudSaveActivity.getClass();
        if (c38875b.f141759b) {
            otherCloudSaveActivity.m40884K5(str);
        } else {
            C6518a.m23605j(otherCloudSaveActivity, C8207R.string.public_permission_external_storage_failed).m23623s();
            otherCloudSaveActivity.finish();
        }
    }

    /* renamed from: A5 */
    public final void m40877A5() throws IOException {
        C37949f.m156301f().m156302b(m40880G5()).observe(this, new C10719i());
    }

    /* renamed from: E5 */
    public final void m40879E5(CloudObject object) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140545Z(AccountManager.m97946E().m97969F().getPuid(), this.f36137t.length(), this.f36137t.getName(), System.currentTimeMillis(), object.getCrc()).observe(this, new C10720j());
    }

    /* renamed from: I5 */
    public final void m40882I5() {
        if (getIntent() == null) {
            finish();
            return;
        }
        Uri uri = (Uri) getIntent().getParcelableExtra("uri");
        C6335d.m22917b().m22960c("third_uri_" + uri);
        if (uri != null) {
            String scheme = uri.getScheme();
            if (C26117w.m106852d(scheme, "file")) {
                String path = uri.getPath();
                C6335d.m22917b().m22960c("third_path_" + path);
                m40878C5(path);
                return;
            }
            if (C26117w.m106852d(scheme, "content")) {
                try {
                    C6335d.m22917b().m22960c("third_content_uri");
                    m40881H5(uri);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: J5 */
    public final void m40883J5(CloudUploadResponse data) {
        if (data.getResult()) {
            CloudDiskFile1 data2 = data.getData();
            ArrayList<CloudDiskFile1> arrayList = new ArrayList<>();
            arrayList.add(data2);
            m40889U5(arrayList);
            this.f36138u = data2.getObjectId();
            return;
        }
        C6518a.m23606k(this, "上传文件失败了").m23623s();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 22530 && resultCode == -1 && data != null) {
            m40889U5(data.getParcelableArrayListExtra("data"));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.btn_save) {
            AccountManager.m97946E().m98008Y0(this, new C10717g());
        } else if (id2 == C8207R.id.btn_open) {
            m40886O5();
        } else if (id2 == C8207R.id.btn_close) {
            m40892z5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_other_cloud_save);
        initView();
        m40852F5();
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
        if (C26117w.m106867s(this.f36135r)) {
            finish();
            NBSAppInstrumentation.activityRestartEndIns();
        } else {
            NBSAppInstrumentation.activityRestartEndIns();
        }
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

    /* renamed from: z5 */
    public final void m40892z5() {
        C10400s.m39658n(this).m39669g();
        this.f36126i.setVisibility(8);
    }
}
