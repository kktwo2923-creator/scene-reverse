package com.omarea.vtools.activities;

import a.am1;
import a.d90;
import a.ex0;
import a.f30;
import a.fd1;
import a.gu1;
import a.gv;
import a.kx;
import a.lx0;
import a.mj1;
import a.mw;
import a.nv1;
import a.p5;
import a.p80;
import a.sq;
import a.u80;
import a.ud0;
import a.va1;
import a.vh;
import a.w31;
import a.w80;
import a.wk1;
import a.xk1;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import com.omarea.vtools.R;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class ActivityMiuiThermal extends p5 {
    public static final /* synthetic */ ex0[] j;
    public final gu1 d = xk1.o(this, R.id.thermal_config);
    public final gu1 e = xk1.o(this, R.id.thermal_btn_more);
    public final int f = 1;
    public String g = "";
    public boolean h = true;
    public final w31 i = new w31();

    static {
        va1 va1Var = new va1(ActivityMiuiThermal.class, "thermal_config", "getThermal_config()Landroid/widget/EditText;");
        fd1.f150a.getClass();
        j = new ex0[]{va1Var, new va1(ActivityMiuiThermal.class, "thermal_btn_more", "getThermal_btn_more()Landroid/widget/ImageView;")};
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        String obj;
        super.onActivityResult(i, i2, intent);
        if (i != this.f || intent == null || intent.getExtras() == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        xk1.x(extras);
        String string = extras.getString("file");
        xk1.x(string);
        if (am1.z2(string, "thermal")) {
            Toast.makeText(this, getString(R.string.miui_thermal_invalid), 1).show();
            return;
        }
        this.g = string;
        setTitle(string);
        try {
            r();
            this.h = true;
        } catch (Exception unused) {
            if (am1.z2(this.g, "/data")) {
                String str = this.g;
                xk1.A(str, "path");
                lx0 lx0Var = lx0.f363a;
                obj = lx0.d(str);
            } else {
                obj = am1.D2(new String(xk1.X0(new File(this.g)), gv.f197a)).toString();
            }
            ((EditText) this.d.a(j[0])).setText(obj);
            this.h = false;
        }
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_miui_thermal);
        setBackArrow();
        ((ImageView) this.e.a(j[1])).setOnClickListener(new mw(22, this));
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        u80 m;
        xk1.A(menuItem, "item");
        int itemId = menuItem.getItemId();
        if (itemId == R.id.action_open) {
            CharSequence[] textArray = getApplicationContext().getResources().getTextArray(R.array.config_start_dir_options);
            xk1.z(textArray, "applicationContext.resou…config_start_dir_options)");
            ArrayList arrayList = new ArrayList(sq.n2(textArray));
            f30 f30Var = f30.f142a;
            if (!xk1.g(f30.u(), "root")) {
                arrayList.removeLast();
            }
            ArrayList arrayList2 = new ArrayList(sq.Y1(arrayList, 10));
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    xk1.A1();
                    throw null;
                }
                CharSequence charSequence = (CharSequence) next;
                mj1 mj1Var = new mj1();
                mj1Var.a(charSequence != null ? charSequence.toString() : null);
                mj1Var.b(String.valueOf(i));
                arrayList2.add(mj1Var);
                i = i2;
            }
            d90 d90Var = new d90(this, arrayList2, ud0.c, false);
            String string = getString(R.string.miu_thermal_dirs);
            xk1.z(string, "getString(R.string.miu_thermal_dirs)");
            d90Var.b(string);
            d90Var.a(new kx(arrayList, 3, this));
            d90Var.c();
            return true;
        }
        if (itemId == R.id.action_save) {
            f30 f30Var2 = f30.f142a;
            if (xk1.g(f30.u(), "basic")) {
                Toast.makeText(this, getString(R.string.miui_thermal_dis_save), 0).show();
                return true;
            }
            if (this.g.length() > 0) {
                s();
                return true;
            }
            Toast.makeText(this, getString(R.string.miui_thermal_dis_save), 0).show();
            return true;
        }
        if (itemId != R.id.action_apply) {
            if (itemId != R.id.action_hele) {
                return super.onOptionsItemSelected(menuItem);
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://github.com/helloklf/vtools/blob/scene3/docs/MIUI%E6%B8%A9%E6%8E%A7%E8%AF%B4%E6%98%8E.md"));
                intent.addFlags(268435456);
                startActivity(intent);
                return true;
            } catch (Exception unused) {
                return true;
            }
        }
        f30 f30Var3 = f30.f142a;
        if (xk1.g(f30.u(), "basic")) {
            Toast.makeText(getContext(), getString(R.string.miui_thermal_readonly), 0).show();
            return true;
        }
        if (this.g.length() <= 0) {
            Toast.makeText(this, getString(R.string.miui_thermal_dis_save), 0).show();
            return true;
        }
        View inflate = getLayoutInflater().inflate(R.layout.dialog_apply_thermal, (ViewGroup) null);
        int i3 = w80.f674a;
        xk1.z(inflate, "view");
        m = nv1.m(this, inflate, true);
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 4));
        inflate.findViewById(R.id.btn_apply).setOnClickListener(new vh(inflate, m, this, 11));
        return true;
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_miui_thermal));
    }

    public final String p() {
        String obj = am1.D2(((EditText) this.d.a(j[0])).getText().toString()).toString();
        Pattern compile = Pattern.compile("\r\n");
        xk1.z(compile, "compile(pattern)");
        xk1.A(obj, "input");
        String replaceAll = compile.matcher(obj).replaceAll("\n");
        xk1.z(replaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        Pattern compile2 = Pattern.compile("\r\t");
        xk1.z(compile2, "compile(pattern)");
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll("\t");
        xk1.z(replaceAll2, "nativePattern.matcher(in…).replaceAll(replacement)");
        return replaceAll2;
    }

    public final byte[] q() {
        byte[] bytes = p().getBytes(gv.f197a);
        xk1.z(bytes, "this as java.lang.String).getBytes(charset)");
        if (this.h) {
            byte[] b = this.i.f671a ? w31.b() : "thermalopenssl.h".getBytes("UTF-8");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, new SecretKeySpec(b, "AES"), new IvParameterSpec(b));
            bytes = cipher.doFinal(bytes);
        }
        xk1.z(bytes, "data");
        return bytes;
    }

    public final void r() {
        byte[] X0;
        byte[] doFinal;
        File file = new File(this.g);
        if (am1.z2(this.g, "/data")) {
            String absolutePath = file.getAbsolutePath();
            xk1.z(absolutePath, "file.absolutePath");
            try {
                X0 = xk1.X0(new File(absolutePath));
            } catch (Exception unused) {
                f30 f30Var = f30.f142a;
                X0 = Base64.decode(f30.M("read-bytes", absolutePath, 20000L), 11);
                xk1.z(X0, "{\n            val result…ase64.URL_SAFE)\n        }");
            }
        } else {
            X0 = xk1.X0(file);
        }
        this.i.getClass();
        try {
            byte[] b = w31.b();
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(b, "AES"), new IvParameterSpec(b));
            doFinal = cipher.doFinal(X0);
        } catch (Exception unused2) {
            byte[] bytes = "thermalopenssl.h".getBytes("UTF-8");
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher2.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes));
            doFinal = cipher2.doFinal(X0);
        }
        EditText editText = (EditText) this.d.a(j[0]);
        xk1.z(doFinal, "output");
        editText.setText(new String(doFinal, gv.f197a));
        setTitle(file.getName());
    }

    public final void s() {
        byte[] decode;
        byte[] doFinal;
        byte[] q = q();
        String f = wk1.f(getFilesDir().getPath(), File.separator, "miui-thermal.tmp");
        xk1.R1(new File(f), q);
        String str = this.g;
        String str2 = "cp '" + f + "' '" + str + "'\nchmod 664 '" + str + "'";
        xk1.A(str2, "shell");
        f30 f30Var = f30.f142a;
        String m = f30.m(str2);
        new File(f).delete();
        if (xk1.g(m, "error")) {
            Toast.makeText(this, getString(R.string.miui_thermal_save_fail), 1).show();
            return;
        }
        String str3 = this.g;
        xk1.A(str3, "path");
        try {
            decode = xk1.X0(new File(str3));
        } catch (Exception unused) {
            f30 f30Var2 = f30.f142a;
            decode = Base64.decode(f30.M("read-bytes", str3, 20000L), 11);
            xk1.z(decode, "{\n            val result…ase64.URL_SAFE)\n        }");
        }
        this.i.getClass();
        try {
            byte[] b = w31.b();
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(b, "AES"), new IvParameterSpec(b));
            doFinal = cipher.doFinal(decode);
        } catch (Exception unused2) {
            byte[] bytes = "thermalopenssl.h".getBytes("UTF-8");
            Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher2.init(2, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bytes));
            doFinal = cipher2.doFinal(decode);
        }
        xk1.z(doFinal, "output");
        if (xk1.g(new String(doFinal, gv.f197a), p())) {
            Toast.makeText(this, "OK", 1).show();
        } else {
            Toast.makeText(this, getString(R.string.miui_thermal_save_fail), 1).show();
        }
    }
}
