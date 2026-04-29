package com.chaoxing.reader.pdz.booknote.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.reader.C23502R;
import p1131yq.C41754a;
import p1165zq.InterfaceC41968a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteMenuView extends RelativeLayout {

    /* renamed from: h */
    public static final int f89207h = 0;

    /* renamed from: i */
    public static final int f89208i = 1;

    /* renamed from: j */
    public static final int f89209j = 2;

    /* renamed from: k */
    public static final int f89210k = 3;

    /* renamed from: a */
    public Context f89211a;

    /* renamed from: b */
    public ImageView[] f89212b;

    /* renamed from: c */
    public LinearLayout f89213c;

    /* renamed from: d */
    public View f89214d;

    /* renamed from: e */
    public RelativeLayout f89215e;

    /* renamed from: f */
    public InterfaceC41968a f89216f;

    /* renamed from: g */
    public InterfaceC23814b f89217g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteMenuView$a */
    public class C23813a implements InterfaceC23814b {
        public C23813a() {
        }

        @Override // com.chaoxing.reader.pdz.booknote.widget.NoteMenuView.InterfaceC23814b
        /* renamed from: a */
        public void mo96515a(int color) {
            if (NoteMenuView.this.f89216f != null) {
                NoteMenuView.this.f89216f.mo167802i(new C41754a(color));
                NoteMenuView.this.f89216f.refresh();
                NoteMenuView.this.f89216f.mo167796c();
            }
        }

        @Override // com.chaoxing.reader.pdz.booknote.widget.NoteMenuView.InterfaceC23814b
        /* renamed from: b */
        public void mo96516b(String text) {
            if (NoteMenuView.this.f89216f != null) {
                NoteMenuView.this.f89216f.setContent(text);
                NoteMenuView.this.f89216f.refresh();
                NoteMenuView.this.f89216f.mo167796c();
            }
        }

        @Override // com.chaoxing.reader.pdz.booknote.widget.NoteMenuView.InterfaceC23814b
        /* renamed from: c */
        public void mo96517c(int size) {
            if (NoteMenuView.this.f89216f != null) {
                NoteMenuView.this.f89216f.mo167800g(size);
                NoteMenuView.this.f89216f.refresh();
                NoteMenuView.this.f89216f.mo167796c();
            }
        }

        @Override // com.chaoxing.reader.pdz.booknote.widget.NoteMenuView.InterfaceC23814b
        public void onDelete() {
            if (NoteMenuView.this.f89216f != null) {
                NoteMenuView.this.f89216f.mo167795b();
            }
            NoteMenuView.this.m96508c();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteMenuView$b */
    public interface InterfaceC23814b {
        /* renamed from: a */
        void mo96515a(int color);

        /* renamed from: b */
        void mo96516b(String text);

        /* renamed from: c */
        void mo96517c(int size);

        void onDelete();
    }

    public NoteMenuView(Context context) {
        this(context, null);
    }

    /* renamed from: e */
    public NoteMenuView m96510e(int resId) {
        int i11 = 0;
        while (true) {
            ImageView[] imageViewArr = this.f89212b;
            if (i11 >= imageViewArr.length) {
                return this;
            }
            imageViewArr[i11].setImageResource(resId);
            if (resId == C23502R.drawable.lib_reader_pdz_popup_arrow_down_white) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f89212b[i11].getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f89213c.getLayoutParams();
                if (i11 == 0) {
                    marginLayoutParams2.topMargin = (int) (marginLayoutParams2.topMargin + (C6514d.m23592a(this.f89211a, 2.0f) - 1.0f));
                } else if (i11 == 1) {
                    marginLayoutParams.topMargin = (int) (marginLayoutParams.topMargin + C6514d.m23592a(this.f89211a, 4.0f) + 1.0f);
                }
            }
            i11++;
        }
    }

    /* renamed from: i */
    public final void m96514i(int whichArrow, int requestedX, int rootWidth) {
        int i11 = 0;
        while (true) {
            ImageView[] imageViewArr = this.f89212b;
            if (i11 >= imageViewArr.length) {
                return;
            }
            if (i11 == whichArrow) {
                imageViewArr[i11].setVisibility(0);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f89212b[i11].getLayoutParams();
                int measuredWidth = this.f89212b[i11].getMeasuredWidth();
                int i12 = measuredWidth / 2;
                int i13 = requestedX - i12;
                if (i13 < measuredWidth) {
                    marginLayoutParams.leftMargin = measuredWidth;
                } else if (requestedX + measuredWidth + i12 > rootWidth) {
                    marginLayoutParams.leftMargin = (rootWidth - (measuredWidth << 1)) - 5;
                } else {
                    marginLayoutParams.leftMargin = i13;
                }
            } else {
                imageViewArr[i11].setVisibility(4);
            }
            i11++;
        }
    }

    public NoteMenuView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: b */
    public NoteMenuView m96507b(NoteWrapperView parentView) {
        this.f89215e = parentView;
        return this;
    }

    /* renamed from: d */
    public final void m96509d() {
        this.f89213c = (LinearLayout) findViewById(C23502R.id.popup_content);
        ImageView[] imageViewArr = new ImageView[4];
        this.f89212b = imageViewArr;
        imageViewArr[0] = (ImageView) findViewById(C23502R.id.popup_arrow_up);
        this.f89212b[1] = (ImageView) findViewById(C23502R.id.popup_arrow_down);
        this.f89212b[2] = (ImageView) findViewById(C23502R.id.popup_arrow_left);
        this.f89212b[3] = (ImageView) findViewById(C23502R.id.popup_arrow_right);
    }

    /* renamed from: f */
    public NoteMenuView m96511f(int resId) {
        this.f89213c.setBackgroundResource(resId);
        return this;
    }

    /* renamed from: g */
    public NoteMenuView m96512g(InterfaceC41968a note) {
        this.f89216f = note;
        this.f89213c.removeAllViews();
        int iMo168862c = note.mo167812t().mo168862c();
        if (iMo168862c == 4 || iMo168862c == 1) {
            NoteMenuContentView noteMenuContentView = new NoteMenuContentView(this.f89211a, C23502R.layout.lib_reader_pdz_view_note_menu_highlight);
            noteMenuContentView.setColor(note.mo167794a().mo168850a());
            noteMenuContentView.setOnNoteMenuActionListener(this.f89217g);
            this.f89214d = noteMenuContentView;
        } else if (iMo168862c == 3 || iMo168862c == 5) {
            NoteMenuContentView noteMenuContentView2 = new NoteMenuContentView(this.f89211a, C23502R.layout.lib_reader_pdz_view_book_note_menu_b);
            noteMenuContentView2.setColor(note.mo167794a().mo168850a());
            noteMenuContentView2.setLineSize((int) note.getSize());
            noteMenuContentView2.setOnNoteMenuActionListener(this.f89217g);
            this.f89214d = noteMenuContentView2;
        } else if (iMo168862c == 2) {
            NoteMenuTagView noteMenuTagView = new NoteMenuTagView(this.f89211a);
            noteMenuTagView.setContent(note.getContent());
            noteMenuTagView.setOnNoteMenuActionListener(this.f89217g);
            this.f89214d = noteMenuTagView;
        } else {
            NoteMenuContentView noteMenuContentView3 = new NoteMenuContentView(this.f89211a, C23502R.layout.lib_reader_pdz_view_book_note_menu_a);
            noteMenuContentView3.setOnNoteMenuActionListener(this.f89217g);
            this.f89214d = noteMenuContentView3;
        }
        this.f89213c.addView(this.f89214d);
        return this;
    }

    /* renamed from: h */
    public void m96513h() {
        InterfaceC41968a interfaceC41968a = this.f89216f;
        if (interfaceC41968a == null) {
            return;
        }
        Rect rectMo167808p = interfaceC41968a.mo167808p();
        int measuredWidth = this.f89215e.getMeasuredWidth();
        int measuredHeight = this.f89215e.getMeasuredHeight();
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        measure(-2, -2);
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        if (measuredWidth2 <= measuredWidth) {
            measuredWidth = measuredWidth2;
        }
        int i11 = this.f89211a.getResources().getDisplayMetrics().widthPixels;
        int iCenterX = rectMo167808p.centerX();
        int i12 = measuredWidth / 2;
        int i13 = iCenterX - i12;
        if (i13 < 0) {
            i13 = 0;
        } else if (iCenterX + i12 > i11) {
            i13 = i11 - measuredWidth;
        }
        int i14 = rectMo167808p.top;
        int measuredHeight3 = rectMo167808p.bottom;
        int i15 = i14 > measuredHeight2 ? 1 : 0;
        if (i15 != 0) {
            measuredHeight3 = i14 - measuredHeight2;
        } else if (measuredHeight2 + measuredHeight3 >= measuredHeight) {
            measuredHeight3 -= getMeasuredHeight();
        }
        m96514i(i15, rectMo167808p.centerX() - i13, measuredWidth);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.leftMargin = i13;
        marginLayoutParams.topMargin = measuredHeight3;
        setLayoutParams(marginLayoutParams);
        if (getParent() != null) {
            this.f89215e.removeView(this);
        }
        this.f89215e.addView(this);
    }

    public NoteMenuView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f89217g = new C23813a();
        this.f89211a = context;
        setClickable(true);
    }

    /* renamed from: c */
    public void m96508c() {
        if (getParent() != null) {
            View view = this.f89214d;
            if ((view instanceof NoteMenuTagView) && this.f89216f != null) {
                this.f89216f.setContent(((NoteMenuTagView) view).getContent());
                this.f89216f.mo167796c();
            }
            this.f89215e.removeView(this);
            this.f89215e = null;
            this.f89216f = null;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m96509d();
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
    }
}
