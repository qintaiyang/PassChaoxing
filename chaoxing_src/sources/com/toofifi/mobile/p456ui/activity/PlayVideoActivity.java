package com.toofifi.mobile.p456ui.activity;

import a30.ApplicationC0064a;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.BaseActivity;
import com.toofifi.mobile.component.net.C30539l;
import com.toofifi.mobile.component.net.UdpService;
import com.toofifi.mobile.utils.C30685a;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import t20.C40141l;
import u20.C40421a;
import u20.C40423c;
import u20.C40425e;
import u20.C40428h;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PlayVideoActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: K */
    public static final String f117002K = "PlayVideoActivity";

    /* renamed from: A */
    public TextView f117003A;

    /* renamed from: B */
    public TextView f117004B;

    /* renamed from: C */
    public SimpleDateFormat f117005C = new SimpleDateFormat("HH:mm:ss");

    /* renamed from: D */
    public int f117006D;

    /* renamed from: E */
    public int f117007E;

    /* renamed from: F */
    public int f117008F;

    /* renamed from: G */
    public int f117009G;

    /* renamed from: H */
    public int f117010H;

    /* renamed from: I */
    public boolean f117011I;

    /* renamed from: J */
    public boolean f117012J;

    /* renamed from: o */
    public ImageView f117013o;

    /* renamed from: p */
    public TextView f117014p;

    /* renamed from: q */
    public ImageView f117015q;

    /* renamed from: r */
    public TextView f117016r;

    /* renamed from: s */
    public TextView f117017s;

    /* renamed from: t */
    public TextView f117018t;

    /* renamed from: u */
    public ImageView f117019u;

    /* renamed from: v */
    public ImageView f117020v;

    /* renamed from: w */
    public ImageView f117021w;

    /* renamed from: x */
    public LinearLayout f117022x;

    /* renamed from: y */
    public SeekBar f117023y;

    /* renamed from: z */
    public String f117024z;

    /* renamed from: G5 */
    private void m124284G5(boolean z11) {
        boolean z12;
        if (!this.f117011I ? z11 : !z11) {
            this.f117019u.setImageResource(C30454R.drawable.icon_video_stop);
            this.f117017s.setText(C30454R.string.video_playing);
            z12 = false;
        } else {
            this.f117019u.setImageResource(C30454R.drawable.icon_video_play);
            this.f117017s.setText(C30454R.string.video_pause);
            z12 = true;
        }
        this.f117011I = z12;
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: a5 */
    public void mo123575a5(Message message, int i11) {
        super.mo123575a5(message, i11);
        if (i11 != 4098) {
            if (i11 != 4107) {
                switch (i11) {
                    case InterfaceC40426f.f147465Q /* 4297 */:
                        synchronized (C40421a.m164298a()) {
                            String str = f117002K;
                            C30685a.m124438h(str, str + " handleMessages() case What.START_MOVIE");
                            C40421a.m164298a().m164299b(1);
                            C40421a.m164298a().notify();
                        }
                        return;
                    case InterfaceC40426f.f147467R /* 4298 */:
                        C30539l c30539lM123859a = C30539l.m123859a();
                        StringBuilder sb2 = new StringBuilder();
                        String str2 = f117002K;
                        sb2.append(str2);
                        sb2.append(" case What.STOP_MOVIE");
                        c30539lM123859a.m123861c(sb2.toString());
                        C40428h.f147603o.m163124a();
                        finish();
                        synchronized (C40423c.m164300a()) {
                            C30685a.m124438h(str2, str2 + " handleMessages() case What.STOP_MOVIE");
                            C40423c.m164300a().m164301b(1);
                            C40423c.m164300a().notify();
                        }
                        return;
                    case InterfaceC40426f.f147469S /* 4299 */:
                    case InterfaceC40426f.f147471T /* 4300 */:
                        m124284G5(((Boolean) message.obj).booleanValue());
                        return;
                    case InterfaceC40426f.f147473U /* 4301 */:
                        C30539l.m123859a().m123861c(f117002K + " case What.VIDEONAME_TOO_LONG");
                        m123591x5(C30454R.string.video_name_too_long);
                        return;
                    default:
                        return;
                }
            }
            int iIntValue = ((Integer) message.obj).intValue();
            this.f117009G = iIntValue;
            C40428h.f147603o.f146331d = iIntValue;
            if (!this.f117012J) {
                this.f117023y.setProgress(iIntValue);
                return;
            }
            return;
        }
        C30539l c30539lM123859a2 = C30539l.m123859a();
        StringBuilder sb3 = new StringBuilder();
        String str3 = f117002K;
        sb3.append(str3);
        sb3.append(" case What.REQUEST_TIMEOUT");
        c30539lM123859a2.m123861c(sb3.toString());
        m123591x5(C30454R.string.request_timeout);
        finish();
        synchronized (C40425e.m164302a()) {
            C30685a.m124438h(str3, str3 + " handleMessages() case What.REQUEST_TIMEOUT");
            C40425e.m164302a().m164303b(1);
            C40425e.m164302a().notify();
        }
    }

    @Override // com.toofifi.mobile.base.BaseActivity
    /* renamed from: b5 */
    public void mo123576b5() throws IOException {
        m123573W4();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws IOException {
        StringBuilder sb2;
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C30454R.id.back_imageView) {
            C30685a.m124434d("back_imageView");
            finish();
        } else if (id2 == C30454R.id.video_control_imageView) {
            C30685a.m124434d("video_control_imageView");
            if (this.f117011I) {
                this.f117019u.setImageResource(C30454R.drawable.icon_video_stop_press);
                ApplicationC0064a.m247b().f216a.m123770S0();
            } else {
                this.f117019u.setImageResource(C30454R.drawable.icon_video_play_press);
                ApplicationC0064a.m247b().f216a.m123758L0();
            }
        } else if (id2 == C30454R.id.video_volumeDecrease_imageView) {
            C30685a.m124436f("volume_debug", "vol -");
            ApplicationC0064a.m247b().f216a.m123783c1();
        } else if (id2 == C30454R.id.video_volumeIncrease_imageView) {
            C30685a.m124436f("volume_debug", "vol +");
            ApplicationC0064a.m247b().f216a.m123747F0(0);
        } else if (id2 == C30454R.id.video_exit_textView) {
            C30685a.m124434d("video_exit_textView");
            if (this.f117018t.getText().equals(getText(C30454R.string.stop_play))) {
                ApplicationC0064a.m247b().f216a.m123777X0();
            } else if (this.f117018t.getText().equals(getText(C30454R.string.start_play))) {
                boolean zM123863e = C30539l.m123859a().m123863e(this.f117024z);
                if (!zM123863e) {
                    sb2 = new StringBuilder();
                    sb2.append("serverStartedSuccess=");
                    sb2.append(zM123863e);
                    C30685a.m124438h(sb2.toString(), new Object[0]);
                } else {
                    sb2 = new StringBuilder();
                    sb2.append("serverStartedSuccess=");
                    sb2.append(zM123863e);
                    C30685a.m124438h(sb2.toString(), new Object[0]);
                    if (C40428h.m164331p() > 0) {
                        int i11 = this.f117008F;
                        if (i11 == UdpService.EnumMovieType.video.value) {
                            ApplicationC0064a.m247b().f216a.m123774U0(C40428h.f147602n, this.f117016r.getText().toString());
                        } else if (i11 == UdpService.EnumMovieType.music.value) {
                            ApplicationC0064a.m247b().f216a.m123753I0(C40428h.f147602n, this.f117016r.getText().toString());
                        }
                    } else {
                        m123591x5(C30454R.string.device_unsearched);
                    }
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C30454R.layout.activity_video);
        this.f117005C.setTimeZone(TimeZone.getTimeZone("GMT+0"));
        this.f117013o = (ImageView) findViewById(C30454R.id.back_imageView);
        this.f117015q = (ImageView) findViewById(C30454R.id.setting_imageView);
        this.f117014p = (TextView) findViewById(C30454R.id.title_textView);
        this.f117015q.setVisibility(4);
        this.f117016r = (TextView) findViewById(C30454R.id.video_name_textView);
        this.f117017s = (TextView) findViewById(C30454R.id.video_state_textView);
        this.f117018t = (TextView) findViewById(C30454R.id.video_exit_textView);
        this.f117019u = (ImageView) findViewById(C30454R.id.video_control_imageView);
        this.f117020v = (ImageView) findViewById(C30454R.id.video_volumeDecrease_imageView);
        this.f117021w = (ImageView) findViewById(C30454R.id.video_volumeIncrease_imageView);
        LinearLayout linearLayout = (LinearLayout) findViewById(C30454R.id.video_seekBar_layout);
        this.f117022x = linearLayout;
        this.f117023y = (SeekBar) linearLayout.findViewById(C30454R.id.seekBar);
        this.f117003A = (TextView) this.f117022x.findViewById(C30454R.id.seekBar_duration_textView);
        this.f117004B = (TextView) this.f117022x.findViewById(C30454R.id.seekBar_currentPosition_textView);
        this.f117013o.setOnClickListener(this);
        this.f117019u.setOnClickListener(this);
        this.f117020v.setOnClickListener(this);
        this.f117021w.setOnClickListener(this);
        this.f117018t.setOnClickListener(this);
        this.f117023y.setOnSeekBarChangeListener(new C30661o(this));
        this.f117005C.setTimeZone(TimeZone.getTimeZone("GMT+0"));
        this.f117014p.setText(C40428h.f147603o.f146328a);
        this.f117016r.setText(C40428h.f147603o.f146329b);
        C40141l c40141l = C40428h.f147603o;
        int i11 = c40141l.f146331d;
        this.f117009G = i11;
        this.f117010H = c40141l.f146332e;
        this.f117024z = c40141l.f146330c;
        this.f117008F = c40141l.f146335h;
        this.f117004B.setText(this.f117005C.format(Integer.valueOf(i11)));
        this.f117003A.setText(this.f117005C.format(Integer.valueOf(this.f117010H)));
        this.f117023y.setProgress(this.f117009G);
        this.f117023y.setMax(this.f117010H);
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        super.onDestroy();
        C30685a.m124432b();
    }

    @Override // com.toofifi.mobile.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        synchronized (C40421a.m164298a()) {
            String str = f117002K;
            C30685a.m124438h(str, str + " onResume()");
            C40421a.m164298a().m164299b(1);
            C40421a.m164298a().notify();
        }
    }
}
