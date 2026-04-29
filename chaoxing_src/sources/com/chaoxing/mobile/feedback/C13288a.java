package com.chaoxing.mobile.feedback;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import bw.C3030c;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.chaoxing.mobile.widget.MsgImageView;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.FailReason;
import com.nostra13.universalimageloader.core.listener.ImageLoadingListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.feedback.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13288a extends ArrayAdapter<FeedbackMessage> {

    /* renamed from: o */
    public static final String f45638o = "a";

    /* renamed from: p */
    public static final String f45639p;

    /* renamed from: a */
    public Bitmap f45640a;

    /* renamed from: b */
    public Bitmap f45641b;

    /* renamed from: c */
    public Context f45642c;

    /* renamed from: d */
    public int f45643d;

    /* renamed from: e */
    public ImageLoader f45644e;

    /* renamed from: f */
    public Handler f45645f;

    /* renamed from: g */
    public i f45646g;

    /* renamed from: h */
    public View f45647h;

    /* renamed from: i */
    public PopupWindow f45648i;

    /* renamed from: j */
    public View f45649j;

    /* renamed from: k */
    public float f45650k;

    /* renamed from: l */
    public ImageView f45651l;

    /* renamed from: m */
    public GestureDetector f45652m;

    /* renamed from: n */
    public String f45653n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.a$a */
    public class a implements ImageLoadingListener {

        /* renamed from: a */
        public final /* synthetic */ j f45654a;

        public a(final j val$viewHolder) {
            this.f45654a = val$viewHolder;
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingComplete(String arg0, View arg1, Bitmap bitmap) throws IOException {
            if (bitmap == null) {
                return;
            }
            C13288a.this.f45641b = bitmap;
            this.f45654a.f45677l.setImageBitmap(bitmap);
            String strM4697f = C3030c.m4697f(C13288a.this.f45653n);
            if (C26117w.m106865q(strM4697f)) {
                return;
            }
            C13288a.m51177r(bitmap, new File(strM4697f));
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
    /* renamed from: com.chaoxing.mobile.feedback.a$b */
    public class b implements GestureDetector.OnGestureListener {
        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            return true;
        }

        public b() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) throws Resources.NotFoundException {
            C13288a.this.m51178j();
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent e11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.a$c */
    public class c implements GestureDetector.OnDoubleTapListener {
        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e11) {
            return false;
        }

        @Override // android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            return false;
        }

        public c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.a$d */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            return C13288a.this.f45652m.onTouchEvent(event);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.a$e */
    public class e implements ImageLoadingListener {
        public e() {
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingComplete(String arg0, View ivImage, Bitmap arg2) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 2, 0.5f, 2, C13288a.this.f45650k);
            scaleAnimation.setFillBefore(true);
            scaleAnimation.setFillAfter(true);
            scaleAnimation.setDuration(300L);
            ivImage.startAnimation(scaleAnimation);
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
    /* renamed from: com.chaoxing.mobile.feedback.a$f */
    public class f implements Animation.AnimationListener {
        public f() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C13288a.this.f45648i.dismiss();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.a$g */
    public class g implements ImageLoadingListener {

        /* renamed from: a */
        public final /* synthetic */ FeedbackMessage f45661a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.feedback.a$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$bitmap;
            final /* synthetic */ File val$file;

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.feedback.a$g$a$a, reason: collision with other inner class name */
            public class RunnableC42096a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public RunnableC42096a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    a aVar = a.this;
                    g.this.f45661a.setImagePath(aVar.val$file.toString());
                    C13288a.this.notifyDataSetChanged();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a(final Bitmap val$bitmap, final File val$file) {
                this.val$bitmap = val$bitmap;
                this.val$file = val$file;
            }

            @Override // java.lang.Runnable
            public void run() throws IOException {
                NBSRunnableInstrumentation.preRunMethod(this);
                C13288a.m51177r(this.val$bitmap, this.val$file);
                C13288a.this.f45645f.post(new RunnableC42096a());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public g(final FeedbackMessage val$item) {
            this.f45661a = val$item;
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingComplete(String imageUrl, View iv2, final Bitmap bitmap) {
            String strM51179k;
            File file;
            if (bitmap == null || (strM51179k = C13288a.this.m51179k()) == null) {
                return;
            }
            if (this.f45661a.getImageName() == null || this.f45661a.getImageName().trim().equals("")) {
                file = new File(strM51179k, Math.abs(imageUrl.hashCode()) + ".png");
            } else {
                file = new File(strM51179k, this.f45661a.getImageName());
            }
            new Thread(new a(bitmap, file)).start();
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
    /* renamed from: com.chaoxing.mobile.feedback.a$h */
    public class h implements View.OnClickListener {

        /* renamed from: a */
        public FeedbackMessage f45663a;

        /* renamed from: b */
        public View f45664b;

        public h(FeedbackMessage item, View itemView) {
            this.f45663a = item;
            this.f45664b = itemView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 != C8207R.id.mivRightImgMsg && id2 != C8207R.id.mivLeftImgMsg) {
                if ((id2 == C8207R.id.ivRightTxtMsgResend || id2 == C8207R.id.tvRightTxtMsg || id2 == C8207R.id.ivRightImgMsgResend) && this.f45663a.getState() == 2) {
                    C13288a.this.m51184p(this.f45663a);
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
            } else if (this.f45663a.getState() != 2 || this.f45663a.getMessageType() != 0) {
                C13288a.this.m51183o(this.f45663a, this.f45664b);
            } else {
                C13288a.this.m51184p(this.f45663a);
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.a$i */
    public interface i {
        /* renamed from: a */
        void mo51166a(FeedbackMessage msg);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.feedback.a$j */
    public static class j {

        /* renamed from: a */
        public TextView f45666a;

        /* renamed from: b */
        public ViewSwitcher f45667b;

        /* renamed from: c */
        public ImageView f45668c;

        /* renamed from: d */
        public RelativeLayout f45669d;

        /* renamed from: e */
        public TextView f45670e;

        /* renamed from: f */
        public ProgressBar f45671f;

        /* renamed from: g */
        public ImageView f45672g;

        /* renamed from: h */
        public RelativeLayout f45673h;

        /* renamed from: i */
        public MsgImageView f45674i;

        /* renamed from: j */
        public ProgressBar f45675j;

        /* renamed from: k */
        public ImageView f45676k;

        /* renamed from: l */
        public ImageView f45677l;

        /* renamed from: m */
        public RelativeLayout f45678m;

        /* renamed from: n */
        public TextView f45679n;

        /* renamed from: o */
        public ProgressBar f45680o;

        /* renamed from: p */
        public ImageView f45681p;

        /* renamed from: q */
        public RelativeLayout f45682q;

        /* renamed from: r */
        public MsgImageView f45683r;

        /* renamed from: s */
        public ProgressBar f45684s;

        /* renamed from: t */
        public ImageView f45685t;
    }

    /* renamed from: q */
    public static boolean m51176q(Bitmap bitmap, File saveFile) throws IOException {
        if (bitmap != null && saveFile != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(saveFile);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: r */
    public static boolean m51177r(Bitmap bitmap, File saveFile) throws IOException {
        if (bitmap != null && saveFile != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(saveFile);
                bitmap.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                return true;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    static {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("chaoxing");
        String str = File.separator;
        sb2.append(str);
        sb2.append("iLibrary");
        sb2.append(str);
        sb2.append("images");
        f45639p = sb2.toString();
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        j jVar;
        if (convertView == null) {
            convertView = LayoutInflater.from(this.f45642c).inflate(this.f45643d, (ViewGroup) null);
            jVar = new j();
            m51181m(convertView, jVar);
            convertView.setTag(jVar);
        } else {
            jVar = (j) convertView.getTag();
        }
        int iM23592a = (int) C6514d.m23592a(this.f45642c, C6515e.m23597b(C6515e.m23600e(r0)).getWidth() - 180);
        int iM23592a2 = (int) C6514d.m23592a(this.f45642c, C6515e.m23597b(C6515e.m23600e(r1)).getHeight() - 160);
        jVar.f45674i.m93777a(iM23592a, iM23592a2);
        jVar.f45683r.m93777a(iM23592a, iM23592a2);
        FeedbackMessage feedbackMessage = (FeedbackMessage) getItem(position);
        jVar.f45666a.setVisibility(0);
        if (position == 0 && this.f45642c.getString(C8207R.string.feedback_hint).equals(feedbackMessage.getContent())) {
            jVar.f45666a.setVisibility(8);
        }
        if (new SimpleDateFormat(C17202j.f61501f, Locale.getDefault()).format(new Date(System.currentTimeMillis())).equals(new SimpleDateFormat(C17202j.f61501f, Locale.getDefault()).format(new Date(feedbackMessage.getTime())))) {
            jVar.f45666a.setText(new SimpleDateFormat("M月dd日 HH:mm", Locale.getDefault()).format(new Date(feedbackMessage.getTime())));
        } else {
            jVar.f45666a.setText(new SimpleDateFormat("yyyy年M月dd日 HH:mm", Locale.getDefault()).format(new Date(feedbackMessage.getTime())));
        }
        Bitmap bitmap = this.f45641b;
        if (bitmap != null) {
            jVar.f45677l.setImageBitmap(bitmap);
        } else if (!C26117w.m106865q(this.f45653n)) {
            this.f45644e.loadImage(this.f45653n, new a(jVar));
        }
        jVar.f45678m.setVisibility(8);
        jVar.f45682q.setVisibility(8);
        jVar.f45680o.setVisibility(8);
        jVar.f45681p.setVisibility(8);
        jVar.f45683r.setProgressBarVisibility(8);
        jVar.f45684s.setVisibility(8);
        jVar.f45685t.setVisibility(8);
        if (feedbackMessage.getMessageType() == 1) {
            jVar.f45667b.setDisplayedChild(1);
            if (feedbackMessage.getMediaType() == 1) {
                jVar.f45678m.setVisibility(0);
                jVar.f45679n.setText(feedbackMessage.getContent());
                jVar.f45679n.setOnClickListener(new h(feedbackMessage, convertView));
                if (feedbackMessage.getState() == 1) {
                    jVar.f45680o.setVisibility(0);
                }
                if (feedbackMessage.getState() == 2) {
                    jVar.f45681p.setVisibility(0);
                }
                jVar.f45681p.setOnClickListener(new h(feedbackMessage, convertView));
            }
            if (feedbackMessage.getMediaType() == 0) {
                jVar.f45682q.setVisibility(0);
                m51182n(feedbackMessage, jVar.f45683r.getImageView());
                jVar.f45683r.setOnClickListener(new h(feedbackMessage, convertView));
                if (feedbackMessage.getState() == 1) {
                    jVar.f45684s.setVisibility(0);
                }
                if (feedbackMessage.getState() == 2) {
                    jVar.f45685t.setVisibility(0);
                }
                jVar.f45685t.setOnClickListener(new h(feedbackMessage, convertView));
            }
        }
        jVar.f45669d.setVisibility(8);
        jVar.f45673h.setVisibility(8);
        jVar.f45671f.setVisibility(8);
        jVar.f45672g.setVisibility(8);
        jVar.f45674i.setProgressBarVisibility(8);
        jVar.f45675j.setVisibility(8);
        jVar.f45676k.setVisibility(8);
        if (feedbackMessage.getMessageType() == 2) {
            jVar.f45667b.setDisplayedChild(0);
            if (feedbackMessage.getMediaType() == 1) {
                jVar.f45670e.setText(feedbackMessage.getContent());
                jVar.f45669d.setVisibility(0);
                if (feedbackMessage.getState() == 1) {
                    jVar.f45671f.setVisibility(0);
                }
                if (feedbackMessage.getState() == 2) {
                    jVar.f45672g.setVisibility(0);
                }
            }
            if (feedbackMessage.getMediaType() == 0) {
                jVar.f45673h.setVisibility(0);
                m51182n(feedbackMessage, jVar.f45674i.getImageView());
                jVar.f45674i.setOnClickListener(new h(feedbackMessage, convertView));
                if (feedbackMessage.getState() == 1) {
                    jVar.f45675j.setVisibility(0);
                }
                if (feedbackMessage.getState() == 2) {
                    jVar.f45676k.setVisibility(0);
                }
            }
        }
        return convertView;
    }

    /* renamed from: j */
    public void m51178j() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f45642c, R.anim.fade_out);
        PopupWindow popupWindow = this.f45648i;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 2, 0.5f, 2, this.f45650k);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setFillBefore(true);
        scaleAnimation.setFillAfter(true);
        this.f45651l.startAnimation(scaleAnimation);
        this.f45649j.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new f());
    }

    /* renamed from: k */
    public final String m51179k() {
        File file = new File(C39258a.m159706h(this.f45642c).getDirectory(), f45639p);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.toString();
    }

    /* renamed from: l */
    public PopupWindow m51180l() {
        return this.f45648i;
    }

    /* renamed from: m */
    public final j m51181m(View view, j viewHolder) {
        viewHolder.f45666a = (TextView) view.findViewById(C8207R.id.tvMsgTime);
        viewHolder.f45667b = (ViewSwitcher) view.findViewById(C8207R.id.vsMsgContent);
        viewHolder.f45668c = (ImageView) view.findViewById(C8207R.id.ivLeftAvator);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlLeftTxtMsg);
        viewHolder.f45669d = relativeLayout;
        relativeLayout.setVisibility(8);
        viewHolder.f45670e = (TextView) view.findViewById(C8207R.id.tvLeftTxtMsg);
        viewHolder.f45671f = (ProgressBar) view.findViewById(C8207R.id.pbLeftTxtMsgLoading);
        viewHolder.f45672g = (ImageView) view.findViewById(C8207R.id.ivLeftTxtMsgResend);
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(C8207R.id.rlLeftImgMsg);
        viewHolder.f45673h = relativeLayout2;
        relativeLayout2.setVisibility(8);
        viewHolder.f45674i = (MsgImageView) view.findViewById(C8207R.id.mivLeftImgMsg);
        viewHolder.f45675j = (ProgressBar) view.findViewById(C8207R.id.pbLeftLoadingImgMsg);
        viewHolder.f45676k = (ImageView) view.findViewById(C8207R.id.ivLeftImgMsgResend);
        viewHolder.f45677l = (ImageView) view.findViewById(C8207R.id.ivRightAvator);
        RelativeLayout relativeLayout3 = (RelativeLayout) view.findViewById(C8207R.id.rlRightTxtMsg);
        viewHolder.f45678m = relativeLayout3;
        relativeLayout3.setVisibility(8);
        viewHolder.f45679n = (TextView) view.findViewById(C8207R.id.tvRightTxtMsg);
        viewHolder.f45680o = (ProgressBar) view.findViewById(C8207R.id.pbRightTxtMsgLoading);
        viewHolder.f45681p = (ImageView) view.findViewById(C8207R.id.ivRightTxtMsgResend);
        RelativeLayout relativeLayout4 = (RelativeLayout) view.findViewById(C8207R.id.rlRightImgMsg);
        viewHolder.f45682q = relativeLayout4;
        relativeLayout4.setVisibility(8);
        viewHolder.f45683r = (MsgImageView) view.findViewById(C8207R.id.mivRightImgMsg);
        viewHolder.f45684s = (ProgressBar) view.findViewById(C8207R.id.pbRightLoadingImgMsg);
        viewHolder.f45685t = (ImageView) view.findViewById(C8207R.id.ivRightImgMsgResend);
        return viewHolder;
    }

    /* renamed from: o */
    public final void m51183o(FeedbackMessage item, View itemView) {
        File file;
        PopupWindow popupWindow = this.f45648i;
        if (popupWindow == null || !popupWindow.isShowing()) {
            if (item.getImagePath() == null) {
                if (item.getImageUrl() == null && item.getImageName() == null) {
                    return;
                }
                if (item.getImageName() != null && !item.getImageName().trim().equals("")) {
                    file = new File(m51179k(), item.getImageName());
                } else if (item.getImageUrl() == null || item.getImageUrl().trim().equals("")) {
                    file = null;
                } else {
                    file = new File(m51179k(), Math.abs(item.getImageUrl().hashCode()) + ".png");
                }
                if (file != null && file.exists()) {
                    item.setImagePath(file.toString());
                }
            }
            if (item.getImagePath() == null) {
                return;
            }
            m51186t(item, itemView);
        }
    }

    /* renamed from: p */
    public final void m51184p(FeedbackMessage item) {
        if (this.f45646g != null) {
            item.setState(1);
            notifyDataSetChanged();
            this.f45646g.mo51166a(item);
        }
    }

    /* renamed from: s */
    public void m51185s(i onSendfeedbackMsgListener) {
        this.f45646g = onSendfeedbackMsgListener;
    }

    /* renamed from: t */
    public final void m51186t(FeedbackMessage item, View itemView) {
        View viewInflate = LayoutInflater.from(this.f45642c).inflate(C8207R.layout.pw_preview_image, (ViewGroup) null);
        this.f45651l = (ImageView) viewInflate.findViewById(C8207R.id.ivImage);
        this.f45649j = viewInflate.findViewById(C8207R.id.parent);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1, false);
        this.f45648i = popupWindow;
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f45642c.getResources().getColor(C8207R.color.transparent)));
        this.f45648i.setOutsideTouchable(false);
        this.f45648i.setAnimationStyle(C25727R.style.popup_window_img_msg_preview);
        itemView.getLocationOnScreen(new int[2]);
        this.f45650k = (r1[1] + (itemView.getHeight() / 2)) / C6515e.m23597b(C6515e.m23600e(this.f45642c)).getHeight();
        GestureDetector gestureDetector = new GestureDetector(this.f45649j.getContext(), new b());
        this.f45652m = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new c());
        this.f45649j.setOnTouchListener(new d());
        this.f45648i.showAtLocation(this.f45647h, 17, 0, 0);
        C6778g.m24682d().m24684b(this.f45648i);
        this.f45644e.displayImage(Uri.fromFile(new File(item.getImagePath())).toString(), this.f45651l, new e());
    }

    public C13288a(Context context, View parentView, int resource, List<FeedbackMessage> feedbackMsgList) {
        super(context, resource, feedbackMsgList);
        this.f45650k = -1.0f;
        this.f45642c = context;
        this.f45643d = resource;
        this.f45644e = ImageLoader.getInstance();
        this.f45645f = new Handler();
        this.f45647h = parentView;
        if (!AccountManager.m97946E().m98012c0()) {
            this.f45653n = AccountManager.m97946E().m97969F().getPic();
        }
        String strM4697f = C3030c.m4697f(this.f45653n);
        if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
            this.f45641b = NBSBitmapFactoryInstrumentation.decodeFile(strM4697f);
        }
    }

    /* renamed from: n */
    public final void m51182n(final FeedbackMessage item, ImageView iv2) {
        String imagePath = item.getImagePath();
        if (imagePath == null) {
            String strM51179k = m51179k();
            if (strM51179k != null && item.getImageName() != null && !item.getImageName().trim().equals("")) {
                imagePath = new File(strM51179k, item.getImageName()).toString();
            } else if (strM51179k != null && item.getImageUrl() != null && !item.getImageUrl().trim().equals("")) {
                imagePath = new File(strM51179k, Math.abs(item.getImageUrl().hashCode()) + ".png").toString();
            }
        }
        if (imagePath == null) {
            return;
        }
        if (new File(imagePath).exists()) {
            item.setImagePath(imagePath);
            this.f45644e.displayImage(Uri.fromFile(new File(item.getImagePath())).toString(), iv2);
        } else {
            this.f45644e.loadImage(item.getImageUrl(), new g(item));
        }
    }
}
