package com.chaoxing.mobile.note.views;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.AnimationDrawable;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteVoicePlayView extends LinearLayout {

    /* renamed from: a */
    public View.OnClickListener f68197a;

    /* renamed from: b */
    public ImageView f68198b;

    /* renamed from: c */
    public TextView f68199c;

    /* renamed from: d */
    public AnimationDrawable f68200d;

    /* renamed from: e */
    public WindowManager f68201e;

    /* renamed from: f */
    public WindowManager.LayoutParams f68202f;

    /* renamed from: g */
    public boolean f68203g;

    /* renamed from: h */
    public GestureDetector f68204h;

    /* renamed from: i */
    public View f68205i;

    /* renamed from: j */
    public int f68206j;

    /* renamed from: k */
    public GestureDetector.OnGestureListener f68207k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.views.NoteVoicePlayView$a */
    public class C18737a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f68208a;

        /* renamed from: b */
        public int f68209b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            int[] iArr = new int[2];
            NoteVoicePlayView.this.f68205i.getLocationOnScreen(iArr);
            this.f68208a = iArr[0];
            this.f68209b = iArr[1];
            return super.onDown(e11);
        }

        public C18737a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (NoteVoicePlayView.this.f68197a == null) {
                return true;
            }
            NoteVoicePlayView.this.f68197a.onClick(NoteVoicePlayView.this);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            float rawX = e22.getRawX() - e12.getRawX();
            float rawY = (e22.getRawY() - e12.getRawY()) - NoteVoicePlayView.this.f68206j;
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) NoteVoicePlayView.this.f68205i.getLayoutParams();
            layoutParams.x = (int) (this.f68208a + rawX);
            layoutParams.y = (int) (this.f68209b + rawY);
            NoteVoicePlayView.this.f68201e.updateViewLayout(NoteVoicePlayView.this.f68205i, layoutParams);
            return super.onScroll(e12, e22, distanceX, distanceY);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        AnimationDrawable animationDrawable = this.f68200d;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        getWindowVisibleDisplayFrame(new Rect());
        return this.f68204h.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l11) {
        this.f68197a = l11;
    }

    public void setWindowManagerParams(WindowManager.LayoutParams windowManagerParams) {
        this.f68202f = windowManagerParams;
    }

    public NoteVoicePlayView(Context context) {
        super(context);
        this.f68201e = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        this.f68202f = null;
        this.f68203g = false;
        this.f68207k = new C18737a();
        this.f68204h = new GestureDetector(getContext(), this.f68207k);
        this.f68206j = C6515e.m23599d(getContext());
        m74006e(context);
    }

    /* renamed from: e */
    public final void m74006e(Context context) {
        this.f68205i = LayoutInflater.from(context).inflate(C8207R.layout.note_voice_playing_ball, (ViewGroup) this, true);
        this.f68198b = (ImageView) findViewById(C8207R.id.f26737iv);
        this.f68199c = (TextView) findViewById(C8207R.id.tvRead);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }
}
