package com.chaoxing.mobile.group.branch;

import ae.C0133a;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import ax.C2815a;
import bf.C2967t;
import com.alibaba.android.arouter.launcher.C3731a;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.media.composer.C6431e;
import com.chaoxing.android.media.composer.C6438l;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.imports.ImportFileInfo;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.bean.UploadAttachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.C10295a;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.clouddisk.CloudObject;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudSelectRules;
import com.chaoxing.mobile.clouddisk.bean.CloudUploadResponse;
import com.chaoxing.mobile.clouddisk.bean.FileCrcResponse;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.clouddisk.upload.C10808c;
import com.chaoxing.mobile.clouddisk.upload.C10811f;
import com.chaoxing.mobile.clouddisk.upload.C10816k;
import com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.C14197o;
import com.chaoxing.mobile.group.TopicVideoTagInfo;
import com.chaoxing.mobile.group.bean.CloudCoverBean;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.librarys.common.C16364d;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.mobile.resource.p246ui.CreateSubjectActivity;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.util.C22795t0;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.record.view.VoicePlayProgressView;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.zhy.view.flowlayout.AbstractC32285a;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagFlowLayout;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import ie.C33960f;
import io.noties.markwon.image.C34306j;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import okhttp3.MultipartBody;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p1017vh.C40739b;
import p1063wv.C41240a;
import p1063wv.C41243d;
import p1156zg.C41939h;
import p1161zl.C41948a;
import p510da.C32512d;
import p584ft.C33147g;
import p624he.C33627c;
import p716kf.C35308d;
import p716kf.InterfaceC35306b;
import p740le.C37443h;
import p878q9.C39261d;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;
import sd.C40045b;
import tf.C40279a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicUploadActivity extends BaseActivity {

    /* renamed from: h1 */
    public static final int f48195h1 = 62245;

    /* renamed from: i1 */
    public static final int f48196i1 = 2;

    /* renamed from: j1 */
    public static final int f48197j1 = 1;

    /* renamed from: k1 */
    public static final int f48198k1 = 1;

    /* renamed from: l1 */
    public static final String f48199l1 = "imgMaxSize";

    /* renamed from: m1 */
    public static final int f48200m1 = 62242;

    /* renamed from: n1 */
    public static final int f48201n1 = 62241;

    /* renamed from: p1 */
    public static final int f48203p1 = 35203;

    /* renamed from: q1 */
    public static final int f48204q1 = 35202;

    /* renamed from: r1 */
    public static final int f48205r1 = 35201;

    /* renamed from: A */
    public AbstractC32285a f48207A;

    /* renamed from: B */
    public AbstractC32285a f48208B;

    /* renamed from: C */
    public LinearLayout f48209C;

    /* renamed from: C0 */
    public LinearLayout f48210C0;

    /* renamed from: D */
    public List<TopicVideoTagInfo> f48211D;

    /* renamed from: E */
    public View f48212E;

    /* renamed from: F */
    public VoicePlayProgressView f48213F;

    /* renamed from: G */
    public TextView f48214G;

    /* renamed from: H */
    public ImageView f48215H;

    /* renamed from: I */
    public TextView f48216I;

    /* renamed from: J */
    public TextView f48217J;

    /* renamed from: K */
    public TextView f48218K;

    /* renamed from: L */
    public String f48219L;

    /* renamed from: M */
    public String f48220M;

    /* renamed from: O */
    public TopicDetailViewModel f48222O;

    /* renamed from: P */
    public LiveData<TData<String>> f48223P;

    /* renamed from: P0 */
    public String f48224P0;

    /* renamed from: Q */
    public long f48225Q;

    /* renamed from: S */
    public int f48227S;

    /* renamed from: T */
    public String f48228T;

    /* renamed from: U */
    public String f48229U;

    /* renamed from: V0 */
    public String f48231V0;

    /* renamed from: W0 */
    public TextView f48233W0;

    /* renamed from: Y */
    public String f48236Y;

    /* renamed from: Y0 */
    public TagFlowLayout f48237Y0;

    /* renamed from: Z */
    public ViewOnClickListenerC18493b0 f48238Z;

    /* renamed from: a0 */
    public LinearLayout f48241a0;

    /* renamed from: b */
    public CToolbar f48243b;

    /* renamed from: b0 */
    public ImageView f48244b0;

    /* renamed from: c */
    public ImportFileInfo f48246c;

    /* renamed from: c0 */
    public RelativeLayout f48247c0;

    /* renamed from: f */
    public long f48253f;

    /* renamed from: f1 */
    public EditorData f48254f1;

    /* renamed from: g */
    public long f48255g;

    /* renamed from: g1 */
    public String f48256g1;

    /* renamed from: h */
    public String f48257h;

    /* renamed from: i */
    public int f48258i;

    /* renamed from: l */
    public InterfaceC39530d<String> f48261l;

    /* renamed from: m */
    public TextView f48262m;

    /* renamed from: n */
    public EditText f48263n;

    /* renamed from: o */
    public EditText f48264o;

    /* renamed from: p */
    public ImageView f48265p;

    /* renamed from: q */
    public ImageView f48266q;

    /* renamed from: r */
    public TextView f48267r;

    /* renamed from: s */
    public ImageView f48268s;

    /* renamed from: t */
    public InputMethodManager f48269t;

    /* renamed from: u */
    public TextView f48270u;

    /* renamed from: v */
    public TextView f48271v;

    /* renamed from: w */
    public ImageButton f48272w;

    /* renamed from: x */
    public ImageButton f48273x;

    /* renamed from: y */
    public View f48274y;

    /* renamed from: z */
    public TagFlowLayout f48275z;

    /* renamed from: o1 */
    public static Executor f48202o1 = C10881c.m41487g();

    /* renamed from: s1 */
    public static String f48206s1 = "https://lcyd.chaoxing.com/apis/file/getFileStatus?objectId=%s&puid=%s";

    /* renamed from: a */
    public int f48240a = 50;

    /* renamed from: d */
    public List<ImportFileInfo> f48249d = new ArrayList();

    /* renamed from: e */
    public List<ImportFileInfo> f48251e = new ArrayList();

    /* renamed from: j */
    public Runnable f48259j = new RunnableC14083t0(this, null);

    /* renamed from: k */
    public ArrayList<CloudDiskFile1> f48260k = new ArrayList<>();

    /* renamed from: N */
    public ArrayList<CloudDiskFile1> f48221N = new ArrayList<>();

    /* renamed from: R */
    public boolean f48226R = false;

    /* renamed from: V */
    public Set<Integer> f48230V = new HashSet();

    /* renamed from: W */
    public int f48232W = 5;

    /* renamed from: X */
    public int f48234X = 3;

    /* renamed from: X0 */
    public Handler f48235X0 = new HandlerC14044a();

    /* renamed from: Z0 */
    public Set<Integer> f48239Z0 = new HashSet();

    /* renamed from: a1 */
    public List<TopicVideoTagInfo> f48242a1 = new ArrayList();

    /* renamed from: b1 */
    public CToolbar.InterfaceC8173c f48245b1 = new C14074p();

    /* renamed from: c1 */
    public int f48248c1 = 0;

    /* renamed from: d1 */
    public Observer f48250d1 = new C14051d0();

    /* renamed from: e1 */
    public Observer f48252e1 = new C14053e0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$a */
    public class HandlerC14044a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$a$a */
        public class a extends AbstractC32285a {
            public a(List datas) {
                super(datas);
            }

            @Override // com.zhy.view.flowlayout.AbstractC32285a
            /* renamed from: d */
            public View mo53768d(FlowLayout parent, final int position, Object sf1) {
                View viewInflate = LayoutInflater.from(TopicUploadActivity.this.getApplicationContext()).inflate(C8207R.layout.layout_topic_vtab, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_tab_name);
                if (sf1 instanceof TopicVideoTagInfo) {
                    textView.setText("" + ((TopicVideoTagInfo) sf1).getTitle());
                    if (TopicUploadActivity.this.f48230V.contains(Integer.valueOf(position))) {
                        textView.setTextColor(Color.parseColor(WheelView.f45509w));
                        return viewInflate;
                    }
                    textView.setTextColor(Color.parseColor("#666666"));
                }
                return viewInflate;
            }
        }

        public HandlerC14044a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            String strM41364a;
            String strM41364a2;
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            int i12 = 0;
            if (i11 == 0) {
                long j11 = TopicUploadActivity.this.f48253f;
                long j12 = TopicUploadActivity.this.f48255g;
                if (j12 != 0) {
                    i12 = (int) (((j11 * 1.0d) / j12) * 100.0d);
                }
                if (TopicUploadActivity.this.f48255g == 0) {
                    strM41364a = "0";
                    if (TopicUploadActivity.this.f48246c != null) {
                        strM41364a2 = C10849w.m41364a(TopicUploadActivity.this.f48246c.length());
                    } else {
                        strM41364a2 = "";
                    }
                } else {
                    strM41364a = C10849w.m41364a(j11);
                    strM41364a2 = C10849w.m41364a(j12);
                }
                String str = strM41364a + "/" + strM41364a2;
                if (TopicUploadActivity.this.f48257h != null) {
                    String unused = TopicUploadActivity.this.f48257h;
                }
                if (TopicUploadActivity.this.f48246c != null) {
                    TopicUploadActivity.this.f48267r.setText(TopicUploadActivity.this.getString(C8207R.string.topicupload_time_size) + str);
                    TopicUploadActivity.this.f48213F.setShowProgress(true);
                    TopicUploadActivity.this.f48213F.setMaxLength(j12);
                    TopicUploadActivity.this.f48213F.setCurLength(j11);
                    TopicUploadActivity.this.f48214G.setText(i12 + C34306j.f129810a);
                } else if (TopicUploadActivity.this.f48246c != null) {
                    TopicUploadActivity.this.f48267r.setText(TopicUploadActivity.this.getString(C8207R.string.topicupload_time_size) + ("0/" + C10849w.m41364a(TopicUploadActivity.this.f48246c.length())));
                }
            } else if (i11 == 1) {
                if (TopicUploadActivity.this.f48260k != null && TopicUploadActivity.this.f48260k.size() > 0) {
                    TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
                    topicUploadActivity.m54120u7((CloudDiskFile1) topicUploadActivity.f48260k.get(0));
                }
            } else if (i11 == 2) {
                if (TopicUploadActivity.this.f48221N != null && TopicUploadActivity.this.f48221N.size() > 0) {
                    TopicUploadActivity topicUploadActivity2 = TopicUploadActivity.this;
                    topicUploadActivity2.m54120u7((CloudDiskFile1) topicUploadActivity2.f48221N.get(0));
                }
            } else if (i11 == 5) {
                if (TopicUploadActivity.this.f48227S == 1 && !TextUtils.isEmpty(TopicUploadActivity.this.f48229U) && TopicUploadActivity.this.f48211D != null && !TopicUploadActivity.this.f48211D.isEmpty()) {
                    for (String str2 : TopicUploadActivity.this.f48229U.split(",")) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < TopicUploadActivity.this.f48211D.size()) {
                                TopicVideoTagInfo topicVideoTagInfo = (TopicVideoTagInfo) TopicUploadActivity.this.f48211D.get(i13);
                                if (str2.equals(((TopicVideoTagInfo) TopicUploadActivity.this.f48211D.get(i13)).getUuid())) {
                                    if (C26117w.m106867s(topicVideoTagInfo.getRootUuid())) {
                                        TopicUploadActivity.this.f48230V.add(Integer.valueOf(i13));
                                    }
                                } else {
                                    i13++;
                                }
                            } else {
                                for (int i14 = 0; i14 < TopicUploadActivity.this.f48211D.size(); i14++) {
                                    TopicVideoTagInfo topicVideoTagInfo2 = (TopicVideoTagInfo) TopicUploadActivity.this.f48211D.get(i14);
                                    if (topicVideoTagInfo2 != null && topicVideoTagInfo2.getChildList() != null && !topicVideoTagInfo2.getChildList().isEmpty()) {
                                        for (TopicVideoTagInfo topicVideoTagInfo3 : topicVideoTagInfo2.getChildList()) {
                                            if (str2.equals(topicVideoTagInfo3.getUuid())) {
                                                TopicUploadActivity.this.f48242a1.add(topicVideoTagInfo3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (TopicUploadActivity.this.f48230V != null && !TopicUploadActivity.this.f48230V.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = TopicUploadActivity.this.f48230V.iterator();
                    while (it.hasNext()) {
                        arrayList.add((TopicVideoTagInfo) TopicUploadActivity.this.f48211D.get(((Integer) it.next()).intValue()));
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            TopicUploadActivity.this.m54105W6((TopicVideoTagInfo) it2.next(), true);
                        }
                    }
                }
                TopicUploadActivity.this.f48274y.setVisibility(0);
                TopicUploadActivity topicUploadActivity3 = TopicUploadActivity.this;
                topicUploadActivity3.f48207A = new a(topicUploadActivity3.f48211D);
                TopicUploadActivity.this.f48275z.setMaxSelectCount(TopicUploadActivity.this.f48232W);
                TopicUploadActivity.this.f48275z.setAdapter(TopicUploadActivity.this.f48207A);
                TopicUploadActivity.this.f48207A.m131608i(TopicUploadActivity.this.f48230V);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$a0 */
    public class C14045a0 implements C40279a.h {
        public C14045a0() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, TopicUploadActivity.this.getResources().getString(C8207R.string.choose_from_cloud))) {
                TopicUploadActivity.this.m54048e7();
                return;
            }
            if (C26117w.m106852d(item, TopicUploadActivity.this.getResources().getString(C8207R.string.choose_pick))) {
                TopicUploadActivity.this.m54099S6(1);
                return;
            }
            if (C26117w.m106852d(item, TopicUploadActivity.this.getResources().getString(C25727R.string.pc_file))) {
                C16364d.m63212y(TopicUploadActivity.this, null, 62245);
                return;
            }
            if (C26117w.m106852d(item, TopicUploadActivity.this.getResources().getString(C8207R.string.attach_take_pic))) {
                TopicUploadActivity.this.m54044c8();
            } else if (C26117w.m106852d(item, TopicUploadActivity.this.getResources().getString(C8207R.string.create_course_picture))) {
                TopicUploadActivity.this.m54086F7();
            } else if (C26117w.m106852d(item, "从视频选择封面")) {
                TopicUploadActivity.this.m54085E7();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$b */
    public class ViewOnClickListenerC14046b implements View.OnClickListener {
        public ViewOnClickListenerC14046b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicUploadActivity.this.m54043c7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$b0 */
    public class C14047b0 implements Observer<List<Object>> {
        public C14047b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<Object> selectedCloudList) {
            if (selectedCloudList != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<Object> it = selectedCloudList.iterator();
                while (it.hasNext()) {
                    CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) it.next();
                    arrayList.add(cloudDiskFile1);
                    TopicUploadActivity.this.f48260k.add(cloudDiskFile1);
                }
                if (TopicUploadActivity.this.f48260k == null || TopicUploadActivity.this.f48260k.size() <= 0) {
                    return;
                }
                TopicUploadActivity.this.m54094N6(false);
                CloudDiskFile1 cloudDiskFile12 = (CloudDiskFile1) TopicUploadActivity.this.f48260k.get(0);
                if (!TextUtils.isEmpty(cloudDiskFile12.getThumbnail())) {
                    ComponentCallbacks2C5403c.m17357H(TopicUploadActivity.this).mo17592t().load(cloudDiskFile12.getThumbnail()).m17547m1(TopicUploadActivity.this.f48265p);
                }
                String str = cloudDiskFile12.getName() + "";
                String strM31327f = TimeFormatter.m31327f(cloudDiskFile12.getDuration() * 1000, TimeFormatter.Format.TT, 2);
                TopicUploadActivity.this.f48225Q = cloudDiskFile12.getDuration();
                TopicUploadActivity.this.m54114j7(str, strM31327f);
                TopicUploadActivity.this.f48235X0.removeCallbacks(TopicUploadActivity.this.f48259j);
                TopicUploadActivity.this.f48235X0.sendEmptyMessage(1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$c */
    public class ViewOnClickListenerC14048c implements View.OnClickListener {
        public ViewOnClickListenerC14048c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C8162a.m31301a(TopicUploadActivity.this.getCurrentFocus());
            TopicUploadActivity.this.m54092M6(1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$c0 */
    public class C14049c0 implements Comparator<TopicVideoTagInfo> {
        public C14049c0() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(TopicVideoTagInfo o12, TopicVideoTagInfo o22) {
            return Integer.compare(o12.getId(), o22.getId());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$d */
    public class ViewOnClickListenerC14050d implements View.OnClickListener {
        public ViewOnClickListenerC14050d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicUploadActivity.this.m54087G7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$d0 */
    public class C14051d0 implements Observer<TData<String>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$d0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ TData val$pStringTData;

            public a(final TData val$pStringTData) {
                this.val$pStringTData = val$pStringTData;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                TopicUploadActivity.this.f48212E.setVisibility(8);
                C6518a.m23606k(TopicUploadActivity.this, this.val$pStringTData.getMsg()).m23623s();
                if (TopicUploadActivity.this.f48227S == 1) {
                    WebViewerUtil.m93623c().m93629h(1);
                    EventBus.getDefault().post(new C40739b(5));
                    TopicUploadActivity.this.setResult(-1);
                } else {
                    TopicUploadActivity.this.setResult(-1);
                }
                TopicUploadActivity.this.finish();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C14051d0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> pStringTData) {
            if (pStringTData.getResult() == 1) {
                TopicUploadActivity.this.f48235X0.postDelayed(new a(pStringTData), 1000L);
                return;
            }
            TopicUploadActivity.this.f48243b.getRightAction().setEnabled(true);
            TopicUploadActivity.this.f48212E.setVisibility(8);
            C6518a.m23606k(TopicUploadActivity.this, pStringTData.getErrorMsg()).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$e */
    public class ViewOnClickListenerC14052e implements View.OnClickListener {
        public ViewOnClickListenerC14052e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicUploadActivity.this.m54087G7();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$e0 */
    public class C14053e0 implements Observer<TData<TopicVideoTagList>> {
        public C14053e0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<TopicVideoTagList> pStringTData) {
            if (pStringTData.getResult() == 1) {
                TopicUploadActivity.this.f48212E.setVisibility(8);
                if (pStringTData.getData() != null) {
                    TopicUploadActivity.this.f48211D = pStringTData.getData().getList();
                    if (TopicUploadActivity.this.f48211D != null && !TopicUploadActivity.this.f48211D.isEmpty()) {
                        TopicUploadActivity.this.f48235X0.sendEmptyMessage(5);
                        return;
                    } else {
                        TopicUploadActivity.this.f48274y.setVisibility(8);
                        return;
                    }
                }
                return;
            }
            TopicUploadActivity.this.f48212E.setVisibility(8);
            TopicUploadActivity.this.f48274y.setVisibility(8);
            if (!TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                C6518a.m23606k(TopicUploadActivity.this, pStringTData.getErrorMsg()).m23623s();
            } else {
                C6518a.m23606k(TopicUploadActivity.this, "获取视频标签失败").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$f */
    public class C14054f implements TextWatcher {
        public C14054f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (strTrim.length() > 0) {
                TopicUploadActivity.this.f48272w.setVisibility(0);
            } else {
                TopicUploadActivity.this.f48272w.setVisibility(8);
            }
            if (!TextUtils.isEmpty(strTrim) && strTrim.length() > TopicUploadActivity.this.f48240a) {
                TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
                C6518a.m23606k(topicUploadActivity, topicUploadActivity.getString(C8207R.string.topic_learning_max_video_title)).m23623s();
                s11.delete(TopicUploadActivity.this.f48240a, strTrim.length());
                strTrim = s11.toString().trim();
            }
            TopicUploadActivity.this.f48262m.setText(String.format("%s/50", Integer.valueOf(strTrim.length())));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$f0 */
    public class RunnableC14055f0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Uri val$videoUri;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$f0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ UploadAttachment val$uploadAttachment;

            public a(final UploadAttachment val$uploadAttachment) {
                this.val$uploadAttachment = val$uploadAttachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                AttVideo att_video;
                NBSRunnableInstrumentation.preRunMethod(this);
                UploadAttachment uploadAttachment = this.val$uploadAttachment;
                if (uploadAttachment != null && (att_video = uploadAttachment.getAttachment().getAtt_video()) != null) {
                    String file_path = att_video.getFile_path();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new ImportFileInfo(file_path));
                    TopicUploadActivity.this.f48249d = arrayList;
                    TopicUploadActivity.this.m54094N6(false);
                    TopicUploadActivity.this.initData();
                    TopicUploadActivity.this.m54018O7();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC14055f0(final Uri val$videoUri) {
            this.val$videoUri = val$videoUri;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
            TopicUploadActivity.this.f48235X0.post(new a(C22795t0.m91472b(topicUploadActivity, this.val$videoUri, topicUploadActivity.f48254f1.getId(), C10883e.f36841Y)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$g */
    public class C14056g implements TextWatcher {
        public C14056g() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (strTrim.length() > 0) {
                TopicUploadActivity.this.f48273x.setVisibility(0);
            } else {
                TopicUploadActivity.this.f48273x.setVisibility(8);
            }
            if (!TextUtils.isEmpty(strTrim) && strTrim.length() > 500) {
                TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
                C6518a.m23606k(topicUploadActivity, topicUploadActivity.getString(C8207R.string.topic_learning_max_video_des)).m23623s();
                s11.delete(500, strTrim.length());
                s11.toString().getClass();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$g0 */
    public class DialogInterfaceOnClickListenerC14057g0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14057g0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            TopicUploadActivity.this.m54020P6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$h */
    public class ViewOnClickListenerC14058h implements View.OnClickListener {
        public ViewOnClickListenerC14058h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicUploadActivity.this.f48263n.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$h0 */
    public class RunnableC14059h0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14059h0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!TextUtils.isEmpty(TopicUploadActivity.this.f48256g1)) {
                TopicUploadActivity.this.f48265p.setVisibility(8);
                TopicUploadActivity.this.f48266q.setVisibility(0);
                ComponentCallbacks2C5403c.m17357H(TopicUploadActivity.this).mo17592t().load(TopicUploadActivity.this.f48256g1).m17547m1(TopicUploadActivity.this.f48266q);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$i */
    public class ViewOnClickListenerC14060i implements View.OnClickListener {
        public ViewOnClickListenerC14060i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicUploadActivity.this.f48264o.setText("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$i0 */
    public class C14061i0 implements ViewOnClickListenerC18493b0.a {
        public C14061i0() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            if (C33147g.m134601b(500L)) {
                return;
            }
            TopicUploadActivity.this.m54088I7("1");
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
            TopicUploadActivity.this.finish();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$j */
    public class DialogInterfaceOnClickListenerC14062j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14062j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicUploadActivity.this.m54121v7();
            TopicUploadActivity.this.f48244b0.clearAnimation();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$j0 */
    public class C14063j0 implements InterfaceC40499d<com.chaoxing.mobile.course.bean.TData<CloudObject>> {
        public C14063j0() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(com.chaoxing.mobile.course.bean.TData<CloudObject> data) {
            if (data == null || data.getResult() != 1) {
                TopicUploadActivity.this.f48212E.setVisibility(8);
                String errorMsg = data != null ? data.getErrorMsg() : null;
                if (TextUtils.isEmpty(errorMsg)) {
                    C6518a.m23606k(TopicUploadActivity.this, "暂无封面,请稍后再试").m23623s();
                    return;
                } else {
                    C6518a.m23606k(TopicUploadActivity.this, errorMsg).m23623s();
                    return;
                }
            }
            TopicUploadActivity.this.f48212E.setVisibility(8);
            CloudObject data2 = data.getData();
            if (data2 == null) {
                C6518a.m23606k(TopicUploadActivity.this, "暂无封面,请稍后再试").m23623s();
                return;
            }
            String thumbnails = data2.getThumbnails();
            if (TextUtils.isEmpty(thumbnails)) {
                C6518a.m23606k(TopicUploadActivity.this, "暂无封面,请稍后再试").m23623s();
                return;
            }
            if (thumbnails.substring(thumbnails.length() - 1, thumbnails.length()).contains("/")) {
                thumbnails = thumbnails.substring(0, thumbnails.length() - 1);
            }
            TopicUploadActivity.this.m54118p7(thumbnails);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            TopicUploadActivity.this.f48212E.setVisibility(8);
            C6518a.m23606k(TopicUploadActivity.this, "暂无封面,请稍后再试").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$k */
    public class C14064k implements TagFlowLayout.InterfaceC32283b {
        public C14064k() {
        }

        @Override // com.zhy.view.flowlayout.TagFlowLayout.InterfaceC32283b
        /* renamed from: a */
        public void mo54133a(Set<Integer> selectPosSet) {
            TopicUploadActivity.this.f48230V = selectPosSet;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$k0 */
    public class C14065k0 implements InterfaceC40498c<com.chaoxing.mobile.course.bean.TData<CloudObject>> {

        /* renamed from: a */
        public final /* synthetic */ String f48295a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$k0$a */
        public class a extends C2815a<com.chaoxing.mobile.course.bean.TData<CloudObject>> {
            public a() {
            }
        }

        public C14065k0(final String val$pObjctId) {
            this.f48295a = val$pObjctId;
        }

        /* renamed from: a */
        public com.chaoxing.mobile.course.bean.TData<CloudObject> m54134a() {
            com.chaoxing.mobile.course.bean.TData<CloudObject> tData;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String puid = AccountManager.m97946E().m97969F().getPuid();
                tData = (com.chaoxing.mobile.course.bean.TData) C41243d.m166798a().m107936s(C33627c.m135962j(String.format(TopicUploadActivity.f48206s1, "" + this.f48295a, puid), new C40045b().mo132436a()), new a().m2969g());
            } catch (Exception e11) {
                e11.printStackTrace();
                tData = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tData;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ com.chaoxing.mobile.course.bean.TData<CloudObject> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            com.chaoxing.mobile.course.bean.TData<CloudObject> tDataM54134a = m54134a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataM54134a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$l */
    public class C14066l implements TagFlowLayout.InterfaceC32284c {
        public C14066l() {
        }

        @Override // com.zhy.view.flowlayout.TagFlowLayout.InterfaceC32284c
        /* renamed from: a */
        public boolean mo54135a(View view, int position, FlowLayout parent) {
            TextView textView = (TextView) view.findViewById(C8207R.id.tv_tab_name);
            TopicVideoTagInfo topicVideoTagInfo = (TopicVideoTagInfo) TopicUploadActivity.this.f48211D.get(position);
            if (TopicUploadActivity.this.f48230V == null || TopicUploadActivity.this.f48230V.size() <= 0) {
                TopicUploadActivity.this.m54084D7(topicVideoTagInfo);
                textView.setTextColor(Color.parseColor("#666666"));
                return false;
            }
            if (TopicUploadActivity.this.f48230V.contains(Integer.valueOf(position))) {
                textView.setTextColor(Color.parseColor(WheelView.f45509w));
                TopicUploadActivity.this.m54105W6(topicVideoTagInfo, true);
                return false;
            }
            textView.setTextColor(Color.parseColor("#666666"));
            TopicUploadActivity.this.m54084D7(topicVideoTagInfo);
            if (TopicUploadActivity.this.f48232W <= 0 || TopicUploadActivity.this.f48230V.size() < TopicUploadActivity.this.f48232W) {
                return false;
            }
            TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
            C6518a.m23606k(topicUploadActivity, topicUploadActivity.getString(C8207R.string.topic_learning_max_tag)).m23623s();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$l0 */
    public class C14067l0 implements InterfaceC40499d<CloudCoverBean> {

        /* renamed from: a */
        public final /* synthetic */ String f48299a;

        public C14067l0(final String val$url) {
            this.f48299a = val$url;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(CloudCoverBean data) {
            TopicUploadActivity.this.f48212E.setVisibility(8);
            if (data == null) {
                C6518a.m23606k(TopicUploadActivity.this, "云盘旧数据,暂不支持此功能").m23623s();
                return;
            }
            List<Integer> data2 = data.getData();
            if (data2 == null || data2.isEmpty()) {
                return;
            }
            Intent intent = new Intent();
            intent.setClass(TopicUploadActivity.this, SelectCloudCoverActivity.class);
            intent.putExtra("thumbnails", this.f48299a);
            intent.putExtra("cloudCoverBean", data);
            TopicUploadActivity.this.startActivityForResult(intent, 35202);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            TopicUploadActivity.this.f48212E.setVisibility(8);
            C6518a.m23606k(TopicUploadActivity.this, "暂无封面,请稍后再试").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$m */
    public class C14068m extends AbstractC32285a {
        public C14068m(List datas) {
            super(datas);
        }

        @Override // com.zhy.view.flowlayout.AbstractC32285a
        /* renamed from: d */
        public View mo53768d(FlowLayout parent, final int position, Object sf1) {
            View viewInflate = LayoutInflater.from(TopicUploadActivity.this.getApplicationContext()).inflate(C8207R.layout.layout_topic_vtab, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tv_tab_name);
            if (sf1 instanceof TopicVideoTagInfo) {
                TopicVideoTagInfo topicVideoTagInfo = (TopicVideoTagInfo) sf1;
                textView.setText("" + topicVideoTagInfo.getTitle());
                if (TopicUploadActivity.this.f48242a1.contains(topicVideoTagInfo)) {
                    textView.setTextColor(Color.parseColor(WheelView.f45509w));
                    return viewInflate;
                }
                textView.setTextColor(Color.parseColor("#666666"));
            }
            return viewInflate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$m0 */
    public class C14069m0 implements InterfaceC40498c<CloudCoverBean> {

        /* renamed from: a */
        public final /* synthetic */ String f48302a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$m0$a */
        public class a extends C2815a<CloudCoverBean> {
            public a() {
            }
        }

        public C14069m0(final String val$url) {
            this.f48302a = val$url;
        }

        /* renamed from: a */
        public CloudCoverBean m54137a() {
            CloudCoverBean cloudCoverBean;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                cloudCoverBean = (CloudCoverBean) C41243d.m166798a().m107936s(C33627c.m135959g(this.f48302a + "-orig/info.json"), new a().m2969g());
            } catch (Exception e11) {
                e11.printStackTrace();
                cloudCoverBean = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cloudCoverBean;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ CloudCoverBean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CloudCoverBean cloudCoverBeanM54137a = m54137a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return cloudCoverBeanM54137a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$n */
    public class C14070n implements TagFlowLayout.InterfaceC32283b {
        public C14070n() {
        }

        @Override // com.zhy.view.flowlayout.TagFlowLayout.InterfaceC32283b
        /* renamed from: a */
        public void mo54133a(Set<Integer> selectPosSet) {
            TopicUploadActivity.this.f48239Z0 = selectPosSet;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$n0 */
    public class ViewOnClickListenerC14071n0 implements View.OnClickListener {
        public ViewOnClickListenerC14071n0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C8162a.m31301a(TopicUploadActivity.this.getCurrentFocus());
            TopicUploadActivity.this.m54092M6(2);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$o */
    public class C14072o implements TagFlowLayout.InterfaceC32284c {

        /* renamed from: a */
        public final /* synthetic */ List f48307a;

        public C14072o(final List val$listChile) {
            this.f48307a = val$listChile;
        }

        @Override // com.zhy.view.flowlayout.TagFlowLayout.InterfaceC32284c
        /* renamed from: a */
        public boolean mo54135a(View view, int position, FlowLayout parent) {
            TextView textView = (TextView) view.findViewById(C8207R.id.tv_tab_name);
            TopicVideoTagInfo topicVideoTagInfo = (TopicVideoTagInfo) this.f48307a.get(position);
            if (TopicUploadActivity.this.f48242a1.contains(topicVideoTagInfo)) {
                textView.setTextColor(Color.parseColor("#666666"));
                TopicUploadActivity.this.m54123y7(topicVideoTagInfo);
                return false;
            }
            if (TopicUploadActivity.this.f48234X <= 0 || TopicUploadActivity.this.m54104U6(topicVideoTagInfo) < TopicUploadActivity.this.f48234X) {
                textView.setTextColor(Color.parseColor(WheelView.f45509w));
                TopicUploadActivity.this.f48242a1.add(topicVideoTagInfo);
                return false;
            }
            TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
            C6518a.m23606k(topicUploadActivity, topicUploadActivity.getString(C8207R.string.topic_learning_max_ctag)).m23623s();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$o0 */
    public class ViewOnClickListenerC14073o0 implements View.OnClickListener {
        public ViewOnClickListenerC14073o0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
            C22674c.m90871b(topicUploadActivity, topicUploadActivity.getString(C8207R.string.setting_user_protocol), "https://homewh.chaoxing.com/agree/userAgreement");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$p */
    public class C14074p implements CToolbar.InterfaceC8173c {
        public C14074p() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == TopicUploadActivity.this.f48243b.getLeftAction()) {
                TopicUploadActivity.this.onBackPressed();
                return;
            }
            if (actionView != TopicUploadActivity.this.f48243b.getRightAction() || C33147g.m134601b(500L)) {
                return;
            }
            if (TopicUploadActivity.this.f48263n.getText().toString().isEmpty()) {
                C6518a.m23606k(TopicUploadActivity.this, "标题不能为空").m23623s();
            } else if (TopicUploadActivity.this.f48211D == null || TopicUploadActivity.this.f48211D.isEmpty() || TopicUploadActivity.this.f48230V.size() != 0) {
                TopicUploadActivity.this.m54088I7("");
            } else {
                C6518a.m23606k(TopicUploadActivity.this, "请选择频道").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$p0 */
    public class ViewOnClickListenerC14075p0 implements View.OnClickListener {
        public ViewOnClickListenerC14075p0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C22674c.m90871b(TopicUploadActivity.this, "创作公约", "https://sharewh2.xuexi365.com/share/7b31983f-7737-4aef-8676-53e3ee4b2089?t=3");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$q */
    public class C14076q implements C6438l.c {

        /* renamed from: a */
        public final /* synthetic */ ImportFileInfo f48312a;

        public C14076q(final ImportFileInfo val$file) {
            this.f48312a = val$file;
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: b */
        public void mo23414b(@NonNull File outputFile) throws IOException {
            TopicUploadActivity.this.f48241a0.setVisibility(8);
            TopicUploadActivity.this.f48244b0.clearAnimation();
            TopicUploadActivity.this.f48213F.setVisibility(0);
            TopicUploadActivity.this.f48214G.setVisibility(0);
            ImportFileInfo importFileInfo = new ImportFileInfo(outputFile.getPath());
            TopicUploadActivity.this.f48246c = importFileInfo;
            TopicUploadActivity.this.f48253f = 0L;
            TopicUploadActivity.this.f48255g = (int) importFileInfo.length();
            this.f48312a.setUpload(0);
            TopicUploadActivity.this.f48251e.remove(this.f48312a);
            TopicUploadActivity.this.f48251e.add(importFileInfo);
            TopicUploadActivity.this.m54107X7(importFileInfo);
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: c */
        public void mo23415c(@Nullable Exception exception) throws IOException {
            TopicUploadActivity.this.f48241a0.setVisibility(8);
            TopicUploadActivity.this.f48244b0.clearAnimation();
            TopicUploadActivity.this.f48213F.setVisibility(0);
            TopicUploadActivity.this.f48214G.setVisibility(0);
            TopicUploadActivity.this.m54107X7(this.f48312a);
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        /* renamed from: a */
        public void mo23413a(long timeUs) {
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onProgress(double progress) {
        }

        @Override // com.chaoxing.android.media.composer.C6438l.c
        public void onCanceled() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$q0 */
    public class ViewOnClickListenerC14077q0 implements View.OnClickListener {
        public ViewOnClickListenerC14077q0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
            topicUploadActivity.m54093M7(topicUploadActivity.getString(C8207R.string.topic_learning_dele_video));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$r */
    public class C14078r implements Observer<C32518b<FileCrcResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ImportFileInfo f48315a;

        /* renamed from: b */
        public final /* synthetic */ String f48316b;

        public C14078r(final ImportFileInfo val$file, final String val$crc) {
            this.f48315a = val$file;
            this.f48316b = val$crc;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<FileCrcResponse> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    FileCrcResponse fileCrcResponse = apiResponse.f125855c;
                    if (fileCrcResponse != null) {
                        TopicUploadActivity.this.m54097Q7(this.f48315a, fileCrcResponse.isExist(), this.f48316b);
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$r0 */
    public class ViewOnClickListenerC14079r0 implements View.OnClickListener {
        public ViewOnClickListenerC14079r0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
            topicUploadActivity.showSoftInput(topicUploadActivity.f48263n);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$s */
    public class C14080s extends AbstractC33340c<FileCrcResponse> {
        public C14080s() {
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public FileCrcResponse mo879a(ResponseBody responseBody) throws IOException {
            return (FileCrcResponse) C0133a.m637b(responseBody.string(), FileCrcResponse.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$s0 */
    public class ViewOnClickListenerC14081s0 implements View.OnClickListener {
        public ViewOnClickListenerC14081s0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            TopicUploadActivity topicUploadActivity = TopicUploadActivity.this;
            topicUploadActivity.showSoftInput(topicUploadActivity.f48264o);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$t */
    public class C14082t implements InterfaceC10812g {
        public C14082t() {
        }

        @Override // com.chaoxing.mobile.clouddisk.upload.InterfaceC10812g
        /* renamed from: a */
        public void mo39433a(long bytesWritten, long contentLength, boolean done) {
            TopicUploadActivity.this.m54027U7(bytesWritten, contentLength);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$t0 */
    public class RunnableC14083t0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC14083t0() {
        }

        public /* synthetic */ RunnableC14083t0(TopicUploadActivity topicUploadActivity, HandlerC14044a handlerC14044a) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            TopicUploadActivity.m54060m6(TopicUploadActivity.this);
            TopicUploadActivity.this.f48235X0.postDelayed(this, 1000L);
            TopicUploadActivity.this.f48235X0.sendEmptyMessage(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$u */
    public class C14084u implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ ImportFileInfo f48322a;

        public C14084u(final ImportFileInfo val$file) {
            this.f48322a = val$file;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106867s(response.m160413a())) {
                TopicUploadActivity.this.m54112g7(response, this.f48322a);
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> apiResponse, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$v */
    public class DialogInterfaceOnClickListenerC14085v implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14085v() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicUploadActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$w */
    public class C14086w implements Observer<C32518b<CloudUploadResponse>> {

        /* renamed from: a */
        public final /* synthetic */ ImportFileInfo f48325a;

        public C14086w(final ImportFileInfo val$file) {
            this.f48325a = val$file;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<CloudUploadResponse> apiResponse) {
            CloudUploadResponse cloudUploadResponse;
            if (apiResponse.m132376g() && (cloudUploadResponse = apiResponse.f125855c) != null) {
                TopicUploadActivity.this.m54113h7(this.f48325a, cloudUploadResponse);
            } else if (apiResponse.m132373d()) {
                this.f48325a.setUpload(2);
                TopicUploadActivity.this.m54102T7(this.f48325a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$x */
    public class DialogInterfaceOnClickListenerC14087x implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC14087x() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            TopicUploadActivity.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$y */
    public class DialogInterfaceOnClickListenerC14088y implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f48328a;

        public DialogInterfaceOnClickListenerC14088y(final CustomerDialog val$dialog) {
            this.f48328a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            TopicUploadActivity.this.m54023R6();
            TopicUploadActivity.this.finish();
            this.f48328a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.TopicUploadActivity$z */
    public class DialogInterfaceOnClickListenerC14089z implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f48330a;

        public DialogInterfaceOnClickListenerC14089z(final CustomerDialog val$dialog) {
            this.f48330a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f48330a.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P6 */
    public void m54020P6() {
        this.f48258i = 0;
        this.f48235X0.postDelayed(this.f48259j, 1000L);
        for (ImportFileInfo importFileInfo : this.f48251e) {
            if (importFileInfo.getUpload() == 0) {
                this.f48246c = importFileInfo;
                this.f48253f = 0L;
                this.f48255g = (int) importFileInfo.length();
                m54101T6(this.f48246c);
                return;
            }
        }
    }

    /* renamed from: N6 */
    public final void m54094N6(boolean isAdd) {
        m54122x7(false);
        if (!isAdd) {
            this.f48268s.setVisibility(0);
            this.f48215H.setVisibility(8);
            this.f48213F.setVisibility(8);
            this.f48214G.setVisibility(8);
            this.f48265p.setVisibility(0);
            this.f48265p.setBackgroundResource(C8207R.drawable.best_lib_topic_up_video_bg);
            this.f48266q.setBackground(null);
            this.f48266q.setVisibility(8);
            this.f48267r.setVisibility(0);
            this.f48216I.setVisibility(0);
            this.f48217J.setVisibility(8);
            this.f48218K.setVisibility(0);
            this.f48241a0.setVisibility(0);
            m54103U4();
            return;
        }
        this.f48226R = false;
        this.f48268s.setVisibility(8);
        this.f48215H.setVisibility(8);
        this.f48213F.setVisibility(8);
        this.f48214G.setVisibility(8);
        this.f48266q.setVisibility(8);
        this.f48266q.setBackground(null);
        this.f48265p.setVisibility(0);
        this.f48265p.setBackground(null);
        this.f48265p.setImageResource(C8207R.drawable.bg_circle_border_ff0099ff_transparent_xx);
        this.f48267r.setVisibility(8);
        this.f48216I.setVisibility(8);
        this.f48217J.setVisibility(0);
        this.f48218K.setVisibility(8);
        this.f48241a0.setVisibility(8);
        this.f48244b0.clearAnimation();
    }

    /* renamed from: Q7 */
    public final void m54097Q7(ImportFileInfo file, boolean exist, String crc) {
        m54098R7(file, exist, crc, null);
    }

    /* renamed from: u7 */
    public final void m54120u7(CloudDiskFile1 pCloudDiskFile1) {
        this.f48226R = true;
        m54122x7(true);
        this.f48215H.setVisibility(0);
        this.f48213F.setVisibility(8);
        this.f48214G.setVisibility(8);
        this.f48241a0.setVisibility(8);
        String strM41364a = (pCloudDiskFile1 == null || TextUtils.isEmpty(pCloudDiskFile1.getSize())) ? "" : C10849w.m41364a(Double.parseDouble(pCloudDiskFile1.getSize()));
        this.f48267r.setText(getString(C8207R.string.topicupload_time_size) + strM41364a);
    }

    /* renamed from: L7 */
    private void m54016L7() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(getResources().getString(C8207R.string.cancel_batch_upload));
        customerDialog.m24869N(getResources().getString(C8207R.string.exit), new DialogInterfaceOnClickListenerC14088y(customerDialog));
        customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC14089z(customerDialog));
        customerDialog.show();
    }

    /* renamed from: Q6 */
    private boolean m54021Q6() {
        Iterator<ImportFileInfo> it = this.f48251e.iterator();
        while (it.hasNext()) {
            if (it.next().getUpload() == 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R6 */
    public void m54023R6() {
        InterfaceC39530d<String> interfaceC39530d = this.f48261l;
        if (interfaceC39530d != null) {
            if (!interfaceC39530d.isCanceled()) {
                this.f48261l.cancel();
            }
            this.f48261l = null;
        }
        Runnable runnable = this.f48259j;
        if (runnable != null) {
            this.f48235X0.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U7 */
    public void m54027U7(long transfer, long total) {
        InterfaceC39530d<String> interfaceC39530d = this.f48261l;
        if (interfaceC39530d == null || !interfaceC39530d.isCanceled()) {
            this.f48253f = transfer;
            this.f48255g = total;
            if (this.f48258i > 0) {
                this.f48257h = C10849w.m41364a(transfer / r4);
            } else {
                this.f48257h = "0";
            }
        }
    }

    /* renamed from: V6 */
    private long m54029V6() {
        List<ImportFileInfo> list = this.f48251e;
        if (list != null && !list.isEmpty()) {
            Iterator<ImportFileInfo> it = this.f48251e.iterator();
            long length = 0;
            while (it.hasNext()) {
                length += it.next().length();
            }
            if (length > C28841g.f108546e) {
                return length;
            }
        }
        return 0L;
    }

    /* renamed from: V7 */
    private boolean m54030V7() {
        List<ImportFileInfo> list = this.f48251e;
        if (list == null || list.size() <= 0) {
            return false;
        }
        this.f48235X0.sendEmptyMessage(1);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c7 */
    public void m54043c7() {
        ArrayList<CloudDiskFile1> arrayList = this.f48260k;
        if (arrayList != null && arrayList.size() > 0) {
            Intent intent = new Intent(this, (Class<?>) AttachmentVideoActivity.class);
            intent.putExtra("videoAttachment", C10355f0.m39482h(this.f48260k.get(0)));
            startActivity(intent);
            return;
        }
        ArrayList<CloudDiskFile1> arrayList2 = this.f48221N;
        if (arrayList2 == null || arrayList2.size() <= 0) {
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) AttachmentVideoActivity.class);
        intent2.putExtra("videoAttachment", C10355f0.m39482h(this.f48221N.get(0)));
        startActivity(intent2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e7 */
    public void m54048e7() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C10355f0.m39447G0());
        CloudSelectRules cloudSelectRules = new CloudSelectRules();
        cloudSelectRules.setMaxCount(1);
        cloudSelectRules.setTitleClickAble(1);
        cloudSelectRules.setFolderEnable(1);
        cloudSelectRules.setSupportExp(arrayList);
        cloudSelectRules.setSubscribeSupportExp(new ArrayList());
        cloudSelectRules.setFilterType(CloudFragment.Category.video.name());
        ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39766k(this, cloudSelectRules).observe(this, new C14047b0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        List<ImportFileInfo> list = this.f48249d;
        if (list != null && !list.isEmpty()) {
            Iterator<ImportFileInfo> it = this.f48249d.iterator();
            while (it.hasNext()) {
                it.next().setUpload(0);
            }
            this.f48251e.addAll(this.f48249d);
        }
        List<ImportFileInfo> list2 = this.f48251e;
        if (list2 != null && list2.size() > 0) {
            this.f48246c = this.f48251e.get(0);
        }
        m54122x7(false);
        ImportFileInfo importFileInfo = this.f48246c;
        if (importFileInfo != null) {
            int iM39446G = C10355f0.m39446G(this, importFileInfo);
            if (TextUtils.isEmpty(this.f48246c.getAbsolutePath())) {
                this.f48265p.setImageResource(iM39446G);
            } else {
                ComponentCallbacks2C5403c.m17357H(this).mo17592t().mo17509k(Uri.fromFile(new File(this.f48246c.getAbsolutePath()))).m17547m1(this.f48265p);
            }
            String str = this.f48246c.getName() + "";
            String strM31327f = TimeFormatter.m31327f(m54109Z6(this.f48246c.getAbsolutePath()), TimeFormatter.Format.TT, 2);
            this.f48225Q = Long.parseLong((m54109Z6(this.f48246c.getAbsolutePath()) / 1000) + "");
            m54114j7(str, strM31327f);
        }
    }

    private void initView() {
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f48212E = viewFindViewById;
        viewFindViewById.setVisibility(8);
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f48243b = cToolbar;
        cToolbar.setOnActionClickListener(this.f48245b1);
        this.f48243b.getTitleView().setText(getString(C8207R.string.topic_learning_title));
        this.f48263n = (EditText) findViewById(C8207R.id.ed_video_title);
        this.f48262m = (TextView) findViewById(C8207R.id.tv_titlesize);
        this.f48264o = (EditText) findViewById(C8207R.id.ed_video_dec);
        this.f48272w = (ImageButton) findViewById(C8207R.id.ibtn_clear);
        this.f48273x = (ImageButton) findViewById(C8207R.id.ibtn_clear2);
        this.f48265p = (ImageView) findViewById(C8207R.id.iv_icon);
        this.f48266q = (ImageView) findViewById(C8207R.id.iv_cover);
        this.f48213F = (VoicePlayProgressView) findViewById(C8207R.id.vPlayProgressView_expend);
        this.f48214G = (TextView) findViewById(C8207R.id.tv_process_expend);
        this.f48215H = (ImageView) findViewById(C8207R.id.im_play_sp);
        this.f48216I = (TextView) findViewById(C8207R.id.tv_time);
        this.f48267r = (TextView) findViewById(C8207R.id.tv_upload);
        this.f48268s = (ImageView) findViewById(C8207R.id.tvOptioin);
        this.f48217J = (TextView) findViewById(C8207R.id.tv_addvideo);
        TextView textView = (TextView) findViewById(C8207R.id.tv_bj_cover);
        this.f48218K = textView;
        textView.setOnClickListener(new ViewOnClickListenerC14071n0());
        TextView textView2 = (TextView) findViewById(C8207R.id.tv_user_xy);
        this.f48270u = textView2;
        textView2.setOnClickListener(new ViewOnClickListenerC14073o0());
        TextView textView3 = (TextView) findViewById(C8207R.id.tv_writing_conventions);
        this.f48271v = textView3;
        textView3.setOnClickListener(new ViewOnClickListenerC14075p0());
        this.f48268s.setOnClickListener(new ViewOnClickListenerC14077q0());
        this.f48263n.setOnClickListener(new ViewOnClickListenerC14079r0());
        this.f48264o.setOnClickListener(new ViewOnClickListenerC14081s0());
        this.f48215H.setOnClickListener(new ViewOnClickListenerC14046b());
        this.f48217J.setOnClickListener(new ViewOnClickListenerC14048c());
        this.f48274y = findViewById(C8207R.id.linear_tag_);
        this.f48275z = (TagFlowLayout) findViewById(C8207R.id.id_flowlayout_tj);
        this.f48209C = (LinearLayout) findViewById(C8207R.id.ll_layout_second);
        this.f48241a0 = (LinearLayout) findViewById(C8207R.id.ll_load);
        this.f48244b0 = (ImageView) findViewById(C8207R.id.spin_kit);
        this.f48233W0 = (TextView) findViewById(C8207R.id.text_compilation_name);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.btn_compilation);
        this.f48247c0 = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC14050d());
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.compilation);
        this.f48210C0 = linearLayout;
        linearLayout.setOnClickListener(new ViewOnClickListenerC14052e());
        m54115k7();
        initData();
        m54090K7();
        this.f48263n.addTextChangedListener(new C14054f());
        this.f48264o.addTextChangedListener(new C14056g());
        this.f48272w.setOnClickListener(new ViewOnClickListenerC14058h());
        this.f48273x.setOnClickListener(new ViewOnClickListenerC14060i());
        if (TextUtils.isEmpty(this.f48220M)) {
            this.f48273x.setVisibility(8);
        } else {
            this.f48264o.setText(this.f48220M);
            this.f48273x.setVisibility(0);
        }
    }

    /* renamed from: m6 */
    public static /* synthetic */ int m54060m6(TopicUploadActivity topicUploadActivity) {
        int i11 = topicUploadActivity.f48258i;
        topicUploadActivity.f48258i = i11 + 1;
        return i11;
    }

    /* renamed from: D7 */
    public final void m54084D7(TopicVideoTagInfo videoTagInfo) {
        LinearLayout linearLayout = this.f48209C;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            m54123y7(videoTagInfo);
            Set<Integer> set = this.f48230V;
            if (set == null || set.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = this.f48230V.iterator();
            while (it.hasNext()) {
                arrayList.add(this.f48211D.get(it.next().intValue()));
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                m54105W6((TopicVideoTagInfo) it2.next(), true);
            }
        }
    }

    /* renamed from: E7 */
    public final void m54085E7() {
        CloudDiskFile1 cloudDiskFile1;
        ArrayList<CloudDiskFile1> arrayList = this.f48260k;
        if (arrayList == null || arrayList.size() <= 0) {
            ArrayList<CloudDiskFile1> arrayList2 = this.f48221N;
            cloudDiskFile1 = (arrayList2 == null || arrayList2.size() <= 0) ? null : this.f48221N.get(0);
        } else {
            cloudDiskFile1 = this.f48260k.get(0);
        }
        if (cloudDiskFile1 != null) {
            m54116m7(cloudDiskFile1.getObjectId());
        } else {
            C6518a.m23606k(this, "暂无封面,请稍后再试").m23623s();
        }
    }

    /* renamed from: G7 */
    public final void m54087G7() {
        Intent intent = new Intent();
        intent.setClass(this, TopicVideoCollectionActivity.class);
        intent.putExtra("bbsid", this.f48219L);
        startActivityForResult(intent, f48203p1);
    }

    /* renamed from: I7 */
    public final void m54088I7(String draft) {
        CloudDiskFile1 cloudDiskFile1;
        String string;
        this.f48243b.getRightAction().setEnabled(false);
        ArrayList<CloudDiskFile1> arrayList = this.f48260k;
        if (arrayList == null || arrayList.size() <= 0) {
            ArrayList<CloudDiskFile1> arrayList2 = this.f48221N;
            cloudDiskFile1 = (arrayList2 == null || arrayList2.size() <= 0) ? null : this.f48221N.get(0);
        } else {
            cloudDiskFile1 = this.f48260k.get(0);
        }
        String strTrim = this.f48263n.getText().toString().trim();
        String strTrim2 = this.f48264o.getText().toString().trim();
        if (cloudDiskFile1 != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String objectId = cloudDiskFile1.getObjectId();
            String resid = cloudDiskFile1.getResid();
            cloudDiskFile1.getPuid();
            String thumbnail = cloudDiskFile1.getThumbnail();
            AttVideo attVideo = new AttVideo();
            attVideo.setResid(resid);
            attVideo.setCreateTime(jCurrentTimeMillis);
            attVideo.setFileLength(Long.parseLong(cloudDiskFile1.getSize()));
            attVideo.setVideoLength(this.f48225Q);
            attVideo.setUrl(null);
            attVideo.setObjectId(null);
            attVideo.setObjectId2(objectId);
            attVideo.setFileTitle(strTrim);
            attVideo.setType(cloudDiskFile1.getSuffix());
            attVideo.setCoverUrl(cloudDiskFile1.getThumbnail());
            try {
                string = new JSONObject(C41243d.m166798a().m107913D(attVideo)).toString();
            } catch (JSONException e11) {
                e11.printStackTrace();
                string = "";
            }
            m54089J7(string, strTrim, strTrim2, thumbnail, draft);
        }
    }

    /* renamed from: J7 */
    public final void m54089J7(String content, String title, String introduce, String coverUrl, String draft) {
        this.f48212E.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f48219L);
        map.put("content", content);
        map.put("title", title);
        map.put("introduce", introduce);
        if (TextUtils.isEmpty(this.f48256g1)) {
            map.put(C41948a.c.f152356j, coverUrl);
        } else {
            map.put(C41948a.c.f152356j, this.f48256g1);
        }
        if (!TextUtils.isEmpty(this.f48236Y)) {
            map.put(C2967t.f3099j, this.f48236Y);
        }
        String strM54108Y6 = m54108Y6();
        if (!TextUtils.isEmpty(strM54108Y6)) {
            map.put("labelUuids", strM54108Y6);
        }
        if (!TextUtils.isEmpty(draft)) {
            map.put("draft", "" + draft);
        }
        if (!TextUtils.isEmpty(this.f48224P0)) {
            map.put("pUuid", this.f48224P0);
        }
        if (this.f48227S != 1) {
            map.put("type", "27");
            map.put("uuid", "");
            LiveData<TData<String>> liveDataM61662h = this.f48222O.m61662h(map);
            this.f48223P = liveDataM61662h;
            liveDataM61662h.observe(this, this.f48250d1);
            return;
        }
        map.put("uuid", "" + this.f48228T);
        LiveData<TData<String>> liveDataM61654Y = this.f48222O.m61654Y(map);
        this.f48223P = liveDataM61654Y;
        liveDataM61654Y.observe(this, this.f48250d1);
    }

    /* renamed from: K7 */
    public final void m54090K7() {
        this.f48212E.setVisibility(0);
        this.f48222O.m61631B(this.f48219L).observe(this, this.f48252e1);
        this.f48275z.setOnSelectListener(new C14064k());
        this.f48275z.setOnTagClickListener(new C14066l());
    }

    /* renamed from: L6 */
    public final void m54091L6(Uri videoUri) {
        if (videoUri == null) {
            return;
        }
        EditorData editorData = new EditorData();
        this.f48254f1 = editorData;
        editorData.setId(UUID.randomUUID().toString());
        f48202o1.execute(new RunnableC14055f0(videoUri));
    }

    /* renamed from: M6 */
    public final void m54092M6(int type) {
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        if (type == 1) {
            arrayList.add(getResources().getString(C8207R.string.attach_take_pic));
            arrayList.add(getResources().getString(C8207R.string.choose_pick));
            arrayList.add(getResources().getString(C8207R.string.choose_from_cloud));
        } else {
            arrayList.add(getResources().getString(C8207R.string.create_course_picture));
            arrayList.add("从视频选择封面");
        }
        c40279a.m163559i(this, arrayList);
        c40279a.m163576z(this.f48243b);
        c40279a.m163574x(new C14045a0());
    }

    /* renamed from: M7 */
    public final void m54093M7(String message) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(message);
        customerDialog.setCancelable(false);
        customerDialog.m24869N(getString(C8207R.string.grouplist_Delete), new DialogInterfaceOnClickListenerC14062j()).m24864I(getString(C8207R.string.comment_cancle), null).show();
    }

    /* renamed from: N7 */
    public final void m54095N7() {
        String string = this.f48227S == 1 ? getResources().getString(C8207R.string.topic_learning_video_edit) : getResources().getString(C8207R.string.topic_learning_video_destroy);
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(string);
        customerDialog.setCancelable(false);
        customerDialog.m24869N(getResources().getString(C8207R.string.topiclist_nothing_hint_giveUp), new DialogInterfaceOnClickListenerC14087x()).m24864I(getResources().getString(C8207R.string.cancel), null).show();
    }

    /* renamed from: P7 */
    public final void m54096P7(List<TopicVideoTagInfo> pTagInfoList) {
        if (pTagInfoList == null || pTagInfoList.size() <= 0) {
            return;
        }
        Collections.sort(pTagInfoList, new C14049c0());
    }

    /* renamed from: S6 */
    public void m54099S6(int type) {
        Bundle bundle = new Bundle();
        bundle.putInt("canChooseOriginalImg", 1);
        bundle.putSerializable(C41240a.f149751n, new ArrayList());
        bundle.putInt("imgMaxSize", 1);
        bundle.putInt(C41240a.f149752o, type);
        C40307a.m163709c().mo63222i(this, null, bundle, 62242);
    }

    /* renamed from: S7 */
    public final void m54100S7(Uri uri) {
        if (uri == null) {
            return;
        }
        C10808c.m41099q().m41102C(this, uri, new Observer() { // from class: com.chaoxing.mobile.group.branch.e0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TopicUploadActivity.m54024T4(this.f48412a, obj);
            }
        });
    }

    /* renamed from: T7 */
    public final void m54102T7(ImportFileInfo file) {
        for (ImportFileInfo importFileInfo : this.f48251e) {
            if (C26117w.m106852d(file.getAbsolutePath(), importFileInfo.getAbsolutePath())) {
                importFileInfo.setUpload(file.getUpload());
            }
        }
        this.f48235X0.removeCallbacks(this.f48259j);
        if (m54030V7()) {
            return;
        }
        m54020P6();
    }

    /* renamed from: U4 */
    public final void m54103U4() {
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(C23470c.f86893b);
        rotateAnimation.setRepeatCount(-1);
        this.f48244b0.startAnimation(rotateAnimation);
    }

    /* renamed from: U6 */
    public final int m54104U6(TopicVideoTagInfo videoTagInfo) {
        Iterator<TopicVideoTagInfo> it = this.f48242a1.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            if (C26117w.m106852d(it.next().getRootUuid(), videoTagInfo.getRootUuid())) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: W6 */
    public final void m54105W6(TopicVideoTagInfo videoTagInfo, boolean isOneClick) {
        List<TopicVideoTagInfo> childList;
        if (videoTagInfo == null || (childList = videoTagInfo.getChildList()) == null || childList.isEmpty()) {
            return;
        }
        View viewInflate = LayoutInflater.from(this).inflate(C8207R.layout.item_child_label_layout, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(C8207R.id.tv_child_name)).setText(videoTagInfo.getTitle());
        this.f48237Y0 = (TagFlowLayout) viewInflate.findViewById(C8207R.id.id_flowlayout_second_c);
        this.f48208B = new C14068m(childList);
        this.f48237Y0.setMaxSelectCount(this.f48234X);
        this.f48237Y0.setAdapter(this.f48208B);
        if (this.f48227S == 1 && !isOneClick) {
            HashSet hashSet = new HashSet();
            if (!TextUtils.isEmpty(this.f48229U)) {
                String[] strArrSplit = this.f48229U.split(",");
                for (int i11 = 0; i11 < childList.size(); i11++) {
                    for (String str : strArrSplit) {
                        if (str.equals(childList.get(i11).getUuid())) {
                            hashSet.add(Integer.valueOf(i11));
                        }
                    }
                }
            }
            if (!hashSet.isEmpty()) {
                this.f48208B.m131608i(hashSet);
            }
        }
        this.f48209C.addView(viewInflate);
        this.f48237Y0.setOnSelectListener(new C14070n());
        this.f48237Y0.setOnTagClickListener(new C14072o(childList));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: X6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m54106X6(ImportFileInfo file) throws IOException {
        String strM39293b;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            strM39293b = C10295a.m39293b(fileInputStream);
            try {
                fileInputStream.close();
            } catch (Exception e11) {
                e = e11;
                e.printStackTrace();
                if (!C26117w.m106865q(strM39293b)) {
                }
            }
        } catch (Exception e12) {
            e = e12;
            strM39293b = "";
        }
        return !C26117w.m106865q(strM39293b) ? "" : strM39293b;
    }

    /* renamed from: Y6 */
    public final String m54108Y6() {
        StringBuilder sb2 = new StringBuilder();
        Set<Integer> set = this.f48230V;
        if (set != null && !set.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = this.f48230V.iterator();
            while (it.hasNext()) {
                arrayList.add(this.f48211D.get(it.next().intValue()));
            }
            if (!arrayList.isEmpty()) {
                m54096P7(arrayList);
                for (TopicVideoTagInfo topicVideoTagInfo : arrayList) {
                    sb2.append(topicVideoTagInfo.getUuid());
                    List<TopicVideoTagInfo> list = this.f48242a1;
                    if (list == null || list.isEmpty()) {
                        sb2.append(",");
                    } else {
                        HashSet hashSet = new HashSet(this.f48242a1);
                        this.f48242a1.clear();
                        this.f48242a1.addAll(hashSet);
                        sb2.append(";");
                        for (int i11 = 0; i11 < this.f48242a1.size(); i11++) {
                            TopicVideoTagInfo topicVideoTagInfo2 = this.f48242a1.get(i11);
                            if (topicVideoTagInfo2 != null && TextUtils.equals(topicVideoTagInfo.getUuid(), topicVideoTagInfo2.getRootUuid())) {
                                sb2.append(topicVideoTagInfo2.getUuid() + ";");
                            }
                        }
                        if (!TextUtils.isEmpty(sb2.toString()) && sb2.substring(sb2.length() - 1, sb2.length()).equals(";")) {
                            sb2.deleteCharAt(sb2.length() - 1);
                            sb2.append(",");
                        }
                    }
                }
                if (!TextUtils.isEmpty(sb2.toString())) {
                    String strSubstring = sb2.substring(sb2.length() - 1, sb2.length());
                    if (strSubstring.equals(",") || strSubstring.equals(";")) {
                        sb2.deleteCharAt(sb2.length() - 1);
                    }
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: Z6 */
    public final int m54109Z6(String path) throws IllegalArgumentException {
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(path);
        return Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
    }

    /* renamed from: Z7 */
    public final void m54110Z7(ImportFileInfo file, boolean exist, String crc) {
        this.f48248c1++;
        if (exist) {
            m54111f7(crc, file);
            return;
        }
        C10811f.m41167b(new HashMap(), "puid", AccountManager.m97946E().m97969F().getPuid());
        InterfaceC39530d<String> interfaceC39530dM140523O = ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135177l(2147483647L).m135180o(2147483647L).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140523O(new MultipartBody.Builder().setType(MultipartBody.FORM).addFormDataPart("file", file.getName(), new C10816k(file, new C14082t())).addFormDataPart("puid", AccountManager.m97946E().m97969F().getPuid()).build(), new HashMap());
        this.f48261l = interfaceC39530dM140523O;
        interfaceC39530dM140523O.mo160392i(new C14084u(file));
    }

    /* renamed from: f7 */
    public final void m54111f7(String crc, ImportFileInfo file) {
        try {
            InterfaceC39530d<String> interfaceC39530d = this.f48261l;
            if (interfaceC39530d == null || !interfaceC39530d.isCanceled()) {
                ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140545Z(AccountManager.m97946E().m97969F().getPuid(), file.length(), file.getName(), System.currentTimeMillis(), crc).observe(this, new C14086w(file));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: k7 */
    public final void m54115k7() {
        if (this.f48227S != 1) {
            this.f48247c0.setVisibility(0);
            this.f48210C0.setVisibility(8);
            return;
        }
        this.f48247c0.setVisibility(8);
        if (C26117w.m106867s(this.f48231V0)) {
            return;
        }
        this.f48210C0.setVisibility(0);
        this.f48233W0.setText(this.f48231V0);
    }

    /* renamed from: r7 */
    public final void m54119r7() {
        if (this.f48238Z == null) {
            this.f48238Z = new ViewOnClickListenerC18493b0(this);
        }
        this.f48238Z.m72532h(getString(C8207R.string.write_note_abadon));
        this.f48238Z.m72531g(-50384);
        this.f48238Z.m72525a(getString(C8207R.string.write_note_draft));
        this.f48238Z.m72528d("");
        this.f48238Z.m72527c(new C14061i0());
        this.f48238Z.showAtLocation(this.f48243b, 80, 0, 0);
        C6778g.m24682d().m24684b(this.f48238Z);
    }

    /* renamed from: v7 */
    public final void m54121v7() {
        ArrayList<CloudDiskFile1> arrayList = this.f48260k;
        if (arrayList != null && arrayList.size() > 0) {
            this.f48260k.clear();
        }
        this.f48251e.remove(this.f48246c);
        List<ImportFileInfo> list = this.f48251e;
        if (list != null && list.size() > 0) {
            this.f48251e.clear();
        }
        m54023R6();
        m54094N6(true);
    }

    /* renamed from: x7 */
    public final void m54122x7(boolean isUpload) {
        this.f48243b.getRightAction().setVisibility(0);
        this.f48243b.setOnActionClickListener(this.f48245b1);
        this.f48243b.getRightAction().setText(getResources().getString(C8207R.string.topiccheck_list_release));
        if (isUpload) {
            this.f48243b.getRightAction().setEnabled(true);
            this.f48243b.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            this.f48243b.getRightAction().setEnabled(false);
            this.f48243b.getRightAction().setTextColor(getResources().getColor(C25727R.color.color_999999));
        }
    }

    /* renamed from: y7 */
    public final void m54123y7(TopicVideoTagInfo videoTagInfo) {
        if (videoTagInfo != null) {
            if (!C26117w.m106867s(videoTagInfo.getRootUuid())) {
                List<TopicVideoTagInfo> list = this.f48242a1;
                if (list == null || list.isEmpty() || !this.f48242a1.contains(videoTagInfo)) {
                    return;
                }
                this.f48242a1.remove(videoTagInfo);
                return;
            }
            int i11 = 0;
            while (i11 < this.f48242a1.size()) {
                TopicVideoTagInfo topicVideoTagInfo = this.f48242a1.get(i11);
                if (topicVideoTagInfo != null && C26117w.m106852d(topicVideoTagInfo.getRootUuid(), videoTagInfo.getUuid())) {
                    this.f48242a1.remove(topicVideoTagInfo);
                    i11--;
                }
                i11++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O7 */
    public void m54018O7() {
        if (!C33960f.m137142r(this) && C33960f.m137136l(this)) {
            if (m54029V6() > C28841g.f108548g) {
                new CustomerDialog(this).m24858C(String.format(getString(C8207R.string.cloud_upload_consumption_flow), C10849w.m41364a(m54029V6()))).m24867L(C8207R.string.continuation, new DialogInterfaceOnClickListenerC14057g0()).m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC14085v()).show();
                return;
            } else {
                m54020P6();
                return;
            }
        }
        m54020P6();
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m54024T4(TopicUploadActivity topicUploadActivity, Object obj) {
        CloudDiskFile1 cloudDiskFile1;
        topicUploadActivity.getClass();
        if (obj instanceof Result) {
            Result result = (Result) obj;
            if (result.getStatus() == 1 && (cloudDiskFile1 = (CloudDiskFile1) result.getData()) != null) {
                topicUploadActivity.f48256g1 = cloudDiskFile1.getPreviewUrl();
                topicUploadActivity.f48235X0.post(topicUploadActivity.new RunnableC14059h0());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c8 */
    public void m54044c8() {
        C8162a.m31301a(getCurrentFocus());
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(1);
        c13697b.m52642q(true);
        if (C40307a.m163710d().mo63242c()) {
            c13697b.m52641p(258);
            c13697b.m52640o(getResources().getString(C8207R.string.on_voice_call));
        } else {
            c13697b.m52641p(258);
        }
        c13697b.m52635j(1);
        C40307a.m163709c().mo63233t(this, null, c13697b.m52626a(), 62241);
    }

    /* renamed from: i7 */
    private void m54055i7() {
        C8162a.m31301a(getCurrentFocus());
    }

    /* renamed from: F7 */
    public final void m54086F7() {
        AlbumSelector.m27593c().m27601d(0).m27604g(1).m27598a(CropConfig.create(true).setSupportSettingSize(false).setAspectRatioX(CreateSubjectActivity.f78513L).setAspectRatioY(CreateSubjectActivity.f78514M)).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, 35201);
        C41939h.m169691c().m169698j();
    }

    /* renamed from: R7 */
    public final void m54098R7(ImportFileInfo file, boolean exist, String crc, CloudDiskFile1 cloudDiskFile1) {
        m54110Z7(file, exist, crc);
    }

    /* renamed from: T6 */
    public final void m54101T6(ImportFileInfo file) {
        Uri uriFromFile = Uri.fromFile(file);
        C6431e.m23384c(this).m23370d(uriFromFile).m23407f(new File(((C14197o) C32512d.m132358b(C14197o.class)).m132348b().m132352b("video_transcoding"), C39261d.m159734k("mp4"))).m23402a(540).m23405d(new C14076q(file)).m23410i();
    }

    /* renamed from: X7 */
    public final void m54107X7(final ImportFileInfo file) throws IOException {
        if (file.length() > 2097152000) {
            file.setUpload(3);
            m54102T7(file);
        } else {
            m54117o7(file);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g7 */
    public final void m54112g7(C39533e0<String> response, ImportFileInfo file) {
        try {
            if (C26117w.m106865q(response.m160413a())) {
                return;
            }
            if (new JSONObject(response.m160413a()).optBoolean("result")) {
                file.setUpload(1);
                this.f48260k.add(C10355f0.m39496o(file, response.m160413a(), AccountManager.m97946E().m97969F()));
            } else {
                file.setUpload(2);
            }
            m54102T7(file);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: h7 */
    public final void m54113h7(ImportFileInfo file, CloudUploadResponse data) {
        try {
            if (data.getResult()) {
                file.setUpload(1);
                this.f48260k.add(data.getData());
            } else {
                file.setUpload(2);
            }
            m54102T7(file);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: j7 */
    public final void m54114j7(String name, String duration) {
        if (!TextUtils.isEmpty(name) && name.contains(C3734b.f7400h)) {
            name = name.substring(0, name.lastIndexOf(C3734b.f7400h));
        }
        if (this.f48227S == 1) {
            this.f48263n.setText(name);
        }
        if (!TextUtils.isEmpty(this.f48263n.getText().toString().trim())) {
            this.f48272w.setVisibility(0);
        } else {
            this.f48272w.setVisibility(8);
        }
        EditText editText = this.f48263n;
        editText.setSelection(editText.getText().length());
        this.f48216I.setText(getString(C8207R.string.topicupload_time_long) + duration);
    }

    /* renamed from: m7 */
    public void m54116m7(String pObjctId) {
        if (TextUtils.isEmpty(pObjctId)) {
            return;
        }
        this.f48212E.setVisibility(0);
        C40496a.m164886b().mo31222a(new C14065k0(pObjctId)).mo31205b(new C14063j0());
    }

    /* renamed from: o7 */
    public final void m54117o7(ImportFileInfo file) throws IOException {
        String strM54106X6 = m54106X6(file);
        ((InterfaceC35306b) C32535s.m132429a().m135166a(new C35308d()).m135176k(new C14080s()).m135168c(C2986a.f3175a).m160426g(InterfaceC35306b.class)).m140546Z0(AccountManager.m97946E().m97969F().getPuid(), strM54106X6).observe(this, new C14078r(file, strM54106X6));
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        List list;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 62242) {
            if (resultCode == -1 && (list = (List) data.getSerializableExtra(C41240a.f149751n)) != null && list.size() > 0) {
                String mediaPath = ((AlbumItem) list.get(0)).getMediaPath();
                ArrayList arrayList = new ArrayList();
                arrayList.add(new ImportFileInfo(mediaPath));
                this.f48249d = arrayList;
                m54094N6(false);
                initData();
                m54018O7();
                return;
            }
            return;
        }
        if (requestCode == 62241) {
            if (resultCode == -1) {
                JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
                if (jCameraResult.getOptMode() == 2) {
                    m54091L6(jCameraResult.getVideoUri());
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 35201) {
            if (resultCode == -1 && data != null) {
                AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
                if (!albumResultM27595e.getSelectedList().isEmpty()) {
                    m54100S7(albumResultM27595e.getSelectedList().get(0));
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 35202) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("cutImagePath");
                if (!TextUtils.isEmpty(stringExtra)) {
                    if (!stringExtra.startsWith("http") && !stringExtra.startsWith("https")) {
                        if (stringExtra.startsWith("file://")) {
                            stringExtra = stringExtra.substring(7);
                        }
                        m54100S7(Uri.fromFile(new File(stringExtra)));
                        return;
                    } else {
                        this.f48256g1 = stringExtra;
                        ComponentCallbacks2C5403c.m17357H(this).mo17592t().load(stringExtra).m17547m1(this.f48265p);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (requestCode == 35203 && resultCode == -1 && data != null) {
            String stringExtra2 = data.getStringExtra("title");
            this.f48224P0 = data.getStringExtra("pUuid");
            this.f48247c0.setVisibility(8);
            this.f48210C0.setVisibility(0);
            this.f48233W0.setText(stringExtra2);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m54055i7();
        if (!m54021Q6()) {
            m54016L7();
            return;
        }
        this.f48244b0.clearAnimation();
        if (this.f48226R) {
            m54119r7();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_topic_cloud_file_upload);
        EventBus.getDefault().register(this);
        this.f48222O = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        this.f48269t = (InputMethodManager) getApplicationContext().getSystemService("input_method");
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f48249d = (ArrayList) extras.getSerializable("selectFile");
            this.f48221N = (ArrayList) extras.getSerializable("selectCloudDiskFile1");
            this.f48219L = extras.getString("bbsid", "");
            this.f48220M = extras.getString("introduce", "");
            this.f48227S = extras.getInt("videoEdit", 0);
            this.f48228T = extras.getString("uuid", "");
            this.f48229U = extras.getString("tagUuid", "");
            this.f48236Y = extras.getString(C2967t.f3099j, "");
            this.f48224P0 = extras.getString("packUid", "");
            this.f48231V0 = extras.getString("packTitle", "");
        }
        initView();
        if (!TextUtils.isEmpty(this.f48236Y) && TextUtils.equals(this.f48236Y, LessonOnlineManager.f37117C2)) {
            m54121v7();
        } else {
            ArrayList<CloudDiskFile1> arrayList = this.f48221N;
            if (arrayList != null && arrayList.size() > 0) {
                m54094N6(false);
                CloudDiskFile1 cloudDiskFile1 = this.f48221N.get(0);
                if (!TextUtils.isEmpty(cloudDiskFile1.getThumbnail())) {
                    ComponentCallbacks2C5403c.m17357H(this).mo17592t().load(cloudDiskFile1.getThumbnail()).m17547m1(this.f48265p);
                }
                String str = cloudDiskFile1.getName() + "";
                String strM31327f = TimeFormatter.m31327f(cloudDiskFile1.getDuration() * 1000, TimeFormatter.Format.TT, 2);
                this.f48225Q = cloudDiskFile1.getDuration();
                m54114j7(str, strM31327f);
                this.f48235X0.removeCallbacks(this.f48259j);
                this.f48235X0.sendEmptyMessage(2);
            } else {
                m54018O7();
            }
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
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

    /* renamed from: p7 */
    public void m54118p7(String url) {
        if (TextUtils.isEmpty(url)) {
            return;
        }
        C40496a.m164886b().mo31222a(new C14069m0(url)).mo31205b(new C14067l0(url));
    }

    public void showSoftInput(View view) {
        if (isFinishing()) {
            return;
        }
        C37443h.m153811b(view);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void updateCallingStatus(C40739b event) {
    }
}
