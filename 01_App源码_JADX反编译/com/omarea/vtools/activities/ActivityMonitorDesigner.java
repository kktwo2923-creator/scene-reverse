package com.omarea.vtools.activities;

import a.ad;
import a.bd;
import a.bd1;
import a.cd1;
import a.ef1;
import a.ex0;
import a.fd1;
import a.fq;
import a.gu1;
import a.mw;
import a.mz;
import a.ni;
import a.nv1;
import a.p20;
import a.p5;
import a.ps;
import a.qh0;
import a.va1;
import a.xk1;
import a.y61;
import a.ym1;
import a.yt1;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import com.omarea.Scene;
import com.omarea.common.ui.SeekBar;
import com.omarea.common.ui.Tags;
import com.omarea.ui.fw.FloatMonitorRender;
import com.omarea.vtools.R;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class ActivityMonitorDesigner extends p5 {
    public static final /* synthetic */ ex0[] o;
    public boolean m;
    public final gu1 d = xk1.o(this, R.id.btn_reset);
    public final gu1 e = xk1.o(this, R.id.designer_filter);
    public final gu1 f = xk1.o(this, R.id.designer_options);
    public final gu1 g = xk1.o(this, R.id.designer_scale);
    public final gu1 h = xk1.o(this, R.id.designer_line_height);
    public final gu1 i = xk1.o(this, R.id.designer_refresh_interval);
    public final gu1 j = xk1.o(this, R.id.designer_preview_monitor);
    public final gu1 k = xk1.o(this, R.id.designer_text_perf_mem);
    public final gu1 l = xk1.o(this, R.id.designer_text_soc_power);
    public final List n = xk1.E0(new y61(Integer.valueOf(R.id.designer_chart_cpu), 1), new y61(Integer.valueOf(R.id.designer_chart_gpu), 2), new y61(Integer.valueOf(R.id.designer_chart_battery), 4), new y61(Integer.valueOf(R.id.designer_chart_memory), 8), new y61(Integer.valueOf(R.id.designer_text_cpu), 16), new y61(Integer.valueOf(R.id.designer_text_instructions), 131072), new y61(Integer.valueOf(R.id.designer_text_memory), 32), new y61(Integer.valueOf(R.id.designer_text_ddr_freq), 64), new y61(Integer.valueOf(R.id.designer_text_cpu_temp), 128), new y61(Integer.valueOf(R.id.designer_text_gpu_temp), 256), new y61(Integer.valueOf(R.id.designer_text_ddr_temp), 512), new y61(Integer.valueOf(R.id.designer_text_battery_temp), 1024), new y61(Integer.valueOf(R.id.designer_text_fps), 2048), new y61(Integer.valueOf(R.id.designer_text_power), 4096), new y61(Integer.valueOf(R.id.designer_text_battery_voltage), 524288), new y61(Integer.valueOf(R.id.designer_text_gpu_memory), 8192), new y61(Integer.valueOf(R.id.designer_text_disk), 16384), new y61(Integer.valueOf(R.id.designer_text_network), 32768), new y61(Integer.valueOf(R.id.designer_text_perf_mem), 65536), new y61(Integer.valueOf(R.id.designer_text_soc_power), 262144));

    static {
        va1 va1Var = new va1(ActivityMonitorDesigner.class, "btn_reset", "getBtn_reset()Landroid/widget/ImageView;");
        fd1.f150a.getClass();
        o = new ex0[]{va1Var, new va1(ActivityMonitorDesigner.class, "designer_filter", "getDesigner_filter()Lcom/omarea/common/ui/Tags;"), new va1(ActivityMonitorDesigner.class, "designer_ioptions", "getDesigner_ioptions()Landroid/widget/LinearLayout;"), new va1(ActivityMonitorDesigner.class, "designer_scale", "getDesigner_scale()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityMonitorDesigner.class, "designer_line_height", "getDesigner_line_height()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityMonitorDesigner.class, "designer_refresh_interval", "getDesigner_refresh_interval()Lcom/omarea/common/ui/SeekBar;"), new va1(ActivityMonitorDesigner.class, "designer_preview_monitor", "getDesigner_preview_monitor()Lcom/omarea/ui/fw/FloatMonitorRender;"), new va1(ActivityMonitorDesigner.class, "designer_text_perf_mem", "getDesigner_text_perf_mem()Landroid/view/View;"), new va1(ActivityMonitorDesigner.class, "designer_text_soc_power", "getDesigner_text_soc_power()Landroid/view/View;")};
    }

    @Override // a.p5, a.xm0, androidx.activity.ComponentActivity, a.tx, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_monitor_designer);
        setBackArrow();
        FloatMonitorRender q = q();
        fq fqVar = Scene.e;
        q.setFlags(nv1.E().getInt("monitor_general2_flags", 6391));
        ex0[] ex0VarArr = o;
        yt1 yt1Var = new yt1(0, (LinearLayout) this.f.a(ex0VarArr[2]));
        int i = 1;
        Tags tags = (Tags) this.e.a(ex0VarArr[1]);
        String string = getString(R.string.md_filter_all);
        xk1.z(string, "getString(R.string.md_filter_all)");
        String string2 = getString(R.string.md_filter_chart);
        xk1.z(string2, "getString(R.string.md_filter_chart)");
        String string3 = getString(R.string.md_filter_text);
        xk1.z(string3, "getString(R.string.md_filter_text)");
        tags.a(new String[]{string, string2, string3}, 0).b = new p20(9, yt1Var);
        SeekBar seekBar = (SeekBar) this.g.a(ex0VarArr[3]);
        bd1 bd1Var = new bd1();
        float f = nv1.E().getFloat("monitor_general2_scale", 1.0f);
        bd1Var.c = f;
        float f2 = 1;
        float f3 = 100;
        seekBar.setProgress((int) ((f - f2) * f3));
        seekBar.setFormatter(new ad(this, r3));
        seekBar.setOnChange(new bd(bd1Var, this, r3));
        q().setScaleX(bd1Var.c);
        q().setScaleY(bd1Var.c);
        SeekBar seekBar2 = (SeekBar) this.h.a(ex0VarArr[4]);
        bd1 bd1Var2 = new bd1();
        float f4 = nv1.E().getFloat("monitor_general2_lh", 1.0f);
        bd1Var2.c = f4;
        seekBar2.setProgress((int) ((f4 - f2) * f3));
        seekBar2.setFormatter(new ad(this, i));
        seekBar2.setOnChange(new bd(bd1Var2, this, i));
        q().setLineSpacingMultiplier(bd1Var2.c);
        SeekBar seekBar3 = (SeekBar) this.i.a(ex0VarArr[5]);
        cd1 cd1Var = new cd1();
        int i2 = nv1.E().getInt("monitor_general2_refresh", 1000);
        cd1Var.c = i2;
        seekBar3.setProgress(i2 / 100);
        seekBar3.setFormatter(new ad(this, 2));
        seekBar3.setOnChange(new ef1(cd1Var, 7, this));
        q().setRefreshInterval(cd1Var.c);
        p();
        r();
        ((ImageView) this.d.a(ex0VarArr[0])).setOnClickListener(new mw(25, this));
        this.l.a(ex0VarArr[8]).setVisibility(xk1.g(mz.B(), "canoe") ? 0 : 8);
    }

    @Override // a.xm0, android.app.Activity
    public final void onPause() {
        r();
        super.onPause();
        if (this.m) {
            new qh0(this).b();
        }
    }

    @Override // a.p5, a.xm0, android.app.Activity
    public final void onResume() {
        super.onResume();
        this.m = xk1.g(qh0.c.j(), Boolean.TRUE);
        new qh0(this);
        qh0.a(true);
        setTitle(R.string.md_title);
        FloatMonitorRender q = q();
        fq fqVar = Scene.e;
        q.setFlags(nv1.E().getInt("monitor_general2_flags", 6391));
        p();
    }

    public final void p() {
        for (y61 y61Var : this.n) {
            int intValue = ((Number) y61Var.c).intValue();
            int intValue2 = ((Number) y61Var.d).intValue();
            Switch r2 = (Switch) findViewById(intValue);
            r2.setOnCheckedChangeListener(null);
            r2.setChecked(q().m(intValue2));
            r2.setOnCheckedChangeListener(new ni(intValue2, 1, this));
        }
        View a2 = this.k.a(o[7]);
        new HashMap();
        a2.setEnabled(((Boolean) new ym1(ps.h).a()).booleanValue());
    }

    public final FloatMonitorRender q() {
        return (FloatMonitorRender) this.j.a(o[6]);
    }

    public final void r() {
        int flags = q().getFlags();
        fq fqVar = Scene.e;
        nv1.E().edit().putInt("monitor_general2_flags", flags).commit();
    }
}
