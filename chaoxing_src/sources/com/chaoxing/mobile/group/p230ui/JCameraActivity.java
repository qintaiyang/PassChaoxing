package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.core.util.Consumer;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.profileinstaller.ExecutorC1856c;
import androidx.window.java.layout.WindowInfoTrackerCallbackAdapter;
import androidx.window.layout.C2582a;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowLayoutInfo;
import be.C2947a;
import bw.C3029b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.composer.C6431e;
import com.chaoxing.android.media.composer.C6438l;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.camera.activity.MultiImagePreviewActivity;
import com.chaoxing.camera.listener.ErrorListener;
import com.chaoxing.camera.listener.JCameraListener;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.imageeditlibrary.EditorParams;
import com.chaoxing.imageeditlibrary.editimage.EditImageActivity;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.exam.live.ExamLiveManager;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.login.C16753a;
import com.chaoxing.mobile.main.branch.C16960q;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.mobile.webapp.jsprotocal.course.C22984e;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.theartofdev.edmodo.cropper.CropImage;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import org.android.agoo.message.MessageService;
import p20.C38876c;
import p620ha.C33617e;
import p681jc.C35133c;
import p878q9.C39258a;
import p899qv.C39327a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import r40.InterfaceC39432g;
import tc.C40272c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class JCameraActivity extends BaseActivity {

    /* renamed from: j */
    public static final int f53053j = 0;

    /* renamed from: k */
    public static final int f53054k = 1;

    /* renamed from: l */
    public static final int f53055l = 2;

    /* renamed from: m */
    public static final int f53056m = 1;

    /* renamed from: n */
    public static final int f53057n = 2;

    /* renamed from: o */
    public static final int f53058o = 3;

    /* renamed from: p */
    public static final int f53059p = 0;

    /* renamed from: q */
    public static final int f53060q = 1;

    /* renamed from: r */
    public static final int f53061r = 9;

    /* renamed from: s */
    public static final int f53062s = 30000;

    /* renamed from: t */
    public static final int f53063t = 65280;

    /* renamed from: u */
    public static final int f53064u = 65282;

    /* renamed from: v */
    public static final int f53065v = 65283;

    /* renamed from: w */
    public static final int f53066w = 65284;

    /* renamed from: x */
    public static final int f53067x = 62242;

    /* renamed from: y */
    public static final int f53068y = 62805;

    /* renamed from: a */
    public WindowInfoTrackerCallbackAdapter f53069a;

    /* renamed from: b */
    public LayoutStateChangeCallback f53070b;

    /* renamed from: c */
    public JCameraView f53071c;

    /* renamed from: d */
    public JCameraConfig f53072d;

    /* renamed from: f */
    public View f53074f;

    /* renamed from: h */
    public int f53076h;

    /* renamed from: e */
    public List<String> f53073e = new ArrayList();

    /* renamed from: g */
    public Semaphore f53075g = new Semaphore(1);

    /* renamed from: i */
    public boolean f53077i = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class LayoutStateChangeCallback implements Consumer<WindowLayoutInfo> {
        public LayoutStateChangeCallback() {
        }

        @Override // androidx.core.util.Consumer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(WindowLayoutInfo newLayoutInfo) {
            List<DisplayFeature> displayFeatures = newLayoutInfo.getDisplayFeatures();
            if (displayFeatures.size() == 0) {
                if (JCameraActivity.this.f53071c != null) {
                    JCameraActivity.this.f53071c.onPhoneStateChange(false);
                    return;
                }
                return;
            }
            for (DisplayFeature displayFeature : displayFeatures) {
                if (displayFeature instanceof FoldingFeature) {
                    FoldingFeature foldingFeature = (FoldingFeature) displayFeature;
                    if (!JCameraActivity.this.m58734i6(foldingFeature) && !JCameraActivity.this.m58732d6(foldingFeature) && JCameraActivity.this.m58733g6(foldingFeature)) {
                        if (JCameraActivity.this.f53071c != null) {
                            JCameraActivity.this.f53071c.onPhoneStateChange(true);
                        }
                        foldingFeature.getOrientation();
                        FoldingFeature.Orientation orientation = FoldingFeature.Orientation.HORIZONTAL;
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$a */
    public class C15204a implements InterfaceC40498c<Uri> {

        /* renamed from: a */
        public final /* synthetic */ Uri f53079a;

        public C15204a(final Uri val$videoUri) {
            this.f53079a = val$videoUri;
        }

        /* renamed from: a */
        public Uri m58742a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C16960q.m65651a().m65654d(JCameraActivity.this)) {
                C33617e.m135923r(JCameraActivity.this, this.f53079a);
            }
            Uri uri = this.f53079a;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uri;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Uri doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Uri uriM58742a = m58742a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return uriM58742a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$b */
    public class DialogInterfaceOnClickListenerC15205b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15205b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            JCameraActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$c */
    public class DialogInterfaceOnClickListenerC15206c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Activity f53082a;

        public DialogInterfaceOnClickListenerC15206c(final Activity val$activity) {
            this.f53082a = val$activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            JCameraActivity.this.m58729Z5(this.f53082a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$d */
    public class RunnableC15207d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$imageFile;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                JCameraActivity.this.f53073e.clear();
                JCameraActivity.this.f53073e.addAll(RunnableC15207d.this.val$imageFile);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC15207d(final List val$imageFile) {
            this.val$imageFile = val$imageFile;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = this.val$imageFile.iterator();
            while (it.hasNext()) {
                C40272c.m163519g((String) it.next());
                it.remove();
            }
            JCameraActivity.this.getWeakHandler().post(new a());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$e */
    public class C15208e implements C16753a.c {
        public C15208e() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.c
        /* renamed from: a */
        public void mo35347a() {
            JCameraActivity.this.m58737p6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$f */
    public class C15209f implements C16753a.d {
        public C15209f() {
        }

        @Override // com.chaoxing.mobile.login.C16753a.d
        public void onCancel() {
            JCameraActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$g */
    public class C15210g implements InterfaceC39432g<Boolean> {
        public C15210g() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean aBoolean) throws Exception {
            if (aBoolean.booleanValue()) {
                JCameraActivity.this.m58684K5();
                return;
            }
            C2947a.m4223g(C22984e.f84846m).postValue("102");
            JCameraActivity jCameraActivity = JCameraActivity.this;
            jCameraActivity.m58740t6(jCameraActivity, jCameraActivity.getResources().getString(C8207R.string.camera_no_pression_title), JCameraActivity.this.getResources().getString(C8207R.string.public_permission_camera));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$h */
    public class C15211h implements ErrorListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!JCameraActivity.m58694e6()) {
                    C6518a.m23606k(JCameraActivity.this, JCameraActivity.this.getResources().getString(C8207R.string.camera_occupied)).m23623s();
                    JCameraActivity.this.finish();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                JCameraActivity jCameraActivity = JCameraActivity.this;
                jCameraActivity.m58740t6(jCameraActivity, jCameraActivity.getResources().getString(C8207R.string.camera_no_pression_title), JCameraActivity.this.getResources().getString(C8207R.string.public_permission_camera));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15211h() {
        }

        @Override // com.chaoxing.camera.listener.ErrorListener
        public void onError() {
            if (JCameraActivity.this.isFinishing()) {
                return;
            }
            JCameraActivity.this.runOnUiThread(new a());
        }

        @Override // com.chaoxing.camera.listener.ErrorListener
        public void singerOptartionToast() {
            if (C26117w.m106865q(JCameraActivity.this.f53072d.getSingleOptMessage())) {
                return;
            }
            JCameraActivity jCameraActivity = JCameraActivity.this;
            C6518a.m23606k(jCameraActivity, jCameraActivity.f53072d.getSingleOptMessage()).m23618n(17, 0, 0).m23623s();
        }

        @Override // com.chaoxing.camera.listener.ErrorListener
        public void AudioPermissionError(String str) {
            C6335d.m22919d().mo22909i("CJT", "AudioPermissionError");
            if (JCameraActivity.this.isFinishing()) {
                return;
            }
            if (C26117w.m106865q(str)) {
                str = "AudioPermissionError";
            }
            C6518a.m23606k(JCameraActivity.this, str).m23618n(17, 0, 0).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i */
    public class C15212i implements JCameraListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i$a */
        public class a implements InterfaceC40499d<Uri> {

            /* renamed from: a */
            public final /* synthetic */ Uri f53089a;

            public a(final Uri val$uri) {
                this.f53089a = val$uri;
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Uri mediaUri) {
                if (mediaUri == null) {
                    JCameraActivity.this.m58722R5();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f53089a);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(mediaUri);
                JCameraActivity.this.m58726W5(1, arrayList, arrayList2, null, "");
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
                JCameraActivity.this.m58722R5();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i$b */
        public class b implements InterfaceC40498c<Uri> {

            /* renamed from: a */
            public final /* synthetic */ Bitmap f53091a;

            /* renamed from: b */
            public final /* synthetic */ String f53092b;

            /* renamed from: c */
            public final /* synthetic */ Uri f53093c;

            public b(final Bitmap val$bitmap, final String val$filePath, final Uri val$uri) {
                this.f53091a = val$bitmap;
                this.f53092b = val$filePath;
                this.f53093c = val$uri;
            }

            /* renamed from: a */
            public Uri m58745a() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                C26119y.m106933l0(this.f53091a, this.f53092b, Bitmap.CompressFormat.JPEG, JCameraActivity.this.f53072d.getCaptureQuality());
                if (JCameraActivity.this.m58706r6()) {
                    Uri uriM135919n = C33617e.m135919n(JCameraActivity.this, this.f53091a);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return uriM135919n;
                }
                Uri uri = this.f53093c;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uri;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Uri doInBackground() throws Throwable {
                NBSRunnableInstrumentation.preRunMethod(this);
                Uri uriM58745a = m58745a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return uriM58745a;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i$c */
        public class c implements InterfaceC40499d<Boolean> {

            /* renamed from: a */
            public final /* synthetic */ Uri f53095a;

            /* renamed from: b */
            public final /* synthetic */ String f53096b;

            public c(final Uri val$uri, final String val$url) {
                this.f53095a = val$uri;
                this.f53096b = val$url;
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Boolean success) throws IllegalStateException {
                if (JCameraActivity.this.f53072d.isVideoNeedCompress()) {
                    JCameraActivity.this.m58716G5(2, this.f53095a, this.f53096b);
                } else {
                    JCameraActivity.this.m58723T5(2, this.f53095a, Uri.fromFile(new File(this.f53096b)));
                }
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i$d */
        public class d implements InterfaceC40498c<Boolean> {

            /* renamed from: a */
            public final /* synthetic */ Bitmap f53098a;

            /* renamed from: b */
            public final /* synthetic */ String f53099b;

            public d(final Bitmap val$firstFrame, final String val$filePath) {
                this.f53098a = val$firstFrame;
                this.f53099b = val$filePath;
            }

            /* renamed from: a */
            public Boolean m58747a() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Boolean boolValueOf = Boolean.valueOf(C26119y.m106933l0(this.f53098a, this.f53099b, Bitmap.CompressFormat.JPEG, 80));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolValueOf;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Boolean doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Boolean boolM58747a = m58747a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolM58747a;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i$e */
        public class e implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$bitmap;
            final /* synthetic */ String val$filePath;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i$e$a */
            public class a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    String str = JCameraActivity.this.f53072d.getImageHome() + JCameraActivity.this.m58720O5();
                    EditorParams editorParams = new EditorParams();
                    editorParams.setImageUri(Uri.fromFile(new File(e.this.val$filePath)));
                    editorParams.setOutputPath(str);
                    editorParams.setShowMenu(0);
                    editorParams.setInsertGallery(false);
                    JCameraActivity.this.startActivityForResult(C35133c.m139305e(JCameraActivity.this, editorParams), 65280);
                    JCameraActivity.this.f53073e.add(e.this.val$filePath);
                    JCameraActivity.this.f53075g.release();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public e(final Bitmap val$bitmap, final String val$filePath) {
                this.val$bitmap = val$bitmap;
                this.val$filePath = val$filePath;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C26119y.m106935m0(this.val$bitmap, this.val$filePath);
                JCameraActivity.this.getWeakHandler().post(new a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i$f */
        public class f implements InterfaceC40499d<Boolean> {

            /* renamed from: a */
            public final /* synthetic */ Uri f53101a;

            public f(final Uri val$uri) {
                this.f53101a = val$uri;
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(Boolean success) {
                if (success.booleanValue()) {
                    if (JCameraActivity.this.f53072d.getCutImageConfig().aspectY == JCameraActivity.this.f53072d.getCutImageConfig().aspectX) {
                        C15916q.m61439e(JCameraActivity.this, this.f53101a.toString(), JCameraActivity.this.f53072d.getCutImageConfig().aspectX, JCameraActivity.this.f53072d.getCutImageConfig().aspectY, JCameraActivity.this.f53072d.getCutImageConfig().maxPx, JCameraActivity.this.f53072d.getCutImageConfig().maxPx, JCameraActivity.this.f53072d.getCutImageConfig().fitScreenWidth, 203);
                    } else {
                        C15916q.m61437c(JCameraActivity.this, this.f53101a.toString(), JCameraActivity.this.f53072d.getCutImageConfig().aspectX, JCameraActivity.this.f53072d.getCutImageConfig().aspectY, JCameraActivity.this.f53072d.getCutImageConfig().fitScreenWidth, 203);
                    }
                }
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable throwable) {
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i$g */
        public class g implements InterfaceC40498c<Boolean> {

            /* renamed from: a */
            public final /* synthetic */ Bitmap f53103a;

            /* renamed from: b */
            public final /* synthetic */ String f53104b;

            public g(final Bitmap val$bitmap, final String val$filePath) {
                this.f53103a = val$bitmap;
                this.f53104b = val$filePath;
            }

            /* renamed from: a */
            public Boolean m58749a() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Boolean boolValueOf = Boolean.valueOf(C26119y.m106933l0(this.f53103a, this.f53104b, Bitmap.CompressFormat.JPEG, JCameraActivity.this.f53072d.getCaptureQuality()));
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolValueOf;
            }

            @Override // p985ud.InterfaceC40498c
            public /* bridge */ /* synthetic */ Boolean doInBackground() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Boolean boolM58749a = m58749a();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return boolM58749a;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$i$h */
        public class h implements InterfaceC39432g<Boolean> {
            public h() {
            }

            @Override // r40.InterfaceC39432g
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(Boolean aBoolean) throws Exception {
                if (!aBoolean.booleanValue()) {
                    JCameraActivity jCameraActivity = JCameraActivity.this;
                    jCameraActivity.m58740t6(jCameraActivity, jCameraActivity.getResources().getString(C8207R.string.camera_no_pression_title), JCameraActivity.this.getResources().getString(C8207R.string.public_permission_record_audio));
                }
            }
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void captureSuccess(Bitmap bitmap) {
            if (bitmap == null) {
                JCameraActivity.this.finish();
                JCameraActivity.this.m58722R5();
            }
            String str = JCameraActivity.this.f53072d.getImageHome() + JCameraActivity.this.m58720O5();
            Uri uriFromFile = Uri.fromFile(new File(str));
            C40496a.m164887c().mo31222a(new b(bitmap, str, uriFromFile)).mo31204a(JCameraActivity.this, new a(uriFromFile));
        }

        public C15212i() {
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public boolean hasAudioPermission() {
            if (ContextCompat.checkSelfPermission(JCameraActivity.this, "android.permission.RECORD_AUDIO") == 0) {
                return true;
            }
            new C38876c(JCameraActivity.this).m158743q("android.permission.RECORD_AUDIO", "android.permission.CAMERA").subscribe(new h());
            return false;
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void onCaptureMultipleImages(List<Uri> list) {
            if (list == null || list.isEmpty()) {
                JCameraActivity.this.finish();
                return;
            }
            Collections.reverse(list);
            if (JCameraActivity.this.f53076h == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal() || JCameraActivity.this.f53076h == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal()) {
                JCameraActivity.this.m58728Y5(list);
            } else {
                JCameraActivity.this.m58724U5(1, list, null);
            }
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void onCaptureOcr(Bitmap bitmap, boolean isVertical, int angle) {
            JCameraActivity.this.m58738q6(bitmap, isVertical, angle);
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void onQuickCapture(Bitmap bitmap) {
            String str = JCameraActivity.this.f53072d.getImageHome() + JCameraActivity.this.m58720O5();
            C40496a.m164887c().mo31222a(new g(bitmap, str)).mo31204a(JCameraActivity.this, new f(Uri.fromFile(new File(str))));
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void openHistoryView() {
            JCameraActivity.this.m58735n6();
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void openPreviewActivity(ArrayList allImage) {
            Intent intent = new Intent(JCameraActivity.this, (Class<?>) MultiImagePreviewActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("images", allImage);
            intent.putExtras(bundle);
            JCameraActivity.this.startActivityForResult(intent, 65284);
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void quit() {
            JCameraActivity.this.onBackPressed();
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void recordSuccess(String url, Bitmap firstFrame) {
            String str = JCameraActivity.this.f53072d.getImageHome() + JCameraActivity.this.m58720O5();
            C40496a.m164887c().mo31222a(new d(firstFrame, str)).mo31204a(JCameraActivity.this, new c(Uri.fromFile(new File(str)), url));
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void editImage(Bitmap bitmap) {
            if (!CommonUtils.isFastClick() && bitmap != null && JCameraActivity.this.f53075g.tryAcquire()) {
                File file = new File(JCameraActivity.this.f53072d.getImageHome() + "edit");
                if (!file.exists()) {
                    file.mkdirs();
                }
                new Thread(new e(bitmap, JCameraActivity.this.f53072d.getImageHome() + "edit" + File.separator + JCameraActivity.this.m58721P5())).start();
            }
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void openGallery() {
            AlbumSelector.C7438b c7438bM27593c = AlbumSelector.m27593c();
            c7438bM27593c.m27601d(0);
            c7438bM27593c.m27605h(true);
            c7438bM27593c.m27603f(new ArrayList());
            c7438bM27593c.m27606i(AlbumSelector.UriMode.MEDIA);
            if (JCameraActivity.this.f53076h == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal()) {
                c7438bM27593c.m27604g(1);
                c7438bM27593c.m27602e(1);
            } else {
                c7438bM27593c.m27604g(20);
                c7438bM27593c.m27602e(20);
            }
            c7438bM27593c.m27609l(JCameraActivity.this, 62242);
        }

        @Override // com.chaoxing.camera.listener.JCameraListener
        public void captureSuccess(ArrayList<Uri> list) {
            if (list != null && !list.isEmpty()) {
                JCameraActivity.this.m58724U5(1, list, null);
            } else {
                JCameraActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$j */
    public class C15213j implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Uri f53107a;

        /* renamed from: b */
        public final /* synthetic */ boolean f53108b;

        /* renamed from: c */
        public final /* synthetic */ int f53109c;

        public C15213j(final Uri val$uri, final boolean val$isVertical, final int val$angle) {
            this.f53107a = val$uri;
            this.f53108b = val$isVertical;
            this.f53109c = val$angle;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean success) {
            if (success.booleanValue()) {
                JCameraActivity.this.m58736o6(this.f53107a, this.f53108b, this.f53109c);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$k */
    public class C15214k implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Bitmap f53111a;

        /* renamed from: b */
        public final /* synthetic */ String f53112b;

        public C15214k(final Bitmap val$bitmap, final String val$filePath) {
            this.f53111a = val$bitmap;
            this.f53112b = val$filePath;
        }

        /* renamed from: a */
        public Boolean m58752a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(C26119y.m106933l0(this.f53111a, this.f53112b, Bitmap.CompressFormat.JPEG, JCameraActivity.this.f53072d.getCaptureQuality()));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM58752a = m58752a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM58752a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$l */
    public class C15215l implements C6438l.c {

        /* renamed from: a */
        public final /* synthetic */ int f53114a;

        /* renamed from: b */
        public final /* synthetic */ Uri f53115b;

        /* renamed from: c */
        public final /* synthetic */ Uri f53116c;

        public C15215l(final int val$optModeCamera, final Uri val$imageUri, final Uri val$srcVideoUri) {
            this.f53114a = val$optModeCamera;
            this.f53115b = val$imageUri;
            this.f53116c = val$srcVideoUri;
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: b */
        public void mo23414b(@NonNull File outputFile) {
            JCameraActivity.this.f53074f.setVisibility(8);
            if (!outputFile.exists()) {
                JCameraActivity.this.m58723T5(this.f53114a, this.f53115b, this.f53116c);
            } else {
                JCameraActivity.this.m58723T5(this.f53114a, this.f53115b, Uri.fromFile(outputFile));
            }
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: c */
        public void mo23415c(@Nullable Exception exception) {
            JCameraActivity.this.f53074f.setVisibility(8);
            JCameraActivity.this.m58723T5(this.f53114a, this.f53115b, this.f53116c);
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onProgress(double progress) throws IllegalStateException {
            if (JCameraActivity.this.f53077i) {
                JCameraActivity.this.f53071c.onPause();
                JCameraActivity.this.f53074f.setVisibility(0);
                JCameraActivity.this.f53077i = false;
            }
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: a */
        public void mo23413a(long timeUs) {
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onCanceled() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JCameraActivity$m */
    public class C15216m implements InterfaceC40499d<Uri> {
        public C15216m() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Uri uri) {
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0010  */
    /* renamed from: e6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m58694e6() {
        Camera cameraOpen;
        boolean z11;
        Camera camera = null;
        try {
            cameraOpen = Camera.open();
        } catch (Exception unused) {
        }
        try {
            cameraOpen.takePicture(null, null, null);
            z11 = true;
        } catch (Exception unused2) {
            camera = cameraOpen;
            cameraOpen = camera;
            z11 = false;
            if (z11) {
            }
            return z11;
        }
        if (z11) {
            cameraOpen.release();
        }
        return z11;
    }

    /* renamed from: R5 */
    public final void m58722R5() {
        setResult(0);
        finish();
    }

    /* renamed from: I5 */
    private Bitmap m58683I5(String filePath) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inJustDecodeBounds = false;
        return NBSBitmapFactoryInstrumentation.decodeFile(filePath, options);
    }

    /* renamed from: c6 */
    private void m58692c6() {
        View viewFindViewById = findViewById(C8207R.id.rl_loading);
        this.f53074f = viewFindViewById;
        viewFindViewById.setVisibility(8);
    }

    /* renamed from: j6 */
    public static void m58700j6(Activity activity, JCameraConfig config, int requestCode) {
        if (activity == null) {
            return;
        }
        ExamLiveManager.C12195a c12195a = ExamLiveManager.f41967n;
        if (c12195a.m47106d()) {
            c12195a.m47110h(true);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(JCameraConfig.TAG_CONFIG, config);
        Intent intent = new Intent(activity, (Class<?>) JCameraActivity.class);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: k6 */
    public static void m58701k6(Fragment fragment, JCameraConfig config, int requestCode) {
        if (fragment == null) {
            return;
        }
        ExamLiveManager.C12195a c12195a = ExamLiveManager.f41967n;
        if (c12195a.m47106d()) {
            c12195a.m47110h(true);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(JCameraConfig.TAG_CONFIG, config);
        Intent intent = new Intent(fragment.getContext(), (Class<?>) JCameraActivity.class);
        intent.putExtras(bundle);
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: m6 */
    public static Intent m58703m6(Context context, JCameraConfig config) {
        ExamLiveManager.C12195a c12195a = ExamLiveManager.f41967n;
        if (c12195a.m47106d()) {
            c12195a.m47110h(true);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable(JCameraConfig.TAG_CONFIG, config);
        Intent intent = new Intent(context, (Class<?>) JCameraActivity.class);
        intent.putExtras(bundle);
        return intent;
    }

    /* renamed from: F5 */
    public final void m58715F5() {
        new C38876c(this).m158743q("android.permission.CAMERA").subscribe(new C15210g());
    }

    /* renamed from: G5 */
    public final void m58716G5(int optModeCamera, Uri imageUri, String videoPath) throws IllegalStateException {
        JCameraView jCameraView = this.f53071c;
        if (jCameraView != null) {
            jCameraView.stopVideo();
        }
        Uri uriFromFile = Uri.fromFile(new File(videoPath));
        new File(this.f53072d.getVideoHome() + m58719L5());
        C6431e.m23384c(this).m23370d(uriFromFile).m23402a(540).m23405d(new C15215l(optModeCamera, imageUri, uriFromFile)).m23410i();
        this.f53077i = true;
    }

    /* renamed from: H5 */
    public final Bitmap m58717H5(Bitmap bitmap, boolean isVertical, int angle) {
        if (isVertical) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(bitmap.getHeight(), bitmap.getWidth());
        matrix.setRotate(360 - angle, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    /* renamed from: J5 */
    public final void m58718J5() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f53073e);
        new Thread(new RunnableC15207d(arrayList)).start();
    }

    /* renamed from: L5 */
    public final String m58719L5() {
        return new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + ".mp4";
    }

    /* renamed from: O5 */
    public final String m58720O5() {
        return new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date()) + C19747o.f72588d;
    }

    /* renamed from: P5 */
    public final String m58721P5() {
        return "img_" + new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
    }

    /* renamed from: U5 */
    public final void m58724U5(int optModeCamera, List<Uri> uris, Uri videoUri) {
        m58725V5(optModeCamera, uris, videoUri, "");
    }

    /* renamed from: V5 */
    public final void m58725V5(int optModeCamera, List<Uri> uris, Uri videoUri, String ocrText) {
        JCameraResult jCameraResult = new JCameraResult();
        jCameraResult.setImageUris(uris);
        jCameraResult.setOptMode(optModeCamera);
        jCameraResult.setVideoUri(videoUri);
        jCameraResult.setOcrResult(ocrText);
        Intent intent = new Intent();
        intent.putExtra("data", jCameraResult);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: W5 */
    public final void m58726W5(int optModeCamera, List<Uri> uris, List<Uri> mediaUris, Uri videoUri, String ocrText) {
        JCameraResult jCameraResult = new JCameraResult();
        jCameraResult.setImageUris(uris);
        jCameraResult.setOptMode(optModeCamera);
        jCameraResult.setVideoUri(videoUri);
        jCameraResult.setOcrResult(ocrText);
        jCameraResult.setMediaUris(mediaUris);
        Intent intent = new Intent();
        intent.putExtra("data", jCameraResult);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: X5 */
    public final void m58727X5(List<Uri> uris, int type) {
        JCameraResult jCameraResult = new JCameraResult();
        jCameraResult.setImageUris(uris);
        Intent intent = new Intent();
        intent.putExtra("data", jCameraResult);
        intent.putExtra("type", type);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: Y5 */
    public final void m58728Y5(List<Uri> uris) {
        JCameraResult jCameraResult = new JCameraResult();
        jCameraResult.setImageUris(uris);
        Intent intent = new Intent();
        intent.putExtra("data", jCameraResult);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: Z5 */
    public final void m58729Z5(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", C6759c.m24570a().getPackageName(), null));
        startActivityForResult(intent, 65282);
    }

    /* renamed from: a6 */
    public final void m58730a6() {
        JCameraView jCameraView = (JCameraView) findViewById(C8207R.id.jcameraview);
        this.f53071c = jCameraView;
        jCameraView.doInitView();
        this.f53071c.setSaveVideoPath(this.f53072d.getVideoHome());
        this.f53071c.setCaptureType(this.f53072d.getCaptureType());
        this.f53071c.setRecordType(this.f53072d.getRecordType());
        this.f53071c.setCameraId(this.f53072d.getCameraId());
        this.f53071c.setShowEditButton(this.f53072d.isShowEditButton());
        this.f53071c.setMaxPreviewWith(this.f53072d.getMaxPreviewWith());
        this.f53071c.setMediaQuality(JCameraView.MEDIA_QUALITY_MIDDLE);
        if (this.f53072d.getMaxPreviewWith() <= 0) {
            this.f53072d.setMaxPreviewWith(1200);
        }
        this.f53071c.setMaxPreviewWith(this.f53072d.getMaxPreviewWith());
        JCameraConfig jCameraConfig = this.f53072d;
        int showMode = (jCameraConfig != null && jCameraConfig.getShowMode() > 0) ? this.f53072d.getShowMode() : JCameraView.CameraSupportType.SHOW_MODE_DEFAULT.ordinal();
        this.f53076h = showMode;
        this.f53071c.setShowMode(showMode, this.f53072d.getMaxImage());
        if (this.f53076h == JCameraView.CameraSupportType.SHOW_MODE_WITH_MULTI_IMAGES.ordinal()) {
            this.f53071c.setMaxMultiImageSize(this.f53072d.getMaxImage());
        }
        if (this.f53072d.getClickRecord() == 1) {
            this.f53071c.setFeatures(257);
        } else {
            this.f53071c.setFeatures(this.f53072d.getStatus());
        }
        this.f53071c.setDuration(this.f53072d.getDuration());
        this.f53071c.setShouldStopVideo(true ^ this.f53072d.isVideoNeedCompress());
        this.f53071c.setErrorLisenter(new C15211h());
        this.f53071c.setJCameraLisenter(new C15212i());
    }

    /* renamed from: d6 */
    public final boolean m58732d6(FoldingFeature foldFeature) {
        return foldFeature != null && foldFeature.getState() == FoldingFeature.State.HALF_OPENED && foldFeature.getOrientation() == FoldingFeature.Orientation.VERTICAL;
    }

    /* renamed from: g6 */
    public final boolean m58733g6(FoldingFeature foldFeature) {
        return foldFeature != null && foldFeature.getState() == FoldingFeature.State.FLAT;
    }

    /* renamed from: i6 */
    public final boolean m58734i6(FoldingFeature foldFeature) {
        return foldFeature != null && foldFeature.getState() == FoldingFeature.State.HALF_OPENED && foldFeature.getOrientation() == FoldingFeature.Orientation.HORIZONTAL;
    }

    /* renamed from: n6 */
    public final void m58735n6() {
        C22799v0.m91519a(getApplicationContext(), this.f53076h == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_SCAN.ordinal() ? "https://appcd.chaoxing.com/pdf-convert/history?appId=app_scan" : this.f53076h == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ERASE.ordinal() ? "https://appcd.chaoxing.com/pdf-convert/history?appId=app_sjcc" : "");
    }

    /* renamed from: o6 */
    public final void m58736o6(Uri uri, boolean isVertical, int angle) {
        Intent intent = new Intent(this, (Class<?>) OcrResultActivity.class);
        intent.putExtra("uri", uri);
        intent.putExtra("isVertical", isVertical);
        intent.putExtra("angle", angle);
        intent.putExtra("showMode", this.f53076h);
        startActivityForResult(intent, 65283);
        overridePendingTransition(0, 0);
    }

    /* renamed from: p6 */
    public final void m58737p6() {
        if (Build.VERSION.SDK_INT >= 23) {
            m58715F5();
        } else {
            m58684K5();
        }
    }

    /* renamed from: q6 */
    public final void m58738q6(Bitmap bitmap, boolean isVertical, int angle) {
        String str = this.f53072d.getImageHome() + m58720O5();
        Uri uriFromFile = Uri.fromFile(new File(str));
        JCameraView jCameraView = this.f53071c;
        if (jCameraView != null) {
            jCameraView.setBitmap(m58717H5(bitmap, isVertical, angle), ImageView.ScaleType.FIT_XY);
            this.f53071c.setIvHolderVisible(0);
        }
        C40496a.m164887c().mo31222a(new C15214k(bitmap, str)).mo31204a(this, new C15213j(uriFromFile, isVertical, angle));
    }

    /* renamed from: t6 */
    public final void m58740t6(Activity activity, String title, String message) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(activity);
        customerDialog.m24879v(title);
        customerDialog.m24858C(message);
        customerDialog.m24867L(C8207R.string.camera_no_pression_open_setting, new DialogInterfaceOnClickListenerC15206c(activity)).m24862G(C8207R.string.comment_cancle, new DialogInterfaceOnClickListenerC15205b());
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K5 */
    public void m58684K5() {
        m58731b6();
        m58730a6();
        m58692c6();
        C2947a.m4223g(C22984e.f84846m).postValue(MessageService.MSG_DB_COMPLETE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r6 */
    public boolean m58706r6() {
        if (C16960q.m65651a().m65653c(this) && this.f53072d.getSaveToGallery() == 1) {
            return true;
        }
        return false;
    }

    private void setSystemUI() {
        Window window = getWindow();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        WindowCompat.setDecorFitsSystemWindows(window, false);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window, window.getDecorView());
        insetsController.hide(WindowInsetsCompat.Type.statusBars());
        insetsController.setSystemBarsBehavior(2);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        if (i11 >= 26) {
            insetsController.setAppearanceLightStatusBars(false);
        } else if (i11 >= 23) {
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 8192);
        }
        if (i11 >= 26) {
            insetsController.setAppearanceLightNavigationBars(false);
        } else if (i11 >= 23) {
            window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 16);
        }
    }

    /* renamed from: T5 */
    public final void m58723T5(int optModeCamera, Uri uri, Uri videoUri) {
        m58739s6(videoUri);
        JCameraResult jCameraResult = new JCameraResult();
        ArrayList arrayList = new ArrayList();
        arrayList.add(uri);
        jCameraResult.setImageUris(arrayList);
        jCameraResult.setOptMode(optModeCamera);
        jCameraResult.setVideoUri(videoUri);
        Intent intent = new Intent();
        intent.putExtra("data", jCameraResult);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: b6 */
    public final void m58731b6() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.f53072d = (JCameraConfig) extras.getParcelable(JCameraConfig.TAG_CONFIG);
        }
        if (this.f53072d == null) {
            JCameraConfig jCameraConfig = new JCameraConfig();
            this.f53072d = jCameraConfig;
            jCameraConfig.setMaxPreviewWith(1200);
        }
        if (C26117w.m106865q(this.f53072d.getImageHome())) {
            JCameraConfig jCameraConfig2 = this.f53072d;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C39258a.m159704f(this).getDirectory().getAbsolutePath());
            String str = File.separator;
            sb2.append(str);
            sb2.append("camera");
            sb2.append(str);
            sb2.append("images");
            sb2.append(str);
            jCameraConfig2.setImageHome(sb2.toString());
        }
        if (C26117w.m106865q(this.f53072d.getVideoHome())) {
            JCameraConfig jCameraConfig3 = this.f53072d;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(C39258a.m159704f(this).getDirectory().getAbsolutePath());
            String str2 = File.separator;
            sb3.append(str2);
            sb3.append("camera");
            sb3.append(str2);
            sb3.append(C3029b.f3314i);
            sb3.append(str2);
            jCameraConfig3.setVideoHome(sb3.toString());
        }
        File file = new File(this.f53072d.getImageHome());
        File file2 = new File(this.f53072d.getVideoHome());
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file2.exists()) {
            file2.mkdirs();
        }
        if (this.f53072d.getMaxImage() == 0) {
            this.f53072d.setMaxImage(9);
        }
        if (this.f53072d.getDuration() <= 0) {
            this.f53072d.setDuration(30000);
        }
        if (this.f53072d.getStatus() == 0) {
            this.f53072d.setStatus(260);
        }
        if (this.f53072d.getCutImageConfig() == null) {
            this.f53072d.setCutImageConfig(new JCameraConfig.CutImageConfig());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bitmap bitmapM58683I5;
        JCameraView jCameraView;
        JCameraView jCameraView2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65280) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra(EditImageActivity.f23951V);
                if (data.getBooleanExtra(EditImageActivity.f23952W, false)) {
                    if (!C26117w.m106867s(stringExtra) && new File(stringExtra).exists()) {
                        Bitmap bitmapM58683I52 = m58683I5(stringExtra);
                        if (bitmapM58683I52 != null && (jCameraView2 = this.f53071c) != null) {
                            jCameraView2.setBitmap(bitmapM58683I52);
                            this.f53071c.setIvHolderVisible(0);
                        }
                    } else {
                        return;
                    }
                } else {
                    List<String> list = this.f53073e;
                    if (list != null && !list.isEmpty() && (bitmapM58683I5 = m58683I5(this.f53073e.get(0))) != null && (jCameraView = this.f53071c) != null) {
                        jCameraView.setBitmap(bitmapM58683I5);
                    }
                }
            }
            m58718J5();
            return;
        }
        if (requestCode == 65282) {
            m58684K5();
            return;
        }
        if (requestCode == 203) {
            CropImage.ActivityResult activityResultM123342c = CropImage.m123342c(data);
            if (resultCode == -1) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(activityResultM123342c.getUri());
                if (m58706r6()) {
                    C33617e.m135921p(this, activityResultM123342c.getUri());
                }
                m58724U5(1, arrayList, null);
                return;
            }
            return;
        }
        if (requestCode == 65283) {
            if (resultCode == -1) {
                if (data != null) {
                    setResult(-1, data);
                }
                finish();
                return;
            }
            return;
        }
        if (requestCode == 65284) {
            if (data != null) {
                ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("images");
                if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty() && resultCode == -1) {
                    this.f53071c.updateImageList(parcelableArrayListExtra);
                    if (parcelableArrayListExtra.isEmpty()) {
                        finish();
                        return;
                    } else {
                        m58724U5(1, parcelableArrayListExtra, null);
                        return;
                    }
                }
                this.f53071c.updateImageList(parcelableArrayListExtra);
                return;
            }
            return;
        }
        if (requestCode == 62242 && data != null && resultCode == -1) {
            if (this.f53076h == JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR_ONLY.ordinal()) {
                m58736o6(AlbumSelector.m27595e(data).getSelectedList().get(0), true, 0);
            } else {
                m58727X5(AlbumSelector.m27595e(data).getSelectedList(), 1);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        setResult(62805);
        C2947a.m4223g(C22984e.f84846m).postValue("102");
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_jcamera);
        if (Build.VERSION.SDK_INT >= 24) {
            this.f53070b = new LayoutStateChangeCallback();
            this.f53069a = new WindowInfoTrackerCallbackAdapter(C2582a.m2323b(this));
        }
        if (C39327a.f143011Q) {
            C16753a.m64943d(this, "当前账号暂未实名认证，根据法律法规规定，使用上传图片/视频到云盘功能时，需要您上传身份信息完成实名认证。", new C15208e(), new C15209f());
        } else {
            m58737p6();
        }
        setSystemUI();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws IllegalStateException {
        super.onPause();
        JCameraView jCameraView = this.f53071c;
        if (jCameraView != null) {
            jCameraView.onPause();
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws IllegalStateException {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        JCameraView jCameraView = this.f53071c;
        if (jCameraView != null) {
            if (jCameraView.isEditing()) {
                this.f53071c.setIvHolderVisible(0);
            } else {
                this.f53071c.onResume();
                this.f53071c.setIvHolderVisible(8);
                this.f53071c.showSwitchButton();
            }
        }
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        if (Build.VERSION.SDK_INT >= 24) {
            this.f53069a.addWindowLayoutInfoListener((Activity) this, (Executor) new ExecutorC1856c(), (Consumer<WindowLayoutInfo>) this.f53070b);
        }
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        if (Build.VERSION.SDK_INT >= 24) {
            this.f53069a.removeWindowLayoutInfoListener(this.f53070b);
        }
    }

    /* renamed from: s6 */
    public final void m58739s6(Uri videoUri) {
        C40496a.m164887c().mo31222a(new C15204a(videoUri)).mo31204a(this, new C15216m());
    }
}
