package com.chaoxing.record.view;

import android.content.Context;
import android.graphics.Rect;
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
import com.chaoxing.libhtmleditor.C7662R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class CreateNewNoteFloatView extends LinearLayout {

    /* renamed from: a */
    public View.OnClickListener f90039a;

    /* renamed from: b */
    public ImageView f90040b;

    /* renamed from: c */
    public TextView f90041c;

    /* renamed from: d */
    public WindowManager f90042d;

    /* renamed from: e */
    public GestureDetector f90043e;

    /* renamed from: f */
    public View f90044f;

    /* renamed from: g */
    public int f90045g;

    /* renamed from: h */
    public boolean f90046h;

    /* renamed from: i */
    public GestureDetector.OnGestureListener f90047i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.view.CreateNewNoteFloatView$a */
    public class C23928a extends GestureDetector.SimpleOnGestureListener {

        /* renamed from: a */
        public int f90048a;

        /* renamed from: b */
        public int f90049b;

        public C23928a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (CreateNewNoteFloatView.this.f90046h) {
                int[] iArr = new int[2];
                CreateNewNoteFloatView.this.f90044f.getLocationOnScreen(iArr);
                this.f90048a = iArr[0];
                this.f90049b = iArr[1];
            }
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f11, float f12) {
            if (CreateNewNoteFloatView.this.f90046h) {
                float rawX = motionEvent2.getRawX() - motionEvent.getRawX();
                float rawY = (motionEvent2.getRawY() - motionEvent.getRawY()) - CreateNewNoteFloatView.this.f90045g;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) CreateNewNoteFloatView.this.f90044f.getLayoutParams();
                layoutParams.x = (int) (this.f90048a + rawX);
                layoutParams.y = (int) (this.f90049b + rawY);
                CreateNewNoteFloatView.this.f90042d.updateViewLayout(CreateNewNoteFloatView.this.f90044f, layoutParams);
            }
            return super.onScroll(motionEvent, motionEvent2, f11, f12);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (CreateNewNoteFloatView.this.f90039a == null) {
                return true;
            }
            CreateNewNoteFloatView.this.f90039a.onClick(CreateNewNoteFloatView.this);
            return true;
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        getWindowVisibleDisplayFrame(new Rect());
        return this.f90043e.onTouchEvent(motionEvent);
    }

    public void setCanMove(boolean z11) {
        this.f90046h = z11;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f90039a = onClickListener;
    }

    public CreateNewNoteFloatView(Context context) {
        super(context);
        this.f90042d = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        this.f90046h = true;
        this.f90047i = new C23928a();
        this.f90043e = new GestureDetector(getContext(), this.f90047i);
        this.f90045g = C6515e.m23599d(getContext());
        m97615f(context);
    }

    /* renamed from: f */
    public final void m97615f(Context context) {
        this.f90044f = LayoutInflater.from(context).inflate(C7662R.layout.create_new_note_ball, (ViewGroup) this, true);
        this.f90040b = (ImageView) findViewById(C7662R.id.f24861iv);
        this.f90041c = (TextView) findViewById(C7662R.id.tvTime);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }
}
