package com.chaoxing.android.media.audioplayer.p210ui;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.media.audioplayer.Audio;
import com.chaoxing.android.media.audioplayer.p210ui.PlaylistWindow;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PlaylistWindow extends FloatWindow {

    /* renamed from: a */
    public TextView f19676a;

    /* renamed from: b */
    public ImageButton f19677b;

    /* renamed from: c */
    public ImageButton f19678c;

    /* renamed from: d */
    public RecyclerView f19679d;

    /* renamed from: e */
    public C6394c f19680e;

    /* renamed from: f */
    public Button f19681f;

    /* renamed from: g */
    public final List<Audio> f19682g;

    /* renamed from: h */
    public Audio f19683h;

    /* renamed from: i */
    public boolean f19684i;

    /* renamed from: j */
    public boolean f19685j;

    /* renamed from: k */
    public InterfaceC6395d f19686k;

    /* renamed from: l */
    public InterfaceC6393b f19687l;

    /* renamed from: m */
    public final View.OnClickListener f19688m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.PlaylistWindow$a */
    public class ViewOnClickListenerC6392a implements View.OnClickListener {
        public ViewOnClickListenerC6392a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            int id2 = view.getId();
            if (id2 == C6396R.id.btnReverseList) {
                if (PlaylistWindow.this.f19686k != null) {
                    PlaylistWindow.this.f19686k.mo23233b();
                }
            } else if (id2 == C6396R.id.btnLoopMode) {
                if (PlaylistWindow.this.f19686k != null) {
                    PlaylistWindow.this.f19686k.mo23234c();
                }
            } else if (id2 == C6396R.id.btnClose && PlaylistWindow.this.f19686k != null) {
                PlaylistWindow.this.f19686k.mo23232a();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.PlaylistWindow$b */
    public interface InterfaceC6393b {
        /* renamed from: a */
        void mo23230a(@NonNull Audio audio);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.PlaylistWindow$c */
    public class C6394c extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.android.media.audioplayer.ui.PlaylistWindow$c$a */
        public class a extends RecyclerView.ViewHolder {

            /* renamed from: a */
            public TextView f19691a;

            /* renamed from: b */
            public ImageView f19692b;

            /* renamed from: c */
            public TextView f19693c;

            public a(@NonNull View view) {
                super(view);
                this.f19691a = (TextView) view.findViewById(C6396R.id.tvTitle);
                this.f19692b = (ImageView) view.findViewById(C6396R.id.ivBeating);
                this.f19693c = (TextView) view.findViewById(C6396R.id.tvDuration);
            }
        }

        public C6394c() {
        }

        public /* synthetic */ C6394c(PlaylistWindow playlistWindow, ViewOnClickListenerC6392a viewOnClickListenerC6392a) {
            this();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return PlaylistWindow.this.f19682g.size();
        }

        /* renamed from: n */
        public static /* synthetic */ void m23231n(C6394c c6394c, Audio audio, View view) {
            c6394c.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            if (PlaylistWindow.this.f19687l != null) {
                PlaylistWindow.this.f19687l.mo23230a(audio);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
            String durationF;
            NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
            a aVar = (a) viewHolder;
            List list = PlaylistWindow.this.f19682g;
            if (PlaylistWindow.this.f19685j) {
                i11 = (PlaylistWindow.this.f19682g.size() - i11) - 1;
            }
            final Audio audio = (Audio) list.get(i11);
            aVar.f19691a.setText(audio.getTitle());
            aVar.f19692b.setImageResource(C6396R.mipmap.cx_audio_player_ic_beating_2);
            if (PlaylistWindow.this.f19683h != null && Objects.equals(PlaylistWindow.this.f19683h.getId(), audio.getId())) {
                aVar.f19691a.setTextColor(-10830594);
                if (PlaylistWindow.this.f19684i) {
                    aVar.f19692b.setImageResource(C6396R.drawable.cx_audio_player_ic_beating);
                    ((AnimationDrawable) aVar.f19692b.getDrawable()).start();
                }
                aVar.f19692b.setVisibility(0);
            } else {
                aVar.f19691a.setTextColor(-1);
                aVar.f19692b.setVisibility(4);
            }
            if (audio.getDuration() > 0) {
                durationF = C6421w.m23313a(audio.getDuration());
            } else if (audio.getDurationF() != null) {
                durationF = audio.getDurationF();
            } else {
                durationF = null;
            }
            aVar.f19693c.setText(durationF);
            aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.android.media.audioplayer.ui.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlaylistWindow.C6394c.m23231n(this.f19774a, audio, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(C6396R.layout.cx_audio_player_item_playlist, viewGroup, false));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.media.audioplayer.ui.PlaylistWindow$d */
    public interface InterfaceC6395d {
        /* renamed from: a */
        void mo23232a();

        /* renamed from: b */
        void mo23233b();

        /* renamed from: c */
        void mo23234c();
    }

    public PlaylistWindow(@NonNull Context context) {
        this(context, null);
    }

    public PlaylistWindow(@NonNull Context context, @Nullable AttributeSet attributeSet) {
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

    /* renamed from: k */
    public boolean m23226k() {
        return this.f19685j;
    }

    /* renamed from: l */
    public void m23227l(@Nullable Audio audio) {
        this.f19683h = audio;
        this.f19684i = false;
        this.f19680e.notifyDataSetChanged();
    }

    /* renamed from: m */
    public final void m23228m() {
        int size;
        if (this.f19683h != null) {
            size = 0;
            while (size < this.f19682g.size()) {
                if (Objects.equals(this.f19683h.getId(), this.f19682g.get(size).getId())) {
                    break;
                } else {
                    size++;
                }
            }
            size = -1;
        } else {
            size = -1;
        }
        if (size >= 0) {
            if (this.f19685j) {
                size = (this.f19682g.size() - size) - 1;
            }
            this.f19679d.smoothScrollToPosition(size);
        }
    }

    /* renamed from: n */
    public void m23229n(@NonNull List<Audio> list, int i11) {
        this.f19682g.clear();
        this.f19682g.addAll(list);
        this.f19683h = null;
        if (i11 >= 0 && i11 < list.size()) {
            this.f19683h = list.get(i11);
        }
        this.f19680e.notifyDataSetChanged();
        m23228m();
    }

    public void setLoopMode(int i11) {
        if (i11 == 0) {
            this.f19678c.setImageResource(C6396R.mipmap.cx_audio_player_ic_loop_mode_order_19dp);
        } else if (i11 == 2) {
            this.f19678c.setImageResource(C6396R.mipmap.cx_audio_player_ic_loop_mode_random_24dp);
        } else if (i11 == 1) {
            this.f19678c.setImageResource(C6396R.mipmap.cx_audio_player_ic_loop_mode_single_24dp);
        }
    }

    public void setOnAudioCheckedListener(@NonNull InterfaceC6393b interfaceC6393b) {
        this.f19687l = interfaceC6393b;
    }

    public void setPlaying(@Nullable Audio audio) {
        this.f19683h = audio;
        this.f19684i = audio != null;
        this.f19680e.notifyDataSetChanged();
        m23228m();
    }

    public void setReverse(boolean z11) {
        this.f19685j = z11;
        this.f19677b.setImageResource(z11 ? C6396R.mipmap.cx_audio_player_ic_reverse_list_asc_19dp : C6396R.mipmap.cx_audio_player_ic_reverse_list_desc_19dp);
        this.f19680e.notifyDataSetChanged();
        m23228m();
    }

    public void setTitle(@Nullable String str) {
        if (str != null) {
            this.f19676a.setText(str);
        } else {
            this.f19676a.setText(C6396R.string.cx_audio_player_playlist);
        }
    }

    public void setWindowClickListener(@NonNull InterfaceC6395d interfaceC6395d) {
        this.f19686k = interfaceC6395d;
    }

    public PlaylistWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        if (getVisibility() == 0 && keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            setVisibility(8);
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* renamed from: j */
    public void m23225j() {
        View.inflate(getContext(), C6396R.layout.cx_audio_player_window_playlist, this);
        this.f19676a = (TextView) findViewById(C6396R.id.tvTitle);
        ImageButton imageButton = (ImageButton) findViewById(C6396R.id.btnReverseList);
        this.f19677b = imageButton;
        imageButton.setOnClickListener(this.f19688m);
        ImageButton imageButton2 = (ImageButton) findViewById(C6396R.id.btnLoopMode);
        this.f19678c = imageButton2;
        imageButton2.setOnClickListener(this.f19688m);
        this.f19679d = (RecyclerView) findViewById(C6396R.id.rvPlaylist);
        this.f19679d.setLayoutManager(new LinearLayoutManager(getContext()));
        C6394c c6394c = new C6394c(this, null);
        this.f19680e = c6394c;
        this.f19679d.setAdapter(c6394c);
        Button button = (Button) findViewById(C6396R.id.btnClose);
        this.f19681f = button;
        button.setOnClickListener(this.f19688m);
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            setVisibility(8);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public PlaylistWindow(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        this.f19682g = new ArrayList();
        this.f19688m = new ViewOnClickListenerC6392a();
        m23225j();
    }
}
