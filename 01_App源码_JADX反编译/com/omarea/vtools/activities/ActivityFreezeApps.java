package com.omarea.vtools.activities;

import a.ab;
import a.c00;
import a.ex0;
import a.f;
import a.f30;
import a.fd1;
import a.fq;
import a.fv;
import a.ga1;
import a.gu1;
import a.ii;
import a.j40;
import a.ja;
import a.ka;
import a.kh1;
import a.mz;
import a.n1;
import a.nv1;
import a.oa;
import a.p20;
import a.p5;
import a.p80;
import a.pa;
import a.q30;
import a.ra;
import a.sa;
import a.sd0;
import a.sl1;
import a.ta;
import a.ta1;
import a.u80;
import a.ua;
import a.va1;
import a.vp;
import a.w80;
import a.wa;
import a.wk1;
import a.xk1;
import a.yi1;
import a.za;
import a.za0;
import a.zx0;
import android.content.ComponentName;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.UserManager;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.a;
import com.omarea.Scene;
import com.omarea.common.ui.SeekBar;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.SceneConfigInfo;
import com.omarea.ui.BlurViewRecyclerView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFreezeApps;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class ActivityFreezeApps extends p5 {
    static final /* synthetic */ ex0[] $$delegatedProperties;
    private ta1 processBarDialog;
    private SharedPreferences shortConfig;
    private final gu1 freeze_apps$delegate = xk1.o(this, R.id.freeze_apps);
    private final gu1 freeze_apps_search$delegate = xk1.o(this, R.id.freeze_apps_search);
    private final gu1 freeze_menu$delegate = xk1.o(this, R.id.freeze_menu);
    private final gu1 freeze_sort$delegate = xk1.o(this, R.id.freeze_sort);
    private final gu1 freeze_sort_confirm$delegate = xk1.o(this, R.id.freeze_sort_confirm);
    private final gu1 freeze_settings$delegate = xk1.o(this, R.id.freeze_settings);
    private ArrayList<String> freezeApps = new ArrayList<>();
    private final String sortDataKey = "sorted_packages";
    private final ta editingState = new ta();

    static {
        va1 va1Var = new va1(ActivityFreezeApps.class, "freeze_apps", "getFreeze_apps()Lcom/omarea/ui/BlurViewRecyclerView;");
        fd1.f150a.getClass();
        $$delegatedProperties = new ex0[]{va1Var, new va1(ActivityFreezeApps.class, "freeze_apps_search", "getFreeze_apps_search()Landroid/widget/EditText;"), new va1(ActivityFreezeApps.class, "freeze_menu", "getFreeze_menu()Landroid/widget/ImageView;"), new va1(ActivityFreezeApps.class, "freeze_sort", "getFreeze_sort()Landroid/widget/ImageView;"), new va1(ActivityFreezeApps.class, "freeze_sort_confirm", "getFreeze_sort_confirm()Landroid/widget/ImageView;"), new va1(ActivityFreezeApps.class, "freeze_settings", "getFreeze_settings()Landroid/widget/ImageView;")};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addFreezeAppDialog() {
        ta1 ta1Var = this.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        q30.K0(q30.b(za0.b), null, new ra(this, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addFreezeApps(List<String> list) {
        ta1 ta1Var = this.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        String string = getString(R.string.please_wait);
        xk1.z(string, "getString(R.string.please_wait)");
        ta1Var.b(string);
        new oa(getContext(), list, new ja(this, 0), getUseSuspendMode()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFreezeApps$lambda$20(ActivityFreezeApps activityFreezeApps) {
        xk1.A(activityFreezeApps, "this$0");
        fq fqVar = Scene.e;
        nv1.M(new ja(activityFreezeApps, 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addFreezeApps$lambda$20$lambda$19(ActivityFreezeApps activityFreezeApps) {
        xk1.A(activityFreezeApps, "this$0");
        try {
            activityFreezeApps.loadData();
            ta1 ta1Var = activityFreezeApps.processBarDialog;
            if (ta1Var != null) {
                ta1Var.a();
            } else {
                xk1.C1("processBarDialog");
                throw null;
            }
        } catch (Exception unused) {
        }
    }

    private final void autoAddList() {
        ta1 ta1Var = this.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        String string = getString(R.string.please_wait);
        xk1.z(string, "getString(R.string.please_wait)");
        ta1Var.b(string);
        c00 c00Var = za0.b;
        sa saVar = new sa(this, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i != 0) {
            c00Var = c00Var2;
        }
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i2 == 2 ? new zx0(O, saVar) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, saVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (r0.booleanValue() != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void createShortcut(AppInfo appInfo) {
        if (appInfo.enabled.booleanValue()) {
            Boolean bool = appInfo.suspended;
            xk1.z(bool, "appInfo.suspended");
        }
        enableApp(appInfo);
        if (xk1.T(getContext(), appInfo.getPackageName())) {
            Toast.makeText(getContext(), getString(R.string.freeze_shortcut_add_success), 0).show();
        } else {
            Toast.makeText(getContext(), getString(R.string.freeze_shortcut_add_fail), 0).show();
        }
    }

    private final void createShortcutAll() {
        int i = w80.f674a;
        String string = getString(R.string.freeze_batch_add);
        xk1.z(string, "getString(R.string.freeze_batch_add)");
        String string2 = getString(R.string.freeze_batch_add_wran);
        xk1.z(string2, "getString(R.string.freeze_batch_add_wran)");
        nv1.j(this, string, string2, new ja(this, 1), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createShortcutAll$lambda$33(ActivityFreezeApps activityFreezeApps) {
        xk1.A(activityFreezeApps, "this$0");
        ta1 ta1Var = activityFreezeApps.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        String string = activityFreezeApps.getString(R.string.please_wait);
        xk1.z(string, "getString(R.string.please_wait)");
        ta1Var.b(string);
        new pa(activityFreezeApps.getContext(), activityFreezeApps.freezeApps, new ja(activityFreezeApps, 4), 0).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createShortcutAll$lambda$33$lambda$32(ActivityFreezeApps activityFreezeApps) {
        xk1.A(activityFreezeApps, "this$0");
        fq fqVar = Scene.e;
        nv1.M(new ja(activityFreezeApps, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createShortcutAll$lambda$33$lambda$32$lambda$31(ActivityFreezeApps activityFreezeApps) {
        xk1.A(activityFreezeApps, "this$0");
        ta1 ta1Var = activityFreezeApps.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        activityFreezeApps.loadData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disableApp(AppInfo appInfo) {
        disableApp(appInfo.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void disableApp(String str) {
        if (getUseSuspendMode()) {
            ga1 ga1Var = kh1.m;
            ga1.s(str);
        } else {
            ga1 ga1Var2 = kh1.m;
            ga1.e(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableApp(AppInfo appInfo) {
        enableApp(appInfo.getPackageName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableApp(String str) {
        ga1 ga1Var = kh1.m;
        ga1.v(str);
    }

    private final void freezeOptionsDialog() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_freeze_menu, (ViewGroup) null);
        int i = w80.f674a;
        xk1.z(inflate, "view");
        final int i2 = 1;
        final u80 m = nv1.m(this, inflate, true);
        final int i3 = 0;
        inflate.findViewById(R.id.menu_freeze).setOnClickListener(new View.OnClickListener() { // from class: a.ma
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                ActivityFreezeApps activityFreezeApps = this;
                u80 u80Var = m;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$21(u80Var, activityFreezeApps, view);
                        break;
                    case 1:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$22(u80Var, activityFreezeApps, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$25(u80Var, activityFreezeApps, view);
                        break;
                    case 3:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$26(u80Var, activityFreezeApps, view);
                        break;
                    default:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$27(u80Var, activityFreezeApps, view);
                        break;
                }
            }
        });
        inflate.findViewById(R.id.menu_unfreeze).setOnClickListener(new View.OnClickListener() { // from class: a.ma
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                ActivityFreezeApps activityFreezeApps = this;
                u80 u80Var = m;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$21(u80Var, activityFreezeApps, view);
                        break;
                    case 1:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$22(u80Var, activityFreezeApps, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$25(u80Var, activityFreezeApps, view);
                        break;
                    case 3:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$26(u80Var, activityFreezeApps, view);
                        break;
                    default:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$27(u80Var, activityFreezeApps, view);
                        break;
                }
            }
        });
        final int i4 = 2;
        inflate.findViewById(R.id.menu_remove).setOnClickListener(new View.OnClickListener() { // from class: a.ma
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                ActivityFreezeApps activityFreezeApps = this;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$21(u80Var, activityFreezeApps, view);
                        break;
                    case 1:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$22(u80Var, activityFreezeApps, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$25(u80Var, activityFreezeApps, view);
                        break;
                    case 3:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$26(u80Var, activityFreezeApps, view);
                        break;
                    default:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$27(u80Var, activityFreezeApps, view);
                        break;
                }
            }
        });
        final int i5 = 3;
        inflate.findViewById(R.id.menu_shortcut).setOnClickListener(new View.OnClickListener() { // from class: a.ma
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i5;
                ActivityFreezeApps activityFreezeApps = this;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$21(u80Var, activityFreezeApps, view);
                        break;
                    case 1:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$22(u80Var, activityFreezeApps, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$25(u80Var, activityFreezeApps, view);
                        break;
                    case 3:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$26(u80Var, activityFreezeApps, view);
                        break;
                    default:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$27(u80Var, activityFreezeApps, view);
                        break;
                }
            }
        });
        final int i6 = 4;
        inflate.findViewById(R.id.menu_auto_add).setOnClickListener(new View.OnClickListener() { // from class: a.ma
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i6;
                ActivityFreezeApps activityFreezeApps = this;
                u80 u80Var = m;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$21(u80Var, activityFreezeApps, view);
                        break;
                    case 1:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$22(u80Var, activityFreezeApps, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$25(u80Var, activityFreezeApps, view);
                        break;
                    case 3:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$26(u80Var, activityFreezeApps, view);
                        break;
                    default:
                        ActivityFreezeApps.freezeOptionsDialog$lambda$27(u80Var, activityFreezeApps, view);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freezeOptionsDialog$lambda$21(u80 u80Var, ActivityFreezeApps activityFreezeApps, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        u80Var.a();
        ta1 ta1Var = activityFreezeApps.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        c00 c00Var = za0.b;
        ua uaVar = new ua(activityFreezeApps, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i != 0) {
            c00Var = c00Var2;
        }
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i2 == 2 ? new zx0(O, uaVar) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, uaVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freezeOptionsDialog$lambda$22(u80 u80Var, ActivityFreezeApps activityFreezeApps, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        u80Var.a();
        ta1 ta1Var = activityFreezeApps.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        q30.K0(q30.b(za0.b), null, new wa(activityFreezeApps, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freezeOptionsDialog$lambda$25(u80 u80Var, ActivityFreezeApps activityFreezeApps, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        u80Var.a();
        ta1 ta1Var = activityFreezeApps.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        new pa(activityFreezeApps.getContext(), activityFreezeApps.freezeApps, new ja(activityFreezeApps, 7), 2).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freezeOptionsDialog$lambda$25$lambda$24(ActivityFreezeApps activityFreezeApps) {
        xk1.A(activityFreezeApps, "this$0");
        fq fqVar = Scene.e;
        nv1.M(new ja(activityFreezeApps, 6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freezeOptionsDialog$lambda$25$lambda$24$lambda$23(ActivityFreezeApps activityFreezeApps) {
        xk1.A(activityFreezeApps, "this$0");
        activityFreezeApps.loadData();
        ta1 ta1Var = activityFreezeApps.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        Toast.makeText(activityFreezeApps.getContext(), activityFreezeApps.getString(R.string.freeze_shortcut_delete_desc), 1).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freezeOptionsDialog$lambda$26(u80 u80Var, ActivityFreezeApps activityFreezeApps, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        u80Var.a();
        activityFreezeApps.createShortcutAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freezeOptionsDialog$lambda$27(u80 u80Var, ActivityFreezeApps activityFreezeApps, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        u80Var.a();
        activityFreezeApps.autoAddList();
    }

    private final void freezeSettingsDialog() {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_freeze_settings, (ViewGroup) null);
        int i = w80.f674a;
        xk1.z(inflate, "view");
        final u80 m = nv1.m(this, inflate, true);
        int i2 = 8;
        if (Build.VERSION.SDK_INT < 28) {
            inflate.findViewById(R.id.freeze_suspend).setVisibility(8);
        }
        final CompoundButton compoundButton = (CompoundButton) inflate.findViewById(R.id.freeze_suspend_mode);
        compoundButton.setChecked(getUseSuspendMode());
        final CompoundButton compoundButton2 = (CompoundButton) inflate.findViewById(R.id.freeze_shortcut_suggest);
        fq fqVar = Scene.e;
        compoundButton2.setChecked(nv1.t("freeze_icon_notify", false));
        final SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.freeze_time_limit);
        seekBar.setProgress(nv1.E().getInt("freeze_suspend_time_limit", 2));
        seekBar.setFormatter(new p20(i2, this));
        final CompoundButton compoundButton3 = (CompoundButton) inflate.findViewById(R.id.freeze_quick_entry);
        final PackageManager packageManager = getPackageManager();
        final ComponentName componentName = new ComponentName(getApplicationContext(), (Class<?>) ActivityFreezeApps.class);
        boolean z = packageManager.getComponentEnabledSetting(componentName) == 1;
        compoundButton3.setChecked(z);
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 3));
        final boolean z2 = z;
        inflate.findViewById(R.id.btn_confirm).setOnClickListener(new View.OnClickListener() { // from class: a.la
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityFreezeApps.freezeSettingsDialog$lambda$30(u80.this, compoundButton, this, compoundButton2, seekBar, compoundButton3, packageManager, componentName, z2, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freezeSettingsDialog$lambda$29(u80 u80Var, View view) {
        xk1.A(u80Var, "$dialog");
        u80Var.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void freezeSettingsDialog$lambda$30(u80 u80Var, CompoundButton compoundButton, ActivityFreezeApps activityFreezeApps, CompoundButton compoundButton2, SeekBar seekBar, CompoundButton compoundButton3, PackageManager packageManager, ComponentName componentName, boolean z, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        xk1.A(componentName, "$startActivity");
        u80Var.a();
        boolean isChecked = compoundButton.isChecked();
        if (isChecked != activityFreezeApps.getUseSuspendMode()) {
            fq fqVar = Scene.e;
            nv1.O("freeze_suspend", isChecked);
            activityFreezeApps.switchSuspendMode();
        }
        fq fqVar2 = Scene.e;
        nv1.O("freeze_icon_notify", compoundButton2.isChecked());
        nv1.E().edit().putInt("freeze_suspend_time_limit", seekBar.getProgress()).apply();
        try {
            boolean isChecked2 = compoundButton3.isChecked();
            packageManager.setComponentEnabledSetting(componentName, isChecked2 ? 1 : 2, 1);
            if (isChecked2 != z) {
                Toast.makeText(activityFreezeApps.getContext(), activityFreezeApps.getString(R.string.freeze_entrance_changed), 0).show();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BlurViewRecyclerView getFreeze_apps() {
        return (BlurViewRecyclerView) this.freeze_apps$delegate.a($$delegatedProperties[0]);
    }

    private final EditText getFreeze_apps_search() {
        return (EditText) this.freeze_apps_search$delegate.a($$delegatedProperties[1]);
    }

    private final ImageView getFreeze_menu() {
        return (ImageView) this.freeze_menu$delegate.a($$delegatedProperties[2]);
    }

    private final ImageView getFreeze_settings() {
        return (ImageView) this.freeze_settings$delegate.a($$delegatedProperties[5]);
    }

    private final ImageView getFreeze_sort() {
        return (ImageView) this.freeze_sort$delegate.a($$delegatedProperties[3]);
    }

    private final ImageView getFreeze_sort_confirm() {
        return (ImageView) this.freeze_sort_confirm$delegate.a($$delegatedProperties[4]);
    }

    private final boolean getUseSuspendMode() {
        fq fqVar = Scene.e;
        return nv1.t("freeze_suspend", Build.VERSION.SDK_INT >= 28);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadData() {
        q30.K0(q30.b(za0.b), null, new za(this, null), 3);
        getFreeze_sort().setOnClickListener(new ka(this, 0));
        getFreeze_sort_confirm().setOnClickListener(new ka(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$3(ActivityFreezeApps activityFreezeApps, View view) {
        xk1.A(activityFreezeApps, "this$0");
        activityFreezeApps.getFreeze_sort_confirm().setVisibility(0);
        view.setVisibility(8);
        activityFreezeApps.getFreeze_menu().setVisibility(8);
        activityFreezeApps.getFreeze_apps_search().setEnabled(false);
        activityFreezeApps.editingState.f577a = true;
        ii iiVar = (ii) activityFreezeApps.getFreeze_apps().getAdapter();
        if (iiVar != null) {
            iiVar.q(activityFreezeApps.editingState.f577a);
        }
        Toast.makeText(activityFreezeApps.getContext(), activityFreezeApps.getString(R.string.freezer_editing), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadData$lambda$6(ActivityFreezeApps activityFreezeApps, View view) {
        xk1.A(activityFreezeApps, "this$0");
        activityFreezeApps.editingState.f577a = false;
        ii iiVar = (ii) activityFreezeApps.getFreeze_apps().getAdapter();
        if (iiVar != null) {
            StringBuilder sb = new StringBuilder();
            for (AppInfo appInfo : iiVar.l ? iiVar.g : iiVar.j) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(appInfo.getPackageName());
            }
            SharedPreferences sharedPreferences = activityFreezeApps.shortConfig;
            if (sharedPreferences == null) {
                xk1.C1("shortConfig");
                throw null;
            }
            sharedPreferences.edit().clear().putString(activityFreezeApps.sortDataKey, sb.toString()).apply();
            iiVar.q(activityFreezeApps.editingState.f577a);
            Editable text = activityFreezeApps.getFreeze_apps_search().getText();
            iiVar.getFilter().filter(text == null ? "" : text.toString());
        }
        activityFreezeApps.getFreeze_sort().setVisibility(0);
        activityFreezeApps.getFreeze_menu().setVisibility(0);
        view.setVisibility(8);
        activityFreezeApps.getFreeze_apps_search().setEnabled(true);
        Toast.makeText(activityFreezeApps.getContext(), activityFreezeApps.getString(R.string.freezer_edit_saved), 0).show();
    }

    private final void onViewCreated() {
        SharedPreferences sharedPreferences = getSharedPreferences("freeze_apps_sort", 0);
        xk1.z(sharedPreferences, "this.getSharedPreference…t\", Context.MODE_PRIVATE)");
        this.shortConfig = sharedPreferences;
        ta1 ta1Var = new ta1(this, null);
        this.processBarDialog = ta1Var;
        ta1.c(ta1Var);
        getFreeze_menu().setOnClickListener(new ka(this, 2));
        getFreeze_settings().setOnClickListener(new ka(this, 3));
        loadData();
        getFreeze_apps_search().addTextChangedListener(new yi1(5, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$0(ActivityFreezeApps activityFreezeApps, View view) {
        xk1.A(activityFreezeApps, "this$0");
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "basic")) {
            Toast.makeText(activityFreezeApps.getContext(), R.string.only_adb_or_root_mode, 0).show();
        } else {
            activityFreezeApps.freezeOptionsDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(ActivityFreezeApps activityFreezeApps, View view) {
        xk1.A(activityFreezeApps, "this$0");
        activityFreezeApps.freezeSettingsDialog();
    }

    private final void removeAndUninstall(AppInfo appInfo) {
        int i;
        removeConfig(appInfo);
        try {
            i = (int) ((UserManager) getContext().getSystemService("user")).getSerialNumberForUser(Process.myUserHandle());
        } catch (Exception unused) {
            i = 0;
        }
        String str = "pm uninstall --user " + i + " " + appInfo.getPackageName();
        xk1.A(str, "shell");
        f30 f30Var = f30.f142a;
        f30.m(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (r0.booleanValue() != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void removeConfig(AppInfo appInfo) {
        if (appInfo.enabled.booleanValue()) {
            Boolean bool = appInfo.suspended;
            xk1.z(bool, "appInfo.suspended");
        }
        enableApp(appInfo);
        String packageName = appInfo.getPackageName();
        fv fvVar = new fv(getContext(), 2);
        SceneConfigInfo d = fvVar.d(packageName);
        d.freeze = false;
        fvVar.p(d);
        fvVar.close();
        kh1 kh1Var = kh1.p;
        if (kh1Var != null) {
            kh1Var.i(packageName);
        }
        xk1.i1(getContext(), packageName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shortcutsLostDialog(String str, ArrayList<AppInfo> arrayList) {
        fq fqVar = Scene.e;
        if (nv1.t("freeze_icon_notify", false)) {
            int i = w80.f674a;
            String string = getString(R.string.freeze_shortcut_lost);
            xk1.z(string, "getString(R.string.freeze_shortcut_lost)");
            nv1.j(this, string, wk1.f(getString(R.string.freeze_shortcut_lost_desc), "\n\n", str), new vp(this, 27, arrayList), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shortcutsLostDialog$lambda$9(ActivityFreezeApps activityFreezeApps, ArrayList arrayList) {
        xk1.A(activityFreezeApps, "this$0");
        xk1.A(arrayList, "$lostedShortcuts");
        ta1 ta1Var = activityFreezeApps.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        String string = activityFreezeApps.getString(R.string.please_wait);
        xk1.z(string, "getString(R.string.please_wait)");
        ta1Var.b(string);
        new pa(activityFreezeApps.getContext(), new ja(activityFreezeApps, 2), arrayList).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shortcutsLostDialog$lambda$9$lambda$8(ActivityFreezeApps activityFreezeApps) {
        xk1.A(activityFreezeApps, "this$0");
        fq fqVar = Scene.e;
        nv1.M(new ja(activityFreezeApps, 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void shortcutsLostDialog$lambda$9$lambda$8$lambda$7(ActivityFreezeApps activityFreezeApps) {
        xk1.A(activityFreezeApps, "this$0");
        activityFreezeApps.loadData();
        ta1 ta1Var = activityFreezeApps.processBarDialog;
        if (ta1Var != null) {
            ta1Var.a();
        } else {
            xk1.C1("processBarDialog");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showOptions(final AppInfo appInfo) {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_freeze_app_opt, (ViewGroup) null);
        int i = w80.f674a;
        xk1.z(inflate, "view");
        final int i2 = 1;
        final u80 m = nv1.m(this, inflate, true);
        final int i3 = 0;
        inflate.findViewById(R.id.app_options_open).setOnClickListener(new View.OnClickListener() { // from class: a.na
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                u80 u80Var = m;
                AppInfo appInfo2 = appInfo;
                ActivityFreezeApps activityFreezeApps = this;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.showOptions$lambda$10(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 1:
                        ActivityFreezeApps.showOptions$lambda$11(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.showOptions$lambda$12(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 3:
                        ActivityFreezeApps.showOptions$lambda$14(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    default:
                        ActivityFreezeApps.showOptions$lambda$15(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                }
            }
        });
        inflate.findViewById(R.id.app_options_shortcut).setOnClickListener(new View.OnClickListener() { // from class: a.na
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                u80 u80Var = m;
                AppInfo appInfo2 = appInfo;
                ActivityFreezeApps activityFreezeApps = this;
                switch (i4) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.showOptions$lambda$10(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 1:
                        ActivityFreezeApps.showOptions$lambda$11(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.showOptions$lambda$12(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 3:
                        ActivityFreezeApps.showOptions$lambda$14(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    default:
                        ActivityFreezeApps.showOptions$lambda$15(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                }
            }
        });
        final int i4 = 2;
        inflate.findViewById(R.id.app_options_remove).setOnClickListener(new View.OnClickListener() { // from class: a.na
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                u80 u80Var = m;
                AppInfo appInfo2 = appInfo;
                ActivityFreezeApps activityFreezeApps = this;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.showOptions$lambda$10(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 1:
                        ActivityFreezeApps.showOptions$lambda$11(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.showOptions$lambda$12(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 3:
                        ActivityFreezeApps.showOptions$lambda$14(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    default:
                        ActivityFreezeApps.showOptions$lambda$15(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                }
            }
        });
        final int i5 = 3;
        inflate.findViewById(R.id.app_options_uninstall).setOnClickListener(new View.OnClickListener() { // from class: a.na
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i5;
                u80 u80Var = m;
                AppInfo appInfo2 = appInfo;
                ActivityFreezeApps activityFreezeApps = this;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.showOptions$lambda$10(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 1:
                        ActivityFreezeApps.showOptions$lambda$11(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.showOptions$lambda$12(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 3:
                        ActivityFreezeApps.showOptions$lambda$14(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    default:
                        ActivityFreezeApps.showOptions$lambda$15(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                }
            }
        });
        final int i6 = 4;
        inflate.findViewById(R.id.app_options_freeze).setOnClickListener(new View.OnClickListener() { // from class: a.na
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i6;
                u80 u80Var = m;
                AppInfo appInfo2 = appInfo;
                ActivityFreezeApps activityFreezeApps = this;
                switch (i42) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ActivityFreezeApps.showOptions$lambda$10(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 1:
                        ActivityFreezeApps.showOptions$lambda$11(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ActivityFreezeApps.showOptions$lambda$12(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    case 3:
                        ActivityFreezeApps.showOptions$lambda$14(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                    default:
                        ActivityFreezeApps.showOptions$lambda$15(u80Var, activityFreezeApps, appInfo2, view);
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOptions$lambda$10(u80 u80Var, ActivityFreezeApps activityFreezeApps, AppInfo appInfo, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        xk1.A(appInfo, "$appInfo");
        u80Var.a();
        activityFreezeApps.startApp(appInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOptions$lambda$11(u80 u80Var, ActivityFreezeApps activityFreezeApps, AppInfo appInfo, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        xk1.A(appInfo, "$appInfo");
        u80Var.a();
        activityFreezeApps.createShortcut(appInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOptions$lambda$12(u80 u80Var, ActivityFreezeApps activityFreezeApps, AppInfo appInfo, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        xk1.A(appInfo, "$appInfo");
        u80Var.a();
        activityFreezeApps.removeConfig(appInfo);
        activityFreezeApps.loadData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOptions$lambda$14(u80 u80Var, ActivityFreezeApps activityFreezeApps, AppInfo appInfo, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        xk1.A(appInfo, "$appInfo");
        u80Var.a();
        int i = w80.f674a;
        String string = activityFreezeApps.getString(R.string.freezer_uninstall_dialog);
        xk1.z(string, "getString(R.string.freezer_uninstall_dialog)");
        nv1.j(activityFreezeApps, string, appInfo.getAppName(), new vp(activityFreezeApps, 28, appInfo), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOptions$lambda$14$lambda$13(ActivityFreezeApps activityFreezeApps, AppInfo appInfo) {
        xk1.A(activityFreezeApps, "this$0");
        xk1.A(appInfo, "$appInfo");
        activityFreezeApps.removeAndUninstall(appInfo);
        activityFreezeApps.loadData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOptions$lambda$15(u80 u80Var, ActivityFreezeApps activityFreezeApps, AppInfo appInfo, View view) {
        xk1.A(u80Var, "$dialog");
        xk1.A(activityFreezeApps, "this$0");
        xk1.A(appInfo, "$appInfo");
        u80Var.a();
        activityFreezeApps.toggleEnable(appInfo);
        activityFreezeApps.loadData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (r0.booleanValue() != false) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void startApp(AppInfo appInfo) {
        enableApp(appInfo);
        if (appInfo.enabled.booleanValue()) {
            Boolean bool = appInfo.suspended;
            xk1.z(bool, "appInfo.suspended");
        }
        appInfo.enabled = Boolean.TRUE;
        appInfo.suspended = Boolean.FALSE;
        ii iiVar = (ii) getFreeze_apps().getAdapter();
        if (iiVar != null) {
            iiVar.g((iiVar.l ? iiVar.g : iiVar.j).indexOf(appInfo));
        }
        kh1 kh1Var = kh1.p;
        if (kh1Var != null) {
            kh1Var.m(appInfo.getPackageName());
        }
        n1 n1Var = new n1(this, 2);
        String packageName = appInfo.getPackageName();
        xk1.A(packageName, "packageName");
        try {
            n1Var.p(n1Var.b.getPackageManager().getLaunchIntentForPackage(packageName));
        } catch (Exception unused) {
        }
    }

    private final void switchSuspendMode() {
        ta1 ta1Var = this.processBarDialog;
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1.c(ta1Var);
        c00 c00Var = za0.b;
        ab abVar = new ab(this, null);
        int i = 2 & 1;
        c00 c00Var2 = sd0.c;
        if (i != 0) {
            c00Var = c00Var2;
        }
        int i2 = (2 & 2) != 0 ? 1 : 0;
        c00 O = q30.O(c00Var2, c00Var, true);
        j40 j40Var = za0.f763a;
        if (O != j40Var && O.g(mz.c) == null) {
            O = O.c(j40Var);
        }
        f zx0Var = i2 == 2 ? new zx0(O, abVar) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, abVar);
    }

    private final void toggleEnable(AppInfo appInfo) {
        if (appInfo.enabled.booleanValue()) {
            Boolean bool = appInfo.suspended;
            xk1.z(bool, "appInfo.suspended");
            if (!bool.booleanValue()) {
                disableApp(appInfo);
                Toast.makeText(getContext(), getString(R.string.freeze_disable_completed), 0).show();
                appInfo.enabled = Boolean.FALSE;
                appInfo.suspended = Boolean.TRUE;
                return;
            }
        }
        enableApp(appInfo);
        Toast.makeText(getContext(), getString(R.string.freeze_enable_completed), 0).show();
        appInfo.enabled = Boolean.TRUE;
        appInfo.suspended = Boolean.FALSE;
    }

    @Override // a.p5
    public void autoLayout(Configuration configuration) {
        if (configuration == null) {
            configuration = getResources().getConfiguration();
        }
        super.autoLayout(configuration);
        int i = configuration.orientation == 2 ? 6 : 4;
        a layoutManager = getFreeze_apps().getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            ((GridLayoutManager) layoutManager).z1(i);
            return;
        }
        BlurViewRecyclerView freeze_apps = getFreeze_apps();
        getContext();
        freeze_apps.setLayoutManager(new GridLayoutManager(i));
    }

    @Override // android.app.Activity
    public void finish() {
        ta1 ta1Var;
        try {
            ta1Var = this.processBarDialog;
        } catch (Exception unused) {
        }
        if (ta1Var == null) {
            xk1.C1("processBarDialog");
            throw null;
        }
        ta1Var.a();
        super.finish();
    }

    @Override // a.p5, a.pm, a.xm0, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        xk1.A(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        autoLayout(configuration);
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_freeze_apps);
        setBackArrow();
        onViewCreated();
        p5.autoLayout$default(this, null, 1, null);
    }
}
