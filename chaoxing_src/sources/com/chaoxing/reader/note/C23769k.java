package com.chaoxing.reader.note;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.util.C6778g;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import p637hx.C33715o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.note.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23769k {

    /* renamed from: C */
    public int f89000C;

    /* renamed from: D */
    public View f89001D;

    /* renamed from: a */
    public Context f89002a;

    /* renamed from: b */
    public PopupWindow f89003b;

    /* renamed from: c */
    public PopupWindow f89004c;

    /* renamed from: d */
    public PopupWindow f89005d;

    /* renamed from: e */
    public Button f89006e;

    /* renamed from: f */
    public Button f89007f;

    /* renamed from: g */
    public Button f89008g;

    /* renamed from: h */
    public Button f89009h;

    /* renamed from: i */
    public Button f89010i;

    /* renamed from: j */
    public Button f89011j;

    /* renamed from: k */
    public Button f89012k;

    /* renamed from: l */
    public Button f89013l;

    /* renamed from: m */
    public ImageButton f89014m;

    /* renamed from: n */
    public ImageButton f89015n;

    /* renamed from: o */
    public ImageButton f89016o;

    /* renamed from: p */
    public ImageButton f89017p;

    /* renamed from: q */
    public ImageButton f89018q;

    /* renamed from: r */
    public int f89019r;

    /* renamed from: s */
    public ImageView f89020s;

    /* renamed from: t */
    public int f89021t;

    /* renamed from: u */
    public int f89022u;

    /* renamed from: v */
    public int f89023v;

    /* renamed from: w */
    public Point f89024w;

    /* renamed from: x */
    public Point f89025x;

    /* renamed from: z */
    public l f89027z;

    /* renamed from: y */
    public String f89026y = "";

    /* renamed from: A */
    public boolean f88998A = true;

    /* renamed from: B */
    public boolean f88999B = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.k$a */
    public class a implements DialogInterface.OnClickListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23769k c23769k = C23769k.this;
            c23769k.f89022u = 0;
            if (which == 0) {
                c23769k.f89022u = 0;
            } else if (which == 1) {
                c23769k.f89022u = 1;
            } else if (which == 2) {
                c23769k.f89022u = 2;
            }
            c23769k.m96298o(0, 3, c23769k.f89022u);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.k$b */
    public class b implements DialogInterface.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f89029a;

        public b(final TextView val$tvNoteMsg) {
            this.f89029a = val$tvNoteMsg;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            C23769k.this.f89027z.m96310b(0, this.f89029a.getEditableText().toString());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.k$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23769k.this.m96297n(0, 0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.k$d */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23769k.this.m96297n(0, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.k$e */
    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23769k.this.m96295K();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.k$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23769k.this.m96308z();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.k$g */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23769k.this.m96297n(0, 4);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.k$h */
    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23769k.this.m96297n(1, 2);
            C23769k.this.m96295K();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.k$i */
    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23769k c23769k = C23769k.this;
            c23769k.m96291G(c23769k.f89001D);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.k$j */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C23769k.this.m96297n(0, 6);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.k$k */
    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (C25727R.id.mNoteColorDlgToYel == id2) {
                C23769k.this.f89019r = 0;
            } else if (C25727R.id.mNoteColorDlgToRed == id2) {
                C23769k.this.f89019r = 1;
            } else if (C25727R.id.mNoteColorDlgToGrn == id2) {
                C23769k.this.f89019r = 2;
            } else if (C25727R.id.mNoteColorDlgToBlu == id2) {
                C23769k.this.f89019r = 3;
            } else if (C25727R.id.mNoteColorDlgToPink == id2) {
                C23769k.this.f89019r = 4;
            }
            C23769k c23769k = C23769k.this;
            c23769k.m96285A(c23769k.f89019r, C23769k.this.f89000C);
            if (C23769k.this.f89005d != null && C23769k.this.f89005d.isShowing()) {
                C23769k.this.f89005d.dismiss();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.k$l */
    public interface l {
        /* renamed from: a */
        void m96309a(int menuType, int id2, int resId, int color);

        /* renamed from: b */
        void m96310b(int menuType, String noteText);
    }

    /* renamed from: r */
    public static Bitmap m96284r(Bitmap bitmap, float roundPX) {
        if (bitmap == null) {
            return null;
        }
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            Rect rect2 = new Rect(0, 0, 118, 64);
            RectF rectF = new RectF(rect);
            paint.setAntiAlias(true);
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(-12434878);
            canvas.drawRoundRect(rectF, roundPX, roundPX, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, rect, rect2, paint);
            canvas.drawColor(541213250);
            return bitmapCreateBitmap;
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22908e("NotePopMenu", "get round corner bitmap error: ", e11);
            return null;
        }
    }

    /* renamed from: H */
    public void m96292H(View parent, Bitmap bmp, int x11, int y11) {
        m96293I(parent, bmp, x11, y11, 0);
    }

    /* renamed from: t */
    public Bitmap m96302t(Bitmap bmp, int x11, int y11) {
        return m96303u(bmp, x11, y11, null);
    }

    /* renamed from: u */
    public Bitmap m96303u(Bitmap bmp, int x11, int y11, Point size) {
        int i11;
        int i12;
        if (bmp == null) {
            return null;
        }
        if (size != null) {
            i11 = x11 - ((size.x + 113) / 2);
            i12 = y11 - ((size.y + 61) / 2);
        } else {
            i11 = x11 - 56;
            i12 = y11 - 30;
        }
        try {
            return Bitmap.createBitmap(bmp, Math.min(Math.max(0, i11), bmp.getWidth() - 113), Math.min(Math.max(0, i12), bmp.getHeight() - 61), 113, 61);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: y */
    public final void m96307y() {
        this.f89021t = -1;
        this.f89023v = 20;
        this.f89024w = new Point(0, 0);
        this.f89025x = new Point(0, 0);
    }

    /* renamed from: A */
    public final void m96285A(int color, int resId) {
        this.f89027z.m96309a(0, 5, resId, color);
    }

    /* renamed from: B */
    public void m96286B(String Msg) {
        this.f89026y = Msg;
    }

    /* renamed from: C */
    public void m96287C(l listener) {
        this.f89027z = listener;
    }

    /* renamed from: D */
    public void m96288D(Point point) {
        this.f89024w = point;
    }

    /* renamed from: E */
    public void m96289E(int resId) {
        this.f89000C = resId;
    }

    /* renamed from: F */
    public void m96290F(Point p11) {
        this.f89025x = p11;
    }

    /* renamed from: I */
    public void m96293I(View parent, Bitmap bmp, int x11, int y11, int yoff) {
        int i11;
        if (this.f89004c == null) {
            View viewInflate = ((LayoutInflater) this.f89002a.getSystemService("layout_inflater")).inflate(C25727R.layout.note_magnifier_epub, (ViewGroup) null);
            this.f89020s = (ImageView) viewInflate.findViewById(C25727R.id.img_magnifier);
            this.f89004c = new PopupWindow(viewInflate, -2, -2);
        }
        this.f89020s.setImageBitmap(m96284r(bmp, 3.0f));
        int i12 = x11 - 63;
        Math.max(0, i12);
        int iMin = Math.min(i12, this.f89025x.x - 126);
        int i13 = this.f89023v;
        if ((y11 - i13) - yoff < 82) {
            i11 = y11 + 82 + i13 + yoff;
            this.f88999B = true;
            this.f89020s.setBackgroundResource(C25727R.drawable.note_copymagnifier_plus);
        } else {
            i11 = ((y11 - 82) - i13) - yoff;
            if (this.f88999B) {
                this.f88999B = false;
                this.f89020s.setBackgroundResource(C25727R.drawable.note_copymagnifier);
            }
        }
        if (this.f89004c.isShowing()) {
            this.f89004c.update(iMin, i11, -1, -1);
        } else {
            this.f89004c.showAtLocation(parent, 0, iMin, i11);
            C6778g.m24682d().m24684b(this.f89004c);
        }
    }

    /* renamed from: J */
    public void m96294J(View parent, int type, int resId) {
        int iMin;
        int i11;
        this.f89000C = resId;
        this.f89001D = parent;
        if (this.f89021t != type) {
            this.f89003b = null;
        }
        this.f89021t = type;
        View viewInflate = ((LayoutInflater) this.f89002a.getSystemService("layout_inflater")).inflate(C25727R.layout.book_note_menu_popup_pdf, (ViewGroup) null);
        this.f89006e = (Button) viewInflate.findViewById(C25727R.id.btn_copy);
        this.f89007f = (Button) viewInflate.findViewById(C25727R.id.btn_highlight);
        this.f89008g = (Button) viewInflate.findViewById(C25727R.id.btn_note_text);
        this.f89009h = (Button) viewInflate.findViewById(C25727R.id.btn_search);
        this.f89010i = (Button) viewInflate.findViewById(C25727R.id.btn_select_all);
        this.f89011j = (Button) viewInflate.findViewById(C25727R.id.btn_view_note_text);
        this.f89012k = (Button) viewInflate.findViewById(C25727R.id.btn_color);
        this.f89013l = (Button) viewInflate.findViewById(C25727R.id.btn_delete);
        if (this.f89003b == null) {
            this.f89003b = new PopupWindow(viewInflate, -2, -2);
            m96296m();
        }
        if (type == 1) {
            this.f89006e.setVisibility(8);
            this.f89007f.setVisibility(8);
            this.f89008g.setVisibility(8);
            this.f89009h.setVisibility(8);
            this.f89012k.setVisibility(0);
            this.f89013l.setVisibility(0);
            this.f89011j.setVisibility(0);
            if (!this.f88998A) {
                this.f89012k.setVisibility(8);
                this.f89013l.setVisibility(8);
                String string = this.f89002a.getString(C25727R.string.view_note_text_no_edit);
                if (string != null && string.length() > 0) {
                    this.f89011j.setText(string);
                }
            }
            Point point = this.f89024w;
            iMin = point.x - 30;
            i11 = point.y - 60;
        } else if (type == 2) {
            this.f89006e.setVisibility(8);
            this.f89007f.setVisibility(8);
            this.f89008g.setVisibility(0);
            this.f89009h.setVisibility(8);
            this.f89012k.setVisibility(8);
            this.f89013l.setVisibility(8);
            this.f89010i.setVisibility(0);
            this.f89011j.setVisibility(8);
            Point point2 = this.f89024w;
            iMin = point2.x - 40;
            i11 = point2.y - 70;
        } else {
            int iMax = Math.max(0, this.f89024w.x - 95);
            int iMax2 = Math.max(0, this.f89024w.y - 60);
            iMin = Math.min(iMax, this.f89025x.x - 250);
            i11 = iMax2;
        }
        this.f89003b.showAtLocation(parent, 0, iMin, i11);
        C6778g.m24682d().m24684b(this.f89003b);
    }

    /* renamed from: K */
    public final void m96295K() {
        Dialog dialog = new Dialog(this.f89002a, C25727R.style.myNoteDialogEp);
        View viewInflate = LayoutInflater.from(this.f89002a).inflate(C25727R.layout.note_tag_edt_epub, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        dialog.setCanceledOnTouchOutside(true);
        Window window = dialog.getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = 445;
        attributes.height = 356;
        attributes.alpha = 0.9f;
        window.setAttributes(attributes);
        TextView textView = (TextView) viewInflate.findViewById(C25727R.id.noteTagText);
        textView.setEnabled(true);
        String str = this.f89026y;
        if (str != null) {
            textView.setText(str);
        } else {
            textView.setText("");
        }
        dialog.setOnDismissListener(new b(textView));
        dialog.show();
        C6778g.m24682d().m24683a(dialog);
    }

    /* renamed from: m */
    public final void m96296m() {
        this.f89006e.setOnClickListener(new c());
        this.f89007f.setOnClickListener(new d());
        this.f89008g.setOnClickListener(new e());
        this.f89009h.setOnClickListener(new f());
        this.f89010i.setOnClickListener(new g());
        this.f89011j.setOnClickListener(new h());
        this.f89012k.setOnClickListener(new i());
        this.f89013l.setOnClickListener(new j());
    }

    /* renamed from: n */
    public final void m96297n(int menuType, int id2) {
        this.f89027z.m96309a(menuType, id2, 0, 0);
    }

    /* renamed from: o */
    public final void m96298o(int menuType, int id2, int port) {
        this.f89027z.m96309a(menuType, id2, port, 0);
    }

    /* renamed from: q */
    public int m96300q() {
        return this.f89000C;
    }

    /* renamed from: s */
    public final String m96301s(String key) {
        if (key == null || key.length() <= 0) {
            return null;
        }
        String strM96299p = m96299p(key);
        int i11 = this.f89022u;
        if (i11 == 0) {
            return (("https://test.zhizhen.com/kn/search.jhtml?ec=gb2312&sw=") + strM96299p) + "&channel=search";
        }
        if (i11 == 1) {
            return ("https://www.baidu.com/s?wd=") + strM96299p;
        }
        if (i11 != 2) {
            return "";
        }
        return ("https://www.google.com.hk/search?q=") + strM96299p;
    }

    /* renamed from: w */
    public void m96305w() {
        PopupWindow popupWindow = this.f89004c;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f89004c.dismiss();
    }

    /* renamed from: x */
    public void m96306x() {
        PopupWindow popupWindow = this.f89003b;
        if (popupWindow == null || !popupWindow.isShowing()) {
            return;
        }
        this.f89003b.dismiss();
    }

    /* renamed from: z */
    public final void m96308z() {
        Resources resources = this.f89002a.getResources();
        String[] strArr = {resources.getString(C25727R.string.search_web_zhizhen), resources.getString(C25727R.string.search_web_baidu), resources.getString(C25727R.string.search_web_google)};
        AlertDialog.Builder builder = new AlertDialog.Builder(this.f89002a);
        builder.setTitle(resources.getString(C25727R.string.search_web_title));
        builder.setItems(strArr, new a());
        C6778g.m24682d().m24683a(builder.show());
    }

    public C23769k(Context context) {
        this.f89002a = context;
        m96307y();
    }

    /* renamed from: G */
    public final void m96291G(View parent) {
        m96306x();
        View viewInflate = LayoutInflater.from(this.f89002a).inflate(C25727R.layout.note_color_epub_dlg, (ViewGroup) null);
        this.f89014m = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToYel);
        this.f89015n = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToRed);
        this.f89017p = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToBlu);
        this.f89016o = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToGrn);
        this.f89018q = (ImageButton) viewInflate.findViewById(C25727R.id.mNoteColorDlgToPink);
        ((LinearLayout) viewInflate.findViewById(C25727R.id.note_color_win_back)).setBackgroundResource(C25727R.drawable.epub_lum_back);
        k kVar = new k();
        this.f89014m.setOnClickListener(kVar);
        this.f89015n.setOnClickListener(kVar);
        this.f89017p.setOnClickListener(kVar);
        this.f89016o.setOnClickListener(kVar);
        this.f89018q.setOnClickListener(kVar);
        this.f89005d = new PopupWindow(viewInflate, -2, -2);
        this.f89005d.setBackgroundDrawable(new ColorDrawable(686869));
        this.f89005d.setFocusable(true);
        this.f89005d.showAtLocation(parent, 0, this.f89024w.x, r0.y - 60);
        C6778g.m24682d().m24684b(this.f89005d);
    }

    /* renamed from: p */
    public final String m96299p(String skey) {
        if (skey.length() > 8) {
            skey = skey.substring(0, 8);
        }
        try {
            return URLEncoder.encode(skey, C33715o.f129071g);
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return skey;
        }
    }

    /* renamed from: v */
    public void m96304v(String srcKey) {
        String strM96301s = m96301s(srcKey);
        if (strM96301s != null && !strM96301s.equals("")) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strM96301s));
            if (!Activity.class.isInstance(this.f89002a)) {
                intent.addFlags(268435456);
            }
            this.f89002a.startActivity(intent);
        }
    }
}
