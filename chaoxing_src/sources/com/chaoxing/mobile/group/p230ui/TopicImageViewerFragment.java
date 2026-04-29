package com.chaoxing.mobile.group.p230ui;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import bf.C2970w;
import bi.C2976a;
import bi.C2983h;
import bw.C3030c;
import com.bumptech.glide.C5414j;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.ComponentCallbacks2C5415k;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.C5576h;
import com.bumptech.glide.request.InterfaceC5575g;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.scan.C6475c;
import com.chaoxing.android.scan.ScanResult;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.ChildFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.imageeditlibrary.C7489R;
import com.chaoxing.imageeditlibrary.EditorParams;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8738k1;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10365p;
import com.chaoxing.mobile.clouddisk.C10400s;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.IllegalParams;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.forward.ForwardActivity;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14197o;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerFragment;
import com.chaoxing.mobile.main.C16968f;
import com.chaoxing.mobile.main.branch.C16960q;
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.ocr.OcrCropImageActivity;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.ImageViewState;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.fanzhou.C25727R;
import com.fanzhou.common.PreviewConfig;
import com.fanzhou.glide.C25832h;
import com.fanzhou.glide.InterfaceC25833i;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import ie.C33964j;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import l30.C37316a;
import nf.C37949f;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONException;
import org.json.JSONObject;
import p006a5.C0096f;
import p1063wv.C41244e;
import p1133ys.C41761b;
import p1144z3.InterfaceC41863p;
import p1157zh.InterfaceC41941b;
import p20.C38875b;
import p20.C38876c;
import p509d9.InterfaceC32467c;
import p510da.C32512d;
import p540e9.C32778a;
import p571fa.HandlerC33023b;
import p620ha.C33617e;
import p678j9.C35095f;
import p681jc.C35133c;
import p681jc.InterfaceC35134d;
import p758m3.InterfaceC37612b;
import p812of.C38141a;
import p878q9.C39258a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import pl.droidsonroids.gif.GifImageView;
import r40.InterfaceC39432g;
import tc.C40272c;
import tf.C40281c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicImageViewerFragment extends BaseFragment implements InterfaceC32467c, ViewTreeObserver.OnPreDrawListener {

    /* renamed from: A1 */
    public static final int f54564A1 = 16538;

    /* renamed from: B1 */
    public static final int f54565B1 = 16539;

    /* renamed from: C1 */
    public static final int f54566C1 = 16540;

    /* renamed from: D1 */
    public static final int f54567D1 = 16541;

    /* renamed from: F1 */
    public static final int f54569F1 = 3;

    /* renamed from: G1 */
    public static final int f54570G1 = 1;

    /* renamed from: t1 */
    public static final String f54572t1 = "TopicImageViewerFragment";

    /* renamed from: u1 */
    public static final String f54573u1 = "totalCount";

    /* renamed from: v1 */
    public static final String f54574v1 = "offset";

    /* renamed from: w1 */
    public static final String f54575w1 = "imageItem";

    /* renamed from: x1 */
    public static final String f54576x1 = "canCheckOriImg";

    /* renamed from: y1 */
    public static final String f54577y1 = "canClickClose";

    /* renamed from: z1 */
    public static final String f54578z1 = "webp";

    /* renamed from: A */
    public View f54579A;

    /* renamed from: B */
    public TextView f54580B;

    /* renamed from: C */
    public ImageView f54581C;

    /* renamed from: C0 */
    public C40281c f54582C0;

    /* renamed from: D */
    public ImageView f54583D;

    /* renamed from: E */
    public View f54584E;

    /* renamed from: F */
    public ImageView f54585F;

    /* renamed from: G */
    public ImageView f54586G;

    /* renamed from: H */
    public View f54587H;

    /* renamed from: I */
    public View f54588I;

    /* renamed from: J */
    public View f54589J;

    /* renamed from: K */
    public View f54590K;

    /* renamed from: L */
    public ImageView f54591L;

    /* renamed from: M */
    public String f54592M;

    /* renamed from: N */
    public String f54593N;

    /* renamed from: P */
    public boolean f54595P;

    /* renamed from: P0 */
    public PointF f54596P0;

    /* renamed from: R */
    public View f54598R;

    /* renamed from: T */
    public ChildFragment.InterfaceC6755a f54600T;

    /* renamed from: U */
    public Activity f54601U;

    /* renamed from: V */
    public String f54602V;

    /* renamed from: V0 */
    public PointF f54603V0;

    /* renamed from: W */
    public String f54604W;

    /* renamed from: X */
    public int f54606X;

    /* renamed from: X0 */
    public GestureDetector f54607X0;

    /* renamed from: Y */
    public int f54608Y;

    /* renamed from: Z */
    public TextView f54610Z;

    /* renamed from: Z0 */
    public int f54611Z0;

    /* renamed from: a0 */
    public C16968f f54612a0;

    /* renamed from: a1 */
    public GifImageView f54613a1;

    /* renamed from: b0 */
    public PreviewConfig f54614b0;

    /* renamed from: b1 */
    public ImageSource f54615b1;

    /* renamed from: c1 */
    public TopicImage f54617c1;

    /* renamed from: d1 */
    public String f54618d1;

    /* renamed from: e */
    public String f54619e;

    /* renamed from: f */
    public int f54621f;

    /* renamed from: g */
    public int f54623g;

    /* renamed from: h */
    public SubsamplingScaleImageView f54625h;

    /* renamed from: i */
    public ProgressBar f54627i;

    /* renamed from: j */
    public TextView f54629j;

    /* renamed from: k */
    public String f54631k;

    /* renamed from: l */
    public TextView f54633l;

    /* renamed from: m */
    public TextView f54635m;

    /* renamed from: n */
    public View f54637n;

    /* renamed from: o */
    public TextView f54639o;

    /* renamed from: p */
    public View f54641p;

    /* renamed from: p1 */
    public AppCompatActivity f54642p1;

    /* renamed from: q */
    public View f54643q;

    /* renamed from: r */
    public SmartTouchLayout f54645r;

    /* renamed from: r1 */
    public InterfaceC41863p<File> f54646r1;

    /* renamed from: s */
    public View f54647s;

    /* renamed from: s1 */
    public InterfaceC15577j0 f54648s1;

    /* renamed from: t */
    public ProgressBar f54649t;

    /* renamed from: u */
    public TextView f54650u;

    /* renamed from: v */
    public TextView f54651v;

    /* renamed from: w */
    public View f54652w;

    /* renamed from: x */
    public View f54653x;

    /* renamed from: y */
    public View f54654y;

    /* renamed from: z */
    public TextView f54655z;

    /* renamed from: E1 */
    public static Executor f54568E1 = C10881c.m41487g();

    /* renamed from: H1 */
    public static final List<Integer> f54571H1 = Arrays.asList(0, 90, 180, 270);

    /* renamed from: O */
    public boolean f54594O = false;

    /* renamed from: Q */
    public long f54597Q = 0;

    /* renamed from: S */
    public int f54599S = -1;

    /* renamed from: c0 */
    public int f54616c0 = 1;

    /* renamed from: W0 */
    public HandlerC15573h0 f54605W0 = new HandlerC15573h0(this, null);

    /* renamed from: Y0 */
    public boolean f54609Y0 = true;

    /* renamed from: e1 */
    public final File f54620e1 = ((C14197o) C32512d.m132358b(C14197o.class)).m132348b().m132352b(C14197o.f48992g);

    /* renamed from: f1 */
    public String f54622f1 = "imagePreview.log";

    /* renamed from: g1 */
    public Rect f54624g1 = new Rect();

    /* renamed from: h1 */
    public boolean f54626h1 = false;

    /* renamed from: i1 */
    public View.OnClickListener f54628i1 = new ViewOnClickListenerC15558a();

    /* renamed from: j1 */
    public float[] f54630j1 = null;

    /* renamed from: k1 */
    public int f54632k1 = 0;

    /* renamed from: l1 */
    public View.OnLongClickListener f54634l1 = new ViewOnLongClickListenerC15564d();

    /* renamed from: m1 */
    public SubsamplingScaleImageView.OnImageEventListener f54636m1 = new C15566e();

    /* renamed from: n1 */
    public float f54638n1 = 1.0f;

    /* renamed from: o1 */
    public SubsamplingScaleImageView.OnStateChangedListener f54640o1 = new C15568f();

    /* renamed from: q1 */
    public Handler f54644q1 = new HandlerC33023b(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$a */
    public class ViewOnClickListenerC15558a implements View.OnClickListener {
        public ViewOnClickListenerC15558a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws NoSuchAlgorithmException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11 == TopicImageViewerFragment.this.f54580B) {
                String strM4700i = C3030c.m4700i(TopicImageViewerFragment.this.f54593N);
                TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerFragment.this;
                topicImageViewerFragment.m60339yb(strM4700i, topicImageViewerFragment.f54597Q);
            } else if (v11 == TopicImageViewerFragment.this.f54581C) {
                if (ComponentCallbacks2C5403c.m17352C(TopicImageViewerFragment.this.f54601U) != null) {
                    ComponentCallbacks2C5403c.m17352C(TopicImageViewerFragment.this.f54601U).m17597y(TopicImageViewerFragment.this.f54646r1);
                    String strM4700i2 = C3030c.m4700i(TopicImageViewerFragment.this.f54619e);
                    if (!C26117w.m106865q(strM4700i2)) {
                        File file = new File(strM4700i2);
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                    TopicImageViewerFragment.this.f54581C.setVisibility(8);
                    TopicImageViewerFragment.this.f54580B.setEnabled(true);
                    TopicImageViewerFragment.this.m60309Wb();
                }
            } else if (v11 == TopicImageViewerFragment.this.f54650u) {
                TopicImageViewerFragment.this.m60294Ma();
                TopicImageViewerFragment.this.f54647s.setVisibility(8);
            } else if (v11 == TopicImageViewerFragment.this.f54655z) {
                TopicImageViewerFragment.this.m60293Kb();
            } else if (v11 != TopicImageViewerFragment.this.f54625h && v11 != TopicImageViewerFragment.this.f54637n && v11 != TopicImageViewerFragment.this.f54613a1) {
                if (v11 == TopicImageViewerFragment.this.f54610Z || v11 == TopicImageViewerFragment.this.f54583D) {
                    TopicImageViewerFragment.this.m60245ib();
                } else if (v11 == TopicImageViewerFragment.this.f54589J) {
                    TopicImageViewerFragment.this.m60231ac();
                } else if (v11 == TopicImageViewerFragment.this.f54590K) {
                    TopicImageViewerFragment.this.m60223Ub();
                } else if (v11 == TopicImageViewerFragment.this.f54587H) {
                    TopicImageViewerFragment.this.m60216Qa();
                } else if (v11 == TopicImageViewerFragment.this.f54588I) {
                    TopicImageViewerFragment.this.mo56258Wa();
                }
            } else {
                TopicImageViewerFragment.this.f54605W0.setCanSend(false);
                TopicImageViewerFragment.this.m60287Db();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$a0 */
    public class C15559a0 extends GestureDetector.SimpleOnGestureListener {
        public C15559a0() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            TopicImageViewerFragment.this.m60301Pb();
            return super.onDoubleTap(e11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$b */
    public class ViewOnClickListenerC15560b implements View.OnClickListener {
        public ViewOnClickListenerC15560b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws NoSuchAlgorithmException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicImageViewerFragment.this.f54609Y0 = true;
            TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerFragment.this;
            topicImageViewerFragment.m60302Qb(topicImageViewerFragment.f54619e);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$b0 */
    public class ViewOnTouchListenerC15561b0 implements View.OnTouchListener {

        /* renamed from: a */
        public float f54659a;

        /* renamed from: b */
        public float f54660b;

        public ViewOnTouchListenerC15561b0() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (TopicImageViewerFragment.this.f54607X0 != null) {
                TopicImageViewerFragment.this.f54607X0.onTouchEvent(event);
            }
            if (event.getAction() == 1) {
                TopicImageViewerFragment.this.f54605W0.setCanSend(true);
                if (Math.abs(event.getX() - this.f54659a) < C6514d.m23592a(TopicImageViewerFragment.this.f54601U, 5.0f) && Math.abs(event.getY() - this.f54660b) < C6514d.m23592a(TopicImageViewerFragment.this.f54601U, 5.0f)) {
                    return false;
                }
                TopicImageViewerFragment.this.m60301Pb();
            } else if (event.getAction() == 0) {
                TopicImageViewerFragment.this.f54605W0.setCanSend(false);
                this.f54659a = event.getX();
                this.f54660b = event.getY();
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$c */
    public class ViewOnClickListenerC15562c implements View.OnClickListener {
        public ViewOnClickListenerC15562c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicImageViewerFragment.this.f54609Y0 = true;
            TopicImageViewerFragment.this.m60336vb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$c0 */
    public class C15563c0 implements Observer<C32518b<Result>> {
        public C15563c0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132375f()) {
                TopicImageViewerFragment.this.f54627i.setVisibility(0);
                TopicImageViewerFragment.this.f54626h1 = true;
                return;
            }
            if (response.m132376g()) {
                Result result = response.f125855c;
                if (result.getStatus() != 1) {
                    C6518a.m23606k(TopicImageViewerFragment.this.f54601U, result.getMessage()).m23623s();
                }
                TopicImageViewerFragment.this.f54626h1 = false;
                TopicImageViewerFragment.this.f54627i.setVisibility(8);
                return;
            }
            if (response.m132373d()) {
                TopicImageViewerFragment.this.f54626h1 = false;
                TopicImageViewerFragment.this.f54627i.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$d */
    public class ViewOnLongClickListenerC15564d implements View.OnLongClickListener {
        public ViewOnLongClickListenerC15564d() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            TopicImageViewerFragment.this.m60231ac();
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$d0 */
    public class C15565d0 extends AbstractC33340c<Result> {
        public C15565d0() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Result mo879a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            Result result = new Result();
            result.setRawData(strString);
            DataParser.parseResultStatus(TopicImageViewerFragment.this.f54601U, result);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$e */
    public class C15566e implements SubsamplingScaleImageView.OnImageEventListener {
        public C15566e() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onImageLoaded() {
            TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerFragment.this;
            topicImageViewerFragment.f54596P0 = topicImageViewerFragment.f54625h.getCenter();
            TopicImageViewerFragment topicImageViewerFragment2 = TopicImageViewerFragment.this;
            topicImageViewerFragment2.f54603V0 = topicImageViewerFragment2.f54625h.getCenter();
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onPreviewLoadError(Exception e11) {
            TopicImageViewerFragment.this.f54627i.setVisibility(8);
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onReady() {
            TopicImageViewerFragment.this.f54641p.setVisibility(8);
            TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerFragment.this;
            int i11 = topicImageViewerFragment.f54611Z0;
            if (i11 == C10883e.f36879s || i11 == C10883e.f36852e0) {
                return;
            }
            topicImageViewerFragment.f54627i.setVisibility(8);
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onImageLoadError(Exception e11) {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onTileLoadError(Exception e11) {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnImageEventListener
        public void onPreviewReleased() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$e0 */
    public class C15567e0 implements InterfaceC40499d<String> {
        public C15567e0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String path) {
            TopicImageViewerFragment.this.m60332rb(path, new File(path));
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            TopicImageViewerFragment.this.m60332rb(C3030c.m4700i(TopicImageViewerFragment.this.f54593N), new File(TopicImageViewerFragment.this.f54593N));
            C6335d.m22919d().m23008u().mo22908e(TopicImageViewerFragment.f54572t1, "onError", tr2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$f */
    public class C15568f implements SubsamplingScaleImageView.OnStateChangedListener {
        public C15568f() {
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onCenterChanged(PointF newCenter, int origin) {
            TopicImageViewerFragment.this.m60301Pb();
        }

        @Override // com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.OnStateChangedListener
        public void onScaleChanged(float newScale, int origin) {
            TopicImageViewerFragment.this.f54638n1 = newScale;
            TopicImageViewerFragment.this.m60301Pb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$f0 */
    public class C15569f0 implements InterfaceC5575g<File> {

        /* renamed from: a */
        public final /* synthetic */ String f54669a;

        /* renamed from: b */
        public final /* synthetic */ String f54670b;

        public C15569f0(final String val$oriPath, final String val$finalUrl) {
            this.f54669a = val$oriPath;
            this.f54670b = val$finalUrl;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(File file, Object model, InterfaceC41863p<File> target, DataSource dataSource, boolean isFirstResource) throws NoSuchAlgorithmException {
            if (!TopicImageViewerFragment.this.isAdded()) {
                return false;
            }
            C6335d.m22917b().m22960c("onResourceReady----" + file.getAbsolutePath());
            TopicImageViewerFragment.this.f54627i.setVisibility(8);
            if (file.isFile() && file.exists()) {
                if (!C26117w.m106867s(this.f54669a)) {
                    C26119y.m106922g(file, new File(this.f54669a));
                }
                TopicImageViewerFragment.this.m60219Rb(file);
                TopicImageViewerFragment.this.m60298Oa();
            }
            if (TopicImageViewerFragment.this.f54594O) {
                TopicImageViewerFragment.this.m60309Wb();
            }
            return false;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p<File> target, boolean isFirstResource) {
            C6335d.m22917b().m22960c("onLoadFailed----" + e11.getMessage());
            TopicImageViewerFragment.this.f54627i.setVisibility(8);
            if (TopicImageViewerFragment.this.f54609Y0) {
                TopicImageViewerFragment.this.f54609Y0 = false;
                TopicImageViewerFragment.this.m60338xb(this.f54669a, this.f54670b);
            } else {
                TopicImageViewerFragment.this.m60334tb();
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$g */
    public class C15570g implements C10808c.k {
        public C15570g() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.C10808c.k
        /* renamed from: a */
        public void mo33984a(long bytesWritten, long contentLength, boolean done) {
            TopicImageViewerFragment.this.f54649t.setMax((int) contentLength);
            TopicImageViewerFragment.this.f54649t.setProgress((int) bytesWritten);
            TextView textView = TopicImageViewerFragment.this.f54651v;
            textView.setText(((int) (((bytesWritten * 1.0d) / contentLength) * 100.0d)) + C34306j.f129810a);
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.C10808c.k
        public void onStart() {
            TopicImageViewerFragment.this.f54652w.setVisibility(0);
            TopicImageViewerFragment.this.f54654y.setVisibility(8);
            TopicImageViewerFragment.this.f54653x.setVisibility(8);
            TopicImageViewerFragment.this.f54649t.setProgress(0);
            TopicImageViewerFragment.this.f54651v.setText("");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$g0 */
    public class C15571g0 implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ String f54673a;

        /* renamed from: b */
        public final /* synthetic */ String f54674b;

        public C15571g0(final String val$url, final String val$oriPath) {
            this.f54673a = val$url;
            this.f54674b = val$oriPath;
        }

        /* renamed from: a */
        public static /* synthetic */ void m60344a(C15571g0 c15571g0) {
            if (TopicImageViewerFragment.this.isAdded()) {
                TopicImageViewerFragment.this.f54627i.setVisibility(8);
                TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerFragment.this;
                topicImageViewerFragment.m60335ub(topicImageViewerFragment.getString(C8207R.string.img_load_not_exist));
            }
        }

        /* renamed from: b */
        public static /* synthetic */ void m60345b(C15571g0 c15571g0, String str, String str2) {
            if (TopicImageViewerFragment.this.isAdded()) {
                TopicImageViewerFragment.this.f54627i.setVisibility(8);
                if (TopicImageViewerFragment.this.f54609Y0) {
                    TopicImageViewerFragment.this.f54609Y0 = false;
                    TopicImageViewerFragment.this.m60337wb(str, str2);
                } else {
                    TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerFragment.this;
                    topicImageViewerFragment.m60335ub(topicImageViewerFragment.getString(C8207R.string.img_load_fail2));
                }
            }
        }

        /* renamed from: c */
        public static /* synthetic */ void m60346c(C15571g0 c15571g0, String str) throws NoSuchAlgorithmException {
            if (TopicImageViewerFragment.this.isAdded()) {
                TopicImageViewerFragment.this.f54627i.setVisibility(8);
                TopicImageViewerFragment.this.m60219Rb(new File(str));
                TopicImageViewerFragment.this.m60298Oa();
                if (TopicImageViewerFragment.this.f54594O) {
                    TopicImageViewerFragment.this.m60309Wb();
                }
            }
        }

        /* renamed from: d */
        public static /* synthetic */ void m60347d(C15571g0 c15571g0, String str, String str2) {
            if (TopicImageViewerFragment.this.isAdded()) {
                TopicImageViewerFragment.this.f54627i.setVisibility(8);
                if (TopicImageViewerFragment.this.f54609Y0) {
                    TopicImageViewerFragment.this.f54609Y0 = false;
                    TopicImageViewerFragment.this.m60337wb(str, str2);
                } else {
                    TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerFragment.this;
                    topicImageViewerFragment.m60335ub(topicImageViewerFragment.getString(C8207R.string.img_load_fail2));
                }
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM60348e = m60348e();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM60348e;
        }

        /* renamed from: e */
        public Void m60348e() {
            boolean z11;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                Response responseExecute = C35095f.m139230l(this.f54673a).m139277n().execute();
                try {
                    AbstractC6346o abstractC6346oM22986L = C6335d.m22919d().m23008u().m22986L();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("loadImageWithChat\nurl: ");
                    sb2.append(this.f54673a);
                    sb2.append("\nresponse code:");
                    sb2.append(responseExecute.code());
                    sb2.append(" body: ");
                    if (responseExecute.body() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    sb2.append(z11);
                    abstractC6346oM22986L.mo22952m(sb2.toString());
                    if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                        C26099e.m106612j(this.f54674b, responseExecute.body().byteStream(), null);
                        Handler handler = TopicImageViewerFragment.this.f54644q1;
                        final String str = this.f54674b;
                        handler.post(new Runnable() { // from class: com.chaoxing.mobile.group.ui.e3
                            @Override // java.lang.Runnable
                            public final void run() throws NoSuchAlgorithmException {
                                TopicImageViewerFragment.C15571g0.m60346c(this.f55852a, str);
                            }
                        });
                    } else if (responseExecute.code() != 404) {
                        Handler handler2 = TopicImageViewerFragment.this.f54644q1;
                        final String str2 = this.f54674b;
                        final String str3 = this.f54673a;
                        handler2.post(new Runnable() { // from class: com.chaoxing.mobile.group.ui.g3
                            @Override // java.lang.Runnable
                            public final void run() {
                                TopicImageViewerFragment.C15571g0.m60347d(this.f56054a, str2, str3);
                            }
                        });
                    } else {
                        TopicImageViewerFragment.this.f54644q1.post(new Runnable() { // from class: com.chaoxing.mobile.group.ui.f3
                            @Override // java.lang.Runnable
                            public final void run() {
                                TopicImageViewerFragment.C15571g0.m60344a(this.f55865a);
                            }
                        });
                    }
                    responseExecute.close();
                } finally {
                }
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().m22986L().mo22953q("loadImageWithChat error\nurl: " + this.f54673a, e11);
                Handler handler3 = TopicImageViewerFragment.this.f54644q1;
                final String str4 = this.f54674b;
                final String str5 = this.f54673a;
                handler3.post(new Runnable() { // from class: com.chaoxing.mobile.group.ui.h3
                    @Override // java.lang.Runnable
                    public final void run() {
                        TopicImageViewerFragment.C15571g0.m60345b(this.f56073a, str4, str5);
                    }
                });
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$h */
    public class C15572h implements Observer<Object> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$h$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicImageViewerFragment.this.f54647s.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15572h() {
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object object) {
            if (object instanceof Result) {
                Result result = (Result) object;
                if (result.getStatus() != 1) {
                    TopicImageViewerFragment.this.f54647s.postDelayed(new a(), 1000L);
                    TopicImageViewerFragment.this.f54653x.setVisibility(8);
                    TopicImageViewerFragment.this.f54654y.setVisibility(0);
                    return;
                }
                TopicImageViewerFragment.this.f54652w.setVisibility(8);
                TopicImageViewerFragment.this.f54654y.setVisibility(8);
                TopicImageViewerFragment.this.f54653x.setVisibility(0);
                TopicImageViewerFragment.this.f54647s.setVisibility(8);
                CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) result.getData();
                if (cloudDiskFile1 != null) {
                    TopicImageViewerFragment.this.m60326ic(cloudDiskFile1);
                    TopicImageViewerFragment.this.f54627i.setVisibility(8);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$h0 */
    public class HandlerC15573h0 extends Handler {
        private boolean canSend;
        public transient NBSRunnableInspect nbsHandler;
        final /* synthetic */ TopicImageViewerFragment this$0;

        private HandlerC15573h0(final TopicImageViewerFragment this$0) {
            this.nbsHandler = new NBSRunnableInspect();
            this.this$0 = this$0;
            this.canSend = true;
        }

        public boolean isCanSend() {
            return this.canSend;
        }

        public void setCanSend(boolean canSend) {
            this.canSend = canSend;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ HandlerC15573h0(TopicImageViewerFragment topicImageViewerFragment, C15578k c15578k) {
            this(topicImageViewerFragment);
            this.nbsHandler = new NBSRunnableInspect();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!isCanSend()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (this.this$0.f54625h.getScale() == this.this$0.f54625h.getMinScale()) {
                if (this.this$0.getActivity() instanceof TopicImageViewerActivity) {
                    ((TopicImageViewerActivity) this.this$0.getActivity()).m60162Y5(0, true);
                    ((TopicImageViewerActivity) this.this$0.getActivity()).m60163Z5(0);
                }
            } else if (this.this$0.getActivity() instanceof TopicImageViewerActivity) {
                ((TopicImageViewerActivity) this.this$0.getActivity()).m60162Y5(1, true);
                ((TopicImageViewerActivity) this.this$0.getActivity()).m60163Z5(1);
            }
            this.this$0.m60285Bb();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$i */
    public class C15574i implements InterfaceC35134d {
        public C15574i() {
        }

        @Override // p681jc.InterfaceC35134d
        /* renamed from: a */
        public boolean mo60349a(AppCompatActivity activity, String imagePath, boolean isEdit, String option) throws Throwable {
            if (!isEdit) {
                return false;
            }
            TopicImageViewerFragment.this.f54604W = imagePath;
            File file = new File(imagePath);
            if (C26117w.m106867s(imagePath) || !file.exists()) {
                return true;
            }
            if (TopicImageViewerFragment.this.f54614b0.getShowOpt() != 1) {
                Intent intent = new Intent();
                intent.putExtra("filePath", TopicImageViewerFragment.this.f54604W);
                intent.putExtra("originalUrl", TopicImageViewerFragment.this.f54593N);
                TopicImageViewerFragment.this.f54601U.setResult(-1, intent);
                TopicImageViewerFragment.this.f54601U.finish();
                return false;
            }
            if (C26117w.m106852d(TopicImageViewerFragment.this.getString(C7489R.string.image_edit_save_to_cloud), option)) {
                TopicImageViewerFragment.this.m60218Ra();
                TopicImageViewerFragment.this.m60290Ja(file);
                TopicImageViewerFragment.this.f54642p1 = activity;
                return true;
            }
            if (C26117w.m106852d(TopicImageViewerFragment.this.getString(C7489R.string.image_edit_forward), option)) {
                TopicImageViewerFragment.this.m60290Ja(file);
                TopicImageViewerFragment.this.m60314Za(imagePath, activity, 241);
                return true;
            }
            if (C26117w.m106852d(TopicImageViewerFragment.this.getString(C7489R.string.image_edit_save_image), option)) {
                TopicImageViewerFragment.this.m60210Lb(imagePath);
                return false;
            }
            if (C26117w.m106852d(TopicImageViewerFragment.this.getString(C7489R.string.image_edit_replace_image), option)) {
                TopicImageViewerFragment.this.m60290Ja(file);
                TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerFragment.this;
                topicImageViewerFragment.mo56257Gb(imagePath, topicImageViewerFragment.f54621f);
                return false;
            }
            if (!C26117w.m106852d(TopicImageViewerFragment.this.getString(C8207R.string.image_edit_direct_send), option)) {
                return false;
            }
            TopicImageViewerFragment.this.m60290Ja(file);
            Intent intent2 = new Intent();
            intent2.putExtra("filePath", TopicImageViewerFragment.this.f54604W);
            TopicImageViewerFragment.this.f54601U.setResult(-1, intent2);
            TopicImageViewerFragment.this.f54601U.finish();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$i0 */
    public interface InterfaceC15575i0 {
        /* renamed from: b */
        void m60350b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$j */
    public class C15576j implements C10365p.a {
        public C15576j() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        /* renamed from: a */
        public void mo34946a(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
            TopicImageViewerFragment.this.m60295Mb(chooseFolder, rootFolder);
            if (TopicImageViewerFragment.this.f54642p1 != null) {
                TopicImageViewerFragment.this.f54642p1.finish();
                TopicImageViewerFragment.this.f54642p1 = null;
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.C10365p.a
        public void onCancel() {
            TopicImageViewerFragment.this.f54642p1 = null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$j0 */
    public interface InterfaceC15577j0 {
        /* renamed from: V1 */
        void mo60159V1(String filepath, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$k */
    public class C15578k implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ ValueAnimator f54679a;

        public C15578k(final ValueAnimator val$anim) {
            this.f54679a = val$anim;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            TopicImageViewerFragment.this.f54598R.setBackgroundColor(C2976a.m4392a(((Float) this.f54679a.getAnimatedValue()).floatValue(), 0, -16777216));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$k0 */
    public class C15579k0 implements InterfaceC37612b {

        /* renamed from: c */
        public final String f54681c;

        /* renamed from: d */
        public final InterfaceC37612b f54682d;

        @Override // p758m3.InterfaceC37612b
        public boolean equals(Object o11) {
            if (this == o11) {
                return true;
            }
            if (o11 != null && getClass() == o11.getClass()) {
                C15579k0 c15579k0 = (C15579k0) o11;
                if (this.f54681c.equals(c15579k0.f54681c) && this.f54682d.equals(c15579k0.f54682d)) {
                    return true;
                }
            }
            return false;
        }

        public C15579k0(String id2, InterfaceC37612b signature) {
            this.f54681c = id2;
            this.f54682d = signature;
        }

        @Override // p758m3.InterfaceC37612b
        /* renamed from: b */
        public void mo3184b(MessageDigest messageDigest) {
            try {
                messageDigest.update(this.f54681c.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
            this.f54682d.mo3184b(messageDigest);
        }

        @Override // p758m3.InterfaceC37612b
        public int hashCode() {
            return (this.f54681c.hashCode() * 31) + this.f54682d.hashCode();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$l */
    public class C15580l implements C10400s.h0 {
        public C15580l() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10400s.h0
        /* renamed from: a */
        public void mo34947a(int code, String message) {
            if (TopicImageViewerFragment.this.getActivity() == null) {
                return;
            }
            C6518a.m23606k(TopicImageViewerFragment.this.getActivity(), message).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$m */
    public class C15581m implements C21593y.m {
        public C15581m() {
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        /* renamed from: a */
        public void mo44122a(Result result) {
            if (TopicImageViewerFragment.this.isAdded()) {
                C6518a.m23606k(TopicImageViewerFragment.this.getActivity(), result.getMessage()).m23623s();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21593y.m
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$n */
    public class C15582n implements Observer<ScanResult> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$n$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ScanResult result) {
            ScanResult.Scan[] scanArr;
            if (result == null || (scanArr = result.scans) == null) {
                new AlertDialog.Builder(TopicImageViewerFragment.this.requireContext()).setMessage(C8207R.string.tips_not_scanned).setCancelable(false).setPositiveButton(R.string.ok, new a()).show();
            } else {
                TopicImageViewerFragment.this.m60327jc(scanArr[0].content);
            }
        }

        public C15582n() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$o */
    public class C15583o extends LiveData<ScanResult> {

        /* renamed from: e */
        public static final /* synthetic */ boolean f54688e = false;

        /* renamed from: a */
        public final Context f54689a;

        /* renamed from: b */
        public final AtomicBoolean f54690b = new AtomicBoolean(false);

        /* renamed from: c */
        public final /* synthetic */ Uri f54691c;

        public C15583o(final Uri val$fileUri) {
            this.f54691c = val$fileUri;
            this.f54689a = TopicImageViewerFragment.this.requireContext().getApplicationContext();
        }

        /* renamed from: a */
        public static /* synthetic */ void m60352a(C15583o c15583o, Uri uri) throws IOException {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = c15583o.f54689a.getContentResolver().openFileDescriptor(uri, "r");
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    int iM60209La = TopicImageViewerFragment.m60209La(options.outWidth, options.outHeight);
                    options.inJustDecodeBounds = false;
                    options.inSampleSize = iM60209La;
                    c15583o.postValue(C6475c.m23584c(NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options)));
                    parcelFileDescriptorOpenFileDescriptor.close();
                } finally {
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                c15583o.postValue(null);
            }
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f54690b.compareAndSet(false, true)) {
                final Uri uri = this.f54691c;
                new Thread(new Runnable() { // from class: com.chaoxing.mobile.group.ui.c3
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        TopicImageViewerFragment.C15583o.m60352a(this.f55778a, uri);
                    }
                }).start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$p */
    public class C15584p implements Observer<ScanResult> {
        public C15584p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ScanResult result) {
            if (result != null && result.scans != null) {
                TopicImageViewerFragment.this.f54599S = 1;
            }
            TopicImageViewerFragment topicImageViewerFragment = TopicImageViewerFragment.this;
            topicImageViewerFragment.m60235cc(topicImageViewerFragment.f54599S);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$q */
    public class C15585q extends LiveData<ScanResult> {

        /* renamed from: e */
        public static final /* synthetic */ boolean f54694e = false;

        /* renamed from: a */
        public final Context f54695a;

        /* renamed from: b */
        public final AtomicBoolean f54696b = new AtomicBoolean(false);

        /* renamed from: c */
        public final /* synthetic */ Uri f54697c;

        public C15585q(final Uri val$fileUri) {
            this.f54697c = val$fileUri;
            this.f54695a = TopicImageViewerFragment.this.requireContext().getApplicationContext();
        }

        /* renamed from: a */
        public static /* synthetic */ void m60354a(C15585q c15585q, Uri uri) throws IOException {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = c15585q.f54695a.getContentResolver().openFileDescriptor(uri, "r");
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
                    int iM60209La = TopicImageViewerFragment.m60209La(options.outWidth, options.outHeight);
                    options.inJustDecodeBounds = false;
                    options.inSampleSize = iM60209La;
                    c15585q.postValue(C6475c.m23584c(NBSBitmapFactoryInstrumentation.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options)));
                    parcelFileDescriptorOpenFileDescriptor.close();
                } finally {
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                c15585q.postValue(null);
            }
        }

        @Override // androidx.lifecycle.LiveData
        public void onActive() {
            super.onActive();
            if (this.f54696b.compareAndSet(false, true)) {
                final Uri uri = this.f54697c;
                new Thread(new Runnable() { // from class: com.chaoxing.mobile.group.ui.d3
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        TopicImageViewerFragment.C15585q.m60354a(this.f55792a, uri);
                    }
                }).start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$r */
    public class C15586r implements C40281c.g {
        public C15586r() {
        }

        @Override // tf.C40281c.g
        /* renamed from: a */
        public void mo60355a(String item) throws NoSuchAlgorithmException {
            TopicImageViewerFragment.this.m60310Xa(item);
        }

        @Override // tf.C40281c.g
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$s */
    public class C15587s implements InterfaceC25833i {

        /* renamed from: a */
        public final /* synthetic */ long f54700a;

        public C15587s(final long val$imageSize) {
            this.f54700a = val$imageSize;
        }

        @Override // com.fanzhou.glide.InterfaceC25833i
        /* renamed from: a */
        public void mo60356a(long readLength, long totalLength, boolean done) {
            float f11 = readLength * 100.0f;
            if (totalLength == -1) {
                totalLength = this.f54700a;
            }
            TextView textView = TopicImageViewerFragment.this.f54580B;
            textView.setText(((int) (f11 / totalLength)) + C34306j.f129810a);
            if (done) {
                C25832h.m105587b(TopicImageViewerFragment.this.f54593N);
                TopicImageViewerFragment.this.m60288Eb();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$t */
    public class C15588t implements InterfaceC5575g<File> {

        /* renamed from: a */
        public final /* synthetic */ String f54702a;

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: c */
        public boolean mo18349c(@Nullable GlideException e11, Object model, InterfaceC41863p<File> target, boolean isFirstResource) {
            return false;
        }

        public C15588t(final String val$imagePath) {
            this.f54702a = val$imagePath;
        }

        @Override // com.bumptech.glide.request.InterfaceC5575g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean mo18348a(File file, Object model, InterfaceC41863p<File> target, DataSource dataSource, boolean isFirstResource) {
            if (!TopicImageViewerFragment.this.isAdded() || !TopicImageViewerFragment.this.isAdded()) {
                return false;
            }
            if (file != null && file.isFile() && file.exists()) {
                if (!C26117w.m106867s(this.f54702a)) {
                    C26119y.m106922g(file, new File(this.f54702a));
                }
                TopicImageViewerFragment.this.m60219Rb(file);
                TopicImageViewerFragment.this.m60288Eb();
            } else {
                TopicImageViewerFragment.this.f54581C.setVisibility(8);
                TopicImageViewerFragment.this.f54580B.setEnabled(true);
                TopicImageViewerFragment.this.m60309Wb();
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$u */
    public class RunnableC15589u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15589u() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if ((TopicImageViewerFragment.this.getActivity() != null && TopicImageViewerFragment.this.getActivity().isFinishing()) || !TopicImageViewerFragment.this.isAdded()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                TopicImageViewerFragment.this.f54643q.setVisibility(8);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$v */
    public class C15590v implements Observer<C32518b<CloudObject>> {
        public C15590v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudObject> apiResponse) throws NoSuchAlgorithmException {
            if (apiResponse == null || apiResponse.m132375f()) {
                return;
            }
            if (!apiResponse.m132376g()) {
                apiResponse.m132373d();
                return;
            }
            CloudObject cloudObject = apiResponse.f125855c;
            if (cloudObject != null) {
                TopicImageViewerFragment.this.m60329lb(cloudObject);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$w */
    public class C15591w implements InterfaceC40499d<Long> {
        public C15591w() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Long imgSize) {
            if (TopicImageViewerFragment.this.f54601U == null || TopicImageViewerFragment.this.f54601U.isFinishing()) {
                return;
            }
            if (imgSize.longValue() <= 204800) {
                TopicImageViewerFragment.this.f54643q.setVisibility(8);
                return;
            }
            TopicImageViewerFragment.this.f54580B.setText(TopicImageViewerFragment.this.getString(C8207R.string.check_original_img) + "(" + TopicImageViewerFragment.m60225Va(imgSize.longValue()) + ")");
            TopicImageViewerFragment.this.f54597Q = imgSize.longValue();
            TopicImageViewerFragment.this.m60317bc();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$x */
    public class C15592x implements InterfaceC40498c<Long> {
        public C15592x() {
        }

        /* renamed from: a */
        public Long m60360a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            long j11 = 0;
            try {
                Response responseExecute = C35095f.m139230l(TopicImageViewerFragment.this.f54593N).m139273j().m139277n().execute();
                try {
                    if (responseExecute.isSuccessful() && responseExecute.body() != null) {
                        j11 = Long.parseLong(responseExecute.header(C41761b.f151462j, "0"));
                    }
                    responseExecute.close();
                } finally {
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            Long lValueOf = Long.valueOf(j11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Long doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM60360a = m60360a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM60360a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$y */
    public class DialogInterfaceOnClickListenerC15593y implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15593y() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.TopicImageViewerFragment$z */
    public class DialogInterfaceOnClickListenerC15594z implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC15594z() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicImageViewerFragment.this.m60242hb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: La */
    public static int m60209La(int width, int height) {
        int i11 = 1;
        while (width * height > 12192768) {
            i11 *= 2;
            width /= 2;
            height /= 2;
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rb */
    public void m60219Rb(final File file) {
        m60304Sb(file, null);
    }

    /* renamed from: Va */
    public static String m60225Va(long orgSizeB) {
        float f11 = orgSizeB;
        if (f11 < 1024.0f) {
            return orgSizeB + NBSSpanMetricUnit.Byte;
        }
        if (orgSizeB < 1048576) {
            return String.format("%.1f", Float.valueOf(f11 / 1024.0f)) + "K";
        }
        if (orgSizeB < 1073741824) {
            return String.format("%.1f", Float.valueOf(f11 / 1048576.0f)) + "M";
        }
        return String.format("%.1f", Double.valueOf(orgSizeB / 1.073741824E9d)) + "G";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ac */
    public void m60231ac() {
        this.f54608Y = 0;
        int i11 = this.f54599S;
        if (i11 == -1) {
            m60296Na();
        } else {
            m60235cc(i11);
        }
    }

    /* renamed from: gb */
    public final int m60324gb(String sUrl) {
        String query;
        String[] strArrSplit;
        int i11;
        try {
            if (URLUtil.isValidUrl(sUrl) && (query = new URL(sUrl).getQuery()) != null && (strArrSplit = query.split("&")) != null) {
                for (String str : strArrSplit) {
                    int iIndexOf = str.indexOf("=");
                    if ((iIndexOf > 0 ? URLDecoder.decode(str.substring(0, iIndexOf), "UTF-8") : str).equals("_fileSize")) {
                        String strDecode = (iIndexOf <= 0 || str.length() <= (i11 = iIndexOf + 1)) ? null : URLDecoder.decode(str.substring(i11), "UTF-8");
                        if (!C26117w.m106867s(strDecode)) {
                            return Integer.parseInt(strDecode);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return -1;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C15578k(valueAnimatorOfFloat));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
        return true;
    }

    /* renamed from: Hb */
    private void m60203Hb(String type, String sourceId, String sourceContent) {
        Intent intent = new Intent(this.f54601U, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putString("sourceIdstr", sourceId);
        bundle.putString("sourceContent", sourceContent);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qa */
    public void m60216Qa() {
        new C38876c(this).m158744r("android.permission.WRITE_EXTERNAL_STORAGE").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.group.ui.a3
            @Override // r40.InterfaceC39432g
            public final void accept(Object obj) throws Throwable {
                TopicImageViewerFragment.m60252l9(this.f55737a, (C38875b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ub */
    public void m60223Ub() {
        if (TextUtils.isEmpty(this.f54631k) || !new File(this.f54631k).isFile()) {
            C6518a.m23605j(this.f54601U, C8207R.string.image_note_found).m23623s();
            return;
        }
        File file = new File(this.f54631k);
        if (file.exists()) {
            m60314Za(m60198Fb(file).getAbsolutePath(), null, 16539);
        }
    }

    /* renamed from: bb */
    private BottomItem m60233bb(String title, int icon) {
        BottomItem bottomItem = new BottomItem();
        bottomItem.setTitle(title);
        bottomItem.setIcon(icon);
        return bottomItem;
    }

    /* renamed from: ec */
    private void m60238ec() {
        new CustomerDialog(getContext()).m24883z(C25727R.string.already_add_to_bookshelf).m24862G(C25727R.string.goto_bookshelf, new DialogInterfaceOnClickListenerC15594z()).m24867L(C8207R.string.cancel, new DialogInterfaceOnClickListenerC15593y()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m60242hb() {
        Intent intent = new Intent(getContext(), (Class<?>) BookShelf.class);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ib */
    public void m60245ib() throws NoSuchAlgorithmException {
        if (C26117w.m106867s(this.f54631k)) {
            return;
        }
        File file = new File(this.f54631k);
        if (file.exists()) {
            String name = file.getName();
            String strM137169c = C33964j.m137169c(C40272c.m163522j());
            String strReplace = this.f54631k.replace(name, strM137169c + C19747o.f72588d);
            ArrayList<com.chaoxing.imageeditlibrary.editimage.view.BottomItem> arrayList = new ArrayList<>();
            if (this.f54611Z0 == C10883e.f36879s) {
                arrayList.add(m60307Ua(getString(C8207R.string.image_edit_direct_send), C8207R.drawable.ic_option_send));
            }
            if (this.f54614b0.getReplace() == 1) {
                arrayList.add(m60307Ua(getString(C7489R.string.image_edit_replace_image), C8207R.drawable.ic_option_replace));
            }
            arrayList.add(m60307Ua(getString(C7489R.string.image_edit_save_image), C8207R.drawable.ic_option_save));
            arrayList.add(m60307Ua(getString(C7489R.string.image_edit_save_to_cloud), C8207R.drawable.ic_option_cloud));
            arrayList.add(m60307Ua(getString(C7489R.string.image_edit_forward), C8207R.drawable.ic_option_share));
            EditorParams editorParams = new EditorParams();
            editorParams.setImageUri(Uri.fromFile(file));
            editorParams.setOutputPath(strReplace);
            editorParams.setInsertGallery(false);
            editorParams.setMenuList(arrayList);
            editorParams.setShowMenu(this.f54614b0.getShowOpt());
            C35133c.m139304d().m139306c(getContext(), editorParams, new C15574i());
        }
    }

    /* renamed from: jb */
    private void m60248jb(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", C6759c.m24570a().getPackageName(), null));
        activity.startActivity(intent);
    }

    /* renamed from: kb */
    private void m60251kb() {
        if (C2983h.m4438g(this.f54601U)) {
            int iM4433b = C2983h.m4433b(this.f54601U);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, iM4433b, 0, 0);
            layoutParams.addRule(14);
            this.f54629j.setLayoutParams(layoutParams);
        }
        this.f54606X = C6515e.m23596a(getActivity()).getHeight();
        m60331ob();
        this.f54612a0 = new C16968f(this);
        this.f54607X0 = new GestureDetector(this.f54601U, new C15559a0());
    }

    /* renamed from: zb */
    public static TopicImageViewerFragment m60283zb(Bundle args) {
        TopicImageViewerFragment topicImageViewerFragment = new TopicImageViewerFragment();
        topicImageViewerFragment.setArguments(args);
        return topicImageViewerFragment;
    }

    /* renamed from: Ab */
    public void m60284Ab() {
        TopicImage topicImage = this.f54617c1;
        if (topicImage == null || topicImage.getImageObject() == null || C26117w.m106867s(this.f54619e)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f54619e);
        if (getActivity() instanceof TopicImageViewerActivity) {
            ((TopicImageViewerActivity) getActivity()).m60158U5(1, 1, arrayList, this.f54621f);
            ((TopicImageViewerActivity) getActivity()).m60157R5();
        }
    }

    /* renamed from: Bb */
    public final void m60285Bb() {
        PointF center;
        PointF pointF;
        float sWidth;
        float f11;
        int sHeight;
        if (C26117w.m106867s(this.f54619e) || this.f54626h1 || (center = this.f54625h.getCenter()) == null) {
            return;
        }
        this.f54603V0 = center;
        float f12 = center.x;
        float f13 = center.y;
        int orientation = this.f54625h.getOrientation();
        if (this.f54625h.getSWidth() == 0 || this.f54625h.getSHeight() == 0 || (pointF = this.f54596P0) == null) {
            return;
        }
        if (orientation == 90 || orientation == 270) {
            sWidth = (pointF.y - f13) / this.f54625h.getSWidth();
            f11 = this.f54596P0.x - f12;
            sHeight = this.f54625h.getSHeight();
        } else {
            sWidth = (pointF.y - f13) / this.f54625h.getSHeight();
            f11 = this.f54596P0.x - f12;
            sHeight = this.f54625h.getSWidth();
        }
        try {
            ((InterfaceC41941b) C32535s.m132430b().m135176k(new C15565d0()).m135168c("https://x.chaoxing.com/").m160426g(InterfaceC41941b.class)).m169794l0(this.f54619e, this.f54625h.getScale(), f11 / sHeight, sWidth).observe(this, new C15563c0());
        } catch (Exception unused) {
            this.f54626h1 = false;
        }
    }

    /* renamed from: Eb */
    public final void m60288Eb() {
        this.f54580B.setText(getResources().getString(C8207R.string.complete_down_image));
        this.f54581C.setVisibility(8);
        this.f54644q1.postDelayed(new RunnableC15589u(), 1000L);
    }

    /* renamed from: Gb */
    public void mo56257Gb(String newFilePath, int position) {
        if (this.f54648s1 != null && this.f54614b0.getShowOpt() == 1) {
            this.f54648s1.mo60159V1(newFilePath, position);
        }
        m60219Rb(new File(newFilePath));
    }

    /* renamed from: Jb */
    public void m60291Jb() {
        int orientation = this.f54625h.getOrientation();
        if (orientation == 0) {
            this.f54625h.setOrientation(270);
        } else {
            if (orientation == -1) {
                orientation = this.f54625h.getAppliedOrientation();
            }
            int i11 = (orientation + 270) % 360;
            if (f54571H1.contains(Integer.valueOf(i11))) {
                this.f54625h.setOrientation(i11);
            }
        }
        this.f54625h.setScaleAndCenter(this.f54638n1, this.f54603V0);
    }

    /* renamed from: Kb */
    public final void m60293Kb() {
        File fileM60198Fb;
        String str = !C26117w.m106867s(this.f54604W) ? this.f54604W : this.f54631k;
        if (C26117w.m106865q(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || (fileM60198Fb = m60198Fb(file)) == null) {
            return;
        }
        C10808c.m41099q().m41103D(this, new C15570g(), Uri.fromFile(fileM60198Fb), new C15572h());
    }

    /* renamed from: Mb */
    public final void m60295Mb(CloudDiskFile1 chooseFolder, CloudDiskFile1 rootFolder) {
        File fileM60198Fb;
        String str = !C26117w.m106867s(this.f54604W) ? this.f54604W : this.f54631k;
        if (C26117w.m106865q(str)) {
            return;
        }
        File file = new File(str);
        if (!file.exists() || (fileM60198Fb = m60198Fb(file)) == null) {
            return;
        }
        C10400s.m39658n(getActivity()).m39687z(getActivity(), Uri.fromFile(fileM60198Fb), chooseFolder, rootFolder, new C15580l());
    }

    /* renamed from: Na */
    public final void m60296Na() {
        if (C26117w.m106867s(this.f54631k)) {
            return;
        }
        File file = new File(this.f54631k);
        if (!file.exists()) {
            m60235cc(this.f54599S);
            return;
        }
        Uri uriFromFile = Uri.fromFile(file);
        if (getContext() == null) {
            return;
        }
        new C15585q(uriFromFile).observe(getViewLifecycleOwner(), new C15584p());
    }

    /* renamed from: Oa */
    public final void m60298Oa() throws NoSuchAlgorithmException {
        if (this.f54614b0.getImmediatelyEdit() == 1) {
            this.f54614b0.setImmediatelyEdit(0);
            m60245ib();
        }
    }

    /* renamed from: Ob */
    public final void m60299Ob(final String picturePath) {
        File file = new File(picturePath);
        if (file.exists()) {
            Uri uriFromFile = Uri.fromFile(file);
            if (requireContext() == null) {
                return;
            }
            new C15583o(uriFromFile).observe(getViewLifecycleOwner(), new C15582n());
        }
    }

    /* renamed from: Pa */
    public final boolean m60300Pa() {
        if (C33960f.m137137m(this.f54593N) && this.f54593N.toLowerCase().startsWith("http")) {
            return this.f54593N.contains("star3") || this.f54593N.contains("star4");
        }
        return false;
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: Qb */
    public final void m60302Qb(final String imageUrl) throws NoSuchAlgorithmException {
        String strM60318cb;
        this.f54641p.setVisibility(8);
        boolean z11 = false;
        if (imageUrl.startsWith("/") || imageUrl.startsWith("file")) {
            strM60318cb = imageUrl;
        } else {
            strM60318cb = m60318cb(imageUrl);
            if (C26117w.m106867s(strM60318cb)) {
                strM60318cb = C3030c.m4700i(imageUrl);
                if (new File(strM60318cb).exists()) {
                    z11 = true;
                } else {
                    int i11 = this.f54611Z0;
                    if (i11 != C10883e.f36879s && i11 != C10883e.f36852e0) {
                        strM60318cb = C3030c.m4697f(imageUrl);
                    }
                }
            }
        }
        if (C26117w.m106865q(strM60318cb) || !new File(strM60318cb).exists()) {
            m60338xb(strM60318cb, imageUrl);
            return;
        }
        m60219Rb(new File(strM60318cb));
        m60298Oa();
        if (!this.f54594O || z11) {
            return;
        }
        m60309Wb();
    }

    /* renamed from: Tb */
    public void m60306Tb(InterfaceC15577j0 onEditImageListener) {
        this.f54648s1 = onEditImageListener;
    }

    /* renamed from: Ua */
    public final com.chaoxing.imageeditlibrary.editimage.view.BottomItem m60307Ua(String title, int icon) {
        com.chaoxing.imageeditlibrary.editimage.view.BottomItem bottomItem = new com.chaoxing.imageeditlibrary.editimage.view.BottomItem();
        bottomItem.setTitle(title);
        bottomItem.setIcon(icon);
        return bottomItem;
    }

    /* renamed from: Xa */
    public final void m60310Xa(String item) throws NoSuchAlgorithmException {
        TopicImage topicImage;
        if (!isAdded() || getContext() == null) {
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.forward_shard), item)) {
            m60223Ub();
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.common_collection), item)) {
            m60293Kb();
            return;
        }
        if (Objects.equals(getString(C8207R.string.ocr_text_recognition), item)) {
            try {
                if (C33960f.m137137m(this.f54631k) && new File(this.f54631k).exists()) {
                    Intent intent = new Intent(getContext(), (Class<?>) OcrCropImageActivity.class);
                    intent.putExtra(C10883e.f36843a, this.f54611Z0);
                    intent.putExtra(OcrCropImageActivity.f72609p, this.f54631k);
                    startActivityForResult(intent, f54567D1);
                    return;
                }
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.common_edit_img), item)) {
            m60245ib();
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.save_cloud), item)) {
            m60218Ra();
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.save_image_to_gallery), item)) {
            m60216Qa();
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.extact_qr_code), item)) {
            if (C26117w.m106867s(this.f54631k)) {
                return;
            }
            m60299Ob(this.f54631k);
            return;
        }
        if (C26117w.m106852d(getResources().getString(C8207R.string.forward_copy), item)) {
            if (TextUtils.isEmpty(this.f54631k)) {
                return;
            }
            C17351f.m67371g(this.f54601U, this.f54631k);
            return;
        }
        if (!C26117w.m106852d(getResources().getString(C8207R.string.topic_Report), item) || (topicImage = this.f54617c1) == null || TextUtils.isEmpty(topicImage.getImgUrl())) {
            return;
        }
        String strM106658d = C26104j.m106658d(this.f54617c1.getImgUrl());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("image", this.f54617c1.getImgUrl());
            if (!TextUtils.isEmpty(this.f54618d1)) {
                JSONObject jSONObject2 = new JSONObject(this.f54618d1);
                jSONObject.put(RemoteMessageConst.MSGID, jSONObject2.optString(RemoteMessageConst.MSGID));
                jSONObject.put("groupids", jSONObject2.optString("groupids"));
                jSONObject.put("puid", jSONObject2.optString("puid"));
                jSONObject.put(C2970w.f3128i, jSONObject2.optString(C2970w.f3128i));
            }
            m60203Hb("image", strM106658d, jSONObject.toString());
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: Xb */
    public void m60311Xb() {
        View view = this.f54588I;
        PreviewConfig previewConfig = this.f54614b0;
        view.setVisibility((previewConfig == null || previewConfig.getDelete() != 1) ? 8 : 0);
    }

    /* renamed from: Ya */
    public void m60312Ya(AppCompatActivity activity, int forwardMode, SourceData data, ArrayList<Attachment> attachmentList, int requestCode) {
        Intent intent = new Intent(this.f54601U, (Class<?>) ForwardActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable(ForwardActivity.f45700A1, data);
        bundle.putInt(ForwardActivity.f45753z1, forwardMode);
        bundle.putParcelableArrayList("attachments", attachmentList);
        intent.putExtras(bundle);
        if (activity != null) {
            activity.startActivityForResult(intent, requestCode);
        } else {
            startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: Yb */
    public void m60313Yb() {
        View view = this.f54584E;
        PreviewConfig previewConfig = this.f54614b0;
        view.setVisibility((previewConfig == null || previewConfig.getEdit() != 1) ? 8 : 0);
    }

    /* renamed from: Za */
    public final void m60314Za(String filePath, AppCompatActivity activity, int requestCode) {
        ArrayList arrayList = new ArrayList();
        ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
        forwardPictureInfo.setLocalPath(filePath);
        if (this.f54614b0.getJustShowOriginImg() != 1) {
            forwardPictureInfo.setImgUrl(this.f54619e);
        }
        arrayList.add(forwardPictureInfo);
        SourceData sourceData = new SourceData();
        sourceData.setPictureInfoList(arrayList);
        m60312Ya(activity, 2, sourceData, null, requestCode);
        TopicImage topicImage = this.f54617c1;
        if (topicImage == null || topicImage.getImageObject() == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        IllegalParams illegalParams = new IllegalParams();
        illegalParams.setFileName(this.f54617c1.getImageObject().getPreviewName());
        illegalParams.setObjectId(this.f54617c1.getImageObject().getObjectId());
        arrayList2.add(illegalParams);
        C38141a.m157018b().m157019a(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid(), arrayList2);
    }

    /* renamed from: Zb */
    public final boolean m60315Zb() throws NoSuchAlgorithmException {
        if (C26117w.m106867s(this.f54592M) || !new File(this.f54592M).exists()) {
            return false;
        }
        C6335d.m22917b().m22960c("localPath----" + this.f54592M);
        if (C26117w.m106867s(this.f54619e)) {
            m60304Sb(new File(this.f54592M), null);
        } else {
            m60304Sb(new File(this.f54592M), new File(this.f54619e));
        }
        m60298Oa();
        return true;
    }

    /* renamed from: ab */
    public final boolean m60316ab() {
        int i11 = this.f54611Z0;
        return i11 == C10883e.f36879s || i11 == C10883e.f36852e0;
    }

    /* renamed from: db */
    public final String m60319db() {
        try {
            String path = Uri.parse(this.f54617c1.getImgUrl()).getPath();
            if (path != null) {
                return new File(path).getName();
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: dc */
    public void m60320dc() {
        TextView textView = this.f54610Z;
        PreviewConfig previewConfig = this.f54614b0;
        textView.setVisibility((previewConfig == null || previewConfig.getShowReview() != 1) ? 8 : 0);
    }

    /* renamed from: eb */
    public final BitmapFactory.Options m60321eb(File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(file.getAbsolutePath(), options);
        return options;
    }

    /* renamed from: fb */
    public final List<BottomItem> m60322fb(int show) {
        ArrayList arrayList = new ArrayList();
        if (this.f54614b0.getDownload() != 1) {
            arrayList.add(m60233bb(getResources().getString(C8207R.string.save_image_to_gallery), C8207R.drawable.ic_option_save));
        }
        arrayList.add(m60233bb(getResources().getString(C8207R.string.save_cloud), C8207R.drawable.ic_option_cloud));
        if (this.f54614b0.getEdit() == 1 && !C26099e.m106609g(new File(this.f54631k))) {
            arrayList.add(m60233bb(getResources().getString(C8207R.string.common_edit_img), C8207R.drawable.ic_option_edit));
        }
        arrayList.add(m60233bb(getResources().getString(C8207R.string.forward_shard), C8207R.drawable.ic_option_share));
        arrayList.add(m60233bb(getResources().getString(C8207R.string.forward_copy), C8207R.drawable.ic_option_copy));
        arrayList.add(m60233bb(getString(C8207R.string.ocr_text_recognition), C8207R.drawable.ic_option_ocr));
        if (show == 1) {
            arrayList.add(m60233bb(getResources().getString(C8207R.string.extact_qr_code), C8207R.drawable.ic_option_qrcode));
        }
        arrayList.add(m60233bb(getResources().getString(C8207R.string.topic_Report), C8207R.drawable.ic_option_report));
        return arrayList;
    }

    /* renamed from: fc */
    public void m60323fc() {
        View view = this.f54587H;
        PreviewConfig previewConfig = this.f54614b0;
        view.setVisibility((previewConfig == null || previewConfig.getDownload() != 1) ? 8 : 0);
    }

    /* renamed from: gc */
    public void m60325gc(int visibility) {
        this.f54590K.setVisibility(visibility);
    }

    /* renamed from: mb */
    public final void m60330mb() throws NoSuchAlgorithmException {
        String litimg = this.f54617c1.getLitimg();
        if (C26117w.m106867s(litimg)) {
            litimg = this.f54617c1.getImgUrl();
        }
        this.f54619e = m60286Cb(litimg);
        String imgUrl = this.f54617c1.getImgUrl();
        this.f54593N = imgUrl;
        if (C26117w.m106865q(imgUrl)) {
            this.f54593N = this.f54619e;
        }
        String strM98171b = ImageUrlBuilder.m98169l(this.f54593N).m98176g().m98171b();
        this.f54593N = strM98171b;
        int iM60324gb = m60324gb(strM98171b);
        if (iM60324gb != -1 && iM60324gb < 204800) {
            this.f54619e = this.f54593N;
            this.f54594O = false;
        }
        this.f54592M = this.f54617c1.getLocalPath();
        PreviewConfig config = this.f54617c1.getConfig();
        this.f54614b0 = config;
        if (config == null) {
            this.f54614b0 = new PreviewConfig();
        }
        m60292Ka();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        AppCompatActivity appCompatActivity;
        if (requestCode == 16539) {
            if (resultCode == -1 && (appCompatActivity = this.f54642p1) != null) {
                appCompatActivity.finish();
            }
            this.f54642p1 = null;
        } else if (requestCode == 993) {
            if (resultCode == 1) {
                m60238ec();
            }
        } else if (requestCode == 16541 && resultCode == -1 && data != null) {
            this.f54601U.setResult(-1, data);
            this.f54601U.finish();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (this.f54647s.getVisibility() != 0) {
            return false;
        }
        this.f54647s.setVisibility(8);
        m60294Ma();
        return true;
    }

    /* renamed from: qb */
    public void mo56261qb(View view) {
        ProgressBar progressBar = (ProgressBar) view.findViewById(C8207R.id.pbLoading);
        this.f54627i = progressBar;
        progressBar.setVisibility(0);
        this.f54629j = (TextView) view.findViewById(C8207R.id.tvIndicator);
        this.f54625h = (SubsamplingScaleImageView) view.findViewById(C8207R.id.ivImage);
        this.f54633l = (TextView) view.findViewById(C8207R.id.error_text);
        this.f54635m = (TextView) view.findViewById(C8207R.id.tv_retry);
        this.f54637n = view.findViewById(C8207R.id.vg_error_view2);
        this.f54639o = (TextView) view.findViewById(C8207R.id.error_text_no_image);
        this.f54641p = view.findViewById(C8207R.id.rl_error_view);
        this.f54643q = view.findViewById(C8207R.id.rlCheckOriginalImg);
        View viewFindViewById = view.findViewById(C8207R.id.bottom_bar);
        this.f54579A = viewFindViewById;
        this.f54580B = (TextView) viewFindViewById.findViewById(C8207R.id.tvProgress);
        this.f54581C = (ImageView) this.f54579A.findViewById(C8207R.id.ivCanncel);
        this.f54586G = (ImageView) this.f54579A.findViewById(C8207R.id.iv_save);
        this.f54587H = this.f54579A.findViewById(C8207R.id.fl_save);
        this.f54583D = (ImageView) this.f54579A.findViewById(C8207R.id.iv_edit);
        this.f54584E = this.f54579A.findViewById(C8207R.id.fl_edit);
        this.f54590K = this.f54579A.findViewById(C8207R.id.fl_share);
        this.f54585F = (ImageView) this.f54579A.findViewById(C8207R.id.iv_share);
        this.f54588I = this.f54579A.findViewById(C8207R.id.fl_delete);
        this.f54589J = this.f54579A.findViewById(C8207R.id.fl_more);
        this.f54591L = (ImageView) this.f54579A.findViewById(C8207R.id.iv_more);
        this.f54598R = view.findViewById(C8207R.id.rootView);
        View viewFindViewById2 = view.findViewById(C8207R.id.upload_view);
        this.f54647s = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f54649t = (ProgressBar) this.f54647s.findViewById(C8207R.id.progress_bar);
        this.f54650u = (TextView) this.f54647s.findViewById(C8207R.id.btn_close);
        this.f54651v = (TextView) this.f54647s.findViewById(C8207R.id.tv_progress);
        this.f54652w = this.f54647s.findViewById(C8207R.id.rl_upload);
        this.f54653x = this.f54647s.findViewById(C8207R.id.rl_upload_success);
        this.f54654y = this.f54647s.findViewById(C8207R.id.rl_upload_fail);
        TextView textView = (TextView) this.f54647s.findViewById(C8207R.id.tv_fail_reload);
        this.f54655z = textView;
        textView.setText("上传失败");
        this.f54645r = (SmartTouchLayout) view.findViewById(C8207R.id.fingerGroup);
        this.f54610Z = (TextView) view.findViewById(C8207R.id.tvReview);
        this.f54613a1 = (GifImageView) view.findViewById(C8207R.id.ivGifView);
    }

    /* renamed from: sb */
    public final void m60333sb() {
        this.f54627i.setVisibility(8);
        this.f54641p.setVisibility(0);
        this.f54635m.setOnClickListener(new ViewOnClickListenerC15562c());
    }

    /* renamed from: tb */
    public final void m60334tb() {
        this.f54627i.setVisibility(8);
        this.f54641p.setVisibility(0);
        this.f54635m.setOnClickListener(new ViewOnClickListenerC15560b());
    }

    /* renamed from: ub */
    public final void m60335ub(String text) {
        this.f54637n.setVisibility(0);
        SubsamplingScaleImageView subsamplingScaleImageView = this.f54625h;
        if (subsamplingScaleImageView != null) {
            subsamplingScaleImageView.setOnLongClickListener(null);
        }
        GifImageView gifImageView = this.f54613a1;
        if (gifImageView != null) {
            gifImageView.setOnLongClickListener(null);
        }
        this.f54639o.setText(text);
    }

    /* renamed from: vb */
    public final void m60336vb() {
        if (this.f54617c1.getImageObject() != null) {
            C37949f.m156301f().m156305e(this.f54617c1.getImageObject().getResId(), this.f54617c1.getImageObject().getObjectId(), this.f54617c1.getImageObject().getFid(), this.f54617c1.getImageObject().getIsMirror(), "").observe(getViewLifecycleOwner(), new C15590v());
        }
    }

    /* renamed from: yb */
    public final void m60339yb(String imagePath, long imageSize) {
        if (this.f54581C.getVisibility() == 8) {
            this.f54581C.setVisibility(0);
        }
        this.f54580B.setText("0%");
        this.f54580B.setEnabled(false);
        C25832h.m105586a(this.f54593N, new C15587s(imageSize));
        ComponentCallbacks2C5415k componentCallbacks2C5415kM17352C = ComponentCallbacks2C5403c.m17352C(this.f54601U);
        C5414j<File> c5414jMo17562A = componentCallbacks2C5415kM17352C.mo17562A();
        C5576h c5576h = new C5576h();
        c5576h.m18267F().mo17833b();
        componentCallbacks2C5415kM17352C.mo17582U(c5576h);
        c5414jMo17562A.load(this.f54593N);
        c5414jMo17562A.mo17550o1(new C15588t(imagePath));
        this.f54646r1 = c5414jMo17562A.m17518A1();
    }

    /* renamed from: Fb */
    private File m60198Fb(File file) {
        String previewName;
        File directory = C39258a.m159705g(getContext(), C39258a.f142641e, new String[0]).getDirectory();
        if (!directory.exists()) {
            directory.mkdirs();
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37316a.f137891a);
        Date date = new Date();
        TopicImage topicImage = this.f54617c1;
        if (topicImage == null || topicImage.getImageObject() == null || C26117w.m106867s(this.f54617c1.getImageObject().getPreviewName())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C0096f.f297g);
            sb2.append(simpleDateFormat.format(date));
            sb2.append(C19747o.f72588d);
            previewName = sb2.toString();
            File file2 = new File(directory, previewName);
            C26119y.m106922g(file, file2);
            return file2;
        }
        previewName = this.f54617c1.getImageObject().getPreviewName();
        File file22 = new File(directory, previewName);
        C26119y.m106922g(file, file22);
        return file22;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Lb */
    public void m60210Lb(String imageFilePath) throws Throwable {
        try {
            C33617e.m135922q(getContext(), new File(imageFilePath), m60319db());
            C6518a.m23606k(getActivity(), getString(C8207R.string.preview_image_save)).m23623s();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m60218Ra() {
        C10365p.m39541a(getContext(), new C15576j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc */
    public void m60235cc(int show) {
        if (isAdded() && getContext() != null) {
            C40281c c40281c = new C40281c();
            this.f54582C0 = c40281c;
            c40281c.m163605g(getContext(), m60322fb(show));
            this.f54582C0.m163617s(new C15586r());
            this.f54582C0.m163618t(this.f54625h);
        }
    }

    /* renamed from: hc */
    private void m60243hc(String msg) {
        C6518a.m23606k(requireActivity(), msg).m23623s();
    }

    /* renamed from: k9 */
    public static /* synthetic */ String m60249k9(TopicImageViewerFragment topicImageViewerFragment) {
        String strOptString;
        topicImageViewerFragment.getClass();
        EMConversation conversation = null;
        try {
            strOptString = new JSONObject(topicImageViewerFragment.f54618d1).optString("conversationId");
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f54572t1, "jsonObject error", e11);
            strOptString = null;
        }
        ConversationInfo conversationInfoM33493c = C8738k1.m33490d().m33493c(strOptString, false);
        if (conversationInfoM33493c != null && conversationInfoM33493c.getEmConversation() != null) {
            conversation = conversationInfoM33493c.getEmConversation().m682b();
        }
        if (!C26117w.m106867s(strOptString) && conversation == null) {
            conversation = EMClient.getInstance().chatManager().getConversation(strOptString);
        }
        return C10013f.m38218b(conversation, topicImageViewerFragment.f54593N);
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m60252l9(TopicImageViewerFragment topicImageViewerFragment, C38875b c38875b) throws Throwable {
        topicImageViewerFragment.getClass();
        if (c38875b.f141759b) {
            topicImageViewerFragment.m60210Lb(topicImageViewerFragment.f54631k);
        } else if (c38875b.f141760c) {
            C6518a.m23605j(topicImageViewerFragment.getContext(), C8207R.string.public_permission_external_storage_failed).m23623s();
            topicImageViewerFragment.onBackPressed();
        } else {
            C6518a.m23605j(topicImageViewerFragment.getContext(), C8207R.string.public_permission_external_storage_failed).m23623s();
            topicImageViewerFragment.onBackPressed();
        }
    }

    /* renamed from: nb */
    private void m60258nb() {
        boolean z11;
        Bundle arguments = getArguments();
        if (arguments != null) {
            z11 = arguments.getBoolean(f54577y1);
        } else {
            z11 = true;
        }
        this.f54580B.setOnClickListener(this.f54628i1);
        this.f54581C.setOnClickListener(this.f54628i1);
        this.f54587H.setOnClickListener(this.f54628i1);
        this.f54583D.setOnClickListener(this.f54628i1);
        this.f54590K.setOnClickListener(this.f54628i1);
        this.f54589J.setOnClickListener(this.f54628i1);
        this.f54588I.setOnClickListener(this.f54628i1);
        this.f54650u.setOnClickListener(this.f54628i1);
        if (z11) {
            this.f54625h.setOnClickListener(this.f54628i1);
            this.f54637n.setOnClickListener(this.f54628i1);
            this.f54613a1.setOnClickListener(this.f54628i1);
        }
        this.f54610Z.setOnClickListener(this.f54628i1);
        this.f54625h.setOnImageEventListener(this.f54636m1);
        this.f54645r.setMoveExitEnable(true);
        this.f54645r.setZoomEnable(false);
        this.f54625h.setOnLongClickListener(this.f54634l1);
        this.f54613a1.setOnLongClickListener(this.f54634l1);
        this.f54625h.setOnStateChangedListener(this.f54640o1);
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            this.f54625h.setOnTouchListener(new ViewOnTouchListenerC15561b0());
        }
    }

    /* renamed from: Cb */
    public String m60286Cb(String url) throws NumberFormatException {
        int i11;
        int i12;
        String queryParameter;
        String queryParameter2;
        int height = C6515e.m23596a(requireActivity()).getHeight();
        int width = C6515e.m23596a(getActivity()).getWidth();
        int i13 = 0;
        try {
            Uri uri = Uri.parse(url);
            queryParameter = uri.getQueryParameter("rw");
            queryParameter2 = uri.getQueryParameter("rh");
        } catch (Exception e11) {
            e = e11;
            i11 = 0;
        }
        if (!C26117w.m106865q(queryParameter) && !C26117w.m106865q(queryParameter2)) {
            i11 = Integer.parseInt(queryParameter);
            try {
                i12 = Integer.parseInt(queryParameter2);
                i13 = i11;
            } catch (Exception e12) {
                e = e12;
                e.printStackTrace();
                i13 = i11;
                i12 = 0;
                if (i13 > 0) {
                    width = i13;
                    height = i12;
                }
                return ImageUrlBuilder.m98169l(url).m98180k(width).m98174e(height).m98177h(ImageUrlBuilder.ResizeMode.NONE).m98179j(this.f54595P).m98171b();
            }
        } else {
            i12 = 0;
        }
        if (i13 > 0 && i12 > 0 && (i13 < width || i12 < height)) {
            width = i13;
            height = i12;
        }
        return ImageUrlBuilder.m98169l(url).m98180k(width).m98174e(height).m98177h(ImageUrlBuilder.ResizeMode.NONE).m98179j(this.f54595P).m98171b();
    }

    /* renamed from: Db */
    public final void m60287Db() {
        if (isAdded()) {
            getActivity().onBackPressed();
            getActivity().overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        }
    }

    /* renamed from: Ib */
    public void m60289Ib() {
        float[] fArr;
        if (isAdded() && (fArr = this.f54630j1) != null) {
            this.f54603V0 = this.f54596P0;
            this.f54638n1 = fArr[0];
            int i11 = (this.f54632k1 + 360) % 360;
            if (f54571H1.contains(Integer.valueOf(i11))) {
                this.f54625h.setOrientation(i11);
            }
            this.f54625h.setScaleAndCenter(this.f54630j1[0], new PointF(0.0f, 0.0f));
        }
    }

    /* renamed from: Ja */
    public final void m60290Ja(File file) {
        if (m60297Nb()) {
            C33617e.m135921p(getContext(), Uri.fromFile(file));
        }
    }

    /* renamed from: Ka */
    public void m60292Ka() throws NoSuchAlgorithmException {
        if (!m60315Zb()) {
            if (m60316ab()) {
                m60308Vb();
                return;
            }
            C6335d.m22917b().m22960c("originalImgUrl----" + this.f54593N);
            this.f54627i.setVisibility(0);
            String strM4700i = C3030c.m4700i(this.f54593N);
            File file = new File(strM4700i);
            String strM60318cb = m60318cb(this.f54593N);
            if (!C26117w.m106867s(strM60318cb) && new File(strM60318cb).exists()) {
                m60219Rb(new File(strM60318cb));
                m60298Oa();
                return;
            }
            if (file.exists()) {
                C6335d.m22917b().m22960c("oriFile----" + file.getAbsolutePath());
                if (!C26117w.m106867s(this.f54619e)) {
                    m60304Sb(file, new File(this.f54619e));
                } else {
                    m60219Rb(file);
                }
                m60298Oa();
                return;
            }
            if (this.f54614b0.getJustShowOriginImg() == 1) {
                m60332rb(strM4700i, file);
                return;
            }
            File file2 = new File(this.f54619e);
            if (file2.isFile()) {
                this.f54615b1 = ImageSource.uri(Uri.fromFile(file2));
            }
            m60302Qb(this.f54619e);
            int i11 = this.f54611Z0;
            if (i11 != C10883e.f36879s && i11 != C10883e.f36852e0) {
                return;
            }
            m60332rb(strM4700i, file);
        }
    }

    /* renamed from: Ma */
    public final void m60294Ma() {
        C10808c.m41099q().m41110n();
    }

    /* renamed from: Nb */
    public boolean m60297Nb() {
        return C16960q.m65651a().m65653c(getContext());
    }

    /* renamed from: Pb */
    public final void m60301Pb() {
        if (ClassCastScreenManager.m101093h().m101129m() != 1) {
            return;
        }
        this.f54605W0.removeMessages(1);
        this.f54605W0.sendEmptyMessageDelayed(1, 200L);
    }

    /* renamed from: Sa */
    public final float[] m60303Sa(BitmapFactory.Options options, int digree) {
        float f11;
        float fMin;
        float fMax;
        int width = C6515e.m23596a(getActivity()).getWidth();
        int height = C6515e.m23596a(getActivity()).getHeight() - this.f54624g1.top;
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        if ((digree <= 0 || digree > 90) && (digree <= 180 || digree > 270)) {
            i12 = i11;
            i11 = i12;
        }
        options.inJustDecodeBounds = false;
        if (i11 != 0 && i12 != 0) {
            if (i11 >= height) {
                if (this.f54616c0 == 1) {
                    f11 = width / i12;
                    fMin = Math.min(height / i11, f11);
                    fMax = Math.max(3.0f * fMin, 2.0f * f11);
                } else {
                    fMin = height / i11;
                    fMax = Math.max(3.0f * fMin, width / i12);
                    f11 = fMin;
                }
            } else {
                if (this.f54616c0 == 1) {
                    f11 = width / i12;
                    fMin = Math.min(height / i11, f11);
                } else {
                    float f12 = height / i11;
                    f11 = width / i12;
                    if (f12 <= f11) {
                        f11 = f12;
                    }
                    fMin = Math.min(f12, f11);
                }
                fMax = fMin * 3.0f;
            }
            return new float[]{f11, fMin, fMax};
        }
        return new float[]{1.0f, 1.0f, 1.0f};
    }

    /* renamed from: Sb */
    public final void m60304Sb(final File file, File previewFile) {
        if (isAdded() && file != null && file.exists()) {
            try {
                this.f54631k = file.getAbsolutePath();
                int iM166802d = C41244e.m166802d(file.getAbsolutePath());
                this.f54632k1 = iM166802d;
                BitmapFactory.Options optionsM60321eb = m60321eb(file);
                float[] fArrM60303Sa = m60303Sa(optionsM60321eb, iM166802d);
                this.f54630j1 = fArrM60303Sa;
                if (C26099e.m106609g(file)) {
                    this.f54613a1.setVisibility(0);
                    this.f54625h.setVisibility(8);
                    this.f54627i.setVisibility(8);
                    this.f54613a1.setImageURI(Uri.fromFile(file));
                    return;
                }
                this.f54625h.setMinScale(fArrM60303Sa[1]);
                this.f54625h.setMaxScale(fArrM60303Sa[2]);
                this.f54627i.setVisibility(8);
                this.f54625h.setMinimumScaleType(3);
                C6335d.m22917b().m22960c("setImageFile----" + file.getAbsolutePath());
                ImageSource imageSourceTilingDisabled = ImageSource.uri(Uri.fromFile(file)).tilingDisabled();
                if (previewFile != null && previewFile.exists()) {
                    this.f54615b1 = ImageSource.uri(Uri.fromFile(previewFile));
                    if (iM166802d != 90 && iM166802d != 270) {
                        imageSourceTilingDisabled.dimensions(optionsM60321eb.outWidth, optionsM60321eb.outHeight);
                    } else {
                        imageSourceTilingDisabled.dimensions(optionsM60321eb.outHeight, optionsM60321eb.outWidth);
                    }
                    this.f54625h.setImage(imageSourceTilingDisabled, this.f54615b1, new ImageViewState(fArrM60303Sa[0], new PointF(0.0f, 0.0f), -1));
                } else if (this.f54615b1 != null) {
                    if (iM166802d != 90 && iM166802d != 270) {
                        imageSourceTilingDisabled.dimensions(optionsM60321eb.outWidth, optionsM60321eb.outHeight);
                    } else {
                        imageSourceTilingDisabled.dimensions(optionsM60321eb.outHeight, optionsM60321eb.outWidth);
                    }
                    this.f54625h.setImage(imageSourceTilingDisabled, this.f54615b1, new ImageViewState(fArrM60303Sa[0], new PointF(0.0f, 0.0f), -1));
                } else {
                    this.f54625h.setImage(imageSourceTilingDisabled, new ImageViewState(fArrM60303Sa[0], new PointF(0.0f, 0.0f), iM166802d));
                }
                this.f54625h.setDoubleTapZoomStyle(3);
                this.f54625h.setVisibility(0);
                this.f54625h.setTileBackgroundColor(ContextCompat.getColor(requireContext(), C8207R.color.white));
                this.f54644q1.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.group.ui.b3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f55755a.f54613a1.setVisibility(8);
                    }
                }, 400L);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22903b(f54572t1, "setImageFileException----", e11);
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Ta */
    public final void m60305Ta(Context context, String html, String text) {
        C32778a c32778aM133243c = C32778a.m133243c(context);
        if (text == null) {
            text = "";
        }
        c32778aM133243c.m133251i(ClipData.newHtmlText("HTML Text", text, html));
    }

    /* renamed from: Vb */
    public final void m60308Vb() {
        C6335d.m22919d().m23008u().mo22909i(f54572t1, "showChatImage...");
        C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.mobile.group.ui.z2
            @Override // p985ud.InterfaceC40498c
            public final Object doInBackground() {
                return TopicImageViewerFragment.m60249k9(this.f56810a);
            }
        }).mo31205b(new C15567e0());
    }

    /* renamed from: Wb */
    public final void m60309Wb() {
        if (!isAdded()) {
            return;
        }
        if (this.f54614b0.getGetOriginSize() == 1) {
            C40496a.m164886b().mo31222a(new C15592x()).mo31205b(new C15591w());
            this.f54580B.setText(C8207R.string.check_original_img);
            return;
        }
        int iM60324gb = m60324gb(this.f54593N);
        if (iM60324gb != -1) {
            TextView textView = this.f54580B;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getString(C8207R.string.check_original_img));
            sb2.append("(");
            long j11 = iM60324gb;
            sb2.append(m60225Va(j11));
            sb2.append(")");
            textView.setText(sb2.toString());
            this.f54597Q = j11;
            m60317bc();
            return;
        }
        this.f54580B.setText(C8207R.string.check_original_img);
        this.f54643q.setVisibility(8);
    }

    /* renamed from: bc */
    public final void m60317bc() {
        if (m60300Pa()) {
            this.f54643q.setVisibility(0);
        } else {
            this.f54643q.setVisibility(8);
        }
    }

    /* renamed from: cb */
    public final String m60318cb(String path) {
        if (!C26117w.m106867s(path) && path.startsWith("file://")) {
            try {
                return Uri.parse(path).getPath();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: ic */
    public final void m60326ic(CloudDiskFile1 cloudDiskFile1) {
        if (C26117w.m106865q(cloudDiskFile1.getName())) {
            cloudDiskFile1.setName(C0096f.f297g + new SimpleDateFormat(C37316a.f137891a).format(new Date()) + C19747o.f72588d);
        }
        C21593y.m85389o(getContext(), C10355f0.m39500q(cloudDiskFile1, AccountManager.m97946E().m97969F()), new C15581m());
    }

    /* renamed from: jc */
    public void m60327jc(CharSequence isbn) {
        this.f54612a0.m65736s(isbn.toString());
    }

    /* renamed from: kc */
    public final Button m60328kc(View root, int id2) {
        return (Button) root.findViewById(id2);
    }

    /* renamed from: lb */
    public final void m60329lb(CloudObject object) throws NoSuchAlgorithmException {
        TopicImage topicImageM60168s5;
        String strM98171b = ImageUrlBuilder.m98169l(object.getHttp()).m98180k(1080).m98171b();
        if (C33960f.m137127c(object.getHttp())) {
            m60333sb();
            return;
        }
        this.f54617c1.setLitimg(strM98171b);
        this.f54617c1.setImgUrl(object.getHttp());
        this.f54619e = this.f54617c1.getLitimg();
        this.f54593N = this.f54617c1.getImgUrl();
        this.f54592M = this.f54617c1.getLocalPath();
        this.f54614b0 = this.f54617c1.getConfig();
        m60292Ka();
        if ((getActivity() instanceof TopicImageViewerActivity) && (topicImageM60168s5 = ((TopicImageViewerActivity) getActivity()).m60168s5()) != null && topicImageM60168s5.getImageObject() != null && Objects.equals(topicImageM60168s5.getImageObject().getObjectId(), object.getObjectid())) {
            m60284Ab();
        }
    }

    /* renamed from: ob */
    public final void m60331ob() {
        if (getResources().getConfiguration().orientation == 2) {
            this.f54616c0 = 0;
        } else {
            this.f54616c0 = 1;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f54601U = activity;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 2) {
            this.f54616c0 = 0;
        } else {
            this.f54616c0 = 1;
        }
        if (C26117w.m106867s(this.f54631k)) {
            return;
        }
        m60219Rb(new File(this.f54631k));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) throws NoSuchAlgorithmException {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_topic_image_viewer, container, false);
        mo56261qb(viewInflate);
        mo56260pb();
        m60251kb();
        m60258nb();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f54605W0.removeMessages(1);
        C40281c c40281c = this.f54582C0;
        if (c40281c != null && c40281c.m163611m()) {
            this.f54582C0.m163609k();
        }
        C35133c.m139302a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    /* renamed from: pb */
    public void mo56260pb() throws NoSuchAlgorithmException {
        Bundle arguments = getArguments();
        if (arguments == null) {
            this.f54614b0 = new PreviewConfig();
        }
        int i11 = 0;
        this.f54594O = arguments.getBoolean("canCheckOriImg", false);
        this.f54595P = arguments.getBoolean("webp", true);
        this.f54617c1 = (TopicImage) arguments.getParcelable("imageItem");
        this.f54621f = arguments.getInt("offset");
        this.f54623g = arguments.getInt("totalCount");
        this.f54611Z0 = arguments.getInt(C10883e.f36843a);
        this.f54618d1 = arguments.getString("jsonSrt", "");
        TopicImage topicImage = this.f54617c1;
        if (topicImage == null) {
            this.f54614b0 = new PreviewConfig();
        } else if (topicImage.getConfig() != null && this.f54617c1.getImageObject() != null) {
            this.f54614b0 = this.f54617c1.getConfig();
            m60336vb();
        } else if (C26117w.m106867s(this.f54617c1.getImgUrl()) && C26117w.m106867s(this.f54617c1.getLitimg()) && C26117w.m106867s(this.f54617c1.getLocalPath())) {
            this.f54614b0 = new PreviewConfig();
        } else {
            m60330mb();
        }
        m60313Yb();
        m60311Xb();
        this.f54629j.setText((this.f54621f + 1) + "/" + this.f54623g);
        PreviewConfig previewConfig = this.f54614b0;
        if (previewConfig != null) {
            if (previewConfig.getShowReview() == 1) {
                this.f54610Z.setVisibility(0);
            } else {
                this.f54610Z.setVisibility(8);
            }
            View view = this.f54587H;
            if (this.f54614b0.getDownload() == 1) {
                i11 = 8;
            }
            view.setVisibility(i11);
        }
    }

    /* renamed from: rb */
    public final void m60332rb(final String oriPath, File oriFile) {
        if (oriFile.exists()) {
            C6335d.m22917b().m22960c("justShowImage----" + oriFile.getAbsolutePath());
            m60219Rb(oriFile);
            return;
        }
        C6335d.m22917b().m22960c("loadImageWithGlide----" + oriPath);
        m60338xb(oriPath, this.f54593N);
    }

    /* renamed from: wb */
    public final void m60337wb(final String oriPath, final String url) {
        if (C26119y.m106919e0(getActivity())) {
            return;
        }
        this.f54627i.setVisibility(0);
        if (!url.startsWith("http")) {
            C6518a.m23606k(getContext(), "图片预览地址出错了！").m23623s();
            return;
        }
        if (!C26117w.m106867s(this.f54619e)) {
            try {
                this.f54625h.setVisibility(8);
                this.f54613a1.setImageURI(Uri.fromFile(new File(this.f54619e)));
                this.f54613a1.setVisibility(0);
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(f54572t1, "error", e11);
            }
        }
        C6335d.m22919d().m23008u().m22986L().mo22952m("loadImageWithChat\nurl: " + url + "\noriPath: " + oriPath);
        C40496a.m164887c().mo31222a(new C15571g0(url, oriPath)).execute();
    }

    /* renamed from: xb */
    public final void m60338xb(final String oriPath, String url) {
        if (C26119y.m106919e0(getActivity())) {
            return;
        }
        int i11 = this.f54611Z0;
        if (i11 != C10883e.f36879s && i11 != C10883e.f36852e0) {
            this.f54627i.setVisibility(0);
            ComponentCallbacks2C5415k componentCallbacks2C5415kM17352C = ComponentCallbacks2C5403c.m17352C(this.f54601U);
            C5414j<File> c5414jMo17562A = componentCallbacks2C5415kM17352C.mo17562A();
            C5576h c5576h = new C5576h();
            c5576h.m18267F().mo17833b();
            componentCallbacks2C5415kM17352C.mo17582U(c5576h);
            c5414jMo17562A.load(url);
            c5414jMo17562A.mo17550o1(new C15569f0(oriPath, url));
            c5414jMo17562A.m17518A1();
            return;
        }
        m60337wb(oriPath, url);
    }

    /* renamed from: Wa */
    public void mo56258Wa() {
    }
}
