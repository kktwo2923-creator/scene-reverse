package com.omarea.vtools.activities;

import a.af;
import a.am1;
import a.aw;
import a.bf;
import a.bk0;
import a.bu;
import a.d71;
import a.dl1;
import a.ed1;
import a.ex0;
import a.f30;
import a.fd1;
import a.fq;
import a.gu1;
import a.kz;
import a.m00;
import a.mj1;
import a.ms;
import a.mz;
import a.nv1;
import a.p5;
import a.p91;
import a.qk;
import a.sd1;
import a.sn;
import a.u80;
import a.ui1;
import a.va1;
import a.ve;
import a.w80;
import a.we;
import a.wf1;
import a.wk1;
import a.ww;
import a.xk1;
import a.ym1;
import a.zj;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.hardware.Camera;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.model.ProcessInfo;
import com.omarea.ui.procs.ProcessGroupView;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ActivityProcess extends p5 {
    public static final /* synthetic */ ex0[] x;
    public qk m;
    public boolean n;
    public volatile ArrayList r;
    public final sn s;
    public boolean t;
    public final ym1 u;
    public final sd1 v;
    public Timer w;
    public final gu1 d = xk1.o(this, R.id.process_filter);
    public final gu1 e = xk1.o(this, R.id.process_list);
    public final gu1 f = xk1.o(this, R.id.process_group);
    public final gu1 g = xk1.o(this, R.id.process_search);
    public final gu1 h = xk1.o(this, R.id.process_sort_mode);
    public final gu1 i = xk1.o(this, R.id.process_unsupported);
    public final gu1 j = xk1.o(this, R.id.process_view);
    public final gu1 k = xk1.o(this, R.id.process_group_toggle);
    public final gu1 l = xk1.o(this, R.id.process_float_window);
    public String o = "";
    public int p = 4;
    public int q = 32;

    static {
        va1 va1Var = new va1(ActivityProcess.class, "process_filter", "getProcess_filter()Lcom/omarea/common/ui/SelectView;");
        fd1.f150a.getClass();
        x = new ex0[]{va1Var, new va1(ActivityProcess.class, "process_list", "getProcess_list()Landroidx/recyclerview/widget/RecyclerView;"), new va1(ActivityProcess.class, "process_group", "getProcess_group()Lcom/omarea/ui/procs/ProcessGroupView;"), new va1(ActivityProcess.class, "process_search", "getProcess_search()Landroid/widget/EditText;"), new va1(ActivityProcess.class, "process_sort_mode", "getProcess_sort_mode()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityProcess.class, "process_unsupported", "getProcess_unsupported()Landroid/widget/TextView;"), new va1(ActivityProcess.class, "process_view", "getProcess_view()Landroid/widget/RelativeLayout;"), new va1(ActivityProcess.class, "process_group_toggle", "getProcess_group_toggle()Landroid/widget/CheckBox;"), new va1(ActivityProcess.class, "process_float_window", "getProcess_float_window()Landroid/widget/CheckBox;")};
    }

    public ActivityProcess() {
        fq fqVar = Scene.e;
        this.s = new sn(nv1.u(), 20);
        this.u = new ym1(new wf1(24, this));
        xk1.z(Pattern.compile("u[0-9]+_.*"), "compile(pattern)");
        this.v = new sd1(".*\\..*");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0043, code lost:
    
        if (r6 == r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object p(ProcessInfo processInfo, ActivityProcess activityProcess, kz kzVar) {
        we weVar;
        int i;
        m00 m00Var;
        ProcessInfo processInfo2;
        activityProcess.getClass();
        if (kzVar instanceof we) {
            weVar = (we) kzVar;
            int i2 = weVar.i;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                weVar.i = i2 - Integer.MIN_VALUE;
                Object obj = weVar.g;
                m00 m00Var2 = m00.c;
                i = weVar.i;
                if (i != 0) {
                    xk1.B1(obj);
                    int i3 = processInfo.pid;
                    weVar.f = activityProcess;
                    weVar.i = 1;
                    obj = activityProcess.s.t(i3, weVar);
                    m00Var = m00Var2;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    activityProcess = weVar.f;
                    xk1.B1(obj);
                }
                processInfo2 = (ProcessInfo) obj;
                m00Var = processInfo2;
                if (processInfo2 != 0) {
                    activityProcess.getClass();
                    String str = processInfo2.name;
                    xk1.z(str, "processInfo.name");
                    String str2 = (String) ww.w2(am1.w2(str, new String[]{":"}, 0, 6));
                    try {
                        ApplicationInfo applicationInfo = activityProcess.s().getApplicationInfo(str2, 0);
                        xk1.z(applicationInfo, "pm.getApplicationInfo(name, 0)");
                        CharSequence loadLabel = applicationInfo.loadLabel(activityProcess.s());
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) loadLabel);
                        str2 = sb.toString();
                    } catch (Exception unused) {
                    }
                    processInfo2.friendlyName = str2;
                    m00Var = processInfo2;
                }
                return m00Var;
            }
        }
        weVar = new we(activityProcess, kzVar);
        Object obj2 = weVar.g;
        m00 m00Var22 = m00.c;
        i = weVar.i;
        if (i != 0) {
        }
        processInfo2 = (ProcessInfo) obj2;
        m00Var = processInfo2;
        if (processInfo2 != 0) {
        }
        return m00Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x02a1, code lost:
    
        if (r18.v.c(r0) != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x02c0, code lost:
    
        r0 = r9.findViewById(com.omarea.vtools.R.id.ProcessIcon);
        a.xk1.z(r0, "findViewById(R.id.ProcessIcon)");
        a.q30.K0(a.q30.b(a.za0.b), null, new a.ze(r19, r18, (android.widget.ImageView) r0, null), 3);
        r0 = (android.widget.Button) r9.findViewById(com.omarea.vtools.R.id.ProcessStopApp);
        r1 = (android.widget.Button) r9.findViewById(com.omarea.vtools.R.id.ProcessAppOptions);
        r0.setOnClickListener(new a.ve(r18, r19, r10, 2));
        r1.setOnClickListener(new a.d71(r9, r10, r19, r18));
        r0.setVisibility(0);
        r1.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x02be, code lost:
    
        if (r18.getPackageManager().getPackageInfo((java.lang.String) a.ww.w2(a.am1.w2(r0, new java.lang.String[]{r17}, 0, 6)), 0) != null) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(ActivityProcess activityProcess, ProcessInfo processInfo) {
        String str;
        String str2;
        String str3;
        String str4;
        Object obj;
        activityProcess.getClass();
        View inflate = LayoutInflater.from(activityProcess).inflate(R.layout.dialog_process_detail, (ViewGroup) null);
        int i = w80.f674a;
        xk1.z(inflate, "view");
        u80 m = nv1.m(activityProcess, inflate, true);
        inflate.findViewById(R.id.ProcessBasic).setOnClickListener(new ve(activityProcess, processInfo, m, 0));
        ((TextView) inflate.findViewById(R.id.ProcessFriendlyName)).setText(processInfo.friendlyName);
        ((TextView) inflate.findViewById(R.id.ProcessName)).setText(processInfo.name);
        View findViewById = inflate.findViewById(R.id.ProcessMemoryCompact);
        f30 f30Var = f30.f142a;
        int i2 = 2;
        if (!xk1.g(f30.u(), "root")) {
            findViewById.setVisibility(8);
        } else if (mz.p("/proc/1/reclaim")) {
            findViewById.setVisibility(0);
            findViewById.setOnClickListener(new ve(m, activityProcess, processInfo));
        } else {
            String str5 = processInfo.cGroup;
            xk1.z(str5, "detail.cGroup");
            Iterator it = am1.w2(str5, new String[]{"\n"}, 0, 6).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (am1.d2((String) obj, "memory:/apps/")) {
                        break;
                    }
                }
            }
            String str6 = (String) obj;
            String str7 = str6 != null ? (String) ww.E2(am1.w2(str6, new String[]{":"}, 0, 6)) : null;
            ed1 ed1Var = new ed1();
            String h = dl1.h("/dev/memcg", str7);
            if (str7 != null) {
                String[] strArr = {wk1.e(h, "/memory.force_shrink_anon"), wk1.e(h, "/memory.force_empty")};
                int i3 = 0;
                while (true) {
                    if (i3 >= i2) {
                        break;
                    }
                    String str8 = strArr[i3];
                    if (mz.p(str8)) {
                        ed1Var.c = str8;
                        break;
                    } else {
                        i3++;
                        i2 = 2;
                    }
                }
            }
            if (str7 == null || ed1Var.c == null) {
                findViewById.setVisibility(8);
            } else {
                findViewById.setVisibility(0);
                findViewById.setOnClickListener(new d71(m, h, activityProcess, ed1Var, 3));
            }
        }
        ((TextView) inflate.findViewById(R.id.ProcessCommand)).setText(processInfo.command);
        ((TextView) inflate.findViewById(R.id.ProcessCmdline)).setText(processInfo.cmdline);
        ((TextView) inflate.findViewById(R.id.ProcessPID)).setText(String.valueOf(processInfo.pid));
        ((TextView) inflate.findViewById(R.id.ProcessPPid)).setText(String.valueOf(processInfo.ppid));
        ((TextView) inflate.findViewById(R.id.ProcessCPU)).setText(processInfo.getCpu() + "%");
        ((TextView) inflate.findViewById(R.id.ProcessCpuSet)).setText(processInfo.cpuSet);
        ((TextView) inflate.findViewById(R.id.ProcessCGroup)).setText(processInfo.cGroup);
        ((TextView) inflate.findViewById(R.id.ProcessOOMADJ)).setText(processInfo.oomAdj);
        ((TextView) inflate.findViewById(R.id.ProcessOOMScoreAdj)).setText(processInfo.oomScoreAdj);
        ((TextView) inflate.findViewById(R.id.ProcessState)).setText(processInfo.getState());
        ((TextView) inflate.findViewById(R.id.ProcessCpus)).setText(processInfo.cpusAllowed);
        TextView textView = (TextView) inflate.findViewById(R.id.ProcessMEM);
        long j = processInfo.res;
        if (j > 8192) {
            str = ":";
            str2 = dl1.d((int) (j / 1024), "MB");
        } else {
            str = ":";
            str2 = j + "KB";
        }
        textView.setText(str2);
        TextView textView2 = (TextView) inflate.findViewById(R.id.ProcessSHR);
        long j2 = processInfo.shr;
        if (j2 > 8192) {
            str3 = dl1.d((int) (j2 / 1024), "MB");
        } else {
            str3 = j2 + "KB";
        }
        textView2.setText(str3);
        TextView textView3 = (TextView) inflate.findViewById(R.id.ProcessSWAP);
        long j3 = processInfo.swap;
        if (j3 > 8192) {
            str4 = dl1.d((int) (j3 / 1024), "MB");
        } else {
            str4 = j3 + "KB";
        }
        textView3.setText(str4);
        ((TextView) inflate.findViewById(R.id.ProcessUSER)).setText(processInfo.user);
        String str9 = processInfo.name;
        String str10 = processInfo.command;
        xk1.z(str10, "processInfo.command");
        int i4 = 3;
        if (am1.d2(str10, "app_process")) {
            xk1.z(str9, "name");
        }
        try {
            xk1.z(str9, "name");
        } catch (Exception unused) {
        }
        inflate.findViewById(R.id.ProcessKill).setOnClickListener(new ve(activityProcess, processInfo, m, i4));
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        Bundle extras;
        String string;
        super.onCreate(bundle);
        setContentView(R.layout.activty_process);
        setBackArrow();
        int i = 0;
        switch (this.s.c) {
            default:
                if (!bu.d.contains(Build.MODEL) || Camera.getNumberOfCameras() <= 2) {
                    z = false;
                    break;
                }
                break;
            case 20:
                z = true;
                break;
        }
        this.t = z;
        gu1 gu1Var = this.j;
        gu1 gu1Var2 = this.i;
        ex0[] ex0VarArr = x;
        if (z) {
            ((TextView) gu1Var2.a(ex0VarArr[5])).setVisibility(8);
            ((RelativeLayout) gu1Var.a(ex0VarArr[6])).setVisibility(0);
        } else {
            ((TextView) gu1Var2.a(ex0VarArr[5])).setVisibility(0);
            ((RelativeLayout) gu1Var.a(ex0VarArr[6])).setVisibility(8);
            w().setVisibility(8);
            u().setVisibility(8);
            f30 f30Var = f30.f142a;
            if (xk1.g(f30.u(), "basic")) {
                ((TextView) gu1Var2.a(ex0VarArr[5])).setText(getString(R.string.only_adb_or_root_mode));
            }
        }
        List E0 = xk1.E0("cpu", "res", "pid", "uid", "default");
        ex0 ex0Var = ex0VarArr[4];
        gu1 gu1Var3 = this.h;
        SelectView selectView = (SelectView) gu1Var3.a(ex0Var);
        String[] stringArray = getResources().getStringArray(R.array.process_sort_modes);
        xk1.z(stringArray, "resources.getStringArray…array.process_sort_modes)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        int length = stringArray.length;
        int i2 = 0;
        int i3 = 0;
        while (i3 < length) {
            String str = stringArray[i3];
            xk1.z(str, "label");
            arrayList.add(new mj1(str, (String) E0.get(i2)));
            i3++;
            i2++;
        }
        selectView.setItems(arrayList);
        ((SelectView) gu1Var3.a(ex0VarArr[4])).setValue("cpu");
        ((SelectView) gu1Var3.a(ex0VarArr[4])).setOnItemSelected(new af(this, i));
        List E02 = xk1.E0("android", "other", "all");
        SelectView t = t();
        String[] stringArray2 = getResources().getStringArray(R.array.process_filter);
        xk1.z(stringArray2, "resources.getStringArray(R.array.process_filter)");
        ArrayList arrayList2 = new ArrayList(stringArray2.length);
        int length2 = stringArray2.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length2) {
            String str2 = stringArray2[i4];
            xk1.z(str2, "label");
            arrayList2.add(new mj1(str2, (String) E02.get(i5)));
            i4++;
            i5++;
        }
        t.setItems(arrayList2);
        t().setValue("android");
        t().setOnItemSelected(new af(this, 1));
        boolean z2 = this.t;
        gu1 gu1Var4 = this.g;
        if (z2) {
            this.n = getSharedPreferences("process_manager", 0).getBoolean("group_mode", false);
            w().setVisibility(0);
            String str3 = null;
            w().setOnCheckedChangeListener(null);
            w().setChecked(this.n);
            w().setOnCheckedChangeListener(new aw(5, this));
            r();
            u().setChecked(bk0.g.h());
            u().setOnClickListener(new zj(this, 24, this));
            x().setLayoutManager(new LinearLayoutManager(1));
            x().setItemAnimator(null);
            x().setOverScrollMode(2);
            qk qkVar = new qk(this);
            qkVar.k = new bf(this, i);
            Intent intent = getIntent();
            if (intent != null && (extras = intent.getExtras()) != null && (string = extras.getString("name")) != null) {
                str3 = (String) ww.w2(am1.w2(string, new String[]{":"}, 0, 6));
            }
            if (str3 != null) {
                this.o = str3;
                this.q = 1;
                qkVar.h = str3;
                qkVar.s();
                qkVar.j = 1;
                qkVar.s();
                v().i(str3);
                ProcessGroupView v = v();
                if (v.l != 1) {
                    v.l = 1;
                    v.g();
                }
                t().setValue("all");
                ((EditText) gu1Var4.a(ex0VarArr[3])).setText(str3);
            }
            this.m = qkVar;
            x().setAdapter(this.m);
            new p91(x());
            v().setOnProcessClick(new bf(this, 1));
        }
        ((EditText) gu1Var4.a(ex0VarArr[3])).setOnEditorActionListener(new ui1(this, 6));
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        Timer timer = this.w;
        if (timer != null) {
            timer.cancel();
            this.w = null;
        }
        super.onPause();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_processes));
        if (this.t) {
            u().setChecked(bk0.g.h());
        }
        if (this.t && this.w == null) {
            Timer timer = new Timer("ProcessManager");
            timer.schedule(new ms(4, this), 0L, 3000L);
            this.w = timer;
        }
    }

    public final void r() {
        x().setVisibility(this.n ? 8 : 0);
        v().setVisibility(this.n ? 0 : 8);
    }

    public final PackageManager s() {
        Object a2 = this.u.a();
        xk1.z(a2, "<get-pm>(...)");
        return (PackageManager) a2;
    }

    public final SelectView t() {
        return (SelectView) this.d.a(x[0]);
    }

    public final CheckBox u() {
        return (CheckBox) this.l.a(x[8]);
    }

    public final ProcessGroupView v() {
        return (ProcessGroupView) this.f.a(x[2]);
    }

    public final CheckBox w() {
        return (CheckBox) this.k.a(x[7]);
    }

    public final RecyclerView x() {
        return (RecyclerView) this.e.a(x[1]);
    }
}
