package com.omarea.vtools.activities;

import a.ex0;
import a.fd1;
import a.gu1;
import a.l3;
import a.p5;
import a.va1;
import a.vp;
import a.xk1;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import com.omarea.common.ui.InputView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityAddin;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ActivityAddin extends p5 {
    public static final /* synthetic */ ex0[] f;
    public final gu1 d = xk1.o(this, R.id.addin_system_listview);
    public final l3 e = new l3();

    static {
        va1 va1Var = new va1(ActivityAddin.class, "addin_system_listview", "getAddin_system_listview()Landroid/widget/ListView;");
        fd1.f150a.getClass();
        f = new ex0[]{va1Var};
    }

    public static HashMap p(String str, String str2, Runnable runnable) {
        HashMap hashMap = new HashMap();
        hashMap.put("Title", str);
        hashMap.put("Desc", str2);
        hashMap.put("Action", runnable);
        return hashMap;
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_addin);
        setBackArrow();
        ex0[] ex0VarArr = f;
        final int i = 0;
        ex0 ex0Var = ex0VarArr[0];
        gu1 gu1Var = this.d;
        ListView listView = (ListView) gu1Var.a(ex0Var);
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT <= 29) {
            String string = getString(R.string.addin_fullscreen_on);
            xk1.z(string, "getString(R.string.addin_fullscreen_on)");
            String string2 = getString(R.string.addin_fullscreen_on_desc);
            xk1.z(string2, "getString(R.string.addin_fullscreen_on_desc)");
            arrayList.add(p(string, string2, new Runnable(this) { // from class: a.m3
                public final /* synthetic */ ActivityAddin d;

                {
                    this.d = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    final int i3 = 2;
                    final int i4 = 0;
                    final int i5 = 1;
                    ActivityAddin activityAddin = this.d;
                    switch (i2) {
                        case ShellHandlerBase.EVENT_START /* 0 */:
                            ex0[] ex0VarArr2 = ActivityAddin.f;
                            xk1.A(activityAddin, "$activity");
                            e50 e50Var = new e50(activityAddin, 1);
                            boolean z = e50Var.f.getThemeMode().f553a;
                            ArrayList arrayList2 = new ArrayList();
                            mj1 mj1Var = new mj1();
                            mj1Var.f378a = "全部隐藏";
                            mj1Var.c = "wm overscan reset;settings put global policy_control immersive.full=apps,-android,-com.android.systemui";
                            arrayList2.add(mj1Var);
                            mj1 mj1Var2 = new mj1();
                            mj1Var2.f378a = "隐藏导航栏";
                            mj1Var2.c = "wm overscan reset;settings put global policy_control immersive.navigation=*";
                            arrayList2.add(mj1Var2);
                            mj1 mj1Var3 = new mj1();
                            mj1Var3.f378a = "隐藏状态栏";
                            mj1Var3.c = "wm overscan reset;settings put global policy_control immersive.status=apps,-android,-com.android.systemui";
                            arrayList2.add(mj1Var3);
                            mj1 mj1Var4 = new mj1();
                            mj1Var4.f378a = "恢复默认";
                            mj1Var4.c = "wm overscan reset;settings put global policy_control null";
                            arrayList2.add(mj1Var4);
                            mj1 mj1Var5 = new mj1();
                            mj1Var5.f378a = "移走导航栏(overscan)";
                            Resources resources = e50Var.f.getResources();
                            mj1Var5.c = wk1.d("wm overscan 0,0,0,-", resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android")) + 1);
                            arrayList2.add(mj1Var5);
                            a90 a90Var = new a90(z, arrayList2, false, new y1(4, e50Var), 7);
                            a90Var.t0 = "请选择操作";
                            a90Var.Z();
                            a90Var.W(e50Var.f.getSupportFragmentManager(), "immersive-options");
                            return;
                        case 1:
                            ex0[] ex0VarArr3 = ActivityAddin.f;
                            xk1.A(activityAddin, "$context");
                            new n1(activityAddin, 13).l();
                            return;
                        case ShellHandlerBase.EVENT_REDE /* 2 */:
                            ex0[] ex0VarArr4 = ActivityAddin.f;
                            xk1.A(activityAddin, "$context");
                            final p60 p60Var = new p60(activityAddin);
                            View inflate = LayoutInflater.from(activityAddin).inflate(R.layout.dialog_addin_device, (ViewGroup) null);
                            View findViewById = inflate.findViewById(R.id.dialog_addin_model);
                            xk1.x(findViewById);
                            p60Var.m = ((InputView) findViewById).getEditText();
                            View findViewById2 = inflate.findViewById(R.id.dialog_addin_brand);
                            xk1.x(findViewById2);
                            p60Var.n = ((InputView) findViewById2).getEditText();
                            View findViewById3 = inflate.findViewById(R.id.dialog_addin_name);
                            xk1.x(findViewById3);
                            p60Var.o = ((InputView) findViewById3).getEditText();
                            View findViewById4 = inflate.findViewById(R.id.dialog_addin_device);
                            xk1.x(findViewById4);
                            p60Var.p = ((InputView) findViewById4).getEditText();
                            View findViewById5 = inflate.findViewById(R.id.dialog_addin_manufacturer);
                            xk1.x(findViewById5);
                            p60Var.q = ((InputView) findViewById5).getEditText();
                            View findViewById6 = inflate.findViewById(R.id.dialog_addin_default);
                            xk1.x(findViewById6);
                            ((Button) findViewById6).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    int i6 = i4;
                                    p60 p60Var2 = p60Var;
                                    switch (i6) {
                                        case ShellHandlerBase.EVENT_START /* 0 */:
                                            xk1.A(p60Var2, "this$0");
                                            if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                                EditText editText = p60Var2.n;
                                                if (editText == null) {
                                                    xk1.C1("editBrand");
                                                    throw null;
                                                }
                                                editText.setText(Build.BRAND);
                                                EditText editText2 = p60Var2.m;
                                                if (editText2 == null) {
                                                    xk1.C1("editModel");
                                                    throw null;
                                                }
                                                editText2.setText(Build.MODEL);
                                                EditText editText3 = p60Var2.o;
                                                if (editText3 == null) {
                                                    xk1.C1("editProductName");
                                                    throw null;
                                                }
                                                editText3.setText(Build.PRODUCT);
                                                EditText editText4 = p60Var2.p;
                                                if (editText4 == null) {
                                                    xk1.C1("editDevice");
                                                    throw null;
                                                }
                                                editText4.setText(Build.DEVICE);
                                                EditText editText5 = p60Var2.q;
                                                if (editText5 != null) {
                                                    editText5.setText(Build.MANUFACTURER);
                                                    return;
                                                } else {
                                                    xk1.C1("editManufacturer");
                                                    throw null;
                                                }
                                            }
                                            EditText editText6 = p60Var2.n;
                                            if (editText6 == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            String str = Build.BRAND;
                                            xk1.z(str, "BRAND");
                                            editText6.setText(p60.a(p60Var2.c, str));
                                            EditText editText7 = p60Var2.m;
                                            if (editText7 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            String str2 = Build.MODEL;
                                            xk1.z(str2, "MODEL");
                                            editText7.setText(p60.a(p60Var2.d, str2));
                                            EditText editText8 = p60Var2.o;
                                            if (editText8 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            String str3 = Build.PRODUCT;
                                            xk1.z(str3, "PRODUCT");
                                            editText8.setText(p60.a(p60Var2.e, str3));
                                            EditText editText9 = p60Var2.p;
                                            if (editText9 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            String str4 = Build.DEVICE;
                                            xk1.z(str4, "DEVICE");
                                            editText9.setText(p60.a(p60Var2.f, str4));
                                            EditText editText10 = p60Var2.q;
                                            if (editText10 == null) {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                            String str5 = Build.MANUFACTURER;
                                            xk1.z(str5, "MANUFACTURER");
                                            editText10.setText(p60.a(p60Var2.g, str5));
                                            return;
                                        case 1:
                                            xk1.A(p60Var2, "this$0");
                                            p5 p5Var = p60Var2.f454a;
                                            String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                            xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                            ArrayList arrayList3 = new ArrayList(stringArray.length);
                                            for (String str6 : stringArray) {
                                                mj1 mj1Var6 = new mj1();
                                                mj1Var6.f378a = str6;
                                                arrayList3.add(mj1Var6);
                                            }
                                            ArrayList arrayList4 = new ArrayList(arrayList3);
                                            String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                            xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                            new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                            return;
                                        default:
                                            xk1.A(p60Var2, "this$0");
                                            int i7 = w80.f674a;
                                            p5 p5Var2 = p60Var2.f454a;
                                            String string3 = p5Var2.getString(R.string.btn_help);
                                            xk1.z(string3, "context.getString(R.string.btn_help)");
                                            String string4 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                            xk1.z(string4, "context.getString(R.stri…dialog_addin_device_desc)");
                                            nv1.a(p5Var2, string3, string4, null);
                                            return;
                                    }
                                }
                            });
                            View findViewById7 = inflate.findViewById(R.id.dialog_chooser);
                            xk1.x(findViewById7);
                            ((Button) findViewById7).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    int i6 = i5;
                                    p60 p60Var2 = p60Var;
                                    switch (i6) {
                                        case ShellHandlerBase.EVENT_START /* 0 */:
                                            xk1.A(p60Var2, "this$0");
                                            if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                                EditText editText = p60Var2.n;
                                                if (editText == null) {
                                                    xk1.C1("editBrand");
                                                    throw null;
                                                }
                                                editText.setText(Build.BRAND);
                                                EditText editText2 = p60Var2.m;
                                                if (editText2 == null) {
                                                    xk1.C1("editModel");
                                                    throw null;
                                                }
                                                editText2.setText(Build.MODEL);
                                                EditText editText3 = p60Var2.o;
                                                if (editText3 == null) {
                                                    xk1.C1("editProductName");
                                                    throw null;
                                                }
                                                editText3.setText(Build.PRODUCT);
                                                EditText editText4 = p60Var2.p;
                                                if (editText4 == null) {
                                                    xk1.C1("editDevice");
                                                    throw null;
                                                }
                                                editText4.setText(Build.DEVICE);
                                                EditText editText5 = p60Var2.q;
                                                if (editText5 != null) {
                                                    editText5.setText(Build.MANUFACTURER);
                                                    return;
                                                } else {
                                                    xk1.C1("editManufacturer");
                                                    throw null;
                                                }
                                            }
                                            EditText editText6 = p60Var2.n;
                                            if (editText6 == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            String str = Build.BRAND;
                                            xk1.z(str, "BRAND");
                                            editText6.setText(p60.a(p60Var2.c, str));
                                            EditText editText7 = p60Var2.m;
                                            if (editText7 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            String str2 = Build.MODEL;
                                            xk1.z(str2, "MODEL");
                                            editText7.setText(p60.a(p60Var2.d, str2));
                                            EditText editText8 = p60Var2.o;
                                            if (editText8 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            String str3 = Build.PRODUCT;
                                            xk1.z(str3, "PRODUCT");
                                            editText8.setText(p60.a(p60Var2.e, str3));
                                            EditText editText9 = p60Var2.p;
                                            if (editText9 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            String str4 = Build.DEVICE;
                                            xk1.z(str4, "DEVICE");
                                            editText9.setText(p60.a(p60Var2.f, str4));
                                            EditText editText10 = p60Var2.q;
                                            if (editText10 == null) {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                            String str5 = Build.MANUFACTURER;
                                            xk1.z(str5, "MANUFACTURER");
                                            editText10.setText(p60.a(p60Var2.g, str5));
                                            return;
                                        case 1:
                                            xk1.A(p60Var2, "this$0");
                                            p5 p5Var = p60Var2.f454a;
                                            String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                            xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                            ArrayList arrayList3 = new ArrayList(stringArray.length);
                                            for (String str6 : stringArray) {
                                                mj1 mj1Var6 = new mj1();
                                                mj1Var6.f378a = str6;
                                                arrayList3.add(mj1Var6);
                                            }
                                            ArrayList arrayList4 = new ArrayList(arrayList3);
                                            String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                            xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                            new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                            return;
                                        default:
                                            xk1.A(p60Var2, "this$0");
                                            int i7 = w80.f674a;
                                            p5 p5Var2 = p60Var2.f454a;
                                            String string3 = p5Var2.getString(R.string.btn_help);
                                            xk1.z(string3, "context.getString(R.string.btn_help)");
                                            String string4 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                            xk1.z(string4, "context.getString(R.stri…dialog_addin_device_desc)");
                                            nv1.a(p5Var2, string3, string4, null);
                                            return;
                                    }
                                }
                            });
                            ((Button) inflate.findViewById(R.id.dialog_help)).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    int i6 = i3;
                                    p60 p60Var2 = p60Var;
                                    switch (i6) {
                                        case ShellHandlerBase.EVENT_START /* 0 */:
                                            xk1.A(p60Var2, "this$0");
                                            if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                                EditText editText = p60Var2.n;
                                                if (editText == null) {
                                                    xk1.C1("editBrand");
                                                    throw null;
                                                }
                                                editText.setText(Build.BRAND);
                                                EditText editText2 = p60Var2.m;
                                                if (editText2 == null) {
                                                    xk1.C1("editModel");
                                                    throw null;
                                                }
                                                editText2.setText(Build.MODEL);
                                                EditText editText3 = p60Var2.o;
                                                if (editText3 == null) {
                                                    xk1.C1("editProductName");
                                                    throw null;
                                                }
                                                editText3.setText(Build.PRODUCT);
                                                EditText editText4 = p60Var2.p;
                                                if (editText4 == null) {
                                                    xk1.C1("editDevice");
                                                    throw null;
                                                }
                                                editText4.setText(Build.DEVICE);
                                                EditText editText5 = p60Var2.q;
                                                if (editText5 != null) {
                                                    editText5.setText(Build.MANUFACTURER);
                                                    return;
                                                } else {
                                                    xk1.C1("editManufacturer");
                                                    throw null;
                                                }
                                            }
                                            EditText editText6 = p60Var2.n;
                                            if (editText6 == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            String str = Build.BRAND;
                                            xk1.z(str, "BRAND");
                                            editText6.setText(p60.a(p60Var2.c, str));
                                            EditText editText7 = p60Var2.m;
                                            if (editText7 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            String str2 = Build.MODEL;
                                            xk1.z(str2, "MODEL");
                                            editText7.setText(p60.a(p60Var2.d, str2));
                                            EditText editText8 = p60Var2.o;
                                            if (editText8 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            String str3 = Build.PRODUCT;
                                            xk1.z(str3, "PRODUCT");
                                            editText8.setText(p60.a(p60Var2.e, str3));
                                            EditText editText9 = p60Var2.p;
                                            if (editText9 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            String str4 = Build.DEVICE;
                                            xk1.z(str4, "DEVICE");
                                            editText9.setText(p60.a(p60Var2.f, str4));
                                            EditText editText10 = p60Var2.q;
                                            if (editText10 == null) {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                            String str5 = Build.MANUFACTURER;
                                            xk1.z(str5, "MANUFACTURER");
                                            editText10.setText(p60.a(p60Var2.g, str5));
                                            return;
                                        case 1:
                                            xk1.A(p60Var2, "this$0");
                                            p5 p5Var = p60Var2.f454a;
                                            String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                            xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                            ArrayList arrayList3 = new ArrayList(stringArray.length);
                                            for (String str6 : stringArray) {
                                                mj1 mj1Var6 = new mj1();
                                                mj1Var6.f378a = str6;
                                                arrayList3.add(mj1Var6);
                                            }
                                            ArrayList arrayList4 = new ArrayList(arrayList3);
                                            String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                            xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                            new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                            return;
                                        default:
                                            xk1.A(p60Var2, "this$0");
                                            int i7 = w80.f674a;
                                            p5 p5Var2 = p60Var2.f454a;
                                            String string3 = p5Var2.getString(R.string.btn_help);
                                            xk1.z(string3, "context.getString(R.string.btn_help)");
                                            String string4 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                            xk1.z(string4, "context.getString(R.stri…dialog_addin_device_desc)");
                                            nv1.a(p5Var2, string3, string4, null);
                                            return;
                                    }
                                }
                            });
                            int i6 = w80.f674a;
                            p5 p5Var = p60Var.f454a;
                            String string3 = p5Var.getString(R.string.btn_save);
                            xk1.z(string3, "context.getString(R.string.btn_save)");
                            nv1.h(p5Var, "", "", inflate, new t80(string3, new z9(9, p60Var), 4), null);
                            if (xk1.g(p60.a("persist.vtools.device.backuped", "false"), "true")) {
                                EditText editText = p60Var.n;
                                if (editText == null) {
                                    xk1.C1("editBrand");
                                    throw null;
                                }
                                editText.setText(Build.BRAND);
                                EditText editText2 = p60Var.m;
                                if (editText2 == null) {
                                    xk1.C1("editModel");
                                    throw null;
                                }
                                editText2.setText(Build.MODEL);
                                EditText editText3 = p60Var.o;
                                if (editText3 == null) {
                                    xk1.C1("editProductName");
                                    throw null;
                                }
                                editText3.setText(Build.PRODUCT);
                                EditText editText4 = p60Var.p;
                                if (editText4 == null) {
                                    xk1.C1("editDevice");
                                    throw null;
                                }
                                editText4.setText(Build.DEVICE);
                                EditText editText5 = p60Var.q;
                                if (editText5 == null) {
                                    xk1.C1("editManufacturer");
                                    throw null;
                                }
                                editText5.setText(Build.MANUFACTURER);
                            }
                            try {
                                Object systemService = activityAddin.getSystemService("clipboard");
                                xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                                ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                                ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                                CharSequence text = itemAt != null ? itemAt.getText() : null;
                                if (text != null && text.length() != 0) {
                                    byte[] decode = Base64.decode(am1.D2(text.toString()).toString(), 0);
                                    xk1.z(decode, "decode(content.toString().trim(), Base64.DEFAULT)");
                                    String str = new String(decode, gv.f197a);
                                    Pattern compile = Pattern.compile("^.*@.*@.*@.*@.*$");
                                    xk1.z(compile, "compile(pattern)");
                                    if (compile.matcher(str).matches()) {
                                        p5 p5Var2 = p60Var.f454a;
                                        String string4 = p5Var2.getString(R.string.dialog_addin_device_template);
                                        xk1.z(string4, "context.getString(R.stri…og_addin_device_template)");
                                        String string5 = activityAddin.getString(R.string.dialog_addin_device_detection);
                                        xk1.z(string5, "context.getString(R.stri…g_addin_device_detection)");
                                        nv1.j(p5Var2, string4, string5, new zb(p60Var, str, 10), null);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        case 3:
                            ex0[] ex0VarArr5 = ActivityAddin.f;
                            xk1.A(activityAddin, "$context");
                            new n1(activityAddin, 15).i(1);
                            return;
                        case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                            ex0[] ex0VarArr6 = ActivityAddin.f;
                            xk1.A(activityAddin, "$context");
                            new n1(activityAddin, 15).i(2);
                            return;
                        default:
                            ex0[] ex0VarArr7 = ActivityAddin.f;
                            xk1.A(activityAddin, "$context");
                            new e50(activityAddin, 0).d();
                            return;
                    }
                }
            }));
        }
        String string3 = getString(R.string.addin_wifi);
        xk1.z(string3, "getString(R.string.addin_wifi)");
        String string4 = getString(R.string.addin_wifi_desc);
        xk1.z(string4, "getString(R.string.addin_wifi_desc)");
        final int i2 = 1;
        arrayList.add(p(string3, string4, new Runnable(this) { // from class: a.m3
            public final /* synthetic */ ActivityAddin d;

            {
                this.d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i2;
                final int i3 = 2;
                final int i4 = 0;
                final int i5 = 1;
                ActivityAddin activityAddin = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAddin.f;
                        xk1.A(activityAddin, "$activity");
                        e50 e50Var = new e50(activityAddin, 1);
                        boolean z = e50Var.f.getThemeMode().f553a;
                        ArrayList arrayList2 = new ArrayList();
                        mj1 mj1Var = new mj1();
                        mj1Var.f378a = "全部隐藏";
                        mj1Var.c = "wm overscan reset;settings put global policy_control immersive.full=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var);
                        mj1 mj1Var2 = new mj1();
                        mj1Var2.f378a = "隐藏导航栏";
                        mj1Var2.c = "wm overscan reset;settings put global policy_control immersive.navigation=*";
                        arrayList2.add(mj1Var2);
                        mj1 mj1Var3 = new mj1();
                        mj1Var3.f378a = "隐藏状态栏";
                        mj1Var3.c = "wm overscan reset;settings put global policy_control immersive.status=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var3);
                        mj1 mj1Var4 = new mj1();
                        mj1Var4.f378a = "恢复默认";
                        mj1Var4.c = "wm overscan reset;settings put global policy_control null";
                        arrayList2.add(mj1Var4);
                        mj1 mj1Var5 = new mj1();
                        mj1Var5.f378a = "移走导航栏(overscan)";
                        Resources resources = e50Var.f.getResources();
                        mj1Var5.c = wk1.d("wm overscan 0,0,0,-", resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android")) + 1);
                        arrayList2.add(mj1Var5);
                        a90 a90Var = new a90(z, arrayList2, false, new y1(4, e50Var), 7);
                        a90Var.t0 = "请选择操作";
                        a90Var.Z();
                        a90Var.W(e50Var.f.getSupportFragmentManager(), "immersive-options");
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 13).l();
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        final p60 p60Var = new p60(activityAddin);
                        View inflate = LayoutInflater.from(activityAddin).inflate(R.layout.dialog_addin_device, (ViewGroup) null);
                        View findViewById = inflate.findViewById(R.id.dialog_addin_model);
                        xk1.x(findViewById);
                        p60Var.m = ((InputView) findViewById).getEditText();
                        View findViewById2 = inflate.findViewById(R.id.dialog_addin_brand);
                        xk1.x(findViewById2);
                        p60Var.n = ((InputView) findViewById2).getEditText();
                        View findViewById3 = inflate.findViewById(R.id.dialog_addin_name);
                        xk1.x(findViewById3);
                        p60Var.o = ((InputView) findViewById3).getEditText();
                        View findViewById4 = inflate.findViewById(R.id.dialog_addin_device);
                        xk1.x(findViewById4);
                        p60Var.p = ((InputView) findViewById4).getEditText();
                        View findViewById5 = inflate.findViewById(R.id.dialog_addin_manufacturer);
                        xk1.x(findViewById5);
                        p60Var.q = ((InputView) findViewById5).getEditText();
                        View findViewById6 = inflate.findViewById(R.id.dialog_addin_default);
                        xk1.x(findViewById6);
                        ((Button) findViewById6).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i4;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        View findViewById7 = inflate.findViewById(R.id.dialog_chooser);
                        xk1.x(findViewById7);
                        ((Button) findViewById7).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i5;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        ((Button) inflate.findViewById(R.id.dialog_help)).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i3;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        int i6 = w80.f674a;
                        p5 p5Var = p60Var.f454a;
                        String string32 = p5Var.getString(R.string.btn_save);
                        xk1.z(string32, "context.getString(R.string.btn_save)");
                        nv1.h(p5Var, "", "", inflate, new t80(string32, new z9(9, p60Var), 4), null);
                        if (xk1.g(p60.a("persist.vtools.device.backuped", "false"), "true")) {
                            EditText editText = p60Var.n;
                            if (editText == null) {
                                xk1.C1("editBrand");
                                throw null;
                            }
                            editText.setText(Build.BRAND);
                            EditText editText2 = p60Var.m;
                            if (editText2 == null) {
                                xk1.C1("editModel");
                                throw null;
                            }
                            editText2.setText(Build.MODEL);
                            EditText editText3 = p60Var.o;
                            if (editText3 == null) {
                                xk1.C1("editProductName");
                                throw null;
                            }
                            editText3.setText(Build.PRODUCT);
                            EditText editText4 = p60Var.p;
                            if (editText4 == null) {
                                xk1.C1("editDevice");
                                throw null;
                            }
                            editText4.setText(Build.DEVICE);
                            EditText editText5 = p60Var.q;
                            if (editText5 == null) {
                                xk1.C1("editManufacturer");
                                throw null;
                            }
                            editText5.setText(Build.MANUFACTURER);
                        }
                        try {
                            Object systemService = activityAddin.getSystemService("clipboard");
                            xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                            ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                            CharSequence text = itemAt != null ? itemAt.getText() : null;
                            if (text != null && text.length() != 0) {
                                byte[] decode = Base64.decode(am1.D2(text.toString()).toString(), 0);
                                xk1.z(decode, "decode(content.toString().trim(), Base64.DEFAULT)");
                                String str = new String(decode, gv.f197a);
                                Pattern compile = Pattern.compile("^.*@.*@.*@.*@.*$");
                                xk1.z(compile, "compile(pattern)");
                                if (compile.matcher(str).matches()) {
                                    p5 p5Var2 = p60Var.f454a;
                                    String string42 = p5Var2.getString(R.string.dialog_addin_device_template);
                                    xk1.z(string42, "context.getString(R.stri…og_addin_device_template)");
                                    String string5 = activityAddin.getString(R.string.dialog_addin_device_detection);
                                    xk1.z(string5, "context.getString(R.stri…g_addin_device_detection)");
                                    nv1.j(p5Var2, string42, string5, new zb(p60Var, str, 10), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(1);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(2);
                        return;
                    default:
                        ex0[] ex0VarArr7 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new e50(activityAddin, 0).d();
                        return;
                }
            }
        }));
        String string5 = getString(R.string.addin_dpi);
        xk1.z(string5, "getString(R.string.addin_dpi)");
        String string6 = getString(R.string.addin_dpi_desc);
        xk1.z(string6, "getString(R.string.addin_dpi_desc)");
        arrayList.add(p(string5, string6, new vp(this, 13, this)));
        String string7 = getString(R.string.addin_deviceinfo);
        xk1.z(string7, "getString(R.string.addin_deviceinfo)");
        String string8 = getString(R.string.addin_deviceinfo_desc);
        xk1.z(string8, "getString(\n             …ng.addin_deviceinfo_desc)");
        final int i3 = 2;
        arrayList.add(p(string7, string8, new Runnable(this) { // from class: a.m3
            public final /* synthetic */ ActivityAddin d;

            {
                this.d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i3;
                final int i32 = 2;
                final int i4 = 0;
                final int i5 = 1;
                ActivityAddin activityAddin = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAddin.f;
                        xk1.A(activityAddin, "$activity");
                        e50 e50Var = new e50(activityAddin, 1);
                        boolean z = e50Var.f.getThemeMode().f553a;
                        ArrayList arrayList2 = new ArrayList();
                        mj1 mj1Var = new mj1();
                        mj1Var.f378a = "全部隐藏";
                        mj1Var.c = "wm overscan reset;settings put global policy_control immersive.full=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var);
                        mj1 mj1Var2 = new mj1();
                        mj1Var2.f378a = "隐藏导航栏";
                        mj1Var2.c = "wm overscan reset;settings put global policy_control immersive.navigation=*";
                        arrayList2.add(mj1Var2);
                        mj1 mj1Var3 = new mj1();
                        mj1Var3.f378a = "隐藏状态栏";
                        mj1Var3.c = "wm overscan reset;settings put global policy_control immersive.status=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var3);
                        mj1 mj1Var4 = new mj1();
                        mj1Var4.f378a = "恢复默认";
                        mj1Var4.c = "wm overscan reset;settings put global policy_control null";
                        arrayList2.add(mj1Var4);
                        mj1 mj1Var5 = new mj1();
                        mj1Var5.f378a = "移走导航栏(overscan)";
                        Resources resources = e50Var.f.getResources();
                        mj1Var5.c = wk1.d("wm overscan 0,0,0,-", resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android")) + 1);
                        arrayList2.add(mj1Var5);
                        a90 a90Var = new a90(z, arrayList2, false, new y1(4, e50Var), 7);
                        a90Var.t0 = "请选择操作";
                        a90Var.Z();
                        a90Var.W(e50Var.f.getSupportFragmentManager(), "immersive-options");
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 13).l();
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        final p60 p60Var = new p60(activityAddin);
                        View inflate = LayoutInflater.from(activityAddin).inflate(R.layout.dialog_addin_device, (ViewGroup) null);
                        View findViewById = inflate.findViewById(R.id.dialog_addin_model);
                        xk1.x(findViewById);
                        p60Var.m = ((InputView) findViewById).getEditText();
                        View findViewById2 = inflate.findViewById(R.id.dialog_addin_brand);
                        xk1.x(findViewById2);
                        p60Var.n = ((InputView) findViewById2).getEditText();
                        View findViewById3 = inflate.findViewById(R.id.dialog_addin_name);
                        xk1.x(findViewById3);
                        p60Var.o = ((InputView) findViewById3).getEditText();
                        View findViewById4 = inflate.findViewById(R.id.dialog_addin_device);
                        xk1.x(findViewById4);
                        p60Var.p = ((InputView) findViewById4).getEditText();
                        View findViewById5 = inflate.findViewById(R.id.dialog_addin_manufacturer);
                        xk1.x(findViewById5);
                        p60Var.q = ((InputView) findViewById5).getEditText();
                        View findViewById6 = inflate.findViewById(R.id.dialog_addin_default);
                        xk1.x(findViewById6);
                        ((Button) findViewById6).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i4;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        View findViewById7 = inflate.findViewById(R.id.dialog_chooser);
                        xk1.x(findViewById7);
                        ((Button) findViewById7).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i5;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        ((Button) inflate.findViewById(R.id.dialog_help)).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i32;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        int i6 = w80.f674a;
                        p5 p5Var = p60Var.f454a;
                        String string32 = p5Var.getString(R.string.btn_save);
                        xk1.z(string32, "context.getString(R.string.btn_save)");
                        nv1.h(p5Var, "", "", inflate, new t80(string32, new z9(9, p60Var), 4), null);
                        if (xk1.g(p60.a("persist.vtools.device.backuped", "false"), "true")) {
                            EditText editText = p60Var.n;
                            if (editText == null) {
                                xk1.C1("editBrand");
                                throw null;
                            }
                            editText.setText(Build.BRAND);
                            EditText editText2 = p60Var.m;
                            if (editText2 == null) {
                                xk1.C1("editModel");
                                throw null;
                            }
                            editText2.setText(Build.MODEL);
                            EditText editText3 = p60Var.o;
                            if (editText3 == null) {
                                xk1.C1("editProductName");
                                throw null;
                            }
                            editText3.setText(Build.PRODUCT);
                            EditText editText4 = p60Var.p;
                            if (editText4 == null) {
                                xk1.C1("editDevice");
                                throw null;
                            }
                            editText4.setText(Build.DEVICE);
                            EditText editText5 = p60Var.q;
                            if (editText5 == null) {
                                xk1.C1("editManufacturer");
                                throw null;
                            }
                            editText5.setText(Build.MANUFACTURER);
                        }
                        try {
                            Object systemService = activityAddin.getSystemService("clipboard");
                            xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                            ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                            CharSequence text = itemAt != null ? itemAt.getText() : null;
                            if (text != null && text.length() != 0) {
                                byte[] decode = Base64.decode(am1.D2(text.toString()).toString(), 0);
                                xk1.z(decode, "decode(content.toString().trim(), Base64.DEFAULT)");
                                String str = new String(decode, gv.f197a);
                                Pattern compile = Pattern.compile("^.*@.*@.*@.*@.*$");
                                xk1.z(compile, "compile(pattern)");
                                if (compile.matcher(str).matches()) {
                                    p5 p5Var2 = p60Var.f454a;
                                    String string42 = p5Var2.getString(R.string.dialog_addin_device_template);
                                    xk1.z(string42, "context.getString(R.stri…og_addin_device_template)");
                                    String string52 = activityAddin.getString(R.string.dialog_addin_device_detection);
                                    xk1.z(string52, "context.getString(R.stri…g_addin_device_detection)");
                                    nv1.j(p5Var2, string42, string52, new zb(p60Var, str, 10), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(1);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(2);
                        return;
                    default:
                        ex0[] ex0VarArr7 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new e50(activityAddin, 0).d();
                        return;
                }
            }
        }));
        String string9 = getString(R.string.addin_mac);
        xk1.z(string9, "getString(R.string.addin_mac)");
        String string10 = getString(R.string.addin_mac_desc);
        xk1.z(string10, "getString(R.string.addin_mac_desc)");
        final int i4 = 3;
        arrayList.add(p(string9, string10, new Runnable(this) { // from class: a.m3
            public final /* synthetic */ ActivityAddin d;

            {
                this.d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i4;
                final int i32 = 2;
                final int i42 = 0;
                final int i5 = 1;
                ActivityAddin activityAddin = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAddin.f;
                        xk1.A(activityAddin, "$activity");
                        e50 e50Var = new e50(activityAddin, 1);
                        boolean z = e50Var.f.getThemeMode().f553a;
                        ArrayList arrayList2 = new ArrayList();
                        mj1 mj1Var = new mj1();
                        mj1Var.f378a = "全部隐藏";
                        mj1Var.c = "wm overscan reset;settings put global policy_control immersive.full=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var);
                        mj1 mj1Var2 = new mj1();
                        mj1Var2.f378a = "隐藏导航栏";
                        mj1Var2.c = "wm overscan reset;settings put global policy_control immersive.navigation=*";
                        arrayList2.add(mj1Var2);
                        mj1 mj1Var3 = new mj1();
                        mj1Var3.f378a = "隐藏状态栏";
                        mj1Var3.c = "wm overscan reset;settings put global policy_control immersive.status=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var3);
                        mj1 mj1Var4 = new mj1();
                        mj1Var4.f378a = "恢复默认";
                        mj1Var4.c = "wm overscan reset;settings put global policy_control null";
                        arrayList2.add(mj1Var4);
                        mj1 mj1Var5 = new mj1();
                        mj1Var5.f378a = "移走导航栏(overscan)";
                        Resources resources = e50Var.f.getResources();
                        mj1Var5.c = wk1.d("wm overscan 0,0,0,-", resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android")) + 1);
                        arrayList2.add(mj1Var5);
                        a90 a90Var = new a90(z, arrayList2, false, new y1(4, e50Var), 7);
                        a90Var.t0 = "请选择操作";
                        a90Var.Z();
                        a90Var.W(e50Var.f.getSupportFragmentManager(), "immersive-options");
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 13).l();
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        final p60 p60Var = new p60(activityAddin);
                        View inflate = LayoutInflater.from(activityAddin).inflate(R.layout.dialog_addin_device, (ViewGroup) null);
                        View findViewById = inflate.findViewById(R.id.dialog_addin_model);
                        xk1.x(findViewById);
                        p60Var.m = ((InputView) findViewById).getEditText();
                        View findViewById2 = inflate.findViewById(R.id.dialog_addin_brand);
                        xk1.x(findViewById2);
                        p60Var.n = ((InputView) findViewById2).getEditText();
                        View findViewById3 = inflate.findViewById(R.id.dialog_addin_name);
                        xk1.x(findViewById3);
                        p60Var.o = ((InputView) findViewById3).getEditText();
                        View findViewById4 = inflate.findViewById(R.id.dialog_addin_device);
                        xk1.x(findViewById4);
                        p60Var.p = ((InputView) findViewById4).getEditText();
                        View findViewById5 = inflate.findViewById(R.id.dialog_addin_manufacturer);
                        xk1.x(findViewById5);
                        p60Var.q = ((InputView) findViewById5).getEditText();
                        View findViewById6 = inflate.findViewById(R.id.dialog_addin_default);
                        xk1.x(findViewById6);
                        ((Button) findViewById6).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i42;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        View findViewById7 = inflate.findViewById(R.id.dialog_chooser);
                        xk1.x(findViewById7);
                        ((Button) findViewById7).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i5;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        ((Button) inflate.findViewById(R.id.dialog_help)).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i32;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        int i6 = w80.f674a;
                        p5 p5Var = p60Var.f454a;
                        String string32 = p5Var.getString(R.string.btn_save);
                        xk1.z(string32, "context.getString(R.string.btn_save)");
                        nv1.h(p5Var, "", "", inflate, new t80(string32, new z9(9, p60Var), 4), null);
                        if (xk1.g(p60.a("persist.vtools.device.backuped", "false"), "true")) {
                            EditText editText = p60Var.n;
                            if (editText == null) {
                                xk1.C1("editBrand");
                                throw null;
                            }
                            editText.setText(Build.BRAND);
                            EditText editText2 = p60Var.m;
                            if (editText2 == null) {
                                xk1.C1("editModel");
                                throw null;
                            }
                            editText2.setText(Build.MODEL);
                            EditText editText3 = p60Var.o;
                            if (editText3 == null) {
                                xk1.C1("editProductName");
                                throw null;
                            }
                            editText3.setText(Build.PRODUCT);
                            EditText editText4 = p60Var.p;
                            if (editText4 == null) {
                                xk1.C1("editDevice");
                                throw null;
                            }
                            editText4.setText(Build.DEVICE);
                            EditText editText5 = p60Var.q;
                            if (editText5 == null) {
                                xk1.C1("editManufacturer");
                                throw null;
                            }
                            editText5.setText(Build.MANUFACTURER);
                        }
                        try {
                            Object systemService = activityAddin.getSystemService("clipboard");
                            xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                            ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                            CharSequence text = itemAt != null ? itemAt.getText() : null;
                            if (text != null && text.length() != 0) {
                                byte[] decode = Base64.decode(am1.D2(text.toString()).toString(), 0);
                                xk1.z(decode, "decode(content.toString().trim(), Base64.DEFAULT)");
                                String str = new String(decode, gv.f197a);
                                Pattern compile = Pattern.compile("^.*@.*@.*@.*@.*$");
                                xk1.z(compile, "compile(pattern)");
                                if (compile.matcher(str).matches()) {
                                    p5 p5Var2 = p60Var.f454a;
                                    String string42 = p5Var2.getString(R.string.dialog_addin_device_template);
                                    xk1.z(string42, "context.getString(R.stri…og_addin_device_template)");
                                    String string52 = activityAddin.getString(R.string.dialog_addin_device_detection);
                                    xk1.z(string52, "context.getString(R.stri…g_addin_device_detection)");
                                    nv1.j(p5Var2, string42, string52, new zb(p60Var, str, 10), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(1);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(2);
                        return;
                    default:
                        ex0[] ex0VarArr7 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new e50(activityAddin, 0).d();
                        return;
                }
            }
        }));
        String string11 = getString(R.string.addin_mac_2);
        xk1.z(string11, "getString(R.string.addin_mac_2)");
        String string12 = getString(R.string.addin_mac_desc_2);
        xk1.z(string12, "getString(R.string.addin_mac_desc_2)");
        final int i5 = 4;
        arrayList.add(p(string11, string12, new Runnable(this) { // from class: a.m3
            public final /* synthetic */ ActivityAddin d;

            {
                this.d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i5;
                final int i32 = 2;
                final int i42 = 0;
                final int i52 = 1;
                ActivityAddin activityAddin = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAddin.f;
                        xk1.A(activityAddin, "$activity");
                        e50 e50Var = new e50(activityAddin, 1);
                        boolean z = e50Var.f.getThemeMode().f553a;
                        ArrayList arrayList2 = new ArrayList();
                        mj1 mj1Var = new mj1();
                        mj1Var.f378a = "全部隐藏";
                        mj1Var.c = "wm overscan reset;settings put global policy_control immersive.full=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var);
                        mj1 mj1Var2 = new mj1();
                        mj1Var2.f378a = "隐藏导航栏";
                        mj1Var2.c = "wm overscan reset;settings put global policy_control immersive.navigation=*";
                        arrayList2.add(mj1Var2);
                        mj1 mj1Var3 = new mj1();
                        mj1Var3.f378a = "隐藏状态栏";
                        mj1Var3.c = "wm overscan reset;settings put global policy_control immersive.status=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var3);
                        mj1 mj1Var4 = new mj1();
                        mj1Var4.f378a = "恢复默认";
                        mj1Var4.c = "wm overscan reset;settings put global policy_control null";
                        arrayList2.add(mj1Var4);
                        mj1 mj1Var5 = new mj1();
                        mj1Var5.f378a = "移走导航栏(overscan)";
                        Resources resources = e50Var.f.getResources();
                        mj1Var5.c = wk1.d("wm overscan 0,0,0,-", resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android")) + 1);
                        arrayList2.add(mj1Var5);
                        a90 a90Var = new a90(z, arrayList2, false, new y1(4, e50Var), 7);
                        a90Var.t0 = "请选择操作";
                        a90Var.Z();
                        a90Var.W(e50Var.f.getSupportFragmentManager(), "immersive-options");
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 13).l();
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        final p60 p60Var = new p60(activityAddin);
                        View inflate = LayoutInflater.from(activityAddin).inflate(R.layout.dialog_addin_device, (ViewGroup) null);
                        View findViewById = inflate.findViewById(R.id.dialog_addin_model);
                        xk1.x(findViewById);
                        p60Var.m = ((InputView) findViewById).getEditText();
                        View findViewById2 = inflate.findViewById(R.id.dialog_addin_brand);
                        xk1.x(findViewById2);
                        p60Var.n = ((InputView) findViewById2).getEditText();
                        View findViewById3 = inflate.findViewById(R.id.dialog_addin_name);
                        xk1.x(findViewById3);
                        p60Var.o = ((InputView) findViewById3).getEditText();
                        View findViewById4 = inflate.findViewById(R.id.dialog_addin_device);
                        xk1.x(findViewById4);
                        p60Var.p = ((InputView) findViewById4).getEditText();
                        View findViewById5 = inflate.findViewById(R.id.dialog_addin_manufacturer);
                        xk1.x(findViewById5);
                        p60Var.q = ((InputView) findViewById5).getEditText();
                        View findViewById6 = inflate.findViewById(R.id.dialog_addin_default);
                        xk1.x(findViewById6);
                        ((Button) findViewById6).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i42;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        View findViewById7 = inflate.findViewById(R.id.dialog_chooser);
                        xk1.x(findViewById7);
                        ((Button) findViewById7).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i52;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        ((Button) inflate.findViewById(R.id.dialog_help)).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i6 = i32;
                                p60 p60Var2 = p60Var;
                                switch (i6) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        int i6 = w80.f674a;
                        p5 p5Var = p60Var.f454a;
                        String string32 = p5Var.getString(R.string.btn_save);
                        xk1.z(string32, "context.getString(R.string.btn_save)");
                        nv1.h(p5Var, "", "", inflate, new t80(string32, new z9(9, p60Var), 4), null);
                        if (xk1.g(p60.a("persist.vtools.device.backuped", "false"), "true")) {
                            EditText editText = p60Var.n;
                            if (editText == null) {
                                xk1.C1("editBrand");
                                throw null;
                            }
                            editText.setText(Build.BRAND);
                            EditText editText2 = p60Var.m;
                            if (editText2 == null) {
                                xk1.C1("editModel");
                                throw null;
                            }
                            editText2.setText(Build.MODEL);
                            EditText editText3 = p60Var.o;
                            if (editText3 == null) {
                                xk1.C1("editProductName");
                                throw null;
                            }
                            editText3.setText(Build.PRODUCT);
                            EditText editText4 = p60Var.p;
                            if (editText4 == null) {
                                xk1.C1("editDevice");
                                throw null;
                            }
                            editText4.setText(Build.DEVICE);
                            EditText editText5 = p60Var.q;
                            if (editText5 == null) {
                                xk1.C1("editManufacturer");
                                throw null;
                            }
                            editText5.setText(Build.MANUFACTURER);
                        }
                        try {
                            Object systemService = activityAddin.getSystemService("clipboard");
                            xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                            ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                            CharSequence text = itemAt != null ? itemAt.getText() : null;
                            if (text != null && text.length() != 0) {
                                byte[] decode = Base64.decode(am1.D2(text.toString()).toString(), 0);
                                xk1.z(decode, "decode(content.toString().trim(), Base64.DEFAULT)");
                                String str = new String(decode, gv.f197a);
                                Pattern compile = Pattern.compile("^.*@.*@.*@.*@.*$");
                                xk1.z(compile, "compile(pattern)");
                                if (compile.matcher(str).matches()) {
                                    p5 p5Var2 = p60Var.f454a;
                                    String string42 = p5Var2.getString(R.string.dialog_addin_device_template);
                                    xk1.z(string42, "context.getString(R.stri…og_addin_device_template)");
                                    String string52 = activityAddin.getString(R.string.dialog_addin_device_detection);
                                    xk1.z(string52, "context.getString(R.stri…g_addin_device_detection)");
                                    nv1.j(p5Var2, string42, string52, new zb(p60Var, str, 10), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(1);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(2);
                        return;
                    default:
                        ex0[] ex0VarArr7 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new e50(activityAddin, 0).d();
                        return;
                }
            }
        }));
        String string13 = getString(R.string.addin_force_dex_compile);
        xk1.z(string13, "getString(R.string.addin_force_dex_compile)");
        String string14 = getString(R.string.addin_force_dex_compile_desc);
        xk1.z(string14, "getString(R.string.addin_force_dex_compile_desc)");
        final int i6 = 5;
        arrayList.add(p(string13, string14, new Runnable(this) { // from class: a.m3
            public final /* synthetic */ ActivityAddin d;

            {
                this.d = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i22 = i6;
                final int i32 = 2;
                final int i42 = 0;
                final int i52 = 1;
                ActivityAddin activityAddin = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityAddin.f;
                        xk1.A(activityAddin, "$activity");
                        e50 e50Var = new e50(activityAddin, 1);
                        boolean z = e50Var.f.getThemeMode().f553a;
                        ArrayList arrayList2 = new ArrayList();
                        mj1 mj1Var = new mj1();
                        mj1Var.f378a = "全部隐藏";
                        mj1Var.c = "wm overscan reset;settings put global policy_control immersive.full=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var);
                        mj1 mj1Var2 = new mj1();
                        mj1Var2.f378a = "隐藏导航栏";
                        mj1Var2.c = "wm overscan reset;settings put global policy_control immersive.navigation=*";
                        arrayList2.add(mj1Var2);
                        mj1 mj1Var3 = new mj1();
                        mj1Var3.f378a = "隐藏状态栏";
                        mj1Var3.c = "wm overscan reset;settings put global policy_control immersive.status=apps,-android,-com.android.systemui";
                        arrayList2.add(mj1Var3);
                        mj1 mj1Var4 = new mj1();
                        mj1Var4.f378a = "恢复默认";
                        mj1Var4.c = "wm overscan reset;settings put global policy_control null";
                        arrayList2.add(mj1Var4);
                        mj1 mj1Var5 = new mj1();
                        mj1Var5.f378a = "移走导航栏(overscan)";
                        Resources resources = e50Var.f.getResources();
                        mj1Var5.c = wk1.d("wm overscan 0,0,0,-", resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android")) + 1);
                        arrayList2.add(mj1Var5);
                        a90 a90Var = new a90(z, arrayList2, false, new y1(4, e50Var), 7);
                        a90Var.t0 = "请选择操作";
                        a90Var.Z();
                        a90Var.W(e50Var.f.getSupportFragmentManager(), "immersive-options");
                        return;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 13).l();
                        return;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        final p60 p60Var = new p60(activityAddin);
                        View inflate = LayoutInflater.from(activityAddin).inflate(R.layout.dialog_addin_device, (ViewGroup) null);
                        View findViewById = inflate.findViewById(R.id.dialog_addin_model);
                        xk1.x(findViewById);
                        p60Var.m = ((InputView) findViewById).getEditText();
                        View findViewById2 = inflate.findViewById(R.id.dialog_addin_brand);
                        xk1.x(findViewById2);
                        p60Var.n = ((InputView) findViewById2).getEditText();
                        View findViewById3 = inflate.findViewById(R.id.dialog_addin_name);
                        xk1.x(findViewById3);
                        p60Var.o = ((InputView) findViewById3).getEditText();
                        View findViewById4 = inflate.findViewById(R.id.dialog_addin_device);
                        xk1.x(findViewById4);
                        p60Var.p = ((InputView) findViewById4).getEditText();
                        View findViewById5 = inflate.findViewById(R.id.dialog_addin_manufacturer);
                        xk1.x(findViewById5);
                        p60Var.q = ((InputView) findViewById5).getEditText();
                        View findViewById6 = inflate.findViewById(R.id.dialog_addin_default);
                        xk1.x(findViewById6);
                        ((Button) findViewById6).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i62 = i42;
                                p60 p60Var2 = p60Var;
                                switch (i62) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        View findViewById7 = inflate.findViewById(R.id.dialog_chooser);
                        xk1.x(findViewById7);
                        ((Button) findViewById7).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i62 = i52;
                                p60 p60Var2 = p60Var;
                                switch (i62) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        ((Button) inflate.findViewById(R.id.dialog_help)).setOnClickListener(new View.OnClickListener() { // from class: a.o60
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                int i62 = i32;
                                p60 p60Var2 = p60Var;
                                switch (i62) {
                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                        xk1.A(p60Var2, "this$0");
                                        if (!xk1.g(p60.a(p60Var2.b, "false"), "true")) {
                                            EditText editText = p60Var2.n;
                                            if (editText == null) {
                                                xk1.C1("editBrand");
                                                throw null;
                                            }
                                            editText.setText(Build.BRAND);
                                            EditText editText2 = p60Var2.m;
                                            if (editText2 == null) {
                                                xk1.C1("editModel");
                                                throw null;
                                            }
                                            editText2.setText(Build.MODEL);
                                            EditText editText3 = p60Var2.o;
                                            if (editText3 == null) {
                                                xk1.C1("editProductName");
                                                throw null;
                                            }
                                            editText3.setText(Build.PRODUCT);
                                            EditText editText4 = p60Var2.p;
                                            if (editText4 == null) {
                                                xk1.C1("editDevice");
                                                throw null;
                                            }
                                            editText4.setText(Build.DEVICE);
                                            EditText editText5 = p60Var2.q;
                                            if (editText5 != null) {
                                                editText5.setText(Build.MANUFACTURER);
                                                return;
                                            } else {
                                                xk1.C1("editManufacturer");
                                                throw null;
                                            }
                                        }
                                        EditText editText6 = p60Var2.n;
                                        if (editText6 == null) {
                                            xk1.C1("editBrand");
                                            throw null;
                                        }
                                        String str = Build.BRAND;
                                        xk1.z(str, "BRAND");
                                        editText6.setText(p60.a(p60Var2.c, str));
                                        EditText editText7 = p60Var2.m;
                                        if (editText7 == null) {
                                            xk1.C1("editModel");
                                            throw null;
                                        }
                                        String str2 = Build.MODEL;
                                        xk1.z(str2, "MODEL");
                                        editText7.setText(p60.a(p60Var2.d, str2));
                                        EditText editText8 = p60Var2.o;
                                        if (editText8 == null) {
                                            xk1.C1("editProductName");
                                            throw null;
                                        }
                                        String str3 = Build.PRODUCT;
                                        xk1.z(str3, "PRODUCT");
                                        editText8.setText(p60.a(p60Var2.e, str3));
                                        EditText editText9 = p60Var2.p;
                                        if (editText9 == null) {
                                            xk1.C1("editDevice");
                                            throw null;
                                        }
                                        String str4 = Build.DEVICE;
                                        xk1.z(str4, "DEVICE");
                                        editText9.setText(p60.a(p60Var2.f, str4));
                                        EditText editText10 = p60Var2.q;
                                        if (editText10 == null) {
                                            xk1.C1("editManufacturer");
                                            throw null;
                                        }
                                        String str5 = Build.MANUFACTURER;
                                        xk1.z(str5, "MANUFACTURER");
                                        editText10.setText(p60.a(p60Var2.g, str5));
                                        return;
                                    case 1:
                                        xk1.A(p60Var2, "this$0");
                                        p5 p5Var = p60Var2.f454a;
                                        String[] stringArray = p5Var.getResources().getStringArray(R.array.config_device_templates);
                                        xk1.z(stringArray, "context.resources.getStr….config_device_templates)");
                                        ArrayList arrayList3 = new ArrayList(stringArray.length);
                                        for (String str6 : stringArray) {
                                            mj1 mj1Var6 = new mj1();
                                            mj1Var6.f378a = str6;
                                            arrayList3.add(mj1Var6);
                                        }
                                        ArrayList arrayList4 = new ArrayList(arrayList3);
                                        String[] stringArray2 = p5Var.getResources().getStringArray(R.array.config_device_templates_data);
                                        xk1.z(stringArray2, "context.resources.getStr…ig_device_templates_data)");
                                        new a90(p5Var.getThemeMode().f553a, arrayList4, false, new a2(arrayList4, p60Var2, stringArray2, 3), 7).W(p5Var.getSupportFragmentManager(), "device-template-chooser");
                                        return;
                                    default:
                                        xk1.A(p60Var2, "this$0");
                                        int i7 = w80.f674a;
                                        p5 p5Var2 = p60Var2.f454a;
                                        String string32 = p5Var2.getString(R.string.btn_help);
                                        xk1.z(string32, "context.getString(R.string.btn_help)");
                                        String string42 = p5Var2.getString(R.string.dialog_addin_device_desc);
                                        xk1.z(string42, "context.getString(R.stri…dialog_addin_device_desc)");
                                        nv1.a(p5Var2, string32, string42, null);
                                        return;
                                }
                            }
                        });
                        int i62 = w80.f674a;
                        p5 p5Var = p60Var.f454a;
                        String string32 = p5Var.getString(R.string.btn_save);
                        xk1.z(string32, "context.getString(R.string.btn_save)");
                        nv1.h(p5Var, "", "", inflate, new t80(string32, new z9(9, p60Var), 4), null);
                        if (xk1.g(p60.a("persist.vtools.device.backuped", "false"), "true")) {
                            EditText editText = p60Var.n;
                            if (editText == null) {
                                xk1.C1("editBrand");
                                throw null;
                            }
                            editText.setText(Build.BRAND);
                            EditText editText2 = p60Var.m;
                            if (editText2 == null) {
                                xk1.C1("editModel");
                                throw null;
                            }
                            editText2.setText(Build.MODEL);
                            EditText editText3 = p60Var.o;
                            if (editText3 == null) {
                                xk1.C1("editProductName");
                                throw null;
                            }
                            editText3.setText(Build.PRODUCT);
                            EditText editText4 = p60Var.p;
                            if (editText4 == null) {
                                xk1.C1("editDevice");
                                throw null;
                            }
                            editText4.setText(Build.DEVICE);
                            EditText editText5 = p60Var.q;
                            if (editText5 == null) {
                                xk1.C1("editManufacturer");
                                throw null;
                            }
                            editText5.setText(Build.MANUFACTURER);
                        }
                        try {
                            Object systemService = activityAddin.getSystemService("clipboard");
                            xk1.y(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                            ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
                            ClipData.Item itemAt = primaryClip != null ? primaryClip.getItemAt(0) : null;
                            CharSequence text = itemAt != null ? itemAt.getText() : null;
                            if (text != null && text.length() != 0) {
                                byte[] decode = Base64.decode(am1.D2(text.toString()).toString(), 0);
                                xk1.z(decode, "decode(content.toString().trim(), Base64.DEFAULT)");
                                String str = new String(decode, gv.f197a);
                                Pattern compile = Pattern.compile("^.*@.*@.*@.*@.*$");
                                xk1.z(compile, "compile(pattern)");
                                if (compile.matcher(str).matches()) {
                                    p5 p5Var2 = p60Var.f454a;
                                    String string42 = p5Var2.getString(R.string.dialog_addin_device_template);
                                    xk1.z(string42, "context.getString(R.stri…og_addin_device_template)");
                                    String string52 = activityAddin.getString(R.string.dialog_addin_device_detection);
                                    xk1.z(string52, "context.getString(R.stri…g_addin_device_detection)");
                                    nv1.j(p5Var2, string42, string52, new zb(p60Var, str, 10), null);
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(1);
                        return;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new n1(activityAddin, 15).i(2);
                        return;
                    default:
                        ex0[] ex0VarArr7 = ActivityAddin.f;
                        xk1.A(activityAddin, "$context");
                        new e50(activityAddin, 0).d();
                        return;
                }
            }
        }));
        ((ListView) gu1Var.a(ex0VarArr[0])).setAdapter((ListAdapter) new SimpleAdapter(listView.getContext(), arrayList, R.layout.list_item_action, new String[]{"Title", "Desc"}, new int[]{R.id.Title, R.id.Desc}));
        ((ListView) gu1Var.a(ex0VarArr[0])).setOnItemClickListener(this.e);
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_sundry));
    }
}
