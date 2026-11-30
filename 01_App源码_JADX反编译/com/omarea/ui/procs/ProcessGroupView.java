package com.omarea.ui.procs;

import a.am1;
import a.dl1;
import a.ez;
import a.gz;
import a.ia1;
import a.ja1;
import a.p91;
import a.pp;
import a.q30;
import a.q91;
import a.r91;
import a.sd1;
import a.u91;
import a.wr0;
import a.xk1;
import a.za0;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.model.ProcessInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ProcessGroupView extends FrameLayout {
    public static final /* synthetic */ int t = 0;
    public wr0 c;
    public final RecyclerView d;
    public final u91 e;
    public final HashSet f;
    public final HashSet g;
    public ArrayList h;
    public ArrayList i;
    public String j;
    public int k;
    public int l;
    public final pp m;
    public final Drawable n;
    public final Drawable o;
    public final SharedPreferences p;
    public final sd1 q;
    public final PackageManager r;
    public final ia1 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xk1.A(context, "context");
        RecyclerView recyclerView = new RecyclerView(context, null);
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        recyclerView.setItemAnimator(null);
        recyclerView.setOverScrollMode(2);
        recyclerView.setClipToPadding(false);
        recyclerView.setHasFixedSize(false);
        this.d = recyclerView;
        u91 u91Var = new u91(this);
        this.e = u91Var;
        this.f = new HashSet(32);
        this.g = new HashSet(16);
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = "";
        this.k = 4;
        this.l = 32;
        int i = 256;
        this.m = new pp(context, i, 4, 0);
        Object obj = gz.f201a;
        this.n = ez.b(context, R.drawable.process_android);
        this.o = ez.b(context, R.drawable.process_linux);
        this.p = context.getSharedPreferences("ProcessNameCache", 0);
        this.q = new sd1(".*\\..*");
        this.r = context.getPackageManager();
        this.s = new ia1(context);
        addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        recyclerView.setAdapter(u91Var);
        new p91(recyclerView);
        q30.K0(q30.b(za0.b), null, new r91(this, null), 3);
    }

    public static final String a(ProcessGroupView processGroupView, float f) {
        processGroupView.getClass();
        float rint = ((float) Math.rint(f * 10.0f)) / 10.0f;
        int i = (int) rint;
        if (rint == i) {
            return dl1.d(i, "%");
        }
        return rint + "%";
    }

    public static final String b(ProcessGroupView processGroupView, long j) {
        processGroupView.getClass();
        if (j > 8192) {
            return dl1.d((int) (j / 1024), "MB");
        }
        return j + "KB";
    }

    public static final String c(ProcessGroupView processGroupView, q91 q91Var) {
        processGroupView.getClass();
        String str = q91Var.c;
        if (str.length() == 0) {
            str = q91Var.b;
            if (str.length() == 0) {
                String string = processGroupView.getContext().getString(R.string.process_group_unknown);
                xk1.z(string, "{\n            context.ge…_group_unknown)\n        }");
                str = string;
            }
        }
        return str + " (" + q91Var.f + ")";
    }

    public static final SpannableString d(ProcessGroupView processGroupView, String str) {
        processGroupView.getClass();
        SpannableString spannableString = new SpannableString(str);
        if (processGroupView.j.length() != 0) {
            Locale locale = Locale.ENGLISH;
            String l = dl1.l(locale, "ENGLISH", str, locale, "this as java.lang.String).toLowerCase(locale)");
            String lowerCase = processGroupView.j.toLowerCase(locale);
            xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            int j2 = am1.j2(l, lowerCase, 0, false, 6);
            if (j2 >= 0) {
                spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#0094ff")), j2, processGroupView.j.length() + j2, 33);
            }
        }
        return spannableString;
    }

    public static String h(ProcessInfo processInfo) {
        String str = processInfo.name;
        if (str == null) {
            return "";
        }
        int i2 = am1.i2(str, ':', false, 6);
        if (i2 < 0) {
            return str;
        }
        String substring = str.substring(0, i2);
        xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r2.p.contains(h(r3)) == false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(ProcessInfo processInfo) {
        String str = processInfo.name;
        if (str != null && str.length() > 0) {
        }
        String str2 = processInfo.command;
        xk1.z(str2, "processInfo.command");
        if (am1.d2(str2, "app_process")) {
            String str3 = processInfo.name;
            xk1.z(str3, "processInfo.name");
            if (this.q.c(str3)) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        PackageManager packageManager = this.r;
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ProcessInfo processInfo = (ProcessInfo) it.next();
            xk1.z(processInfo, "item");
            if (e(processInfo)) {
                String str = processInfo.name;
                SharedPreferences sharedPreferences = this.p;
                if (sharedPreferences.contains(str)) {
                    String str2 = processInfo.name;
                    processInfo.friendlyName = sharedPreferences.getString(str2, str2);
                } else {
                    String h = h(processInfo);
                    try {
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(h, 0);
                            xk1.z(applicationInfo, "pm.getApplicationInfo(name, 0)");
                            CharSequence loadLabel = applicationInfo.loadLabel(packageManager);
                            StringBuilder sb = new StringBuilder();
                            sb.append((Object) loadLabel);
                            processInfo.friendlyName = sb.toString();
                        } catch (Exception unused) {
                            processInfo.friendlyName = h;
                        }
                    } finally {
                        sharedPreferences.edit().putString(processInfo.name, processInfo.friendlyName).apply();
                    }
                }
            } else {
                processInfo.friendlyName = processInfo.name;
            }
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public final void g() {
        /*
            Method dump skipped, instructions count: 969
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omarea.ui.procs.ProcessGroupView.g():void");
    }

    public final wr0 getOnProcessClick() {
        return this.c;
    }

    public final void i(String str) {
        xk1.A(str, "keywords");
        if (xk1.g(this.j, str)) {
            return;
        }
        this.j = str;
        this.g.clear();
        g();
    }

    public final HashSet j() {
        if (this.j.length() == 0) {
            return this.f;
        }
        HashSet hashSet = new HashSet(this.i.size() * 2);
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            ja1 ja1Var = (ja1) it.next();
            if (!this.g.contains(ja1Var.f275a)) {
                hashSet.add(ja1Var.f275a);
            }
        }
        return hashSet;
    }

    public final void setList(ArrayList<ProcessInfo> arrayList) {
        xk1.A(arrayList, "processes");
        this.h = arrayList;
        f();
        g();
    }

    public final void setOnProcessClick(wr0 wr0Var) {
        this.c = wr0Var;
    }
}
