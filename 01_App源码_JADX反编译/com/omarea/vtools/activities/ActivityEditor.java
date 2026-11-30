package com.omarea.vtools.activities;

import a.am1;
import a.ex0;
import a.fd1;
import a.fq;
import a.gu1;
import a.lx0;
import a.mz;
import a.nv1;
import a.p5;
import a.q30;
import a.va1;
import a.xk1;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.omarea.Scene;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class ActivityEditor extends p5 implements View.OnClickListener {
    public static final /* synthetic */ ex0[] j;
    public final gu1 d = xk1.o(this, R.id.actions);
    public final gu1 e = xk1.o(this, R.id.btn_cancel);
    public final gu1 f = xk1.o(this, R.id.btn_confirm);
    public final gu1 g = xk1.o(this, R.id.text_content);
    public String h;
    public boolean i;

    static {
        va1 va1Var = new va1(ActivityEditor.class, "actions", "getActions()Landroid/widget/LinearLayout;");
        fd1.f150a.getClass();
        j = new ex0[]{va1Var, new va1(ActivityEditor.class, "btn_cancel", "getBtn_cancel()Landroid/widget/Button;"), new va1(ActivityEditor.class, "btn_confirm", "getBtn_confirm()Landroid/widget/Button;"), new va1(ActivityEditor.class, "text_content", "getText_content()Landroid/widget/EditText;")};
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer valueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (valueOf != null && valueOf.intValue() == R.id.btn_cancel) {
            EditText p = p();
            String str = this.h;
            xk1.x(str);
            lx0 lx0Var = lx0.f363a;
            p.setText(lx0.d(str));
            return;
        }
        if (valueOf != null && valueOf.intValue() == R.id.btn_confirm) {
            String obj = p().getText().toString();
            String str2 = this.h;
            xk1.x(str2);
            if (mz.Y(str2, obj)) {
                fq fqVar = Scene.e;
                nv1.Y("OK", 0);
            } else {
                fq fqVar2 = Scene.e;
                nv1.Y("Fail!", 0);
            }
        }
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras == null || !extras.containsKey("file")) {
                str = null;
            } else {
                Bundle extras2 = intent.getExtras();
                xk1.x(extras2);
                str = extras2.getString("file");
            }
            this.h = str;
            Bundle extras3 = intent.getExtras();
            this.i = extras3 != null ? extras3.getBoolean("readonly", false) : false;
        }
        if (this.h == null) {
            finish();
            return;
        }
        if (q30.F0(this)) {
            String str2 = this.h;
            xk1.x(str2);
            if (q30.J0(this, str2, this.i)) {
                finish();
                return;
            }
        } else {
            q30.c1(this);
        }
        setContentView(R.layout.activity_editor);
        setBackArrow();
        ex0[] ex0VarArr = j;
        ((Button) this.f.a(ex0VarArr[2])).setOnClickListener(this);
        ((Button) this.e.a(ex0VarArr[1])).setOnClickListener(this);
        Intent intent2 = getIntent();
        if (intent2 != null) {
            Bundle extras4 = intent2.getExtras();
            if (extras4 != null && extras4.containsKey("rootMode")) {
                Bundle extras5 = intent2.getExtras();
                xk1.x(extras5);
                extras5.getBoolean("rootMode");
            }
            if (this.h == null) {
                finish();
            } else {
                EditText p = p();
                String str3 = this.h;
                xk1.x(str3);
                lx0 lx0Var = lx0.f363a;
                p.setText(lx0.d(str3));
            }
            if (this.i) {
                ((LinearLayout) this.d.a(ex0VarArr[0])).setVisibility(8);
                p().setKeyListener(null);
                p().setTextIsSelectable(true);
            }
        }
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        String str = this.h;
        if (str == null || !am1.d2(str, "/")) {
            setTitle(getString(R.string.menu_editor));
            return;
        }
        String str2 = this.h;
        xk1.x(str2);
        String str3 = this.h;
        xk1.x(str3);
        String substring = str2.substring(am1.n2(str3, "/", 6));
        xk1.z(substring, "this as java.lang.String).substring(startIndex)");
        setTitle(substring);
    }

    public final EditText p() {
        return (EditText) this.g.a(j[3]);
    }
}
