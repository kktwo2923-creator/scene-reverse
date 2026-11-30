package a;

import android.content.Context;
import android.content.SharedPreferences;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ActivatedStateModel;
import com.omarea.model.ActivationCodeResponse;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;

/* loaded from: classes.dex */
public final class c3 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f65a;
    public final b3 b;

    public c3(Context context) {
        xk1.A(context, "context");
        this.f65a = context;
        fq fqVar = Scene.e;
        this.b = new b3(nv1.u());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0182 A[Catch: all -> 0x00b0, Exception -> 0x00b4, TRY_LEAVE, TryCatch #13 {Exception -> 0x00b4, all -> 0x00b0, blocks: (B:134:0x00ab, B:135:0x016e, B:139:0x0182), top: B:133:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c3 A[Catch: all -> 0x00fe, TryCatch #12 {all -> 0x00fe, blocks: (B:72:0x01e9, B:74:0x0221, B:76:0x0227, B:78:0x022f, B:81:0x023d, B:83:0x024a, B:90:0x0281, B:92:0x0289, B:94:0x0296, B:96:0x02a6, B:98:0x02ae, B:103:0x02b9, B:106:0x02c3, B:109:0x02fb, B:111:0x030a, B:113:0x0312, B:115:0x031e, B:117:0x0326, B:118:0x0335, B:120:0x033b, B:126:0x03bd, B:145:0x01b7, B:147:0x01c3, B:151:0x01f4, B:184:0x00ed, B:186:0x00f3, B:189:0x010b, B:191:0x010f, B:194:0x0124), top: B:183:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01f4 A[Catch: all -> 0x00fe, TryCatch #12 {all -> 0x00fe, blocks: (B:72:0x01e9, B:74:0x0221, B:76:0x0227, B:78:0x022f, B:81:0x023d, B:83:0x024a, B:90:0x0281, B:92:0x0289, B:94:0x0296, B:96:0x02a6, B:98:0x02ae, B:103:0x02b9, B:106:0x02c3, B:109:0x02fb, B:111:0x030a, B:113:0x0312, B:115:0x031e, B:117:0x0326, B:118:0x0335, B:120:0x033b, B:126:0x03bd, B:145:0x01b7, B:147:0x01c3, B:151:0x01f4, B:184:0x00ed, B:186:0x00f3, B:189:0x010b, B:191:0x010f, B:194:0x0124), top: B:183:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0360 A[Catch: all -> 0x0040, TryCatch #1 {all -> 0x0040, blocks: (B:13:0x003b, B:17:0x0045, B:24:0x035a, B:26:0x0360, B:28:0x0369, B:35:0x0398, B:38:0x03dc, B:40:0x0420, B:47:0x03f5, B:49:0x03fd, B:51:0x0403, B:53:0x0418, B:64:0x026d), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03dc A[Catch: all -> 0x0040, TRY_ENTER, TryCatch #1 {all -> 0x0040, blocks: (B:13:0x003b, B:17:0x0045, B:24:0x035a, B:26:0x0360, B:28:0x0369, B:35:0x0398, B:38:0x03dc, B:40:0x0420, B:47:0x03f5, B:49:0x03fd, B:51:0x0403, B:53:0x0418, B:64:0x026d), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0420 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #1 {all -> 0x0040, blocks: (B:13:0x003b, B:17:0x0045, B:24:0x035a, B:26:0x0360, B:28:0x0369, B:35:0x0398, B:38:0x03dc, B:40:0x0420, B:47:0x03f5, B:49:0x03fd, B:51:0x0403, B:53:0x0418, B:64:0x026d), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x026d A[Catch: all -> 0x0040, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0040, blocks: (B:13:0x003b, B:17:0x0045, B:24:0x035a, B:26:0x0360, B:28:0x0369, B:35:0x0398, B:38:0x03dc, B:40:0x0420, B:47:0x03f5, B:49:0x03fd, B:51:0x0403, B:53:0x0418, B:64:0x026d), top: B:7:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0221 A[Catch: all -> 0x00fe, TryCatch #12 {all -> 0x00fe, blocks: (B:72:0x01e9, B:74:0x0221, B:76:0x0227, B:78:0x022f, B:81:0x023d, B:83:0x024a, B:90:0x0281, B:92:0x0289, B:94:0x0296, B:96:0x02a6, B:98:0x02ae, B:103:0x02b9, B:106:0x02c3, B:109:0x02fb, B:111:0x030a, B:113:0x0312, B:115:0x031e, B:117:0x0326, B:118:0x0335, B:120:0x033b, B:126:0x03bd, B:145:0x01b7, B:147:0x01c3, B:151:0x01f4, B:184:0x00ed, B:186:0x00f3, B:189:0x010b, B:191:0x010f, B:194:0x0124), top: B:183:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022f A[Catch: all -> 0x00fe, TRY_LEAVE, TryCatch #12 {all -> 0x00fe, blocks: (B:72:0x01e9, B:74:0x0221, B:76:0x0227, B:78:0x022f, B:81:0x023d, B:83:0x024a, B:90:0x0281, B:92:0x0289, B:94:0x0296, B:96:0x02a6, B:98:0x02ae, B:103:0x02b9, B:106:0x02c3, B:109:0x02fb, B:111:0x030a, B:113:0x0312, B:115:0x031e, B:117:0x0326, B:118:0x0335, B:120:0x033b, B:126:0x03bd, B:145:0x01b7, B:147:0x01c3, B:151:0x01f4, B:184:0x00ed, B:186:0x00f3, B:189:0x010b, B:191:0x010f, B:194:0x0124), top: B:183:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(kg kgVar, kz kzVar) {
        a3 a3Var;
        int i;
        SharedPreferences E;
        String str;
        kg kgVar2;
        String str2;
        SharedPreferences sharedPreferences;
        int i2;
        ActivationCodeResponse activationCodeResponse;
        ActivationCodeResponse o;
        kg kgVar3;
        String str3;
        jw0 jw0Var;
        int i3;
        c3 c3Var;
        int i4;
        kg kgVar4;
        int i5;
        c3 c3Var2;
        String str4;
        String str5;
        int i6;
        String str6;
        String str7;
        kg kgVar5;
        boolean z;
        c3 c3Var3;
        jw0 jw0Var2;
        c3 c3Var4 = this;
        c3 c3Var5 = "\n";
        try {
            if (kzVar instanceof a3) {
                a3Var = (a3) kzVar;
                int i7 = a3Var.n;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    a3Var.n = i7 - Integer.MIN_VALUE;
                    Object obj = a3Var.l;
                    m00 m00Var = m00.c;
                    i = a3Var.n;
                    ur1 ur1Var = ur1.f627a;
                    switch (i) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            xk1.B1(obj);
                            fq fqVar = Scene.e;
                            E = nv1.E();
                            String string = nv1.E().getString("random_id2", "");
                            str = string == null ? "" : string;
                            if (str.length() == 0) {
                                xk1.o1(str);
                            }
                            try {
                                try {
                                    o = new ji1(nv1.u()).o();
                                } catch (Exception e) {
                                    e = e;
                                    kgVar2 = kgVar;
                                    c3Var4 = this;
                                    str2 = str;
                                    sharedPreferences = E;
                                    i2 = 0;
                                    activationCodeResponse = null;
                                }
                                if (o != null) {
                                    try {
                                        try {
                                            if (!o.getPass()) {
                                                if (o.getExpired()) {
                                                }
                                            }
                                            String codeStr = o.getCodeStr();
                                            try {
                                                xk1.o1(codeStr);
                                                xk1.p1(o.getType());
                                                String account = o.getAccount();
                                                if (account.length() == 0) {
                                                    account = null;
                                                }
                                                xk1.v1("user_name", account);
                                                kgVar3 = kgVar;
                                                str = codeStr;
                                                activationCodeResponse = o;
                                                str3 = null;
                                                jw0Var = null;
                                                i3 = 0;
                                            } catch (Exception e2) {
                                                e = e2;
                                                str2 = codeStr;
                                                activationCodeResponse = o;
                                                sharedPreferences = E;
                                                i2 = 0;
                                                kgVar2 = kgVar;
                                                f30 f30Var = f30.f142a;
                                                if (xk1.g(f30.u(), "root")) {
                                                    kg kgVar6 = kgVar2;
                                                    fq fqVar2 = Scene.e;
                                                    nv1.Y(c3Var4.f65a.getString(R.string.license_sync_failure) + e.getMessage(), 0);
                                                    E = sharedPreferences;
                                                    str = str2;
                                                    kgVar3 = kgVar6;
                                                    str3 = null;
                                                    jw0Var = null;
                                                    i3 = 1;
                                                    if (str3 == null) {
                                                    }
                                                    if (str3 == null) {
                                                    }
                                                    z = false;
                                                    if (i3 != 0) {
                                                    }
                                                    if (kgVar3 != null) {
                                                    }
                                                    c3Var2.b.b();
                                                    return ur1Var;
                                                }
                                                a3Var.f = c3Var4;
                                                a3Var.g = kgVar2;
                                                a3Var.h = sharedPreferences;
                                                a3Var.i = str2;
                                                a3Var.j = activationCodeResponse;
                                                a3Var.k = i2;
                                                a3Var.n = 2;
                                                kg kgVar7 = kgVar2;
                                                int i8 = i2;
                                                obj = q30.L1(za0.b, new n20(2, null), a3Var);
                                                if (obj == m00Var) {
                                                    return m00Var;
                                                }
                                                kgVar4 = kgVar7;
                                                i5 = i8;
                                                str3 = (String) obj;
                                                i3 = i5;
                                                jw0Var = null;
                                                kg kgVar8 = kgVar4;
                                                E = sharedPreferences;
                                                str = str2;
                                                kgVar3 = kgVar8;
                                                if (str3 == null) {
                                                }
                                                if (str3 == null) {
                                                }
                                                z = false;
                                                if (i3 != 0) {
                                                }
                                                if (kgVar3 != null) {
                                                }
                                                c3Var2.b.b();
                                                return ur1Var;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            kgVar2 = kgVar;
                                            activationCodeResponse = o;
                                            str2 = str;
                                            sharedPreferences = E;
                                            i2 = 0;
                                            f30 f30Var2 = f30.f142a;
                                            if (xk1.g(f30.u(), "root")) {
                                            }
                                        }
                                        if (str3 == null && str.length() > 0) {
                                            f30 f30Var3 = f30.f142a;
                                            str3 = f30.g(str);
                                        }
                                        if (str3 == null) {
                                            str5 = "\n";
                                            int i9 = i3;
                                            if (am1.d2(str3, "success")) {
                                                E.edit().putString("working_mode", "root").apply();
                                                if (kgVar3 == null) {
                                                    c3Var2 = c3Var4;
                                                    if (jw0Var != null) {
                                                    }
                                                    c3Var2.b.b();
                                                    return ur1Var;
                                                }
                                                a3Var.f = c3Var4;
                                                a3Var.g = jw0Var;
                                                a3Var.h = null;
                                                a3Var.i = null;
                                                a3Var.j = null;
                                                a3Var.n = 3;
                                                Object i10 = ActivityStartSplash.i(kgVar3.f313a, a3Var);
                                                if (i10 != m00Var) {
                                                    i10 = ur1Var;
                                                }
                                                if (i10 == m00Var) {
                                                    return m00Var;
                                                }
                                                c3Var3 = c3Var4;
                                                jw0Var2 = jw0Var;
                                                jw0Var = jw0Var2;
                                                c3Var2 = c3Var3;
                                                if (jw0Var != null) {
                                                    xk1.o1(jw0Var.n("code"));
                                                    xk1.p1(jw0Var.n("type"));
                                                }
                                                c3Var2.b.b();
                                                return ur1Var;
                                            }
                                            if (am1.d2(str3, "expired")) {
                                                E.edit().remove("working_mode").apply();
                                                if (jw0Var != null) {
                                                    xk1.o1(jw0Var.n("code"));
                                                    xk1.p1(jw0Var.n("type"));
                                                }
                                                String account2 = activationCodeResponse != null ? activationCodeResponse.getAccount() : null;
                                                if (account2 != null && account2.length() != 0) {
                                                    if ((activationCodeResponse != null ? activationCodeResponse.getExpiry_time() : 0L) > 0) {
                                                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                                                        xk1.x(activationCodeResponse);
                                                        String format = simpleDateFormat.format(new Date(activationCodeResponse.getExpiry_time()));
                                                        String string2 = c3Var4.f65a.getString(R.string.license_msg_expired3);
                                                        xk1.z(string2, "context.getString(R.string.license_msg_expired3)");
                                                        str4 = String.format(string2, Arrays.copyOf(new Object[]{format}, 1));
                                                        xk1.z(str4, "format(format, *args)");
                                                        c3Var2 = c3Var4;
                                                        i3 = i9;
                                                    }
                                                }
                                                str4 = c3Var4.f65a.getString(R.string.license_msg_expired);
                                                c3Var2 = c3Var4;
                                                i3 = i9;
                                            } else if (am1.d2(str3, "not-you") || am1.d2(str3, "invalid")) {
                                                E.edit().remove("working_mode").apply();
                                                str4 = c3Var4.f65a.getString(R.string.license_msg_invalid);
                                                c3Var2 = c3Var4;
                                                i3 = i9;
                                            } else {
                                                if (xk1.g(str3, "error")) {
                                                    str4 = c3Var4.f65a.getString(R.string.license_launch_failure);
                                                    c3Var2 = c3Var4;
                                                    i3 = i9;
                                                    z = true;
                                                    if (i3 != 0) {
                                                        fq fqVar3 = Scene.e;
                                                        String string3 = c3Var2.f65a.getString(R.string.license_sync_timeout);
                                                        xk1.z(string3, "context.getString(R.string.license_sync_timeout)");
                                                        nv1.Y(string3, 1);
                                                    } else if (str4 == null) {
                                                        String code = activationCodeResponse != null ? activationCodeResponse.getCode() : null;
                                                        if (code == null || code.length() == 0) {
                                                            fq fqVar4 = Scene.e;
                                                            String string4 = c3Var2.f65a.getString(R.string.license_no_response);
                                                            xk1.z(string4, "context.getString(R.string.license_no_response)");
                                                            nv1.Y(string4, 0);
                                                        }
                                                    } else {
                                                        fq fqVar5 = Scene.e;
                                                        nv1.Y(str4, 0);
                                                    }
                                                    if (kgVar3 != null) {
                                                        a3Var.f = c3Var2;
                                                        a3Var.g = null;
                                                        a3Var.h = null;
                                                        a3Var.i = null;
                                                        a3Var.j = null;
                                                        a3Var.n = 6;
                                                        j40 j40Var = za0.f763a;
                                                        Object L1 = q30.L1(a11.f10a, new jg(kgVar3.f313a, null, z), a3Var);
                                                        if (L1 != m00Var) {
                                                            L1 = ur1Var;
                                                        }
                                                        if (L1 == m00Var) {
                                                            return m00Var;
                                                        }
                                                    }
                                                    c3Var2.b.b();
                                                    return ur1Var;
                                                }
                                                if (xk1.g(str3, "")) {
                                                    f30 f30Var4 = f30.f142a;
                                                    a3Var.f = c3Var4;
                                                    a3Var.g = kgVar3;
                                                    a3Var.h = str;
                                                    a3Var.i = activationCodeResponse;
                                                    a3Var.j = str3;
                                                    i6 = i9;
                                                    a3Var.k = i6;
                                                    a3Var.n = 4;
                                                    Object S = f30Var4.S(a3Var);
                                                    if (S == m00Var) {
                                                        return m00Var;
                                                    }
                                                    str6 = str3;
                                                    obj = S;
                                                    str7 = str;
                                                    kgVar5 = kgVar3;
                                                    c3Var2 = c3Var4;
                                                    if (!xk1.g(obj, "root")) {
                                                        f30 f30Var5 = f30.f142a;
                                                        f30.m("killall scene-daemon");
                                                        if (kgVar5 != null) {
                                                            a3Var.f = c3Var2;
                                                            a3Var.g = null;
                                                            a3Var.h = null;
                                                            a3Var.i = null;
                                                            a3Var.j = null;
                                                            a3Var.n = 5;
                                                            j40 j40Var2 = za0.f763a;
                                                            Object L12 = q30.L1(a11.f10a, new jg(kgVar5.f313a, null, true), a3Var);
                                                            if (L12 != m00Var) {
                                                                L12 = ur1Var;
                                                            }
                                                            if (L12 == m00Var) {
                                                                return m00Var;
                                                            }
                                                        }
                                                        c3Var2.b.b();
                                                        return ur1Var;
                                                    }
                                                    i3 = i6;
                                                    str3 = str6;
                                                    str = str7;
                                                    kgVar3 = kgVar5;
                                                    String string5 = c3Var2.f65a.getString(R.string.license_unable_to_activate);
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append(string5);
                                                    String str8 = str5;
                                                    sb.append(str8);
                                                    sb.append(str);
                                                    sb.append(str8);
                                                    sb.append(str3);
                                                    str4 = sb.toString();
                                                } else {
                                                    c3Var2 = c3Var4;
                                                    i3 = i9;
                                                    String string52 = c3Var2.f65a.getString(R.string.license_unable_to_activate);
                                                    StringBuilder sb2 = new StringBuilder();
                                                    sb2.append(string52);
                                                    String str82 = str5;
                                                    sb2.append(str82);
                                                    sb2.append(str);
                                                    sb2.append(str82);
                                                    sb2.append(str3);
                                                    str4 = sb2.toString();
                                                }
                                            }
                                        } else {
                                            c3Var2 = c3Var4;
                                            str4 = null;
                                        }
                                        z = false;
                                        if (i3 != 0) {
                                        }
                                        if (kgVar3 != null) {
                                        }
                                        c3Var2.b.b();
                                        return ur1Var;
                                    } catch (Throwable th) {
                                        th = th;
                                        c3Var5 = c3Var4;
                                        c3Var5.b.b();
                                        throw th;
                                    }
                                }
                                try {
                                    f30 f30Var6 = f30.f142a;
                                } catch (Exception e4) {
                                    e = e4;
                                    kgVar2 = kgVar;
                                }
                                if (xk1.g(f30.u(), "root")) {
                                    a3Var.f = c3Var4;
                                    kgVar2 = kgVar;
                                    try {
                                        a3Var.g = kgVar2;
                                        a3Var.h = E;
                                        a3Var.i = str;
                                        a3Var.j = o;
                                        a3Var.k = 0;
                                        a3Var.n = 1;
                                        obj = q30.L1(za0.b, new n20(2, null), a3Var);
                                    } catch (Exception e5) {
                                        e = e5;
                                        c3Var4 = this;
                                        activationCodeResponse = o;
                                        str2 = str;
                                        sharedPreferences = E;
                                        i2 = 0;
                                        f30 f30Var22 = f30.f142a;
                                        if (xk1.g(f30.u(), "root")) {
                                        }
                                    }
                                    if (obj == m00Var) {
                                        return m00Var;
                                    }
                                    c3Var = this;
                                    kgVar3 = kgVar2;
                                    i4 = 0;
                                    jw0 jw0Var3 = new jw0((String) obj);
                                    str3 = jw0Var3.n("result");
                                    if (str3.length() == 0) {
                                        if (!xk1.g(str3, "empty")) {
                                            c3Var4 = c3Var;
                                            activationCodeResponse = o;
                                            i3 = i4;
                                            jw0Var = jw0Var3;
                                            if (str3 == null) {
                                                f30 f30Var32 = f30.f142a;
                                                str3 = f30.g(str);
                                            }
                                            if (str3 == null) {
                                            }
                                            z = false;
                                            if (i3 != 0) {
                                            }
                                            if (kgVar3 != null) {
                                            }
                                            c3Var2.b.b();
                                            return ur1Var;
                                        }
                                    }
                                    c3Var4 = c3Var;
                                    str3 = null;
                                    activationCodeResponse = o;
                                    i3 = i4;
                                    jw0Var = null;
                                    if (str3 == null) {
                                    }
                                    if (str3 == null) {
                                    }
                                    z = false;
                                    if (i3 != 0) {
                                    }
                                    if (kgVar3 != null) {
                                    }
                                    c3Var2.b.b();
                                    return ur1Var;
                                }
                                c3Var4 = this;
                                kgVar3 = kgVar;
                                activationCodeResponse = o;
                                str3 = null;
                                jw0Var = null;
                                i3 = 0;
                                if (str3 == null) {
                                }
                                if (str3 == null) {
                                }
                                z = false;
                                if (i3 != 0) {
                                }
                                if (kgVar3 != null) {
                                }
                                c3Var2.b.b();
                                return ur1Var;
                            } catch (Throwable th2) {
                                th = th2;
                                c3Var5 = this;
                            }
                            break;
                        case 1:
                            i4 = a3Var.k;
                            o = (ActivationCodeResponse) a3Var.j;
                            str = (String) a3Var.i;
                            E = (SharedPreferences) a3Var.h;
                            kgVar3 = (kg) a3Var.g;
                            c3Var = a3Var.f;
                            try {
                                xk1.B1(obj);
                                jw0 jw0Var32 = new jw0((String) obj);
                                str3 = jw0Var32.n("result");
                                if (str3.length() == 0) {
                                }
                                c3Var4 = c3Var;
                                str3 = null;
                                activationCodeResponse = o;
                                i3 = i4;
                                jw0Var = null;
                            } catch (Exception e6) {
                                e = e6;
                                c3Var4 = c3Var;
                                activationCodeResponse = o;
                                i2 = i4;
                                kgVar2 = kgVar3;
                                str2 = str;
                                sharedPreferences = E;
                                f30 f30Var222 = f30.f142a;
                                if (xk1.g(f30.u(), "root")) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                c3Var5 = c3Var;
                                c3Var5.b.b();
                                throw th;
                            }
                            if (str3 == null) {
                            }
                            if (str3 == null) {
                            }
                            z = false;
                            if (i3 != 0) {
                            }
                            if (kgVar3 != null) {
                            }
                            c3Var2.b.b();
                            return ur1Var;
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            i5 = a3Var.k;
                            activationCodeResponse = (ActivationCodeResponse) a3Var.j;
                            str2 = (String) a3Var.i;
                            sharedPreferences = (SharedPreferences) a3Var.h;
                            kgVar4 = (kg) a3Var.g;
                            c3 c3Var6 = a3Var.f;
                            try {
                                xk1.B1(obj);
                                c3Var4 = c3Var6;
                                str3 = (String) obj;
                                i3 = i5;
                                jw0Var = null;
                                kg kgVar82 = kgVar4;
                                E = sharedPreferences;
                                str = str2;
                                kgVar3 = kgVar82;
                                if (str3 == null) {
                                }
                                if (str3 == null) {
                                }
                                z = false;
                                if (i3 != 0) {
                                }
                                if (kgVar3 != null) {
                                }
                                c3Var2.b.b();
                                return ur1Var;
                            } catch (Throwable th4) {
                                th = th4;
                                c3Var5 = c3Var6;
                                c3Var5.b.b();
                                throw th;
                            }
                        case 3:
                            jw0Var2 = (jw0) a3Var.g;
                            c3Var3 = a3Var.f;
                            try {
                                xk1.B1(obj);
                                jw0Var = jw0Var2;
                                c3Var2 = c3Var3;
                                if (jw0Var != null) {
                                }
                                c3Var2.b.b();
                                return ur1Var;
                            } catch (Throwable th5) {
                                th = th5;
                                c3Var5 = c3Var3;
                                c3Var5.b.b();
                                throw th;
                            }
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            i6 = a3Var.k;
                            str6 = (String) a3Var.j;
                            activationCodeResponse = (ActivationCodeResponse) a3Var.i;
                            str7 = (String) a3Var.h;
                            kgVar5 = (kg) a3Var.g;
                            c3 c3Var7 = a3Var.f;
                            try {
                                xk1.B1(obj);
                                str5 = "\n";
                                c3Var2 = c3Var7;
                                if (!xk1.g(obj, "root")) {
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                c3Var5 = c3Var7;
                                c3Var5.b.b();
                                throw th;
                            }
                            break;
                        case 5:
                            c3Var2 = a3Var.f;
                            xk1.B1(obj);
                            c3Var2.b.b();
                            return ur1Var;
                        case ShellHandlerBase.EVENT_WRITE /* 6 */:
                            c3Var2 = a3Var.f;
                            xk1.B1(obj);
                            c3Var2.b.b();
                            return ur1Var;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
            switch (i) {
            }
        } catch (Throwable th7) {
            th = th7;
        }
        a3Var = new a3(c3Var4, kzVar);
        Object obj2 = a3Var.l;
        m00 m00Var2 = m00.c;
        i = a3Var.n;
        ur1 ur1Var2 = ur1.f627a;
    }

    public final ActivatedStateModel b(String str) {
        String stVar = this.b.toString();
        if (am1.d2(stVar, "success@")) {
            try {
                String substring = stVar.substring(am1.i2(stVar, '@', false, 6) + 1);
                xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                long parseLong = Long.parseLong(substring);
                if (parseLong < 1000000000000L) {
                    parseLong *= 1000;
                }
                String format = new SimpleDateFormat("yyyy-MM-dd").format(new Date(parseLong));
                ActivatedStateModel activatedStateModel = new ActivatedStateModel();
                activatedStateModel.setActivated(true);
                activatedStateModel.setText(str + format);
                return activatedStateModel;
            } catch (Exception unused) {
                ActivatedStateModel activatedStateModel2 = new ActivatedStateModel();
                activatedStateModel2.setActivated(false);
                activatedStateModel2.setText(str.concat("??"));
                return activatedStateModel2;
            }
        }
        boolean g = xk1.g(stVar, "expired");
        Context context = this.f65a;
        if (g) {
            xk1.o1(null);
            xk1.p1(null);
            ActivatedStateModel activatedStateModel3 = new ActivatedStateModel();
            activatedStateModel3.setActivated(false);
            String string = context.getString(R.string.license_state_expired);
            xk1.z(string, "context.getString(R.string.license_state_expired)");
            activatedStateModel3.setText(string);
            return activatedStateModel3;
        }
        if (xk1.g(stVar, "empty")) {
            ActivatedStateModel activatedStateModel4 = new ActivatedStateModel();
            activatedStateModel4.setActivated(false);
            String string2 = context.getString(R.string.license_state_not_activated);
            xk1.z(string2, "context.getString(R.stri…ense_state_not_activated)");
            activatedStateModel4.setText(string2);
            return activatedStateModel4;
        }
        if (xk1.g(stVar, "invalid") || xk1.g(stVar, "not-you")) {
            ActivatedStateModel activatedStateModel5 = new ActivatedStateModel();
            activatedStateModel5.setActivated(false);
            String string3 = context.getString(R.string.license_state_invalid);
            xk1.z(string3, "context.getString(R.string.license_state_invalid)");
            activatedStateModel5.setText(string3);
            return activatedStateModel5;
        }
        ActivatedStateModel activatedStateModel6 = new ActivatedStateModel();
        activatedStateModel6.setActivated(false);
        String string4 = context.getString(R.string.license_state_unknown);
        xk1.z(string4, "context.getString(R.string.license_state_unknown)");
        activatedStateModel6.setText(string4);
        return activatedStateModel6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r0.equals("trial") == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0092, code lost:
    
        r2 = r5.getString(com.omarea.vtools.R.string.license_expiry);
        a.xk1.z(r2, "context.getString(R.string.license_expiry)");
        r2 = b(r2);
        r3 = r5.getString(com.omarea.vtools.R.string.license_trial);
        a.xk1.z(r3, "context.getString(R.string.license_trial)");
        r2.setTypeName(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008f, code lost:
    
        if (r0.equals("") == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ActivatedStateModel c() {
        ActivatedStateModel b;
        fq fqVar = Scene.e;
        String string = nv1.E().getString("activate_v2_type", "");
        Context context = this.f65a;
        if (string != null) {
            int hashCode = string.hashCode();
            if (hashCode != -1177318867) {
                if (hashCode != 0) {
                    if (hashCode != 92909918) {
                        if (hashCode != 110628630) {
                            if (hashCode == 758264126 && string.equals("perpetual")) {
                                String string2 = context.getString(R.string.license_expiry);
                                xk1.z(string2, "context.getString(R.string.license_expiry)");
                                b = b(string2);
                                b.setPermanent(true);
                                String string3 = context.getString(R.string.license_perpetual);
                                xk1.z(string3, "context.getString(R.string.license_perpetual)");
                                b.setTypeName(string3);
                            }
                        }
                    } else if (string.equals("alpha")) {
                        String string4 = context.getString(R.string.license_expiry);
                        xk1.z(string4, "context.getString(R.string.license_expiry)");
                        b = b(string4);
                        String string5 = context.getString(R.string.license_alpha);
                        xk1.z(string5, "context.getString(R.string.license_alpha)");
                        b.setTypeName(string5);
                    }
                }
            } else if (string.equals("account")) {
                String string6 = context.getString(R.string.license_next_cycle);
                xk1.z(string6, "context.getString(R.string.license_next_cycle)");
                b = b(string6);
                String string7 = context.getString(R.string.license_account);
                xk1.z(string7, "context.getString(R.string.license_account)");
                b.setTypeName(string7);
            }
            b.setType(string);
            b.setPermanent(xk1.g(string, "perpetual"));
            return b;
        }
        String string8 = context.getString(R.string.license_expiry);
        xk1.z(string8, "context.getString(R.string.license_expiry)");
        b = b(string8);
        String string9 = context.getString(R.string.license_free);
        xk1.z(string9, "context.getString(R.string.license_free)");
        b.setTypeName(string9);
        b.setType(string);
        b.setPermanent(xk1.g(string, "perpetual"));
        return b;
    }
}
