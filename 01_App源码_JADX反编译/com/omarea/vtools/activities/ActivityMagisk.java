package com.omarea.vtools.activities;

import a.al;
import a.ex0;
import a.fd1;
import a.gu1;
import a.ho0;
import a.nv1;
import a.p5;
import a.ta1;
import a.tb;
import a.va1;
import a.w80;
import a.xk1;
import android.os.Bundle;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityMagisk;

/* loaded from: classes.dex */
public final class ActivityMagisk extends p5 {
    public static final /* synthetic */ ex0[] f;
    public final gu1 d = xk1.o(this, R.id.magisk_files);
    public al e;

    static {
        va1 va1Var = new va1(ActivityMagisk.class, "magisk_files", "getMagisk_files()Landroidx/recyclerview/widget/RecyclerView;");
        fd1.f150a.getClass();
        f = new ex0[]{va1Var};
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_magisk);
        setBackArrow();
        final int i = 1;
        if (xk1.L0()) {
            final int i2 = 0;
            if (!xk1.K0()) {
                int i3 = w80.f674a;
                String string = getString(R.string.magisk_install_title);
                xk1.z(string, "getString(R.string.magisk_install_title)");
                String string2 = getString(R.string.magisk_install_desc);
                xk1.z(string2, "getString(R.string.magisk_install_desc)");
                nv1.j(this, string, string2, new Runnable(this) { // from class: a.sb
                    public final /* synthetic */ ActivityMagisk d;

                    {
                        this.d = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i2;
                        ActivityMagisk activityMagisk = this.d;
                        switch (i4) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr = ActivityMagisk.f;
                                xk1.A(activityMagisk, "this$0");
                                if (!xk1.x0(activityMagisk.getContext())) {
                                    Toast.makeText(activityMagisk.getContext(), ">_<", 0).show();
                                    break;
                                } else {
                                    Toast.makeText(activityMagisk.getContext(), "OK!", 1).show();
                                    activityMagisk.recreate();
                                    break;
                                }
                            default:
                                ex0[] ex0VarArr2 = ActivityMagisk.f;
                                xk1.A(activityMagisk, "this$0");
                                activityMagisk.finish();
                                break;
                        }
                    }
                }, new Runnable(this) { // from class: a.sb
                    public final /* synthetic */ ActivityMagisk d;

                    {
                        this.d = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i4 = i;
                        ActivityMagisk activityMagisk = this.d;
                        switch (i4) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr = ActivityMagisk.f;
                                xk1.A(activityMagisk, "this$0");
                                if (!xk1.x0(activityMagisk.getContext())) {
                                    Toast.makeText(activityMagisk.getContext(), ">_<", 0).show();
                                    break;
                                } else {
                                    Toast.makeText(activityMagisk.getContext(), "OK!", 1).show();
                                    activityMagisk.recreate();
                                    break;
                                }
                            default:
                                ex0[] ex0VarArr2 = ActivityMagisk.f;
                                xk1.A(activityMagisk, "this$0");
                                activityMagisk.finish();
                                break;
                        }
                    }
                });
            }
            al alVar = new al(nv1.s(xk1.n0()), new tb(this, 0), new ta1(this, null), null, false);
            alVar.k = new tb(this, 1);
            this.e = alVar;
            ex0[] ex0VarArr = f;
            ex0 ex0Var = ex0VarArr[0];
            gu1 gu1Var = this.d;
            ((RecyclerView) gu1Var.a(ex0Var)).setLayoutManager(new LinearLayoutManager(1));
            ((RecyclerView) gu1Var.a(ex0VarArr[0])).setAdapter(this.e);
        } else {
            Toast.makeText(getContext(), getString(R.string.magisk_uninstalled), 1).show();
        }
        getOnBackPressedDispatcher().a(this, new ho0(this, 8));
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_app_magisk));
    }
}
