package a;

import android.content.Intent;
import android.os.Build;
import android.text.Editable;
import android.widget.EditText;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFileSelector;
import com.omarea.vtools.activities.ActivityFpsSessions;
import com.omarea.vtools.activities.ActivityImg;
import com.omarea.vtools.activities.ActivityOplusORMS;
import com.omarea.vtools.activities.ActivityPowerStat;
import com.omarea.vtools.activities.ActivityQuickStart;
import com.omarea.vtools.activities.ActivityThreadsStat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class z9 implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z9(int i, Object obj) {
        this.c = i;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                List list = (List) obj;
                ex0[] ex0VarArr = ActivityFpsSessions.t;
                xk1.A(list, "$idList");
                mh1 mh1Var = new mh1();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    mh1Var.m((String) it.next());
                }
                return;
            case 1:
                Runnable runnable = (Runnable) obj;
                ex0[] ex0VarArr2 = ActivityImg.l;
                xk1.A(runnable, "$next");
                runnable.run();
                return;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityImg activityImg = (ActivityImg) obj;
                ex0[] ex0VarArr3 = ActivityImg.l;
                xk1.A(activityImg, "this$0");
                if (Build.VERSION.SDK_INT < 30) {
                    Intent intent = new Intent(activityImg, (Class<?>) ActivityFileSelector.class);
                    intent.putExtra("extension", "img");
                    activityImg.startActivityForResult(intent, 1);
                    return;
                } else {
                    Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
                    intent2.setType("*/*");
                    intent2.addCategory("android.intent.category.OPENABLE");
                    activityImg.startActivityForResult(intent2, 1);
                    return;
                }
            case 3:
                ActivityOplusORMS activityOplusORMS = (ActivityOplusORMS) obj;
                ex0[] ex0VarArr4 = ActivityOplusORMS.i;
                xk1.A(activityOplusORMS, "this$0");
                String str = v51.b;
                xk1.z(str, "CloudFile");
                mz.j(str);
                fq fqVar = Scene.e;
                nv1.Y("OK ^_^", 0);
                activityOplusORMS.finishAfterTransition();
                return;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ex0[] ex0VarArr5 = ActivityPowerStat.D;
                ((ActivityPowerStat) obj).r().invalidate();
                return;
            case 5:
                ActivityQuickStart activityQuickStart = (ActivityQuickStart) obj;
                xk1.A(activityQuickStart, "$this_run");
                ex0[] ex0VarArr6 = ActivityQuickStart.f;
                activityQuickStart.b().setText(activityQuickStart.getString(R.string.freezer_qs_starting));
                return;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                i2 i2Var = (i2) obj;
                xk1.A(i2Var, "this$0");
                ActivityQuickStart activityQuickStart2 = (ActivityQuickStart) ((WeakReference) i2Var.e).get();
                if (activityQuickStart2 != null) {
                    ex0[] ex0VarArr7 = ActivityQuickStart.f;
                    activityQuickStart2.c();
                    return;
                }
                return;
            case 7:
                ActivityThreadsStat activityThreadsStat = (ActivityThreadsStat) obj;
                ex0[] ex0VarArr8 = ActivityThreadsStat.v;
                xk1.A(activityThreadsStat, "this$0");
                q30.K0(q30.b(za0.b), null, new ih(2, null), 3);
                wb1 adapter = activityThreadsStat.s().getAdapter();
                if (adapter != null) {
                    adapter.f();
                    return;
                }
                return;
            case 8:
                u80 u80Var = (u80) obj;
                int i2 = j50.h;
                xk1.A(u80Var, "$dialog");
                try {
                    u80Var.a();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 9:
                p60 p60Var = (p60) obj;
                xk1.A(p60Var, "this$0");
                EditText editText = p60Var.m;
                if (editText == null) {
                    xk1.C1("editModel");
                    throw null;
                }
                Editable text = editText.getText();
                xk1.z(text, "editModel.text");
                String obj2 = am1.D2(text).toString();
                EditText editText2 = p60Var.n;
                if (editText2 == null) {
                    xk1.C1("editBrand");
                    throw null;
                }
                Editable text2 = editText2.getText();
                xk1.z(text2, "editBrand.text");
                String obj3 = am1.D2(text2).toString();
                EditText editText3 = p60Var.o;
                if (editText3 == null) {
                    xk1.C1("editProductName");
                    throw null;
                }
                Editable text3 = editText3.getText();
                xk1.z(text3, "editProductName.text");
                String obj4 = am1.D2(text3).toString();
                EditText editText4 = p60Var.p;
                if (editText4 == null) {
                    xk1.C1("editDevice");
                    throw null;
                }
                Editable text4 = editText4.getText();
                xk1.z(text4, "editDevice.text");
                String obj5 = am1.D2(text4).toString();
                EditText editText5 = p60Var.q;
                if (editText5 == null) {
                    xk1.C1("editManufacturer");
                    throw null;
                }
                Editable text5 = editText5.getText();
                xk1.z(text5, "editManufacturer.text");
                String obj6 = am1.D2(text5).toString();
                int length = obj2.length();
                p5 p5Var = p60Var.f454a;
                if (length <= 0 && obj3.length() <= 0 && obj4.length() <= 0 && obj5.length() <= 0 && obj6.length() <= 0) {
                    Toast.makeText(p5Var, p5Var.getString(R.string.dialog_addin_device_nothing), 0).show();
                    return;
                }
                String str2 = p60Var.b;
                if (!xk1.g(p60.a(str2, "false"), "true")) {
                    String str3 = Build.BRAND;
                    xk1.z(str3, "BRAND");
                    q30.w1(p60Var.c, str3);
                    String str4 = Build.MODEL;
                    xk1.z(str4, "MODEL");
                    q30.w1(p60Var.d, str4);
                    String str5 = Build.PRODUCT;
                    xk1.z(str5, "PRODUCT");
                    q30.w1(p60Var.e, str5);
                    String str6 = Build.DEVICE;
                    xk1.z(str6, "DEVICE");
                    q30.w1(p60Var.f, str6);
                    String str7 = Build.MANUFACTURER;
                    xk1.z(str7, "MANUFACTURER");
                    q30.w1(p60Var.g, str7);
                    q30.w1(str2, "true");
                }
                if (!xk1.K0()) {
                    fq fqVar2 = Scene.e;
                    String string = p5Var.getString(R.string.magisk_uninstalled);
                    xk1.z(string, "context.getString(R.string.magisk_uninstalled)");
                    nv1.Y(string, 0);
                    return;
                }
                if (obj3.length() == 0) {
                    obj3 = null;
                }
                xk1.x1(p60Var.h, obj3);
                xk1.x1(p60Var.i, obj4.length() == 0 ? null : obj4);
                xk1.x1(p60Var.j, obj2.length() == 0 ? null : obj2);
                if (obj6.length() == 0) {
                    obj6 = null;
                }
                xk1.x1(p60Var.k, obj6);
                xk1.x1(p60Var.l, obj5.length() != 0 ? obj5 : null);
                if (obj4.length() > 0) {
                    String str8 = Build.PRODUCT;
                    if (mz.p("/system/etc/device_features/" + str8 + ".xml") && !xk1.g(obj2, str8)) {
                        xk1.j1(dl1.i("/system/etc/device_features/", obj4, ".xml"), "/system/etc/device_features/" + str8 + ".xml");
                    }
                }
                Toast.makeText(p5Var, p5Var.getString(R.string.dialog_addin_by_magisk), 0).show();
                return;
            case 10:
                lr0 lr0Var = ((a80) obj).f;
                if (lr0Var != null) {
                    lr0Var.b();
                    return;
                }
                return;
            case 11:
                zq0 zq0Var = (zq0) obj;
                ex0[] ex0VarArr9 = zq0.v0;
                xk1.A(zq0Var, "this$0");
                zq0Var.X(new lq0(zq0Var, 7));
                return;
            default:
                gh0 gh0Var = (gh0) obj;
                xk1.A(gh0Var, "this$0");
                gh0Var.f.removeCallbacks(gh0Var.g);
                if (gh0.i) {
                    gh0Var.e.removeView(gh0Var.b);
                    gh0.i = false;
                    ArrayList arrayList = ge0.f180a;
                    ge0.d(gh0Var.h);
                    return;
                }
                return;
        }
    }
}
