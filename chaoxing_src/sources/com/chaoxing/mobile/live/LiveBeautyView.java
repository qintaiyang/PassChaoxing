package com.chaoxing.mobile.live;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
class LiveBeautyView extends RelativeLayout {

    /* renamed from: a */
    public SeekBar f58580a;

    /* renamed from: b */
    public SeekBar f58581b;

    /* renamed from: c */
    public SeekBar f58582c;

    /* renamed from: d */
    public SeekBar f58583d;

    /* renamed from: e */
    public LiveBeautyRatio f58584e;

    /* renamed from: f */
    public InterfaceC16404e f58585f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveBeautyView$a */
    public class C16400a implements SeekBar.OnSeekBarChangeListener {
        public C16400a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            LiveBeautyView.this.f58584e.grindRatio = seekBar.getProgress() / 100.0f;
            if (LiveBeautyView.this.f58585f != null) {
                LiveBeautyView.this.f58585f.mo63431a(LiveBeautyView.this.f58584e);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveBeautyView$b */
    public class C16401b implements SeekBar.OnSeekBarChangeListener {
        public C16401b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            LiveBeautyView.this.f58584e.whiteRatio = seekBar.getProgress() / 100.0f;
            if (LiveBeautyView.this.f58585f != null) {
                LiveBeautyView.this.f58585f.mo63431a(LiveBeautyView.this.f58584e);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveBeautyView$c */
    public class C16402c implements SeekBar.OnSeekBarChangeListener {
        public C16402c() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            LiveBeautyView.this.f58584e.ruddyRatio = seekBar.getProgress() / 100.0f;
            if (LiveBeautyView.this.f58585f != null) {
                LiveBeautyView.this.f58585f.mo63431a(LiveBeautyView.this.f58584e);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveBeautyView$d */
    public class C16403d implements SeekBar.OnSeekBarChangeListener {
        public C16403d() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            LiveBeautyView.this.f58584e.specialEffectRatio = seekBar.getProgress() / 100.0f;
            if (LiveBeautyView.this.f58585f != null) {
                LiveBeautyView.this.f58585f.mo63431a(LiveBeautyView.this.f58584e);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveBeautyView$e */
    public interface InterfaceC16404e {
        /* renamed from: a */
        void mo63431a(LiveBeautyRatio liveBeautyRatio);
    }

    public LiveBeautyView(Context context) {
        super(context);
    }

    public LiveBeautyView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    /* renamed from: d */
    public final void m63428d() {
        this.f58580a.setOnSeekBarChangeListener(null);
        this.f58581b.setOnSeekBarChangeListener(null);
        this.f58582c.setOnSeekBarChangeListener(null);
        this.f58583d.setOnSeekBarChangeListener(null);
        this.f58580a.setOnSeekBarChangeListener(new C16400a());
        this.f58581b.setOnSeekBarChangeListener(new C16401b());
        this.f58582c.setOnSeekBarChangeListener(new C16402c());
        this.f58583d.setOnSeekBarChangeListener(new C16403d());
    }

    /* renamed from: e */
    public final void m63429e(LiveBeautyRatio liveBeautyRatio) {
        if (liveBeautyRatio == null) {
            this.f58584e = new LiveBeautyRatio();
        } else {
            this.f58584e = liveBeautyRatio;
        }
        this.f58580a.setProgress((int) (this.f58584e.grindRatio * 100.0f));
        this.f58581b.setProgress((int) (this.f58584e.whiteRatio * 100.0f));
        this.f58582c.setProgress((int) (this.f58584e.ruddyRatio * 100.0f));
        this.f58583d.setProgress((int) (this.f58584e.specialEffectRatio * 100.0f));
    }

    /* renamed from: f */
    public void m63430f(InterfaceC16404e onLiveBeautyListener) {
        this.f58585f = onLiveBeautyListener;
    }

    public LiveBeautyView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    /* renamed from: c */
    public void m63427c(boolean isLandScape, LiveBeautyRatio liveBeautyRatio) {
        int i11;
        Context context = getContext();
        if (isLandScape) {
            i11 = C8207R.layout.view_beauty_landscape;
        } else {
            i11 = C8207R.layout.view_beauty_portrait;
        }
        View.inflate(context, i11, this);
        this.f58580a = (SeekBar) findViewById(C8207R.id.grind_progress);
        this.f58581b = (SeekBar) findViewById(C8207R.id.white_progress);
        this.f58582c = (SeekBar) findViewById(C8207R.id.ruddy_progress);
        this.f58583d = (SeekBar) findViewById(C8207R.id.special_effect_progress);
        m63428d();
        m63429e(liveBeautyRatio);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
