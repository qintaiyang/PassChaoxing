package com.chaoxing.study.screencast.controllerpanel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.util.TimeFormatter;
import com.chaoxing.libraryscreencast.C8175R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PlaylistAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public InterfaceC24767b f94133a;

    /* renamed from: b */
    public boolean f94134b;

    /* renamed from: c */
    public Context f94135c;

    /* renamed from: d */
    public List<MediaData> f94136d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.PlaylistAdapter$a */
    public class ViewOnClickListenerC24766a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ MediaData f94137a;

        /* renamed from: b */
        public final /* synthetic */ int f94138b;

        public ViewOnClickListenerC24766a(MediaData mediaData, int i11) {
            this.f94137a = mediaData;
            this.f94138b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (PlaylistAdapter.this.f94133a != null) {
                PlaylistAdapter.this.f94133a.mo101254c(this.f94137a, this.f94138b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.PlaylistAdapter$b */
    public interface InterfaceC24767b {
        /* renamed from: a */
        int mo101252a();

        /* renamed from: b */
        MediaData mo101253b();

        /* renamed from: c */
        void mo101254c(MediaData mediaData, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.screencast.controllerpanel.PlaylistAdapter$c */
    public static class C24768c extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f94140a;

        /* renamed from: b */
        public TextView f94141b;

        public C24768c(View view) {
            super(view);
            this.f94140a = (TextView) view.findViewById(C8175R.id.tv_title);
            this.f94141b = (TextView) view.findViewById(C8175R.id.tv_duration);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<MediaData> list = this.f94136d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m101256o(boolean z11) {
        this.f94134b = z11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C24768c(LayoutInflater.from(this.f94135c).inflate(C8175R.layout.study_screencast_item_playlist, viewGroup, false));
    }

    /* renamed from: p */
    public void m101257p(InterfaceC24767b interfaceC24767b) {
        this.f94133a = interfaceC24767b;
    }

    public PlaylistAdapter(@NonNull Context context, List<MediaData> list) {
        this.f94135c = context;
        this.f94136d = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
        String strM31327f;
        AnimationDrawable animationDrawable;
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C24768c c24768c = (C24768c) viewHolder;
        MediaData mediaData = this.f94136d.get(i11);
        c24768c.f94140a.setText(mediaData.getTitle());
        long duration = mediaData.getDuration();
        if (duration > 0) {
            strM31327f = TimeFormatter.m31327f(duration, TimeFormatter.Format.TT, 2);
        } else {
            strM31327f = "";
        }
        c24768c.f94141b.setText(strM31327f);
        InterfaceC24767b interfaceC24767b = this.f94133a;
        if (interfaceC24767b != null && interfaceC24767b.mo101252a() == i11) {
            c24768c.f94140a.setTextColor(-10830594);
            if (this.f94134b) {
                c24768c.f94140a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8175R.drawable.study_screencast_frame_audio_playing, 0);
                Drawable[] compoundDrawables = c24768c.f94140a.getCompoundDrawables();
                if (compoundDrawables != null && compoundDrawables.length == 4 && (animationDrawable = (AnimationDrawable) compoundDrawables[2]) != null) {
                    animationDrawable.start();
                }
            } else {
                c24768c.f94140a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8175R.drawable.study_screencast_frame_audio_playing_2, 0);
            }
            c24768c.f94141b.setTextColor(-10830594);
        } else {
            c24768c.f94140a.setTextColor(-1710619);
            c24768c.f94140a.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            c24768c.f94141b.setTextColor(-1710619);
        }
        c24768c.itemView.setOnClickListener(new ViewOnClickListenerC24766a(mediaData, i11));
    }
}
