package com.omarea.vtools.activities;

import a.ed1;
import a.ex0;
import a.fd1;
import a.fq;
import a.gu1;
import a.im0;
import a.mw;
import a.nv1;
import a.p5;
import a.q30;
import a.qc;
import a.ta1;
import a.va1;
import a.vc;
import a.vh;
import a.xk1;
import a.za0;
import a.zj;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.common.ui.InputView;
import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ActivityModuleUpload extends p5 {
    public static final /* synthetic */ ex0[] q;
    public final gu1 d = xk1.o(this, R.id.btn_cancel);
    public final gu1 e = xk1.o(this, R.id.btn_confirm);
    public final gu1 f = xk1.o(this, R.id.module_author);
    public final gu1 g = xk1.o(this, R.id.module_delete);
    public final gu1 h = xk1.o(this, R.id.module_description);
    public final gu1 i = xk1.o(this, R.id.module_detail_content);
    public final gu1 j = xk1.o(this, R.id.module_download_url);
    public final gu1 k = xk1.o(this, R.id.module_id);
    public final gu1 l = xk1.o(this, R.id.module_name);
    public final gu1 m = xk1.o(this, R.id.module_version_code);
    public final gu1 n = xk1.o(this, R.id.module_version_name);
    public final String o;
    public ta1 p;

    static {
        va1 va1Var = new va1(ActivityModuleUpload.class, "btn_cancel", "getBtn_cancel()Landroid/widget/Button;");
        fd1.f150a.getClass();
        q = new ex0[]{va1Var, new va1(ActivityModuleUpload.class, "btn_confirm", "getBtn_confirm()Landroid/widget/Button;"), new va1(ActivityModuleUpload.class, "module_author", "getModule_author()Lcom/omarea/common/ui/InputView;"), new va1(ActivityModuleUpload.class, "module_delete", "getModule_delete()Landroid/widget/ImageView;"), new va1(ActivityModuleUpload.class, "module_description", "getModule_description()Lcom/omarea/common/ui/InputView;"), new va1(ActivityModuleUpload.class, "module_detail_content", "getModule_detail_content()Lcom/omarea/common/ui/InputView;"), new va1(ActivityModuleUpload.class, "module_download_url", "getModule_download_url()Lcom/omarea/common/ui/InputView;"), new va1(ActivityModuleUpload.class, "module_id", "getModule_id()Lcom/omarea/common/ui/InputView;"), new va1(ActivityModuleUpload.class, "module_name", "getModule_name()Lcom/omarea/common/ui/InputView;"), new va1(ActivityModuleUpload.class, "module_version_code", "getModule_version_code()Lcom/omarea/common/ui/InputView;"), new va1(ActivityModuleUpload.class, "module_version_name", "getModule_version_name()Lcom/omarea/common/ui/InputView;")};
    }

    public ActivityModuleUpload() {
        fq fqVar = Scene.e;
        this.o = nv1.E().getString("user_name", "");
        new Handler(Looper.getMainLooper());
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activty_module_upload);
        setBackArrow();
        String str = this.o;
        if (str == null || str.length() == 0) {
            Toast.makeText(this, getString(R.string.module_login_required), 0).show();
            finishAfterTransition();
        }
        ed1 ed1Var = new ed1();
        ed1Var.c = "";
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("id")) {
            String stringExtra = getIntent().getStringExtra("id");
            xk1.x(stringExtra);
            ed1Var.c = stringExtra;
        }
        if (((CharSequence) ed1Var.c).length() > 0) {
            q30.K0(q30.b(za0.b), null, new qc(ed1Var, this, null), 3);
        } else {
            p(this, new MagiskModuleUnofficial());
        }
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_module_upload));
    }

    public final void p(Context context, MagiskModuleUnofficial magiskModuleUnofficial) {
        im0 im0Var = new im0("change");
        ex0[] ex0VarArr = q;
        im0Var.a(((InputView) this.k.a(ex0VarArr[7])).getEditText(), new vc(magiskModuleUnofficial, 0));
        im0Var.a(((InputView) this.l.a(ex0VarArr[8])).getEditText(), new vc(magiskModuleUnofficial, 1));
        im0Var.a(((InputView) this.f.a(ex0VarArr[2])).getEditText(), new vc(magiskModuleUnofficial, 2));
        im0Var.a(((InputView) this.n.a(ex0VarArr[10])).getEditText(), new vc(magiskModuleUnofficial, 3));
        im0Var.a(((InputView) this.m.a(ex0VarArr[9])).getEditText(), new vc(magiskModuleUnofficial, 4));
        im0Var.a(((InputView) this.j.a(ex0VarArr[6])).getEditText(), new vc(magiskModuleUnofficial, 5));
        im0Var.a(((InputView) this.h.a(ex0VarArr[4])).getEditText(), new vc(magiskModuleUnofficial, 6));
        im0Var.a(((InputView) this.i.a(ex0VarArr[5])).getEditText(), new vc(magiskModuleUnofficial, 7));
        ((Button) this.d.a(ex0VarArr[0])).setOnClickListener(new mw(23, this));
        ((Button) this.e.a(ex0VarArr[1])).setOnClickListener(new vh(magiskModuleUnofficial, context, this, 12));
        ImageView imageView = (ImageView) this.g.a(ex0VarArr[3]);
        String dbId = magiskModuleUnofficial.getDbId();
        imageView.setVisibility((dbId == null || dbId.length() == 0) ? 8 : 0);
        imageView.setOnClickListener(new zj(this, 19, magiskModuleUnofficial));
    }
}
