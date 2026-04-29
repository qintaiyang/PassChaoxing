package com.toofifi.mobile.utils;

import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.C30496d;
import java.io.File;
import java.util.HashMap;
import t20.C40137h;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.utils.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC30698n implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f117370a;

    /* renamed from: a */
    final /* synthetic */ HashMap f117371a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30698n(Context context, HashMap map) {
        this.f117370a = context;
        this.f117371a = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iLastIndexOf;
        NBSRunnableInstrumentation.preRunMethod(this);
        Cursor cursorQuery = this.f117370a.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "_display_name", "title", "artist", "album", "_display_name", "duration"}, null, null, "title_key");
        Log.e("ThumbUtils", cursorQuery.getCount() + "");
        String string = this.f117370a.getText(C30454R.string.audio_all).toString();
        this.f117371a.put(string, new C40137h(string, string, cursorQuery.getCount()));
        while (cursorQuery.moveToNext()) {
            cursorQuery.getPosition();
            cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
            String string5 = cursorQuery.getString(cursorQuery.getColumnIndex("artist"));
            String string6 = cursorQuery.getString(cursorQuery.getColumnIndex("album"));
            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("duration"));
            Log.e("ThumbUtils", string2);
            if (string3 == null && (iLastIndexOf = string2.lastIndexOf(File.separator)) != -1) {
                string3 = string2.substring(iLastIndexOf + 1, string2.length());
            }
            String str = string3;
            if (i11 > 0) {
                ((C40137h) this.f117371a.get(string)).f146294e.add(new C40137h.a(string2, str, string4, string5, string6, i11));
            } else {
                C40137h c40137h = (C40137h) this.f117371a.get(string);
                c40137h.f146295f--;
            }
        }
        cursorQuery.close();
        C30496d.m123640d().m123646g(InterfaceC40426f.f147483Z);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
