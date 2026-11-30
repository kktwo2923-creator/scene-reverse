package a;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityApplications;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class in0 extends tm0 {
    public static final fc0 f0;
    public static final /* synthetic */ ex0[] g0;
    public static final en0[] h0;
    public sp b0;
    public ArrayList c0;
    public final gu1 W = xk1.n(R.id.app_list, this);
    public final gu1 X = xk1.n(R.id.fab_apps, this);
    public final gu1 Y = xk1.n(R.id.select_all, this);
    public final gu1 Z = xk1.n(R.id.select_state_all, this);
    public int a0 = 1;
    public en0 d0 = en0.c;
    public String e0 = "";

    static {
        va1 va1Var = new va1(in0.class, "app_list", "getApp_list()Landroid/widget/ListView;");
        fd1.f150a.getClass();
        g0 = new ex0[]{va1Var, new va1(in0.class, "fab_apps", "getFab_apps()Landroid/view/View;"), new va1(in0.class, "select_all", "getSelect_all()Landroid/widget/LinearLayout;"), new va1(in0.class, "select_state_all", "getSelect_state_all()Landroid/widget/CheckBox;")};
        f0 = new fc0(25, 0);
        h0 = new en0[]{en0.c, en0.d, en0.e, en0.f, en0.g};
    }

    @Override // a.tm0
    public final void D(View view, Bundle bundle) {
        xk1.A(view, "view");
        U().setOnItemLongClickListener(new q3(3, this));
        final int i = 0;
        V().setOnClickListener(new View.OnClickListener(this) { // from class: a.cn0
            public final /* synthetic */ in0 d;

            {
                this.d = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:46:0x0151  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0160  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0181  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view2) {
                View findViewById;
                View findViewById2;
                View findViewById3;
                boolean isExternalStorageManager;
                int i2 = i;
                final int i3 = 0;
                in0 in0Var = this.d;
                switch (i2) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        fc0 fc0Var = in0.f0;
                        xk1.A(in0Var, "this$0");
                        xm0 L = in0Var.L();
                        ListAdapter adapter = in0Var.U().getAdapter();
                        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppList");
                        ArrayList c = ((qi) adapter).c();
                        if (!c.isEmpty()) {
                            f4 W = in0Var.W();
                            if (W != null) {
                                final int i4 = 3;
                                final int i5 = 1;
                                if (in0Var.a0 != 3) {
                                    if (c.size() != 1) {
                                        if (in0Var.a0 != 1) {
                                            final e60 e60Var = new e60(L, c, W);
                                            Activity activity = e60Var.f127a;
                                            View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_options_system, (ViewGroup) null);
                                            int i6 = w80.f674a;
                                            Activity activity2 = e60Var.f127a;
                                            xk1.z(inflate, "dialogView");
                                            final u80 m = nv1.m(activity2, inflate, true);
                                            View findViewById4 = inflate.findViewById(R.id.app_options_single_only);
                                            if (findViewById4 != null) {
                                                findViewById4.setVisibility(8);
                                            }
                                            View findViewById5 = inflate.findViewById(R.id.app_options_clear);
                                            if (findViewById5 != null) {
                                                final int i7 = 5;
                                                findViewById5.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i8 = i7;
                                                        e60 e60Var2 = e60Var;
                                                        u80 u80Var = m;
                                                        switch (i8) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            View findViewById6 = inflate.findViewById(R.id.app_options_uninstall_user);
                                            if (findViewById6 != null) {
                                                final int i8 = 6;
                                                findViewById6.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i8;
                                                        e60 e60Var2 = e60Var;
                                                        u80 u80Var = m;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            View findViewById7 = inflate.findViewById(R.id.app_options_dex2oat);
                                            if (findViewById7 != null) {
                                                final int i9 = 7;
                                                findViewById7.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i9;
                                                        e60 e60Var2 = e60Var;
                                                        u80 u80Var = m;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            View findViewById8 = inflate.findViewById(R.id.app_options_delete);
                                            if (findViewById8 != null) {
                                                f30 f30Var = f30.f142a;
                                                if (xk1.g(f30.u(), "root")) {
                                                    findViewById8.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view3) {
                                                            int i82 = r3;
                                                            e60 e60Var2 = e60Var;
                                                            u80 u80Var = m;
                                                            switch (i82) {
                                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.f();
                                                                    break;
                                                                case 1:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.e();
                                                                    break;
                                                                case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.q();
                                                                    break;
                                                                case 3:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.j();
                                                                    break;
                                                                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.o();
                                                                    break;
                                                                case 5:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.f();
                                                                    break;
                                                                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.r(false);
                                                                    break;
                                                                case 7:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.j();
                                                                    break;
                                                                case 8:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.g();
                                                                    break;
                                                                case 9:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.o();
                                                                    break;
                                                                case 10:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.p();
                                                                    break;
                                                                default:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var2, "this$0");
                                                                    u80Var.a();
                                                                    e60Var2.h();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                } else {
                                                    i3 = 8;
                                                }
                                                findViewById8.setVisibility(i3);
                                            }
                                            View findViewById9 = inflate.findViewById(R.id.app_options_uninstall);
                                            if (findViewById9 != null) {
                                                findViewById9.setVisibility(8);
                                            }
                                            TextView textView = (TextView) inflate.findViewById(R.id.app_options_title);
                                            if (textView != null) {
                                                textView.setText(activity.getString(R.string.make_choice));
                                            }
                                            View findViewById10 = inflate.findViewById(R.id.app_options_app_freeze);
                                            if (findViewById10 != null) {
                                                final int i10 = 9;
                                                findViewById10.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i10;
                                                        e60 e60Var2 = e60Var;
                                                        u80 u80Var = m;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var2, "this$0");
                                                                u80Var.a();
                                                                e60Var2.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else {
                                            final e60 e60Var2 = new e60(L, c, W);
                                            Activity activity3 = e60Var2.f127a;
                                            View inflate2 = activity3.getLayoutInflater().inflate(R.layout.dialog_app_options_user, (ViewGroup) null);
                                            int i11 = w80.f674a;
                                            Activity activity4 = e60Var2.f127a;
                                            xk1.z(inflate2, "dialogView");
                                            final u80 m2 = nv1.m(activity4, inflate2, true);
                                            View findViewById11 = inflate2.findViewById(R.id.app_options_single_only);
                                            if (findViewById11 != null) {
                                                findViewById11.setVisibility(8);
                                            }
                                            View findViewById12 = inflate2.findViewById(R.id.app_options_clear);
                                            if (findViewById12 != null) {
                                                findViewById12.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i3;
                                                        e60 e60Var22 = e60Var2;
                                                        u80 u80Var = m2;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            if (Build.VERSION.SDK_INT >= 30) {
                                                isExternalStorageManager = Environment.isExternalStorageManager();
                                                if (!isExternalStorageManager) {
                                                    View findViewById13 = inflate2.findViewById(R.id.app_options_backup_apk);
                                                    if (findViewById13 != null) {
                                                        findViewById13.setVisibility(8);
                                                    }
                                                    findViewById = inflate2.findViewById(R.id.app_options_uninstall);
                                                    if (findViewById != null) {
                                                        final int i12 = 2;
                                                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view3) {
                                                                int i82 = i12;
                                                                e60 e60Var22 = e60Var2;
                                                                u80 u80Var = m2;
                                                                switch (i82) {
                                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case 1:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.e();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.q();
                                                                        break;
                                                                    case 3:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 5:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.r(false);
                                                                        break;
                                                                    case 7:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case 8:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.g();
                                                                        break;
                                                                    case 9:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 10:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.p();
                                                                        break;
                                                                    default:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.h();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                    }
                                                    findViewById2 = inflate2.findViewById(R.id.app_options_dex2oat);
                                                    if (findViewById2 != null) {
                                                        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view3) {
                                                                int i82 = i4;
                                                                e60 e60Var22 = e60Var2;
                                                                u80 u80Var = m2;
                                                                switch (i82) {
                                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case 1:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.e();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.q();
                                                                        break;
                                                                    case 3:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 5:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.r(false);
                                                                        break;
                                                                    case 7:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case 8:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.g();
                                                                        break;
                                                                    case 9:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 10:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.p();
                                                                        break;
                                                                    default:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.h();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                    }
                                                    ((TextView) inflate2.findViewById(R.id.app_options_title)).setText(activity3.getString(R.string.make_choice));
                                                    findViewById3 = inflate2.findViewById(R.id.app_options_app_freeze);
                                                    if (findViewById3 == null) {
                                                        final int i13 = 4;
                                                        findViewById3.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view3) {
                                                                int i82 = i13;
                                                                e60 e60Var22 = e60Var2;
                                                                u80 u80Var = m2;
                                                                switch (i82) {
                                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case 1:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.e();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.q();
                                                                        break;
                                                                    case 3:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 5:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.r(false);
                                                                        break;
                                                                    case 7:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case 8:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.g();
                                                                        break;
                                                                    case 9:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 10:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.p();
                                                                        break;
                                                                    default:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.h();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    }
                                                }
                                            }
                                            View findViewById14 = inflate2.findViewById(R.id.app_options_backup_apk);
                                            if (findViewById14 != null) {
                                                findViewById14.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i5;
                                                        e60 e60Var22 = e60Var2;
                                                        u80 u80Var = m2;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            findViewById = inflate2.findViewById(R.id.app_options_uninstall);
                                            if (findViewById != null) {
                                            }
                                            findViewById2 = inflate2.findViewById(R.id.app_options_dex2oat);
                                            if (findViewById2 != null) {
                                            }
                                            ((TextView) inflate2.findViewById(R.id.app_options_title)).setText(activity3.getString(R.string.make_choice));
                                            findViewById3 = inflate2.findViewById(R.id.app_options_app_freeze);
                                            if (findViewById3 == null) {
                                            }
                                        }
                                    } else {
                                        new oa0(L, (AppInfo) ww.w2(c), W).x();
                                        break;
                                    }
                                } else {
                                    final e60 e60Var3 = new e60(L, c, W);
                                    View inflate3 = e60Var3.f127a.getLayoutInflater().inflate(R.layout.dialog_app_restore_multiple, (ViewGroup) null);
                                    int i14 = w80.f674a;
                                    Activity activity5 = e60Var3.f127a;
                                    xk1.z(inflate3, "view");
                                    final u80 m3 = nv1.m(activity5, inflate3, true);
                                    View findViewById15 = inflate3.findViewById(R.id.app_install);
                                    if (findViewById15 != null) {
                                        final int i15 = 10;
                                        findViewById15.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view3) {
                                                int i82 = i15;
                                                e60 e60Var22 = e60Var3;
                                                u80 u80Var = m3;
                                                switch (i82) {
                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.f();
                                                        break;
                                                    case 1:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.e();
                                                        break;
                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.q();
                                                        break;
                                                    case 3:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.j();
                                                        break;
                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.o();
                                                        break;
                                                    case 5:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.f();
                                                        break;
                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.r(false);
                                                        break;
                                                    case 7:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.j();
                                                        break;
                                                    case 8:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.g();
                                                        break;
                                                    case 9:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.o();
                                                        break;
                                                    case 10:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.p();
                                                        break;
                                                    default:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.h();
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    View findViewById16 = inflate3.findViewById(R.id.app_delete_backup);
                                    if (findViewById16 != null) {
                                        final int i16 = 11;
                                        findViewById16.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view3) {
                                                int i82 = i16;
                                                e60 e60Var22 = e60Var3;
                                                u80 u80Var = m3;
                                                switch (i82) {
                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.f();
                                                        break;
                                                    case 1:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.e();
                                                        break;
                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.q();
                                                        break;
                                                    case 3:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.j();
                                                        break;
                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.o();
                                                        break;
                                                    case 5:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.f();
                                                        break;
                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.r(false);
                                                        break;
                                                    case 7:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.j();
                                                        break;
                                                    case 8:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.g();
                                                        break;
                                                    case 9:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.o();
                                                        break;
                                                    case 10:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.p();
                                                        break;
                                                    default:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.h();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                            }
                        } else {
                            fq fqVar = Scene.e;
                            nv1.X(R.string.app_selected_none, 0);
                            break;
                        }
                        break;
                    default:
                        fc0 fc0Var2 = in0.f0;
                        xk1.A(in0Var, "this$0");
                        view2.performHapticFeedback(4);
                        ListAdapter adapter2 = in0Var.U().getAdapter();
                        xk1.y(adapter2, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppList");
                        qi qiVar = (qi) adapter2;
                        qiVar.e(((CompoundButton) view2).isChecked());
                        qiVar.notifyDataSetChanged();
                        in0Var.V().setVisibility(qiVar.d() ? 0 : 8);
                        break;
                }
            }
        });
        final int i2 = 1;
        X().setOnClickListener(new View.OnClickListener(this) { // from class: a.cn0
            public final /* synthetic */ in0 d;

            {
                this.d = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:46:0x0151  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x0160  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0181  */
            @Override // android.view.View.OnClickListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void onClick(View view2) {
                View findViewById;
                View findViewById2;
                View findViewById3;
                boolean isExternalStorageManager;
                int i22 = i2;
                final int i3 = 0;
                in0 in0Var = this.d;
                switch (i22) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        fc0 fc0Var = in0.f0;
                        xk1.A(in0Var, "this$0");
                        xm0 L = in0Var.L();
                        ListAdapter adapter = in0Var.U().getAdapter();
                        xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppList");
                        ArrayList c = ((qi) adapter).c();
                        if (!c.isEmpty()) {
                            f4 W = in0Var.W();
                            if (W != null) {
                                final int i4 = 3;
                                final int i5 = 1;
                                if (in0Var.a0 != 3) {
                                    if (c.size() != 1) {
                                        if (in0Var.a0 != 1) {
                                            final e60 e60Var = new e60(L, c, W);
                                            Activity activity = e60Var.f127a;
                                            View inflate = activity.getLayoutInflater().inflate(R.layout.dialog_app_options_system, (ViewGroup) null);
                                            int i6 = w80.f674a;
                                            Activity activity2 = e60Var.f127a;
                                            xk1.z(inflate, "dialogView");
                                            final u80 m = nv1.m(activity2, inflate, true);
                                            View findViewById4 = inflate.findViewById(R.id.app_options_single_only);
                                            if (findViewById4 != null) {
                                                findViewById4.setVisibility(8);
                                            }
                                            View findViewById5 = inflate.findViewById(R.id.app_options_clear);
                                            if (findViewById5 != null) {
                                                final int i7 = 5;
                                                findViewById5.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i7;
                                                        e60 e60Var22 = e60Var;
                                                        u80 u80Var = m;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            View findViewById6 = inflate.findViewById(R.id.app_options_uninstall_user);
                                            if (findViewById6 != null) {
                                                final int i8 = 6;
                                                findViewById6.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i8;
                                                        e60 e60Var22 = e60Var;
                                                        u80 u80Var = m;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            View findViewById7 = inflate.findViewById(R.id.app_options_dex2oat);
                                            if (findViewById7 != null) {
                                                final int i9 = 7;
                                                findViewById7.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i9;
                                                        e60 e60Var22 = e60Var;
                                                        u80 u80Var = m;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            View findViewById8 = inflate.findViewById(R.id.app_options_delete);
                                            if (findViewById8 != null) {
                                                f30 f30Var = f30.f142a;
                                                if (xk1.g(f30.u(), "root")) {
                                                    findViewById8.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view3) {
                                                            int i82 = r3;
                                                            e60 e60Var22 = e60Var;
                                                            u80 u80Var = m;
                                                            switch (i82) {
                                                                case ShellHandlerBase.EVENT_START /* 0 */:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.f();
                                                                    break;
                                                                case 1:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.e();
                                                                    break;
                                                                case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.q();
                                                                    break;
                                                                case 3:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.j();
                                                                    break;
                                                                case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.o();
                                                                    break;
                                                                case 5:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.f();
                                                                    break;
                                                                case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.r(false);
                                                                    break;
                                                                case 7:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.j();
                                                                    break;
                                                                case 8:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.g();
                                                                    break;
                                                                case 9:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.o();
                                                                    break;
                                                                case 10:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.p();
                                                                    break;
                                                                default:
                                                                    xk1.A(u80Var, "$dialog");
                                                                    xk1.A(e60Var22, "this$0");
                                                                    u80Var.a();
                                                                    e60Var22.h();
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                } else {
                                                    i3 = 8;
                                                }
                                                findViewById8.setVisibility(i3);
                                            }
                                            View findViewById9 = inflate.findViewById(R.id.app_options_uninstall);
                                            if (findViewById9 != null) {
                                                findViewById9.setVisibility(8);
                                            }
                                            TextView textView = (TextView) inflate.findViewById(R.id.app_options_title);
                                            if (textView != null) {
                                                textView.setText(activity.getString(R.string.make_choice));
                                            }
                                            View findViewById10 = inflate.findViewById(R.id.app_options_app_freeze);
                                            if (findViewById10 != null) {
                                                final int i10 = 9;
                                                findViewById10.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i10;
                                                        e60 e60Var22 = e60Var;
                                                        u80 u80Var = m;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                                break;
                                            }
                                        } else {
                                            final e60 e60Var2 = new e60(L, c, W);
                                            Activity activity3 = e60Var2.f127a;
                                            View inflate2 = activity3.getLayoutInflater().inflate(R.layout.dialog_app_options_user, (ViewGroup) null);
                                            int i11 = w80.f674a;
                                            Activity activity4 = e60Var2.f127a;
                                            xk1.z(inflate2, "dialogView");
                                            final u80 m2 = nv1.m(activity4, inflate2, true);
                                            View findViewById11 = inflate2.findViewById(R.id.app_options_single_only);
                                            if (findViewById11 != null) {
                                                findViewById11.setVisibility(8);
                                            }
                                            View findViewById12 = inflate2.findViewById(R.id.app_options_clear);
                                            if (findViewById12 != null) {
                                                findViewById12.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i3;
                                                        e60 e60Var22 = e60Var2;
                                                        u80 u80Var = m2;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            if (Build.VERSION.SDK_INT >= 30) {
                                                isExternalStorageManager = Environment.isExternalStorageManager();
                                                if (!isExternalStorageManager) {
                                                    View findViewById13 = inflate2.findViewById(R.id.app_options_backup_apk);
                                                    if (findViewById13 != null) {
                                                        findViewById13.setVisibility(8);
                                                    }
                                                    findViewById = inflate2.findViewById(R.id.app_options_uninstall);
                                                    if (findViewById != null) {
                                                        final int i12 = 2;
                                                        findViewById.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view3) {
                                                                int i82 = i12;
                                                                e60 e60Var22 = e60Var2;
                                                                u80 u80Var = m2;
                                                                switch (i82) {
                                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case 1:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.e();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.q();
                                                                        break;
                                                                    case 3:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 5:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.r(false);
                                                                        break;
                                                                    case 7:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case 8:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.g();
                                                                        break;
                                                                    case 9:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 10:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.p();
                                                                        break;
                                                                    default:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.h();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                    }
                                                    findViewById2 = inflate2.findViewById(R.id.app_options_dex2oat);
                                                    if (findViewById2 != null) {
                                                        findViewById2.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view3) {
                                                                int i82 = i4;
                                                                e60 e60Var22 = e60Var2;
                                                                u80 u80Var = m2;
                                                                switch (i82) {
                                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case 1:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.e();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.q();
                                                                        break;
                                                                    case 3:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 5:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.r(false);
                                                                        break;
                                                                    case 7:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case 8:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.g();
                                                                        break;
                                                                    case 9:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 10:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.p();
                                                                        break;
                                                                    default:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.h();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                    }
                                                    ((TextView) inflate2.findViewById(R.id.app_options_title)).setText(activity3.getString(R.string.make_choice));
                                                    findViewById3 = inflate2.findViewById(R.id.app_options_app_freeze);
                                                    if (findViewById3 == null) {
                                                        final int i13 = 4;
                                                        findViewById3.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view3) {
                                                                int i82 = i13;
                                                                e60 e60Var22 = e60Var2;
                                                                u80 u80Var = m2;
                                                                switch (i82) {
                                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case 1:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.e();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.q();
                                                                        break;
                                                                    case 3:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 5:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.f();
                                                                        break;
                                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.r(false);
                                                                        break;
                                                                    case 7:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.j();
                                                                        break;
                                                                    case 8:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.g();
                                                                        break;
                                                                    case 9:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.o();
                                                                        break;
                                                                    case 10:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.p();
                                                                        break;
                                                                    default:
                                                                        xk1.A(u80Var, "$dialog");
                                                                        xk1.A(e60Var22, "this$0");
                                                                        u80Var.a();
                                                                        e60Var22.h();
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                        break;
                                                    }
                                                }
                                            }
                                            View findViewById14 = inflate2.findViewById(R.id.app_options_backup_apk);
                                            if (findViewById14 != null) {
                                                findViewById14.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view3) {
                                                        int i82 = i5;
                                                        e60 e60Var22 = e60Var2;
                                                        u80 u80Var = m2;
                                                        switch (i82) {
                                                            case ShellHandlerBase.EVENT_START /* 0 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case 1:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.e();
                                                                break;
                                                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.q();
                                                                break;
                                                            case 3:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 5:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.f();
                                                                break;
                                                            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.r(false);
                                                                break;
                                                            case 7:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.j();
                                                                break;
                                                            case 8:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.g();
                                                                break;
                                                            case 9:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.o();
                                                                break;
                                                            case 10:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.p();
                                                                break;
                                                            default:
                                                                xk1.A(u80Var, "$dialog");
                                                                xk1.A(e60Var22, "this$0");
                                                                u80Var.a();
                                                                e60Var22.h();
                                                                break;
                                                        }
                                                    }
                                                });
                                            }
                                            findViewById = inflate2.findViewById(R.id.app_options_uninstall);
                                            if (findViewById != null) {
                                            }
                                            findViewById2 = inflate2.findViewById(R.id.app_options_dex2oat);
                                            if (findViewById2 != null) {
                                            }
                                            ((TextView) inflate2.findViewById(R.id.app_options_title)).setText(activity3.getString(R.string.make_choice));
                                            findViewById3 = inflate2.findViewById(R.id.app_options_app_freeze);
                                            if (findViewById3 == null) {
                                            }
                                        }
                                    } else {
                                        new oa0(L, (AppInfo) ww.w2(c), W).x();
                                        break;
                                    }
                                } else {
                                    final e60 e60Var3 = new e60(L, c, W);
                                    View inflate3 = e60Var3.f127a.getLayoutInflater().inflate(R.layout.dialog_app_restore_multiple, (ViewGroup) null);
                                    int i14 = w80.f674a;
                                    Activity activity5 = e60Var3.f127a;
                                    xk1.z(inflate3, "view");
                                    final u80 m3 = nv1.m(activity5, inflate3, true);
                                    View findViewById15 = inflate3.findViewById(R.id.app_install);
                                    if (findViewById15 != null) {
                                        final int i15 = 10;
                                        findViewById15.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view3) {
                                                int i82 = i15;
                                                e60 e60Var22 = e60Var3;
                                                u80 u80Var = m3;
                                                switch (i82) {
                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.f();
                                                        break;
                                                    case 1:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.e();
                                                        break;
                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.q();
                                                        break;
                                                    case 3:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.j();
                                                        break;
                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.o();
                                                        break;
                                                    case 5:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.f();
                                                        break;
                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.r(false);
                                                        break;
                                                    case 7:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.j();
                                                        break;
                                                    case 8:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.g();
                                                        break;
                                                    case 9:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.o();
                                                        break;
                                                    case 10:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.p();
                                                        break;
                                                    default:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.h();
                                                        break;
                                                }
                                            }
                                        });
                                    }
                                    View findViewById16 = inflate3.findViewById(R.id.app_delete_backup);
                                    if (findViewById16 != null) {
                                        final int i16 = 11;
                                        findViewById16.setOnClickListener(new View.OnClickListener() { // from class: a.q50
                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view3) {
                                                int i82 = i16;
                                                e60 e60Var22 = e60Var3;
                                                u80 u80Var = m3;
                                                switch (i82) {
                                                    case ShellHandlerBase.EVENT_START /* 0 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.f();
                                                        break;
                                                    case 1:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.e();
                                                        break;
                                                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.q();
                                                        break;
                                                    case 3:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.j();
                                                        break;
                                                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.o();
                                                        break;
                                                    case 5:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.f();
                                                        break;
                                                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.r(false);
                                                        break;
                                                    case 7:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.j();
                                                        break;
                                                    case 8:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.g();
                                                        break;
                                                    case 9:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.o();
                                                        break;
                                                    case 10:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.p();
                                                        break;
                                                    default:
                                                        xk1.A(u80Var, "$dialog");
                                                        xk1.A(e60Var22, "this$0");
                                                        u80Var.a();
                                                        e60Var22.h();
                                                        break;
                                                }
                                            }
                                        });
                                        break;
                                    }
                                }
                            }
                        } else {
                            fq fqVar = Scene.e;
                            nv1.X(R.string.app_selected_none, 0);
                            break;
                        }
                        break;
                    default:
                        fc0 fc0Var2 = in0.f0;
                        xk1.A(in0Var, "this$0");
                        view2.performHapticFeedback(4);
                        ListAdapter adapter2 = in0Var.U().getAdapter();
                        xk1.y(adapter2, "null cannot be cast to non-null type com.omarea.ui.apps.AdapterAppList");
                        qi qiVar = (qi) adapter2;
                        qiVar.e(((CompoundButton) view2).isChecked());
                        qiVar.notifyDataSetChanged();
                        in0Var.V().setVisibility(qiVar.d() ? 0 : 8);
                        break;
                }
            }
        });
        f30 f30Var = f30.f142a;
        if (xk1.g(f30.u(), "basic")) {
            ((LinearLayout) this.Y.a(g0[2])).setVisibility(8);
        }
        Y();
    }

    public final ArrayList T() {
        int ordinal = this.d0.ordinal();
        if (ordinal == 1) {
            ArrayList arrayList = this.c0;
            if (arrayList == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                AppInfo appInfo = (AppInfo) obj;
                if (appInfo.enabled.booleanValue()) {
                    Boolean bool = appInfo.suspended;
                    xk1.z(bool, "it.suspended");
                    if (bool.booleanValue()) {
                    }
                }
                arrayList2.add(obj);
            }
            return arrayList2;
        }
        if (ordinal == 2) {
            ArrayList arrayList3 = this.c0;
            if (arrayList3 == null) {
                return null;
            }
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                Boolean bool2 = ((AppInfo) obj2).updated;
                xk1.z(bool2, "it.updated");
                if (bool2.booleanValue()) {
                    arrayList4.add(obj2);
                }
            }
            return arrayList4;
        }
        if (ordinal != 3) {
            return this.c0;
        }
        ArrayList arrayList5 = this.c0;
        if (arrayList5 == null) {
            return null;
        }
        ArrayList arrayList6 = new ArrayList();
        for (Object obj3 : arrayList5) {
            AppInfo appInfo2 = (AppInfo) obj3;
            Boolean bool3 = appInfo2.enabled;
            xk1.z(bool3, "it.enabled");
            if (bool3.booleanValue() && !appInfo2.suspended.booleanValue()) {
                arrayList6.add(obj3);
            }
        }
        return arrayList6;
    }

    public final ListView U() {
        return (ListView) this.W.a(g0[0]);
    }

    public final View V() {
        return this.X.a(g0[1]);
    }

    public final f4 W() {
        xm0 d = d();
        ActivityApplications activityApplications = d instanceof ActivityApplications ? (ActivityApplications) d : null;
        if (activityApplications != null) {
            return activityApplications.j;
        }
        return null;
    }

    public final CheckBox X() {
        return (CheckBox) this.Z.a(g0[3]);
    }

    public final void Y() {
        if (this.v == null || !this.n) {
            return;
        }
        int i = w80.f674a;
        q30.K0(q30.b(za0.b), null, new gn0(nv1.K(L(), null), this, null), 3);
    }

    public final void Z(String str) {
        ArrayList T;
        xk1.A(str, "value");
        if (xk1.g(this.e0, str)) {
            return;
        }
        this.e0 = str;
        View view = this.H;
        ListView listView = view != null ? (ListView) view.findViewById(R.id.app_list) : null;
        if (listView == null || (T = T()) == null) {
            return;
        }
        fq fqVar = Scene.e;
        nv1.M(new yc0(this, T, listView, 28));
    }

    @Override // a.tm0
    public final void s(Bundle bundle) {
        int i;
        String string;
        super.s(bundle);
        Bundle bundle2 = this.i;
        if (bundle2 == null || (string = bundle2.getString("appType")) == null || (i = dl1.E(string)) == 0) {
            i = 1;
        }
        this.a0 = i;
    }

    @Override // a.tm0
    public final View t(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        xk1.A(layoutInflater, "inflater");
        this.b0 = new sp(M(), true);
        return layoutInflater.inflate(R.layout.fragment_app_list, viewGroup, false);
    }
}
