package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class bv1 extends vt1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60a;
    public boolean b;
    public int c;
    public final /* synthetic */ Object d;

    public bv1(cv1 cv1Var) {
        this.f60a = 0;
        this.d = cv1Var;
        this.b = false;
        this.c = 0;
    }

    public bv1(fq1 fq1Var, int i) {
        this.f60a = 1;
        this.d = fq1Var;
        this.c = i;
        this.b = false;
    }

    @Override // a.dv1
    public final void a() {
        int i = this.f60a;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int i2 = this.c + 1;
                this.c = i2;
                cv1 cv1Var = (cv1) obj;
                if (i2 == cv1Var.f89a.size()) {
                    dv1 dv1Var = cv1Var.d;
                    if (dv1Var != null) {
                        dv1Var.a();
                    }
                    this.c = 0;
                    this.b = false;
                    cv1Var.e = false;
                    break;
                }
                break;
            default:
                if (!this.b) {
                    ((fq1) obj).f160a.setVisibility(this.c);
                    break;
                }
                break;
        }
    }

    @Override // a.vt1, a.dv1
    public final void b(View view) {
        switch (this.f60a) {
            case 1:
                this.b = true;
                break;
        }
    }

    @Override // a.vt1, a.dv1
    public final void c() {
        int i = this.f60a;
        Object obj = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (!this.b) {
                    this.b = true;
                    dv1 dv1Var = ((cv1) obj).d;
                    if (dv1Var != null) {
                        dv1Var.c();
                        break;
                    }
                }
                break;
            default:
                ((fq1) obj).f160a.setVisibility(0);
                break;
        }
    }
}
