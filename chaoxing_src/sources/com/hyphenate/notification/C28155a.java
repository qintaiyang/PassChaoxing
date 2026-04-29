package com.hyphenate.notification;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.hyphenate.notification.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C28155a {

    /* renamed from: o */
    private static final boolean f105709o = true;

    /* renamed from: p */
    private static final int f105710p = 0;

    /* renamed from: m */
    private Context f105723m;

    /* renamed from: a */
    private final int f105711a = -1;

    /* renamed from: b */
    private final int f105712b = -6710887;

    /* renamed from: c */
    private final int f105713c = -570425344;

    /* renamed from: d */
    private final int f105714d = -1979711488;

    /* renamed from: e */
    private final int f105715e = -1;

    /* renamed from: f */
    private final int f105716f = -6710887;

    /* renamed from: g */
    private final int f105717g = -16777216;

    /* renamed from: h */
    private final int f105718h = -10066330;

    /* renamed from: i */
    private final String f105719i = "fakeContentTitle";

    /* renamed from: j */
    private final String f105720j = "fakeContentText";

    /* renamed from: k */
    private int f105721k = 0;

    /* renamed from: l */
    private int f105722l = 0;

    /* renamed from: n */
    private String f105724n = "";

    /* renamed from: a */
    private static boolean m113119a(int i11) {
        return i11 >= 128;
    }

    /* renamed from: b */
    public static C28155a m113122b(Context context) {
        return new C28155a(context).m113132b();
    }

    /* renamed from: c */
    public C28155a m113135c() {
        m113125b(m113118a(this.f105723m));
        m113123b("end ->" + toString());
        return this;
    }

    /* renamed from: f */
    private void m113128f() {
        this.f105724n = "BySdkVersion";
        this.f105721k = -570425344;
        this.f105722l = -1979711488;
    }

    /* renamed from: a */
    public C28155a m113130a(RemoteViews remoteViews, int i11) {
        remoteViews.setTextColor(i11, this.f105722l);
        return this;
    }

    /* renamed from: b */
    public C28155a m113133b(RemoteViews remoteViews, int i11) {
        remoteViews.setTextColor(i11, this.f105721k);
        return this;
    }

    /* renamed from: e */
    public C28155a m113137e() {
        m113127c(m113118a(this.f105723m));
        m113123b("end ->" + toString());
        return this;
    }

    /* renamed from: g */
    public int m113138g() {
        return this.f105722l;
    }

    /* renamed from: h */
    public int m113139h() {
        return this.f105721k;
    }

    public String toString() {
        return "NotificationTextColorCompat." + this.f105724n + "\ncontentTitleColor=#" + Integer.toHexString(this.f105721k) + "\ncontentTextColor=#" + Integer.toHexString(this.f105722l) + "";
    }

    public C28155a(Context context) {
        this.f105723m = context;
        m113123b("start ->" + toString());
    }

    /* renamed from: a */
    public C28155a m113131a(RemoteViews remoteViews, int... iArr) {
        for (int i11 : iArr) {
            remoteViews.setTextColor(i11, this.f105722l);
        }
        return this;
    }

    /* renamed from: b */
    public C28155a m113134b(RemoteViews remoteViews, int... iArr) {
        for (int i11 : iArr) {
            remoteViews.setTextColor(i11, this.f105721k);
        }
        return this;
    }

    /* renamed from: d */
    public C28155a m113136d() {
        m113128f();
        m113123b("end ->" + toString());
        return this;
    }

    /* renamed from: c */
    private boolean m113127c(RemoteViews remoteViews) {
        m113123b("fetchNotificationTextColorByText");
        this.f105724n = "ByText";
        if (remoteViews != null) {
            try {
                View viewApply = remoteViews.apply(this.f105723m, new FrameLayout(this.f105723m));
                Stack stack = new Stack();
                stack.push(viewApply);
                TextView textView = null;
                TextView textView2 = null;
                while (!stack.isEmpty()) {
                    View view = (View) stack.pop();
                    if (view instanceof TextView) {
                        TextView textView3 = (TextView) view;
                        CharSequence text = textView3.getText();
                        if (TextUtils.equals("fakeContentTitle", text)) {
                            m113123b("fetchNotificationTextColorByText -> contentTitleTextView -> OK");
                            textView = textView3;
                        } else if (TextUtils.equals("fakeContentText", text)) {
                            m113123b("fetchNotificationTextColorByText -> contentTextTextView -> OK");
                            textView2 = textView3;
                        }
                        if (textView != null && textView2 != null) {
                            break;
                        }
                    }
                    if (view instanceof ViewGroup) {
                        ViewGroup viewGroup = (ViewGroup) view;
                        int childCount = viewGroup.getChildCount();
                        for (int i11 = 0; i11 < childCount; i11++) {
                            stack.push(viewGroup.getChildAt(i11));
                        }
                    }
                }
                stack.clear();
                return m113121a(textView, textView2);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: a */
    public C28155a m113129a() {
        m113120a(m113118a(this.f105723m));
        m113123b("end ->" + toString());
        return this;
    }

    /* renamed from: b */
    public C28155a m113132b() {
        RemoteViews remoteViewsM113118a = m113118a(this.f105723m);
        if (!m113127c(remoteViewsM113118a) && !m113125b(remoteViewsM113118a) && !m113120a(remoteViewsM113118a)) {
            m113128f();
        }
        m113123b("end ->" + toString());
        return this;
    }

    /* renamed from: a */
    private boolean m113120a(RemoteViews remoteViews) {
        this.f105724n = "ByAnyTextView";
        if (remoteViews != null) {
            try {
                if (remoteViews.getLayoutId() > 0) {
                    TextView textView = null;
                    View viewInflate = LayoutInflater.from(this.f105723m).inflate(remoteViews.getLayoutId(), (ViewGroup) null);
                    Stack stack = new Stack();
                    stack.push(viewInflate);
                    while (true) {
                        if (stack.isEmpty()) {
                            break;
                        }
                        View view = (View) stack.pop();
                        if (view instanceof TextView) {
                            textView = (TextView) view;
                            break;
                        }
                        if (view instanceof ViewGroup) {
                            ViewGroup viewGroup = (ViewGroup) view;
                            int childCount = viewGroup.getChildCount();
                            for (int i11 = 0; i11 < childCount; i11++) {
                                stack.push(viewGroup.getChildAt(i11));
                            }
                        }
                    }
                    stack.clear();
                    if (textView != null) {
                        if (m113124b(textView.getTextColors().getDefaultColor())) {
                            this.f105721k = -1;
                            this.f105722l = -6710887;
                            return true;
                        }
                        this.f105721k = -570425344;
                        this.f105722l = -1979711488;
                        return true;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return false;
    }

    /* renamed from: b */
    private boolean m113125b(RemoteViews remoteViews) {
        m113123b("fetchNotificationTextColorById");
        this.f105724n = "ById";
        try {
            int iM113117a = m113117a("text");
            m113123b("systemNotificationContentId -> #" + Integer.toHexString(iM113117a));
            if (remoteViews == null || remoteViews.getLayoutId() <= 0) {
                return false;
            }
            View viewInflate = LayoutInflater.from(this.f105723m).inflate(remoteViews.getLayoutId(), (ViewGroup) null);
            View viewFindViewById = viewInflate.findViewById(R.id.title);
            return m113121a(viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null, iM113117a > 0 ? (TextView) viewInflate.findViewById(iM113117a) : null);
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    private void m113123b(String str) {
        Log.d("NotifTxtColorCompat", str);
    }

    /* renamed from: b */
    private static boolean m113124b(int i11) {
        return m113119a(m113126c(i11));
    }

    /* renamed from: c */
    private static int m113126c(int i11) {
        return (int) ((((Color.red(i11) + Color.green(i11)) + Color.blue(i11)) / 3.0f) + 0.5f);
    }

    /* renamed from: a */
    private boolean m113121a(TextView textView, TextView textView2) {
        if (textView != null) {
            this.f105721k = textView.getTextColors().getDefaultColor();
        }
        if (textView2 != null) {
            this.f105722l = textView2.getTextColors().getDefaultColor();
        }
        m113123b("checkAndGuessColor-> beforeGuess->" + toString());
        int i11 = this.f105721k;
        if (i11 != 0 && this.f105722l != 0) {
            return true;
        }
        if (i11 != 0) {
            if (m113124b(i11)) {
                this.f105722l = -6710887;
            } else {
                this.f105722l = -10066330;
            }
            return true;
        }
        int i12 = this.f105722l;
        if (i12 == 0) {
            return false;
        }
        if (m113124b(i12)) {
            this.f105721k = -1;
        } else {
            this.f105721k = -16777216;
        }
        return true;
    }

    /* renamed from: a */
    private RemoteViews m113118a(Context context) {
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContentTitle("fakeContentTitle").setContentText("fakeContentText").setTicker("fackTicker").setSmallIcon(R.drawable.stat_sys_warning);
        return builder.getNotification().contentView;
    }

    /* renamed from: a */
    public static int m113117a(String str) throws NoSuchFieldException, SecurityException {
        int identifier = Resources.getSystem().getIdentifier(str, "id", "android");
        if (identifier > 0) {
            return identifier;
        }
        try {
            Field field = Class.forName("com.android.internal.R$id").getField(str);
            field.setAccessible(true);
            return field.getInt(null);
        } catch (Exception unused) {
            return 0;
        }
    }
}
