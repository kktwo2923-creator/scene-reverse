package a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ActivatedStateModel;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityStartSplash;
import java.util.Locale;

/* loaded from: classes.dex */
public final class zq0 extends tm0 implements View.OnClickListener {
    public static final /* synthetic */ ex0[] v0;
    public final y1 p0;
    public final ym1 q0;
    public ActivatedStateModel t0;
    public final mq0 u0;
    public final gu1 W = xk1.n(R.id.nav_filter, this);
    public final gu1 X = xk1.n(R.id.nav_gesture, this);
    public final gu1 Y = xk1.n(R.id.nav_insider_preview, this);
    public final gu1 Z = xk1.n(R.id.nav_qq, this);
    public final gu1 a0 = xk1.n(R.id.nav_share, this);
    public final gu1 b0 = xk1.n(R.id.user_avatar, this);
    public final gu1 c0 = xk1.n(R.id.user_change_sn, this);
    public final gu1 d0 = xk1.n(R.id.user_contact, this);
    public final gu1 e0 = xk1.n(R.id.user_devices, this);
    public final gu1 f0 = xk1.n(R.id.user_expire_date, this);
    public final gu1 g0 = xk1.n(R.id.user_go_pay, this);
    public final gu1 h0 = xk1.n(R.id.user_key_code, this);
    public final gu1 i0 = xk1.n(R.id.user_logo, this);
    public final gu1 j0 = xk1.n(R.id.user_message, this);
    public final gu1 k0 = xk1.n(R.id.user_name, this);
    public final gu1 l0 = xk1.n(R.id.user_points, this);
    public final gu1 m0 = xk1.n(R.id.user_sn, this);
    public final gu1 n0 = xk1.n(R.id.user_upgrade, this);
    public final gu1 o0 = xk1.n(R.id.user_version, this);
    public final ym1 r0 = new ym1(new lq0(this, 2));
    public final ym1 s0 = new ym1(new lq0(this, 6));

    static {
        va1 va1Var = new va1(zq0.class, "nav_filter", "getNav_filter()Landroid/widget/LinearLayout;");
        fd1.f150a.getClass();
        v0 = new ex0[]{va1Var, new va1(zq0.class, "nav_gesture", "getNav_gesture()Landroid/widget/LinearLayout;"), new va1(zq0.class, "nav_insider_preview", "getNav_insider_preview()Landroid/widget/LinearLayout;"), new va1(zq0.class, "nav_qq", "getNav_qq()Landroid/widget/LinearLayout;"), new va1(zq0.class, "nav_share", "getNav_share()Landroid/widget/LinearLayout;"), new va1(zq0.class, "user_avatar", "getUser_avatar()Landroid/widget/ImageView;"), new va1(zq0.class, "user_change_sn", "getUser_change_sn()Landroid/widget/TextView;"), new va1(zq0.class, "user_contact", "getUser_contact()Landroid/widget/LinearLayout;"), new va1(zq0.class, "user_devices", "getUser_devices()Landroid/widget/TextView;"), new va1(zq0.class, "user_expire_date", "getUser_expire_date()Landroid/widget/TextView;"), new va1(zq0.class, "user_go_pay", "getUser_go_pay()Landroid/widget/TextView;"), new va1(zq0.class, "user_key_code", "getUser_key_code()Landroid/widget/TextView;"), new va1(zq0.class, "user_logo", "getUser_logo()Landroid/widget/ImageView;"), new va1(zq0.class, "user_message", "getUser_message()Landroid/widget/TextView;"), new va1(zq0.class, "user_name", "getUser_name()Landroid/widget/TextView;"), new va1(zq0.class, "user_points", "getUser_points()Landroid/widget/TextView;"), new va1(zq0.class, "user_sn", "getUser_sn()Landroid/widget/TextView;"), new va1(zq0.class, "user_upgrade", "getUser_upgrade()Landroid/widget/TextView;"), new va1(zq0.class, "user_version", "getUser_version()Landroid/widget/TextView;")};
    }

    public zq0() {
        int i = 1;
        this.p0 = new y1(i, this);
        this.q0 = new ym1(new lq0(this, i));
        fq fqVar = Scene.e;
        this.u0 = new mq0(nv1.u(), "pro_key_expire_date");
    }

    public static final void T(zq0 zq0Var) {
        zq0Var.getClass();
        fq fqVar = Scene.e;
        String string = nv1.E().getString("user_name", "");
        if (string == null || string.length() == 0) {
            return;
        }
        ta1.c(zq0Var.V());
        q30.K0(q30.b(za0.b), null, new hq0(zq0Var, string, null), 3);
    }

    @Override // a.tm0
    public final void D(View view, Bundle bundle) {
        xk1.A(view, "view");
        ex0[] ex0VarArr = v0;
        final int i = 6;
        final int i2 = 0;
        ((TextView) this.c0.a(ex0VarArr[6])).setOnClickListener(new View.OnClickListener(this) { // from class: a.fq0
            public final /* synthetic */ zq0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i3 = i2;
                int i4 = 0;
                zq0 zq0Var = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        ((c70) zq0Var.q0.a()).f(false);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        new n1(zq0Var.L(), 14).l();
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 3));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 4));
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 5));
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, i4));
                        break;
                    default:
                        ex0[] ex0VarArr8 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        new xg1().s(new z9(11, zq0Var));
                        break;
                }
            }
        });
        final int i3 = 1;
        ((LinearLayout) this.d0.a(ex0VarArr[7])).setOnClickListener(new View.OnClickListener(this) { // from class: a.fq0
            public final /* synthetic */ zq0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i3;
                int i4 = 0;
                zq0 zq0Var = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        ((c70) zq0Var.q0.a()).f(false);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        new n1(zq0Var.L(), 14).l();
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 3));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 4));
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 5));
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, i4));
                        break;
                    default:
                        ex0[] ex0VarArr8 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        new xg1().s(new z9(11, zq0Var));
                        break;
                }
            }
        });
        final int i4 = 2;
        ((TextView) this.g0.a(ex0VarArr[10])).setOnClickListener(new View.OnClickListener(this) { // from class: a.fq0
            public final /* synthetic */ zq0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i4;
                int i42 = 0;
                zq0 zq0Var = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        ((c70) zq0Var.q0.a()).f(false);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        new n1(zq0Var.L(), 14).l();
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 3));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 4));
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 5));
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, i42));
                        break;
                    default:
                        ex0[] ex0VarArr8 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        new xg1().s(new z9(11, zq0Var));
                        break;
                }
            }
        });
        final int i5 = 3;
        ((TextView) this.k0.a(ex0VarArr[14])).setOnClickListener(new View.OnClickListener(this) { // from class: a.fq0
            public final /* synthetic */ zq0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i5;
                int i42 = 0;
                zq0 zq0Var = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        ((c70) zq0Var.q0.a()).f(false);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        new n1(zq0Var.L(), 14).l();
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 3));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 4));
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 5));
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, i42));
                        break;
                    default:
                        ex0[] ex0VarArr8 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        new xg1().s(new z9(11, zq0Var));
                        break;
                }
            }
        });
        final int i6 = 5;
        final int i7 = 4;
        ((ImageView) this.b0.a(ex0VarArr[5])).setOnClickListener(new View.OnClickListener(this) { // from class: a.fq0
            public final /* synthetic */ zq0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i7;
                int i42 = 0;
                zq0 zq0Var = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        ((c70) zq0Var.q0.a()).f(false);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        new n1(zq0Var.L(), 14).l();
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 3));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 4));
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 5));
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, i42));
                        break;
                    default:
                        ex0[] ex0VarArr8 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        new xg1().s(new z9(11, zq0Var));
                        break;
                }
            }
        });
        ((TextView) this.m0.a(ex0VarArr[16])).setOnClickListener(new b71(11));
        ((TextView) this.e0.a(ex0VarArr[8])).setOnClickListener(new View.OnClickListener(this) { // from class: a.fq0
            public final /* synthetic */ zq0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i6;
                int i42 = 0;
                zq0 zq0Var = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        ((c70) zq0Var.q0.a()).f(false);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        new n1(zq0Var.L(), 14).l();
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 3));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 4));
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 5));
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, i42));
                        break;
                    default:
                        ex0[] ex0VarArr8 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        new xg1().s(new z9(11, zq0Var));
                        break;
                }
            }
        });
        ((TextView) this.n0.a(ex0VarArr[17])).setOnClickListener(new View.OnClickListener(this) { // from class: a.fq0
            public final /* synthetic */ zq0 d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i32 = i;
                int i42 = 0;
                zq0 zq0Var = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        ((c70) zq0Var.q0.a()).f(false);
                        break;
                    case 1:
                        ex0[] ex0VarArr3 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        new n1(zq0Var.L(), 14).l();
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 3));
                        break;
                    case 3:
                        ex0[] ex0VarArr5 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 4));
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, 5));
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        zq0Var.X(new lq0(zq0Var, i42));
                        break;
                    default:
                        ex0[] ex0VarArr8 = zq0.v0;
                        xk1.A(zq0Var, "this$0");
                        view2.performHapticFeedback(1);
                        new xg1().s(new z9(11, zq0Var));
                        break;
                }
            }
        });
        U((LinearLayout) this.X.a(ex0VarArr[1]));
        U((LinearLayout) this.W.a(ex0VarArr[0]));
        U((LinearLayout) this.a0.a(ex0VarArr[4]));
        U((LinearLayout) this.Z.a(ex0VarArr[3]));
        U((LinearLayout) this.Y.a(ex0VarArr[2]));
        a0();
        q30.K0(q30.b(za0.b), null, new pq0(this, null), 3);
    }

    public final void U(LinearLayout linearLayout) {
        linearLayout.setOnClickListener(this);
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "root") || !"root".equals(linearLayout.getTag())) {
            return;
        }
        linearLayout.setEnabled(false);
    }

    public final ta1 V() {
        return (ta1) this.s0.a();
    }

    public final TextView W() {
        return (TextView) this.l0.a(v0[15]);
    }

    public final void X(lq0 lq0Var) {
        new xg1().s(new zb(this, 19, lq0Var));
    }

    public final void Y(String str) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            S(intent);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v8, types: [a.l00, androidx.lifecycle.LifecycleCoroutineScopeImpl] */
    public final void Z() {
        if (this.H != null) {
            String m = m(R.string.user_unregistered);
            xk1.z(m, "getString(R.string.user_unregistered)");
            fq fqVar = Scene.e;
            String string = nv1.E().getString("user_name", "");
            TextView textView = (TextView) this.k0.a(v0[14]);
            if (string != null && string.length() != 0) {
                m = string;
            }
            textView.setText(m);
            String e = wk1.e(m(R.string.user_points), "--");
            if (string == null || string.length() == 0) {
                W().setText(e);
                return;
            }
            ar0 ar0Var = this.R;
            if (ar0Var == null) {
                throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
            }
            q30.K0(q30.c0(ar0Var), za0.b, new sq0(string, this, e, null), 2);
        }
    }

    public final void a0() {
        Context applicationContext = M().getApplicationContext();
        xk1.z(applicationContext, "requireContext().applicationContext");
        ActivatedStateModel c = new c3(applicationContext).c();
        this.t0 = c;
        ex0[] ex0VarArr = v0;
        ((TextView) this.f0.a(ex0VarArr[9])).setText(c.getText());
        if (c.getActivated()) {
            ImageView imageView = (ImageView) this.i0.a(ex0VarArr[12]);
            Context M = M();
            int i = xk1.g(c.getType(), "perpetual") ? R.drawable.icon_svip : R.drawable.icon_vip;
            Object obj = gz.f201a;
            imageView.setImageDrawable(ez.b(M, i));
            ((TextView) this.o0.a(ex0VarArr[18])).setText(c.getTypeName());
            ((TextView) this.n0.a(ex0VarArr[17])).setVisibility(xk1.g(c.getType(), "account") ? 0 : 8);
        } else {
            ImageView imageView2 = (ImageView) this.i0.a(ex0VarArr[12]);
            Context M2 = M();
            Object obj2 = gz.f201a;
            imageView2.setImageDrawable(ez.b(M2, R.drawable.icon_vip_grey));
            ((TextView) this.o0.a(ex0VarArr[18])).setText(m(R.string.user_free));
            f30 f30Var = f30.f142a;
            if (xk1.g(f30.u(), "root")) {
                ActivityStartSplash.q.getClass();
                ActivityStartSplash.s = false;
                xm0 d = d();
                if (d != null) {
                    d.finish();
                }
            }
        }
        ((TextView) this.m0.a(ex0VarArr[16])).setText("SN: ".concat(ga1.f()));
        fq fqVar = Scene.e;
        String string = nv1.E().getString("random_id2", "");
        if (string != null && string.length() != 0 && string.length() >= 10) {
            TextView textView = (TextView) this.h0.a(ex0VarArr[11]);
            String substring = string.substring(0, 4);
            xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            String substring2 = string.substring(string.length() - 3);
            xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
            String f = wk1.f(substring, "***", substring2);
            Locale locale = Locale.ENGLISH;
            xk1.z(locale, "ENGLISH");
            String upperCase = f.toUpperCase(locale);
            xk1.z(upperCase, "this as java.lang.String).toUpperCase(locale)");
            textView.setText("KEY: ".concat(upperCase));
        }
        Z();
    }

    public final void b0(String str) {
        PackageManager packageManager = M().getPackageManager();
        if (str.equals("com.omarea.gesture")) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.setComponent(new ComponentName("com.omarea.gesture", "com.omarea.gesture.SettingsActivity"));
            S(intent);
            return;
        }
        if (str.equals("com.omarea.filter")) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.addFlags(268435456);
            intent2.setComponent(new ComponentName("com.omarea.filter", "com.omarea.filter.SettingsActivity"));
            S(intent2);
            return;
        }
        try {
            Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.addFlags(268435456);
                S(launchIntentForPackage);
                return;
            }
        } catch (Exception unused) {
        }
        Y("https://play.google.com/store/apps/details?id=".concat(str));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view != null) {
            f30 f30Var = f30.f142a;
            if (!xk1.g(f30.u(), "root") && "root".equals(view.getTag())) {
                Toast.makeText(view.getContext(), "没有获得ROOT权限，不能使用本功能", 0).show();
                return;
            }
            int id = view.getId();
            if (id == R.id.nav_gesture) {
                b0("com.omarea.gesture");
                return;
            }
            if (id == R.id.nav_filter) {
                b0("com.omarea.filter");
                return;
            }
            if (id == R.id.nav_qq) {
                Intent intent = new Intent();
                intent.setData(Uri.parse("mqqopensdkapi://bizAgent/qm/qr?url=http%3A%2F%2Fqm.qq.com%2Fcgi-bin%2Fqm%2Fqr%3Ffrom%3Dapp%26p%3Dandroid%26k%3DFNt6SyjNPzndLXNgAzGpmXEPI4T4haU1"));
                try {
                    S(intent);
                    return;
                } catch (Exception unused) {
                    return;
                }
            }
            if (id == R.id.nav_insider_preview) {
                Y("mqqapi://forward/url?src_type=web&style=default&plg_auth=1&version=1&url_prefix=aHR0cHM6Ly9wZC5xcS5jb20vcy8ybW80bnJicHo=");
                return;
            }
            if (id == R.id.pay_google) {
                Y("https://play.google.com/store/apps/details?id=" + view.getContext().getPackageName());
                return;
            }
            if (id == R.id.nav_share) {
                Intent intent2 = new Intent();
                intent2.setAction("android.intent.action.SEND");
                intent2.putExtra("android.intent.extra.TEXT", m(R.string.share_link));
                intent2.setType("text/plain");
                S(intent2);
            }
        }
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        xk1.A(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_user, viewGroup, false);
    }

    @Override // a.tm0
    public final void u() {
        V().a();
        this.F = true;
    }

    @Override // a.tm0
    public final void z() {
        this.F = true;
        L().setTitle(m(R.string.app_name));
    }
}
