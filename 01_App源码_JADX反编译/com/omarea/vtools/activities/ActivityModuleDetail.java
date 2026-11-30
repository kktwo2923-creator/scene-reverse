package com.omarea.vtools.activities;

import a.am1;
import a.ed1;
import a.ex0;
import a.fd1;
import a.fq;
import a.gu1;
import a.mc;
import a.nc;
import a.nv1;
import a.p5;
import a.q30;
import a.va1;
import a.xk1;
import a.za0;
import a.zj;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.MagiskModuleUnofficial;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityModuleDetail;
import com.omarea.vtools.activities.ActivityModuleUpload;

/* loaded from: classes.dex */
public final class ActivityModuleDetail extends p5 {
    public static final /* synthetic */ ex0[] t;
    public final gu1 d = xk1.o(this, R.id.module_author);
    public final gu1 e = xk1.o(this, R.id.module_description);
    public final gu1 f = xk1.o(this, R.id.module_dislike);
    public final gu1 g = xk1.o(this, R.id.module_dislike_count);
    public final gu1 h = xk1.o(this, R.id.module_download);
    public final gu1 i = xk1.o(this, R.id.module_download_url);
    public final gu1 j = xk1.o(this, R.id.module_edit);
    public final gu1 k = xk1.o(this, R.id.module_id);
    public final gu1 l = xk1.o(this, R.id.module_like);
    public final gu1 m = xk1.o(this, R.id.module_like_count);
    public final gu1 n = xk1.o(this, R.id.module_name);
    public final gu1 o = xk1.o(this, R.id.module_uid);
    public final gu1 p = xk1.o(this, R.id.module_version_code);
    public final gu1 q = xk1.o(this, R.id.module_version_name);
    public final gu1 r = xk1.o(this, R.id.module_warn);
    public final String s;

    static {
        va1 va1Var = new va1(ActivityModuleDetail.class, "module_author", "getModule_author()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        t = new ex0[]{va1Var, new va1(ActivityModuleDetail.class, "module_description", "getModule_description()Landroid/widget/TextView;"), new va1(ActivityModuleDetail.class, "module_dislike", "getModule_dislike()Landroid/widget/ImageView;"), new va1(ActivityModuleDetail.class, "module_dislike_count", "getModule_dislike_count()Landroid/widget/TextView;"), new va1(ActivityModuleDetail.class, "module_download", "getModule_download()Landroid/widget/ImageButton;"), new va1(ActivityModuleDetail.class, "module_download_url", "getModule_download_url()Landroid/widget/TextView;"), new va1(ActivityModuleDetail.class, "module_edit", "getModule_edit()Landroid/widget/ImageView;"), new va1(ActivityModuleDetail.class, "module_id", "getModule_id()Landroid/widget/TextView;"), new va1(ActivityModuleDetail.class, "module_like", "getModule_like()Landroid/widget/ImageView;"), new va1(ActivityModuleDetail.class, "module_like_count", "getModule_like_count()Landroid/widget/TextView;"), new va1(ActivityModuleDetail.class, "module_name", "getModule_name()Landroid/widget/TextView;"), new va1(ActivityModuleDetail.class, "module_uid", "getModule_uid()Landroid/widget/TextView;"), new va1(ActivityModuleDetail.class, "module_version_code", "getModule_version_code()Landroid/widget/TextView;"), new va1(ActivityModuleDetail.class, "module_version_name", "getModule_version_name()Landroid/widget/TextView;"), new va1(ActivityModuleDetail.class, "module_warn", "getModule_warn()Lcom/omarea/ui/BlurViewLinearLayout;")};
    }

    public ActivityModuleDetail() {
        fq fqVar = Scene.e;
        this.s = nv1.E().getString("user_name", "");
        new Handler(Looper.getMainLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void p(final ActivityModuleDetail activityModuleDetail, ActivityModuleDetail activityModuleDetail2, final MagiskModuleUnofficial magiskModuleUnofficial) {
        boolean z;
        int length;
        String uid;
        activityModuleDetail.getClass();
        final int i = 0;
        final int i2 = 1;
        String str = "";
        if (magiskModuleUnofficial.getUid().length() > 0) {
            String uid2 = magiskModuleUnofficial.getUid();
            fq fqVar = Scene.e;
            if (xk1.g(uid2, nv1.E().getString("user_name", ""))) {
                z = true;
                ex0[] ex0VarArr = t;
                ((TextView) activityModuleDetail.k.a(ex0VarArr[7])).setText(magiskModuleUnofficial.getId());
                ((TextView) activityModuleDetail.n.a(ex0VarArr[10])).setText(magiskModuleUnofficial.getName());
                ((TextView) activityModuleDetail.d.a(ex0VarArr[0])).setText(magiskModuleUnofficial.getAuthor());
                ((TextView) activityModuleDetail.q.a(ex0VarArr[13])).setText(magiskModuleUnofficial.getVersionName());
                ((TextView) activityModuleDetail.p.a(ex0VarArr[12])).setText(magiskModuleUnofficial.getVersionCode());
                ((TextView) activityModuleDetail.i.a(ex0VarArr[5])).setText(magiskModuleUnofficial.getDownloadUrl());
                length = magiskModuleUnofficial.getDetailContent().length();
                gu1 gu1Var = activityModuleDetail.e;
                if (length <= 0) {
                    ((TextView) gu1Var.a(ex0VarArr[1])).setText(magiskModuleUnofficial.getDetailContent());
                } else {
                    ((TextView) gu1Var.a(ex0VarArr[1])).setText(magiskModuleUnofficial.getDescription());
                }
                if (am1.d2(magiskModuleUnofficial.getUid(), "@")) {
                    uid = magiskModuleUnofficial.getUid();
                } else {
                    uid = magiskModuleUnofficial.getUid().substring(0, am1.j2(magiskModuleUnofficial.getUid(), "@", 0, false, 6));
                    xk1.z(uid, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                if (xk1.g(magiskModuleUnofficial.getSource(), "official")) {
                    ((BlurViewLinearLayout) activityModuleDetail.r.a(ex0VarArr[14])).setVisibility(8);
                    str = "★";
                }
                ((TextView) activityModuleDetail.o.a(ex0VarArr[11])).setText(str + uid);
                ((TextView) activityModuleDetail.m.a(ex0VarArr[9])).setText(String.valueOf(magiskModuleUnofficial.getLike()));
                ((TextView) activityModuleDetail.g.a(ex0VarArr[3])).setText(String.valueOf(magiskModuleUnofficial.getDislike()));
                ((ImageButton) activityModuleDetail.h.a(ex0VarArr[4])).setOnClickListener(new zj(magiskModuleUnofficial, 18, activityModuleDetail2));
                ImageView imageView = (ImageView) activityModuleDetail.j.a(ex0VarArr[6]);
                imageView.setVisibility(!z ? 0 : 8);
                if (z) {
                    imageView.setOnClickListener(new View.OnClickListener(activityModuleDetail) { // from class: a.jc
                        public final /* synthetic */ ActivityModuleDetail d;

                        {
                            this.d = activityModuleDetail;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i3 = i;
                            MagiskModuleUnofficial magiskModuleUnofficial2 = magiskModuleUnofficial;
                            ActivityModuleDetail activityModuleDetail3 = this.d;
                            switch (i3) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    ex0[] ex0VarArr2 = ActivityModuleDetail.t;
                                    xk1.A(activityModuleDetail3, "this$0");
                                    xk1.A(magiskModuleUnofficial2, "$module");
                                    Intent intent = new Intent(activityModuleDetail3, (Class<?>) ActivityModuleUpload.class);
                                    intent.putExtra("id", magiskModuleUnofficial2.getDbId());
                                    activityModuleDetail3.startActivity(intent);
                                    activityModuleDetail3.setResult(-1);
                                    activityModuleDetail3.finishAfterTransition();
                                    break;
                                case 1:
                                    ex0[] ex0VarArr3 = ActivityModuleDetail.t;
                                    xk1.A(activityModuleDetail3, "this$0");
                                    xk1.A(magiskModuleUnofficial2, "$module");
                                    String dbId = magiskModuleUnofficial2.getDbId();
                                    xk1.x(dbId);
                                    activityModuleDetail3.q(dbId, 5);
                                    break;
                                default:
                                    ex0[] ex0VarArr4 = ActivityModuleDetail.t;
                                    xk1.A(activityModuleDetail3, "this$0");
                                    xk1.A(magiskModuleUnofficial2, "$module");
                                    String dbId2 = magiskModuleUnofficial2.getDbId();
                                    xk1.x(dbId2);
                                    activityModuleDetail3.q(dbId2, 1);
                                    break;
                            }
                        }
                    });
                }
                ((ImageView) activityModuleDetail.l.a(ex0VarArr[8])).setOnClickListener(new View.OnClickListener(activityModuleDetail) { // from class: a.jc
                    public final /* synthetic */ ActivityModuleDetail d;

                    {
                        this.d = activityModuleDetail;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = i2;
                        MagiskModuleUnofficial magiskModuleUnofficial2 = magiskModuleUnofficial;
                        ActivityModuleDetail activityModuleDetail3 = this.d;
                        switch (i3) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityModuleDetail.t;
                                xk1.A(activityModuleDetail3, "this$0");
                                xk1.A(magiskModuleUnofficial2, "$module");
                                Intent intent = new Intent(activityModuleDetail3, (Class<?>) ActivityModuleUpload.class);
                                intent.putExtra("id", magiskModuleUnofficial2.getDbId());
                                activityModuleDetail3.startActivity(intent);
                                activityModuleDetail3.setResult(-1);
                                activityModuleDetail3.finishAfterTransition();
                                break;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityModuleDetail.t;
                                xk1.A(activityModuleDetail3, "this$0");
                                xk1.A(magiskModuleUnofficial2, "$module");
                                String dbId = magiskModuleUnofficial2.getDbId();
                                xk1.x(dbId);
                                activityModuleDetail3.q(dbId, 5);
                                break;
                            default:
                                ex0[] ex0VarArr4 = ActivityModuleDetail.t;
                                xk1.A(activityModuleDetail3, "this$0");
                                xk1.A(magiskModuleUnofficial2, "$module");
                                String dbId2 = magiskModuleUnofficial2.getDbId();
                                xk1.x(dbId2);
                                activityModuleDetail3.q(dbId2, 1);
                                break;
                        }
                    }
                });
                final int i3 = 2;
                ((ImageView) activityModuleDetail.f.a(ex0VarArr[2])).setOnClickListener(new View.OnClickListener(activityModuleDetail) { // from class: a.jc
                    public final /* synthetic */ ActivityModuleDetail d;

                    {
                        this.d = activityModuleDetail;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32 = i3;
                        MagiskModuleUnofficial magiskModuleUnofficial2 = magiskModuleUnofficial;
                        ActivityModuleDetail activityModuleDetail3 = this.d;
                        switch (i32) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                ex0[] ex0VarArr2 = ActivityModuleDetail.t;
                                xk1.A(activityModuleDetail3, "this$0");
                                xk1.A(magiskModuleUnofficial2, "$module");
                                Intent intent = new Intent(activityModuleDetail3, (Class<?>) ActivityModuleUpload.class);
                                intent.putExtra("id", magiskModuleUnofficial2.getDbId());
                                activityModuleDetail3.startActivity(intent);
                                activityModuleDetail3.setResult(-1);
                                activityModuleDetail3.finishAfterTransition();
                                break;
                            case 1:
                                ex0[] ex0VarArr3 = ActivityModuleDetail.t;
                                xk1.A(activityModuleDetail3, "this$0");
                                xk1.A(magiskModuleUnofficial2, "$module");
                                String dbId = magiskModuleUnofficial2.getDbId();
                                xk1.x(dbId);
                                activityModuleDetail3.q(dbId, 5);
                                break;
                            default:
                                ex0[] ex0VarArr4 = ActivityModuleDetail.t;
                                xk1.A(activityModuleDetail3, "this$0");
                                xk1.A(magiskModuleUnofficial2, "$module");
                                String dbId2 = magiskModuleUnofficial2.getDbId();
                                xk1.x(dbId2);
                                activityModuleDetail3.q(dbId2, 1);
                                break;
                        }
                    }
                });
            }
        }
        z = false;
        ex0[] ex0VarArr2 = t;
        ((TextView) activityModuleDetail.k.a(ex0VarArr2[7])).setText(magiskModuleUnofficial.getId());
        ((TextView) activityModuleDetail.n.a(ex0VarArr2[10])).setText(magiskModuleUnofficial.getName());
        ((TextView) activityModuleDetail.d.a(ex0VarArr2[0])).setText(magiskModuleUnofficial.getAuthor());
        ((TextView) activityModuleDetail.q.a(ex0VarArr2[13])).setText(magiskModuleUnofficial.getVersionName());
        ((TextView) activityModuleDetail.p.a(ex0VarArr2[12])).setText(magiskModuleUnofficial.getVersionCode());
        ((TextView) activityModuleDetail.i.a(ex0VarArr2[5])).setText(magiskModuleUnofficial.getDownloadUrl());
        length = magiskModuleUnofficial.getDetailContent().length();
        gu1 gu1Var2 = activityModuleDetail.e;
        if (length <= 0) {
        }
        if (am1.d2(magiskModuleUnofficial.getUid(), "@")) {
        }
        if (xk1.g(magiskModuleUnofficial.getSource(), "official")) {
        }
        ((TextView) activityModuleDetail.o.a(ex0VarArr2[11])).setText(str + uid);
        ((TextView) activityModuleDetail.m.a(ex0VarArr2[9])).setText(String.valueOf(magiskModuleUnofficial.getLike()));
        ((TextView) activityModuleDetail.g.a(ex0VarArr2[3])).setText(String.valueOf(magiskModuleUnofficial.getDislike()));
        ((ImageButton) activityModuleDetail.h.a(ex0VarArr2[4])).setOnClickListener(new zj(magiskModuleUnofficial, 18, activityModuleDetail2));
        ImageView imageView2 = (ImageView) activityModuleDetail.j.a(ex0VarArr2[6]);
        imageView2.setVisibility(!z ? 0 : 8);
        if (z) {
        }
        ((ImageView) activityModuleDetail.l.a(ex0VarArr2[8])).setOnClickListener(new View.OnClickListener(activityModuleDetail) { // from class: a.jc
            public final /* synthetic */ ActivityModuleDetail d;

            {
                this.d = activityModuleDetail;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i2;
                MagiskModuleUnofficial magiskModuleUnofficial2 = magiskModuleUnofficial;
                ActivityModuleDetail activityModuleDetail3 = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr22 = ActivityModuleDetail.t;
                        xk1.A(activityModuleDetail3, "this$0");
                        xk1.A(magiskModuleUnofficial2, "$module");
                        Intent intent = new Intent(activityModuleDetail3, (Class<?>) ActivityModuleUpload.class);
                        intent.putExtra("id", magiskModuleUnofficial2.getDbId());
                        activityModuleDetail3.startActivity(intent);
                        activityModuleDetail3.setResult(-1);
                        activityModuleDetail3.finishAfterTransition();
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityModuleDetail.t;
                        xk1.A(activityModuleDetail3, "this$0");
                        xk1.A(magiskModuleUnofficial2, "$module");
                        String dbId = magiskModuleUnofficial2.getDbId();
                        xk1.x(dbId);
                        activityModuleDetail3.q(dbId, 5);
                        break;
                    default:
                        ex0[] ex0VarArr4 = ActivityModuleDetail.t;
                        xk1.A(activityModuleDetail3, "this$0");
                        xk1.A(magiskModuleUnofficial2, "$module");
                        String dbId2 = magiskModuleUnofficial2.getDbId();
                        xk1.x(dbId2);
                        activityModuleDetail3.q(dbId2, 1);
                        break;
                }
            }
        });
        final int i32 = 2;
        ((ImageView) activityModuleDetail.f.a(ex0VarArr2[2])).setOnClickListener(new View.OnClickListener(activityModuleDetail) { // from class: a.jc
            public final /* synthetic */ ActivityModuleDetail d;

            {
                this.d = activityModuleDetail;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i322 = i32;
                MagiskModuleUnofficial magiskModuleUnofficial2 = magiskModuleUnofficial;
                ActivityModuleDetail activityModuleDetail3 = this.d;
                switch (i322) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr22 = ActivityModuleDetail.t;
                        xk1.A(activityModuleDetail3, "this$0");
                        xk1.A(magiskModuleUnofficial2, "$module");
                        Intent intent = new Intent(activityModuleDetail3, (Class<?>) ActivityModuleUpload.class);
                        intent.putExtra("id", magiskModuleUnofficial2.getDbId());
                        activityModuleDetail3.startActivity(intent);
                        activityModuleDetail3.setResult(-1);
                        activityModuleDetail3.finishAfterTransition();
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = ActivityModuleDetail.t;
                        xk1.A(activityModuleDetail3, "this$0");
                        xk1.A(magiskModuleUnofficial2, "$module");
                        String dbId = magiskModuleUnofficial2.getDbId();
                        xk1.x(dbId);
                        activityModuleDetail3.q(dbId, 5);
                        break;
                    default:
                        ex0[] ex0VarArr4 = ActivityModuleDetail.t;
                        xk1.A(activityModuleDetail3, "this$0");
                        xk1.A(magiskModuleUnofficial2, "$module");
                        String dbId2 = magiskModuleUnofficial2.getDbId();
                        xk1.x(dbId2);
                        activityModuleDetail3.q(dbId2, 1);
                        break;
                }
            }
        });
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activty_module_detail);
        setBackArrow();
        String str = this.s;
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
            q30.K0(q30.b(za0.b), null, new mc(ed1Var, this, null), 3);
        } else {
            finishAfterTransition();
        }
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        setTitle(getString(R.string.menu_module_upload));
    }

    public final void q(String str, int i) {
        String str2 = this.s;
        if (str2 != null && str2.length() != 0) {
            q30.K0(q30.b(za0.b), null, new nc(str, this, i, null), 3);
        } else {
            fq fqVar = Scene.e;
            nv1.Y("暂不支持非会员提交用户评分", 0);
        }
    }
}
