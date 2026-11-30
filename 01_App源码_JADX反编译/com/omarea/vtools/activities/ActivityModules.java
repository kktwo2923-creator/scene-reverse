package com.omarea.vtools.activities;

import a.c00;
import a.ex0;
import a.f;
import a.f4;
import a.fd1;
import a.fk;
import a.fq;
import a.gu1;
import a.hk;
import a.im0;
import a.j40;
import a.mj1;
import a.mw;
import a.mz;
import a.nv1;
import a.p5;
import a.q30;
import a.rj1;
import a.sd0;
import a.sl1;
import a.sn;
import a.uw;
import a.va1;
import a.vz;
import a.xc;
import a.xk1;
import a.za0;
import a.zc;
import a.zj;
import a.zx0;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ActivityModules extends p5 implements fk {
    public static final /* synthetic */ ex0[] o;
    public sn j;
    public ArrayList k;
    public boolean n;
    public final gu1 d = xk1.o(this, R.id.loading_view);
    public final gu1 e = xk1.o(this, R.id.module_list);
    public final gu1 f = xk1.o(this, R.id.module_refresh);
    public final gu1 g = xk1.o(this, R.id.module_search);
    public final gu1 h = xk1.o(this, R.id.module_source);
    public final gu1 i = xk1.o(this, R.id.module_upload);
    public final String[] l = {"*", "official", "share", "magisk-repo"};
    public String m = "*";

    static {
        va1 va1Var = new va1(ActivityModules.class, "loading_view", "getLoading_view()Landroid/widget/LinearLayout;");
        fd1.f150a.getClass();
        o = new ex0[]{va1Var, new va1(ActivityModules.class, "module_list", "getModule_list()Landroidx/recyclerview/widget/RecyclerView;"), new va1(ActivityModules.class, "module_refresh", "getModule_refresh()Landroid/widget/ImageView;"), new va1(ActivityModules.class, "module_search", "getModule_search()Landroid/widget/EditText;"), new va1(ActivityModules.class, "module_source", "getModule_source()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityModules.class, "module_upload", "getModule_upload()Landroid/widget/ImageView;")};
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            r();
        }
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activty_modules);
        setBackArrow();
        int i = 1;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.n1(1);
        p().setLayoutManager(linearLayoutManager);
        ex0[] ex0VarArr = o;
        ((ImageView) this.i.a(ex0VarArr[5])).setOnClickListener(new zj(this, 20, this));
        ((ImageView) this.f.a(ex0VarArr[2])).setOnClickListener(new mw(24, this));
        sn snVar = new sn(this, 18);
        this.j = snVar;
        ArrayList y = snVar.y();
        r();
        if (y.size() < 1) {
            q();
        }
        new im0().a((EditText) this.g.a(ex0VarArr[3]), new f4(this, i));
        int i2 = 4;
        ex0 ex0Var = ex0VarArr[4];
        gu1 gu1Var = this.h;
        SelectView selectView = (SelectView) gu1Var.a(ex0Var);
        String[] stringArray = getResources().getStringArray(R.array.modules_source_filter);
        xk1.z(stringArray, "resources.getStringArray…ay.modules_source_filter)");
        ArrayList arrayList = new ArrayList(stringArray.length);
        int length = stringArray.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            String str = stringArray[i3];
            xk1.z(str, "label");
            arrayList.add(new mj1(str, this.l[i4]));
            i3++;
            i4++;
        }
        selectView.setItems(arrayList);
        ((SelectView) gu1Var.a(ex0VarArr[4])).setValue(this.m);
        ((SelectView) gu1Var.a(ex0VarArr[4])).setOnItemSelected(new rj1(i2, this));
        s();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_modules));
    }

    public final RecyclerView p() {
        return (RecyclerView) this.e.a(o[1]);
    }

    public final void q() {
        if (this.n) {
            fq fqVar = Scene.e;
            nv1.Y("Loading…", 0);
            return;
        }
        p().setAdapter(new hk(getContext(), new ArrayList()));
        this.n = true;
        ((LinearLayout) this.d.a(o[0])).setVisibility(0);
        c00 c00Var = za0.b;
        xc xcVar = new xc(this, null);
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
        f zx0Var = i2 == 2 ? new zx0(O, xcVar) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, xcVar);
    }

    public final void r() {
        c00 c00Var = za0.b;
        zc zcVar = new zc(this, null);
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
        f zx0Var = i2 == 2 ? new zx0(O, zcVar) : new sl1(O, true);
        zx0Var.S(i2, zx0Var, zcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s() {
        ArrayList y;
        ArrayList arrayList;
        String str = this.m;
        int hashCode = str.hashCode();
        if (hashCode == -1261785199) {
            if (str.equals("magisk-repo")) {
                sn snVar = this.j;
                xk1.x(snVar);
                y = snVar.y();
            }
            sn snVar2 = this.j;
            xk1.x(snVar2);
            y = snVar2.y();
            ArrayList arrayList2 = this.k;
            if (arrayList2 != null) {
                y.addAll(0, arrayList2);
            }
        } else if (hashCode != -765289749) {
            y = new ArrayList();
            arrayList = this.k;
            if (arrayList != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : arrayList) {
                    if (xk1.g(((MagiskModuleUnofficial) obj).getSource(), this.m)) {
                        arrayList3.add(obj);
                    }
                }
                y.addAll(arrayList3);
            }
        } else {
            y = new ArrayList();
            arrayList = this.k;
            if (arrayList != null) {
            }
        }
        if (y.size() > 1) {
            uw.q2(y, new vz(24));
        }
        RecyclerView p = p();
        hk hkVar = new hk(getContext(), y);
        String obj2 = ((EditText) this.g.a(o[3])).getText().toString();
        if (obj2.length() > 0) {
            hkVar.j.filter(obj2);
        }
        hkVar.k = this;
        p.setAdapter(hkVar);
    }
}
