package com.chaoxing.mobile.clouddisk.p219ui;

import ae.C0133a;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookshelfHelper;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.document.Book;
import com.chaoxing.libhtmleditor.bean.CreatePptActiveResponse;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.clouddisk.C10350d;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10362m;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10382r;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.CloudVideoObject;
import com.chaoxing.mobile.clouddisk.QuestionInfo;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudCopyRightResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDetailsResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudDownloadAuditResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudFolderShareResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudMediaResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudThirdDataResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudUserAuthResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudZipResponse;
import com.chaoxing.mobile.clouddisk.bean.DownCloudData;
import com.chaoxing.mobile.clouddisk.bean.IllegalParams;
import com.chaoxing.mobile.clouddisk.bean.PPTClassResponseResult;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.statistic.YunPanAnalysis;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.controllerpanel.C24774e;
import com.chaoxing.study.screencast.controllerpanel.MediaData;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import nf.C37949f;
import o40.C38092b;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p011aa.C0117a;
import p047bk.C2987b;
import p1063wv.C41243d;
import p716kf.C35305a;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p741lf.C37452a;
import p741lf.C37453b;
import p741lf.InterfaceC37456e;
import p812of.C38141a;
import p812of.C38142b;
import p812of.C38143c;
import p858pd.C38979a;
import p930rr.InterfaceC39606e;
import p995up.C40551a;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CloudDetailsActivity extends BaseActivity {

    /* renamed from: P */
    public static final String f35508P = "CloudDetailsActivity";

    /* renamed from: Q */
    public static final int f35509Q = 0;

    /* renamed from: R */
    public static final int f35510R = 1;

    /* renamed from: S */
    public static final int f35511S = 13107;

    /* renamed from: T */
    public static final int f35512T = 13108;

    /* renamed from: U */
    public static final int f35513U = 13109;

    /* renamed from: V */
    public static final int f35514V = 34561;

    /* renamed from: W */
    public static final int f35515W = 34562;

    /* renamed from: X */
    public static final int f35516X = 34563;

    /* renamed from: A */
    public CloudCopyRightResponse.CopyRight f35517A;

    /* renamed from: E */
    public YunPanAnalysis f35521E;

    /* renamed from: a */
    public CToolbar f35532a;

    /* renamed from: b */
    public RoundedImageView f35533b;

    /* renamed from: c */
    public TextView f35534c;

    /* renamed from: d */
    public TextView f35535d;

    /* renamed from: e */
    public View f35536e;

    /* renamed from: f */
    public ProgressBar f35537f;

    /* renamed from: g */
    public TextView f35538g;

    /* renamed from: h */
    public TextView f35539h;

    /* renamed from: i */
    public TextView f35540i;

    /* renamed from: j */
    public View f35541j;

    /* renamed from: k */
    public TextView f35542k;

    /* renamed from: l */
    public TextView f35543l;

    /* renamed from: m */
    public View f35544m;

    /* renamed from: n */
    public View f35545n;

    /* renamed from: o */
    public TextView f35546o;

    /* renamed from: p */
    public RoundedImageView f35547p;

    /* renamed from: q */
    public TextView f35548q;

    /* renamed from: r */
    public View f35549r;

    /* renamed from: s */
    public CloudDiskFile1 f35550s;

    /* renamed from: t */
    public CloudUserAuthResponse.Data.UserAuth f35551t;

    /* renamed from: u */
    public MirrorConfig f35552u;

    /* renamed from: v */
    public File f35553v;

    /* renamed from: w */
    public InterfaceC39606e f35554w;

    /* renamed from: x */
    public View f35555x;

    /* renamed from: y */
    public int f35556y = 0;

    /* renamed from: z */
    public int f35557z = 0;

    /* renamed from: B */
    public int f35518B = 0;

    /* renamed from: C */
    public int f35519C = 0;

    /* renamed from: D */
    public Map<String, String> f35520D = new HashMap();

    /* renamed from: F */
    public int f35522F = -1;

    /* renamed from: G */
    public CToolbar.InterfaceC8173c f35523G = new C10502f();

    /* renamed from: H */
    public View.OnClickListener f35524H = new ViewOnClickListenerC10518n();

    /* renamed from: I */
    public Handler f35525I = new Handler();

    /* renamed from: J */
    public boolean f35526J = false;

    /* renamed from: K */
    public boolean f35527K = false;

    /* renamed from: L */
    public Runnable f35528L = new RunnableC10522p();

    /* renamed from: M */
    public CloudDiskFile1 f35529M = null;

    /* renamed from: N */
    public boolean f35530N = false;

    /* renamed from: O */
    public InterfaceC39606e.a f35531O = new C10511j0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$a */
    public class C10492a extends AbstractC33340c<CloudDetailsResponse> {
        public C10492a() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDetailsResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudDetailsActivity.this.m40120K7(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$a0 */
    public class C10493a0 implements Observer<C32518b<CloudMediaResponse>> {
        public C10493a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudMediaResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudMediaResponse cloudMediaResponse = apiResponse.f125855c;
                    if (cloudMediaResponse != null) {
                        CloudDetailsActivity.this.m40160m7(cloudMediaResponse);
                        return;
                    } else {
                        C6518a.m23606k(CloudDetailsActivity.this, "正在转码，请稍后再试[1002]").m23623s();
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(CloudDetailsActivity.this, "正在转码，请稍后再试[1002]").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$b */
    public class C10494b implements Observer<C32518b<CloudDetailsResponse>> {
        public C10494b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDetailsResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35541j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                CloudDetailsActivity.this.m40149e7(apiResponse);
            } else if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$b0 */
    public class C10495b0 extends AbstractC33340c<CloudMediaResponse> {
        public C10495b0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudMediaResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudMediaResponse) C0133a.m637b(responseBody.string(), CloudMediaResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$c */
    public class C10496c extends AbstractC33340c<CloudDetailsResponse> {
        public C10496c() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDetailsResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudDetailsActivity.this.m40120K7(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$c0 */
    public class DialogInterfaceOnClickListenerC10497c0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10497c0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudDetailsActivity.this.m40144Z6();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$d */
    public class C10498d implements Observer<C32518b<CloudCopyRightResponse>> {
        public C10498d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudCopyRightResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35541j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                CloudDetailsActivity.this.m40153h7(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$d0 */
    public class DialogInterfaceOnClickListenerC10499d0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10499d0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$e */
    public class C10500e extends AbstractC33340c<CloudBaseResponse> {
        public C10500e() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudCopyRightResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudCopyRightResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudCopyRightResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$e0 */
    public class DialogInterfaceOnClickListenerC10501e0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10501e0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudDetailsActivity.this.m40154h8();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$f */
    public class C10502f implements CToolbar.InterfaceC8173c {
        public C10502f() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) throws NumberFormatException {
            if (actionView == CloudDetailsActivity.this.f35532a.getLeftAction()) {
                CloudDetailsActivity.this.onBackPressed();
                return;
            }
            if (actionView == CloudDetailsActivity.this.f35532a.getRightAction2()) {
                CloudDetailsActivity cloudDetailsActivity = CloudDetailsActivity.this;
                CloudDetailsActivity.m40072e8(cloudDetailsActivity, cloudDetailsActivity.f35550s);
            } else if (actionView == toolbar.getRightAction()) {
                if (CloudDetailsActivity.this.f35551t == null || CloudDetailsActivity.this.f35551t.getDownload() != 2) {
                    CloudDetailsActivity.this.m40074f8();
                } else {
                    CloudDetailsActivity.this.m40119K6();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$f0 */
    public class DialogInterfaceOnClickListenerC10503f0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10503f0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$g */
    public class C10504g implements Observer<C32518b<CloudDownloadAuditResponse>> {
        public C10504g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDownloadAuditResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.m40157j7(apiResponse.f125855c);
            } else {
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$g0 */
    public class C10505g0 extends AbstractC33340c<CloudBaseResponse> {
        public C10505g0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudThirdDataResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudThirdDataResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudThirdDataResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$h */
    public class DialogInterfaceOnClickListenerC10506h implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10506h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            CloudDetailsActivity.this.m40114G6();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$h0 */
    public class C10507h0 implements Observer<C32518b<CloudDiskFile1>> {
        public C10507h0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDiskFile1> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    if (C10355f0.m39466Y(CloudDetailsActivity.this.f35550s)) {
                        CloudDetailsActivity.this.m40158k7(apiResponse.f125855c);
                        return;
                    } else {
                        if (C10355f0.m39489k0(CloudDetailsActivity.this.f35550s)) {
                            CloudDetailsActivity.this.m40115G7();
                            return;
                        }
                        return;
                    }
                }
                if (apiResponse.m132373d()) {
                    C6518a.m23606k(CloudDetailsActivity.this, "文件已删除[1004]").m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$i */
    public class DialogInterfaceOnClickListenerC10508i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10508i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$i0 */
    public class C10509i0 extends AbstractC33340c<CloudDiskFile1> {
        public C10509i0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDiskFile1 mo879a(ResponseBody responseBody) throws IOException {
            return CloudDetailsActivity.this.m40124M7(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$j */
    public class C10510j implements Observer<Result<DownCloudData>> {
        public C10510j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Result<DownCloudData> response) {
            if (response == null || response.getResult() != 1) {
                return;
            }
            CloudDetailsActivity.this.m40152g8(response.getData());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$j0 */
    public class C10511j0 implements InterfaceC39606e.a {
        public C10511j0() {
        }

        @Override // p930rr.InterfaceC39606e.a
        public void onError(String s11) {
            CloudDetailsActivity.this.f35538g.setVisibility(8);
            CloudDetailsActivity.this.f35539h.setVisibility(0);
            CloudDetailsActivity.this.f35539h.setText(CloudDetailsActivity.this.getString(C8207R.string.open_right_now));
            C6335d.m22919d().m23008u().mo22909i(CloudDetailsActivity.f35508P, "download::error " + s11);
            C6518a.m23606k(CloudDetailsActivity.this, "下载失败").m23623s();
        }

        @Override // p930rr.InterfaceC39606e.a
        public void onProgress(long existLength, long totalLength) {
            CloudDetailsActivity.this.f35538g.setVisibility(0);
            CloudDetailsActivity.this.f35537f.setVisibility(0);
            CloudDetailsActivity.this.f35539h.setVisibility(8);
            if (existLength <= totalLength) {
                StringBuilder sb2 = new StringBuilder();
                long j11 = (existLength * 100) / totalLength;
                sb2.append(j11);
                sb2.append(C34306j.f129810a);
                CloudDetailsActivity.this.f35538g.setText(sb2.toString());
                CloudDetailsActivity.this.f35537f.setProgress((int) j11);
            }
        }

        @Override // p930rr.InterfaceC39606e.a
        public void onStart() {
            CloudDetailsActivity.this.f35539h.setText("连接中...");
        }

        @Override // p930rr.InterfaceC39606e.a
        /* renamed from: b */
        public void mo40182b(File file) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            C6335d.m22919d().m23008u().mo22909i(CloudDetailsActivity.f35508P, "download::onCompleted " + file.getAbsolutePath());
            CloudDetailsActivity.this.f35537f.setVisibility(8);
            CloudDetailsActivity.this.f35538g.setVisibility(8);
            CloudDetailsActivity.this.f35539h.setVisibility(0);
            CloudDetailsActivity.this.f35539h.setText(CloudDetailsActivity.this.getString(C8207R.string.open_right_now));
            CloudDetailsActivity cloudDetailsActivity = CloudDetailsActivity.this;
            cloudDetailsActivity.m40166x7(cloudDetailsActivity.f35553v.getAbsolutePath());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$k */
    public class C10512k implements Observer<DownCloudData> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable DownCloudData data) {
            if (data == null || data.getDownState() != DownCloudData.DownState.STATE_COMPLETE.ordinal()) {
                if (CloudDetailsActivity.this.f35551t == null || CloudDetailsActivity.this.f35551t.getDownload() == 0) {
                    return;
                }
                CloudDetailsActivity.this.f35532a.getRightAction().setVisibility(0);
                return;
            }
            String localPath = data.getLocalPath();
            if (TextUtils.isEmpty(localPath)) {
                return;
            }
            if (new File(localPath).exists() || (CloudDetailsActivity.this.f35551t != null && CloudDetailsActivity.this.f35551t.getDownload() == 0)) {
                CloudDetailsActivity.this.f35532a.getRightAction().setVisibility(8);
            } else {
                CloudDetailsActivity.this.f35532a.getRightAction().setVisibility(0);
            }
        }

        public C10512k() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$k0 */
    public class C10513k0 implements Observer<C32518b<DataModel<QuestionInfo>>> {
        public C10513k0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<QuestionInfo>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<QuestionInfo> dataModel = apiResponse.f125855c;
                    if (dataModel != null) {
                        CloudDetailsActivity.this.m40145Z7(dataModel.getData());
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$l */
    public class C10514l implements InterfaceC37456e {

        /* renamed from: a */
        public final /* synthetic */ DownCloudData f35580a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CloudDetailsActivity.this.f35549r.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C10514l(final DownCloudData val$data) {
            this.f35580a = val$data;
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: a */
        public void mo39860a() {
            C37453b.m153853k().m153860n(CloudDetailsActivity.this, this.f35580a);
            CloudDetailsActivity.this.f35549r.setVisibility(0);
            if (!C40551a.m164958a(CloudDetailsActivity.this)) {
                CloudDetailsActivity.this.f35525I.postDelayed(new a(), C23470c.f86893b);
            }
        }

        @Override // p741lf.InterfaceC37456e
        /* renamed from: b */
        public void mo39861b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$l0 */
    public class C10515l0 implements Observer<C32518b<CloudDetailsResponse>> {
        public C10515l0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDetailsResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35541j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                CloudDetailsActivity.this.m40149e7(apiResponse);
            } else if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                C6518a.m23606k(CloudDetailsActivity.this, apiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$m */
    public class RunnableC10516m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC10516m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CloudDetailsActivity.this.f35549r.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$m0 */
    public class C10517m0 extends AbstractC33340c<CloudDetailsResponse> {
        public C10517m0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDetailsResponse mo879a(ResponseBody responseBody) throws IOException {
            return CloudDetailsActivity.this.m40120K7(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$n */
    public class ViewOnClickListenerC10518n implements View.OnClickListener {
        public ViewOnClickListenerC10518n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.tv_report) {
                CloudDetailsActivity.this.m40132R7();
            } else if (id2 == C8207R.id.tv_down) {
                CloudDetailsActivity.this.m40164u7();
            } else if (id2 == C8207R.id.tv_save) {
                if (C10355f0.m39459R(CloudDetailsActivity.this.f35550s.getName())) {
                    CloudDetailsActivity.this.m40165x6();
                    CloudDetailsActivity.this.m40169z6();
                } else {
                    CloudDetailsActivity.this.m40108D6();
                }
            } else if (id2 == C8207R.id.tv_on_class) {
                if (CloudDetailsActivity.this.f35520D == null || CloudDetailsActivity.this.f35520D.isEmpty() || !C33960f.m137137m((CharSequence) CloudDetailsActivity.this.f35520D.get("courseId"))) {
                    CloudDetailsActivity.this.m40163r7();
                } else {
                    CloudDetailsActivity.this.m40112F6();
                }
            } else if (id2 == C8207R.id.ll_copy_right) {
                CloudDetailsActivity.this.m40100v7();
            } else if (id2 == C8207R.id.tv_tip2) {
                CloudDetailsActivity cloudDetailsActivity = CloudDetailsActivity.this;
                CloudDownCenterActivity.m40207g5(cloudDetailsActivity, cloudDetailsActivity.f35550s.getResid(), CloudDetailsActivity.this.f35552u);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$n0 */
    public class C10519n0 implements Observer<C32518b<CloudDiskFile1>> {
        public C10519n0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDiskFile1> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35541j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                CloudDetailsActivity.this.m40150f7(apiResponse);
            } else if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                C6518a.m23606k(CloudDetailsActivity.this, "未获取到下载地址，请稍后再试[1004]").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$o */
    public class C10520o implements Observer<C32518b<CreatePptActiveResponse>> {
        public C10520o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CreatePptActiveResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35541j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                CreatePptActiveResponse createPptActiveResponse = apiResponse.f125855c;
                if (createPptActiveResponse != null) {
                    CloudDetailsActivity.this.m40155i7(createPptActiveResponse);
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$o0 */
    public class C10521o0 extends AbstractC33340c<CloudDiskFile1> {
        public C10521o0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudDiskFile1 mo879a(ResponseBody responseBody) throws IOException {
            return CloudDetailsActivity.this.m40122L7(responseBody.string());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$p */
    public class RunnableC10522p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC10522p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!CloudDetailsActivity.this.f35526J && !CloudDetailsActivity.this.f35527K) {
                CloudDetailsActivity.this.m40110E6(false);
                CloudDetailsActivity.this.f35525I.postDelayed(CloudDetailsActivity.this.f35528L, 1000L);
            } else {
                CloudDetailsActivity.this.f35525I.removeCallbacksAndMessages(null);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$p0 */
    public class C10523p0 implements Observer<C32518b<CloudDetailsResponse>> {
        public C10523p0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudDetailsResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35541j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                CloudDetailsActivity.this.m40149e7(apiResponse);
            } else if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                C6518a.m23606k(CloudDetailsActivity.this, apiResponse.f125856d.getMessage()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$q */
    public class C10524q implements Observer<C32518b<CloudZipResponse>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f35589a;

        public C10524q(final boolean val$showMsg) {
            this.f35589a = val$showMsg;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudZipResponse> apiResponse) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35527K = true;
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35527K = false;
                CloudZipResponse cloudZipResponse = apiResponse.f125855c;
                if (cloudZipResponse != null) {
                    CloudZipResponse cloudZipResponse2 = cloudZipResponse;
                    if (cloudZipResponse2.getResult()) {
                        if (cloudZipResponse2.getCode() == 1) {
                            if (this.f35589a) {
                                CloudDetailsActivity cloudDetailsActivity = CloudDetailsActivity.this;
                                C6518a.m23606k(cloudDetailsActivity, cloudDetailsActivity.getResources().getString(C8207R.string.ziping)).m23617m(1).m23623s();
                            }
                            CloudDetailsActivity.this.f35525I.post(CloudDetailsActivity.this.f35528L);
                            return;
                        }
                        if (cloudZipResponse2.getCode() == 2) {
                            CloudDetailsActivity.this.f35529M = cloudZipResponse2.getData();
                            CloudDetailsActivity.this.f35526J = true;
                            CloudDetailsActivity.this.f35525I.removeCallbacks(CloudDetailsActivity.this.f35528L);
                            CloudDetailsActivity.this.m40129P7(true);
                            if (CloudDetailsActivity.this.m40121L6()) {
                                CloudDetailsActivity.this.m40117I7();
                                return;
                            } else if (CloudDetailsActivity.this.f35529M == null || CloudDetailsActivity.this.f35529M.getShareInfo() != null) {
                                CloudDetailsActivity.this.m40118J7();
                                return;
                            } else {
                                CloudDetailsActivity.this.m40107C6();
                                return;
                            }
                        }
                        return;
                    }
                    CloudDetailsActivity.this.f35525I.removeCallbacks(CloudDetailsActivity.this.f35528L);
                    CloudDetailsActivity.this.m40129P7(true);
                    CloudDetailsActivity.this.m40168y7();
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35529M = null;
                CloudDetailsActivity.this.f35527K = false;
                CloudDetailsActivity.this.f35525I.removeCallbacks(CloudDetailsActivity.this.f35528L);
                CloudDetailsActivity.this.m40129P7(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$r */
    public class C10525r implements Observer<C32518b<CloudFolderShareResponse>> {
        public C10525r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudFolderShareResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudFolderShareResponse cloudFolderShareResponse = apiResponse.f125855c;
                    if (cloudFolderShareResponse != null) {
                        CloudFolderShareResponse cloudFolderShareResponse2 = cloudFolderShareResponse;
                        if (cloudFolderShareResponse2.getResult()) {
                            CloudDetailsActivity.this.f35529M.setShareInfo(cloudFolderShareResponse2.getData());
                            CloudDetailsActivity.this.m40118J7();
                            return;
                        }
                        C6518a.m23606k(CloudDetailsActivity.this, cloudFolderShareResponse2.getMsg()).m23623s();
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$s */
    public class C10526s implements Observer<C32518b<PPTClassResponseResult>> {
        public C10526s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<PPTClassResponseResult> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35541j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                if (apiResponse.f125854b == 200) {
                    PPTClassResponseResult pPTClassResponseResult = apiResponse.f125855c;
                    if (pPTClassResponseResult != null) {
                        PPTClassResponseResult pPTClassResponseResult2 = pPTClassResponseResult;
                        if (pPTClassResponseResult2.getResult() == 1) {
                            if (pPTClassResponseResult2.getData() != null) {
                                CloudDetailsActivity.this.m40109D7(pPTClassResponseResult2.getData().getUrl());
                            }
                        } else {
                            C6518a.m23606k(CloudDetailsActivity.this, pPTClassResponseResult2.getErrorMsg()).m23623s();
                        }
                    }
                } else {
                    C6518a.m23606k(CloudDetailsActivity.this, "含有不支持的表情或字符").m23623s();
                }
                CloudDetailsActivity.this.f35530N = false;
                return;
            }
            if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                CloudDetailsActivity.this.f35530N = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$t */
    public class C10527t extends AbstractC33340c<PPTClassResponseResult> {
        public C10527t() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public PPTClassResponseResult mo879a(ResponseBody responseBody) throws IOException {
            return (PPTClassResponseResult) C41243d.m166798a().m107935r(responseBody.string(), PPTClassResponseResult.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$u */
    public class C10528u implements C10365p.a {
        public C10528u() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            CloudDetailsActivity.this.m40136T7(chooseFolder, rootFolder);
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$v */
    public class C10529v implements Observer<C32518b<CloudThirdDataResponse>> {
        public C10529v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudThirdDataResponse> apiResponse) throws NumberFormatException {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35541j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                CloudThirdDataResponse cloudThirdDataResponse = apiResponse.f125855c;
                if (cloudThirdDataResponse != null) {
                    CloudDetailsActivity.this.f35550s = cloudThirdDataResponse.getData();
                    CloudDetailsActivity.this.f35522F = apiResponse.f125855c.getPreviewMode();
                    CloudDetailsActivity.this.m40148d8();
                    return;
                }
                return;
            }
            if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$w */
    public class C10530w implements Observer<C32518b<CloudBaseResponse>> {
        public C10530w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (apiResponse.m132375f()) {
                CloudDetailsActivity.this.f35541j.setVisibility(0);
                return;
            }
            if (apiResponse.m132376g()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
                C6518a.m23606k(CloudDetailsActivity.this, apiResponse.f125855c.getMsg()).m23623s();
            } else if (apiResponse.m132373d()) {
                CloudDetailsActivity.this.f35541j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$x */
    public class C10531x extends AbstractC33340c<CloudBaseResponse> {
        public C10531x() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$y */
    public class C10532y implements Observer<C32518b<CloudBaseResponse>> {
        public C10532y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudBaseResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    CloudDetailsActivity.this.m40151g7(apiResponse);
                } else if (apiResponse.m132373d()) {
                    C6518a.m23606k(CloudDetailsActivity.this, apiResponse.f125856d.getMessage()).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.clouddisk.ui.CloudDetailsActivity$z */
    public class C10533z extends AbstractC33340c<CloudBaseResponse> {
        public C10533z() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public CloudBaseResponse mo879a(ResponseBody responseBody) throws IOException {
            return (CloudBaseResponse) C41243d.m166798a().m107935r(responseBody.string(), CloudBaseResponse.class);
        }
    }

    /* renamed from: E6 */
    public final void m40110E6(boolean showMsg) {
        this.f35527K = false;
        C37949f.m156301f().m156306g(this.f35550s, AccountManager.m97946E().m97969F().getPuid(), C26117w.m106867s(this.f35550s.getPuid()) ? "" : this.f35550s.getPuid(), C26117w.m106867s(this.f35550s.getCfid()) ? "0" : this.f35550s.getCfid(), m40121L6()).observe(this, new C10524q(showMsg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q7 */
    public void m40049Q7() throws NumberFormatException {
        this.f35555x.setVisibility(0);
        if (this.f35556y == 1) {
            this.f35540i.setVisibility(8);
            this.f35532a.getRightAction2().setVisibility(8);
            this.f35532a.getRightAction().setVisibility(8);
        } else if (this.f35550s.getIsMirror() == 1) {
            this.f35540i.setVisibility(8);
            this.f35532a.getRightAction2().setVisibility(0);
        } else {
            this.f35532a.getRightAction2().setVisibility(0);
            if (C10355f0.m39459R(this.f35550s.getName())) {
                this.f35540i.setText(getResources().getString(C8207R.string.save_to_book_shelf));
            } else {
                this.f35540i.setText(getResources().getString(C8207R.string.save_to_cloud));
            }
            if (this.f35518B == 13108) {
                this.f35540i.setVisibility(0);
                if (C26117w.m106852d(this.f35550s.getCreator(), AccountManager.m97946E().m97969F().getPuid())) {
                    this.f35542k.setVisibility(8);
                } else {
                    this.f35542k.setVisibility(0);
                }
            } else if (C26117w.m106852d(this.f35550s.getCreator(), AccountManager.m97946E().m97969F().getPuid())) {
                this.f35540i.setVisibility(8);
                this.f35542k.setVisibility(8);
            } else {
                this.f35540i.setVisibility(0);
                this.f35542k.setVisibility(0);
            }
        }
        m40142X7();
        m40147c8();
        m40139V7();
    }

    /* renamed from: V6 */
    private String m40056V6(CloudDiskFile1 cloudDiskFile) {
        HashMap map;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("objectId", cloudDiskFile.getObjectId());
            jSONObject.put("size", cloudDiskFile.getSize());
            String name = cloudDiskFile.getName();
            jSONObject.put("name", name);
            String suffix = cloudDiskFile.getSuffix();
            if (C26117w.m106867s(suffix)) {
                suffix = name.substring(name.lastIndexOf(C3734b.f7400h) + 1, name.length());
            }
            jSONObject.put("suffix", suffix);
            if (!C26117w.m106867s(cloudDiskFile.getResid())) {
                jSONObject.put("resid", cloudDiskFile.getResid());
            }
            if (!C26117w.m106867s(cloudDiskFile.getExtinfo())) {
                jSONObject.put("extinfo", cloudDiskFile.getExtinfo());
            }
            if (this.f35520D.isEmpty()) {
                YunPanAnalysis yunPanAnalysis = this.f35521E;
                if (yunPanAnalysis != null && yunPanAnalysis.getExt() != null && (map = (HashMap) C0133a.m637b(this.f35521E.getExt(), HashMap.class)) != null && map.containsKey("onClassJson")) {
                    jSONObject.put("onClassJson", map.get("onClassJson"));
                }
            } else if (this.f35520D.containsKey("courseId")) {
                jSONObject.put("courseId", this.f35520D.get("courseId"));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m40057W4(CloudDetailsActivity cloudDetailsActivity, InterfaceC34334b0 interfaceC34334b0) {
        String crc = cloudDetailsActivity.f35550s.getCrc();
        if (cloudDetailsActivity.m40162p7() && !Objects.equals(crc, C10355f0.m39514x(cloudDetailsActivity.f35553v))) {
            cloudDetailsActivity.f35553v.delete();
        }
        interfaceC34334b0.onNext(Boolean.TRUE);
        interfaceC34334b0.onComplete();
    }

    /* renamed from: e8 */
    public static void m40072e8(Activity activity, CloudDiskFile1 cloudFile) {
        if (cloudFile == null) {
            return;
        }
        try {
            SourceData sourceData = new SourceData();
            sourceData.setSourceType(18);
            if (!C26117w.m106865q(cloudFile.getObjectId())) {
                String parentPath = cloudFile.getParentPath();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("objectId", cloudFile.getObjectId());
                if (C26117w.m106865q(parentPath) || !parentPath.contains("objectId")) {
                    cloudFile.setParentPath(jSONObject.toString());
                }
            }
            sourceData.setCloudDiskFile(cloudFile);
            sourceData.setUser(AccountManager.m97946E().m97969F());
            C13449m.m51823M(activity, sourceData);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        m40037B6(cloudFile);
    }

    private void initView() {
        View viewFindViewById = findViewById(C8207R.id.loading_view);
        this.f35541j = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f35555x = findViewById(C8207R.id.bottom_option);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f35532a = cToolbar;
        cToolbar.setOnActionClickListener(this.f35523G);
        TextView textView = (TextView) findViewById(C8207R.id.tv_report);
        this.f35542k = textView;
        textView.setVisibility(8);
        this.f35542k.setOnClickListener(this.f35524H);
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_on_class);
        this.f35543l = textView2;
        textView2.setVisibility(8);
        this.f35543l.setOnClickListener(this.f35524H);
        this.f35532a.getRightAction2().setCompoundDrawablesWithIntrinsicBounds(C8207R.mipmap.public_ic_share_blue_24dp, 0, 0, 0);
        this.f35532a.getRightAction2().setVisibility(8);
        this.f35532a.getRightAction2().setImportantForAccessibility(2);
        this.f35532a.getLeftAction().setContentDescription(getResources().getString(C8207R.string.accessibility_back_content_description));
        this.f35532a.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.mipmap.btn_cloud_down, 0, 0, 0);
        CloudUserAuthResponse.Data.UserAuth userAuth = this.f35551t;
        if (userAuth == null || userAuth.getDownload() != 0) {
            this.f35532a.getRightAction().setVisibility(0);
        } else {
            this.f35532a.getRightAction().setVisibility(8);
        }
        this.f35532a.getRightAction().setContentDescription(getResources().getString(C8207R.string.accessibility_down_content_description));
        View viewFindViewById2 = findViewById(C8207R.id.ll_copy_right);
        this.f35544m = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f35544m.setOnClickListener(this.f35524H);
        this.f35548q = (TextView) findViewById(C8207R.id.tv_author);
        this.f35547p = (RoundedImageView) findViewById(C8207R.id.iv_user);
        this.f35536e = findViewById(C8207R.id.progress_view);
        this.f35537f = (ProgressBar) findViewById(C8207R.id.progress_bar);
        this.f35538g = (TextView) findViewById(C8207R.id.tv_progress);
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_down);
        this.f35539h = textView3;
        textView3.setOnClickListener(this.f35524H);
        TextView textView4 = (TextView) findViewById(C8207R.id.tv_save);
        this.f35540i = textView4;
        textView4.setOnClickListener(this.f35524H);
        this.f35534c = (TextView) findViewById(C8207R.id.tv_name);
        this.f35535d = (TextView) findViewById(C8207R.id.tv_size);
        this.f35555x.setVisibility(8);
        this.f35533b = (RoundedImageView) findViewById(C8207R.id.iv_logo);
        View viewFindViewById3 = findViewById(C8207R.id.rl_duration);
        this.f35545n = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        this.f35546o = (TextView) findViewById(C8207R.id.tv_duration);
        View viewFindViewById4 = findViewById(C8207R.id.down_tip_view);
        this.f35549r = viewFindViewById4;
        viewFindViewById4.setVisibility(8);
        findViewById(C8207R.id.tv_tip2).setOnClickListener(this.f35524H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v7 */
    public void m40100v7() {
        CloudCopyRightResponse.CopyRight copyRight = this.f35517A;
        if (copyRight != null) {
            C22674c.m90871b(this, "", C21883s.m86875T2(copyRight.getObjectid()));
        }
    }

    /* renamed from: C6 */
    public final void m40107C6() {
        if (this.f35529M == null) {
            return;
        }
        C37949f.m156301f().m156303c(this.f35529M).observe(this, new C10525r());
    }

    /* renamed from: D6 */
    public final void m40108D6() {
        C10365p.m39541a(this, new C10528u());
    }

    /* renamed from: D7 */
    public final void m40109D7(String url) {
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(2);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: E7 */
    public final void m40111E7(CloudDiskFile1 cloudDisk) {
        WebViewerParams webViewerParams = new WebViewerParams();
        String strM140474e = C26117w.m106867s(cloudDisk.getPreview()) ? C35305a.m140474e(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig()), AccountManager.m97946E().m97969F().getPuid(), this.f35550s.getObjectId(), this.f35550s.getName()) : cloudDisk.getPreview();
        if (!strM140474e.contains("t=")) {
            if (strM140474e.contains("?")) {
                strM140474e = strM140474e + "&t=" + System.currentTimeMillis();
            } else {
                strM140474e = strM140474e + "?t=" + System.currentTimeMillis();
            }
        }
        webViewerParams.setUrl(strM140474e);
        if (this.f35521E != null) {
            HashMap<String, String> map = new HashMap<>();
            map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, this.f35521E.getExt());
            webViewerParams.setPostFields(map);
        }
        webViewerParams.setUseClientTool(2);
        Intent intent = new Intent(this, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: F6 */
    public final void m40112F6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f35550s);
        this.f35520D.put("pptData", C41243d.m166798a().m107913D(arrayList));
        C38979a.m158959d().m158962c(this.f35520D).observe(this, new C10520o());
    }

    /* renamed from: F7 */
    public final void m40113F7() {
        Intent intent = new Intent(this, (Class<?>) CloudPreviewActivity.class);
        intent.putExtra("cloudFile", this.f35550s);
        intent.putExtra("cloud_analysis", this.f35521E);
        intent.putExtra("mUserAuth", this.f35551t);
        intent.putExtra("mirrorConfig", this.f35552u);
        startActivity(intent);
    }

    /* renamed from: G7 */
    public final void m40115G7() {
        if (C26117w.m106867s(this.f35550s.getPreview())) {
            C6518a.m23606k(this, "文件已删除[1002]").m23623s();
        } else {
            C22674c.m90871b(this, "", this.f35550s.getPreview());
        }
    }

    /* renamed from: H6 */
    public final void m40116H6() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        double d11 = 0.0d;
        if (C10355f0.m39513w0(this.f35550s)) {
            if (C33960f.m137142r(this)) {
                m40144Z6();
                return;
            }
            if (!C33960f.m137136l(this)) {
                C6518a.m23606k(this, getString(C8207R.string.downloadres_Network_connection_exception)).m23623s();
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24879v(getString(C8207R.string.hint));
            try {
                d11 = Double.parseDouble(this.f35550s.getSize());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (d11 <= 5242880.0d) {
                m40144Z6();
                return;
            }
            customerDialog.m24858C(String.format(getString(C8207R.string.net_work_no_wifi_cloud_play), C10849w.m41364a(d11)));
            customerDialog.m24869N(getString(C8207R.string.continuation), new DialogInterfaceOnClickListenerC10497c0());
            customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC10499d0());
            customerDialog.show();
            return;
        }
        if (C10355f0.m39468a(this.f35550s)) {
            m40126N7();
            return;
        }
        if (C10355f0.m39466Y(this.f35550s)) {
            m40137U6();
            return;
        }
        if (C10355f0.m39489k0(this.f35550s)) {
            if (C26117w.m106867s(this.f35550s.getPreview())) {
                m40137U6();
                return;
            } else {
                m40115G7();
                return;
            }
        }
        if (C33960f.m137142r(this)) {
            m40154h8();
            return;
        }
        if (!C33960f.m137136l(this)) {
            C6518a.m23606k(this, getString(C8207R.string.downloadres_Network_connection_exception)).m23623s();
            return;
        }
        CustomerDialog customerDialog2 = new CustomerDialog(this);
        customerDialog2.m24879v(getString(C8207R.string.hint));
        try {
            d11 = Double.parseDouble(this.f35550s.getSize());
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        if (d11 <= 5242880.0d) {
            m40154h8();
            return;
        }
        customerDialog2.m24858C(String.format(getString(C8207R.string.net_work_no_wifi_cloud_play), C10849w.m41364a(d11)));
        customerDialog2.m24869N(getString(C8207R.string.continuation), new DialogInterfaceOnClickListenerC10501e0());
        customerDialog2.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC10503f0());
        customerDialog2.show();
    }

    /* renamed from: I7 */
    public final void m40117I7() {
        Intent intent = new Intent(this, (Class<?>) CloudFileListActivity.class);
        Bundle bundle = new Bundle();
        CloudDiskFile1 cloudDiskFile1 = this.f35529M;
        if (cloudDiskFile1 == null) {
            return;
        }
        bundle.putParcelable("folder", cloudDiskFile1);
        bundle.putInt("folderEnable", 0);
        bundle.putInt("titleClickAble", 0);
        bundle.putInt(CloudFragment.f35806r1, CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
        intent.putExtras(bundle);
        startActivityForResult(intent, f35516X);
    }

    /* renamed from: J7 */
    public final void m40118J7() {
        CloudDiskFile1 cloudDiskFile1 = this.f35529M;
        if ((cloudDiskFile1 == null && cloudDiskFile1.getShareInfo() == null) || this.f35529M.getShareInfo() == null) {
            return;
        }
        Intent intent = new Intent(this, (Class<?>) CloudFileListActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("editMode", 0);
        bundle.putParcelable("folder", this.f35529M);
        bundle.putInt("folderEnable", 0);
        bundle.putInt("titleClickAble", 0);
        bundle.putInt("comeFrom", CloudFragment.f35800l1);
        intent.putExtra(CloudFragment.f35806r1, this.f35519C);
        intent.putExtras(bundle);
        startActivityForResult(intent, f35516X);
    }

    /* renamed from: L6 */
    public final boolean m40121L6() {
        return (this.f35519C == CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal() || this.f35519C == CloudFragment.CLOUD_TYPE.TYPE_MIRROR_PERSONAL_CLOUD.ordinal()) && this.f35518B == 13109;
    }

    /* renamed from: N7 */
    public final void m40126N7() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f35550s);
        if (!C10350d.m39415l(this).m39421h(arrayList)) {
            C10350d.m39415l(this).m39422i(this, arrayList, 0);
            return;
        }
        if (!C10350d.m39415l(this).m39418e(this.f35550s)) {
            C10350d.m39415l(this).m39422i(this, arrayList, 0);
        } else if (C10350d.m39415l(this).m39417d().m23292J().m23064M()) {
            C10350d.m39415l(this).m39417d().m23292J().m23066O();
        } else {
            C10350d.m39415l(this).m39417d().m23292J().m23067P();
        }
    }

    /* renamed from: O7 */
    public final void m40127O7() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (C10355f0.m39513w0(this.f35550s)) {
            m40144Z6();
            return;
        }
        if (C10355f0.m39507t0(this.f35550s)) {
            m40111E7(this.f35550s);
            return;
        }
        if (C10355f0.m39468a(this.f35550s)) {
            m40126N7();
            return;
        }
        if (C10355f0.m39466Y(this.f35550s)) {
            m40137U6();
            return;
        }
        if (C10355f0.m39489k0(this.f35550s)) {
            if (C26117w.m106867s(this.f35550s.getPreview())) {
                m40137U6();
                return;
            } else {
                m40115G7();
                return;
            }
        }
        if (m40162p7()) {
            m40166x7(this.f35553v.getAbsolutePath());
        } else {
            m40116H6();
        }
    }

    /* renamed from: P6 */
    public final void m40128P6() {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10505g0()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140613z(C35305a.m140490u(this.f35550s.getResid()), this.f35550s.getName()).observe(this, new C10529v());
    }

    /* renamed from: P7 */
    public final void m40129P7(boolean clickable) {
        if (clickable) {
            this.f35539h.setEnabled(true);
            this.f35539h.setClickable(true);
            this.f35539h.setBackgroundResource(C8207R.drawable.cloud_file_btn_down);
            this.f35539h.setTextColor(ContextCompat.getColor(this, C8207R.color.white));
            this.f35539h.setText(getResources().getString(C8207R.string.open_right_now));
            return;
        }
        this.f35539h.setEnabled(false);
        this.f35539h.setClickable(false);
        this.f35539h.setTextColor(ContextCompat.getColor(this, C8207R.color.color_ebf7ff));
        this.f35539h.setText(getResources().getString(C8207R.string.ziping));
        this.f35539h.setBackgroundResource(C8207R.drawable.cloud_file_ziping);
    }

    /* renamed from: R7 */
    public final void m40132R7() {
        Intent intent = new Intent(this, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", GroupReportActivity.f52555E);
        bundle.putString("sourceIdstr", this.f35550s.getObjectId());
        bundle.putString("sourceContent", m40141X6());
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: S6 */
    public final void m40133S6() {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10521o0()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140517L(C35305a.m140476g(URLEncoder.encode(this.f35550s.getParentPath(), "utf-8"))).observe(this, new C10519n0());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: S7 */
    public final void m40134S7(CloudDiskFile1 saveFolder) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("puid", AccountManager.m97946E().m97969F().getPuid());
        map.put("fldid", saveFolder.getResid() == null ? "" : saveFolder.getResid());
        map.put("sarepuid", this.f35550s.getPuid() == null ? "" : this.f35550s.getPuid());
        map.put("objectid", this.f35550s.getObjectId() == null ? "" : this.f35550s.getObjectId());
        map.put("fleid", this.f35550s.getResid() == null ? "" : this.f35550s.getResid());
        map.put("fn", this.f35550s.getName() != null ? this.f35550s.getName() : "");
        if (this.f35550s.getExtinfo() != null) {
            map.put("extinfo", C10355f0.m39436B(this.f35550s.getExtinfo()));
            map.put("type", Integer.valueOf(C10355f0.m39438C(this.f35550s.getExtinfo())));
        }
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10533z()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140565g(map).observe(this, new C10532y());
    }

    /* renamed from: T7 */
    public final void m40136T7(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
        if (rootFolder == null) {
            if (C10355f0.m39497o0(chooseFolder)) {
                m40134S7(chooseFolder);
                return;
            } else {
                m40138U7(chooseFolder);
                return;
            }
        }
        if (C10355f0.m39497o0(chooseFolder)) {
            m40134S7(chooseFolder);
        } else {
            m40138U7(chooseFolder);
        }
    }

    /* renamed from: U6 */
    public final void m40137U6() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f35550s.getThumbnail());
        if (C26117w.m106865q(this.f35550s.getThumbnail())) {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10509i0()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140571i(this.f35550s.getResid(), AccountManager.m97946E().m97969F().getPuid(), this.f35550s.getObjectId()).observe(this, new C10507h0());
        } else {
            TopicImageViewerActivity.m60132C5(this, arrayList, 0);
        }
    }

    /* renamed from: U7 */
    public final void m40138U7(CloudDiskFile1 selectedFolder) {
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put("puid", AccountManager.m97946E().m97969F().getPuid());
            String objectId = "";
            map.put("fldid", selectedFolder.getResid() == null ? "" : selectedFolder.getResid());
            map.put("shareid", selectedFolder.getShareInfo().getShareid() == null ? "" : selectedFolder.getShareInfo().getShareid());
            map.put("fleid", this.f35550s.getResid() == null ? "" : this.f35550s.getResid());
            map.put("frompuid", this.f35550s.getPuid() == null ? "" : this.f35550s.getPuid());
            if (this.f35550s.getObjectId() != null) {
                objectId = this.f35550s.getObjectId();
            }
            map.put("objectid", objectId);
            if (this.f35550s.getExtinfo() != null) {
                map.put("extinfo", C10355f0.m39436B(this.f35550s.getExtinfo()));
                map.put("type", Integer.valueOf(C10355f0.m39438C(this.f35550s.getExtinfo())));
            }
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10531x()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140514J0(map).observe(this, new C10530w());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: V7 */
    public final void m40139V7() throws NumberFormatException {
        if (C26117w.m106865q(this.f35550s.getSize())) {
            this.f35535d.setText("");
            return;
        }
        try {
            this.f35535d.setText(getString(C8207R.string.comment_size) + "：" + C10849w.m41364a(Double.parseDouble(this.f35550s.getSize())));
        } catch (Exception e11) {
            e11.printStackTrace();
            this.f35535d.setText("");
        }
    }

    /* renamed from: W6 */
    public final void m40140W6() {
        if (C10355f0.m39489k0(this.f35550s)) {
            C38143c.m157057b(this).m157059d(this.f35550s).observe(this, new C10513k0());
        }
    }

    /* renamed from: X6 */
    public final String m40141X6() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("resid", this.f35550s.getResid());
            jSONObject.put("objectId", this.f35550s.getObjectId());
            jSONObject.put("downUrl", this.f35550s.getDownUrl());
            jSONObject.put("puid", this.f35550s.getCreator());
            jSONObject.put("name", this.f35550s.getName());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: X7 */
    public final void m40142X7() {
        if (!C10355f0.m39513w0(this.f35550s) && !C10355f0.m39455N(this.f35550s)) {
            this.f35545n.setVisibility(8);
            return;
        }
        if (this.f35550s.getDuration() <= 0) {
            this.f35545n.setVisibility(8);
            return;
        }
        String strM31327f = TimeFormatter.m31327f(this.f35550s.getDuration() * 1000, TimeFormatter.Format.TT, 2);
        this.f35546o.setText(getString(C8207R.string.cloud_file_duration) + strM31327f);
        this.f35545n.setVisibility(0);
    }

    /* renamed from: Y6 */
    public final void m40143Y6() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (C10355f0.m39513w0(this.f35550s)) {
            m40144Z6();
            return;
        }
        if (C10355f0.m39507t0(this.f35550s)) {
            m40111E7(this.f35550s);
            return;
        }
        if (C10355f0.m39468a(this.f35550s)) {
            m40146c7();
            return;
        }
        if (C10355f0.m39466Y(this.f35550s)) {
            m40137U6();
            return;
        }
        if (C10355f0.m39489k0(this.f35550s)) {
            if (C26117w.m106867s(this.f35550s.getPreview())) {
                m40137U6();
                return;
            } else {
                m40115G7();
                return;
            }
        }
        if (m40162p7()) {
            m40166x7(this.f35553v.getAbsolutePath());
        } else {
            m40116H6();
        }
    }

    /* renamed from: Z6 */
    public final void m40144Z6() {
        Intent intent = new Intent(this, (Class<?>) AttachmentVideoActivity.class);
        intent.putExtra("videoAttachment", C10355f0.m39482h(this.f35550s));
        intent.putExtra("canDownload", this.f35556y == 0);
        startActivity(intent);
    }

    /* renamed from: Z7 */
    public final void m40145Z7(QuestionInfo info) {
        if (info == null) {
            return;
        }
        if (info.getNum() <= 0) {
            this.f35535d.setText("");
            return;
        }
        this.f35535d.setText(getString(C8207R.string.string_question_num) + ": " + info.getNum());
    }

    /* renamed from: c8 */
    public final void m40147c8() {
        if (C10355f0.m39437B0(this.f35550s) && this.f35518B == 13109 && this.f35519C != CloudFragment.CLOUD_TYPE.TYPE_UNIT_CLOUD.ordinal() && C26117w.m106852d(this.f35550s.getPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f35539h.setText(getResources().getString(C8207R.string.unzip));
        }
    }

    /* renamed from: d8 */
    public final void m40148d8() throws NumberFormatException {
        if (this.f35550s == null) {
            finish();
        }
        m40161o7();
        m40125N6();
        m40140W6();
    }

    /* renamed from: e7 */
    public final void m40149e7(C32518b<CloudDetailsResponse> data) {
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
            this.f35550s.setDownUrl(data2.getDownUrl());
            m40156i8();
        }
    }

    /* renamed from: f7 */
    public final void m40150f7(C32518b<CloudDiskFile1> data) {
        if (data == null) {
            C6518a.m23606k(this, "未获取到下载地址，请稍后再试[1004]").m23623s();
            return;
        }
        CloudDiskFile1 cloudDiskFile1 = data.f125855c;
        if (cloudDiskFile1 != null) {
            this.f35550s.setDownUrl(cloudDiskFile1.getDownUrl());
            m40156i8();
        }
    }

    /* renamed from: g7 */
    public final void m40151g7(C32518b<CloudBaseResponse> data) {
        if (data.f125855c.getResult()) {
            C6518a.m23606k(this, data.f125855c.getMsg()).m23623s();
        } else {
            C6518a.m23606k(this, data.f125855c.getMsg()).m23623s();
        }
    }

    /* renamed from: h8 */
    public final void m40154h8() {
        if (C26117w.m106865q(this.f35550s.getObjectId())) {
            this.f35550s.getResid();
        }
        if (C10355f0.m39459R(this.f35550s.getName())) {
            m40169z6();
        }
        if (C33960f.m137129e(this.f35550s.getDownUrl())) {
            C6518a.m23606k(this, "文件已删除[1001]").m23623s();
            return;
        }
        File directory = C10362m.m39539b(this, this.f35550s.getObjectId()).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
            this.f35553v = new File(directory, this.f35550s.getName());
        }
        this.f35554w.mo153871a(this.f35550s.getDownUrl());
        this.f35554w.mo153873c(directory.getAbsolutePath());
        this.f35554w.mo153872b(this.f35550s.getName());
        this.f35554w.mo153874d(this.f35531O);
    }

    /* renamed from: i8 */
    public final void m40156i8() {
        AbstractC34882z.create(new InterfaceC34336c0() { // from class: com.chaoxing.mobile.clouddisk.ui.p
            @Override // io.reactivex.InterfaceC34336c0
            /* renamed from: a */
            public final void mo2138a(InterfaceC34334b0 interfaceC34334b0) {
                CloudDetailsActivity.m40057W4(this.f36307a, interfaceC34334b0);
            }
        }).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.clouddisk.ui.q
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) throws NumberFormatException {
                CloudDetailsActivity.m40053U4(this.f36308a, (Boolean) obj);
            }
        }, new InterfaceC39432g() { // from class: com.chaoxing.mobile.clouddisk.ui.r
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) throws NumberFormatException {
                this.f36309a.m40049Q7();
            }
        });
    }

    /* renamed from: k7 */
    public final void m40158k7(CloudDiskFile1 data) {
        if (data == null) {
            C6518a.m23606k(this, "文件已删除[1004]").m23623s();
            return;
        }
        if (C26117w.m106865q(data.getThumbnail())) {
            C6518a.m23606k(this, "文件已删除[1003]").m23623s();
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.f35550s.setThumbnail(data.getThumbnail());
        arrayList.add(data.getThumbnail());
        TopicImageViewerActivity.m60132C5(this, arrayList, 0);
    }

    /* renamed from: k8 */
    public final void m40159k8(String url) {
        ArrayList arrayList = new ArrayList();
        MediaData mediaData = new MediaData();
        mediaData.setMediaPath(url);
        mediaData.setTitle(this.f35550s.getName());
        arrayList.add(mediaData);
        C24774e.m101290s().m101301w(this, arrayList, 0);
    }

    /* renamed from: o7 */
    public final void m40161o7() throws NumberFormatException {
        this.f35550s.setIsfile(true);
        int iM39442E = C10355f0.m39442E(this, this.f35550s);
        if (C10355f0.m39466Y(this.f35550s) || C10355f0.m39513w0(this.f35550s)) {
            String thumbnail = this.f35550s.getThumbnail();
            if (C26117w.m106865q(thumbnail)) {
                this.f35533b.setImageResource(iM39442E);
            } else {
                thumbnail = C10355f0.m39434A(thumbnail, 150, 150, 50);
            }
            C26119y.m106944r(this, thumbnail, this.f35533b, iM39442E, iM39442E);
        } else {
            this.f35533b.setImageResource(iM39442E);
        }
        this.f35534c.setText(this.f35550s.getName());
        if (C26117w.m106865q(this.f35550s.getSize())) {
            this.f35535d.setText("");
        } else {
            try {
                this.f35535d.setText(getString(C8207R.string.comment_size) + "：" + C10849w.m41364a(Double.parseDouble(this.f35550s.getSize())));
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f35535d.setText("");
            }
        }
        if (C10355f0.m39479f0(this.f35550s) && this.f35557z == 0) {
            this.f35543l.setVisibility(0);
            this.f35539h.setBackgroundResource(C25727R.drawable.blue_border_corner_0099ff);
            this.f35539h.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
        } else {
            this.f35539h.setBackgroundResource(C8207R.drawable.cloud_file_btn_down);
            this.f35539h.setTextColor(getResources().getColor(C8207R.color.white));
            this.f35543l.setVisibility(8);
        }
        m40142X7();
        m40147c8();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        InterfaceC39606e interfaceC39606e = this.f35554w;
        if (interfaceC39606e != null) {
            interfaceC39606e.cancel();
        }
        super.onBackPressed();
    }

    /* renamed from: p7 */
    public final boolean m40162p7() {
        File directory = C10362m.m39539b(this, TextUtils.isEmpty(this.f35550s.getObjectId()) ? this.f35550s.getResid() : this.f35550s.getObjectId()).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
            if (C26117w.m106867s(this.f35550s.getName())) {
                return false;
            }
            this.f35553v = new File(directory, this.f35550s.getName());
        } else {
            if (C26117w.m106867s(this.f35550s.getName())) {
                return false;
            }
            File file = new File(directory, this.f35550s.getName());
            this.f35553v = file;
            if (file.exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: r7 */
    public final void m40163r7() {
        if (CommonUtils.isFastClick(300L) || this.f35530N) {
            return;
        }
        this.f35530N = true;
        ((InterfaceC35306b) C32535s.m132429a().m135176k(new C10527t()).m135168c("https://mobilelearn.chaoxing.com/").m160426g(InterfaceC35306b.class)).m140576j1(m40056V6(this.f35550s)).observe(this, new C10526s());
    }

    /* renamed from: x6 */
    public final void m40165x6() {
        Book book = new Book();
        book.setTitle(this.f35550s.getName());
        book.setSsid(C33960f.m137137m(this.f35550s.getResid()) ? this.f35550s.getResid() : this.f35550s.getObjectId());
        book.setCover("");
        book.setBook_source(14);
        book.setExtras(C0133a.m642g(this.f35550s));
        book.setBookType(1);
        book.pdzUrl = this.f35550s.getDownUrl();
        book.bookProtocol = this.f35550s.getDownUrl();
        BookshelfHelper.m23867c(this, book, null);
    }

    /* renamed from: x7 */
    public final void m40166x7(String filePath) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.f35553v = new File(filePath);
        String suffix = this.f35550s.getSuffix();
        if (C26117w.m106865q(suffix)) {
            String name = this.f35553v.getName();
            suffix = name.substring(name.lastIndexOf(C3734b.f7400h) + 1);
        }
        this.f35550s.setLocal_path(filePath);
        if (C10355f0.m39468a(this.f35550s)) {
            m40126N7();
            return;
        }
        if (this.f35521E == null) {
            this.f35521E = new YunPanAnalysis();
        }
        this.f35521E.setObjectId(this.f35550s.getObjectId());
        C10355f0.m39439C0(this, this.f35550s, this.f35553v.getAbsolutePath(), suffix, this.f35521E);
    }

    /* renamed from: y6 */
    public final void m40167y6() {
        if (C10355f0.m39479f0(this.f35550s) && this.f35556y == 0) {
            m40169z6();
        }
    }

    /* renamed from: z6 */
    public final void m40169z6() {
        Resource resource = new Resource();
        resource.setCataid("100000019");
        resource.setCataName("云盘");
        YunPan yunPanM39478f = C10355f0.m39478f(this.f35550s);
        resource.setContent(C0133a.m642g(yunPanM39478f));
        resource.setId(yunPanM39478f.getId());
        resource.setKey(yunPanM39478f.getId());
        resource.setOwner(AccountManager.m97946E().m97969F().getUid());
        resource.setUnitId(AccountManager.m97946E().m97969F().getFid());
        C20740h.m82046l().m82057k(this, resource);
    }

    /* renamed from: B6 */
    public static void m40037B6(CloudDiskFile1 cloudFile) {
        if (!C33960f.m137127c(cloudFile.getObjectId())) {
            if (!C10355f0.m39513w0(cloudFile) && !C10355f0.m39469a0(cloudFile) && !C10355f0.m39455N(cloudFile) && !C10355f0.m39466Y(cloudFile)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            IllegalParams illegalParams = new IllegalParams();
            illegalParams.setFileName(cloudFile.getName());
            illegalParams.setObjectId(cloudFile.getObjectId());
            arrayList.add(illegalParams);
            C38141a.m157018b().m157019a(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid(), arrayList);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m40053U4(CloudDetailsActivity cloudDetailsActivity, Boolean bool) throws NumberFormatException {
        cloudDetailsActivity.getClass();
        if (bool.booleanValue()) {
            cloudDetailsActivity.m40049Q7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f8 */
    public void m40074f8() throws NumberFormatException {
        double d11;
        if (!C33960f.m137142r(this)) {
            CustomerDialog customerDialog = new CustomerDialog(this);
            customerDialog.m24879v(getString(C8207R.string.hint));
            try {
                d11 = Double.parseDouble(this.f35550s.getSize());
            } catch (Exception e11) {
                e11.printStackTrace();
                d11 = 0.0d;
            }
            if (d11 > 5242880.0d) {
                customerDialog.m24858C(String.format(getString(C8207R.string.net_work_no_wifi_cloud_play), C10849w.m41364a(d11)));
                customerDialog.m24869N(getString(C8207R.string.continuation), new DialogInterfaceOnClickListenerC10506h());
                customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC10508i());
                customerDialog.show();
                return;
            }
            m40114G6();
            return;
        }
        m40114G6();
    }

    /* renamed from: A6 */
    public final void m40106A6() {
        C38142b.m157025p(this).m157028g(this.f35550s.getObjectId()).observe(this, new C10512k());
    }

    /* renamed from: G6 */
    public final void m40114G6() {
        C37452a.m153829d().m153831b(this, this.f35550s).observe(this, new C10510j());
    }

    /* renamed from: K6 */
    public final void m40119K6() {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35552u.getFid(), this.f35552u.getIsMirror(), this.f35552u.getMirrorConfig())).m135168c(C2987b.m4497r(this.f35552u.getFid(), this.f35552u.getIsMirror(), this.f35552u.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140501D(this.f35552u.getFid(), AccountManager.m97946E().m97969F().getPuid(), this.f35550s.getResid(), Integer.MAX_VALUE).observe(this, new C10504g());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: K7 */
    public final CloudDetailsResponse m40120K7(String raw) {
        if (C26117w.m106865q(raw)) {
            return null;
        }
        CloudDetailsResponse cloudDetailsResponse = (CloudDetailsResponse) C0133a.m637b(raw, CloudDetailsResponse.class);
        if (cloudDetailsResponse != null && cloudDetailsResponse.getResult()) {
            CloudDiskFile1 data = cloudDetailsResponse.getData();
            this.f35522F = cloudDetailsResponse.getPreviewMode();
            if (data != null) {
                if (data.getDuration() > 0) {
                    this.f35550s.setDuration(data.getDuration());
                }
                if (!TextUtils.isEmpty(data.getSize())) {
                    this.f35550s.setSize(data.getSize());
                }
                if (C0117a.m582d(this.f35550s.getObjectId())) {
                    this.f35550s.setObjectId(data.getObjectId());
                }
                if (C33960f.m137127c(this.f35550s.getPreview())) {
                    if (C33960f.m137127c(this.f35550s.getResid())) {
                        this.f35550s.setPreview(cloudDetailsResponse.getObjectIdPreviewUrl());
                    } else {
                        if (C33960f.m137137m(data.getPreview())) {
                            this.f35550s.setPreview(data.getPreview());
                        }
                        if (C33960f.m137129e(this.f35550s.getPreview())) {
                            CloudDiskFile1 cloudDiskFile1 = this.f35550s;
                            cloudDiskFile1.setPreview(cloudDiskFile1.getPreviewUrl());
                        }
                    }
                }
            }
            this.f35550s.setDownUrl(cloudDetailsResponse.getUrl());
            if (!C0117a.m582d(data.getCrc())) {
                this.f35550s.setCrc(data.getCrc());
            }
            cloudDetailsResponse.setData(this.f35550s);
        }
        return cloudDetailsResponse;
    }

    /* renamed from: L7 */
    public final CloudDiskFile1 m40122L7(String ss2) {
        CloudObject cloudObject;
        if (!C26117w.m106865q(ss2) && (cloudObject = (CloudObject) C41243d.m166798a().m107935r(ss2, CloudObject.class)) != null) {
            this.f35550s.setDownUrl(cloudObject.getDownload());
            this.f35550s.setObjectId(cloudObject.getObjectid());
        }
        return this.f35550s;
    }

    /* renamed from: M6 */
    public final void m40123M6() {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10496c()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140558d1(this.f35550s.getPuid(), this.f35550s.getResid()).observe(this, new C10494b());
    }

    /* renamed from: M7 */
    public final CloudDiskFile1 m40124M7(String rawData) {
        if (!C26117w.m106865q(rawData)) {
            try {
                JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    CloudObject cloudObject = (CloudObject) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CloudObject.class);
                    this.f35550s.setThumbnail(cloudObject.getHttp());
                    this.f35550s.setPreview(cloudObject.getPreview());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return this.f35550s;
    }

    /* renamed from: N6 */
    public final void m40125N6() {
        m40130Q6();
        this.f35541j.setVisibility(0);
        try {
            if (!C26117w.m106865q(AccountManager.m97946E().m97969F().getPuid()) && C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), this.f35550s.getPuid())) {
                CloudDiskFile1 cloudDiskFile1 = this.f35550s;
                if (cloudDiskFile1 != null && !C26117w.m106865q(cloudDiskFile1.getResid())) {
                    m40123M6();
                    return;
                }
                CloudDiskFile1 cloudDiskFile12 = this.f35550s;
                if (cloudDiskFile12 != null && !C26117w.m106865q(cloudDiskFile12.getObjectId())) {
                    m40131R6();
                    return;
                } else if (C26117w.m106865q(this.f35550s.getParentPath())) {
                    C6518a.m23606k(this, getString(C8207R.string.cloud_error)).m23623s();
                    return;
                } else {
                    m40133S6();
                    return;
                }
            }
            String resid = this.f35550s.getResid();
            if (C26117w.m106865q(resid)) {
                resid = "";
            }
            if (C26117w.m106865q(resid) && C26117w.m106865q(this.f35550s.getObjectId())) {
                if (C26117w.m106865q(this.f35550s.getParentPath())) {
                    C6518a.m23606k(this, getString(C8207R.string.cloud_error)).m23623s();
                    return;
                } else {
                    m40133S6();
                    return;
                }
            }
            m40135T6(resid);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Q6 */
    public final void m40130Q6() {
        try {
            ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10500e()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140497B(this.f35550s.getObjectId()).observe(this, new C10498d());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: R6 */
    public final void m40131R6() {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10492a()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140589o(this.f35550s.getPuid(), this.f35550s.getObjectId()).observe(this, new C10523p0());
    }

    /* renamed from: T6 */
    public final void m40135T6(String resId) {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10517m0()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140513J(AccountManager.m97946E().m97969F().getPuid(), this.f35550s.getPuid(), this.f35550s.getObjectId(), resId).observe(this, new C10515l0());
    }

    /* renamed from: c7 */
    public final void m40146c7() {
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m135176k(new C10495b0()).m135168c(C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig())).m160426g(InterfaceC35306b.class)).m140610x0(AccountManager.m97946E().m97969F().getPuid(), this.f35550s.getResid(), this.f35550s.getObjectId()).observe(this, new C10493a0());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g8 */
    public final void m40152g8(DownCloudData data) {
        C37453b.m153853k().m153859m(this.f35552u);
        if (!C37453b.m153853k().m153858l()) {
            C37453b.m153853k().m153854g(this, new C10514l(data));
            return;
        }
        C37453b.m153853k().m153860n(this, data);
        this.f35549r.setVisibility(0);
        this.f35525I.postDelayed(new RunnableC10516m(), C23470c.f86893b);
    }

    /* renamed from: h7 */
    public final void m40153h7(CloudCopyRightResponse data) {
        CloudCopyRightResponse.CopyRight.UserInfo userInfo;
        if (data.getData() != null && data.getResult()) {
            CloudCopyRightResponse.CopyRight data2 = data.getData();
            this.f35517A = data2;
            if (data2 != null && (userInfo = data2.getUserInfo()) != null) {
                this.f35544m.setVisibility(0);
                this.f35548q.setText(userInfo.getRealname());
                String photo = userInfo.getPhoto();
                RoundedImageView roundedImageView = this.f35547p;
                int i11 = C25727R.drawable.icon_user_head_portrait;
                C26119y.m106944r(this, photo, roundedImageView, i11, i11);
            }
        }
    }

    /* renamed from: i7 */
    public final void m40155i7(CreatePptActiveResponse data) {
        if (data.getResult() == 1) {
            if (C33960f.m137137m(data.getData().getUrl())) {
                C22674c.m90871b(this, "", data.getData().getUrl());
                return;
            }
            return;
        }
        C6518a.m23606k(this, data.getMsg()).m23623s();
    }

    /* renamed from: j7 */
    public final void m40157j7(CloudDownloadAuditResponse data) {
        if (data.getResult()) {
            C6518a.m23606k(this, "已申请，可在申请记录中查看").m23623s();
        } else {
            C6518a.m23606k(this, data.getMsg()).m23623s();
        }
    }

    /* renamed from: m7 */
    public final void m40160m7(CloudMediaResponse data) {
        String msg;
        if (data.getResult()) {
            if (data.getData() != null) {
                CloudVideoObject data2 = data.getData();
                String hd2 = data2.getHd();
                if (C33960f.m137129e(hd2)) {
                    hd2 = data2.getSd();
                }
                if (C33960f.m137129e(hd2)) {
                    C6518a.m23606k(this, "正在转码，请稍后再试[1001]").m23623s();
                    return;
                } else {
                    m40159k8(hd2);
                    return;
                }
            }
            C6518a.m23606k(this, "正在转码，请稍后再试[1001]").m23623s();
            return;
        }
        if (C33960f.m137129e(data.getMsg())) {
            msg = "正在转码，请稍后再试[1002]";
        } else {
            msg = data.getMsg();
        }
        C6518a.m23606k(this, msg).m23623s();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 34561) {
            m40126N7();
            return;
        }
        if (requestCode == 34562) {
            if (resultCode == 0 && data != null) {
                this.f35517A = (CloudCopyRightResponse.CopyRight) data.getParcelableExtra("copyRight");
                return;
            }
            return;
        }
        if (requestCode == 34563) {
            EventBus.getDefault().post(new C10382r());
            finish();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws NumberFormatException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_cloud_details);
        this.f35554w = ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39761d();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f35550s = (CloudDiskFile1) extras.getParcelable("cloudFile");
            this.f35551t = (CloudUserAuthResponse.Data.UserAuth) extras.getParcelable("mUserAuth");
            this.f35552u = (MirrorConfig) extras.getParcelable("mirrorConfig");
            CloudDiskFile1 cloudDiskFile1 = this.f35550s;
            if (cloudDiskFile1 == null) {
                C6518a.m23606k(this, "无法打开该云盘资源").m23623s();
                finish();
                NBSAppInstrumentation.activityCreateEndIns();
                return;
            }
            if (cloudDiskFile1.getIsMirror() == 1) {
                if (C33960f.m137139o(this.f35550s.getFid()) && !C2987b.m4480a(this.f35550s.getFid())) {
                    C6518a.m23606k(this, "暂不支持打开非当前单位的云盘资源").m23623s();
                    finish();
                    NBSAppInstrumentation.activityCreateEndIns();
                    return;
                }
                C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig());
            }
            if (this.f35552u == null) {
                this.f35552u = new MirrorConfig(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig());
            }
            if (!C26117w.m106867s(this.f35550s.getName()) && this.f35550s.getName().lastIndexOf(C3734b.f7400h) == -1 && !C26117w.m106867s(this.f35550s.getSuffix())) {
                this.f35550s.setName(this.f35550s.getName() + C3734b.f7400h + this.f35550s.getSuffix());
            }
            this.f35556y = extras.getInt("forbidDownload", 0);
            this.f35557z = extras.getInt("canStartClass", 0);
            this.f35518B = extras.getInt("from", 0);
            String string = extras.getString("requestMap");
            if (C33960f.m137137m(string)) {
                this.f35520D = (Map) C0133a.m637b(string, HashMap.class);
            }
            this.f35519C = extras.getInt(CloudFragment.f35806r1, CloudFragment.CLOUD_TYPE.TYPE_PERSONAL_CLOUD.ordinal());
            this.f35521E = (YunPanAnalysis) extras.getParcelable("cloud_analysis");
        }
        initView();
        if (this.f35518B == 13107) {
            m40128P6();
        } else {
            m40148d8();
        }
        m40167y6();
        m40106A6();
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

    /* JADX WARN: Removed duplicated region for block: B:60:0x00ca  */
    /* renamed from: u7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m40164u7() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        String strEncode;
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            m40143Y6();
            return;
        }
        if (this.f35556y == 1) {
            m40127O7();
            return;
        }
        if (!C10355f0.m39469a0(this.f35550s) && !C10355f0.m39483h0(this.f35550s)) {
            if (C10355f0.m39437B0(this.f35550s) && !C26117w.m106867s(this.f35550s.getResid())) {
                if (this.f35529M != null) {
                    if (!m40121L6()) {
                        CloudDiskFile1 cloudDiskFile1 = this.f35529M;
                        if (cloudDiskFile1 != null && cloudDiskFile1.getShareInfo() == null) {
                            m40107C6();
                            return;
                        } else {
                            m40118J7();
                            return;
                        }
                    }
                    m40117I7();
                    return;
                }
                m40129P7(false);
                m40110E6(true);
                return;
            }
            m40168y7();
            return;
        }
        if (this.f35522F == 1) {
            m40168y7();
            return;
        }
        if (C10355f0.m39483h0(this.f35550s) && m40162p7()) {
            m40166x7(this.f35553v.getAbsolutePath());
            return;
        }
        if (C33960f.m137127c(this.f35550s.getPreview()) && C33960f.m137137m(this.f35550s.getObjectId())) {
            String strM4497r = "";
            if (!C33960f.m137137m(this.f35550s.getName())) {
                strEncode = "";
                if (this.f35550s.getIsMirror() == 1) {
                }
                this.f35550s.setPreview(C35305a.m140474e(strM4497r, AccountManager.m97946E().m97969F().getPuid(), this.f35550s.getObjectId(), strEncode));
            } else {
                try {
                    strEncode = URLEncoder.encode(this.f35550s.getName(), "UTF-8");
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
                if (this.f35550s.getIsMirror() == 1) {
                    strM4497r = C2987b.m4497r(this.f35550s.getFid(), this.f35550s.getIsMirror(), this.f35550s.getMirrorConfig());
                }
                this.f35550s.setPreview(C35305a.m140474e(strM4497r, AccountManager.m97946E().m97969F().getPuid(), this.f35550s.getObjectId(), strEncode));
            }
        }
        if (C33960f.m137127c(this.f35550s.getPreview())) {
            m40168y7();
        } else {
            m40113F7();
        }
    }

    /* renamed from: y7 */
    public final void m40168y7() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (!m40162p7()) {
            m40116H6();
            return;
        }
        if (C10355f0.m39459R(this.f35550s.getName())) {
            m40169z6();
        }
        m40166x7(this.f35553v.getAbsolutePath());
    }
}
