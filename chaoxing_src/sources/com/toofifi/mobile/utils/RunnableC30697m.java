package com.toofifi.mobile.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.MediaStore;
import android.util.Log;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.toofifi.mobile.C30454R;
import com.toofifi.mobile.base.C30496d;
import ht.C33688c;
import java.util.HashMap;
import t20.C40137h;
import u20.InterfaceC40426f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.toofifi.mobile.utils.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class RunnableC30697m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f117368a;

    /* renamed from: a */
    final /* synthetic */ HashMap f117369a;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

    public RunnableC30697m(Context context, HashMap map) {
        this.f117368a = context;
        this.f117369a = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        NBSRunnableInstrumentation.preRunMethod(this);
        ContentResolver contentResolver = this.f117368a.getContentResolver();
        Cursor cursorQuery = contentResolver.query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, new String[]{"_id", "_data", "_display_name", "title", "duration", "datetaken", "_size"}, "mime_type like 'video/%' and _size > 0 ", null, "datetaken desc");
        Log.e("ThumbUtils", cursorQuery.getCount() + "");
        String string = this.f117368a.getText(C30454R.string.video_all).toString();
        this.f117369a.put(string, new C40137h(string, string, cursorQuery.getCount()));
        while (cursorQuery.moveToNext()) {
            int i11 = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
            String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
            String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("title"));
            int i12 = cursorQuery.getInt(cursorQuery.getColumnIndex("duration"));
            long j11 = cursorQuery.getLong(cursorQuery.getColumnIndex("datetaken"));
            Log.e("ThumbUtils", string2 + ", duration = " + i12);
            Cursor cursorQuery2 = contentResolver.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, new String[]{C33688c.d.f128909b, "_data"}, "video_id=?", new String[]{i11 + ""}, null);
            String string5 = "";
            while (cursorQuery2.moveToNext()) {
                string5 = cursorQuery2.getString(cursorQuery2.getColumnIndex("_data"));
            }
            cursorQuery2.close();
            ((C40137h) this.f117369a.get(string)).f146293d.add(new C40137h.c(string5, string2, string3, string4, i12, j11));
        }
        cursorQuery.close();
        C30496d.m123640d().m123646g(InterfaceC40426f.f147483Z);
        NBSRunnableInstrumentation.sufRunMethod(this);
    }
}
