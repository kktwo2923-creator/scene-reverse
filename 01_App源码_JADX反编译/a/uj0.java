package a;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class uj0 {
    public static WindowManager e;
    public static Boolean f = Boolean.FALSE;

    /* renamed from: a, reason: collision with root package name */
    public final lr0 f621a;
    public final Context b;
    public View c;
    public final ym1 d;

    public uj0(Context context, lr0 lr0Var) {
        this.f621a = lr0Var;
        Context applicationContext = context.getApplicationContext();
        xk1.z(applicationContext, "context.applicationContext");
        this.b = applicationContext;
        this.d = new ym1(lh0.j);
    }

    public final void a() {
        View view = this.c;
        if (view != null) {
            try {
                WindowManager windowManager = e;
                if (windowManager != null) {
                    windowManager.removeView(view);
                }
            } catch (Exception unused) {
            }
            this.c = null;
        }
        if (xk1.g(f, Boolean.TRUE)) {
            f = Boolean.FALSE;
            lr0 lr0Var = this.f621a;
            if (lr0Var != null) {
                lr0Var.b();
            }
        }
    }

    public final View b(Context context) {
        String str;
        CharSequence loadLabel;
        ym1 ym1Var = this.d;
        String str2 = (String) ww.w2(am1.w2((String) ym1Var.a(), new String[]{":"}, 0, 6));
        View inflate = LayoutInflater.from(context).inflate(R.layout.fw_quick_panel_adb, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.fw_title);
        try {
            PackageManager packageManager = context.getPackageManager();
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(str2, 0).applicationInfo;
            if (applicationInfo == null || (loadLabel = applicationInfo.loadLabel(packageManager)) == null || (str = loadLabel.toString()) == null) {
                str = (String) ym1Var.a();
            }
            textView.setText(str);
        } catch (Exception unused) {
            textView.setText((String) ym1Var.a());
        }
        int i = 2;
        inflate.setOnTouchListener(new vk(inflate.findViewById(R.id.popup_window), i, this));
        boolean z = true;
        z = true;
        inflate.setOnKeyListener(new cj0(z ? 1 : 0, this));
        ((ImageView) inflate.findViewById(R.id.fw_float_close)).setOnClickListener(new ma0(i, this));
        int i2 = 4;
        mx1 mx1Var = new mx1(inflate, i2);
        View findViewById = inflate.findViewById(R.id.fw_float_monitor);
        Boolean j = qh0.c.j();
        Boolean bool = Boolean.TRUE;
        findViewById.setSelected(xk1.g(j, bool));
        findViewById.setOnClickListener(new ia0(findViewById, z ? 1 : 0));
        View findViewById2 = inflate.findViewById(R.id.fw_float_task);
        findViewById2.setSelected(bk0.g.h());
        findViewById2.setOnClickListener(new ia0(findViewById2, i));
        View findViewById3 = inflate.findViewById(R.id.fw_float_threads);
        findViewById3.setSelected(wi0.v.h());
        int i3 = 3;
        findViewById3.setOnClickListener(new ia0(findViewById3, i3));
        View findViewById4 = inflate.findViewById(R.id.fw_float_fps);
        findViewById4.setSelected(xk1.g(gi0.z.g(), bool));
        findViewById4.setOnClickListener(new ia0(findViewById4, i2));
        View findViewById5 = inflate.findViewById(R.id.fw_float_monitor_mini);
        findViewById5.setSelected(xk1.g(li0.z.g(), bool));
        findViewById5.setOnClickListener(new ia0(findViewById5, 5));
        TextView textView2 = (TextView) inflate.findViewById(R.id.fw_scene_version);
        textView2.setText("SCENE " + textView2.getContext().getPackageManager().getPackageInfo(textView2.getContext().getPackageName(), 0).versionName);
        CompoundButton compoundButton = (CompoundButton) inflate.findViewById(R.id.fw_perf_boost);
        compoundButton.setChecked(mz.o);
        mz mzVar = new mz();
        if (!mz.H() && !mz.I()) {
            z = false;
        }
        compoundButton.setEnabled(z);
        compoundButton.setVisibility(((mz.H() || mz.I()) && xk1.g(Build.PRODUCT, "PD2509") && xk1.g(Build.MODEL, "V2509A")) ? 0 : 8);
        compoundButton.setOnClickListener(new vh(compoundButton, mzVar, mx1Var, 24));
        compoundButton.setOnLongClickListener(new bz0(i3, compoundButton));
        return inflate;
    }
}
