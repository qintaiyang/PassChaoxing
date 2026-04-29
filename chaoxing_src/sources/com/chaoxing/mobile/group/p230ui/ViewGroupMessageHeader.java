package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bw.C3030c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.widget.RedCircleTipView;
import com.chaoxing.mobile.group.GroupMessage;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import p1135yv.C41774a;
import p1135yv.C41783j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewGroupMessageHeader extends RelativeLayout {

    /* renamed from: a */
    public Context f55494a;

    /* renamed from: b */
    public LayoutInflater f55495b;

    /* renamed from: c */
    public View f55496c;

    /* renamed from: d */
    public int f55497d;

    /* renamed from: e */
    public CircleImageView f55498e;

    /* renamed from: f */
    public TextView f55499f;

    /* renamed from: g */
    public TextView f55500g;

    /* renamed from: h */
    public TextView f55501h;

    /* renamed from: i */
    public RedCircleTipView f55502i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupMessageHeader$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC15784a implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC15784a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ViewGroupMessageHeader viewGroupMessageHeader = ViewGroupMessageHeader.this;
            viewGroupMessageHeader.f55497d = viewGroupMessageHeader.getHeight();
            ViewGroupMessageHeader.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupMessageHeader$b */
    public class C15785b extends C41783j {

        /* renamed from: a */
        public final /* synthetic */ String f55504a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.ui.ViewGroupMessageHeader$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Bitmap val$loadedImage;

            public a(final Bitmap val$loadedImage) {
                this.val$loadedImage = val$loadedImage;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C26119y.m106935m0(this.val$loadedImage, C15785b.this.f55504a);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C15785b(final String val$path) {
            this.f55504a = val$path;
        }

        @Override // p1135yv.C41783j, p1135yv.InterfaceC41779f
        public void onComplete(String imageUri, View view, final Bitmap loadedImage) {
            if (loadedImage == null) {
                return;
            }
            ViewGroupMessageHeader.this.f55498e.setImageBitmap(loadedImage);
            if (!C26117w.m106871w(imageUri) || C26117w.m106865q(this.f55504a) || new File(this.f55504a).exists()) {
                return;
            }
            new Thread(new a(loadedImage)).start();
        }
    }

    public ViewGroupMessageHeader(Context context) {
        super(context);
        m60979c(context);
    }

    /* renamed from: c */
    public final void m60979c(Context context) {
        this.f55494a = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f55495b = layoutInflaterFrom;
        this.f55496c = layoutInflaterFrom.inflate(C8207R.layout.view_group_message_header, (ViewGroup) null);
        addView(this.f55496c, new RelativeLayout.LayoutParams(-1, -2));
        m60980d(this.f55496c);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC15784a());
    }

    /* renamed from: d */
    public final void m60980d(View view) {
        this.f55498e = (CircleImageView) view.findViewById(C8207R.id.ivAvatar);
        this.f55499f = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f55500g = (TextView) view.findViewById(C8207R.id.tvHint);
        this.f55501h = (TextView) view.findViewById(C8207R.id.tvTime);
        this.f55502i = (RedCircleTipView) view.findViewById(C8207R.id.tvMessageCount);
    }

    public void setUnreadMessageCount(int count) {
        if (count <= 0) {
            this.f55502i.setVisibility(8);
            this.f55502i.setText("0");
            return;
        }
        this.f55502i.setText(count + "");
        this.f55502i.setVisibility(0);
    }

    public void setVisiable(boolean visiable) {
        if (visiable) {
            ViewGroup.LayoutParams layoutParams = this.f55496c.getLayoutParams();
            layoutParams.height = -2;
            this.f55496c.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.f55496c.getLayoutParams();
            layoutParams2.height = 0;
            this.f55496c.setLayoutParams(layoutParams2);
        }
    }

    public ViewGroupMessageHeader(Context context, AttributeSet attrs) {
        super(context, attrs);
        m60979c(context);
    }

    public void setData(GroupMessage message) {
        if (!C26117w.m106865q(message.getU_photo())) {
            String u_photo = message.getU_photo();
            String strM4697f = C3030c.m4697f(u_photo);
            if (!C26117w.m106865q(strM4697f) && new File(strM4697f).exists()) {
                u_photo = Uri.fromFile(new File(strM4697f)).toString();
            }
            C25836a.m105597h().m105604i(u_photo, C41774a.m168993k(), new C15785b(strM4697f));
        }
        this.f55499f.setText(getResources().getString(C8207R.string.admin_group_requests));
        this.f55500g.setText(message.getU_name() + " 申请加入 " + message.getC_name());
        this.f55501h.setText(C26119y.m106916d(message.getApplyTime()));
    }

    public ViewGroupMessageHeader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        m60979c(context);
    }
}
