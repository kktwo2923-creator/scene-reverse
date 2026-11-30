package com.omarea.vtools.activities;

import a.am1;
import a.ex0;
import a.fc0;
import a.fd1;
import a.fq;
import a.ge1;
import a.gu1;
import a.hw0;
import a.jw0;
import a.lx0;
import a.mz;
import a.nv1;
import a.p5;
import a.q30;
import a.ql;
import a.sn;
import a.td;
import a.va1;
import a.vm1;
import a.wm1;
import a.xk1;
import a.xm1;
import a.za0;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.omarea.Scene;
import com.omarea.vtools.R;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ActivityPerfOptions extends p5 implements View.OnClickListener {
    public static final fc0 f;
    public static final /* synthetic */ ex0[] g;
    public final gu1 d = xk1.o(this, R.id.perf_options);
    public String e;

    static {
        va1 va1Var = new va1(ActivityPerfOptions.class, "perf_options", "getPerf_options()Lcom/omarea/sysmbol/PerfOptionsRender;");
        fd1.f150a.getClass();
        g = new ex0[]{va1Var};
        f = new fc0(20, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            view.getId();
        }
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bundle extras;
        Bundle extras2;
        super.onCreate(bundle);
        setContentView(R.layout.activity_perf_options);
        setBackArrow();
        Intent intent = getIntent();
        setTitle((intent == null || (extras2 = intent.getExtras()) == null || !extras2.containsKey("title")) ? "" : getIntent().getStringExtra("title"));
        Intent intent2 = getIntent();
        this.e = (intent2 == null || (extras = intent2.getExtras()) == null || !extras.containsKey("store")) ? null : getIntent().getStringExtra("store");
        q30.K0(q30.b(za0.b), null, new td(this, null), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x018f, code lost:
    
        if (r6.equals("number") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0168, code lost:
    
        if (r6.equals("decimal") == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x019a, code lost:
    
        r3.h = a.sn.q(r14, "max", 0.0d);
        r3.g = a.sn.q(r14, "min", 999999.99d);
        r3.i = a.sn.q(r14, "step", 0.0d);
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03dd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0390 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList p(String str) {
        ArrayList arrayList;
        hw0 hw0Var;
        int i;
        int i2;
        vm1 vm1Var;
        ArrayList arrayList2;
        int i3;
        String str2;
        int i4;
        jw0 jw0Var;
        String str3;
        String str4;
        vm1 vm1Var2;
        int i5;
        wm1 wm1Var;
        String d;
        List<String> list;
        ql qlVar;
        sn snVar = new sn(new ge1(this), this.e != null ? new ql(getContext(), this.e) : null);
        ArrayList arrayList3 = new ArrayList();
        hw0 hw0Var2 = new hw0(str);
        int size = hw0Var2.f227a.size();
        int i6 = 0;
        while (i6 < size) {
            jw0 c = hw0Var2.c(i6);
            String str5 = "visible";
            String str6 = "auto";
            if (!xk1.g(snVar.v(c, "visible", "auto"), "never")) {
                vm1 vm1Var3 = new vm1();
                LinkedHashMap linkedHashMap = c.f295a;
                if ((!linkedHashMap.containsKey("target_soc") || sn.H(c.e("target_soc"))) && (!linkedHashMap.containsKey("exclude_soc") || !sn.H(c.e("exclude_soc")))) {
                    boolean containsKey = linkedHashMap.containsKey("items");
                    ArrayList arrayList4 = vm1Var3.c;
                    String str7 = "desc";
                    if (containsKey) {
                        Object a2 = c.a("items");
                        if (a2 instanceof hw0) {
                            hw0 hw0Var3 = (hw0) a2;
                            int size2 = hw0Var3.f227a.size();
                            hw0Var = hw0Var2;
                            int i7 = 0;
                            while (i7 < size2) {
                                int i8 = size;
                                Object a3 = hw0Var3.a(i7);
                                hw0 hw0Var4 = hw0Var3;
                                if (a3 instanceof jw0) {
                                    jw0 jw0Var2 = (jw0) a3;
                                    LinkedHashMap linkedHashMap2 = jw0Var2.f295a;
                                    i5 = size2;
                                    if (linkedHashMap2.containsKey("field")) {
                                        Object a4 = jw0Var2.a("field");
                                        i4 = i6;
                                        if (a4 instanceof jw0) {
                                            jw0 jw0Var3 = (jw0) a4;
                                            LinkedHashMap linkedHashMap3 = jw0Var3.f295a;
                                            arrayList2 = arrayList3;
                                            if (linkedHashMap3.containsKey("path")) {
                                                vm1Var2 = vm1Var3;
                                                String v = snVar.v(jw0Var3, "path", "");
                                                jw0Var = c;
                                                String v2 = snVar.v(jw0Var3, "default", "");
                                                i3 = i7;
                                                String v3 = snVar.v(jw0Var2, str5, str6);
                                                if (xk1.g(v3, "never")) {
                                                    str2 = str7;
                                                    str3 = str5;
                                                } else {
                                                    str3 = str5;
                                                    if (xk1.g(v3, "always") || (v.length() > 0 && (((qlVar = (ql) snVar.e) != null && ((HashMap) qlVar.e).containsKey(v)) || mz.p(v)))) {
                                                        wm1Var = new wm1();
                                                        wm1Var.f682a = snVar.v(jw0Var2, "title", "");
                                                        wm1Var.b = snVar.v(jw0Var2, str7, "");
                                                        wm1Var.c = v;
                                                        str4 = str6;
                                                        str2 = str7;
                                                        wm1Var.g = sn.q(jw0Var3, "min", 0.0d);
                                                        String v4 = snVar.v(jw0Var3, "type", "string");
                                                        wm1Var.f = v4;
                                                        wm1Var.d = v2;
                                                        int hashCode = v4.hashCode();
                                                        if (hashCode != -1034364087) {
                                                            if (hashCode != 64711720) {
                                                                if (hashCode == 1542263633) {
                                                                }
                                                            } else if (v4.equals("boolean")) {
                                                                wm1Var.j = snVar.v(jw0Var3, "on", "1");
                                                                wm1Var.k = snVar.v(jw0Var3, "off", "0");
                                                            }
                                                            wm1Var.e = snVar.v(jw0Var3, "hint", "");
                                                        }
                                                        if (linkedHashMap2.containsKey("convert")) {
                                                            jw0 f2 = jw0Var2.f("convert");
                                                            Iterator j = f2.j();
                                                            xk1.z(j, "convert.keys()");
                                                            while (j.hasNext()) {
                                                                String str8 = (String) j.next();
                                                                HashMap hashMap = wm1Var.m;
                                                                xk1.z(str8, "key");
                                                                hashMap.put(str8, snVar.v(f2, str8, ""));
                                                            }
                                                        }
                                                        if (xk1.g(wm1Var.f, "select")) {
                                                            ArrayList arrayList5 = new ArrayList();
                                                            if (linkedHashMap3.containsKey("options")) {
                                                                Object a5 = jw0Var3.a("options");
                                                                if (a5 instanceof String) {
                                                                    if (am1.j2((CharSequence) a5, "/", 0, false, 6) == 0) {
                                                                        lx0 lx0Var = lx0.f363a;
                                                                        d = lx0.d((String) a5);
                                                                    } else {
                                                                        String str9 = (String) a5;
                                                                        if (am1.z2(str9, "./")) {
                                                                            fq fqVar = Scene.e;
                                                                            String absolutePath = nv1.u().getFilesDir().getAbsolutePath();
                                                                            String substring = str9.substring(1);
                                                                            xk1.z(substring, "this as java.lang.String).substring(startIndex)");
                                                                            str9 = absolutePath + substring;
                                                                        }
                                                                        File file = new File(str9);
                                                                        if (file.exists() && file.canRead()) {
                                                                            Charset defaultCharset = Charset.defaultCharset();
                                                                            xk1.z(defaultCharset, "defaultCharset()");
                                                                            d = xk1.e1(file, defaultCharset);
                                                                        } else {
                                                                            xk1.A(str9, "path");
                                                                            lx0 lx0Var2 = lx0.f363a;
                                                                            d = lx0.d(str9);
                                                                        }
                                                                    }
                                                                    String obj = am1.D2(d).toString();
                                                                    if (obj.length() > 0) {
                                                                        Pattern compile = Pattern.compile(" +");
                                                                        xk1.z(compile, "compile(pattern)");
                                                                        am1.u2(0);
                                                                        Matcher matcher = compile.matcher(obj);
                                                                        if (matcher.find()) {
                                                                            ArrayList arrayList6 = new ArrayList(10);
                                                                            int i9 = 0;
                                                                            do {
                                                                                arrayList6.add(obj.subSequence(i9, matcher.start()).toString());
                                                                                i9 = matcher.end();
                                                                            } while (matcher.find());
                                                                            arrayList6.add(obj.subSequence(i9, obj.length()).toString());
                                                                            list = arrayList6;
                                                                        } else {
                                                                            list = xk1.D0(obj.toString());
                                                                        }
                                                                        for (String str10 : list) {
                                                                            xm1 xm1Var = new xm1();
                                                                            xm1Var.f719a = str10;
                                                                            xm1Var.b = str10;
                                                                            arrayList5.add(xm1Var);
                                                                        }
                                                                    }
                                                                } else if (a5 instanceof hw0) {
                                                                    hw0 hw0Var5 = (hw0) a5;
                                                                    int size3 = hw0Var5.f227a.size();
                                                                    for (int i10 = 0; i10 < size3; i10++) {
                                                                        Object a6 = hw0Var5.a(i10);
                                                                        if (a6 instanceof String) {
                                                                            xm1 xm1Var2 = new xm1();
                                                                            String str11 = (String) a6;
                                                                            xm1Var2.f719a = str11;
                                                                            xm1Var2.b = str11;
                                                                            arrayList5.add(xm1Var2);
                                                                        } else if (a6 instanceof jw0) {
                                                                            xm1 xm1Var3 = new xm1();
                                                                            jw0 jw0Var4 = (jw0) a6;
                                                                            xm1Var3.f719a = ((ge1) snVar.d).a(jw0Var4.h("label"), false);
                                                                            xm1Var3.b = jw0Var4.h("value");
                                                                            arrayList5.add(xm1Var3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            xm1[] xm1VarArr = (xm1[]) arrayList5.toArray(new xm1[0]);
                                                            xk1.A(xm1VarArr, "<set-?>");
                                                            wm1Var.l = xm1VarArr;
                                                        }
                                                        if (wm1Var != null) {
                                                            arrayList4.add(wm1Var);
                                                        }
                                                    } else {
                                                        str2 = str7;
                                                    }
                                                }
                                                str4 = str6;
                                                wm1Var = null;
                                                if (wm1Var != null) {
                                                }
                                            }
                                        } else {
                                            arrayList2 = arrayList3;
                                        }
                                        i3 = i7;
                                        str2 = str7;
                                    } else {
                                        arrayList2 = arrayList3;
                                        i3 = i7;
                                        str2 = str7;
                                        i4 = i6;
                                    }
                                    jw0Var = c;
                                    str3 = str5;
                                    str4 = str6;
                                    vm1Var2 = vm1Var3;
                                    wm1Var = null;
                                    if (wm1Var != null) {
                                    }
                                } else {
                                    arrayList2 = arrayList3;
                                    i3 = i7;
                                    str2 = str7;
                                    i4 = i6;
                                    jw0Var = c;
                                    str3 = str5;
                                    str4 = str6;
                                    vm1Var2 = vm1Var3;
                                    i5 = size2;
                                }
                                i7 = i3 + 1;
                                size = i8;
                                hw0Var3 = hw0Var4;
                                size2 = i5;
                                i6 = i4;
                                arrayList3 = arrayList2;
                                vm1Var3 = vm1Var2;
                                c = jw0Var;
                                str5 = str3;
                                str6 = str4;
                                str7 = str2;
                            }
                            arrayList = arrayList3;
                            i = size;
                            String str12 = str7;
                            i2 = i6;
                            jw0 jw0Var5 = c;
                            vm1 vm1Var4 = vm1Var3;
                            if (!arrayList4.isEmpty()) {
                                vm1Var4.f652a = snVar.v(jw0Var5, "title", "");
                                vm1Var4.b = snVar.v(jw0Var5, str12, "");
                                vm1Var = vm1Var4;
                                ArrayList arrayList7 = arrayList;
                                if (vm1Var == null) {
                                    arrayList7.add(vm1Var);
                                }
                                i6 = i2 + 1;
                                arrayList3 = arrayList7;
                                hw0Var2 = hw0Var;
                                size = i;
                            }
                            vm1Var = null;
                            ArrayList arrayList72 = arrayList;
                            if (vm1Var == null) {
                            }
                            i6 = i2 + 1;
                            arrayList3 = arrayList72;
                            hw0Var2 = hw0Var;
                            size = i;
                        }
                    }
                    arrayList = arrayList3;
                    hw0Var = hw0Var2;
                    i = size;
                    String str122 = str7;
                    i2 = i6;
                    jw0 jw0Var52 = c;
                    vm1 vm1Var42 = vm1Var3;
                    if (!arrayList4.isEmpty()) {
                    }
                    vm1Var = null;
                    ArrayList arrayList722 = arrayList;
                    if (vm1Var == null) {
                    }
                    i6 = i2 + 1;
                    arrayList3 = arrayList722;
                    hw0Var2 = hw0Var;
                    size = i;
                }
            }
            arrayList = arrayList3;
            hw0Var = hw0Var2;
            i = size;
            i2 = i6;
            vm1Var = null;
            ArrayList arrayList7222 = arrayList;
            if (vm1Var == null) {
            }
            i6 = i2 + 1;
            arrayList3 = arrayList7222;
            hw0Var2 = hw0Var;
            size = i;
        }
        return arrayList3;
    }
}
