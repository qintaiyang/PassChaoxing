package com.chaoxing.mobile.upload;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.download.InterfaceC6842a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.upload.C22721c;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.text.DecimalFormat;
import p524dt.C32654b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class UploadView extends LinearLayout implements View.OnClickListener, InterfaceC6842a, C22721c.b {

    /* renamed from: o */
    public static final int f83961o = 0;

    /* renamed from: p */
    public static final int f83962p = 1;

    /* renamed from: q */
    public static final int f83963q = 2;

    /* renamed from: r */
    public static final int f83964r = 3;

    /* renamed from: s */
    public static final int f83965s = 4;

    /* renamed from: t */
    public static final int f83966t = 5;

    /* renamed from: u */
    public static final int f83967u = 6;

    /* renamed from: v */
    public static final int f83968v = 7;

    /* renamed from: w */
    public static final int f83969w = 8;

    /* renamed from: a */
    public C22721c.a f83971a;

    /* renamed from: b */
    public Context f83972b;

    /* renamed from: c */
    public UploadFileInfo f83973c;

    /* renamed from: d */
    public int f83974d;

    /* renamed from: e */
    public String f83975e;

    /* renamed from: f */
    public ProgressBar f83976f;

    /* renamed from: g */
    public TextView f83977g;

    /* renamed from: h */
    public Button f83978h;

    /* renamed from: i */
    public LayoutInflater f83979i;

    /* renamed from: j */
    public TextView f83980j;

    /* renamed from: k */
    public final String f83981k;

    /* renamed from: l */
    public long f83982l;

    /* renamed from: m */
    public Handler f83983m;

    /* renamed from: n */
    public static final DecimalFormat f83960n = new DecimalFormat("#.#");

    /* renamed from: x */
    public static final DecimalFormat f83970x = new DecimalFormat("#,##0.00");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.upload.UploadView$a */
    public class HandlerC22718a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC22718a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            switch (msg.what) {
                case 1:
                    UploadView.this.f83983m.removeMessages(1);
                    UploadView.this.f83980j.setVisibility(0);
                    UploadView.this.f83980j.setText(UploadView.this.f83975e + "(" + String.format("%d%%", Integer.valueOf(UploadView.this.f83974d)) + ")");
                    UploadView.this.f83976f.setProgress(UploadView.this.f83974d);
                    break;
                case 2:
                    UploadView.this.f83971a.mo91023Q3(UploadView.this.f83973c);
                    break;
                case 3:
                    UploadView.this.f83980j.setVisibility(0);
                    UploadView.this.f83980j.setText(String.format("%d%%", Integer.valueOf(UploadView.this.f83974d)));
                    UploadView.this.f83976f.setProgress(UploadView.this.f83974d);
                    break;
                case 4:
                    C6335d.m22919d().mo22909i(UploadView.this.f83981k, "resume download");
                    UploadView.this.f83980j.setText(String.format("%d%%", Integer.valueOf(UploadView.this.f83974d)));
                    UploadView.this.f83976f.setProgress(UploadView.this.f83974d);
                    UploadView.this.f83980j.setVisibility(0);
                    break;
                case 5:
                    UploadView.this.f83971a.mo91022E1(UploadView.this.f83973c);
                    break;
                case 6:
                    UploadView.this.f83980j.setText("等待");
                    break;
                case 7:
                    UploadView.this.f83980j.setVisibility(0);
                    UploadView.this.f83980j.setText("上传出错");
                    UploadView.this.f83971a.mo91022E1(UploadView.this.f83973c);
                    break;
                case 8:
                    UploadView.this.f83980j.setText(String.format("%d%%", Integer.valueOf(UploadView.this.f83974d)));
                    UploadView.this.f83976f.setProgress(UploadView.this.f83974d);
                    UploadView.this.f83980j.setVisibility(0);
                    break;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public UploadView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f83972b = null;
        this.f83974d = 0;
        this.f83981k = UploadView.class.getSimpleName();
        this.f83983m = new HandlerC22718a();
    }

    /* renamed from: t */
    public void m91048t() {
        this.f83973c = null;
        this.f83974d = 0;
    }

    @Override // com.chaoxing.mobile.upload.C22721c.b
    /* renamed from: a */
    public void mo91044a() {
        UploadFileInfo uploadFileInfo = this.f83973c;
        if (uploadFileInfo != null) {
            C32654b.m132774s(uploadFileInfo.getUpid(), this);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: b */
    public void mo23738b(String id2) {
        if (id2.equals(this.f83973c.getUpid())) {
            this.f83983m.sendEmptyMessage(5);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: d */
    public void mo23739d(String id2) {
        if (id2.equals(this.f83973c.getUpid())) {
            this.f83983m.sendEmptyMessage(2);
            this.f83983m.removeMessages(1);
            this.f83983m.removeMessages(3);
            this.f83983m.removeMessages(4);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: e */
    public void mo23740e(String id2) {
        this.f83983m.sendEmptyMessage(0);
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: f */
    public void mo23741f(String id2) {
        if (id2.equals(this.f83973c.getUpid())) {
            this.f83983m.sendEmptyMessage(6);
        }
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: g */
    public void mo23742g(String id2, long existLength, long totalLength, long speed) {
        if (id2.equals(this.f83973c.getUpid())) {
            this.f83982l = totalLength;
            this.f83974d = totalLength == 0 ? 0 : (int) ((100 * existLength) / totalLength);
            this.f83975e = m91050v((int) existLength, (int) totalLength);
            this.f83983m.sendEmptyMessage(1);
        }
    }

    public UploadFileInfo getBook() {
        return this.f83973c;
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: i */
    public boolean mo23744i(String id2, Context context, long existLength, long totalLength) {
        this.f83982l = totalLength;
        this.f83974d = totalLength == 0 ? 0 : (int) ((existLength * 100) / totalLength);
        this.f83983m.sendEmptyMessage(8);
        return false;
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: j */
    public void mo23745j(String id2, Throwable error) {
        if (id2.equals(this.f83973c.getUpid())) {
            this.f83983m.sendEmptyMessage(7);
        }
    }

    /* renamed from: r */
    public String m91046r(int btyes) {
        String[] strArr = {NBSSpanMetricUnit.Byte, "K", "M", "G", ExifInterface.GPS_DIRECTION_TRUE};
        float f11 = btyes;
        int i11 = 0;
        while (i11 < 4 && f11 >= 1024.0f) {
            f11 /= 1024.0f;
            i11++;
        }
        return f83970x.format(f11) + strArr[i11];
    }

    /* renamed from: s */
    public void m91047s(UploadFileInfo book) {
        this.f83977g.setText(book.getTitle());
    }

    public void setBook(UploadFileInfo book) {
        this.f83973c = book;
    }

    public void setEventAdapter(C22721c.a eventAdapter) {
        this.f83971a = eventAdapter;
    }

    /* renamed from: u */
    public String m91049u(long bytes) {
        long j11 = bytes / 1024;
        if (j11 <= 0) {
            return "" + bytes + "b";
        }
        long j12 = bytes / 1048576;
        if (j12 > 0) {
            return "" + j12 + C3734b.f7400h + (((bytes % 1048576) * 10) / 1048576) + "M";
        }
        return "" + j11 + C3734b.f7400h + (((bytes % 1024) * 10) / 1024) + "k";
    }

    /* renamed from: v */
    public String m91050v(int exsitBytes, int totalBytes) {
        return m91046r(exsitBytes) + "/" + m91046r(totalBytes);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C22721c.a aVar = this.f83971a;
        if (aVar != null) {
            aVar.mo91021D1(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnCanceUpload) {
            this.f83971a.mo91025Y3(this.f83973c);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C22721c.a aVar = this.f83971a;
        if (aVar != null) {
            aVar.mo91026t1(this);
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f83977g = (TextView) findViewById(C8207R.id.tvUploadtitle);
        this.f83980j = (TextView) findViewById(C8207R.id.tvLoadSize);
        this.f83976f = (ProgressBar) findViewById(C8207R.id.uploadProgressBar);
        Button button = (Button) findViewById(C8207R.id.btnCanceUpload);
        this.f83978h = button;
        button.setOnClickListener(this);
    }

    public UploadView(Context context) {
        this(context, null);
    }

    @Override // com.chaoxing.mobile.upload.C22721c.b
    /* renamed from: c */
    public void mo91045c() {
    }

    public ViewGroup getProcessContainer() {
        return this;
    }

    @Override // com.chaoxing.download.InterfaceC6842a
    /* renamed from: h */
    public void mo23743h() {
    }
}
