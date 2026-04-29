package com.chaoxing.mobile.chat.util;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import java.util.ArrayList;
import p540e9.C32778a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.util.e0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C10012e0 {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.util.e0$a */
    public class a implements C40279a.h {

        /* renamed from: a */
        public final /* synthetic */ String f33493a;

        /* renamed from: b */
        public final /* synthetic */ Context f33494b;

        /* renamed from: c */
        public final /* synthetic */ String f33495c;

        /* renamed from: d */
        public final /* synthetic */ String f33496d;

        public a(final String val$phoneCall, final Context val$context, final String val$phone, final String val$phoneCopy) {
            this.f33493a = val$phoneCall;
            this.f33494b = val$context;
            this.f33495c = val$phone;
            this.f33496d = val$phoneCopy;
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (TextUtils.equals(item, this.f33493a)) {
                C10012e0.m38212d(this.f33494b, this.f33495c);
            } else if (TextUtils.equals(item, this.f33496d)) {
                C10012e0.m38213e(this.f33494b, this.f33495c);
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* renamed from: c */
    public static void m38211c(Context context, String phone) {
        Intent intent = new Intent("android.intent.action.INSERT", Uri.withAppendedPath(Uri.parse("content://com.android.contacts"), "contacts"));
        intent.setType("vnd.android.cursor.dir/person");
        intent.setType("vnd.android.cursor.dir/contact");
        intent.setType("vnd.android.cursor.dir/raw_contact");
        intent.putExtra("phone", phone);
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static void m38212d(Context context, String mphone) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mphone));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* renamed from: h */
    public static void m38216h(Context context, String mphone) {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("smsto:" + mphone));
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: e */
    public static void m38213e(Context context, String text) {
        C32778a.m133243c(context).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(context, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: f */
    public static void m38214f(Context context, String email) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("plain/text");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{email});
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(Intent.createChooser(intent, "发送"));
    }

    /* renamed from: g */
    public static void m38215g(View rootView, final String phone) throws Resources.NotFoundException {
        C8162a.m31301a(rootView);
        Context context = rootView.getContext();
        C40279a c40279a = new C40279a();
        ArrayList arrayList = new ArrayList();
        String string = context.getResources().getString(C8207R.string.chat_phone_call);
        String string2 = context.getResources().getString(C8207R.string.chat_phone_copy);
        arrayList.add(string);
        arrayList.add(string2);
        c40279a.m163560j(context, arrayList, phone);
        c40279a.m163576z(rootView);
        c40279a.m163574x(new a(string, context, phone, string2));
    }
}
