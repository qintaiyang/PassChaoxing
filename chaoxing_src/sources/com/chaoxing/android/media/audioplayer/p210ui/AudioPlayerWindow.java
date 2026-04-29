package com.chaoxing.android.media.audioplayer.p210ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AudioPlayerWindow extends FloatWindow {

    /* renamed from: a */
    public TextView f19648a;

    /* renamed from: b */
    public ImageButton f19649b;

    /* renamed from: c */
    public Button f19650c;

    /* renamed from: d */
    public TextView f19651d;

    /* renamed from: e */
    public TextView f19652e;

    /* renamed from: f */
    public SeekBar f19653f;

    /* renamed from: g */
    public ImageButton f19654g;

    /* renamed from: h */
    public TextView f19655h;

    /* renamed from: i */
    public ImageButton f19656i;

    /* renamed from: j */
    public ImageButton f19657j;

    /* renamed from: k */
    public ImageButton f19658k;

    /* renamed from: l */
    public ImageButton f19659l;

    /* renamed from: m */
    public InterfaceC6388c f19660m;

    /* renamed from: n */
    public InterfaceC6389d f19661n;

    /* renamed from: o */
    public boolean f19662o;

    /* renamed from: p */
    public final View.OnClickListener f19663p;

    /* renamed from: q */
    public final SeekBar.OnSeekBarChangeListener f19664q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.AudioPlayerWindow$a */
    public class ViewOnClickListenerC6386a implements View.OnClickListener {
        public ViewOnClickListenerC6386a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C6396R.id.tvTitle) {
                if (AudioPlayerWindow.this.f19661n != null) {
                    AudioPlayerWindow.this.f19661n.mo23207j0();
                }
            } else if (id2 == C6396R.id.btnPackUp) {
                if (AudioPlayerWindow.this.f19661n != null) {
                    AudioPlayerWindow.this.f19661n.mo23206i0();
                }
            } else if (id2 == C6396R.id.btnClose) {
                if (AudioPlayerWindow.this.f19661n != null) {
                    AudioPlayerWindow.this.f19661n.mo23205h0();
                }
            } else if (id2 == C6396R.id.btnTimer) {
                if (AudioPlayerWindow.this.f19661n != null) {
                    AudioPlayerWindow.this.f19661n.mo23209l0();
                }
            } else if (id2 == C6396R.id.btnSkipToPrevious) {
                if (AudioPlayerWindow.this.f19660m != null) {
                    AudioPlayerWindow.this.f19660m.mo23203c();
                }
            } else if (id2 == C6396R.id.btnPlay) {
                if (AudioPlayerWindow.this.f19660m != null) {
                    AudioPlayerWindow.this.f19660m.mo23204d();
                }
            } else if (id2 == C6396R.id.btnSkipToNext) {
                if (AudioPlayerWindow.this.f19660m != null) {
                    AudioPlayerWindow.this.f19660m.mo23201a();
                }
            } else if (id2 == C6396R.id.btnPlaylist && AudioPlayerWindow.this.f19661n != null) {
                AudioPlayerWindow.this.f19661n.mo23208k0();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.AudioPlayerWindow$b */
    public class C6387b implements SeekBar.OnSeekBarChangeListener {
        public C6387b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
            if (z11) {
                AudioPlayerWindow.this.setProgressText(i11);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            AudioPlayerWindow.this.f19662o = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            AudioPlayerWindow.this.f19662o = false;
            if (AudioPlayerWindow.this.f19660m != null) {
                AudioPlayerWindow.this.f19660m.mo23202b(seekBar.getProgress());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.AudioPlayerWindow$c */
    public interface InterfaceC6388c {
        /* renamed from: a */
        void mo23201a();

        /* renamed from: b */
        void mo23202b(int i11);

        /* renamed from: c */
        void mo23203c();

        /* renamed from: d */
        void mo23204d();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.AudioPlayerWindow$d */
    public interface InterfaceC6389d {
        /* renamed from: h0 */
        void mo23205h0();

        /* renamed from: i0 */
        void mo23206i0();

        /* renamed from: j0 */
        void mo23207j0();

        /* renamed from: k0 */
        void mo23208k0();

        /* renamed from: l0 */
        void mo23209l0();
    }

    public AudioPlayerWindow(@NonNull Context context) {
        this(context, null);
    }

    public AudioPlayerWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgressText(long j11) {
        String[] strArrM23314b = C6421w.m23314b(j11, this.f19653f.getMax());
        this.f19651d.setText(strArrM23314b[0]);
        this.f19651d.setContentDescription("播放时长" + strArrM23314b[0]);
        this.f19652e.setText(strArrM23314b[1]);
        this.f19652e.setContentDescription("音频时长" + strArrM23314b[1]);
    }

    public long getProgress() {
        return this.f19653f.getProgress();
    }

    /* renamed from: i */
    public void m23200i() {
        this.f19649b.sendAccessibilityEvent(128);
    }

    public void setPlayButton(boolean z11) {
        this.f19657j.setContentDescription(z11 ? "暂停" : "播放");
        this.f19657j.setImageResource(z11 ? C6396R.mipmap.cx_audio_player_ic_pause_white_24dp : C6396R.mipmap.cx_audio_player_ic_play_white_24dp);
    }

    public void setPlayClickListener(@NonNull InterfaceC6388c interfaceC6388c) {
        this.f19660m = interfaceC6388c;
    }

    public void setProgress(long j11) {
        if (this.f19662o) {
            return;
        }
        this.f19653f.setProgress((int) j11);
        setProgressText(j11);
    }

    public void setProgressMax(long j11) {
        this.f19653f.setMax((int) j11);
    }

    public void setSkipToNextEnable(boolean z11) {
        this.f19658k.setEnabled(z11);
    }

    public void setSkipToPreviousEnable(boolean z11) {
        this.f19656i.setEnabled(z11);
    }

    public void setTitle(@Nullable String str) {
        this.f19648a.setText(str);
        TextView textView = this.f19648a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("音频标题");
        if (str == null) {
            str = "";
        }
        sb2.append(str);
        textView.setContentDescription(sb2.toString());
    }

    public void setWindowClickListener(@NonNull InterfaceC6389d interfaceC6389d) {
        this.f19661n = interfaceC6389d;
    }

    public AudioPlayerWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    /* renamed from: h */
    public void m23199h() {
        View.inflate(getContext(), C6396R.layout.cx_audio_player_window_player, this);
        TextView textView = (TextView) findViewById(C6396R.id.tvTitle);
        this.f19648a = textView;
        textView.setOnClickListener(this.f19663p);
        ImageButton imageButton = (ImageButton) findViewById(C6396R.id.btnPackUp);
        this.f19649b = imageButton;
        imageButton.setOnClickListener(this.f19663p);
        Button button = (Button) findViewById(C6396R.id.btnClose);
        this.f19650c = button;
        button.setOnClickListener(this.f19663p);
        this.f19651d = (TextView) findViewById(C6396R.id.tvPlayingTime);
        this.f19652e = (TextView) findViewById(C6396R.id.tvEndTime);
        SeekBar seekBar = (SeekBar) findViewById(C6396R.id.sbProgress);
        this.f19653f = seekBar;
        seekBar.setProgress(0);
        this.f19653f.setMax(0);
        this.f19653f.setOnSeekBarChangeListener(this.f19664q);
        ImageButton imageButton2 = (ImageButton) findViewById(C6396R.id.btnTimer);
        this.f19654g = imageButton2;
        imageButton2.setOnClickListener(this.f19663p);
        TextView textView2 = (TextView) findViewById(C6396R.id.tvTimer);
        this.f19655h = textView2;
        textView2.setVisibility(4);
        ImageButton imageButton3 = (ImageButton) findViewById(C6396R.id.btnSkipToPrevious);
        this.f19656i = imageButton3;
        imageButton3.setOnClickListener(this.f19663p);
        ImageButton imageButton4 = (ImageButton) findViewById(C6396R.id.btnPlay);
        this.f19657j = imageButton4;
        imageButton4.setOnClickListener(this.f19663p);
        ImageButton imageButton5 = (ImageButton) findViewById(C6396R.id.btnSkipToNext);
        this.f19658k = imageButton5;
        imageButton5.setOnClickListener(this.f19663p);
        ImageButton imageButton6 = (ImageButton) findViewById(C6396R.id.btnPlaylist);
        this.f19659l = imageButton6;
        imageButton6.setOnClickListener(this.f19663p);
    }

    public void setTimer(long j11) {
        int i11;
        String strM23313a = C6421w.m23313a(j11);
        this.f19655h.setText(strM23313a);
        this.f19655h.setContentDescription("定时器剩余时长" + strM23313a);
        TextView textView = this.f19655h;
        if (j11 > 0) {
            i11 = 0;
        } else {
            i11 = 4;
        }
        textView.setVisibility(i11);
    }

    public AudioPlayerWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f19663p = new ViewOnClickListenerC6386a();
        this.f19664q = new C6387b();
        m23199h();
    }
}
