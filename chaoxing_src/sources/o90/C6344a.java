package o90;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechListener;
import com.iflytek.cloud.SpeechUtility;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.io.IOException;
import m90.C6252a;
import p026c2.C2656b;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6344a extends z895z {

    /* renamed from: a */
    private SpeechListener f19560a;

    /* renamed from: b */
    private C6345b f19561b;

    /* renamed from: c */
    private String f19562c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o90.a$a */
    public class a {

        /* renamed from: a */
        public byte[] f19563a;

        /* renamed from: b */
        public String f19564b;

        public a(byte[] bArr, String str) {
            this.f19563a = bArr;
            this.f19564b = str;
        }

        /* renamed from: a */
        public String m21162a() {
            return this.f19564b;
        }

        /* renamed from: b */
        public byte[] m21163b() {
            return this.f19563a;
        }
    }

    public C6344a(Context context, C6252a c6252a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.f19560a = null;
        this.f19561b = new C6345b();
        this.f19562c = null;
        setParams(c6252a);
    }

    /* renamed from: a */
    public void m21159a(SpeechListener speechListener) {
        this.f19560a = speechListener;
        sendMsg(11);
    }

    public String getClientID() {
        return null;
    }

    public String getSessionID() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m21160a(SpeechListener speechListener, String str) {
        setStatus(z895z.z235z.b);
        this.f19562c = "sch";
        this.f19560a = speechListener;
        sendMsg(obtainMessage(12, str));
    }

    public void onEnd(SpeechError speechError) {
        super.onEnd(speechError);
        if (this.f19560a != null && !((z895z) this).mUserCancel) {
            this.f19560a.onCompleted(speechError);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.iflytek.cloud.SpeechError */
    public void onMsgProcess(Message message) throws Throwable {
        byte[] bArrM21168e;
        super.onMsgProcess(message);
        if (SpeechUtility.getUtility() == null) {
            DebugLog.LogE("MscCommon process while utility is null!");
            exit(new SpeechError(20015));
            return;
        }
        switch (message.what) {
            case 10:
                a aVar = (a) message.obj;
                if (aVar.m21163b() != null && aVar.m21163b().length > 0) {
                    bArrM21168e = this.f19561b.m21168e(((z895z) this).mContext, aVar.m21162a(), aVar.m21163b(), this);
                    break;
                } else {
                    throw new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_VIDEO_CACHED_PACKETS);
                }
                break;
            case 11:
                bArrM21168e = this.f19561b.m21166c(((z895z) this).mContext, this);
                break;
            case 12:
                String str = (String) message.obj;
                if (!TextUtils.isEmpty(str)) {
                    setStatus(z895z.z235z.d);
                    bArrM21168e = this.f19561b.m21167d(((z895z) this).mContext, this, str);
                    break;
                } else {
                    throw new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_VIDEO_CACHED_PACKETS);
                }
            default:
                bArrM21168e = null;
                break;
        }
        if (bArrM21168e != null) {
            if (this.f19560a != null && !((z895z) this).mUserCancel) {
                this.f19560a.onBufferReceived(bArrM21168e);
            }
            exit((SpeechError) null);
            return;
        }
        throw new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_AUDIO_DECODER);
    }

    public C6344a(Context context, C6252a c6252a) {
        super(context);
        this.f19560a = null;
        this.f19561b = new C6345b();
        this.f19562c = null;
        setParams(c6252a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m21161a(SpeechListener speechListener, String str, byte[] bArr) {
        this.f19562c = "uup";
        this.f19560a = speechListener;
        sendMsg(obtainMessage(10, new a(bArr, str)));
    }

    /* renamed from: a */
    public SpeechError m21158a(String str, String str2) {
        this.f19562c = C2656b.f2129n;
        try {
            C6345b.m21164a(((z895z) this).mContext, str, str2, this);
            return null;
        } catch (IOException e10) {
            DebugLog.LogE(e10);
            SpeechError speechError = new SpeechError(IjkMediaPlayer.FFP_PROP_INT64_AUDIO_CACHED_PACKETS);
            DebugLog.LogD(getTag() + " occur Error = " + speechError.toString());
            return speechError;
        } catch (SpeechError e11) {
            DebugLog.LogE(e11);
            DebugLog.LogD(getTag() + " occur Error = " + e11.toString());
            return e11;
        } catch (Exception e12) {
            DebugLog.LogE(e12);
            SpeechError speechError2 = new SpeechError(21003);
            DebugLog.LogD(getTag() + " occur Error = " + speechError2.toString());
            return speechError2;
        }
    }
}
