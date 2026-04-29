package com.chaoxing.video.download;

import android.os.Handler;
import android.os.Message;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.text.DecimalFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.video.download.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24893f implements InterfaceC24892e {

    /* renamed from: n */
    public static final int f94615n = 0;

    /* renamed from: o */
    public static final int f94616o = 1;

    /* renamed from: p */
    public static final int f94617p = 2;

    /* renamed from: q */
    public static final int f94618q = 3;

    /* renamed from: r */
    public static final int f94619r = 4;

    /* renamed from: s */
    public static final int f94620s = 5;

    /* renamed from: a */
    public TextView f94621a;

    /* renamed from: b */
    public ProgressBar f94622b;

    /* renamed from: c */
    public TextView f94623c;

    /* renamed from: d */
    public ImageView f94624d;

    /* renamed from: e */
    public String f94625e;

    /* renamed from: f */
    public String f94626f;

    /* renamed from: g */
    public int f94627g;

    /* renamed from: h */
    public int f94628h;

    /* renamed from: i */
    public int f94629i;

    /* renamed from: j */
    public int f94630j;

    /* renamed from: k */
    public String f94631k;

    /* renamed from: l */
    public String f94632l;

    /* renamed from: m */
    public Handler f94633m = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.video.download.f$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                C24893f.this.mo80222p();
                            }
                        } else {
                            C24893f.this.m101740k();
                        }
                    } else {
                        C24893f.this.mo80219l();
                    }
                } else {
                    C24893f.this.mo80221n();
                }
            } else {
                C24893f.this.mo80220m();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // com.chaoxing.video.download.InterfaceC24892e
    /* renamed from: a */
    public void mo26079a(String videoId, int length) {
        if (length <= 0) {
            length = 0;
        }
        this.f94627g = length;
        this.f94633m.removeMessages(0);
        this.f94633m.sendEmptyMessage(0);
    }

    @Override // com.chaoxing.video.download.InterfaceC24892e
    /* renamed from: e */
    public void mo26083e(String videoId, int exist, int total) {
        if (exist < 0) {
            exist = 0;
        }
        if (total < 0) {
            total = 0;
        }
        this.f94629i = total != 0 ? (int) ((exist * 100) / total) : 0;
        this.f94628h = exist;
        this.f94631k = m101736g(exist);
        this.f94632l = m101736g(total);
        this.f94633m.removeMessages(1);
        this.f94633m.sendEmptyMessage(1);
    }

    @Override // com.chaoxing.video.download.InterfaceC24892e
    /* renamed from: f */
    public void mo26084f(String videoId) {
        this.f94630j = 3;
    }

    /* renamed from: g */
    public static String m101736g(int btyes) {
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");
        String[] strArr = {NBSSpanMetricUnit.Byte, "K", "M", "G", ExifInterface.GPS_DIRECTION_TRUE};
        float f11 = btyes;
        int i11 = 0;
        while (i11 < 4 && f11 >= 1024.0f) {
            f11 /= 1024.0f;
            i11++;
        }
        return decimalFormat.format(f11) + strArr[i11];
    }

    @Override // com.chaoxing.video.download.InterfaceC24892e
    /* renamed from: b */
    public void mo26080b(String videoId) {
        this.f94633m.removeMessages(3);
        this.f94633m.sendEmptyMessage(3);
    }

    @Override // com.chaoxing.video.download.InterfaceC24892e
    /* renamed from: c */
    public void mo26081c(String videoId, Exception e11) {
        this.f94633m.removeMessages(4);
        this.f94633m.sendEmptyMessage(4);
    }

    @Override // com.chaoxing.video.download.InterfaceC24892e
    /* renamed from: d */
    public void mo26082d(String videoId) {
        this.f94633m.removeMessages(5);
        this.f94633m.sendEmptyMessage(5);
    }

    /* renamed from: h */
    public int m101737h() {
        return this.f94630j;
    }

    public int hashCode() {
        return this.f94626f.hashCode();
    }

    /* renamed from: i */
    public String m101738i() {
        return this.f94625e;
    }

    /* renamed from: j */
    public String m101739j() {
        return this.f94626f;
    }

    /* renamed from: k */
    public void m101740k() {
        ProgressBar progressBar = this.f94622b;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
    }

    /* renamed from: l */
    public void mo80219l() {
        this.f94624d.setVisibility(8);
        this.f94630j = 0;
    }

    /* renamed from: n */
    public void mo80221n() {
        int i11 = this.f94630j;
        if (i11 == 1) {
            ProgressBar progressBar = this.f94622b;
            if (progressBar != null) {
                progressBar.setProgress(this.f94629i);
            }
            TextView textView = this.f94623c;
            if (textView != null) {
                textView.setText(String.format("%s/%s", this.f94631k, this.f94632l));
                return;
            }
            return;
        }
        if (i11 == 2) {
            ProgressBar progressBar2 = this.f94622b;
            if (progressBar2 != null) {
                progressBar2.setProgress(this.f94629i);
            }
            TextView textView2 = this.f94623c;
            if (textView2 != null) {
                textView2.setText("已暂停");
            }
        }
    }

    /* renamed from: o */
    public void m101741o(int downloadStatus) {
        this.f94630j = downloadStatus;
    }

    @Override // com.chaoxing.video.download.InterfaceC24892e
    public void onComplete(String videoId) {
        this.f94633m.removeMessages(2);
        this.f94633m.sendEmptyMessage(2);
    }

    /* renamed from: q */
    public void m101742q(String seriesId) {
        this.f94625e = seriesId;
    }

    /* renamed from: r */
    public void m101743r(String videoId) {
        this.f94626f = videoId;
    }

    public C24893f(String seriesId, String videoId) {
        this.f94625e = seriesId;
        this.f94626f = videoId;
    }

    /* renamed from: m */
    public void mo80220m() {
    }

    /* renamed from: p */
    public void mo80222p() {
    }

    /* renamed from: s */
    public void m101744s() {
    }
}
