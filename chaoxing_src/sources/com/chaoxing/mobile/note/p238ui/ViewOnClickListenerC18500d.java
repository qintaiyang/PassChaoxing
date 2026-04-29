package com.chaoxing.mobile.note.p238ui;

import android.R;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.rkcloud.data.AudioSpeakModel;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.note.ui.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ViewOnClickListenerC18500d extends PopupWindow implements View.OnClickListener {

    /* renamed from: f */
    public static final String f66674f = "AudioRoutePopupWindow";

    /* renamed from: a */
    public View f66675a;

    /* renamed from: b */
    public TextView f66676b;

    /* renamed from: c */
    public TextView f66677c;

    /* renamed from: d */
    public TextView f66678d;

    /* renamed from: e */
    public TextView f66679e;

    /* renamed from: a */
    public final void m72585a() {
        this.f66676b = (TextView) this.f66675a.findViewById(C8207R.id.speaker);
        this.f66677c = (TextView) this.f66675a.findViewById(C8207R.id.phone);
        this.f66678d = (TextView) this.f66675a.findViewById(C8207R.id.cancel);
        this.f66679e = (TextView) this.f66675a.findViewById(C8207R.id.bluetooth);
        this.f66676b.setOnClickListener(this);
        this.f66677c.setOnClickListener(this);
        this.f66678d.setOnClickListener(this);
        this.f66679e.setOnClickListener(this);
    }

    public ViewOnClickListenerC18500d(Context context) {
        super(context);
        this.f66675a = LayoutInflater.from(context).inflate(C8207R.layout.pop_audio_route, (ViewGroup) null);
        m72585a();
        setContentView(this.f66675a);
        setFocusable(true);
        setOutsideTouchable(true);
        setWidth(-1);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(context.getResources().getColor(R.color.transparent)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        dismiss();
        if (id2 == C8207R.id.speaker) {
            C6335d.m22919d().m23008u().mo22909i(f66674f, "speaker...");
            LessonOnlineManager.m41729V3().m42068e2(AudioSpeakModel.SPEAKER);
        } else if (id2 == C8207R.id.phone) {
            C6335d.m22919d().m23008u().mo22909i(f66674f, "phone...");
            LessonOnlineManager.m41729V3().m42068e2(AudioSpeakModel.PHONE);
        } else if (id2 == C8207R.id.bluetooth) {
            C6335d.m22919d().m23008u().mo22909i(f66674f, "bluetooth...");
            LessonOnlineManager.m41729V3().m42068e2(AudioSpeakModel.BLUETOOTH);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View anchor) {
        super.showAsDropDown(anchor);
        AudioSpeakModel audioSpeakModelM42247y3 = LessonOnlineManager.m41729V3().m42247y3();
        this.f66676b.setTextColor(anchor.getContext().getResources().getColor(C8207R.color.color_333333));
        this.f66677c.setTextColor(anchor.getContext().getResources().getColor(C8207R.color.color_333333));
        this.f66679e.setTextColor(anchor.getContext().getResources().getColor(C8207R.color.color_333333));
        if (audioSpeakModelM42247y3 == AudioSpeakModel.SPEAKER) {
            this.f66676b.setTextColor(anchor.getContext().getResources().getColor(C8207R.color.blue_0099ff));
        } else if (audioSpeakModelM42247y3 == AudioSpeakModel.PHONE) {
            this.f66677c.setTextColor(anchor.getContext().getResources().getColor(C8207R.color.blue_0099ff));
        } else if (audioSpeakModelM42247y3 == AudioSpeakModel.BLUETOOTH) {
            this.f66679e.setTextColor(anchor.getContext().getResources().getColor(C8207R.color.blue_0099ff));
        }
    }
}
