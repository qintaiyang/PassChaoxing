package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.load.resource.bitmap.C5520i0;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.C8621g;
import com.chaoxing.mobile.chat.InterfaceC8612c;
import com.chaoxing.mobile.chat.manager.C8804x2;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.widget.ImageMessageView;
import com.chaoxing.mobile.downloadcenter.download.C12045c;
import com.chaoxing.mobile.util.C22802x;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26119y;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p849p3.C38883g;
import p849p3.C38886j;
import p951t.C40111a;
import pl.droidsonroids.gif.C39093e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ImageMessageView extends RelativeLayout {

    /* renamed from: l */
    public static final String f34154l = "ImageMessageView";

    /* renamed from: a */
    public ImageView f34155a;

    /* renamed from: b */
    public ImageView f34156b;

    /* renamed from: c */
    public ImageView f34157c;

    /* renamed from: d */
    public ProgressBar f34158d;

    /* renamed from: e */
    public View f34159e;

    /* renamed from: f */
    public int f34160f;

    /* renamed from: g */
    public int f34161g;

    /* renamed from: h */
    public int f34162h;

    /* renamed from: i */
    public int f34163i;

    /* renamed from: j */
    public InterfaceC8612c f34164j;

    /* renamed from: k */
    public Handler f34165k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ImageMessageView$a */
    public class ViewOnClickListenerC10156a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f34166a;

        /* renamed from: b */
        public final /* synthetic */ String f34167b;

        /* renamed from: c */
        public final /* synthetic */ String f34168c;

        public ViewOnClickListenerC10156a(final EMMessage val$emMessage, final String val$url, final String val$path) {
            this.f34166a = val$emMessage;
            this.f34167b = val$url;
            this.f34168c = val$path;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ImageMessageView.this.m38780d(this.f34166a, this.f34167b, this.f34168c, true);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ImageMessageView$b */
    public class C10157b extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f34170d;

        public C10157b(final String val$localPath) {
            this.f34170d = val$localPath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(ImageMessageView.this.getContext())) {
                return;
            }
            if (ImageMessageView.this.f34155a == null || bitmap == null || bitmap.isRecycled() || !this.f34170d.equals(ImageMessageView.this.getTag())) {
                C6335d.m22919d().m23008u().mo22909i(ImageMessageView.f34154l, "showImageView null");
                ImageMessageView.this.setTag(null);
            } else {
                C6335d.m22919d().m23008u().mo22909i(ImageMessageView.f34154l, "showImageView setImageBitmap");
                ImageMessageView.this.f34159e.setVisibility(8);
                ImageMessageView.this.f34155a.setImageBitmap(bitmap);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ImageMessageView$c */
    public class ViewOnClickListenerC10158c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f34172a;

        /* renamed from: b */
        public final /* synthetic */ boolean f34173b;

        public ViewOnClickListenerC10158c(final EMMessage val$emMessage, final boolean val$isReplay) {
            this.f34172a = val$emMessage;
            this.f34173b = val$isReplay;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            InterfaceC8612c interfaceC8612c = ImageMessageView.this.f34164j;
            if (interfaceC8612c != null) {
                interfaceC8612c.mo32496u8(this.f34172a, false, this.f34173b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ImageMessageView$d */
    public class C10159d implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f34175a;

        /* renamed from: b */
        public final /* synthetic */ boolean f34176b;

        /* renamed from: c */
        public final /* synthetic */ String f34177c;

        /* renamed from: d */
        public final /* synthetic */ String f34178d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.widget.ImageMessageView$d$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ImageMessageView.this.f34164j.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C10159d(final EMMessage val$emMessage, final boolean val$fromUserClick, final String val$url, final String val$path) {
            this.f34175a = val$emMessage;
            this.f34176b = val$fromUserClick;
            this.f34177c = val$url;
            this.f34178d = val$path;
        }

        /* renamed from: a */
        public static /* synthetic */ void m38789a(C10159d c10159d, EMMessage eMMessage, boolean z11, String str, String str2) {
            if (ImageMessageView.this.m38784h(eMMessage)) {
                ImageMessageView.this.m38787l();
                if (z11) {
                    C6518a.m23605j(C6759c.m24570a(), C8207R.string.chat_message_overdue_image).m23623s();
                    return;
                }
                return;
            }
            ImageMessageView.this.mo38775k(eMMessage, str, str2);
            if (eMMessage.direct() != EMMessage.Direct.SEND || eMMessage.status() == EMMessage.Status.CREATE) {
                EMMessage.Status status = EMMessage.Status.FAIL;
                eMMessage.setStatus(status);
                C8804x2.m34256h().m34257g(eMMessage.getMsgId(), status.ordinal());
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int i11, String s11) {
            C6335d.m22919d().m23008u().mo22909i(C10209f.f34501c, i11 + "downloadThumbnail onError =" + s11 + " id = " + this.f34175a.getMsgId());
            C10209f.m38995d().m39000h(this.f34175a.getMsgId());
            Handler handler = ImageMessageView.this.f34165k;
            final EMMessage eMMessage = this.f34175a;
            final boolean z11 = this.f34176b;
            final String str = this.f34177c;
            final String str2 = this.f34178d;
            handler.post(new Runnable() { // from class: com.chaoxing.mobile.chat.widget.o0
                @Override // java.lang.Runnable
                public final void run() {
                    ImageMessageView.C10159d.m38789a(this.f34646a, eMMessage, z11, str, str2);
                }
            });
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(C10209f.f34501c, "downloadThumbnail onSuccess " + this.f34175a.getMsgId());
            C10209f.m38995d().m39000h(this.f34175a.getMsgId());
            EMMessage eMMessage = this.f34175a;
            EMMessage.Status status = EMMessage.Status.SUCCESS;
            eMMessage.setStatus(status);
            C8804x2.m34256h().m34257g(this.f34175a.getMsgId(), status.ordinal());
            ImageMessageView imageMessageView = ImageMessageView.this;
            if (imageMessageView.f34164j != null) {
                imageMessageView.f34165k.post(new a());
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int i11, String s11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ImageMessageView$e */
    public class C10160e implements Observer<File> {

        /* renamed from: a */
        public final /* synthetic */ EMCallBack f34180a;

        public C10160e(final EMCallBack val$emCallBack) {
            this.f34180a = val$emCallBack;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable File file) {
            if (file != null) {
                EMCallBack eMCallBack = this.f34180a;
                if (eMCallBack != null) {
                    eMCallBack.onSuccess();
                    return;
                }
                return;
            }
            EMCallBack eMCallBack2 = this.f34180a;
            if (eMCallBack2 != null) {
                eMCallBack2.onError(-1, null);
            }
        }
    }

    public ImageMessageView(Context context) {
        super(context);
        this.f34160f = 0;
        this.f34161g = 0;
        this.f34162h = 0;
        this.f34163i = 0;
        this.f34165k = new Handler();
    }

    /* renamed from: f */
    public String m38782f(long bytes) {
        return new DecimalFormat("0.0").format(bytes / 1048576.0d) + "M";
    }

    /* renamed from: h */
    public final boolean m38784h(EMMessage emMessage) {
        return emMessage != null && C10025l.m38268a(emMessage.getMsgTime()) > 7.0d;
    }

    /* renamed from: c */
    public Point m38779c(Point srcPoint) {
        Point point = new Point(srcPoint);
        try {
            int i11 = srcPoint.x;
            int i12 = srcPoint.y;
            if (i11 >= i12) {
                if (i11 < 80) {
                    int i13 = this.f34161g;
                    point.x = i13;
                    point.y = (i12 * i13) / srcPoint.x;
                    return point;
                }
                if (i12 * 2 < i11) {
                    point.y = this.f34161g;
                    point.x = this.f34160f;
                    return point;
                }
                int i14 = this.f34160f;
                point.x = i14;
                point.y = (i12 * i14) / srcPoint.x;
                return point;
            }
            if (i12 < 80) {
                int i15 = this.f34161g;
                point.y = i15;
                point.x = (i11 * i15) / srcPoint.y;
                return point;
            }
            if (i11 * 2 < i12) {
                int i16 = this.f34161g;
                point.x = i16;
                point.y = Math.min((i16 * i12) / srcPoint.x, this.f34162h);
                return point;
            }
            int i17 = this.f34160f;
            point.y = i17;
            point.x = (i11 * i17) / srcPoint.y;
            return point;
        } catch (Exception e11) {
            e11.printStackTrace();
            return point;
        }
    }

    /* renamed from: e */
    public void m38781e(String url, String path, EMCallBack emCallBack) {
        LiveData<File> liveDataM91551p = C22802x.m91551p(getContext(), path, new C38883g(url + "?thumbnail", new C38886j.a().m158790a(C12045c.f41447j, C40111a.f146200j).m158792c()));
        if (liveDataM91551p != null) {
            liveDataM91551p.observe((LifecycleOwner) getContext(), new C10160e(emCallBack));
        } else if (emCallBack != null) {
            emCallBack.onError(-1, null);
        }
    }

    /* renamed from: g */
    public final String m38783g(long time) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        return simpleDateFormat.format(new Date(time));
    }

    public void setChatRecordCallback(InterfaceC8612c chatRecordCallback) {
        this.f34164j = chatRecordCallback;
    }

    public void setGifIconVisibility(int visibility) {
        this.f34156b.setVisibility(visibility);
        if (visibility == 8) {
            this.f34157c.setVisibility(8);
            this.f34158d.setVisibility(8);
        }
    }

    /* renamed from: d */
    public final void m38780d(EMMessage emMessage, String url, String path, boolean fromUserClick) {
        C6335d.m22919d().m23008u().mo22909i(f34154l, "downloadThumbnail emMessage =" + emMessage.getMsgId());
        emMessage.setMessageStatusCallback(new C10159d(emMessage, fromUserClick, url, path));
        C10209f.m38995d().m38998f(emMessage);
    }

    /* renamed from: i */
    public void m38785i(EMMessage emMessage, boolean isReplay) {
        C6335d.m22919d().m23008u().mo22909i(f34154l, "setClickListener id = " + emMessage.getMsgId());
        setOnClickListener(new ViewOnClickListenerC10158c(emMessage, isReplay));
    }

    /* renamed from: j */
    public boolean m38786j(final EMMessage emMessage, final String url, final String localPath, boolean isReplay) {
        C6335d.m22919d().m23008u().mo22909i(f34154l, "showImageView id = " + emMessage.getMsgId() + ";url = " + url + " = localPath = " + localPath);
        this.f34159e.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.f34155a.getLayoutParams();
        int i11 = this.f34160f;
        layoutParams.width = i11;
        layoutParams.height = i11;
        this.f34155a.setLayoutParams(layoutParams);
        if (Build.VERSION.SDK_INT >= 29) {
            this.f34155a.setForceDarkAllowed(false);
        }
        if (!TextUtils.isEmpty(localPath) && new File(localPath).isFile()) {
            File file = new File(localPath);
            setTag(localPath);
            int[] iArrM106577c = C26097c.m106577c(localPath);
            Point pointM38779c = m38779c(new Point(iArrM106577c[0], iArrM106577c[1]));
            layoutParams.width = pointM38779c.x;
            layoutParams.height = pointM38779c.y;
            this.f34155a.setLayoutParams(layoutParams);
            C5576h c5576hMo18284N0 = C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_chat_image_error).mo18334w0(pointM38779c.x, pointM38779c.y).mo18284N0(new C8621g());
            if (C26099e.m106609g(file)) {
                C6335d.m22919d().m23008u().mo22909i(f34154l, "showImageView isGifFile ");
                try {
                    this.f34155a.setImageDrawable(new C39093e(file));
                } catch (IOException unused) {
                    setTag(null);
                    this.f34155a.setImageResource(C8207R.drawable.ic_default_chat_image);
                }
            } else {
                ComponentCallbacks2C5403c.m17354E(getContext()).mo17582U(c5576hMo18284N0).mo17592t().mo17506c(file).mo18284N0(new C5520i0((int) C6514d.m23592a(getContext(), 5.0f))).m17544j1(new C10157b(localPath));
                if (emMessage.getLongAttribute("gifFileSize", 0L) <= 0) {
                }
                return true;
            }
            m38785i(emMessage, isReplay);
            return true;
        }
        if (!TextUtils.isEmpty(url)) {
            C6335d.m22919d().m23008u().mo22909i(f34154l, "showImageView url");
            setTag(null);
            C8804x2.a aVarM153793e = C8804x2.m34256h().m153793e(emMessage.getMsgId());
            if (aVarM153793e != null && System.currentTimeMillis() - aVarM153793e.f29506b <= 30000) {
                boolean zM38784h = m38784h(emMessage);
                if (aVarM153793e.f29505a != EMMessage.Status.FAIL.ordinal() && zM38784h) {
                    mo38776m(emMessage);
                } else {
                    mo38775k(emMessage, url, localPath);
                }
            } else {
                mo38776m(emMessage);
                if (emMessage.direct() == EMMessage.Direct.RECEIVE) {
                    C8804x2.m34256h().m34257g(emMessage.getMsgId(), EMMessage.Status.INPROGRESS.ordinal());
                }
                m38780d(emMessage, url, localPath, false);
            }
        }
        return true;
    }

    /* renamed from: k */
    public boolean mo38775k(EMMessage emMessage, String url, String path) {
        if (m38784h(emMessage)) {
            m38787l();
            return true;
        }
        setOnClickListener(new ViewOnClickListenerC10156a(emMessage, url, path));
        setTag(null);
        ViewGroup.LayoutParams layoutParams = this.f34155a.getLayoutParams();
        int i11 = this.f34163i;
        layoutParams.width = i11;
        layoutParams.height = i11;
        this.f34155a.setLayoutParams(layoutParams);
        this.f34155a.setImageResource(C8207R.drawable.ic_chat_image_error);
        return true;
    }

    /* renamed from: l */
    public boolean m38787l() {
        C6335d.m22919d().m23008u().mo22909i(f34154l, "showImageViewOverdue");
        setOnClickListener(null);
        setTag(null);
        ViewGroup.LayoutParams layoutParams = this.f34155a.getLayoutParams();
        int i11 = this.f34163i;
        layoutParams.width = i11;
        layoutParams.height = i11;
        this.f34155a.setLayoutParams(layoutParams);
        this.f34155a.setImageResource(C8207R.drawable.ic_default_chat_image);
        return true;
    }

    /* renamed from: m */
    public boolean mo38776m(EMMessage emMessage) {
        if (m38784h(emMessage)) {
            m38787l();
            return true;
        }
        C6335d.m22919d().m23008u().mo22909i(f34154l, "showImageViewPlaceHolder");
        setOnClickListener(null);
        setTag(null);
        ViewGroup.LayoutParams layoutParams = this.f34155a.getLayoutParams();
        int i11 = this.f34163i;
        layoutParams.width = i11;
        layoutParams.height = i11;
        this.f34155a.setLayoutParams(layoutParams);
        this.f34155a.setImageResource(C8207R.drawable.dynamic_place_holder);
        return true;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        this.f34160f = (int) C6514d.m23592a(getContext(), 160.0f);
        this.f34161g = (int) C6514d.m23592a(getContext(), 80.0f);
        this.f34162h = (int) C6514d.m23592a(getContext(), 200.0f);
        this.f34163i = (int) C6514d.m23592a(getContext(), 160.0f);
        super.onFinishInflate();
        this.f34155a = (ImageView) findViewById(C8207R.id.iv_image_message);
        this.f34156b = (ImageView) findViewById(C8207R.id.iv_gif_icon);
        this.f34159e = findViewById(C8207R.id.iv_cover);
        this.f34157c = (ImageView) findViewById(C8207R.id.iv_gif_download);
        this.f34158d = (ProgressBar) findViewById(C8207R.id.pb_gif_download);
    }

    public ImageMessageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f34160f = 0;
        this.f34161g = 0;
        this.f34162h = 0;
        this.f34163i = 0;
        this.f34165k = new Handler();
    }
}
