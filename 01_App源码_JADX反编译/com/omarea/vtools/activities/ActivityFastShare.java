package com.omarea.vtools.activities;

import a.al0;
import a.bk;
import a.dl1;
import a.ex0;
import a.f30;
import a.fc0;
import a.fd1;
import a.fq;
import a.gu1;
import a.i7;
import a.ix;
import a.k20;
import a.kx;
import a.kz;
import a.m00;
import a.mj1;
import a.mz;
import a.n7;
import a.nv1;
import a.p5;
import a.p50;
import a.p7;
import a.q30;
import a.q7;
import a.sl1;
import a.sq;
import a.sw0;
import a.tf0;
import a.u7;
import a.uf0;
import a.ur1;
import a.v80;
import a.va1;
import a.vf0;
import a.vz;
import a.w80;
import a.wf0;
import a.wf1;
import a.wh;
import a.wr0;
import a.ww;
import a.x7;
import a.xk1;
import a.y7;
import a.yl1;
import a.ym1;
import a.za0;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.omarea.Scene;
import com.omarea.common.ui.SelectView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.ui.BlurViewLinearLayout;
import com.omarea.ui.UMExpandLayout;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityFastShare;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class ActivityFastShare extends p5 implements View.OnClickListener, al0 {
    public static final /* synthetic */ ex0[] P;
    public String D;
    public final ArrayList F;
    public final List G;
    public boolean H;
    public final int I;
    public wr0 J;
    public final ym1 K;
    public sl1 L;
    public sl1 M;
    public v80 N;
    public boolean O;
    public final gu1 d = xk1.o(this, R.id.pull_key);
    public final gu1 e = xk1.o(this, R.id.pull_settings);
    public final gu1 f = xk1.o(this, R.id.pull_settings_expand);
    public final gu1 g = xk1.o(this, R.id.pull_transport);
    public final gu1 h = xk1.o(this, R.id.share_app);
    public final gu1 i = xk1.o(this, R.id.share_game);
    public final gu1 j = xk1.o(this, R.id.share_folder);
    public final gu1 k = xk1.o(this, R.id.share_pull);
    public final gu1 l = xk1.o(this, R.id.share_status_card);
    public final gu1 m = xk1.o(this, R.id.share_status_type);
    public final gu1 n = xk1.o(this, R.id.share_status_summary);
    public final gu1 o = xk1.o(this, R.id.share_status_detail);
    public final gu1 p = xk1.o(this, R.id.share_status_error);
    public final gu1 q = xk1.o(this, R.id.share_status_phase);
    public final gu1 r = xk1.o(this, R.id.share_status_progress);
    public final gu1 s = xk1.o(this, R.id.share_status_stop);
    public final gu1 t = xk1.o(this, R.id.share_settings);
    public final gu1 u = xk1.o(this, R.id.share_settings_expand);
    public final gu1 v = xk1.o(this, R.id.top_bar);
    public final gu1 w = xk1.o(this, R.id.share_band);
    public final gu1 x = xk1.o(this, R.id.share_bandwidth);
    public final gu1 y = xk1.o(this, R.id.share_desktop);
    public final gu1 z = xk1.o(this, R.id.share_key);
    public final gu1 A = xk1.o(this, R.id.share_key_config);
    public final gu1 B = xk1.o(this, R.id.share_transport);
    public final gu1 C = xk1.o(this, R.id.share_wpa3);
    public final List E = xk1.E0(new mj1("2.4GHz", "2"), new mj1("5GHz", "5"));

    static {
        va1 va1Var = new va1(ActivityFastShare.class, "pull_key", "getPull_key()Landroid/widget/TextView;");
        fd1.f150a.getClass();
        P = new ex0[]{va1Var, new va1(ActivityFastShare.class, "pull_settings", "getPull_settings()Landroid/widget/ImageView;"), new va1(ActivityFastShare.class, "pull_settings_expand", "getPull_settings_expand()Lcom/omarea/ui/UMExpandLayout;"), new va1(ActivityFastShare.class, "pull_transport", "getPull_transport()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityFastShare.class, "share_app", "getShare_app()Landroid/widget/ImageView;"), new va1(ActivityFastShare.class, "share_game", "getShare_game()Landroid/widget/ImageView;"), new va1(ActivityFastShare.class, "share_folder", "getShare_folder()Landroid/widget/ImageView;"), new va1(ActivityFastShare.class, "share_pull", "getShare_pull()Landroid/widget/ImageView;"), new va1(ActivityFastShare.class, "share_status_card", "getShare_status_card()Lcom/omarea/ui/BlurViewLinearLayout;"), new va1(ActivityFastShare.class, "share_status_type", "getShare_status_type()Landroid/widget/TextView;"), new va1(ActivityFastShare.class, "share_status_summary", "getShare_status_summary()Landroid/widget/TextView;"), new va1(ActivityFastShare.class, "share_status_detail", "getShare_status_detail()Landroid/widget/TextView;"), new va1(ActivityFastShare.class, "share_status_error", "getShare_status_error()Landroid/widget/TextView;"), new va1(ActivityFastShare.class, "share_status_phase", "getShare_status_phase()Landroid/widget/TextView;"), new va1(ActivityFastShare.class, "share_status_progress", "getShare_status_progress()Landroid/widget/ProgressBar;"), new va1(ActivityFastShare.class, "share_status_stop", "getShare_status_stop()Landroid/widget/TextView;"), new va1(ActivityFastShare.class, "share_settings", "getShare_settings()Landroid/widget/ImageView;"), new va1(ActivityFastShare.class, "share_settings_expand", "getShare_settings_expand()Lcom/omarea/ui/UMExpandLayout;"), new va1(ActivityFastShare.class, "top_bar", "getTop_bar()Landroid/widget/LinearLayout;"), new va1(ActivityFastShare.class, "share_band", "getShare_band()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityFastShare.class, "share_bandwidth", "getShare_bandwidth()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityFastShare.class, "share_desktop", "getShare_desktop()Landroid/widget/ImageView;"), new va1(ActivityFastShare.class, "share_key", "getShare_key()Landroid/widget/TextView;"), new va1(ActivityFastShare.class, "share_key_config", "getShare_key_config()Landroid/widget/ImageView;"), new va1(ActivityFastShare.class, "share_transport", "getShare_transport()Lcom/omarea/common/ui/SelectView;"), new va1(ActivityFastShare.class, "share_wpa3", "getShare_wpa3()Landroid/widget/Switch;")};
    }

    public ActivityFastShare() {
        ArrayList h = xk1.h(new mj1("Auto", "0"), new mj1("20MHz", "20"), new mj1("40MHz", "40"), new mj1("80MHz", "80"));
        if (Build.VERSION.SDK_INT >= 31 && sq.Z1(new String[]{"art", "canoe", "sun", "pineapple", "kalama", "cape", "taro", "mt6991", "mt6993", "mt6995"}, mz.w())) {
            h.add(new mj1("160MHz", "160"));
        }
        this.F = h;
        this.G = xk1.E0(new mj1("Direct", "direct"), new mj1("LAN", "lan"));
        this.I = 65401;
        this.K = new ym1(new wf1(18, this));
    }

    public static final void p(ActivityFastShare activityFastShare, List list) {
        Integer Z1;
        Integer Z12;
        activityFastShare.E();
        activityFastShare.B(true);
        ex0[] ex0VarArr = P;
        String value = ((SelectView) activityFastShare.w.a(ex0VarArr[19])).getValue();
        int intValue = (value == null || (Z12 = yl1.Z1(value)) == null) ? 5 : Z12.intValue();
        String value2 = ((SelectView) activityFastShare.x.a(ex0VarArr[20])).getValue();
        int intValue2 = (value2 == null || (Z1 = yl1.Z1(value2)) == null) ? 80 : Z1.intValue();
        ArrayList arrayList = new ArrayList(sq.Y1(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((wh) it.next()).getPackageName());
        }
        activityFastShare.L = q30.K0(q30.b(za0.b), null, new i7(activityFastShare, arrayList, intValue, intValue2, null), 3);
    }

    public static final void q(ActivityFastShare activityFastShare, k20 k20Var, boolean z) {
        activityFastShare.getClass();
        q30.K0(q30.b(za0.b), null, new n7(2, null), 3);
        bk bkVar = new bk(activityFastShare);
        ArrayList arrayList = (ArrayList) activityFastShare.K.a();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (xk1.g(bkVar.c(((AppInfo) obj).getPackageName()), Boolean.valueOf(z))) {
                arrayList2.add(obj);
            }
        }
        new p50(activityFastShare.getThemeMode().f553a, new ArrayList(ww.L2(arrayList2, new vz(22))), true, new kx(k20Var, 2, activityFastShare)).W(activityFastShare.getSupportFragmentManager(), "EasyShareApp");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object r(ActivityFastShare activityFastShare, kz kzVar) {
        y7 y7Var;
        m00 m00Var;
        int i;
        Object L;
        activityFastShare.getClass();
        if (kzVar instanceof y7) {
            y7Var = (y7) kzVar;
            int i2 = y7Var.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y7Var.h = i2 - Integer.MIN_VALUE;
                Object obj = y7Var.f;
                m00Var = m00.c;
                i = y7Var.h;
                ur1 ur1Var = ur1.f627a;
                if (i != 0) {
                    xk1.B1(obj);
                    activityFastShare.E();
                    y7Var.h = 1;
                    if (f30.L(f30.f142a, "share-stop", "", null, y7Var, 12) == m00Var) {
                        return m00Var;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        xk1.B1(obj);
                        return ur1Var;
                    }
                    xk1.B1(obj);
                }
                y7Var.h = 2;
                L = f30.L(f30.f142a, "pull-stop", "", null, y7Var, 12);
                if (L != m00Var) {
                    L = ur1Var;
                }
                if (L == m00Var) {
                    return m00Var;
                }
                return ur1Var;
            }
        }
        y7Var = new y7(activityFastShare, kzVar);
        Object obj2 = y7Var.f;
        m00Var = m00.c;
        i = y7Var.h;
        ur1 ur1Var2 = ur1.f627a;
        if (i != 0) {
        }
        y7Var.h = 2;
        L = f30.L(f30.f142a, "pull-stop", "", null, y7Var, 12);
        if (L != m00Var) {
        }
        if (L == m00Var) {
        }
        return ur1Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s(ActivityFastShare activityFastShare, vf0 vf0Var) {
        int i;
        uf0 uf0Var;
        uf0 uf0Var2;
        gu1 gu1Var;
        gu1 gu1Var2;
        uf0 uf0Var3;
        sl1 sl1Var;
        String string;
        activityFastShare.getClass();
        ex0[] ex0VarArr = P;
        ((BlurViewLinearLayout) activityFastShare.l.a(ex0VarArr[8])).setVisibility(0);
        TextView textView = (TextView) activityFastShare.m.a(ex0VarArr[9]);
        int ordinal = vf0Var.f645a.ordinal();
        if (ordinal == 1) {
            textView.setBackgroundResource(R.drawable.powercfg_powersave);
            textView.setText(activityFastShare.getString(R.string.fs_mode_share));
        } else {
            if (ordinal != 2) {
                i = 8;
                textView.setVisibility(i);
                uf0Var = uf0.h;
                uf0Var2 = uf0.g;
                gu1Var = activityFastShare.o;
                gu1Var2 = activityFastShare.n;
                uf0Var3 = vf0Var.d;
                if (uf0Var3 != uf0Var || uf0Var3 == uf0Var2 || uf0Var3 == uf0.d) {
                    sl1Var = activityFastShare.M;
                    if (sl1Var != null) {
                        q30.k(sl1Var);
                    }
                    activityFastShare.M = null;
                    activityFastShare.y().setVisibility(0);
                    activityFastShare.x().setVisibility(8);
                    if (uf0Var3 != uf0Var2) {
                        activityFastShare.v().setText(activityFastShare.getString(R.string.fs_finished));
                        activityFastShare.u().setVisibility(8);
                    } else {
                        int ordinal2 = vf0Var.e.ordinal();
                        if (ordinal2 == 1) {
                            activityFastShare.v().setText(activityFastShare.getString(R.string.fs_finished));
                            activityFastShare.u().setVisibility(8);
                        } else if (ordinal2 == 2) {
                            activityFastShare.v().setText(activityFastShare.getString(R.string.fs_canceled));
                            activityFastShare.u().setVisibility(8);
                        } else if (ordinal2 != 3) {
                            activityFastShare.v().setText(activityFastShare.getString(R.string.fs_ended));
                            activityFastShare.u().setVisibility(8);
                        } else {
                            activityFastShare.v().setText(activityFastShare.getString(R.string.fs_failed));
                            String str = vf0Var.f;
                            if (str.length() > 0) {
                                activityFastShare.u().setText(str);
                                activityFastShare.u().setVisibility(0);
                            } else {
                                activityFastShare.u().setVisibility(8);
                            }
                        }
                    }
                    activityFastShare.w().setIndeterminate(false);
                    activityFastShare.w().setProgress((int) (vf0Var.a() * 1000));
                    ((TextView) gu1Var2.a(ex0VarArr[10])).setText(activityFastShare.D(vf0Var));
                    ((TextView) gu1Var.a(ex0VarArr[11])).setText(activityFastShare.C(vf0Var));
                }
                activityFastShare.y().setVisibility(8);
                activityFastShare.x().setVisibility(0);
                activityFastShare.u().setVisibility(8);
                TextView v = activityFastShare.v();
                int ordinal3 = uf0Var3.ordinal();
                tf0 tf0Var = tf0.e;
                tf0 tf0Var2 = vf0Var.f645a;
                switch (ordinal3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        string = activityFastShare.getString(R.string.fs_phase_idle);
                        xk1.z(string, "getString(R.string.fs_phase_idle)");
                        break;
                    case 1:
                        string = activityFastShare.getString(tf0Var2 == tf0Var ? R.string.fs_phase_connecting : R.string.fs_phase_scanning);
                        xk1.z(string, "if (status.mode == FastS…string.fs_phase_scanning)");
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        string = activityFastShare.getString(R.string.fs_phase_starting_ap);
                        xk1.z(string, "getString(R.string.fs_phase_starting_ap)");
                        break;
                    case 3:
                        string = activityFastShare.getString(R.string.fs_phase_standby);
                        xk1.z(string, "getString(R.string.fs_phase_standby)");
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        string = activityFastShare.getString(R.string.fs_phase_confirming);
                        xk1.z(string, "getString(R.string.fs_phase_confirming)");
                        break;
                    case 5:
                        string = activityFastShare.getString(R.string.fs_phase_verifying);
                        xk1.z(string, "getString(R.string.fs_phase_verifying)");
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        string = activityFastShare.getString(tf0Var2 == tf0Var ? R.string.fs_phase_receiving : R.string.fs_phase_sending);
                        xk1.z(string, "if (status.mode == FastS….string.fs_phase_sending)");
                        break;
                    case 7:
                        string = activityFastShare.getString(R.string.fs_phase_installing);
                        xk1.z(string, "getString(R.string.fs_phase_installing)");
                        break;
                    default:
                        string = activityFastShare.getString(R.string.fs_phase_processing);
                        xk1.z(string, "getString(R.string.fs_phase_processing)");
                        break;
                }
                v.setText(string);
                if (vf0Var.g > 0) {
                    activityFastShare.w().setIndeterminate(false);
                    activityFastShare.w().setProgress((int) (vf0Var.a() * 1000));
                } else {
                    activityFastShare.w().setIndeterminate(true);
                }
                ((TextView) gu1Var2.a(ex0VarArr[10])).setText(activityFastShare.D(vf0Var));
                ((TextView) gu1Var.a(ex0VarArr[11])).setText(activityFastShare.C(vf0Var));
                if (uf0Var3 != uf0.e || activityFastShare.O) {
                    return;
                }
                activityFastShare.O = true;
                q30.K0(q30.b(za0.b), null, new u7(activityFastShare, null), 3);
                return;
            }
            textView.setBackgroundResource(R.drawable.powercfg_balance);
            textView.setText(activityFastShare.getString(R.string.fs_mode_pull));
        }
        i = 0;
        textView.setVisibility(i);
        uf0Var = uf0.h;
        uf0Var2 = uf0.g;
        gu1Var = activityFastShare.o;
        gu1Var2 = activityFastShare.n;
        uf0Var3 = vf0Var.d;
        if (uf0Var3 != uf0Var) {
        }
        sl1Var = activityFastShare.M;
        if (sl1Var != null) {
        }
        activityFastShare.M = null;
        activityFastShare.y().setVisibility(0);
        activityFastShare.x().setVisibility(8);
        if (uf0Var3 != uf0Var2) {
        }
        activityFastShare.w().setIndeterminate(false);
        activityFastShare.w().setProgress((int) (vf0Var.a() * 1000));
        ((TextView) gu1Var2.a(ex0VarArr[10])).setText(activityFastShare.D(vf0Var));
        ((TextView) gu1Var.a(ex0VarArr[11])).setText(activityFastShare.C(vf0Var));
    }

    public static String t(long j) {
        if (j < 1024) {
            return j + " B";
        }
        String[] strArr = {"KB", "MB", "GB", "TB"};
        double d = j;
        int i = -1;
        do {
            d /= 1024;
            i++;
            if (d < 1024.0d) {
                break;
            }
        } while (i < 3);
        return dl1.m(new Object[]{Double.valueOf(d), strArr[i]}, 2, "%.1f %s", "format(format, *args)");
    }

    public final void A(wr0 wr0Var, boolean z) {
        fq fqVar = Scene.e;
        String string = nv1.E().getString("share_key", "");
        xk1.x(string);
        if (!z && string.length() != 0) {
            if (wr0Var != null) {
                wr0Var.i(string);
            }
        } else {
            int i = w80.f674a;
            String string2 = getString(R.string.fs_set_key_title);
            xk1.z(string2, "getString(R.string.fs_set_key_title)");
            String string3 = getString(R.string.fs_set_key_msg);
            xk1.z(string3, "getString(R.string.fs_set_key_msg)");
            nv1.I(this, string2, string3, string, new q7(this, wr0Var, 1));
        }
    }

    public final void B(boolean z) {
        if (z) {
            int i = w80.f674a;
            this.N = nv1.K(this, null);
        }
        this.M = q30.K0(q30.b(za0.b), null, new x7(this, null), 3);
    }

    public final String C(vf0 vf0Var) {
        String string;
        ArrayList arrayList = new ArrayList();
        long j = vf0Var.g;
        long j2 = vf0Var.h;
        if (j > 0) {
            arrayList.add(t(j2) + " / " + t(j));
        } else if (j2 > 0) {
            arrayList.add(t(j2));
        }
        if (j > 0) {
            arrayList.add(((int) (vf0Var.a() * 100)) + "%");
        }
        long j3 = vf0Var.i;
        if (j3 > 0) {
            arrayList.add(t(j3) + "/s");
            if (vf0Var.d == uf0.f && j > j2) {
                Object[] objArr = new Object[1];
                long j4 = (j - j2) / j3;
                if (j4 < 60) {
                    string = getString(R.string.fs_duration_s, Long.valueOf(j4));
                    xk1.z(string, "getString(R.string.fs_duration_s, seconds)");
                } else {
                    long j5 = 60;
                    long j6 = j4 / j5;
                    if (j6 < 60) {
                        string = getString(R.string.fs_duration_ms, Long.valueOf(j6), Long.valueOf(j4 % j5));
                        xk1.z(string, "getString(R.string.fs_du…s, minutes, seconds % 60)");
                    } else {
                        string = getString(R.string.fs_duration_hm, Long.valueOf(j6 / j5), Long.valueOf(j6 % j5));
                        xk1.z(string, "getString(R.string.fs_du…nutes / 60, minutes % 60)");
                    }
                }
                objArr[0] = string;
                arrayList.add(getString(R.string.fs_remaining, objArr));
            }
        }
        return arrayList.isEmpty() ? "—" : ww.B2(arrayList, " · ", null, null, null, 62);
    }

    public final String D(vf0 vf0Var) {
        ArrayList arrayList = new ArrayList();
        if (vf0Var.c.length() > 0) {
            arrayList.add(vf0Var.c);
        }
        arrayList.add(getString(vf0Var.b == wf0.e ? R.string.fs_direct : R.string.fs_lan));
        return arrayList.isEmpty() ? "—" : ww.B2(arrayList, " · ", null, null, null, 62);
    }

    public final void E() {
        sl1 sl1Var = this.L;
        if (sl1Var != null) {
            Object C = sl1Var.C();
            if (!(C instanceof ix) && (!(C instanceof sw0) || !((sw0) C).d())) {
                sl1 sl1Var2 = this.L;
                if (sl1Var2 != null) {
                    q30.k(sl1Var2);
                }
                this.L = null;
            }
        }
        sl1 sl1Var3 = this.M;
        if (sl1Var3 != null) {
            Object C2 = sl1Var3.C();
            if (C2 instanceof ix) {
                return;
            }
            if ((C2 instanceof sw0) && ((sw0) C2).d()) {
                return;
            }
            sl1 sl1Var4 = this.M;
            if (sl1Var4 != null) {
                q30.k(sl1Var4);
            }
            this.M = null;
        }
    }

    @Override // a.al0
    public final void b(String str, wr0 wr0Var) {
        this.J = wr0Var;
        ActivityFileSelector.m.getClass();
        startActivityForResult(fc0.f(this, str), this.I);
    }

    @Override // a.xm0, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == this.I) {
            String stringExtra = (i2 != -1 || intent == null) ? null : intent.getStringExtra("file");
            wr0 wr0Var = this.J;
            if (wr0Var != null) {
                this.J = null;
                if (stringExtra != null) {
                    wr0Var.i(stringExtra);
                }
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_fast_share);
        setBackArrow();
        setTitle(getString(R.string.fs_title));
        ex0[] ex0VarArr = P;
        ex0 ex0Var = ex0VarArr[19];
        gu1 gu1Var = this.w;
        ((SelectView) gu1Var.a(ex0Var)).setItems(this.E);
        ((SelectView) gu1Var.a(ex0VarArr[19])).setValue("5");
        ex0 ex0Var2 = ex0VarArr[20];
        gu1 gu1Var2 = this.x;
        ((SelectView) gu1Var2.a(ex0Var2)).setItems(this.F);
        ((SelectView) gu1Var2.a(ex0VarArr[20])).setValue("0");
        ex0 ex0Var3 = ex0VarArr[24];
        gu1 gu1Var3 = this.B;
        SelectView selectView = (SelectView) gu1Var3.a(ex0Var3);
        List<mj1> list = this.G;
        selectView.setItems(list);
        ((SelectView) gu1Var3.a(ex0VarArr[24])).setValue("direct");
        final int i = 3;
        ex0 ex0Var4 = ex0VarArr[3];
        gu1 gu1Var4 = this.g;
        ((SelectView) gu1Var4.a(ex0Var4)).setItems(list);
        ((SelectView) gu1Var4.a(ex0VarArr[3])).setValue("direct");
        UMExpandLayout uMExpandLayout = (UMExpandLayout) this.u.a(ex0VarArr[17]);
        final int i2 = 0;
        uMExpandLayout.e = false;
        uMExpandLayout.a();
        ((ImageView) this.t.a(ex0VarArr[16])).setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                int i4 = 2;
                int i5 = 1;
                int i6 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i3) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout2 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout2.e) {
                            uMExpandLayout2.e = true;
                            uMExpandLayout2.a();
                            break;
                        } else {
                            uMExpandLayout2.e = false;
                            uMExpandLayout2.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i6), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i5), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i4));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar = Scene.e;
                        String string = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string, "getString(R.string.fs_desktop)");
                        nv1.Y(string, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar2 = Scene.e;
                            String string2 = nv1.E().getString("share_key", "");
                            xk1.x(string2);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string2);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        final int i3 = 2;
        UMExpandLayout uMExpandLayout2 = (UMExpandLayout) this.f.a(ex0VarArr[2]);
        uMExpandLayout2.e = false;
        uMExpandLayout2.a();
        final int i4 = 1;
        ((ImageView) this.e.a(ex0VarArr[1])).setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                int i42 = 2;
                int i5 = 1;
                int i6 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i6), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i5), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar = Scene.e;
                        String string = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string, "getString(R.string.fs_desktop)");
                        nv1.Y(string, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar2 = Scene.e;
                            String string2 = nv1.E().getString("share_key", "");
                            xk1.x(string2);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string2);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        final int i5 = 4;
        ((ImageView) this.h.a(ex0VarArr[4])).setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i;
                int i42 = 2;
                int i52 = 1;
                int i6 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i6), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i52), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar = Scene.e;
                        String string = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string, "getString(R.string.fs_desktop)");
                        nv1.Y(string, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar2 = Scene.e;
                            String string2 = nv1.E().getString("share_key", "");
                            xk1.x(string2);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string2);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        final int i6 = 5;
        ((ImageView) this.i.a(ex0VarArr[5])).setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i5;
                int i42 = 2;
                int i52 = 1;
                int i62 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i62), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i52), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar = Scene.e;
                        String string = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string, "getString(R.string.fs_desktop)");
                        nv1.Y(string, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar2 = Scene.e;
                            String string2 = nv1.E().getString("share_key", "");
                            xk1.x(string2);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string2);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        final int i7 = 6;
        ((ImageView) this.j.a(ex0VarArr[6])).setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i6;
                int i42 = 2;
                int i52 = 1;
                int i62 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i62), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i52), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar = Scene.e;
                        String string = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string, "getString(R.string.fs_desktop)");
                        nv1.Y(string, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar2 = Scene.e;
                            String string2 = nv1.E().getString("share_key", "");
                            xk1.x(string2);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string2);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        final int i8 = 7;
        ((ImageView) this.k.a(ex0VarArr[7])).setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i7;
                int i42 = 2;
                int i52 = 1;
                int i62 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i62), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i52), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar = Scene.e;
                        String string = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string, "getString(R.string.fs_desktop)");
                        nv1.Y(string, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar2 = Scene.e;
                            String string2 = nv1.E().getString("share_key", "");
                            xk1.x(string2);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string2);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        x().setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i8;
                int i42 = 2;
                int i52 = 1;
                int i62 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i62), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i52), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar = Scene.e;
                        String string = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string, "getString(R.string.fs_desktop)");
                        nv1.Y(string, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar2 = Scene.e;
                            String string2 = nv1.E().getString("share_key", "");
                            xk1.x(string2);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string2);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        final int i9 = 8;
        ((ImageView) this.y.a(ex0VarArr[21])).setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i9;
                int i42 = 2;
                int i52 = 1;
                int i62 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i62), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i52), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar = Scene.e;
                        String string = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string, "getString(R.string.fs_desktop)");
                        nv1.Y(string, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar2 = Scene.e;
                            String string2 = nv1.E().getString("share_key", "");
                            xk1.x(string2);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string2);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        final int i10 = 9;
        ((ImageView) this.A.a(ex0VarArr[23])).setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i10;
                int i42 = 2;
                int i52 = 1;
                int i62 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i62), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i52), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar = Scene.e;
                        String string = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string, "getString(R.string.fs_desktop)");
                        nv1.Y(string, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar2 = Scene.e;
                            String string2 = nv1.E().getString("share_key", "");
                            xk1.x(string2);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string2);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        ex0 ex0Var5 = ex0VarArr[22];
        gu1 gu1Var5 = this.z;
        TextView textView = (TextView) gu1Var5.a(ex0Var5);
        fq fqVar = Scene.e;
        String string = nv1.E().getString("share_key", "");
        xk1.x(string);
        textView.setText(string);
        TextView textView2 = (TextView) gu1Var5.a(ex0VarArr[22]);
        final int i11 = 10;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i11;
                int i42 = 2;
                int i52 = 1;
                int i62 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i62), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i52), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar2 = Scene.e;
                        String string2 = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string2, "getString(R.string.fs_desktop)");
                        nv1.Y(string2, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar22 = Scene.e;
                            String string22 = nv1.E().getString("share_key", "");
                            xk1.x(string22);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string22);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        ex0 ex0Var6 = ex0VarArr[0];
        gu1 gu1Var6 = this.d;
        TextView textView3 = (TextView) gu1Var6.a(ex0Var6);
        String string2 = nv1.E().getString("pull_key", "");
        xk1.x(string2);
        textView3.setText(string2);
        ((TextView) gu1Var6.a(ex0VarArr[0])).setOnClickListener(new View.OnClickListener(this) { // from class: a.h7
            public final /* synthetic */ ActivityFastShare d;

            {
                this.d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i4;
                int i42 = 2;
                int i52 = 1;
                int i62 = 0;
                ActivityFastShare activityFastShare = this.d;
                switch (i32) {
                    case ShellHandlerBase.EVENT_START /* 0 */:
                        ex0[] ex0VarArr2 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout22 = (UMExpandLayout) activityFastShare.u.a(ActivityFastShare.P[17]);
                        if (!uMExpandLayout22.e) {
                            uMExpandLayout22.e = true;
                            uMExpandLayout22.a();
                            break;
                        } else {
                            uMExpandLayout22.e = false;
                            uMExpandLayout22.a();
                            break;
                        }
                    case 1:
                        ex0[] ex0VarArr3 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(null);
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        ex0[] ex0VarArr4 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        UMExpandLayout uMExpandLayout3 = (UMExpandLayout) activityFastShare.f.a(ActivityFastShare.P[2]);
                        if (!uMExpandLayout3.e) {
                            uMExpandLayout3.e = true;
                            uMExpandLayout3.a();
                            break;
                        } else {
                            uMExpandLayout3.e = false;
                            uMExpandLayout3.a();
                            break;
                        }
                    case 3:
                        ex0[] ex0VarArr5 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i62), false);
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        ex0[] ex0VarArr6 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(new k7(activityFastShare, i52), false);
                        break;
                    case 5:
                        ex0[] ex0VarArr7 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.b(activityFastShare.getString(R.string.fs_pick_folder_title), new k20(4, activityFastShare));
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        ex0[] ex0VarArr8 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.z(new k7(activityFastShare, i42));
                        break;
                    case 7:
                        ex0[] ex0VarArr9 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.x().setVisibility(8);
                        q30.K0(q30.b(za0.b), null, new m7(activityFastShare, null), 3);
                        break;
                    case 8:
                        ex0[] ex0VarArr10 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        fq fqVar2 = Scene.e;
                        String string22 = activityFastShare.getString(R.string.fs_desktop);
                        xk1.z(string22, "getString(R.string.fs_desktop)");
                        nv1.Y(string22, 0);
                        activityFastShare.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://omarea.com/#/platform")));
                        break;
                    case 9:
                        ex0[] ex0VarArr11 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        if (activityFastShare.y().getVisibility() != 0) {
                            fq fqVar22 = Scene.e;
                            String string222 = nv1.E().getString("share_key", "");
                            xk1.x(string222);
                            String string3 = activityFastShare.getString(R.string.fs_my_key, string222);
                            xk1.z(string3, "getString(R.string.fs_my_key, SpfConfig.SHARE_KEY)");
                            nv1.Y(string3, 0);
                            break;
                        } else {
                            activityFastShare.A(null, true);
                            break;
                        }
                    default:
                        ex0[] ex0VarArr12 = ActivityFastShare.P;
                        xk1.A(activityFastShare, "this$0");
                        activityFastShare.A(null, true);
                        break;
                }
            }
        });
        Intent intent = getIntent();
        if (intent == null || !intent.hasExtra("packageName")) {
            return;
        }
        Bundle extras = intent.getExtras();
        xk1.x(extras);
        this.D = extras.getString("packageName");
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.M != null || this.H) {
            return;
        }
        this.H = true;
        q30.K0(q30.b(za0.b), null, new p7(this, null), 3);
    }

    public final TextView u() {
        return (TextView) this.p.a(P[12]);
    }

    public final TextView v() {
        return (TextView) this.q.a(P[13]);
    }

    public final ProgressBar w() {
        return (ProgressBar) this.r.a(P[14]);
    }

    public final TextView x() {
        return (TextView) this.s.a(P[15]);
    }

    public final LinearLayout y() {
        return (LinearLayout) this.v.a(P[18]);
    }

    public final void z(wr0 wr0Var) {
        int i = w80.f674a;
        String string = getString(R.string.fs_pull_key_title);
        xk1.z(string, "getString(R.string.fs_pull_key_title)");
        String string2 = getString(R.string.fs_pull_key_msg);
        xk1.z(string2, "getString(R.string.fs_pull_key_msg)");
        fq fqVar = Scene.e;
        String string3 = nv1.E().getString("pull_key", "");
        xk1.x(string3);
        nv1.I(this, string, string2, string3, new q7(this, wr0Var, 0));
    }
}
