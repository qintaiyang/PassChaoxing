package com.chaoxing.reader.note;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.reader.C23771o;
import com.fanzhou.C25727R;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NotePopViewContainer extends RelativeLayout implements InterfaceC23768j {

    /* renamed from: a */
    public NoteView f88601a;

    /* renamed from: b */
    public Context f88602b;

    /* renamed from: c */
    public DynamicImageView f88603c;

    /* renamed from: d */
    public NoteMenuLayer f88604d;

    /* renamed from: e */
    public InterfaceC23763e f88605e;

    /* renamed from: f */
    public List<InterfaceC23763e> f88606f;

    /* renamed from: g */
    public int f88607g;

    /* renamed from: h */
    public int f88608h;

    /* renamed from: i */
    public int f88609i;

    /* renamed from: j */
    public C23771o f88610j;

    /* renamed from: k */
    public TagEditor f88611k;

    /* renamed from: l */
    public HashMap<Integer, Integer> f88612l;

    /* renamed from: m */
    public int f88613m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NotePopViewContainer$a */
    public class ViewOnTouchListenerC23738a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            return true;
        }

        public ViewOnTouchListenerC23738a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NotePopViewContainer$b */
    public class DialogInterfaceOnClickListenerC23739b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC23763e f88615a;

        public DialogInterfaceOnClickListenerC23739b(final InterfaceC23763e val$layer) {
            this.f88615a = val$layer;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f88615a.mo95904b();
            NotePopViewContainer.this.setSelectedNote(null);
        }
    }

    @Override // com.chaoxing.reader.note.InterfaceC23768j
    /* renamed from: a */
    public void mo95929a() {
        Object obj;
        C23771o c23771o = this.f88610j;
        if (c23771o == null || (obj = this.f88605e) == null) {
            return;
        }
        c23771o.m96320i((View) obj);
    }

    /* renamed from: d */
    public Dialog m95932d(String msg, final InterfaceC23763e layer) {
        return new AlertDialog.Builder(this.f88602b).setTitle(C25727R.string.note_alert).setMessage(msg).setPositiveButton(C25727R.string.note_ok, new DialogInterfaceOnClickListenerC23739b(layer)).setNegativeButton(C25727R.string.note_cancle, (DialogInterface.OnClickListener) null).create();
    }

    /* renamed from: e */
    public void m95933e() {
        C23771o c23771o = this.f88610j;
        if (c23771o != null) {
            c23771o.m96312a();
        }
        TagEditor tagEditor = this.f88611k;
        if (tagEditor != null) {
            tagEditor.m96108f();
            this.f88611k = null;
        }
        this.f88610j = null;
    }

    /* renamed from: f */
    public void m95934f() {
        this.f88603c.setVisibility(8);
    }

    /* renamed from: g */
    public boolean m95935g() {
        C23771o c23771o = this.f88610j;
        return c23771o != null && c23771o.m96313b();
    }

    public NoteView getmNoteView() {
        return this.f88601a;
    }

    /* renamed from: h */
    public void m95936h(HashMap<Integer, Integer> pageInfo, int startPage) {
        this.f88612l = pageInfo;
        this.f88613m = startPage;
    }

    /* renamed from: i */
    public void m95937i(NoteLayer noteLayer) {
        int i11 = noteLayer.f88539g;
        if (i11 == 4 || i11 == 1) {
            this.f88604d = new NoteMenuLayer(this.f88602b, C25727R.layout.book_note_menu_popup_high_light);
        } else if (i11 == 3 || i11 == 5) {
            this.f88604d = new NoteMenuLayer(this.f88602b, C25727R.layout.book_note_menu_popup_b);
        } else {
            this.f88604d = new NoteMenuLayer(this.f88602b, C25727R.layout.book_note_menu_popup_a);
        }
        this.f88604d.setLayer(noteLayer);
        this.f88604d.setNoteMenuAction(this);
        this.f88604d.m95924m(this.f88612l, this.f88613m);
        this.f88604d.setOnTouchListener(new ViewOnTouchListenerC23738a());
        C23771o c23771o = this.f88610j;
        if (c23771o == null) {
            this.f88610j = new C23771o(this, this.f88604d);
        } else {
            c23771o.m96316e(this.f88604d);
        }
        this.f88610j.m96315d(C25727R.drawable.read_popup_content_bg_white);
        this.f88610j.m96314c(C25727R.drawable.read_popup_arrow_down_white);
        this.f88610j.m96318g(noteLayer);
    }

    /* renamed from: j */
    public void m95938j(int offsetX, int offsetY, boolean isShow) {
        List<InterfaceC23763e> list = this.f88606f;
        if (list != null) {
            list.clear();
        }
        InterfaceC23763e interfaceC23763e = this.f88605e;
        if (interfaceC23763e == null) {
            return;
        }
        if (!isShow) {
            m95933e();
        } else if (interfaceC23763e instanceof NoteLayer) {
            m95937i((NoteLayer) interfaceC23763e);
        } else {
            m95939k((TagLayer) interfaceC23763e);
        }
    }

    /* renamed from: k */
    public void m95939k(TagLayer tagLayer) {
        if (this.f88611k == null) {
            TagEditor tagEditor = new TagEditor(this.f88602b);
            this.f88611k = tagEditor;
            tagEditor.setNoteMenuAction(this);
        }
        this.f88611k.setTarget(tagLayer);
        C23771o c23771o = this.f88610j;
        if (c23771o == null) {
            this.f88610j = new C23771o(this, this.f88611k);
        } else {
            c23771o.m96316e(this.f88611k);
        }
        this.f88610j.m96315d(C25727R.drawable.read_popup_content_bg_white);
        this.f88610j.m96314c(C25727R.drawable.read_popup_arrow_down_white);
        this.f88610j.m96318g(tagLayer);
    }

    /* renamed from: l */
    public void m95940l(Bitmap bm2, int x11, int y11) {
        this.f88603c.setVisibility(0);
        this.f88603c.setImageBitmap(bm2);
        int right = x11 - (this.f88603c.getmWidth() / 2) >= 0 ? (this.f88603c.getmWidth() / 2) + x11 > getRight() ? getRight() - this.f88603c.getmWidth() : x11 - (this.f88603c.getmWidth() / 2) : 0;
        int i11 = y11 - this.f88603c.getmHeight();
        int i12 = this.f88607g;
        this.f88603c.m95881a(right, i11 - i12 < this.f88608h ? y11 + i12 : y11 - (i12 + this.f88603c.getmHeight()));
    }

    @Override // com.chaoxing.reader.note.InterfaceC23768j
    public void onDelete() {
        C23771o c23771o = this.f88610j;
        if (c23771o != null) {
            c23771o.m96312a();
            setSelectedNote(null);
        }
    }

    public void setSelectedNote(InterfaceC23763e selectedNote) {
        InterfaceC23763e interfaceC23763e = this.f88605e;
        if (interfaceC23763e != null) {
            interfaceC23763e.mo95906d();
            this.f88605e.setSelected(false);
            m95933e();
        }
        this.f88605e = selectedNote;
        if (selectedNote != null) {
            this.f88605e = selectedNote;
            selectedNote.mo95905c();
            this.f88605e.setSelected(true);
        }
    }

    public void setmNoteView(NoteView mNoteView) {
        this.f88601a = mNoteView;
    }

    public NotePopViewContainer(Context context, AttributeSet as2) {
        super(context, as2);
        this.f88607g = 20;
        this.f88608h = 30;
        this.f88609i = 65;
        this.f88602b = context;
        this.f88607g = (int) C6514d.m23592a(context, 20);
        this.f88608h = (int) C6514d.m23592a(context, this.f88608h);
        this.f88609i = (int) C6514d.m23592a(context, this.f88609i);
        DynamicImageView dynamicImageView = new DynamicImageView(this.f88602b);
        this.f88603c = dynamicImageView;
        dynamicImageView.m95882b((int) C6514d.m23592a(context, 140.0f), (int) C6514d.m23592a(context, 64.0f));
        this.f88603c.setLayoutParams(new RelativeLayout.LayoutParams(1, 1));
        this.f88603c.setBackgroundResource(C25727R.drawable.note_zone_bitmap_bg);
        this.f88603c.setPadding(2, 2, 2, 2);
        addView(this.f88603c);
        this.f88606f = new LinkedList();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == 0 && this.f88601a.f88627b == 0 && this.f88605e != null) {
            setSelectedNote(null);
            return true;
        }
        return super.onTouchEvent(event);
    }

    @Override // com.chaoxing.reader.note.InterfaceC23768j
    /* renamed from: b */
    public void mo95930b(int color) {
    }

    @Override // com.chaoxing.reader.note.InterfaceC23768j
    /* renamed from: c */
    public void mo95931c(int size) {
    }
}
