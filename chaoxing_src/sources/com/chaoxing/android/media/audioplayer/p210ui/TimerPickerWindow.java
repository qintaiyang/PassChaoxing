package com.chaoxing.android.media.audioplayer.p210ui;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.media.audioplayer.p210ui.TimerPickerWindow;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TimerPickerWindow extends FloatWindow {

    /* renamed from: i */
    public static final long f19695i = 60000;

    /* renamed from: j */
    public static final long[][] f19696j = {new long[]{0, C6396R.string.cx_audio_player_timer_length_turn_off}, new long[]{600000, C6396R.string.cx_audio_player_timer_length_10min}, new long[]{1200000, C6396R.string.cx_audio_player_timer_length_20min}, new long[]{1800000, C6396R.string.cx_audio_player_timer_length_30min}, new long[]{3600000, C6396R.string.cx_audio_player_timer_length_60min}};

    /* renamed from: a */
    public RecyclerView f19697a;

    /* renamed from: b */
    public C6398b f19698b;

    /* renamed from: c */
    public Button f19699c;

    /* renamed from: d */
    public Button f19700d;

    /* renamed from: e */
    public long f19701e;

    /* renamed from: f */
    public InterfaceC6399c f19702f;

    /* renamed from: g */
    public long f19703g;

    /* renamed from: h */
    public final View.OnClickListener f19704h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.TimerPickerWindow$a */
    public class ViewOnClickListenerC6397a implements View.OnClickListener {
        public ViewOnClickListenerC6397a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C6396R.id.btnCancel) {
                if (TimerPickerWindow.this.f19702f != null) {
                    TimerPickerWindow.this.f19702f.mo23245b();
                }
            } else if (id2 == C6396R.id.btnOk && TimerPickerWindow.this.f19702f != null) {
                TimerPickerWindow.this.f19702f.mo23244a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.TimerPickerWindow$b */
    public class C6398b extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.media.audioplayer.ui.TimerPickerWindow$b$a */
        public class a extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f19707a;

            /* renamed from: b */
            public RadioButton f19708b;

            public a(@NonNull View view) {
                super(view);
                this.f19707a = (TextView) view.findViewById(C6396R.id.tvTimeLength);
                this.f19708b = (RadioButton) view.findViewById(C6396R.id.rbCheck);
            }
        }

        public C6398b() {
        }

        public /* synthetic */ C6398b(TimerPickerWindow timerPickerWindow, ViewOnClickListenerC6397a viewOnClickListenerC6397a) {
            this();
        }

        /* renamed from: n */
        public static /* synthetic */ void m23243n(C6398b c6398b, long j11, View view) {
            c6398b.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            TimerPickerWindow.this.f19703g = j11;
            TimerPickerWindow.this.f19698b.notifyDataSetChanged();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return TimerPickerWindow.f19696j.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            a aVar = (a) viewHolder;
            boolean z11 = true;
            aVar.f19707a.setText((int) TimerPickerWindow.f19696j[i11][1]);
            final long j11 = TimerPickerWindow.f19696j[i11][0];
            RadioButton radioButton = aVar.f19708b;
            if (TimerPickerWindow.this.f19703g != j11) {
                z11 = false;
            }
            radioButton.setChecked(z11);
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.media.audioplayer.ui.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TimerPickerWindow.C6398b.m23243n(this.f19776a, j11, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C6396R.layout.cx_audio_player_item_timer_picker, viewGroup, false));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.TimerPickerWindow$c */
    public interface InterfaceC6399c {
        /* renamed from: a */
        void mo23244a();

        /* renamed from: b */
        void mo23245b();
    }

    public TimerPickerWindow(@NonNull Context context) {
        this(context, null);
    }

    public TimerPickerWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.android.media.audioplayer.p210ui.FloatWindow
    /* renamed from: a */
    public void mo23211a() {
        int i11 = Build.VERSION.SDK_INT >= 26 ? 2038 : 2002;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        layoutParams.type = i11;
        layoutParams.flags = 40;
        layoutParams.format = 1;
        layoutParams.gravity = 81;
        ((WindowManager) getContext().getSystemService("window")).addView(this, layoutParams);
    }

    public long getTimeLength() {
        return this.f19701e;
    }

    /* renamed from: i */
    public void m23240i() {
        this.f19703g = this.f19701e;
        this.f19698b.notifyDataSetChanged();
    }

    /* renamed from: k */
    public void m23242k() {
        this.f19701e = this.f19703g;
        this.f19698b.notifyDataSetChanged();
    }

    public void setWindowClickListener(InterfaceC6399c interfaceC6399c) {
        this.f19702f = interfaceC6399c;
    }

    public TimerPickerWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (getVisibility() == 0 && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            setVisibility(8);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: j */
    public void m23241j() {
        View.inflate(getContext(), C6396R.layout.cx_audio_player_window_timer_picker, this);
        this.f19697a = (RecyclerView) findViewById(C6396R.id.rvTime);
        this.f19697a.setLayoutManager(new LinearLayoutManager(getContext()));
        C6398b c6398b = new C6398b(this, null);
        this.f19698b = c6398b;
        this.f19697a.setAdapter(c6398b);
        Button button = (Button) findViewById(C6396R.id.btnCancel);
        this.f19699c = button;
        button.setOnClickListener(this.f19704h);
        Button button2 = (Button) findViewById(C6396R.id.btnOk);
        this.f19700d = button2;
        button2.setOnClickListener(this.f19704h);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            setVisibility(8);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public TimerPickerWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        long j11 = f19696j[0][0];
        this.f19701e = j11;
        this.f19703g = j11;
        this.f19704h = new ViewOnClickListenerC6397a();
        m23241j();
    }
}
