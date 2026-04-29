package com.chaoxing.mobile.feedback;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import bw.C3029b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8510b0;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.feedback.C13288a;
import com.chaoxing.mobile.group.p230ui.C15916q;
import com.chaoxing.mobile.settings.ImagePreviewActivity;
import com.chaoxing.mobile.widget.ExtListView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26108n;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.FailReason;
import com.nostra13.universalimageloader.core.listener.ImageLoadingListener;
import com.nostra13.universalimageloader.core.listener.PauseOnScrollListener;
import io.agora.rtc2.internal.CommonUtility;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import okhttp3.MultipartBody;
import org.json.JSONException;
import org.json.JSONObject;
import p010a9.C0112b;
import p678j9.C35095f;
import p678j9.C35096g;
import p878q9.C39262e;
import p921rh.C39569b;
import p921rh.C39570c;
import p921rh.C39571d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class FeedbackActivity extends DefaultActivity implements View.OnClickListener {

    /* renamed from: A */
    public static final String f45594A = "feedback_ssid";

    /* renamed from: B */
    public static final int f45595B = 1280;

    /* renamed from: C */
    public static final int f45596C = 720;

    /* renamed from: D */
    public static final int f45597D = 65281;

    /* renamed from: E */
    public static final int f45598E = 65282;

    /* renamed from: F */
    public static final int f45599F = 65283;

    /* renamed from: G */
    public static final int f45600G = 0;

    /* renamed from: H */
    public static final int f45601H = 1;

    /* renamed from: I */
    public static final int f45602I = 2;

    /* renamed from: z */
    public static final String f45603z = "FeedbackActivity";

    /* renamed from: a */
    public InputMethodManager f45604a;

    /* renamed from: b */
    public ImageButton f45605b;

    /* renamed from: c */
    public TextView f45606c;

    /* renamed from: d */
    public ProgressBar f45607d;

    /* renamed from: e */
    public ExtListView f45608e;

    /* renamed from: f */
    public List<FeedbackMessage> f45609f;

    /* renamed from: g */
    public ImageButton f45610g;

    /* renamed from: h */
    public EditText f45611h;

    /* renamed from: i */
    public Button f45612i;

    /* renamed from: j */
    public RelativeLayout f45613j;

    /* renamed from: k */
    public ImageView f45614k;

    /* renamed from: l */
    public ImageView f45615l;

    /* renamed from: m */
    public C13288a f45616m;

    /* renamed from: n */
    public ImageLoader f45617n;

    /* renamed from: o */
    public Handler f45618o;

    /* renamed from: p */
    public String f45619p;

    /* renamed from: q */
    public String f45620q;

    /* renamed from: r */
    public SharedPreferences f45621r;

    /* renamed from: s */
    public String f45622s;

    /* renamed from: t */
    public C39571d f45623t;

    /* renamed from: u */
    public View f45624u;

    /* renamed from: v */
    public int f45625v = 0;

    /* renamed from: w */
    public int f45626w;

    /* renamed from: x */
    public FeedbackMessage f45627x;

    /* renamed from: y */
    public boolean f45628y;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$a */
    public class C13278a implements C13288a.i {
        public C13278a() {
        }

        @Override // com.chaoxing.mobile.feedback.C13288a.i
        /* renamed from: a */
        public void mo51166a(FeedbackMessage msg) {
            FeedbackActivity.this.m51161T5(msg);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$b */
    public class ViewOnClickListenerC13279b implements View.OnClickListener {
        public ViewOnClickListenerC13279b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FeedbackActivity.this.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$c */
    public class ViewOnTouchListenerC13280c implements View.OnTouchListener {
        public ViewOnTouchListenerC13280c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (!FeedbackActivity.this.f45611h.hasFocus()) {
                return false;
            }
            FeedbackActivity.this.f45611h.clearFocus();
            FeedbackActivity.this.f45604a.hideSoftInputFromWindow(FeedbackActivity.this.getCurrentFocus().getWindowToken(), 2);
            FeedbackActivity.this.f45613j.setVisibility(8);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$d */
    public class ViewOnFocusChangeListenerC13281d implements View.OnFocusChangeListener {
        public ViewOnFocusChangeListenerC13281d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v11, boolean hasFocus) {
            if (hasFocus) {
                FeedbackActivity.this.f45613j.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$e */
    public class RunnableC13282e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13282e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String str2 = C8510b0.f27945s0;
                boolean zM98012c0 = AccountManager.m97946E().m98012c0();
                boolean z11 = !zM98012c0;
                int i11 = 0;
                if (!zM98012c0) {
                    str = String.format(str2, AccountManager.m97946E().m97969F().getUid(), "", FeedbackActivity.this.f45620q, Integer.valueOf(C26108n.f100227a));
                } else {
                    str = String.format(str2, "", FeedbackActivity.this.f45619p, FeedbackActivity.this.f45620q, Integer.valueOf(C26108n.f100227a));
                }
                List<FeedbackMessage> listM51187a = C13289b.m51187a(str, z11);
                if (listM51187a != null && !listM51187a.isEmpty()) {
                    for (FeedbackMessage feedbackMessage : listM51187a) {
                        feedbackMessage.setOwner(AccountManager.m97946E().m97969F().getName());
                        feedbackMessage.setSchoolId(AccountManager.m97946E().m97969F().getFid());
                        FeedbackActivity.this.m51165z5(feedbackMessage);
                    }
                    int id2 = listM51187a.get(listM51187a.size() - 1).getId();
                    if (id2 > 0) {
                        FeedbackActivity.this.f45620q = id2 + "";
                        C6335d.m22919d().mo22905d(FeedbackActivity.f45603z, "mLastLoadId : " + FeedbackActivity.this.f45620q);
                        FeedbackActivity feedbackActivity = FeedbackActivity.this;
                        C39570c.m160535m(feedbackActivity, feedbackActivity.f45620q);
                        C39570c.m160537o(FeedbackActivity.this, 0);
                    }
                    FeedbackActivity.this.m51155J5();
                    i11 = id2;
                } else {
                    FeedbackActivity.this.f45618o.obtainMessage(1).sendToTarget();
                }
                int iM51153H5 = FeedbackActivity.this.m51153H5();
                if (i11 > 0) {
                    FeedbackActivity.this.m51162U5(i11);
                } else if (iM51153H5 > 0) {
                    FeedbackActivity.this.m51162U5(iM51153H5);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                FeedbackActivity.this.f45618o.obtainMessage(2).sendToTarget();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$f */
    public class C13283f implements ImageLoadingListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$bitmap;
            final /* synthetic */ String val$bitmapUri;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$f$a$a, reason: collision with other inner class name */
            public class RunnableC42095a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
                final /* synthetic */ FeedbackMessage val$imageMessage;

                public RunnableC42095a(final FeedbackMessage val$imageMessage) {
                    this.val$imageMessage = val$imageMessage;
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    FeedbackActivity.this.f45616m.notifyDataSetChanged();
                    FeedbackActivity feedbackActivity = FeedbackActivity.this;
                    feedbackActivity.f45626w = feedbackActivity.f45609f.size();
                    FeedbackActivity.this.f45618o.sendEmptyMessageDelayed(5, 200L);
                    FeedbackActivity.this.m51161T5(this.val$imageMessage);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(final String val$bitmapUri, final Bitmap val$bitmap) {
                this.val$bitmapUri = val$bitmapUri;
                this.val$bitmap = val$bitmap;
            }

            @Override // java.lang.Runnable
            public void run() throws IllegalArgumentException {
                NBSRunnableInstrumentation.preRunMethod(this);
                String strM51157L5 = FeedbackActivity.this.m51157L5(this.val$bitmapUri, this.val$bitmap);
                if (strM51157L5.startsWith(CommonUtility.PREFIX_URI)) {
                    String[] strArr = {"_data"};
                    Cursor cursorQuery = FeedbackActivity.this.getContentResolver().query(Uri.parse(strM51157L5), strArr, null, null, null);
                    if (cursorQuery != null) {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                            cursorQuery.moveToFirst();
                            strM51157L5 = cursorQuery.getString(columnIndexOrThrow);
                        }
                        cursorQuery.close();
                    }
                } else if (strM51157L5.startsWith("file://")) {
                    strM51157L5 = strM51157L5.substring(7);
                }
                FeedbackMessage feedbackMessageM51151F5 = FeedbackActivity.this.m51151F5(0, null, strM51157L5, strM51157L5.substring(strM51157L5.lastIndexOf("/") + 1));
                FeedbackActivity.this.f45609f.add(feedbackMessageM51151F5);
                FeedbackActivity.this.f45618o.post(new RunnableC42095a(feedbackMessageM51151F5));
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C13283f() {
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingComplete(final String bitmapUri, final View iv2, final Bitmap bitmap) {
            if (bitmap == null) {
                return;
            }
            new Thread(new a(bitmapUri, bitmap)).start();
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingCancelled(String arg0, View arg1) {
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingStarted(String arg0, View arg1) {
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingFailed(String arg0, View arg1, FailReason arg2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$g */
    public class RunnableC13284g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ FeedbackMessage val$msg;

        public RunnableC13284g(final FeedbackMessage val$msg) {
            this.val$msg = val$msg;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM51164X5 = FeedbackActivity.this.m51164X5(C8510b0.f27947t0, this.val$msg);
                if (strM51164X5 != null) {
                    FeedbackActivity.this.m51156K5(this.val$msg, strM51164X5);
                    FeedbackActivity.this.f45618o.obtainMessage(3).sendToTarget();
                    if (this.val$msg.getState() == 0) {
                        FeedbackActivity.this.m51163W5(this.val$msg);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                this.val$msg.setState(2);
                FeedbackActivity.this.f45618o.obtainMessage(4, this.val$msg).sendToTarget();
                FeedbackActivity.this.m51163W5(this.val$msg);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Exception e11) {
                this.val$msg.setState(2);
                FeedbackActivity.this.f45618o.obtainMessage(4, this.val$msg).sendToTarget();
                FeedbackActivity.this.m51163W5(this.val$msg);
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$h */
    public class C13285h implements ImageLoadingListener {

        /* renamed from: a */
        public final /* synthetic */ File f45634a;

        public C13285h(final File val$toImage) {
            this.f45634a = val$toImage;
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingComplete(String arg0, View arg1, Bitmap bitmap) throws IOException {
            if (bitmap == null) {
                return;
            }
            FeedbackActivity.this.m51159P5(bitmap, this.f45634a);
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingCancelled(String arg0, View arg1) {
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingStarted(String arg0, View arg1) {
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingFailed(String arg0, View arg1, FailReason arg2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$i */
    public static class HandlerC13286i extends Handler {
        public static final int LOAD_FEEDBACK_FAILED = 2;
        public static final int LOAD_FEEDBACK_SUCCESS = 1;
        public static final int SEND_FEEDBACK_FAILED = 4;
        public static final int SEND_FEEDBACK_SUCCESS = 3;
        public static final int SMOOTH_SCROLL_TO_POSITION = 5;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private WeakReference<FeedbackActivity> reference;

        public HandlerC13286i(FeedbackActivity feedbackActivity) {
            this.reference = new WeakReference<>(feedbackActivity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            FeedbackActivity feedbackActivity = this.reference.get();
            if (feedbackActivity == null) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int i11 = msg.what;
            if (i11 != 1) {
                if (i11 == 2) {
                    feedbackActivity.m51125V5(false);
                    C6518a.m23606k(feedbackActivity, "加载失败").m23623s();
                } else if (i11 != 3 && i11 != 4) {
                    if (i11 == 5) {
                        feedbackActivity.m51160R5();
                    }
                } else {
                    feedbackActivity.f45616m.notifyDataSetChanged();
                }
            } else {
                synchronized (this) {
                    try {
                        FeedbackActivity.m51138l5(feedbackActivity);
                        if (feedbackActivity.f45625v > 1) {
                            feedbackActivity.m51125V5(false);
                        }
                        List list = (List) msg.obj;
                        if (list != null && !list.isEmpty()) {
                            feedbackActivity.f45609f.clear();
                            feedbackActivity.f45609f.addAll(list);
                            feedbackActivity.f45616m.notifyDataSetInvalidated();
                            if (feedbackActivity.f45625v == 1) {
                                feedbackActivity.f45626w = feedbackActivity.f45616m.getCount();
                                feedbackActivity.f45618o.sendEmptyMessageDelayed(5, 200L);
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.feedback.FeedbackActivity$j */
    public class ViewOnClickListenerC13287j implements View.OnClickListener {
        public ViewOnClickListenerC13287j() {
        }

        public /* synthetic */ ViewOnClickListenerC13287j(FeedbackActivity feedbackActivity, C13278a c13278a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.ibtnAddImage) {
                FeedbackActivity.this.f45613j.setVisibility(8);
                FeedbackActivity.this.startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 65281);
            } else if (v11.getId() == C8207R.id.ivFromCamera) {
                FeedbackActivity.this.f45613j.setVisibility(8);
                if (ContextCompat.checkSelfPermission(FeedbackActivity.this, "android.permission.READ_EXTERNAL_STORAGE") == 0 && ContextCompat.checkSelfPermission(FeedbackActivity.this, "android.permission.CAMERA") == 0) {
                    File file = new File(C15916q.m61442h(), System.currentTimeMillis() + C19747o.f72588d);
                    if (!file.getParentFile().exists()) {
                        file.getParentFile().mkdirs();
                    }
                    Uri uriForFile = FileProvider.getUriForFile(FeedbackActivity.this, C0112b.m560a() + ".appFileProvider", file);
                    Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                    intent.putExtra("orientation", 0);
                    intent.putExtra("output", uriForFile);
                    FeedbackActivity.this.startActivityForResult(intent, 65282);
                } else {
                    ActivityCompat.requestPermissions(FeedbackActivity.this, new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"}, 0);
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            } else if (v11.getId() != C8207R.id.ivFromGallery && v11.getId() == C8207R.id.btnSendMsg) {
                String strTrim = FeedbackActivity.this.f45611h.getText().toString().trim();
                if (strTrim.equals("")) {
                    FeedbackActivity feedbackActivity = FeedbackActivity.this;
                    C6518a.m23606k(feedbackActivity, feedbackActivity.getString(C8207R.string.no_feedback_msg)).m23623s();
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                FeedbackActivity.this.f45611h.clearFocus();
                FeedbackActivity.this.f45604a.hideSoftInputFromWindow(FeedbackActivity.this.getCurrentFocus().getWindowToken(), 2);
                FeedbackMessage feedbackMessageM51151F5 = FeedbackActivity.this.m51151F5(1, strTrim, null, null);
                FeedbackActivity.this.f45609f.add(feedbackMessageM51151F5);
                FeedbackActivity.this.f45611h.setText("");
                FeedbackActivity.this.f45616m.notifyDataSetChanged();
                FeedbackActivity feedbackActivity2 = FeedbackActivity.this;
                feedbackActivity2.f45626w = feedbackActivity2.f45609f.size();
                FeedbackActivity.this.f45618o.sendEmptyMessageDelayed(5, 200L);
                FeedbackActivity.this.m51161T5(feedbackMessageM51151F5);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: C5 */
    public final void m51149C5() {
        m51148A5(0);
    }

    /* renamed from: I5 */
    public final void m51154I5() {
        m51125V5(true);
        new Thread(new RunnableC13282e()).start();
    }

    /* renamed from: P5 */
    public boolean m51159P5(Bitmap bitmap, File saveFile) throws IOException {
        if (bitmap != null && saveFile != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(saveFile);
                bitmap.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                m51158O5(saveFile);
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: X5 */
    public final String m51164X5(String url, FeedbackMessage msg) throws Exception {
        String subtypeName = null;
        if (url == null || msg == null) {
            return null;
        }
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        if (!AccountManager.m97946E().m98012c0()) {
            type.addFormDataPart("uid", AccountManager.m97946E().m97969F().getUid());
        }
        String str = this.f45619p;
        if (str != null && str.trim().length() > 0) {
            type.addFormDataPart("ssid", this.f45619p);
        }
        if (msg.getMediaType() == 1) {
            String content = msg.getContent();
            if (content == null) {
                content = "";
            }
            type.addFormDataPart("content", content);
        } else if (msg.getMediaType() == 0) {
            File file = new File(msg.getImagePath());
            Uri uriFromFile = Uri.fromFile(file);
            type.addFormDataPart("file", file.getName(), new C35096g(getApplicationContext(), uriFromFile, C39262e.m159744f(this, uriFromFile)));
        }
        type.addFormDataPart("mobile_os", Build.VERSION.RELEASE);
        type.addFormDataPart("mobile_product", Build.MODEL);
        type.addFormDataPart("mobile_app", getPackageManager().getPackageInfo(getPackageName(), 0).versionName);
        type.addFormDataPart(C10256w.f34819A, C26108n.f100227a + "");
        FeedbackMessage feedbackMessage = this.f45627x;
        if (feedbackMessage != null && feedbackMessage.getMediaType() == 1 && this.f45627x.getInfo() != null) {
            type.addFormDataPart("sign", "" + this.f45627x.getSign());
            type.addFormDataPart(C39569b.a.f143600m, this.f45627x.getInfo());
            this.f45627x = null;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.getType() == 1) {
                subtypeName = activeNetworkInfo.getTypeName();
            } else if (activeNetworkInfo.getType() == 0) {
                subtypeName = activeNetworkInfo.getSubtypeName();
            }
        }
        if (subtypeName != null) {
            type.addFormDataPart("mobile_access", subtypeName);
        }
        return C35095f.m139230l(url).m139280q(type.build()).m139277n().m139179k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V5 */
    public void m51125V5(boolean tag) {
        if (tag) {
            this.f45606c.setText(getString(C25727R.string.in_loaded));
            this.f45607d.setVisibility(0);
        } else {
            this.f45607d.setVisibility(8);
            this.f45606c.setText(getString(C8207R.string.suggestions));
        }
    }

    private void initView() {
        this.f45604a = (InputMethodManager) getSystemService("input_method");
        ImageButton imageButton = (ImageButton) findViewById(C8207R.id.ibtnGoBack);
        this.f45605b = imageButton;
        imageButton.setVisibility(8);
        Button button = (Button) findViewById(C8207R.id.btnBack);
        button.setVisibility(0);
        button.setOnClickListener(this);
        this.f45605b.setOnClickListener(new ViewOnClickListenerC13279b());
        this.f45606c = (TextView) findViewById(C8207R.id.tvTitle);
        this.f45607d = (ProgressBar) findViewById(C8207R.id.pbLoading);
        ExtListView extListView = (ExtListView) findViewById(C8207R.id.elvFeedbackMsg);
        this.f45608e = extListView;
        extListView.setOnScrollListener(new PauseOnScrollListener(this.f45617n, false, true));
        this.f45608e.setPullRefreshEnable(false);
        this.f45608e.setPullLoadEnable(false);
        this.f45608e.setOnTouchListener(new ViewOnTouchListenerC13280c());
        ImageButton imageButton2 = (ImageButton) findViewById(C8207R.id.ibtnAddImage);
        this.f45610g = imageButton2;
        C13278a c13278a = null;
        imageButton2.setOnClickListener(new ViewOnClickListenerC13287j(this, c13278a));
        EditText editText = (EditText) findViewById(C8207R.id.etFeedbackMsg);
        this.f45611h = editText;
        FeedbackMessage feedbackMessage = this.f45627x;
        if (feedbackMessage != null) {
            editText.setText(feedbackMessage.getContent());
        }
        this.f45611h.setOnFocusChangeListener(new ViewOnFocusChangeListenerC13281d());
        Button button2 = (Button) findViewById(C8207R.id.btnSendMsg);
        this.f45612i = button2;
        button2.setOnClickListener(new ViewOnClickListenerC13287j(this, c13278a));
        this.f45613j = (RelativeLayout) findViewById(C8207R.id.rlBottomPanle);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivFromCamera);
        this.f45614k = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC13287j(this, c13278a));
        ImageView imageView2 = (ImageView) findViewById(C8207R.id.ivFromGallery);
        this.f45615l = imageView2;
        imageView2.setOnClickListener(new ViewOnClickListenerC13287j(this, c13278a));
        this.f45624u = findViewById(C8207R.id.rlParent);
    }

    /* renamed from: l5 */
    public static /* synthetic */ int m51138l5(FeedbackActivity feedbackActivity) {
        int i11 = feedbackActivity.f45625v;
        feedbackActivity.f45625v = i11 + 1;
        return i11;
    }

    /* renamed from: E5 */
    public final void m51150E5(File fromImage, final File toImage) {
        if (fromImage == null || !fromImage.exists() || toImage == null) {
            return;
        }
        File parentFile = toImage.getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        this.f45617n.loadImage(Uri.fromFile(fromImage).toString(), new C13285h(toImage));
    }

    /* renamed from: F5 */
    public final FeedbackMessage m51151F5(int mediaType, String content, String imagePath, String imageName) {
        FeedbackMessage feedbackMessage = new FeedbackMessage();
        feedbackMessage.set_id(-1);
        feedbackMessage.setMessageType(1);
        feedbackMessage.setMediaType(mediaType);
        feedbackMessage.setState(1);
        feedbackMessage.setTime(System.currentTimeMillis());
        feedbackMessage.setContent(content);
        feedbackMessage.setImagePath(imagePath);
        feedbackMessage.setImageName(imageName);
        feedbackMessage.setOwner(AccountManager.m97946E().m97969F().getName());
        feedbackMessage.setSchoolId(AccountManager.m97946E().m97969F().getFid());
        return feedbackMessage;
    }

    /* renamed from: J5 */
    public final void m51155J5() {
        List<FeedbackMessage> listM160538a = this.f45623t.m160538a(AccountManager.m97946E().m97969F().getFid(), AccountManager.m97946E().m97969F().getName());
        if (this.f45628y) {
            for (FeedbackMessage feedbackMessage : listM160538a) {
                if (feedbackMessage.getState() == 1) {
                    feedbackMessage.setState(2);
                }
            }
            this.f45628y = false;
        }
        this.f45618o.obtainMessage(1, listM160538a).sendToTarget();
    }

    /* renamed from: K5 */
    public final void m51156K5(FeedbackMessage msg, String resultStr) {
        JSONObject jSONObjectOptJSONObject;
        String string;
        File file;
        if (msg == null || resultStr == null || resultStr.trim().length() <= 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(resultStr);
            if (jSONObject.has("result")) {
                if (jSONObject.getInt("result") == 0) {
                    msg.setState(2);
                    return;
                }
                msg.setState(0);
                if (jSONObject.has("msg") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("msg")) != null && jSONObjectOptJSONObject.has("id")) {
                    msg.setId(jSONObjectOptJSONObject.getInt("id"));
                    if (jSONObjectOptJSONObject.has("inserttime")) {
                        msg.setTime(jSONObjectOptJSONObject.getLong("inserttime"));
                    }
                    if (jSONObjectOptJSONObject.has("image")) {
                        msg.setImageUrl(jSONObjectOptJSONObject.getString("image"));
                    }
                    if (jSONObjectOptJSONObject.has("imageName")) {
                        msg.setImageName(jSONObjectOptJSONObject.getString("imageName"));
                        String strM51152G5 = m51152G5();
                        if (strM51152G5 != null && msg.getImageUrl() != null && msg.getImagePath() != null) {
                            File file2 = new File(msg.getImagePath());
                            if (file2.exists() && file2.isFile()) {
                                if (msg.getImageName() == null || msg.getImageName().trim().equals("")) {
                                    file = new File(strM51152G5, Math.abs(msg.getImageUrl().hashCode()) + ".png");
                                } else {
                                    file = new File(strM51152G5, msg.getImageName());
                                }
                                m51150E5(file2, file);
                                m51158O5(file);
                                msg.setImagePath(file.toString());
                            }
                        }
                    }
                    if (jSONObjectOptJSONObject.has("ssid")) {
                        String str = this.f45619p;
                        if ((str != null && !str.trim().equals("")) || (string = jSONObjectOptJSONObject.getString("ssid")) == null || string.trim().equals("")) {
                            return;
                        }
                        this.f45619p = string;
                        this.f45621r.edit().putString(f45594A, this.f45619p).commit();
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: O5 */
    public final void m51158O5(File file) {
        if (file == null) {
            return;
        }
        sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
    }

    /* renamed from: R5 */
    public final void m51160R5() {
        if (this.f45626w > 0) {
            int lastVisiblePosition = this.f45608e.getLastVisiblePosition();
            int i11 = this.f45626w;
            if (lastVisiblePosition >= i11) {
                return;
            }
            this.f45608e.setSelection(i11);
            this.f45618o.sendEmptyMessageDelayed(5, 200L);
        }
    }

    /* renamed from: U5 */
    public final void m51162U5(final int id2) {
        String str = String.format(C8510b0.f27951v0, id2 + "", Integer.valueOf(C26108n.f100227a));
        String strM106675h = !AccountManager.m97946E().m98012c0() ? C26107m.m106675h(str) : C26107m.m106675h(str);
        if (strM106675h == null) {
            m51148A5(id2);
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strM106675h);
            if ((jSONObject.has("result") ? jSONObject.getInt("result") : 0) == 1) {
                m51149C5();
            } else {
                m51148A5(id2);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
            m51148A5(id2);
        }
    }

    /* renamed from: W5 */
    public final int m51163W5(FeedbackMessage msg) {
        return this.f45623t.m160541d(msg);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() throws Resources.NotFoundException {
        PopupWindow popupWindowM51180l;
        C13288a c13288a = this.f45616m;
        if (c13288a == null || (popupWindowM51180l = c13288a.m51180l()) == null || !popupWindowM51180l.isShowing()) {
            super.onBackPressed();
        } else {
            this.f45616m.m51178j();
        }
    }

    /* renamed from: z5 */
    public final int m51165z5(FeedbackMessage feedbackMessage) {
        int iM160540c = this.f45623t.m160540c(feedbackMessage);
        feedbackMessage.set_id(iM160540c);
        return iM160540c;
    }

    /* renamed from: Y5 */
    public static Bitmap m51128Y5(Bitmap bitmap, float scale) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(scale, scale);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* renamed from: A5 */
    public final void m51148A5(int id2) {
        C39570c.m160536n(this, id2);
    }

    /* renamed from: G5 */
    public final String m51152G5() {
        File fileM4686e = C3029b.m4691j().m4686e("images");
        if (!fileM4686e.exists()) {
            fileM4686e.mkdirs();
        }
        return fileM4686e.toString();
    }

    /* renamed from: H5 */
    public final int m51153H5() {
        return C39570c.m160533k(this);
    }

    /* renamed from: L5 */
    public final String m51157L5(String bitmapUri, Bitmap bitmap) {
        float f11;
        String strM51152G5;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > 1280) {
            f11 = 1280.0f / width;
        } else {
            f11 = 1.0f;
        }
        if (height > 720) {
            float f12 = 720.0f / height;
            if (f12 <= f11) {
                f11 = f12;
            }
        }
        if (f11 < 1.0f && (strM51152G5 = m51152G5()) != null) {
            Bitmap bitmapM51128Y5 = m51128Y5(bitmap, f11);
            File file = new File(strM51152G5, System.currentTimeMillis() + ".png");
            if (m51159P5(bitmapM51128Y5, file)) {
                if (bitmapUri.indexOf("temp/") > 0 && bitmapUri.startsWith("file://")) {
                    File file2 = new File(bitmapUri.substring(7));
                    if (file2.exists() && file2.isFile() && file2.delete()) {
                        m51158O5(file2);
                    }
                }
                return Uri.fromFile(file).toString();
            }
            return bitmapUri;
        }
        return bitmapUri;
    }

    /* renamed from: T5 */
    public final void m51161T5(final FeedbackMessage msg) {
        if (msg.get_id() < 0 && m51165z5(msg) == -1) {
            C6518a.m23606k(this, "发送失败").m23623s();
        } else {
            new Thread(new RunnableC13284g(msg)).start();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            switch (requestCode) {
                case 65281:
                    if (data != null) {
                        Uri data3 = data.getData();
                        if (data3 == null) {
                            C6518a.m23606k(this, "图片不存在").m23623s();
                            break;
                        } else {
                            startActivityForResult(new Intent(this, (Class<?>) ImagePreviewActivity.class).setAction("fromGallery").setData(data3), 65283);
                            break;
                        }
                    }
                    break;
                case 65282:
                    if (this.f45622s != null) {
                        startActivityForResult(new Intent(this, (Class<?>) ImagePreviewActivity.class).setAction("fromCamera").setData(Uri.fromFile(new File(this.f45622s))), 65283);
                        break;
                    }
                    break;
                case 65283:
                    if (data != null && (data2 = data.getData()) != null) {
                        this.f45617n.loadImage(data2.toString(), new C13283f());
                        break;
                    }
                    break;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnBack) {
            finish();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String str;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_feedback);
        this.f45627x = (FeedbackMessage) getIntent().getSerializableExtra("message");
        this.f45618o = new HandlerC13286i(this);
        this.f45617n = ImageLoader.getInstance();
        this.f45623t = new C39571d(this);
        SharedPreferences sharedPreferences = getSharedPreferences("fanzhou", 0);
        this.f45621r = sharedPreferences;
        this.f45619p = sharedPreferences.getString(f45594A, "");
        this.f45620q = C39570c.m160532j(this);
        initView();
        this.f45609f = new ArrayList();
        C13288a c13288a = new C13288a(this, this.f45624u, C8207R.layout.item_feedback_msg, this.f45609f);
        this.f45616m = c13288a;
        this.f45608e.setAdapter((ListAdapter) c13288a);
        this.f45616m.m51185s(new C13278a());
        this.f45628y = true;
        m51155J5();
        if (!AccountManager.m97946E().m98012c0() || ((str = this.f45619p) != null && !str.trim().equals(""))) {
            m51154I5();
        }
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
