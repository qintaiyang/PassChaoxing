package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.chat.manager.C8775r3;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import java.text.DecimalFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AutoVideoView extends RelativeLayout {

    /* renamed from: a */
    public AutoVideoCoverView f33624a;

    /* renamed from: b */
    public ImageView f33625b;

    /* renamed from: c */
    public TextView f33626c;

    /* renamed from: d */
    public TextView f33627d;

    /* renamed from: e */
    public TYPE f33628e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum TYPE {
        TYPE_CHAT_LEFT,
        TYPE_CHAT_RIGHT,
        TYPE_NULL
    }

    public AutoVideoView(Context context) {
        this(context, null);
    }

    /* renamed from: c */
    public final void m38395c() {
        setWillNotDraw(false);
        LayoutInflater.from(getContext()).inflate(C8207R.layout.view_auto_video, this);
        this.f33624a = (AutoVideoCoverView) findViewById(C8207R.id.avc_message);
        this.f33625b = (ImageView) findViewById(C8207R.id.iv_play);
        this.f33626c = (TextView) findViewById(C8207R.id.tvBottomLeft);
        this.f33627d = (TextView) findViewById(C8207R.id.tvBottomRight);
    }

    public AutoVideoView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f33628e = TYPE.TYPE_NULL;
        m38395c();
    }

    /* renamed from: a */
    public String m38393a(long bytes) {
        if (bytes == 0) {
            return "";
        }
        double d11 = bytes;
        double d12 = d11 / 1048576.0d;
        if (d12 >= 0.1d) {
            return new DecimalFormat("0.0").format(d12) + "M";
        }
        double d13 = d11 / 1024.0d;
        if (d13 < 0.1d) {
            return bytes + NBSSpanMetricUnit.Byte;
        }
        return new DecimalFormat("0.0").format(d13) + "K";
    }

    /* renamed from: b */
    public final String m38394b(long time) {
        return "";
    }

    public void setAttVideo(AttVideo attVideo) {
        this.f33624a.setVideoInfo(null);
        this.f33626c.setText(m38393a(attVideo.getFileLength()));
        this.f33627d.setText(m38394b(attVideo.getVideoLength()));
    }

    public void setType(TYPE type) {
        this.f33628e = type;
        if (type == TYPE.TYPE_CHAT_LEFT) {
            this.f33626c.setPadding((int) C6514d.m23592a(getContext(), 3.0f), 0, 0, 0);
        } else if (type == TYPE.TYPE_CHAT_RIGHT) {
            this.f33626c.setPadding((int) C6514d.m23592a(getContext(), 3.0f), 0, 0, 0);
        } else {
            this.f33627d.setPadding(0, 0, 0, 0);
        }
    }

    public void setVideoInfo(C8775r3.n videoInfo) {
        this.f33626c.setText(m38393a(videoInfo.m33994d()));
        this.f33627d.setText(m38394b(videoInfo.m34001k()));
        this.f33624a.setVideoInfo(videoInfo);
    }
}
