package a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFpsSessions;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class d80 {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f100a;

    public /* synthetic */ d80(p5 p5Var, int i) {
        if (i != 1) {
            xk1.A(p5Var, "activity");
            this.f100a = p5Var;
        } else {
            xk1.A(p5Var, "context");
            this.f100a = p5Var;
        }
    }

    public d80(ActivityFpsSessions activityFpsSessions) {
        this.f100a = activityFpsSessions;
    }

    public void a(TextView textView, boolean z) {
        Object obj;
        p5 p5Var = this.f100a;
        ArrayList h = new n1(p5Var, 11).h();
        ArrayList arrayList = new ArrayList(sq.Y1(h, 10));
        Iterator it = h.iterator();
        while (it.hasNext()) {
            h30 h30Var = (h30) it.next();
            mj1 mj1Var = new mj1();
            mj1Var.f378a = h30Var.c;
            mj1Var.c = h30Var.d;
            arrayList.add(mj1Var);
        }
        vg1 vg1Var = z ? new vg1(p5Var, 1) : new vg1(p5Var, 0);
        ArrayList b = vg1Var.b("scene:monitor_fps");
        if (!(!arrayList.isEmpty()) && !(!b.isEmpty())) {
            Toast.makeText(p5Var, p5Var.getString(R.string.task_none_actions), 0).show();
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = b.iterator();
        while (it2.hasNext()) {
            h30 h30Var2 = (h30) it2.next();
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it3.next();
                    if (xk1.g(((mj1) obj).c, h30Var2.d)) {
                        break;
                    }
                }
            }
            mj1 mj1Var2 = (mj1) obj;
            if (mj1Var2 != null) {
                arrayList2.add(mj1Var2);
            }
        }
        if (!(true ^ arrayList.isEmpty())) {
            Toast.makeText(p5Var, p5Var.getString(R.string.task_none_actions), 0).show();
            return;
        }
        f90 f90Var = new f90(p5Var.getThemeMode().f553a, new ArrayList(arrayList), new ArrayList(arrayList2), true, new c80(vg1Var, this, z, textView));
        String string = p5Var.getString(R.string.task_choose_actions);
        xk1.z(string, "context.getString(R.string.task_choose_actions)");
        f90Var.s0 = string;
        f90Var.X();
        f90Var.W(p5Var.getSupportFragmentManager(), "custom-action-picker");
    }

    public void b(boolean z, lr0 lr0Var) {
        p5 p5Var = this.f100a;
        View inflate = LayoutInflater.from(p5Var).inflate(R.layout.dialog_theme_style, (ViewGroup) null);
        SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.theme_fg_blur);
        SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.theme_bg_blur);
        fq fqVar = Scene.e;
        switchOptionItemView.setChecked(nv1.E().getBoolean("theme_fg_blur", true));
        switchOptionItemView2.setChecked(z && nv1.E().getBoolean("theme_bg_blur", false));
        if (!z) {
            switchOptionItemView2.setEnabled(false);
        }
        int i = w80.f674a;
        u80 m = nv1.m(p5Var, inflate, true);
        m.b(false);
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new d71(switchOptionItemView, switchOptionItemView2, lr0Var, m, 8));
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 25));
    }

    public void c(TextView textView, boolean z) {
        p5 p5Var = this.f100a;
        ArrayList b = (z ? new vg1(p5Var, 1) : new vg1(p5Var, 0)).b("scene:monitor_fps");
        ArrayList arrayList = new ArrayList(sq.Y1(b, 10));
        Iterator it = b.iterator();
        while (it.hasNext()) {
            arrayList.add(((h30) it.next()).c);
        }
        String obj = am1.D2(ww.B2(arrayList, "\n\n", null, null, null, 62)).toString();
        if (z) {
            textView.setText(am1.E2("开始录制时执行\n" + obj).toString());
        } else {
            textView.setText(am1.E2("结束录制时执行\n" + obj).toString());
        }
    }
}
