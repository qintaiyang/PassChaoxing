package com.xiaomi.push;

import android.os.Build;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.service.C32164ar;
import com.xiaomi.push.service.C32170ax;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;
import org.joda.time.DateTimeConstants;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.eu */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31997eu {

    /* renamed from: a */
    private int f122648a;

    /* renamed from: a */
    private C32001ey f122649a;

    /* renamed from: a */
    private OutputStream f122650a;

    /* renamed from: a */
    private byte[] f122653a;

    /* renamed from: b */
    private int f122654b;

    /* renamed from: a */
    ByteBuffer f122651a = ByteBuffer.allocate(2048);

    /* renamed from: b */
    private ByteBuffer f122655b = ByteBuffer.allocate(4);

    /* renamed from: a */
    private Adler32 f122652a = new Adler32();

    /* renamed from: a */
    public int m129600a(C31994er c31994er) throws IOException {
        int iMo129585c = c31994er.mo129585c();
        if (iMo129585c > 32768) {
            AbstractC31818b.m128227a("Blob size=" + iMo129585c + " should be less than 32768 Drop blob chid=" + c31994er.m129564a() + " id=" + c31994er.m129590e());
            return 0;
        }
        this.f122651a.clear();
        int i11 = iMo129585c + 12;
        if (i11 > this.f122651a.capacity() || this.f122651a.capacity() > 4096) {
            this.f122651a = ByteBuffer.allocate(i11);
        }
        this.f122651a.putShort((short) -15618);
        this.f122651a.putShort((short) 5);
        this.f122651a.putInt(iMo129585c);
        int iPosition = this.f122651a.position();
        this.f122651a = c31994er.mo129567a(this.f122651a);
        if (!"CONN".equals(c31994er.m129566a())) {
            if (this.f122653a == null) {
                this.f122653a = this.f122649a.m129628a();
            }
            C32164ar.m130879a(this.f122653a, this.f122651a.array(), true, iPosition, iMo129585c);
        }
        this.f122652a.reset();
        this.f122652a.update(this.f122651a.array(), 0, this.f122651a.position());
        this.f122655b.putInt(0, (int) this.f122652a.getValue());
        this.f122650a.write(this.f122651a.array(), 0, this.f122651a.position());
        this.f122650a.write(this.f122655b.array(), 0, 4);
        this.f122650a.flush();
        int iPosition2 = this.f122651a.position() + 4;
        AbstractC31818b.m128239c("[Slim] Wrote {cmd=" + c31994er.m129566a() + ";chid=" + c31994er.m129564a() + ";len=" + iPosition2 + C37850f.f139769d);
        return iPosition2;
    }

    /* renamed from: b */
    public void m129602b() throws IOException {
        C31994er c31994er = new C31994er();
        c31994er.m129573a("CLOSE", (String) null);
        m129600a(c31994er);
        this.f122650a.close();
    }

    public C31997eu(OutputStream outputStream, C32001ey c32001ey) {
        this.f122650a = new BufferedOutputStream(outputStream);
        this.f122649a = c32001ey;
        TimeZone timeZone = TimeZone.getDefault();
        this.f122648a = timeZone.getRawOffset() / DateTimeConstants.MILLIS_PER_HOUR;
        this.f122654b = timeZone.useDaylightTime() ? 1 : 0;
    }

    /* renamed from: a */
    public void m129601a() throws IOException {
        C31965dp.e eVar = new C31965dp.e();
        eVar.m129300a(106);
        eVar.m129303a(C32098k.m130575a());
        eVar.m129309b(C32106r.m130598a());
        eVar.m129314c(C32170ax.m130900a());
        eVar.m129307b(48);
        eVar.m129319d(this.f122649a.m129652b());
        eVar.m129323e(this.f122649a.mo129643a());
        eVar.m129327f(Locale.getDefault().toString());
        int i11 = Build.VERSION.SDK_INT;
        eVar.m129313c(i11);
        eVar.m129318d(C32030g.m129806a(this.f122649a.m129685a(), "com.xiaomi.xmsf"));
        byte[] bArrMo129671a = this.f122649a.m129642a().mo129671a();
        if (bArrMo129671a != null) {
            eVar.m129302a(C31965dp.b.m129254a(bArrMo129671a));
        }
        C31994er c31994er = new C31994er();
        c31994er.m129569a(0);
        c31994er.m129573a("CONN", (String) null);
        c31994er.m129571a(0L, "xiaomi.com", null);
        c31994er.m129575a(eVar.m129471a(), (String) null);
        m129600a(c31994er);
        AbstractC31818b.m128227a("[slim] open conn: andver=" + i11 + " sdk=48 tz=" + this.f122648a + Constants.COLON_SEPARATOR + this.f122654b + " Model=" + C32098k.m130575a() + " os=" + Build.VERSION.INCREMENTAL);
    }
}
