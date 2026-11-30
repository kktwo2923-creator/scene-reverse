package a;

import android.content.Context;
import android.os.Build;
import com.omarea.model.ActivationCodeResponse;
import com.omarea.model.LoginResponse;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.FutureTask;

/* loaded from: classes.dex */
public final class ji1 extends nu0 {
    public final Context e;

    public ji1(Context context) {
        xk1.A(context, "context");
        this.e = context;
    }

    public static jw0 n() {
        f30 f30Var = f30.f142a;
        jw0 p = f30.p(1000L, "device-id", "");
        if (p != null) {
            p.o(Build.MODEL, "product_model");
            p.o(Build.PRODUCT, "product_name");
            p.o(Build.BRAND, "product_brand");
            p.o(Build.MANUFACTURER, "product_manufacturer");
            p.o(Build.DEVICE, "product_device");
            p.o(mz.w(), "machine");
        }
        return p;
    }

    public static String r(String str) {
        xk1.A(str, "password");
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            xk1.z(messageDigest, "getInstance(\"MD5\")");
            byte[] bytes = str.getBytes(gv.f197a);
            xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] digest = messageDigest.digest(bytes);
            xk1.z(digest, "instance.digest(password.toByteArray())");
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                stringBuffer.append(hexString);
            }
            String stringBuffer2 = stringBuffer.toString();
            xk1.z(stringBuffer2, "sb.toString()");
            return stringBuffer2;
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    public final FutureTask m(String str) {
        xk1.A(str, "uid");
        FutureTask futureTask = new FutureTask(new lu0(this, str, "", 1));
        q30.K0(q30.b(za0.b), null, new di1(futureTask, null), 3);
        return futureTask;
    }

    public final ActivationCodeResponse o() {
        jw0 n = n();
        f30 f30Var = f30.f142a;
        String o = f30.o();
        long time = new Date().getTime();
        Object obj = null;
        if (n != null) {
            jw0 jw0Var = new jw0();
            jw0Var.o(n, "device");
            Locale p = p();
            if (p != null) {
                jw0Var.o(p.getLanguage(), "locale");
            }
            if (o != null) {
                jw0Var.o(o, "scene_version");
            }
            jw0Var.f295a.put("request_time", Long.valueOf(time));
            String i = i(ga1.j() + "/release-activate2?t=" + time, jw0Var, 5L);
            if (i != null) {
                String f = f(i);
                new ActivationCodeResponse();
                if (f.length() != 0) {
                    jw0 jw0Var2 = new jw0(f);
                    if (!up1.b(jw0Var2)) {
                        obj = up1.f(jw0Var2, ActivationCodeResponse.class);
                    }
                }
                ActivationCodeResponse activationCodeResponse = (ActivationCodeResponse) obj;
                activationCodeResponse.setDetail(f);
                return activationCodeResponse;
            }
            new xg1().m(true);
        }
        return null;
    }

    public final Locale p() {
        return this.e.getResources().getConfiguration().getLocales().get(0);
    }

    public final LoginResponse q(String str, String str2) {
        xk1.A(str, "uid");
        xk1.A(str2, "password");
        jw0 n = n();
        f30 f30Var = f30.f142a;
        String o = f30.o();
        if (n == null) {
            LoginResponse loginResponse = new LoginResponse();
            loginResponse.setError("无法获取设备标识");
            return loginResponse;
        }
        long time = new Date().getTime();
        String str3 = ga1.j() + "/account-bind?t=" + time;
        jw0 jw0Var = new jw0();
        Locale p = p();
        if (p != null) {
            jw0Var.o(p.getLanguage(), "locale");
        }
        if (o != null) {
            jw0Var.o(o, "scene_version");
        }
        jw0Var.o(str, "uid");
        jw0Var.o(r(str2), "password");
        jw0Var.o(n, "device_info");
        jw0Var.f295a.put("request_time", Long.valueOf(time));
        jw0 h = nu0.h(this, str3, jw0Var);
        if (h != null) {
            try {
                new LoginResponse();
                Object f = up1.f(h, LoginResponse.class);
                String jw0Var2 = h.toString();
                xk1.z(jw0Var2, "response.toString()");
                ((LoginResponse) f).setDetail(jw0Var2);
                return (LoginResponse) f;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
