package a;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class u90 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f610a;
    public final Activity b;

    public u90(xm0 xm0Var, int i) {
        this.f610a = i;
        if (i == 1) {
            this.b = xm0Var;
        } else if (i != 2) {
            this.b = xm0Var;
        } else {
            this.b = xm0Var;
        }
    }

    public final void a() {
        switch (this.f610a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                View inflate = this.b.getLayoutInflater().inflate(R.layout.dialog_monitor, (ViewGroup) null);
                int i = w80.f674a;
                Activity activity = this.b;
                xk1.z(inflate, "view");
                u80 m = nv1.m(activity, inflate, true);
                final SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) inflate.findViewById(R.id.monitor_perf);
                Boolean j = rh0.B.j();
                Boolean bool = Boolean.TRUE;
                switchOptionItemView.setChecked(xk1.g(j, bool));
                final int i2 = 0;
                switchOptionItemView.setOnClickListener(new View.OnClickListener() { // from class: a.t90
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = i2;
                        SwitchOptionItemView switchOptionItemView2 = switchOptionItemView;
                        switch (i3) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (!switchOptionItemView2.i) {
                                    Context context = switchOptionItemView2.getContext();
                                    xk1.z(context, "context");
                                    new rh0(context);
                                    rh0.a(true);
                                    break;
                                } else {
                                    Context context2 = switchOptionItemView2.getContext();
                                    xk1.z(context2, "context");
                                    new rh0(context2).b();
                                    break;
                                }
                            case 1:
                                if (!switchOptionItemView2.i) {
                                    Context context3 = switchOptionItemView2.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    break;
                                } else {
                                    Context context4 = switchOptionItemView2.getContext();
                                    xk1.z(context4, "context");
                                    new qh0(context4).b();
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (!switchOptionItemView2.i) {
                                    Context context5 = switchOptionItemView2.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    break;
                                } else {
                                    Context context6 = switchOptionItemView2.getContext();
                                    xk1.z(context6, "context");
                                    new bk0(context6).c.getClass();
                                    Context context7 = switchOptionItemView2.getContext();
                                    xk1.z(context7, "context");
                                    new bk0(context7).b();
                                    break;
                                }
                            case 3:
                                if (!switchOptionItemView2.i) {
                                    Context context8 = switchOptionItemView2.getContext();
                                    xk1.z(context8, "context");
                                    new wi0(context8).b();
                                    break;
                                } else {
                                    Context context9 = switchOptionItemView2.getContext();
                                    xk1.z(context9, "context");
                                    new wi0(context9).i.getClass();
                                    Context context10 = switchOptionItemView2.getContext();
                                    xk1.z(context10, "context");
                                    new wi0(context10).c("", 0);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                if (!switchOptionItemView2.i) {
                                    Context context11 = switchOptionItemView2.getContext();
                                    xk1.z(context11, "context");
                                    new li0(context11);
                                    li0.a(true);
                                    break;
                                } else {
                                    Context context12 = switchOptionItemView2.getContext();
                                    xk1.z(context12, "context");
                                    new li0(context12).b();
                                    break;
                                }
                            case 5:
                                if (!switchOptionItemView2.i) {
                                    Context context13 = switchOptionItemView2.getContext();
                                    xk1.z(context13, "context");
                                    new gi0(context13).b(true);
                                    break;
                                } else {
                                    Context context14 = switchOptionItemView2.getContext();
                                    xk1.z(context14, "context");
                                    new gi0(context14).c();
                                    break;
                                }
                            default:
                                if (!switchOptionItemView2.i) {
                                    Context context15 = switchOptionItemView2.getContext();
                                    xk1.z(context15, "context");
                                    new gk0(context15);
                                    gk0.b();
                                    break;
                                } else {
                                    Context context16 = switchOptionItemView2.getContext();
                                    xk1.z(context16, "context");
                                    new gk0(context16).c();
                                    break;
                                }
                        }
                    }
                });
                final SwitchOptionItemView switchOptionItemView2 = (SwitchOptionItemView) inflate.findViewById(R.id.monitor_perf2);
                switchOptionItemView2.setChecked(xk1.g(qh0.c.j(), bool));
                final char c = 1 == true ? 1 : 0;
                switchOptionItemView2.setOnClickListener(new View.OnClickListener() { // from class: a.t90
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = c;
                        SwitchOptionItemView switchOptionItemView22 = switchOptionItemView2;
                        switch (i3) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (!switchOptionItemView22.i) {
                                    Context context = switchOptionItemView22.getContext();
                                    xk1.z(context, "context");
                                    new rh0(context);
                                    rh0.a(true);
                                    break;
                                } else {
                                    Context context2 = switchOptionItemView22.getContext();
                                    xk1.z(context2, "context");
                                    new rh0(context2).b();
                                    break;
                                }
                            case 1:
                                if (!switchOptionItemView22.i) {
                                    Context context3 = switchOptionItemView22.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    break;
                                } else {
                                    Context context4 = switchOptionItemView22.getContext();
                                    xk1.z(context4, "context");
                                    new qh0(context4).b();
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (!switchOptionItemView22.i) {
                                    Context context5 = switchOptionItemView22.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    break;
                                } else {
                                    Context context6 = switchOptionItemView22.getContext();
                                    xk1.z(context6, "context");
                                    new bk0(context6).c.getClass();
                                    Context context7 = switchOptionItemView22.getContext();
                                    xk1.z(context7, "context");
                                    new bk0(context7).b();
                                    break;
                                }
                            case 3:
                                if (!switchOptionItemView22.i) {
                                    Context context8 = switchOptionItemView22.getContext();
                                    xk1.z(context8, "context");
                                    new wi0(context8).b();
                                    break;
                                } else {
                                    Context context9 = switchOptionItemView22.getContext();
                                    xk1.z(context9, "context");
                                    new wi0(context9).i.getClass();
                                    Context context10 = switchOptionItemView22.getContext();
                                    xk1.z(context10, "context");
                                    new wi0(context10).c("", 0);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                if (!switchOptionItemView22.i) {
                                    Context context11 = switchOptionItemView22.getContext();
                                    xk1.z(context11, "context");
                                    new li0(context11);
                                    li0.a(true);
                                    break;
                                } else {
                                    Context context12 = switchOptionItemView22.getContext();
                                    xk1.z(context12, "context");
                                    new li0(context12).b();
                                    break;
                                }
                            case 5:
                                if (!switchOptionItemView22.i) {
                                    Context context13 = switchOptionItemView22.getContext();
                                    xk1.z(context13, "context");
                                    new gi0(context13).b(true);
                                    break;
                                } else {
                                    Context context14 = switchOptionItemView22.getContext();
                                    xk1.z(context14, "context");
                                    new gi0(context14).c();
                                    break;
                                }
                            default:
                                if (!switchOptionItemView22.i) {
                                    Context context15 = switchOptionItemView22.getContext();
                                    xk1.z(context15, "context");
                                    new gk0(context15);
                                    gk0.b();
                                    break;
                                } else {
                                    Context context16 = switchOptionItemView22.getContext();
                                    xk1.z(context16, "context");
                                    new gk0(context16).c();
                                    break;
                                }
                        }
                    }
                });
                TextView descView = switchOptionItemView2.getDescView();
                String string = this.b.getString(R.string.monitor_customize);
                xk1.z(string, "context.getString(R.string.monitor_customize)");
                xk1.a(descView, string, new wf1(25, this));
                final SwitchOptionItemView switchOptionItemView3 = (SwitchOptionItemView) inflate.findViewById(R.id.monitor_proc);
                switchOptionItemView3.setChecked(bk0.g.h());
                final int i3 = 2;
                switchOptionItemView3.setOnClickListener(new View.OnClickListener() { // from class: a.t90
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32 = i3;
                        SwitchOptionItemView switchOptionItemView22 = switchOptionItemView3;
                        switch (i32) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (!switchOptionItemView22.i) {
                                    Context context = switchOptionItemView22.getContext();
                                    xk1.z(context, "context");
                                    new rh0(context);
                                    rh0.a(true);
                                    break;
                                } else {
                                    Context context2 = switchOptionItemView22.getContext();
                                    xk1.z(context2, "context");
                                    new rh0(context2).b();
                                    break;
                                }
                            case 1:
                                if (!switchOptionItemView22.i) {
                                    Context context3 = switchOptionItemView22.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    break;
                                } else {
                                    Context context4 = switchOptionItemView22.getContext();
                                    xk1.z(context4, "context");
                                    new qh0(context4).b();
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (!switchOptionItemView22.i) {
                                    Context context5 = switchOptionItemView22.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    break;
                                } else {
                                    Context context6 = switchOptionItemView22.getContext();
                                    xk1.z(context6, "context");
                                    new bk0(context6).c.getClass();
                                    Context context7 = switchOptionItemView22.getContext();
                                    xk1.z(context7, "context");
                                    new bk0(context7).b();
                                    break;
                                }
                            case 3:
                                if (!switchOptionItemView22.i) {
                                    Context context8 = switchOptionItemView22.getContext();
                                    xk1.z(context8, "context");
                                    new wi0(context8).b();
                                    break;
                                } else {
                                    Context context9 = switchOptionItemView22.getContext();
                                    xk1.z(context9, "context");
                                    new wi0(context9).i.getClass();
                                    Context context10 = switchOptionItemView22.getContext();
                                    xk1.z(context10, "context");
                                    new wi0(context10).c("", 0);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                if (!switchOptionItemView22.i) {
                                    Context context11 = switchOptionItemView22.getContext();
                                    xk1.z(context11, "context");
                                    new li0(context11);
                                    li0.a(true);
                                    break;
                                } else {
                                    Context context12 = switchOptionItemView22.getContext();
                                    xk1.z(context12, "context");
                                    new li0(context12).b();
                                    break;
                                }
                            case 5:
                                if (!switchOptionItemView22.i) {
                                    Context context13 = switchOptionItemView22.getContext();
                                    xk1.z(context13, "context");
                                    new gi0(context13).b(true);
                                    break;
                                } else {
                                    Context context14 = switchOptionItemView22.getContext();
                                    xk1.z(context14, "context");
                                    new gi0(context14).c();
                                    break;
                                }
                            default:
                                if (!switchOptionItemView22.i) {
                                    Context context15 = switchOptionItemView22.getContext();
                                    xk1.z(context15, "context");
                                    new gk0(context15);
                                    gk0.b();
                                    break;
                                } else {
                                    Context context16 = switchOptionItemView22.getContext();
                                    xk1.z(context16, "context");
                                    new gk0(context16).c();
                                    break;
                                }
                        }
                    }
                });
                final SwitchOptionItemView switchOptionItemView4 = (SwitchOptionItemView) inflate.findViewById(R.id.monitor_threads);
                switchOptionItemView4.setChecked(wi0.v.h());
                final int i4 = 3;
                switchOptionItemView4.setOnClickListener(new View.OnClickListener() { // from class: a.t90
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32 = i4;
                        SwitchOptionItemView switchOptionItemView22 = switchOptionItemView4;
                        switch (i32) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (!switchOptionItemView22.i) {
                                    Context context = switchOptionItemView22.getContext();
                                    xk1.z(context, "context");
                                    new rh0(context);
                                    rh0.a(true);
                                    break;
                                } else {
                                    Context context2 = switchOptionItemView22.getContext();
                                    xk1.z(context2, "context");
                                    new rh0(context2).b();
                                    break;
                                }
                            case 1:
                                if (!switchOptionItemView22.i) {
                                    Context context3 = switchOptionItemView22.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    break;
                                } else {
                                    Context context4 = switchOptionItemView22.getContext();
                                    xk1.z(context4, "context");
                                    new qh0(context4).b();
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (!switchOptionItemView22.i) {
                                    Context context5 = switchOptionItemView22.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    break;
                                } else {
                                    Context context6 = switchOptionItemView22.getContext();
                                    xk1.z(context6, "context");
                                    new bk0(context6).c.getClass();
                                    Context context7 = switchOptionItemView22.getContext();
                                    xk1.z(context7, "context");
                                    new bk0(context7).b();
                                    break;
                                }
                            case 3:
                                if (!switchOptionItemView22.i) {
                                    Context context8 = switchOptionItemView22.getContext();
                                    xk1.z(context8, "context");
                                    new wi0(context8).b();
                                    break;
                                } else {
                                    Context context9 = switchOptionItemView22.getContext();
                                    xk1.z(context9, "context");
                                    new wi0(context9).i.getClass();
                                    Context context10 = switchOptionItemView22.getContext();
                                    xk1.z(context10, "context");
                                    new wi0(context10).c("", 0);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                if (!switchOptionItemView22.i) {
                                    Context context11 = switchOptionItemView22.getContext();
                                    xk1.z(context11, "context");
                                    new li0(context11);
                                    li0.a(true);
                                    break;
                                } else {
                                    Context context12 = switchOptionItemView22.getContext();
                                    xk1.z(context12, "context");
                                    new li0(context12).b();
                                    break;
                                }
                            case 5:
                                if (!switchOptionItemView22.i) {
                                    Context context13 = switchOptionItemView22.getContext();
                                    xk1.z(context13, "context");
                                    new gi0(context13).b(true);
                                    break;
                                } else {
                                    Context context14 = switchOptionItemView22.getContext();
                                    xk1.z(context14, "context");
                                    new gi0(context14).c();
                                    break;
                                }
                            default:
                                if (!switchOptionItemView22.i) {
                                    Context context15 = switchOptionItemView22.getContext();
                                    xk1.z(context15, "context");
                                    new gk0(context15);
                                    gk0.b();
                                    break;
                                } else {
                                    Context context16 = switchOptionItemView22.getContext();
                                    xk1.z(context16, "context");
                                    new gk0(context16).c();
                                    break;
                                }
                        }
                    }
                });
                final SwitchOptionItemView switchOptionItemView5 = (SwitchOptionItemView) inflate.findViewById(R.id.monitor_game);
                switchOptionItemView5.setChecked(xk1.g(li0.z.g(), bool));
                final int i5 = 4;
                switchOptionItemView5.setOnClickListener(new View.OnClickListener() { // from class: a.t90
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32 = i5;
                        SwitchOptionItemView switchOptionItemView22 = switchOptionItemView5;
                        switch (i32) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (!switchOptionItemView22.i) {
                                    Context context = switchOptionItemView22.getContext();
                                    xk1.z(context, "context");
                                    new rh0(context);
                                    rh0.a(true);
                                    break;
                                } else {
                                    Context context2 = switchOptionItemView22.getContext();
                                    xk1.z(context2, "context");
                                    new rh0(context2).b();
                                    break;
                                }
                            case 1:
                                if (!switchOptionItemView22.i) {
                                    Context context3 = switchOptionItemView22.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    break;
                                } else {
                                    Context context4 = switchOptionItemView22.getContext();
                                    xk1.z(context4, "context");
                                    new qh0(context4).b();
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (!switchOptionItemView22.i) {
                                    Context context5 = switchOptionItemView22.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    break;
                                } else {
                                    Context context6 = switchOptionItemView22.getContext();
                                    xk1.z(context6, "context");
                                    new bk0(context6).c.getClass();
                                    Context context7 = switchOptionItemView22.getContext();
                                    xk1.z(context7, "context");
                                    new bk0(context7).b();
                                    break;
                                }
                            case 3:
                                if (!switchOptionItemView22.i) {
                                    Context context8 = switchOptionItemView22.getContext();
                                    xk1.z(context8, "context");
                                    new wi0(context8).b();
                                    break;
                                } else {
                                    Context context9 = switchOptionItemView22.getContext();
                                    xk1.z(context9, "context");
                                    new wi0(context9).i.getClass();
                                    Context context10 = switchOptionItemView22.getContext();
                                    xk1.z(context10, "context");
                                    new wi0(context10).c("", 0);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                if (!switchOptionItemView22.i) {
                                    Context context11 = switchOptionItemView22.getContext();
                                    xk1.z(context11, "context");
                                    new li0(context11);
                                    li0.a(true);
                                    break;
                                } else {
                                    Context context12 = switchOptionItemView22.getContext();
                                    xk1.z(context12, "context");
                                    new li0(context12).b();
                                    break;
                                }
                            case 5:
                                if (!switchOptionItemView22.i) {
                                    Context context13 = switchOptionItemView22.getContext();
                                    xk1.z(context13, "context");
                                    new gi0(context13).b(true);
                                    break;
                                } else {
                                    Context context14 = switchOptionItemView22.getContext();
                                    xk1.z(context14, "context");
                                    new gi0(context14).c();
                                    break;
                                }
                            default:
                                if (!switchOptionItemView22.i) {
                                    Context context15 = switchOptionItemView22.getContext();
                                    xk1.z(context15, "context");
                                    new gk0(context15);
                                    gk0.b();
                                    break;
                                } else {
                                    Context context16 = switchOptionItemView22.getContext();
                                    xk1.z(context16, "context");
                                    new gk0(context16).c();
                                    break;
                                }
                        }
                    }
                });
                final SwitchOptionItemView switchOptionItemView6 = (SwitchOptionItemView) inflate.findViewById(R.id.monitor_watch);
                switchOptionItemView6.setChecked(xk1.g(gi0.z.g(), bool));
                final int i6 = 5;
                switchOptionItemView6.setOnClickListener(new View.OnClickListener() { // from class: a.t90
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32 = i6;
                        SwitchOptionItemView switchOptionItemView22 = switchOptionItemView6;
                        switch (i32) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (!switchOptionItemView22.i) {
                                    Context context = switchOptionItemView22.getContext();
                                    xk1.z(context, "context");
                                    new rh0(context);
                                    rh0.a(true);
                                    break;
                                } else {
                                    Context context2 = switchOptionItemView22.getContext();
                                    xk1.z(context2, "context");
                                    new rh0(context2).b();
                                    break;
                                }
                            case 1:
                                if (!switchOptionItemView22.i) {
                                    Context context3 = switchOptionItemView22.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    break;
                                } else {
                                    Context context4 = switchOptionItemView22.getContext();
                                    xk1.z(context4, "context");
                                    new qh0(context4).b();
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (!switchOptionItemView22.i) {
                                    Context context5 = switchOptionItemView22.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    break;
                                } else {
                                    Context context6 = switchOptionItemView22.getContext();
                                    xk1.z(context6, "context");
                                    new bk0(context6).c.getClass();
                                    Context context7 = switchOptionItemView22.getContext();
                                    xk1.z(context7, "context");
                                    new bk0(context7).b();
                                    break;
                                }
                            case 3:
                                if (!switchOptionItemView22.i) {
                                    Context context8 = switchOptionItemView22.getContext();
                                    xk1.z(context8, "context");
                                    new wi0(context8).b();
                                    break;
                                } else {
                                    Context context9 = switchOptionItemView22.getContext();
                                    xk1.z(context9, "context");
                                    new wi0(context9).i.getClass();
                                    Context context10 = switchOptionItemView22.getContext();
                                    xk1.z(context10, "context");
                                    new wi0(context10).c("", 0);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                if (!switchOptionItemView22.i) {
                                    Context context11 = switchOptionItemView22.getContext();
                                    xk1.z(context11, "context");
                                    new li0(context11);
                                    li0.a(true);
                                    break;
                                } else {
                                    Context context12 = switchOptionItemView22.getContext();
                                    xk1.z(context12, "context");
                                    new li0(context12).b();
                                    break;
                                }
                            case 5:
                                if (!switchOptionItemView22.i) {
                                    Context context13 = switchOptionItemView22.getContext();
                                    xk1.z(context13, "context");
                                    new gi0(context13).b(true);
                                    break;
                                } else {
                                    Context context14 = switchOptionItemView22.getContext();
                                    xk1.z(context14, "context");
                                    new gi0(context14).c();
                                    break;
                                }
                            default:
                                if (!switchOptionItemView22.i) {
                                    Context context15 = switchOptionItemView22.getContext();
                                    xk1.z(context15, "context");
                                    new gk0(context15);
                                    gk0.b();
                                    break;
                                } else {
                                    Context context16 = switchOptionItemView22.getContext();
                                    xk1.z(context16, "context");
                                    new gk0(context16).c();
                                    break;
                                }
                        }
                    }
                });
                final SwitchOptionItemView switchOptionItemView7 = (SwitchOptionItemView) inflate.findViewById(R.id.monitor_temperature);
                switchOptionItemView7.setChecked(xk1.g(gk0.f.g(), bool));
                final int i7 = 6;
                switchOptionItemView7.setOnClickListener(new View.OnClickListener() { // from class: a.t90
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i32 = i7;
                        SwitchOptionItemView switchOptionItemView22 = switchOptionItemView7;
                        switch (i32) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (!switchOptionItemView22.i) {
                                    Context context = switchOptionItemView22.getContext();
                                    xk1.z(context, "context");
                                    new rh0(context);
                                    rh0.a(true);
                                    break;
                                } else {
                                    Context context2 = switchOptionItemView22.getContext();
                                    xk1.z(context2, "context");
                                    new rh0(context2).b();
                                    break;
                                }
                            case 1:
                                if (!switchOptionItemView22.i) {
                                    Context context3 = switchOptionItemView22.getContext();
                                    xk1.z(context3, "context");
                                    new qh0(context3);
                                    qh0.a(true);
                                    break;
                                } else {
                                    Context context4 = switchOptionItemView22.getContext();
                                    xk1.z(context4, "context");
                                    new qh0(context4).b();
                                    break;
                                }
                            case ShellHandlerBase.EVENT_REDE /* 2 */:
                                if (!switchOptionItemView22.i) {
                                    Context context5 = switchOptionItemView22.getContext();
                                    xk1.z(context5, "context");
                                    new bk0(context5).a(true);
                                    break;
                                } else {
                                    Context context6 = switchOptionItemView22.getContext();
                                    xk1.z(context6, "context");
                                    new bk0(context6).c.getClass();
                                    Context context7 = switchOptionItemView22.getContext();
                                    xk1.z(context7, "context");
                                    new bk0(context7).b();
                                    break;
                                }
                            case 3:
                                if (!switchOptionItemView22.i) {
                                    Context context8 = switchOptionItemView22.getContext();
                                    xk1.z(context8, "context");
                                    new wi0(context8).b();
                                    break;
                                } else {
                                    Context context9 = switchOptionItemView22.getContext();
                                    xk1.z(context9, "context");
                                    new wi0(context9).i.getClass();
                                    Context context10 = switchOptionItemView22.getContext();
                                    xk1.z(context10, "context");
                                    new wi0(context10).c("", 0);
                                    break;
                                }
                            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                                if (!switchOptionItemView22.i) {
                                    Context context11 = switchOptionItemView22.getContext();
                                    xk1.z(context11, "context");
                                    new li0(context11);
                                    li0.a(true);
                                    break;
                                } else {
                                    Context context12 = switchOptionItemView22.getContext();
                                    xk1.z(context12, "context");
                                    new li0(context12).b();
                                    break;
                                }
                            case 5:
                                if (!switchOptionItemView22.i) {
                                    Context context13 = switchOptionItemView22.getContext();
                                    xk1.z(context13, "context");
                                    new gi0(context13).b(true);
                                    break;
                                } else {
                                    Context context14 = switchOptionItemView22.getContext();
                                    xk1.z(context14, "context");
                                    new gi0(context14).c();
                                    break;
                                }
                            default:
                                if (!switchOptionItemView22.i) {
                                    Context context15 = switchOptionItemView22.getContext();
                                    xk1.z(context15, "context");
                                    new gk0(context15);
                                    gk0.b();
                                    break;
                                } else {
                                    Context context16 = switchOptionItemView22.getContext();
                                    xk1.z(context16, "context");
                                    new gk0(context16).c();
                                    break;
                                }
                        }
                    }
                });
                inflate.findViewById(R.id.btn_cancel).setOnClickListener(new p80(m, 22));
                break;
            default:
                ql qlVar = new ql(this.b, 17);
                qlVar.c(new zb(this, 14, qlVar));
                break;
        }
    }
}
