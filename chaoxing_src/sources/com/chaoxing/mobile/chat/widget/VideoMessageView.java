package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import bw.C3030c;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.engine.AbstractC5467h;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.chat.widget.AutoVideoView;
import com.chaoxing.mobile.note.manager.C17363e;
import com.chaoxing.mobile.player.attachment.AttachmentVideoActivity;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.util.C26097c;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMMessage;
import com.liulishuo.okdownload.core.download.C28841g;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.greenrobot.eventbus.EventBus;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p514df.C32559k0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class VideoMessageView extends RelativeLayout implements InterfaceC6842a {

    /* renamed from: a */
    public AutoVideoView f34307a;

    /* renamed from: b */
    public View f34308b;

    /* renamed from: c */
    public C17363e f34309c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.VideoMessageView$a */
    public class ViewOnClickListenerC10177a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttVideo f34310a;

        public ViewOnClickListenerC10177a(final AttVideo val$attVideo) {
            this.f34310a = val$attVideo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (this.f34310a != null) {
                if (!C33960f.m137135k(VideoMessageView.this.getContext()) || ((C26117w.m106867s(this.f34310a.getObjectId()) && C26117w.m106867s(this.f34310a.getObjectId2())) || this.f34310a.getFileLength() <= C28841g.f108548g)) {
                    VideoMessageView.this.m38868l(this.f34310a);
                } else {
                    VideoMessageView.this.m38871o(this.f34310a);
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.VideoMessageView$b */
    public class C10178b extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ String f34312d;

        public C10178b(final String val$url) {
            this.f34312d = val$url;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap bitmap, InterfaceC0070f<? super Bitmap> transition) {
            if (C26119y.m106919e0(VideoMessageView.this.getContext())) {
                return;
            }
            if (VideoMessageView.this.f34307a == null || bitmap == null || bitmap.isRecycled() || !this.f34312d.equals(VideoMessageView.this.getTag())) {
                VideoMessageView.this.setTag(null);
            } else {
                VideoMessageView.this.f34307a.f33624a.setImageBitmap(bitmap);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.VideoMessageView$c */
    public class C10179c extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ File f34314d;

        public C10179c(final File val$filePath) {
            this.f34314d = val$filePath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) throws IOException {
            if (!this.f34314d.isFile()) {
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f34314d));
                    resource.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    bufferedOutputStream.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            EventBus.getDefault().post(new C32559k0());
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            super.mo5114o(errorDrawable);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.VideoMessageView$d */
    public class DialogInterfaceOnClickListenerC10180d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AttVideo f34316a;

        public DialogInterfaceOnClickListenerC10180d(final AttVideo val$attVideo) {
            this.f34316a = val$attVideo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            VideoMessageView.this.m38868l(this.f34316a);
        }
    }

    public VideoMessageView(Context context) {
        super(context);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: i */
    public boolean mo23744i(String s11, Context context, long l11, long l12) {
        return false;
    }

    /* renamed from: n */
    public boolean m38870n(AttVideo attVideo) {
        setTag(null);
        ViewGroup.LayoutParams layoutParams = this.f34307a.getLayoutParams();
        if (attVideo == null || attVideo.getVideoWidth() >= attVideo.getVideoHeight()) {
            layoutParams.width = (int) C6514d.m23592a(getContext(), 148.0f);
            layoutParams.height = (int) C6514d.m23592a(getContext(), 88.0f);
        } else {
            layoutParams.width = (int) C6514d.m23592a(getContext(), 88.0f);
            layoutParams.height = (int) C6514d.m23592a(getContext(), 148.0f);
        }
        this.f34307a.setLayoutParams(layoutParams);
        this.f34307a.f33624a.setImageResource(C8207R.drawable.dynamic_place_holder);
        return true;
    }

    /* renamed from: p */
    public boolean m38872p(final EMMessage emMessage, final String url, final AttVideo attVideo) {
        if (attVideo == null) {
            return false;
        }
        this.f34308b.setVisibility(0);
        this.f34307a.setType(emMessage.direct() == EMMessage.Direct.SEND ? AutoVideoView.TYPE.TYPE_CHAT_RIGHT : AutoVideoView.TYPE.TYPE_CHAT_LEFT);
        this.f34307a.setAttVideo(attVideo);
        this.f34307a.f33625b.setVisibility(0);
        this.f34307a.f33625b.setImageResource(C8207R.drawable.icon_video_play);
        setOnClickListener(new ViewOnClickListenerC10177a(attVideo));
        if (TextUtils.isEmpty(url)) {
            m38870n(attVideo);
            setTag(null);
            return false;
        }
        String strM98171b = ImageUrlBuilder.m98169l(url).m98180k(attVideo.getVideoWidth()).m98174e(attVideo.getVideoHeight()).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
        String strM4697f = C3030c.m4697f(strM98171b);
        File file = new File(strM4697f);
        if (!TextUtils.isEmpty(strM4697f) && file.isFile()) {
            int[] iArrM106577c = C26097c.m106577c(strM4697f);
            Point pointM38867k = m38867k(new Point(iArrM106577c[0], iArrM106577c[1]));
            ViewGroup.LayoutParams layoutParams = this.f34307a.getLayoutParams();
            layoutParams.width = pointM38867k.x;
            layoutParams.height = pointM38867k.y;
            this.f34307a.setLayoutParams(layoutParams);
            this.f34307a.f33625b.setVisibility(0);
            ComponentCallbacks2C5403c.m17354E(getContext()).mo17582U(C5576h.m18358Y0(AbstractC5467h.f16004d).mo18336x0(C8207R.drawable.dynamic_place_holder).mo18337y(C8207R.drawable.ic_default_chat_image).mo18334w0(pointM38867k.x, pointM38867k.y).mo18308f()).mo17592t().mo17506c(file).m17544j1(new C10178b(url));
        } else if (!TextUtils.isEmpty(url)) {
            m38870n(attVideo);
            setTag(null);
            if (emMessage.status() != EMMessage.Status.INPROGRESS) {
                m38869m(file, strM98171b);
            }
        }
        return true;
    }

    public VideoMessageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: e */
    public void mo23740e(String s11) {
        this.f34307a.f33625b.setVisibility(8);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: g */
    public void mo23742g(String id2, long existLength, long totalLength, long speed) {
        this.f34307a.f33625b.setVisibility(8);
        this.f34307a.f33624a.m38392b(existLength, totalLength);
    }

    /* renamed from: k */
    public final Point m38867k(Point srcPoint) {
        Point point = new Point(srcPoint);
        if (srcPoint.x < srcPoint.y) {
            point.x = (int) C6514d.m23592a(getContext(), 88.0f);
            point.y = (int) C6514d.m23592a(getContext(), 148.0f);
            return point;
        }
        point.x = (int) C6514d.m23592a(getContext(), 148.0f);
        point.y = (int) C6514d.m23592a(getContext(), 88.0f);
        return point;
    }

    /* renamed from: l */
    public final void m38868l(AttVideo attVideo) {
        Intent intent = new Intent(getContext(), (Class<?>) AttachmentVideoActivity.class);
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(29);
        attachment.setAtt_video(attVideo);
        intent.putExtra("videoAttachment", attachment);
        getContext().startActivity(intent);
    }

    /* renamed from: o */
    public final void m38871o(final AttVideo attVideo) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24883z(C8207R.string.comment_no_wifi_message_without_size);
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.continuation, new DialogInterfaceOnClickListenerC10180d(attVideo));
        customerDialog.show();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        this.f34309c = new C17363e(getContext());
        super.onFinishInflate();
        this.f34307a = (AutoVideoView) findViewById(C8207R.id.v_auto_video_message);
        this.f34308b = findViewById(C8207R.id.iv_cover);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: d */
    public void mo23739d(String s11) {
        EventBus.getDefault().post(new C32559k0());
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: j */
    public void mo23745j(String s11, Throwable throwable) {
        EventBus.getDefault().post(new C32559k0());
    }

    /* renamed from: m */
    public void m38869m(final File filePath, String url) {
        ComponentCallbacks2C5403c.m17354E(getContext().getApplicationContext()).mo17592t().load(url).m17544j1(new C10179c(filePath));
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: b */
    public void mo23738b(String s11) {
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: f */
    public void mo23741f(String s11) {
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: h */
    public void mo23743h() {
    }
}
