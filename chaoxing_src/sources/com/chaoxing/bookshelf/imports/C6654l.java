package com.chaoxing.bookshelf.imports;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chaoxing.bookshelf.dao.C6619i;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.upload.entity.UploadFileInfo;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.bookshelf.imports.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6654l extends PopupWindow {

    /* renamed from: t */
    public static final int f20667t = 0;

    /* renamed from: a */
    public Context f20668a;

    /* renamed from: b */
    public TextView f20669b;

    /* renamed from: c */
    public TextView f20670c;

    /* renamed from: d */
    public Button f20671d;

    /* renamed from: e */
    public String f20672e;

    /* renamed from: f */
    public String f20673f;

    /* renamed from: g */
    public String f20674g;

    /* renamed from: h */
    public int f20675h;

    /* renamed from: i */
    public int f20676i;

    /* renamed from: j */
    public int f20677j;

    /* renamed from: k */
    public int f20678k;

    /* renamed from: l */
    public int f20679l;

    /* renamed from: m */
    public int f20680m;

    /* renamed from: n */
    public int f20681n;

    /* renamed from: o */
    public int f20682o;

    /* renamed from: p */
    public final int f20683p;

    /* renamed from: q */
    public C6652j f20684q;

    /* renamed from: r */
    public List<ImportFileInfo> f20685r;

    /* renamed from: s */
    public View.OnClickListener f20686s;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.imports.l$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C6654l.this.m24200n();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.imports.l$b */
    public class b extends C26058b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.bookshelf.imports.l$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Intent val$intent;

            public a(final Intent val$intent) {
                this.val$intent = val$intent;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C6654l.this.dismiss();
                C6654l c6654l = C6654l.this;
                c6654l.mo24204r(c6654l.f20668a, this.val$intent);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            super.onPostExecute(obj);
            if (!C6654l.this.f20684q.m106460k()) {
                Intent intentMo24201o = C6654l.this.mo24201o();
                HashMap map = new HashMap();
                map.put("data", C6654l.this.f20685r);
                intentMo24201o.putExtra("files", map);
                intentMo24201o.putExtra("scanType", C6654l.this.f20683p);
                C6654l.this.getContentView().postDelayed(new a(intentMo24201o), 500L);
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
            super.onUpdateProgress(obj);
            if (obj != null) {
                File file = (File) obj;
                if (C6654l.this.f20683p == 0) {
                    if (file.isFile()) {
                        if (C6644b.m24096e(file)) {
                            C6654l.m24192f(C6654l.this);
                            C6654l.this.m24199m((ImportFileInfo) file);
                        } else if (C6644b.m24094c(file)) {
                            C6654l.m24194h(C6654l.this);
                            C6654l.this.m24199m((ImportFileInfo) file);
                        } else if (C6644b.m24095d(file)) {
                            C6654l.m24195i(C6654l.this);
                            C6654l.this.m24199m((ImportFileInfo) file);
                        } else if (C6644b.m24098g(file)) {
                            C6654l.m24196j(C6654l.this);
                            C6654l.this.m24199m((ImportFileInfo) file);
                        } else if (C6644b.m24097f(file)) {
                            C6654l.m24197k(C6654l.this);
                            C6654l.this.m24199m((ImportFileInfo) file);
                        }
                    }
                } else if (C6654l.this.f20683p == UploadFileInfo.bookType) {
                    if (C6644b.m24097f(file)) {
                        C6654l.m24197k(C6654l.this);
                        C6654l.this.m24199m((ImportFileInfo) file);
                    } else if (C6644b.m24094c(file)) {
                        C6654l.m24194h(C6654l.this);
                        C6654l.this.m24199m((ImportFileInfo) file);
                    } else if (C6644b.m24095d(file)) {
                        C6654l.m24195i(C6654l.this);
                        C6654l.this.m24199m((ImportFileInfo) file);
                    } else if (C6644b.m24098g(file)) {
                        C6654l.m24196j(C6654l.this);
                        C6654l.this.m24199m((ImportFileInfo) file);
                    }
                } else if (C6654l.this.f20683p == UploadFileInfo.audioType && C6655m.m24206b(file)) {
                    C6654l.m24198l(C6654l.this);
                    C6654l.this.m24199m((ImportFileInfo) file);
                }
                C6654l.m24189c(C6654l.this);
                C6654l c6654l = C6654l.this;
                c6654l.m24203q(c6654l.f20668a);
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ int m24189c(C6654l c6654l) {
        int i11 = c6654l.f20682o;
        c6654l.f20682o = i11 + 1;
        return i11;
    }

    /* renamed from: f */
    public static /* synthetic */ int m24192f(C6654l c6654l) {
        int i11 = c6654l.f20675h;
        c6654l.f20675h = i11 + 1;
        return i11;
    }

    /* renamed from: h */
    public static /* synthetic */ int m24194h(C6654l c6654l) {
        int i11 = c6654l.f20678k;
        c6654l.f20678k = i11 + 1;
        return i11;
    }

    /* renamed from: i */
    public static /* synthetic */ int m24195i(C6654l c6654l) {
        int i11 = c6654l.f20677j;
        c6654l.f20677j = i11 + 1;
        return i11;
    }

    /* renamed from: j */
    public static /* synthetic */ int m24196j(C6654l c6654l) {
        int i11 = c6654l.f20679l;
        c6654l.f20679l = i11 + 1;
        return i11;
    }

    /* renamed from: k */
    public static /* synthetic */ int m24197k(C6654l c6654l) {
        int i11 = c6654l.f20676i;
        c6654l.f20676i = i11 + 1;
        return i11;
    }

    /* renamed from: l */
    public static /* synthetic */ int m24198l(C6654l c6654l) {
        int i11 = c6654l.f20681n;
        c6654l.f20681n = i11 + 1;
        return i11;
    }

    /* renamed from: m */
    public final void m24199m(ImportFileInfo importFile) {
        for (ImportFileInfo importFileInfo : this.f20685r) {
            if (importFileInfo.equals(importFile.getParentFile())) {
                importFileInfo.addChild(importFile);
                return;
            }
        }
        ImportFileInfo importFileInfo2 = new ImportFileInfo(importFile.getParent());
        importFileInfo2.addChild(importFile);
        this.f20685r.add(importFileInfo2);
    }

    /* renamed from: n */
    public void m24200n() {
        C6652j c6652j = this.f20684q;
        if (c6652j != null && !c6652j.m106460k()) {
            this.f20684q.m106455d(true);
        }
        dismiss();
    }

    /* renamed from: o */
    public Intent mo24201o() {
        return new Intent(this.f20668a, (Class<?>) ScanBookResultActivity.class);
    }

    /* renamed from: p */
    public final void m24202p(String path) {
        C6652j c6652j = this.f20684q;
        if (c6652j != null && !c6652j.m106460k()) {
            this.f20684q.m106455d(true);
        }
        C6652j c6652j2 = new C6652j(getContentView().getContext());
        this.f20684q = c6652j2;
        c6652j2.m24176H(new b());
        this.f20684q.m24173E(new C6648f().m24116b());
        int i11 = this.f20683p;
        if (i11 == 0) {
            this.f20684q.m24175G(new C6644b());
        } else if (i11 == UploadFileInfo.bookType) {
            this.f20684q.m24175G(new C6656n());
        } else {
            this.f20684q.m24175G(new C6655m());
        }
        this.f20684q.m24174F(true);
        SqliteBookDao sqliteBookDao = new SqliteBookDao(getContentView().getContext());
        C6619i c6619i = new C6619i(getContentView().getContext());
        this.f20684q.m24172D(sqliteBookDao);
        this.f20684q.m24177I(c6619i);
        this.f20684q.m106456f(path);
    }

    /* renamed from: q */
    public final void m24203q(Context context) {
        this.f20669b.setText(context.getString(C25727R.string.import_has_scanned_files, this.f20682o + ""));
        int i11 = this.f20683p;
        if (i11 == 0) {
            this.f20670c.setText(String.format(this.f20672e, Integer.valueOf(this.f20675h), Integer.valueOf(this.f20676i), Integer.valueOf(this.f20678k), Integer.valueOf(this.f20677j), Integer.valueOf(this.f20679l)));
        } else if (i11 == UploadFileInfo.bookType) {
            this.f20670c.setText(String.format(this.f20673f, Integer.valueOf(this.f20676i), Integer.valueOf(this.f20678k), Integer.valueOf(this.f20677j), Integer.valueOf(this.f20679l)));
        } else if (i11 == UploadFileInfo.audioType) {
            this.f20670c.setText(String.format(this.f20674g, Integer.valueOf(this.f20681n)));
        }
    }

    /* renamed from: r */
    public void mo24204r(Context context, Intent intent) {
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public C6654l(Context context, String path, int scanType) {
        super(context);
        this.f20672e = "PDZ(%d)  PDZX(%d)  EPUB(%d)\nPDF(%d)  TXT(%d)";
        this.f20673f = "PDZX(%d)  EPUB(%d) PDF(%d) TXT(%d)";
        this.f20674g = "MP3(%d)";
        this.f20675h = 0;
        this.f20676i = 0;
        this.f20677j = 0;
        this.f20678k = 0;
        this.f20679l = 0;
        this.f20680m = 0;
        this.f20681n = 0;
        this.f20682o = 0;
        this.f20686s = new a();
        this.f20683p = scanType;
        this.f20668a = context;
        ViewGroup viewGroup = (ViewGroup) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C25727R.layout.add_book_scan, (ViewGroup) null);
        setContentView(viewGroup);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setOutsideTouchable(true);
        setAnimationStyle(C25727R.style.popupwindow_bottom_anmation);
        this.f20669b = (TextView) viewGroup.findViewById(C25727R.id.tvTitle);
        this.f20670c = (TextView) viewGroup.findViewById(C25727R.id.tvFoundBooks);
        Button button = (Button) viewGroup.findViewById(C25727R.id.btnCancel);
        this.f20671d = button;
        button.setOnClickListener(this.f20686s);
        m24203q(context);
        this.f20685r = new ArrayList();
        m24202p(path);
    }
}
