package com.chaoxing.mobile.office.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.office.utils.C20089e1;
import com.chaoxing.pickerview.lib.WheelView;
import com.chaoxing.pickerview.view.C23500d;
import com.fanzhou.util.C26117w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.office.widget.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20211n extends Dialog {

    /* renamed from: a */
    public final View.OnClickListener f74510a;

    /* renamed from: b */
    public int f74511b;

    /* renamed from: c */
    public int f74512c;

    /* renamed from: d */
    public int f74513d;

    /* renamed from: e */
    public final boolean f74514e;

    /* renamed from: f */
    public int[] f74515f;

    /* renamed from: g */
    public final int[] f74516g;

    /* renamed from: h */
    public final boolean f74517h;

    /* renamed from: i */
    public int[] f74518i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.n$a */
    public class a implements C23500d.c {

        /* renamed from: a */
        public final /* synthetic */ C23500d f74519a;

        public a(final C23500d val$wheelTimeHM) {
            this.f74519a = val$wheelTimeHM;
        }

        @Override // com.chaoxing.pickerview.view.C23500d.c
        /* renamed from: a */
        public void mo78337a(int min) {
            if (DialogC20211n.this.f74514e) {
                if (!DialogC20211n.this.f74517h && DialogC20211n.this.f74511b == DialogC20211n.this.f74518i[0] && min < DialogC20211n.this.f74518i[1]) {
                    this.f74519a.m94532t(DialogC20211n.this.f74518i[0], DialogC20211n.this.f74518i[1]);
                    DialogC20211n dialogC20211n = DialogC20211n.this;
                    dialogC20211n.f74512c = dialogC20211n.f74518i[1];
                    return;
                } else {
                    if (DialogC20211n.this.f74511b != DialogC20211n.this.f74516g[0] || min <= DialogC20211n.this.f74516g[1]) {
                        DialogC20211n.this.f74512c = min;
                        return;
                    }
                    this.f74519a.m94532t(DialogC20211n.this.f74516g[0], DialogC20211n.this.f74516g[1]);
                    DialogC20211n dialogC20211n2 = DialogC20211n.this;
                    dialogC20211n2.f74512c = dialogC20211n2.f74516g[1];
                    return;
                }
            }
            if (!DialogC20211n.this.f74517h && DialogC20211n.this.f74511b == DialogC20211n.this.f74518i[0] && min < DialogC20211n.this.f74518i[1]) {
                this.f74519a.m94532t(DialogC20211n.this.f74518i[0], DialogC20211n.this.f74518i[1]);
                DialogC20211n dialogC20211n3 = DialogC20211n.this;
                dialogC20211n3.f74512c = dialogC20211n3.f74518i[1];
            } else {
                if (DialogC20211n.this.f74511b != DialogC20211n.this.f74515f[0] || min >= DialogC20211n.this.f74515f[1]) {
                    DialogC20211n.this.f74512c = min;
                    return;
                }
                this.f74519a.m94532t(DialogC20211n.this.f74515f[0], DialogC20211n.this.f74515f[1]);
                DialogC20211n dialogC20211n4 = DialogC20211n.this;
                dialogC20211n4.f74512c = dialogC20211n4.f74515f[1];
            }
        }

        @Override // com.chaoxing.pickerview.view.C23500d.c
        /* renamed from: b */
        public void mo78338b(int hour) {
            if (DialogC20211n.this.f74514e) {
                if (!DialogC20211n.this.f74517h && hour < DialogC20211n.this.f74518i[0]) {
                    this.f74519a.m94532t(DialogC20211n.this.f74518i[0], DialogC20211n.this.f74518i[1]);
                    DialogC20211n dialogC20211n = DialogC20211n.this;
                    dialogC20211n.f74511b = dialogC20211n.f74518i[0];
                } else if (hour > DialogC20211n.this.f74516g[0]) {
                    this.f74519a.m94532t(DialogC20211n.this.f74516g[0], DialogC20211n.this.f74516g[1]);
                    DialogC20211n dialogC20211n2 = DialogC20211n.this;
                    dialogC20211n2.f74511b = dialogC20211n2.f74516g[0];
                } else {
                    DialogC20211n.this.f74511b = hour;
                }
            } else if (!DialogC20211n.this.f74517h && hour < DialogC20211n.this.f74518i[0]) {
                this.f74519a.m94532t(DialogC20211n.this.f74518i[0], DialogC20211n.this.f74518i[1]);
                DialogC20211n dialogC20211n3 = DialogC20211n.this;
                dialogC20211n3.f74511b = dialogC20211n3.f74518i[0];
            } else if (hour < DialogC20211n.this.f74515f[0]) {
                this.f74519a.m94532t(DialogC20211n.this.f74515f[0], DialogC20211n.this.f74515f[1]);
                DialogC20211n dialogC20211n4 = DialogC20211n.this;
                dialogC20211n4.f74511b = dialogC20211n4.f74515f[0];
            } else {
                DialogC20211n.this.f74511b = hour;
            }
            mo78337a(DialogC20211n.this.f74513d);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.n$b */
    public static class b {

        /* renamed from: a */
        public final Context f74521a;

        /* renamed from: b */
        public View.OnClickListener f74522b;

        /* renamed from: c */
        public boolean f74523c;

        /* renamed from: d */
        public int[] f74524d;

        /* renamed from: e */
        public int[] f74525e;

        /* renamed from: f */
        public boolean f74526f;

        /* renamed from: f */
        public DialogC20211n m80069f() {
            return new DialogC20211n(this.f74521a, this, null);
        }

        /* renamed from: g */
        public b m80070g(boolean isAutoPunchCard) {
            this.f74526f = isAutoPunchCard;
            return this;
        }

        /* renamed from: h */
        public b m80071h(View.OnClickListener onClickListener) {
            this.f74522b = onClickListener;
            return this;
        }

        /* renamed from: i */
        public b m80072i(boolean selectStartTime) {
            this.f74523c = selectStartTime;
            return this;
        }

        /* renamed from: j */
        public b m80073j(int[] hourMinEnd) {
            this.f74525e = hourMinEnd;
            return this;
        }

        /* renamed from: k */
        public b m80074k(int[] hourMinStart) {
            this.f74524d = hourMinStart;
            return this;
        }

        public b(Context context) {
            this.f74521a = context;
        }
    }

    public /* synthetic */ DialogC20211n(Context context, b bVar, a aVar) {
        this(context, bVar);
    }

    public DialogC20211n(@NonNull Context context, b builder) {
        super(context, C8207R.style.bottom_dialog_style);
        this.f74510a = builder.f74522b;
        this.f74514e = builder.f74523c;
        this.f74516g = builder.f74525e;
        this.f74515f = builder.f74524d;
        this.f74517h = builder.f74526f;
    }

    /* renamed from: j */
    public int[] m80061j() {
        return new int[]{this.f74511b, this.f74512c};
    }

    /* renamed from: l */
    public final void m80063l() {
        Button button = (Button) findViewById(C8207R.id.btnCancel);
        Button button2 = (Button) findViewById(C8207R.id.btnSubmit);
        View.OnClickListener onClickListener = this.f74510a;
        if (onClickListener != null) {
            button.setOnClickListener(onClickListener);
            button2.setOnClickListener(this.f74510a);
        }
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            window.setAttributes(attributes);
        }
        C23500d c23500d = new C23500d((WheelView) findViewById(C8207R.id.hour), (WheelView) findViewById(C8207R.id.min));
        c23500d.m94516d(Boolean.FALSE);
        c23500d.m94523k(17);
        c23500d.m94524l(17);
        c23500d.m94528p(17);
        c23500d.m94518f(true);
        c23500d.m94525m("  ", " ");
        c23500d.m94530r(50);
        c23500d.m94531s(50);
        this.f74518i = m80062k();
        boolean z11 = false;
        if (this.f74514e) {
            int[] iArr = this.f74515f;
            int i11 = iArr[0];
            this.f74511b = i11;
            int i12 = iArr[1];
            this.f74512c = i12;
            c23500d.m94532t(i11, i12);
        } else {
            int[] iArr2 = this.f74516g;
            int i13 = iArr2[0];
            this.f74511b = i13;
            int i14 = iArr2[1];
            this.f74512c = i14;
            c23500d.m94532t(i13, i14);
        }
        if (!this.f74517h) {
            int[] iArr3 = this.f74515f;
            int i15 = iArr3[0];
            int[] iArr4 = this.f74518i;
            int i16 = iArr4[0];
            if (i15 > i16 || (i15 == i16 && iArr3[1] > iArr4[1])) {
                z11 = true;
            }
            if (this.f74514e && !z11) {
                this.f74515f = iArr4;
                this.f74511b = i16;
                int i17 = iArr4[1];
                this.f74512c = i17;
                c23500d.m94532t(i16, i17);
            }
        }
        c23500d.m94529q(new a(c23500d));
    }

    /* renamed from: k */
    public final int[] m80062k() throws NumberFormatException {
        String strM79289p = C20089e1.m79289p(getContext());
        int[] iArr = {18, 0};
        if (!C26117w.m106867s(strM79289p) && strM79289p.contains(",")) {
            String[] strArrSplit = strM79289p.split(",");
            int i11 = Integer.parseInt(strArrSplit[1]);
            int[] iArr2 = {Integer.parseInt(strArrSplit[0]), i11};
            this.f74513d = i11;
            return iArr2;
        }
        return iArr;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.bottom_timepicker_view);
        m80063l();
    }
}
