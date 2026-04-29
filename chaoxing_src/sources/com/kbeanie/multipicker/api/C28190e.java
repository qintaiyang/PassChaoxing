package com.kbeanie.multipicker.api;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.util.Log;
import androidx.activity.C0264s;
import androidx.fragment.app.Fragment;
import com.kbeanie.multipicker.api.entity.ChosenContact;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import com.kbeanie.multipicker.core.AbstractC28202b;
import ky.InterfaceC37273b;
import ly.C37572d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.kbeanie.multipicker.api.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28190e extends AbstractC28202b {

    /* renamed from: l */
    public static final String f106120l = "e";

    /* renamed from: k */
    public InterfaceC37273b f106121k;

    public C28190e(Activity activity) {
        super(activity, InterfaceC28199i.f106140f);
    }

    public C28190e(Fragment fragment) {
        super(fragment, InterfaceC28199i.f106140f);
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: i */
    public String mo113356i() throws PickerException {
        Intent intent = new Intent("android.intent.action.PICK");
        intent.setType("vnd.android.cursor.dir/contact");
        Bundle bundle = this.f106167g;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        m113435j(intent, InterfaceC28199i.f106140f);
        return null;
    }

    @Override // com.kbeanie.multipicker.core.AbstractC28202b
    /* renamed from: q */
    public void mo113357q(Intent intent) {
        if (intent == null || intent.getData() == null || !C0264s.m968a(intent.getData())) {
            return;
        }
        Uri data = intent.getData();
        C37572d.m154496a(f106120l, "submit: " + data);
        m113369u(data);
    }

    /* renamed from: s */
    public final int m113367s(int i11) {
        Cursor cursorQuery = m113429c().getContentResolver().query(ContactsContract.RawContacts.CONTENT_URI, new String[]{"_id"}, "contact_id = ?", new String[]{i11 + ""}, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            i = cursorQuery.moveToFirst() ? cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("_id")) : -1;
            cursorQuery.close();
        }
        return i;
    }

    /* renamed from: u */
    public final void m113369u(Uri uri) {
        int i11;
        ChosenContact chosenContact = new ChosenContact();
        chosenContact.setRequestId(this.f106165e);
        Cursor cursorQuery = m113429c().getContentResolver().query(uri, new String[]{"display_name", "photo_uri", "_id"}, null, null, null);
        if (cursorQuery.moveToFirst()) {
            i11 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("_id"));
            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("display_name"));
            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("photo_uri"));
            chosenContact.setDisplayName(string);
            chosenContact.setPhotoUri(string2);
        } else {
            i11 = 0;
        }
        int iM113367s = m113367s(i11);
        if (iM113367s == -1) {
            this.f106121k.onError("Contact Not found - Error - Please report to developer");
            return;
        }
        Cursor cursorQuery2 = m113429c().getContentResolver().query(ContactsContract.Data.CONTENT_URI, new String[]{"mimetype", "data1"}, "raw_contact_id = ?", new String[]{iM113367s + ""}, null);
        while (cursorQuery2.moveToNext()) {
            try {
                try {
                    String string3 = cursorQuery2.getString(0);
                    String string4 = cursorQuery2.getString(1);
                    if (string3.equals("vnd.android.cursor.item/name")) {
                        chosenContact.setDisplayName(string4);
                    }
                    if (string3.equals("vnd.android.cursor.item/phone_v2")) {
                        chosenContact.addPhone(string4);
                    }
                    if (string3.equals("vnd.android.cursor.item/email_v2")) {
                        chosenContact.addEmail(string4);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } catch (Throwable th2) {
                cursorQuery2.close();
                throw th2;
            }
        }
        cursorQuery2.close();
        cursorQuery.close();
        try {
            InterfaceC37273b interfaceC37273b = this.f106121k;
            if (interfaceC37273b != null) {
                interfaceC37273b.m153237N2(chosenContact);
            }
        } catch (NullPointerException e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: v */
    public void m113370v(InterfaceC37273b interfaceC37273b) {
        this.f106121k = interfaceC37273b;
    }

    public C28190e(android.app.Fragment fragment) {
        super(fragment, InterfaceC28199i.f106140f);
    }

    /* renamed from: r */
    private void m113366r() {
        boolean z11;
        if (m113429c().checkCallingOrSelfPermission("android.permission.READ_CONTACTS") == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        String str = f106120l;
        C37572d.m154496a(str, "checkIfPermissionsAvailable: In Manifest(READ_CONTACTS): " + z11);
        if (z11) {
            return;
        }
        Log.e(str, "android.permission.READ_CONTACTS permission is missing in manifest file");
        throw new RuntimeException("Permissions missing in Manifest");
    }

    /* renamed from: t */
    public void m113368t() {
        try {
            m113366r();
            mo113356i();
        } catch (PickerException e11) {
            e11.printStackTrace();
            InterfaceC37273b interfaceC37273b = this.f106121k;
            if (interfaceC37273b != null) {
                interfaceC37273b.onError(e11.getMessage());
            }
        }
    }
}
