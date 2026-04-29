package w20;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.nfc.FormatException;
import android.nfc.NdefMessage;
import android.nfc.NdefRecord;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: w20.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41108b {

    /* renamed from: e */
    public static final int f149267e = 1;

    /* renamed from: f */
    public static final int f149268f = 2;

    /* renamed from: g */
    public static final int f149269g = 3;

    /* renamed from: h */
    public static final int f149270h = 4;

    /* renamed from: i */
    public static final int f149271i = 5;

    /* renamed from: j */
    public static final String f149272j = "com.toofifi.mobile";

    /* renamed from: k */
    public static final int f149273k = 33554432;

    /* renamed from: a */
    public NfcAdapter f149274a;

    /* renamed from: b */
    public PendingIntent f149275b;

    /* renamed from: c */
    public InterfaceC41107a f149276c;

    /* renamed from: d */
    public Activity f149277d;

    /* renamed from: h */
    public final int m166206h(NdefRecord[] ndefRecordArr, String[] strArr) {
        String strM166198i;
        String[] strArrSplit;
        int length = ndefRecordArr.length;
        NdefRecord ndefRecord = null;
        NdefRecord ndefRecord2 = null;
        for (NdefRecord ndefRecord3 : ndefRecordArr) {
            if (ndefRecord3.getTnf() == 4) {
                ndefRecord2 = ndefRecord3;
            } else if (ndefRecord3.getTnf() == 1 && Arrays.toString(NdefRecord.RTD_TEXT).equals(Arrays.toString(ndefRecord3.getType()))) {
                try {
                    new String(ndefRecord3.getType(), "UTF-8");
                    new String(ndefRecord3.getPayload(), "UTF-8");
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
                ndefRecord = ndefRecord3;
            }
        }
        if (ndefRecord != null && ndefRecord2 != null) {
            try {
                if (!this.f149277d.getPackageName().equalsIgnoreCase(new String(ndefRecord2.getPayload(), "UTF-8")) || (strM166198i = m166198i(ndefRecord)) == null || (strArrSplit = strM166198i.split("\n", -1)) == null || strArrSplit.length != 2) {
                    return 4;
                }
                String str = strArrSplit[0];
                strArr[0] = str;
                strArr[1] = strArrSplit[1];
                if (TextUtils.isEmpty(str)) {
                    return 5;
                }
                if (TextUtils.isEmpty(strArr[1])) {
                    strArr[1] = "";
                }
                return 0;
            } catch (UnsupportedEncodingException e12) {
                e12.printStackTrace();
            }
        }
        return 4;
    }

    /* renamed from: a */
    public final NdefRecord m166199a(String str) {
        byte[] bytes = Locale.CHINA.getLanguage().getBytes(Charset.forName("US-ASCII"));
        byte[] bytes2 = str.getBytes(Charset.forName("UTF-8"));
        int length = bytes.length;
        byte[] bArr = new byte[bytes2.length + 1];
        bArr[0] = 4;
        System.arraycopy(bytes2, 0, bArr, 1, bytes2.length);
        return new NdefRecord((short) 1, NdefRecord.RTD_URI, new byte[0], bArr);
    }

    /* renamed from: b */
    public final NdefRecord m166200b(String str) {
        byte[] bytes = Locale.CHINA.getLanguage().getBytes(Charset.forName("US-ASCII"));
        byte[] bytes2 = str.getBytes(Charset.forName("UTF-8"));
        char length = (char) bytes.length;
        byte[] bArr = new byte[bytes.length + 1 + bytes2.length];
        bArr[0] = (byte) length;
        System.arraycopy(bytes, 0, bArr, 1, bytes.length);
        System.arraycopy(bytes2, 0, bArr, bytes.length + 1, bytes2.length);
        return new NdefRecord((short) 1, NdefRecord.RTD_TEXT, new byte[0], bArr);
    }

    /* renamed from: c */
    public void m166201c() {
        NfcAdapter nfcAdapter = this.f149274a;
        if (nfcAdapter != null) {
            nfcAdapter.disableForegroundDispatch(this.f149277d);
        }
    }

    /* renamed from: d */
    public void m166202d() {
        NfcAdapter nfcAdapter = this.f149274a;
        if (nfcAdapter != null) {
            nfcAdapter.enableForegroundDispatch(this.f149277d, this.f149275b, null, null);
        }
    }

    /* renamed from: e */
    public void m166203e(Activity activity, Class<?> cls) {
        Intent intent;
        int i11;
        this.f149277d = activity;
        this.f149274a = NfcAdapter.getDefaultAdapter(activity);
        if (Build.VERSION.SDK_INT >= 31) {
            intent = new Intent(activity, cls);
            i11 = 33554432;
        } else {
            intent = new Intent(activity, cls);
            i11 = 1073741824;
        }
        this.f149275b = PendingIntent.getActivity(activity, 0, intent, i11);
    }

    /* renamed from: f */
    public boolean m166204f() {
        NfcAdapter nfcAdapter = this.f149274a;
        if (nfcAdapter != null) {
            return nfcAdapter.isEnabled();
        }
        return false;
    }

    /* renamed from: g */
    public boolean m166205g() {
        return this.f149274a != null;
    }

    /* renamed from: j */
    public void m166207j(Intent intent) {
        NdefMessage[] ndefMessageArr;
        if (this.f149276c != null && "android.nfc.action.NDEF_DISCOVERED".equals(intent.getAction())) {
            Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("android.nfc.extra.NDEF_MESSAGES");
            if (parcelableArrayExtra != null) {
                ndefMessageArr = new NdefMessage[parcelableArrayExtra.length];
                for (int i11 = 0; i11 < parcelableArrayExtra.length; i11++) {
                    ndefMessageArr[i11] = (NdefMessage) parcelableArrayExtra[i11];
                }
            } else {
                ndefMessageArr = null;
            }
            try {
                if (ndefMessageArr == null) {
                    this.f149276c.mo124254M2(4);
                    return;
                }
                String[] strArr = new String[2];
                int iM166206h = m166206h(ndefMessageArr[0].getRecords(), strArr);
                if (iM166206h == 0) {
                    this.f149276c.mo124260X3(strArr[0], strArr[1]);
                } else {
                    this.f149276c.mo124254M2(iM166206h);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: k */
    public void m166208k(InterfaceC41107a interfaceC41107a) {
        this.f149276c = interfaceC41107a;
    }

    /* renamed from: l */
    public int m166209l(Intent intent, String str, String str2, String str3) throws IOException, FormatException {
        if (str == null || str2 == null) {
            return 4;
        }
        try {
            Ndef ndef = Ndef.get((Tag) intent.getParcelableExtra("android.nfc.extra.TAG"));
            ndef.connect();
            int maxSize = ndef.getMaxSize();
            NdefMessage ndefMessage = new NdefMessage(new NdefRecord[]{m166200b(str + "\n" + str2), NdefRecord.createApplicationRecord(this.f149277d.getPackageName()), m166199a(str3)});
            Log.d("NFCReader", "writeNfcTag ：maxlength = " + maxSize + ", dataLength = " + ndefMessage.getByteArrayLength());
            ndef.writeNdefMessage(ndefMessage);
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 3;
        }
    }

    /* renamed from: i */
    public static String m166198i(NdefRecord ndefRecord) {
        String str;
        if (ndefRecord.getTnf() != 1 || !Arrays.equals(ndefRecord.getType(), NdefRecord.RTD_TEXT)) {
            return null;
        }
        byte[] payload = ndefRecord.getPayload();
        byte b11 = payload[0];
        if ((b11 & 128) == 0) {
            str = "UTF-8";
        } else {
            str = "UTF-16";
        }
        int i11 = b11 & 63;
        return new String(payload, i11 + 1, (payload.length - i11) - 1, str);
    }
}
