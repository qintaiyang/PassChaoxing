package com.chaoxing.study.screencast.controllerpanel;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.floatwindow.C8161a;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.libraryscreencast.C8175R;
import com.chaoxing.study.screencast.controllerpanel.PlaylistAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MediaPlayerFloatWindow extends FrameLayout {

    /* renamed from: A */
    public PlaylistAdapter.InterfaceC24767b f94102A;

    /* renamed from: a */
    public MediaPanelController f94103a;

    /* renamed from: b */
    public WindowManager f94104b;

    /* renamed from: c */
    public View f94105c;

    /* renamed from: d */
    public ImageButton f94106d;

    /* renamed from: e */
    public ImageButton f94107e;

    /* renamed from: f */
    public ImageButton f94108f;

    /* renamed from: g */
    public ImageButton f94109g;

    /* renamed from: h */
    public ImageButton f94110h;

    /* renamed from: i */
    public ImageButton f94111i;

    /* renamed from: j */
    public TextView f94112j;

    /* renamed from: k */
    public TextView f94113k;

    /* renamed from: l */
    public TextView f94114l;

    /* renamed from: m */
    public TextView f94115m;

    /* renamed from: n */
    public SeekBar f94116n;

    /* renamed from: o */
    public RecyclerView f94117o;

    /* renamed from: p */
    public ImageView f94118p;

    /* renamed from: q */
    public boolean f94119q;

    /* renamed from: r */
    public InterfaceC24778i f94120r;

    /* renamed from: s */
    public InterfaceC24776g f94121s;

    /* renamed from: t */
    public GestureDetector f94122t;

    /* renamed from: u */
    public C8161a f94123u;

    /* renamed from: v */
    public List<MediaData> f94124v;

    /* renamed from: w */
    public PlaylistAdapter f94125w;

    /* renamed from: x */
    public View.OnClickListener f94126x;

    /* renamed from: y */
    public SeekBar.OnSeekBarChangeListener f94127y;

    /* renamed from: z */
    public List<InterfaceC24765e> f94128z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Theme {
        NORMAL,
        SIMPLE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatWindow$a */
    public class ViewOnClickListenerC24761a implements View.OnClickListener {
        public ViewOnClickListenerC24761a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C24777h.m101311c()) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int id2 = view.getId();
            if (id2 == C8175R.id.ib_previous) {
                if (MediaPlayerFloatWindow.this.f94120r != null) {
                    MediaPlayerFloatWindow.this.f94120r.mo101201l0();
                }
            } else if (id2 == C8175R.id.ib_play) {
                if (MediaPlayerFloatWindow.this.f94120r != null) {
                    MediaPlayerFloatWindow.this.f94120r.onPlay();
                }
            } else if (id2 == C8175R.id.ib_next) {
                if (MediaPlayerFloatWindow.this.f94120r != null) {
                    MediaPlayerFloatWindow.this.f94120r.mo101204p();
                }
            } else if (id2 == C8175R.id.ib_close) {
                if (MediaPlayerFloatWindow.this.f94121s != null) {
                    MediaPlayerFloatWindow.this.f94121s.mo101205a(true);
                }
            } else if (id2 == C8175R.id.ib_zoom) {
                if (MediaPlayerFloatWindow.this.f94121s != null) {
                    MediaPlayerFloatWindow.this.f94121s.mo101206b();
                }
            } else if (id2 == C8175R.id.ib_playlist) {
                if (MediaPlayerFloatWindow.this.f94117o.getVisibility() == 0) {
                    MediaPlayerFloatWindow.this.f94117o.setVisibility(8);
                } else {
                    MediaPlayerFloatWindow.this.f94117o.setVisibility(0);
                }
            } else if (id2 == C8175R.id.iv_repeat) {
                MediaPlayerFloatWindow.this.f94103a.m101179H();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatWindow$b */
    public class C24762b implements SeekBar.OnSeekBarChangeListener {
        public C24762b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (z11) {
                MediaPlayerFloatWindow.this.f94119q = true;
            }
            MediaPlayerFloatWindow mediaPlayerFloatWindow = MediaPlayerFloatWindow.this;
            mediaPlayerFloatWindow.m101251z(i11, mediaPlayerFloatWindow.f94116n.getMax());
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (MediaPlayerFloatWindow.this.f94120r != null) {
                MediaPlayerFloatWindow.this.f94120r.mo101203n0(seekBar.getProgress());
            }
            MediaPlayerFloatWindow.this.f94119q = false;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatWindow$c */
    public class C24763c implements InterfaceC33958d {
        public C24763c() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (activityM30980n != null && !activityM30980n.isFinishing()) {
                View currentFocus = activityM30980n.getCurrentFocus();
                if (currentFocus == null) {
                    currentFocus = activityM30980n.getWindow().getDecorView().getRootView();
                }
                if (currentFocus == null) {
                    currentFocus = new View(activityM30980n);
                }
                C24777h.m101310b(currentFocus);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatWindow$d */
    public class C24764d implements PlaylistAdapter.InterfaceC24767b {
        @Override // com.chaoxing.study.screencast.controllerpanel.PlaylistAdapter.InterfaceC24767b
        /* renamed from: b */
        public MediaData mo101253b() {
            return null;
        }

        public C24764d() {
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.PlaylistAdapter.InterfaceC24767b
        /* renamed from: a */
        public int mo101252a() {
            return !MediaPlayerFloatWindow.this.f94103a.m101190q() ? (MediaPlayerFloatWindow.this.f94103a.m101187n().size() - r0) - 1 : MediaPlayerFloatWindow.this.f94103a.m101186l();
        }

        @Override // com.chaoxing.study.screencast.controllerpanel.PlaylistAdapter.InterfaceC24767b
        /* renamed from: c */
        public void mo101254c(MediaData mediaData, int i11) {
            if (!C24777h.m101311c() && MediaPlayerFloatWindow.this.f94120r != null) {
                if (MediaPlayerFloatWindow.this.f94103a.m101190q()) {
                    MediaPlayerFloatWindow.this.f94120r.mo101202m0(i11);
                } else {
                    MediaPlayerFloatWindow.this.f94120r.mo101202m0((MediaPlayerFloatWindow.this.f94103a.m101187n().size() - i11) - 1);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.MediaPlayerFloatWindow$e */
    public interface InterfaceC24765e {
        /* renamed from: a */
        void mo101200a(boolean z11);
    }

    public MediaPlayerFloatWindow(@NonNull Context context) {
        super(context);
        this.f94124v = new ArrayList();
        this.f94126x = new ViewOnClickListenerC24761a();
        this.f94127y = new C24762b();
        this.f94128z = new ArrayList();
        this.f94102A = new C24764d();
        m101236k();
    }

    /* renamed from: A */
    public void m101232A() {
        this.f94116n.setProgress(0);
    }

    /* renamed from: h */
    public void m101233h(InterfaceC24765e interfaceC24765e) {
        if (this.f94128z.contains(interfaceC24765e)) {
            return;
        }
        this.f94128z.add(interfaceC24765e);
    }

    /* renamed from: i */
    public void m101234i() {
        View view = this.f94105c;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.f94105c.setVisibility(8);
    }

    /* renamed from: j */
    public void m101235j() {
        C33968n.m137221b(new C24763c());
    }

    /* renamed from: l */
    public boolean m101237l() {
        return this.f94105c.getVisibility() == 0;
    }

    /* renamed from: m */
    public void m101238m() {
        this.f94125w.notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m101240o(boolean z11) {
        for (InterfaceC24765e interfaceC24765e : this.f94128z) {
            if (interfaceC24765e != null) {
                interfaceC24765e.mo101200a(z11);
            }
        }
    }

    /* renamed from: p */
    public void m101241p(String str, List<MediaData> list) {
        TextView textView = this.f94112j;
        if (str == null) {
            str = "播放列表";
        }
        textView.setText(str);
        this.f94124v.clear();
        this.f94124v.addAll(list);
        this.f94125w.notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m101242q(int i11, int i12) {
        if (this.f94119q) {
            return;
        }
        m101251z(i11, i12);
    }

    /* renamed from: r */
    public void m101243r() {
        C8161a c8161a = this.f94123u;
        if (c8161a != null) {
            c8161a.m31298j();
        }
        this.f94104b.removeView(this);
    }

    public void setItemTitle(String str) {
        this.f94113k.setText(str);
    }

    public void setOperationCallbacks(InterfaceC24776g interfaceC24776g) {
        this.f94121s = interfaceC24776g;
    }

    public void setPlayCallbacks(InterfaceC24778i interfaceC24778i) {
        this.f94120r = interfaceC24778i;
    }

    public void setTitle(String str) {
        this.f94112j.setText(str);
    }

    public void setup(MediaPanelController mediaPanelController) {
        this.f94103a = mediaPanelController;
        this.f94104b = (WindowManager) getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, Build.VERSION.SDK_INT < 26 ? 2002 : 2038, 40, 1);
        layoutParams.gravity = 81;
        this.f94104b.addView(this, layoutParams);
    }

    public void setup2(MediaPanelController mediaPanelController) {
        this.f94103a = mediaPanelController;
        this.f94104b = (WindowManager) getContext().getSystemService("window");
        int width = (int) (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - C6514d.m23592a(getContext(), 30.0f));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(width, -2, Build.VERSION.SDK_INT < 26 ? 2002 : 2038, 40, 1);
        layoutParams.gravity = 51;
        this.f94105c.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f94105c.getMeasuredWidth();
        int measuredHeight = this.f94105c.getMeasuredHeight();
        layoutParams.x = (C6515e.m23597b(C6515e.m23600e(getContext())).getWidth() - width) / 2;
        layoutParams.y = (int) (((C6515e.m23597b(C6515e.m23600e(getContext())).getHeight() - C6515e.m23599d(getContext())) - measuredHeight) - C6514d.m23592a(getContext(), 30.0f));
        this.f94104b.addView(this, layoutParams);
        C8161a c8161a = new C8161a(this.f94104b, this);
        this.f94123u = c8161a;
        c8161a.m31294f();
    }

    /* renamed from: t */
    public void m101245t() {
        View view = this.f94105c;
        if (view == null || view.getVisibility() == 0) {
            return;
        }
        this.f94105c.setVisibility(0);
    }

    /* renamed from: u */
    public void m101246u() {
        this.f94107e.setImageResource(C8175R.drawable.study_screencast_panel_play_white_24dp);
        m101240o(false);
    }

    /* renamed from: v */
    public void m101247v() {
        this.f94107e.setImageResource(C8175R.drawable.study_screencast_panel_pause_white_24dp);
        this.f94106d.setEnabled(true);
        this.f94106d.setImageResource(C8175R.drawable.study_screencast_panel_skip_previous_white_24dp);
        this.f94108f.setEnabled(true);
        this.f94108f.setImageResource(C8175R.drawable.study_screencast_panel_skip_next_white_24dp);
        m101240o(true);
    }

    /* renamed from: w */
    public void m101248w(int i11) {
        if (i11 == 0) {
            this.f94118p.setImageResource(C8175R.drawable.study_screencast_panel_repeat_list_white_24dp);
            C6518a.m23606k(getContext(), "已切换到顺序播放模式").m23623s();
        } else if (i11 == 1) {
            this.f94118p.setImageResource(C8175R.drawable.study_screencast_panel_repeat_one_white_24dp);
            C6518a.m23606k(getContext(), "已切换到单曲循环模式").m23623s();
        } else {
            if (i11 != 2) {
                return;
            }
            this.f94118p.setImageResource(C8175R.drawable.study_screencast_panel_repeat_shuffle_white_24dp);
            C6518a.m23606k(getContext(), "已切换到随机播放模式").m23623s();
        }
    }

    /* renamed from: x */
    public final void m101249x(int i11, int i12) {
        double d11 = i11 == 100 ? i12 : (i11 / 100) * i12;
        this.f94116n.setMax(i12);
        this.f94116n.setSecondaryProgress((int) Math.floor(d11));
    }

    /* renamed from: y */
    public void m101250y(boolean z11) {
        this.f94125w.m101256o(z11);
        this.f94125w.notifyDataSetChanged();
    }

    /* renamed from: z */
    public final void m101251z(int i11, int i12) {
        SeekBar seekBar = this.f94116n;
        if (seekBar == null) {
            return;
        }
        if (i12 < 0) {
            i12 = 0;
        }
        if (i11 > i12) {
            i11 = i12;
        }
        if (i12 == 0) {
            seekBar.setEnabled(false);
        } else {
            seekBar.setEnabled(true);
        }
        this.f94116n.setMax(i12);
        this.f94116n.setProgress(i11);
        long j11 = i11;
        long j12 = i12;
        int iMax = Math.max(TimeFormatter.m31328g(j11), TimeFormatter.m31328g(j12));
        if (iMax < 2) {
            iMax = 2;
        }
        TextView textView = this.f94114l;
        TimeFormatter.Format format = TimeFormatter.Format.TT;
        textView.setText(TimeFormatter.m31327f(j11, format, iMax));
        this.f94115m.setText(TimeFormatter.m31327f(j12, format, iMax));
    }

    /* renamed from: k */
    public void m101236k() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8175R.layout.study_screencast_panel_controller_window, (ViewGroup) this, true);
        this.f94105c = viewInflate;
        ImageButton imageButton = (ImageButton) viewInflate.findViewById(C8175R.id.ib_previous);
        this.f94106d = imageButton;
        imageButton.setOnClickListener(this.f94126x);
        ImageButton imageButton2 = (ImageButton) this.f94105c.findViewById(C8175R.id.ib_play);
        this.f94107e = imageButton2;
        imageButton2.setOnClickListener(this.f94126x);
        ImageButton imageButton3 = (ImageButton) this.f94105c.findViewById(C8175R.id.ib_next);
        this.f94108f = imageButton3;
        imageButton3.setOnClickListener(this.f94126x);
        ImageButton imageButton4 = (ImageButton) this.f94105c.findViewById(C8175R.id.ib_close);
        this.f94109g = imageButton4;
        imageButton4.setOnClickListener(this.f94126x);
        ImageButton imageButton5 = (ImageButton) this.f94105c.findViewById(C8175R.id.ib_zoom);
        this.f94110h = imageButton5;
        imageButton5.setOnClickListener(this.f94126x);
        ImageButton imageButton6 = (ImageButton) this.f94105c.findViewById(C8175R.id.ib_playlist);
        this.f94111i = imageButton6;
        imageButton6.setOnClickListener(this.f94126x);
        this.f94112j = (TextView) this.f94105c.findViewById(C8175R.id.tv_title);
        this.f94113k = (TextView) this.f94105c.findViewById(C8175R.id.tv_item_title);
        this.f94114l = (TextView) this.f94105c.findViewById(C8175R.id.tv_progress);
        this.f94115m = (TextView) this.f94105c.findViewById(C8175R.id.tv_length);
        SeekBar seekBar = (SeekBar) this.f94105c.findViewById(C8175R.id.sb_progress);
        this.f94116n = seekBar;
        seekBar.setOnSeekBarChangeListener(this.f94127y);
        m101251z(0, 0);
        RecyclerView recyclerView = (RecyclerView) this.f94105c.findViewById(C8175R.id.rv_playlist);
        this.f94117o = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        PlaylistAdapter playlistAdapter = new PlaylistAdapter(getContext(), this.f94124v);
        this.f94125w = playlistAdapter;
        playlistAdapter.m101257p(this.f94102A);
        this.f94117o.setAdapter(this.f94125w);
        ImageView imageView = (ImageView) this.f94105c.findViewById(C8175R.id.iv_repeat);
        this.f94118p = imageView;
        imageView.setOnClickListener(this.f94126x);
    }

    /* renamed from: n */
    public void m101239n(int i11, int i12) {
        m101249x(i11, i12);
    }

    /* renamed from: s */
    public void m101244s() {
        m101246u();
        this.f94116n.setProgress(0);
        this.f94116n.setSecondaryProgress(0);
        this.f94116n.setMax(0);
        this.f94106d.setEnabled(false);
        this.f94106d.setImageResource(C8175R.drawable.study_screencast_panel_skip_previous_gray_24dp);
        this.f94108f.setEnabled(false);
        this.f94108f.setImageResource(C8175R.drawable.study_screencast_panel_skip_next_gray_24dp);
        m101240o(false);
    }

    public MediaPlayerFloatWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f94124v = new ArrayList();
        this.f94126x = new ViewOnClickListenerC24761a();
        this.f94127y = new C24762b();
        this.f94128z = new ArrayList();
        this.f94102A = new C24764d();
        m101236k();
    }

    public MediaPlayerFloatWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i11) {
        super(context, attributeSet, i11);
        this.f94124v = new ArrayList();
        this.f94126x = new ViewOnClickListenerC24761a();
        this.f94127y = new C24762b();
        this.f94128z = new ArrayList();
        this.f94102A = new C24764d();
        m101236k();
    }
}
