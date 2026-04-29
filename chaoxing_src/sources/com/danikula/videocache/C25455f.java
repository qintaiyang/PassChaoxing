package com.danikula.videocache;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25455f {

    /* renamed from: d */
    public static final Pattern f97009d = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");

    /* renamed from: e */
    public static final Pattern f97010e = Pattern.compile("GET /(.*) HTTP");

    /* renamed from: a */
    public final String f97011a;

    /* renamed from: b */
    public final long f97012b;

    /* renamed from: c */
    public final boolean f97013c;

    /* renamed from: c */
    public static C25455f m104111c(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (TextUtils.isEmpty(line)) {
                return new C25455f(sb2.toString());
            }
            sb2.append(line);
            sb2.append('\n');
        }
    }

    /* renamed from: a */
    public final long m104112a(String str) {
        Matcher matcher = f97009d.matcher(str);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        return -1L;
    }

    /* renamed from: b */
    public final String m104113b(String str) {
        Matcher matcher = f97010e.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new IllegalArgumentException("Invalid request `" + str + "`: url not found!");
    }

    @NonNull
    public String toString() {
        return "GetRequest{rangeOffset=" + this.f97012b + ", partial=" + this.f97013c + ", uri='" + this.f97011a + "'}";
    }

    public C25455f(String str) {
        boolean z11;
        C25472n.m104208d(str);
        long jM104112a = m104112a(str);
        this.f97012b = Math.max(0L, jM104112a);
        if (jM104112a >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f97013c = z11;
        this.f97011a = m104113b(str);
    }
}
