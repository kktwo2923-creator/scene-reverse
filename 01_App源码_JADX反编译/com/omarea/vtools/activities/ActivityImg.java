package com.omarea.vtools.activities;

import a.a90;
import a.am1;
import a.ex0;
import a.f30;
import a.fd1;
import a.ff1;
import a.gu1;
import a.ir;
import a.lx0;
import a.mj1;
import a.mz;
import a.nv1;
import a.p5;
import a.q30;
import a.q4;
import a.sq;
import a.ta1;
import a.va1;
import a.vz;
import a.w80;
import a.ww;
import a.xk1;
import a.z9;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityImg;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ActivityImg extends p5 {
    public static final /* synthetic */ ex0[] l;
    public final gu1 d = xk1.o(this, R.id.choose_img_flash);
    public final gu1 e = xk1.o(this, R.id.choose_partition_export);
    public final gu1 f = xk1.o(this, R.id.kernel_version);
    public final gu1 g = xk1.o(this, R.id.os_incremental);
    public final gu1 h = xk1.o(this, R.id.slot);
    public final gu1 i = xk1.o(this, R.id.slot_view);
    public final gu1 j = xk1.o(this, R.id.space);
    public final gu1 k = xk1.o(this, R.id.twrp_injector);

    static {
        va1 va1Var = new va1(ActivityImg.class, "choose_img_flash", "getChoose_img_flash()Landroid/widget/Button;");
        fd1.f150a.getClass();
        l = new ex0[]{va1Var, new va1(ActivityImg.class, "choose_partition_export", "getChoose_partition_export()Landroid/widget/Button;"), new va1(ActivityImg.class, "kernel_version", "getKernel_version()Landroid/widget/TextView;"), new va1(ActivityImg.class, "os_incremental", "getOs_incremental()Landroid/widget/TextView;"), new va1(ActivityImg.class, "slot", "getSlot()Landroid/widget/TextView;"), new va1(ActivityImg.class, "slot_view", "getSlot_view()Landroid/widget/LinearLayout;"), new va1(ActivityImg.class, "space", "getSpace()Landroid/widget/TextView;"), new va1(ActivityImg.class, "twrp_injector", "getTwrp_injector()Landroid/widget/Button;")};
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1 || intent == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            String C = nv1.C(this, intent.getData());
            if (C == null) {
                Toast.makeText(this, getString(R.string.img_file_not_found), 0).show();
                return;
            } else if (am1.e2(C, ".img", false)) {
                q(C);
                return;
            } else {
                Toast.makeText(this, getString(R.string.img_file_invalid), 0).show();
                return;
            }
        }
        Bundle extras = intent.getExtras();
        if (extras == null || !extras.containsKey("file")) {
            Toast.makeText(this, getString(R.string.img_file_not_found), 0).show();
            return;
        }
        Bundle extras2 = intent.getExtras();
        xk1.x(extras2);
        String string = extras2.getString("file");
        xk1.x(string);
        q(string);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        setContentView(R.layout.activity_img);
        setBackArrow();
        String i0 = q30.i0("ro.boot.slot_suffix");
        int length = i0.length();
        ex0[] ex0VarArr = l;
        if (length == 0) {
            ((LinearLayout) this.i.a(ex0VarArr[5])).setVisibility(8);
        } else {
            ((TextView) this.h.a(ex0VarArr[4])).setText(i0);
        }
        long j = 1024;
        long availableBytes = (new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes() / j) / j;
        TextView textView = (TextView) this.j.a(ex0VarArr[6]);
        if (availableBytes > 8192) {
            str = (availableBytes / j) + "GB";
        } else {
            str = availableBytes + "MB";
        }
        textView.setText(str);
        String i02 = q30.i0("ro.build.version.incremental");
        ((TextView) this.g.a(ex0VarArr[3])).setText(q30.s1(Build.VERSION.SDK_INT) + "   " + i02);
        lx0 lx0Var = lx0.f363a;
        final int i = 2;
        ((TextView) this.f.a(ex0VarArr[2])).setText(lx0.d("/proc/version"));
        boolean z = false;
        z = false;
        z = false;
        Button button = (Button) this.d.a(ex0VarArr[0]);
        final int i2 = z ? 1 : 0;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: a.cb
            public final /* synthetic */ ActivityImg d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ActivityImg activityImg = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityImg.l;
                        xk1.A(activityImg, "this$0");
                        activityImg.p(new z9(2, activityImg));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityImg.l;
                        xk1.A(activityImg, "this$0");
                        List<ff1> r = activityImg.r();
                        if (r == null) {
                            int i4 = w80.f674a;
                            String string = activityImg.getString(R.string.device_unsupport);
                            xk1.z(string, "getString(R.string.device_unsupport)");
                            nv1.H(activityImg, string, null);
                            break;
                        } else {
                            Context context = activityImg.getContext();
                            boolean z2 = activityImg.getThemeMode().f553a;
                            ArrayList arrayList = new ArrayList(sq.Y1(r, 10));
                            for (ff1 ff1Var : r) {
                                mj1 mj1Var = new mj1();
                                mj1Var.c = ff1Var.c;
                                mj1Var.f378a = ff1Var.b;
                                arrayList.add(mj1Var);
                            }
                            a90 a90Var = new a90(z2, new ArrayList(arrayList), false, new y1(3, activityImg), 7);
                            String string2 = context.getString(R.string.img_choose_partition);
                            xk1.z(string2, "context.getString(R.string.img_choose_partition)");
                            a90Var.t0 = string2;
                            a90Var.Z();
                            a90Var.W(activityImg.getSupportFragmentManager(), "partitions-chooser");
                            break;
                        }
                    default:
                        ex0[] ex0VarArr4 = ActivityImg.l;
                        xk1.A(activityImg, "this$0");
                        activityImg.p(new nx(15, activityImg));
                        break;
                }
            }
        });
        final int i3 = 1;
        ((Button) this.e.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.cb
            public final /* synthetic */ ActivityImg d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                ActivityImg activityImg = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityImg.l;
                        xk1.A(activityImg, "this$0");
                        activityImg.p(new z9(2, activityImg));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityImg.l;
                        xk1.A(activityImg, "this$0");
                        List<ff1> r = activityImg.r();
                        if (r == null) {
                            int i4 = w80.f674a;
                            String string = activityImg.getString(R.string.device_unsupport);
                            xk1.z(string, "getString(R.string.device_unsupport)");
                            nv1.H(activityImg, string, null);
                            break;
                        } else {
                            Context context = activityImg.getContext();
                            boolean z2 = activityImg.getThemeMode().f553a;
                            ArrayList arrayList = new ArrayList(sq.Y1(r, 10));
                            for (ff1 ff1Var : r) {
                                mj1 mj1Var = new mj1();
                                mj1Var.c = ff1Var.c;
                                mj1Var.f378a = ff1Var.b;
                                arrayList.add(mj1Var);
                            }
                            a90 a90Var = new a90(z2, new ArrayList(arrayList), false, new y1(3, activityImg), 7);
                            String string2 = context.getString(R.string.img_choose_partition);
                            xk1.z(string2, "context.getString(R.string.img_choose_partition)");
                            a90Var.t0 = string2;
                            a90Var.Z();
                            a90Var.W(activityImg.getSupportFragmentManager(), "partitions-chooser");
                            break;
                        }
                    default:
                        ex0[] ex0VarArr4 = ActivityImg.l;
                        xk1.A(activityImg, "this$0");
                        activityImg.p(new nx(15, activityImg));
                        break;
                }
            }
        });
        ex0 ex0Var = ex0VarArr[7];
        gu1 gu1Var = this.k;
        Button button2 = (Button) gu1Var.a(ex0Var);
        if (xk1.L0() && !xk1.C && !xk1.D) {
            z = true;
        }
        button2.setEnabled(z);
        ((Button) gu1Var.a(ex0VarArr[7])).setOnClickListener(new View.OnClickListener(this) { // from class: a.cb
            public final /* synthetic */ ActivityImg d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i;
                ActivityImg activityImg = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityImg.l;
                        xk1.A(activityImg, "this$0");
                        activityImg.p(new z9(2, activityImg));
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityImg.l;
                        xk1.A(activityImg, "this$0");
                        List<ff1> r = activityImg.r();
                        if (r == null) {
                            int i4 = w80.f674a;
                            String string = activityImg.getString(R.string.device_unsupport);
                            xk1.z(string, "getString(R.string.device_unsupport)");
                            nv1.H(activityImg, string, null);
                            break;
                        } else {
                            Context context = activityImg.getContext();
                            boolean z2 = activityImg.getThemeMode().f553a;
                            ArrayList arrayList = new ArrayList(sq.Y1(r, 10));
                            for (ff1 ff1Var : r) {
                                mj1 mj1Var = new mj1();
                                mj1Var.c = ff1Var.c;
                                mj1Var.f378a = ff1Var.b;
                                arrayList.add(mj1Var);
                            }
                            a90 a90Var = new a90(z2, new ArrayList(arrayList), false, new y1(3, activityImg), 7);
                            String string2 = context.getString(R.string.img_choose_partition);
                            xk1.z(string2, "context.getString(R.string.img_choose_partition)");
                            a90Var.t0 = string2;
                            a90Var.Z();
                            a90Var.W(activityImg.getSupportFragmentManager(), "partitions-chooser");
                            break;
                        }
                    default:
                        ex0[] ex0VarArr4 = ActivityImg.l;
                        xk1.A(activityImg, "this$0");
                        activityImg.p(new nx(15, activityImg));
                        break;
                }
            }
        });
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_img));
    }

    public final void p(Runnable runnable) {
        boolean z = false;
        String m0 = q30.m0(false);
        int i = 1;
        if (m0 != null && (xk1.g(m0, "mqsas") || xk1.g(m0, "xsu"))) {
            z = true;
        }
        f30 f30Var = f30.f142a;
        boolean d2 = am1.d2(f30.m("id"), "gid=1000(system)");
        if (!z && !d2) {
            runnable.run();
        } else {
            int i2 = w80.f674a;
            nv1.a0(this, "危险操作", "你的设备可能未解锁BL，修改系统分区会导致无法开机，确定要继续吗？", new z9(i, runnable), null, 16);
        }
    }

    public final void q(String str) {
        List<ff1> r = r();
        int i = 1;
        String substring = str.substring(am1.n2(str, "/", 6) + 1, am1.n2(str, ".", 6));
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        String lowerCase = substring.toLowerCase(Locale.ROOT);
        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (r == null) {
            int i2 = w80.f674a;
            String string = getString(R.string.device_unsupport);
            xk1.z(string, "getString(R.string.device_unsupport)");
            nv1.H(this, string, null);
            return;
        }
        Context context = getContext();
        boolean z = getThemeMode().f553a;
        ArrayList arrayList = new ArrayList(sq.Y1(r, 10));
        for (ff1 ff1Var : r) {
            mj1 mj1Var = new mj1();
            mj1Var.c = ff1Var.c;
            String str2 = ff1Var.b;
            mj1Var.f378a = str2;
            mj1Var.d = xk1.g(str2, lowerCase);
            arrayList.add(mj1Var);
        }
        a90 a90Var = new a90(z, new ArrayList(arrayList), false, new q4(this, str, i), 7);
        String string2 = context.getString(R.string.img_choose_partition);
        xk1.z(string2, "context.getString(R.string.img_choose_partition)");
        a90Var.t0 = string2;
        a90Var.Z();
        String concat = "IMG File: ".concat(str);
        xk1.A(concat, "message");
        a90Var.u0 = concat;
        a90Var.Y();
        a90Var.W(getSupportFragmentManager(), "partitions-chooser");
    }

    public final List r() {
        String str;
        new ta1(this, null);
        new Handler(Looper.getMainLooper());
        String[] strArr = ir.b;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                str = null;
                break;
            }
            str = strArr[i];
            xk1.A(str, "path");
            File file = new File(str);
            if (file.exists() && file.isDirectory()) {
                break;
            }
            f30 f30Var = f30.f142a;
            if (am1.z2(f30.M("path-basic-info", str, 10000L), "dir")) {
                break;
            }
            i++;
        }
        ArrayList K = str != null ? mz.K(str, false) : null;
        if (K == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : K) {
            ff1 ff1Var = (ff1) obj;
            if (!xk1.g(ff1Var.b, "data") && !xk1.g(ff1Var.b, "userdata")) {
                arrayList.add(obj);
            }
        }
        return ww.L2(arrayList, new vz(23));
    }
}
