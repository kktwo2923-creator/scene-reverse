package a;

import android.content.Intent;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.TreemapView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActionPageOnline;
import com.omarea.vtools.activities.ActivityAddinOnline;
import com.omarea.vtools.activities.ActivityAppDetails;
import com.omarea.vtools.activities.ActivityAppXposedDetails;
import com.omarea.vtools.activities.ActivityFileSelector;
import com.omarea.vtools.activities.ActivityFiles;
import com.omarea.vtools.activities.ActivityFilesTreemap;
import com.omarea.vtools.activities.ActivityMagisk;
import com.omarea.vtools.activities.ActivityMiuiCloudProfile;
import com.omarea.vtools.activities.ActivityPowerBench;
import com.omarea.vtools.activities.ActivityScreenTest;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ho0 extends a61 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho0(oo0 oo0Var) {
        super(false);
        this.d = 0;
        this.e = oo0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ho0(p5 p5Var, int i) {
        super(true);
        this.d = i;
        this.e = p5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x009c, code lost:
    
        if (a.xk1.g(r2, new a.jw0(r1).toString()) != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
    
        if (a.am1.D2(r1).toString().length() == 0) goto L39;
     */
    @Override // a.a61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        ActivityMiuiCloudProfile activityMiuiCloudProfile;
        String b;
        int i = this.d;
        int i2 = 1;
        Object obj = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                oo0 oo0Var = (oo0) obj;
                oo0Var.u(true);
                if (!oo0Var.h.f15a) {
                    oo0Var.g.b();
                    break;
                } else {
                    oo0Var.I();
                    break;
                }
            case 1:
                ActionPageOnline actionPageOnline = (ActionPageOnline) obj;
                ex0[] ex0VarArr = ActionPageOnline.p;
                if (!actionPageOnline.p().canGoBack()) {
                    actionPageOnline.continueOnBackPressed(this);
                    break;
                } else {
                    actionPageOnline.p().goBack();
                    break;
                }
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityAddinOnline activityAddinOnline = (ActivityAddinOnline) obj;
                ex0[] ex0VarArr2 = ActivityAddinOnline.g;
                if (!activityAddinOnline.p().canGoBack()) {
                    activityAddinOnline.continueOnBackPressed(this);
                    break;
                } else {
                    activityAddinOnline.p().goBack();
                    break;
                }
            case 3:
                ex0[] ex0VarArr3 = ActivityAppDetails.Y;
                ((ActivityAppDetails) obj).B();
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ActivityAppXposedDetails activityAppXposedDetails = (ActivityAppXposedDetails) obj;
                ex0[] ex0VarArr4 = ActivityAppXposedDetails.s;
                activityAppXposedDetails.t();
                activityAppXposedDetails.finish();
                break;
            case 5:
                ActivityFileSelector activityFileSelector = (ActivityFileSelector) obj;
                wj wjVar = activityFileSelector.g;
                if (wjVar != null && wjVar.l) {
                    File file = wjVar.h;
                    xk1.x(file);
                    File parentFile = file.getParentFile();
                    xk1.x(parentFile);
                    wjVar.q(parentFile);
                    break;
                } else {
                    al alVar = activityFileSelector.h;
                    if (alVar == null || !alVar.t()) {
                        activityFileSelector.setResult(0, new Intent());
                        activityFileSelector.continueOnBackPressed(this);
                        break;
                    }
                }
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ActivityFiles activityFiles = (ActivityFiles) obj;
                ex0[] ex0VarArr5 = ActivityFiles.C;
                if (!activityFiles.A().i) {
                    al v = activityFiles.v();
                    if (v != null && v.A) {
                        activityFiles.u();
                        break;
                    } else {
                        al v2 = activityFiles.v();
                        if (v2 == null || !v2.t()) {
                            if (activityFiles.w.size() <= 1) {
                                activityFiles.setResult(0, new Intent());
                                activityFiles.finishAfterTransition();
                                break;
                            } else {
                                int i3 = w80.f674a;
                                String string = activityFiles.getString(R.string.fs_close_tab);
                                xk1.z(string, "getString(R.string.fs_close_tab)");
                                String string2 = activityFiles.getString(R.string.fs_close_tab_msg);
                                xk1.z(string2, "getString(R.string.fs_close_tab_msg)");
                                nv1.j(activityFiles, string, string2, new e8(activityFiles, 2), null);
                                break;
                            }
                        }
                    }
                } else {
                    activityFiles.A().b();
                    break;
                }
                break;
            case 7:
                ActivityFilesTreemap activityFilesTreemap = (ActivityFilesTreemap) obj;
                ex0[] ex0VarArr6 = ActivityFilesTreemap.h;
                TreemapView p = activityFilesTreemap.p();
                ArrayList arrayList = p.f;
                if (!(!arrayList.isEmpty())) {
                    activityFilesTreemap.continueOnBackPressed(this);
                    break;
                } else {
                    arrayList.remove(arrayList.size() - 1);
                    p.i++;
                    wr0 wr0Var = p.A;
                    if (wr0Var != null) {
                        wr0Var.i(p.getCurrentPath());
                    }
                    p.invalidate();
                    br1 a2 = p.a();
                    if (a2 != null) {
                        p.b(a2);
                        break;
                    }
                }
                break;
            case 8:
                ActivityMagisk activityMagisk = (ActivityMagisk) obj;
                al alVar2 = activityMagisk.e;
                if (alVar2 == null || !alVar2.t()) {
                    activityMagisk.continueOnBackPressed(this);
                    break;
                }
                break;
            case 9:
                activityMiuiCloudProfile = (ActivityMiuiCloudProfile) obj;
                ex0[] ex0VarArr7 = ActivityMiuiCloudProfile.v;
                if (activityMiuiCloudProfile.q().getVisibility() != 0) {
                    activityMiuiCloudProfile.continueOnBackPressed(this);
                    break;
                } else {
                    String r = activityMiuiCloudProfile.r();
                    if (xk1.g(activityMiuiCloudProfile.t, activityMiuiCloudProfile.r)) {
                        vw0 vw0Var = activityMiuiCloudProfile.o;
                        if (vw0Var != null) {
                            b = vw0Var.b("booster_config");
                        }
                        b = null;
                    } else {
                        vw0 vw0Var2 = activityMiuiCloudProfile.o;
                        if (vw0Var2 != null) {
                            b = vw0Var2.b("common_config");
                        }
                        b = null;
                    }
                    if (b != null && b.length() != 0) {
                        try {
                            break;
                        } catch (Exception unused) {
                            break;
                        }
                    } else {
                        break;
                    }
                    activityMiuiCloudProfile.p();
                    break;
                }
                break;
            case 10:
                ActivityPowerBench activityPowerBench = (ActivityPowerBench) obj;
                lw0 lw0Var = activityPowerBench.K;
                if (lw0Var != null && lw0Var.a()) {
                    activityPowerBench.J();
                    break;
                } else if (activityPowerBench.y().getVisibility() != 8) {
                    activityPowerBench.continueOnBackPressed(this);
                    break;
                } else {
                    activityPowerBench.y().setVisibility(0);
                    activityPowerBench.z().setVisibility(0);
                    break;
                }
                break;
            default:
                ActivityScreenTest activityScreenTest = (ActivityScreenTest) obj;
                ex0[] ex0VarArr8 = ActivityScreenTest.g;
                if (activityScreenTest.p().getVisibility() != 0) {
                    activityScreenTest.continueOnBackPressed(this);
                    break;
                } else {
                    activityScreenTest.p().setVisibility(8);
                    break;
                }
        }
        return;
        int i4 = w80.f674a;
        String string3 = activityMiuiCloudProfile.getString(R.string.miui_back);
        xk1.z(string3, "getString(R.string.miui_back)");
        String string4 = activityMiuiCloudProfile.getString(R.string.miui_back_confirm);
        xk1.z(string4, "getString(R.string.miui_back_confirm)");
        nv1.j(activityMiuiCloudProfile, string3, string4, new ac(activityMiuiCloudProfile, i2), null);
    }
}
