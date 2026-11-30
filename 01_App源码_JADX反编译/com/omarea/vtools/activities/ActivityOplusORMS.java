package com.omarea.vtools.activities;

import a.a11;
import a.am1;
import a.dl1;
import a.ex0;
import a.f30;
import a.fd;
import a.fd1;
import a.fq;
import a.gu1;
import a.hd;
import a.id;
import a.j40;
import a.jd;
import a.kz;
import a.lx0;
import a.m00;
import a.mw;
import a.mz;
import a.nv1;
import a.p5;
import a.q30;
import a.sg0;
import a.ta1;
import a.ur1;
import a.v51;
import a.va1;
import a.w80;
import a.wk1;
import a.xk1;
import a.y01;
import a.z9;
import a.za0;
import a.zb;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.io.File;

/* loaded from: classes.dex */
public final class ActivityOplusORMS extends p5 {
    public static final /* synthetic */ ex0[] i;
    public final gu1 d = xk1.o(this, R.id.thermal_config);
    public final gu1 e = xk1.o(this, R.id.orms_btn_more);
    public String f = "";
    public ta1 g;
    public final String h;

    static {
        va1 va1Var = new va1(ActivityOplusORMS.class, "thermal_config", "getThermal_config()Landroid/widget/EditText;");
        fd1.f150a.getClass();
        i = new ex0[]{va1Var, new va1(ActivityOplusORMS.class, "orms_btn_more", "getOrms_btn_more()Landroid/widget/ImageView;")};
    }

    public ActivityOplusORMS() {
        String str = sg0.f545a;
        this.h = wk1.e(sg0.f545a, "/Android/scene-orms.xml");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object p(ActivityOplusORMS activityOplusORMS, kz kzVar) {
        id idVar;
        int i2;
        activityOplusORMS.getClass();
        if (kzVar instanceof id) {
            idVar = (id) kzVar;
            int i3 = idVar.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                idVar.h = i3 - Integer.MIN_VALUE;
                Object obj = idVar.f;
                m00 m00Var = m00.c;
                i2 = idVar.h;
                if (i2 != 0) {
                    xk1.B1(obj);
                    String str = activityOplusORMS.f;
                    xk1.A(str, "path");
                    lx0 lx0Var = lx0.f363a;
                    String d = new v51().d(lx0.d(str));
                    j40 j40Var = za0.f763a;
                    y01 y01Var = a11.f10a;
                    jd jdVar = new jd(activityOplusORMS, d, null);
                    idVar.h = 1;
                    if (q30.L1(y01Var, jdVar, idVar) == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    xk1.B1(obj);
                }
                return ur1.f627a;
            }
        }
        idVar = new id(activityOplusORMS, kzVar);
        Object obj2 = idVar.f;
        m00 m00Var2 = m00.c;
        i2 = idVar.h;
        if (i2 != 0) {
        }
        return ur1.f627a;
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 99) {
            String str = this.h;
            xk1.A(str, "path");
            lx0 lx0Var = lx0.f363a;
            String obj = am1.D2(lx0.d(str)).toString();
            if (!xk1.g(obj, am1.D2(q().getText().toString()).toString())) {
                q().setText(obj);
                r();
                return;
            } else {
                fq fqVar = Scene.e;
                String string = getString(R.string.editor_unchanged);
                xk1.z(string, "getString(R.string.editor_unchanged)");
                nv1.Y(string, 0);
                return;
            }
        }
        if (i3 != -1 || intent == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras == null || !extras.containsKey("file")) {
            Toast.makeText(this, getString(R.string.img_file_not_found), 0).show();
            return;
        }
        Bundle extras2 = intent.getExtras();
        xk1.x(extras2);
        String string2 = extras2.getString("file");
        xk1.x(string2);
        EditText q = q();
        lx0 lx0Var2 = lx0.f363a;
        q.setText(lx0.d(string2));
        fq fqVar2 = Scene.e;
        nv1.Y("OK, ^_^", 0);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_oplus_orms);
        setBackArrow();
        ((ImageView) this.e.a(i[1])).setOnClickListener(new mw(26, this));
        q30.K0(q30.b(za0.b), null, new hd(this, null), 3);
        this.g = new ta1(this, null);
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        xk1.A(menuItem, "item");
        super.onOptionsItemSelected(menuItem);
        int itemId = menuItem.getItemId();
        if (itemId == R.id.action_save) {
            r();
        } else {
            int i2 = 3;
            if (itemId == R.id.action_reset) {
                int i3 = w80.f674a;
                String string = getString(R.string.orms_restore);
                xk1.z(string, "getString(R.string.orms_restore)");
                nv1.j(this, string, "", new z9(i2, this), null);
            } else if (itemId == R.id.action_auto) {
                ta1 ta1Var = this.g;
                if (ta1Var == null) {
                    xk1.C1("progressBarDialog");
                    throw null;
                }
                ta1.c(ta1Var);
                q30.K0(q30.b(za0.b), null, new fd(this, null), 3);
            } else if (itemId == R.id.action_import) {
                Intent intent = new Intent(this, (Class<?>) ActivityFileSelector.class);
                intent.putExtra("extension", ".xml");
                startActivityForResult(intent, 1);
            } else if (itemId == R.id.action_export) {
                String f = wk1.f(sg0.f545a, "/", new File(this.f).getName());
                String obj = q().getText().toString();
                int i4 = w80.f674a;
                Context context = getContext();
                String string2 = getString(R.string.editor_export);
                xk1.z(string2, "getString(R.string.editor_export)");
                String string3 = getString(R.string.orms_export_warn);
                xk1.z(string3, "getString(R.string.orms_export_warn)");
                nv1.j(context, string2, dl1.m(new Object[]{f}, 1, string3, "format(format, *args)"), new zb(f, i2, obj), null);
            } else if (itemId == R.id.action_mt) {
                String obj2 = q().getText().toString();
                String str = this.h;
                mz.Y(str, obj2);
                try {
                    f30 f30Var = f30.f142a;
                    f30.m("am stack list | grep bin.mt.plus | cut -f1 -d ':' | cut -f2 -d '=' | xargs am stack remove");
                    ComponentName componentName = new ComponentName("bin.mt.plus", "bin.mt.plus.OpenFileActivity");
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setComponent(componentName);
                    intent2.addFlags(16384);
                    intent2.addFlags(8388608);
                    intent2.setDataAndType(Uri.fromFile(new File(str)), "application/xml");
                    startActivityForResult(intent2, 99);
                } catch (Exception unused) {
                }
            }
        }
        return true;
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_oplus_orms));
    }

    public final EditText q() {
        return (EditText) this.d.a(i[0]);
    }

    public final void r() {
        v51 v51Var = new v51();
        Object text = q().getText();
        if (text == null) {
            text = "";
        }
        String e = v51Var.e(text.toString());
        String str = mz.k("/data/system/orms") ? v51.b : "/sdcard/orms_core_config.xml";
        xk1.z(str, "out");
        xk1.z(e, "content");
        if (mz.Y(str, e)) {
            Toast.makeText(this, "^_^ -> ".concat(str), 0).show();
        } else {
            Toast.makeText(this, ">_<!", 0).show();
        }
    }
}
