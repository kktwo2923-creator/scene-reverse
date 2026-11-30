package a;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.AppInfo;
import com.omarea.model.ProcessInfo;
import com.omarea.model.SceneConfigInfo;
import com.omarea.sysmbol.PerfOptionsRender;
import com.omarea.ui.SwitchOptionItemView;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityProcess;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class d71 implements View.OnClickListener {
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ d71(View view, ff1 ff1Var, u80 u80Var, a80 a80Var) {
        this.c = 7;
        this.g = view;
        this.d = ff1Var;
        this.e = u80Var;
        this.f = a80Var;
    }

    public /* synthetic */ d71(View view, u80 u80Var, ProcessInfo processInfo, ActivityProcess activityProcess) {
        this.c = 4;
        this.d = processInfo;
        this.g = view;
        this.e = activityProcess;
        this.f = u80Var;
    }

    public /* synthetic */ d71(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.c = i;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        int i2 = this.c;
        int i3 = 0;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                final c71 c71Var = (c71) obj4;
                final EditText editText = (EditText) obj3;
                final ImageView imageView = (ImageView) obj2;
                final View view2 = (View) obj;
                xk1.A(c71Var, "this$0");
                xk1.z(editText, "textView");
                xk1.z(imageView, "invalidView");
                xk1.z(view2, "preview");
                View inflate = LayoutInflater.from(c71Var.c).inflate(R.layout.kr_color_picker, (ViewGroup) null);
                CharSequence text = editText.getText();
                if (text != null && text.length() > 0) {
                    try {
                        i = Color.parseColor(text.toString());
                    } catch (Exception unused) {
                    }
                    final SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.color_alpha);
                    final SeekBar seekBar2 = (SeekBar) inflate.findViewById(R.id.color_red);
                    final SeekBar seekBar3 = (SeekBar) inflate.findViewById(R.id.color_green);
                    final SeekBar seekBar4 = (SeekBar) inflate.findViewById(R.id.color_blue);
                    final Button button = (Button) inflate.findViewById(R.id.color_preview);
                    TextView textView = (TextView) inflate.findViewById(R.id.color_preview_text);
                    seekBar.setProgress(Color.alpha(i));
                    seekBar2.setProgress(Color.red(i));
                    seekBar3.setProgress(Color.green(i));
                    seekBar4.setProgress(Color.blue(i));
                    button.setBackgroundColor(i);
                    textView.setText(c71.b(seekBar.getProgress(), seekBar2.getProgress(), seekBar3.getProgress(), seekBar4.getProgress()));
                    g71 g71Var = new g71(seekBar, seekBar2, seekBar3, seekBar4, button);
                    seekBar.setOnSeekBarChangeListener(g71Var);
                    seekBar2.setOnSeekBarChangeListener(g71Var);
                    seekBar3.setOnSeekBarChangeListener(g71Var);
                    seekBar4.setOnSeekBarChangeListener(g71Var);
                    int i4 = w80.f674a;
                    AlertDialog.Builder negativeButton = new AlertDialog.Builder(c71Var.c).setTitle(c71Var.c.getString(R.string.kr_color_picker)).setView(inflate).setPositiveButton(c71Var.c.getString(R.string.btn_confirm), new DialogInterface.OnClickListener() { // from class: a.e71
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i5) {
                            TextView textView2 = editText;
                            xk1.A(textView2, "$textView");
                            xk1.A(c71Var, "this$0");
                            ImageView imageView2 = imageView;
                            xk1.A(imageView2, "$invalidView");
                            View view3 = view2;
                            xk1.A(view3, "$preview");
                            SeekBar seekBar5 = seekBar;
                            int progress = seekBar5.getProgress();
                            SeekBar seekBar6 = seekBar2;
                            int progress2 = seekBar6.getProgress();
                            SeekBar seekBar7 = seekBar3;
                            int progress3 = seekBar7.getProgress();
                            SeekBar seekBar8 = seekBar4;
                            int argb = Color.argb(progress, progress2, progress3, seekBar8.getProgress());
                            button.setBackgroundColor(argb);
                            try {
                                textView2.setText(c71.b(seekBar5.getProgress(), seekBar6.getProgress(), seekBar7.getProgress(), seekBar8.getProgress()));
                                imageView2.setVisibility(8);
                                view3.setBackground(new ColorDrawable(argb));
                            } catch (Exception unused2) {
                            }
                        }
                    }).setNegativeButton(c71Var.c.getString(R.string.btn_cancel), new f71(0));
                    xk1.z(negativeButton, "Builder(context)\n       ….btn_cancel)) { _, _ -> }");
                    AlertDialog create = negativeButton.create();
                    nv1.b(create);
                    xk1.z(create, "dialog");
                    new u80(create);
                    break;
                }
                i = -16777216;
                final SeekBar seekBar5 = (SeekBar) inflate.findViewById(R.id.color_alpha);
                final SeekBar seekBar22 = (SeekBar) inflate.findViewById(R.id.color_red);
                final SeekBar seekBar32 = (SeekBar) inflate.findViewById(R.id.color_green);
                final SeekBar seekBar42 = (SeekBar) inflate.findViewById(R.id.color_blue);
                final Button button2 = (Button) inflate.findViewById(R.id.color_preview);
                TextView textView2 = (TextView) inflate.findViewById(R.id.color_preview_text);
                seekBar5.setProgress(Color.alpha(i));
                seekBar22.setProgress(Color.red(i));
                seekBar32.setProgress(Color.green(i));
                seekBar42.setProgress(Color.blue(i));
                button2.setBackgroundColor(i);
                textView2.setText(c71.b(seekBar5.getProgress(), seekBar22.getProgress(), seekBar32.getProgress(), seekBar42.getProgress()));
                g71 g71Var2 = new g71(seekBar5, seekBar22, seekBar32, seekBar42, button2);
                seekBar5.setOnSeekBarChangeListener(g71Var2);
                seekBar22.setOnSeekBarChangeListener(g71Var2);
                seekBar32.setOnSeekBarChangeListener(g71Var2);
                seekBar42.setOnSeekBarChangeListener(g71Var2);
                int i42 = w80.f674a;
                AlertDialog.Builder negativeButton2 = new AlertDialog.Builder(c71Var.c).setTitle(c71Var.c.getString(R.string.kr_color_picker)).setView(inflate).setPositiveButton(c71Var.c.getString(R.string.btn_confirm), new DialogInterface.OnClickListener() { // from class: a.e71
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i5) {
                        TextView textView22 = editText;
                        xk1.A(textView22, "$textView");
                        xk1.A(c71Var, "this$0");
                        ImageView imageView2 = imageView;
                        xk1.A(imageView2, "$invalidView");
                        View view3 = view2;
                        xk1.A(view3, "$preview");
                        SeekBar seekBar52 = seekBar5;
                        int progress = seekBar52.getProgress();
                        SeekBar seekBar6 = seekBar22;
                        int progress2 = seekBar6.getProgress();
                        SeekBar seekBar7 = seekBar32;
                        int progress3 = seekBar7.getProgress();
                        SeekBar seekBar8 = seekBar42;
                        int argb = Color.argb(progress, progress2, progress3, seekBar8.getProgress());
                        button2.setBackgroundColor(argb);
                        try {
                            textView22.setText(c71.b(seekBar52.getProgress(), seekBar6.getProgress(), seekBar7.getProgress(), seekBar8.getProgress()));
                            imageView2.setVisibility(8);
                            view3.setBackground(new ColorDrawable(argb));
                        } catch (Exception unused2) {
                        }
                    }
                }).setNegativeButton(c71Var.c.getString(R.string.btn_cancel), new f71(0));
                xk1.z(negativeButton2, "Builder(context)\n       ….btn_cancel)) { _, _ -> }");
                AlertDialog create2 = negativeButton2.create();
                nv1.b(create2);
                xk1.z(create2, "dialog");
                new u80(create2);
                break;
            case 1:
                pn pnVar = (pn) obj4;
                TextView textView3 = (TextView) obj3;
                TextView textView4 = (TextView) obj2;
                TextView textView5 = (TextView) obj;
                xk1.A(pnVar, "this$0");
                xk1.z(textView3, "textView");
                xk1.z(textView4, "valueView");
                xk1.z(textView5, "countView");
                if (((ArrayList) pnVar.c) != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = ((String[]) pnVar.e).length;
                    while (i3 < length) {
                        mj1 mj1Var = new mj1();
                        mj1Var.f378a = ((String[]) pnVar.e)[i3];
                        mj1Var.d = ((boolean[]) pnVar.d)[i3];
                        arrayList.add(mj1Var);
                        i3++;
                    }
                    new a90(true, new ArrayList(arrayList), true, new l71(pnVar, textView3, textView4, textView5, 0), 7).W(((xm0) pnVar.b).getSupportFragmentManager(), "params-multi-select");
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                vl0 vl0Var = (vl0) obj4;
                PerfOptionsRender perfOptionsRender = (PerfOptionsRender) obj3;
                xx0 xx0Var = (xx0) obj2;
                Runnable runnable = (Runnable) obj;
                int i5 = PerfOptionsRender.d;
                xk1.A(vl0Var, "$handler");
                xk1.A(perfOptionsRender, "this$0");
                xk1.A(xx0Var, "$allApp$delegate");
                xk1.A(runnable, "$updateNameList");
                List list = (List) vl0Var.getValue();
                ArrayList arrayList2 = new ArrayList();
                Iterator it = ((ArrayList) ((ym1) xx0Var).a()).iterator();
                while (it.hasNext()) {
                    AppInfo appInfo = (AppInfo) it.next();
                    wh whVar = new wh();
                    whVar.setAppName(appInfo.getAppName());
                    whVar.setPackageName(appInfo.getPackageName());
                    whVar.setSelected(list.contains(appInfo.getPackageName()));
                    arrayList2.add(whVar);
                }
                p50 p50Var = new p50(false, arrayList2, true, new kx(vl0Var, i3, runnable));
                Context context = perfOptionsRender.getContext();
                xk1.y(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                p50Var.W(((pm) context).getSupportFragmentManager(), "perf-apps");
                break;
            case 3:
                u80 u80Var = (u80) obj4;
                String str = (String) obj3;
                ActivityProcess activityProcess = (ActivityProcess) obj2;
                ed1 ed1Var = (ed1) obj;
                ex0[] ex0VarArr = ActivityProcess.x;
                xk1.A(u80Var, "$dialog");
                xk1.A(str, "$set");
                xk1.A(activityProcess, "this$0");
                xk1.A(ed1Var, "$memcgFile");
                u80Var.a();
                String concat = str.concat("/memory.swappiness");
                lx0 lx0Var = lx0.f363a;
                String d = lx0.d(concat);
                if (xk1.g(d, "0")) {
                    lx0.l(concat, "100");
                }
                int i6 = w80.f674a;
                q30.K0(q30.b(za0.b), null, new ff(ed1Var, d, concat, nv1.K(activityProcess, activityProcess.getString(R.string.process_force_empty)), null), 3);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                ProcessInfo processInfo = (ProcessInfo) obj4;
                View view3 = (View) obj;
                ActivityProcess activityProcess2 = (ActivityProcess) obj3;
                u80 u80Var2 = (u80) obj2;
                ex0[] ex0VarArr2 = ActivityProcess.x;
                xk1.A(processInfo, "$detail");
                xk1.A(activityProcess2, "this$0");
                xk1.A(u80Var2, "$dialog");
                String str2 = processInfo.name;
                xk1.z(str2, "detail.name");
                String str3 = (String) ww.w2(am1.w2(str2, new String[]{":"}, 0, 6));
                Context context2 = view3.getContext();
                xk1.z(context2, "context");
                AppInfo c = new sp(context2, false).c(str3);
                if (c != null) {
                    new oa0(activityProcess2, c, new mz()).x();
                } else {
                    Toast.makeText(view3.getContext(), activityProcess2.getString(R.string.process_app_not_found), 0).show();
                }
                u80Var2.a();
                break;
            case 5:
                u80 u80Var3 = (u80) obj4;
                pb1 pb1Var = (pb1) obj3;
                e60 e60Var = (e60) obj2;
                SwitchOptionItemView switchOptionItemView = (SwitchOptionItemView) obj;
                xk1.A(u80Var3, "$dialog");
                xk1.A(pb1Var, "$radios");
                xk1.A(e60Var, "this$0");
                u80Var3.a();
                int c2 = pb1Var.c();
                if (c2 == 0) {
                    e60Var.k("speed", switchOptionItemView.i);
                    break;
                } else if (c2 == 1) {
                    e60Var.k("everything", switchOptionItemView.i);
                    break;
                } else if (c2 == 2) {
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = e60Var.b.iterator();
                    while (it2.hasNext()) {
                        AppInfo appInfo2 = (AppInfo) it2.next();
                        String packageName = appInfo2.getPackageName();
                        sb.append("echo '[compact " + appInfo2.getAppName() + "]'\n");
                        sb.append("pm delete-dexopt " + packageName + "\n\n");
                    }
                    sb.append("echo '[operation completed]'\n\n");
                    e60Var.l(sb);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                zc1 zc1Var = (zc1) obj4;
                dd1 dd1Var = (dd1) obj3;
                TextView textView6 = (TextView) obj;
                xk1.A(zc1Var, "$double");
                xk1.A(dd1Var, "$currentNow");
                xk1.A((cd1) obj2, "$unit");
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                boolean isChecked = ((CompoundButton) view).isChecked();
                zc1Var.c = isChecked;
                long j = (dd1Var.c / r13.c) * (isChecked ? 2 : 1);
                textView6.setText((j >= 0 ? "+" : "") + j + "mA");
                break;
            case 7:
                View view4 = (View) obj;
                ff1 ff1Var = (ff1) obj4;
                u80 u80Var4 = (u80) obj3;
                a80 a80Var = (a80) obj2;
                xk1.A(ff1Var, "$file");
                xk1.A(u80Var4, "$dialog");
                xk1.A(a80Var, "this$0");
                int i7 = w80.f674a;
                Context context3 = view4.getContext();
                xk1.z(context3, "view.context");
                String string = view4.getContext().getString(R.string.file_delete_selected);
                xk1.z(string, "view.context.getString(R…ing.file_delete_selected)");
                nv1.j(context3, string, ff1Var.c, new yc0(u80Var4, a80Var, ff1Var, 25), null);
                break;
            case 8:
                lr0 lr0Var = (lr0) obj2;
                u80 u80Var5 = (u80) obj;
                xk1.A(lr0Var, "$next");
                xk1.A(u80Var5, "$dialog");
                boolean z = ((SwitchOptionItemView) obj4).i;
                fq fqVar = Scene.e;
                nv1.E().edit().putBoolean("theme_fg_blur", z).apply();
                nv1.E().edit().putBoolean("theme_bg_blur", ((SwitchOptionItemView) obj3).i).apply();
                lr0Var.b();
                u80Var5.a();
                break;
            case 9:
                do0 do0Var = (do0) obj4;
                ot0 ot0Var = (ot0) obj2;
                String str4 = (String) obj;
                StringBuilder sb2 = new StringBuilder("■ OpenGL ES\n");
                kt0 kt0Var = (kt0) ((ed1) obj3).c;
                if (kt0Var != null) {
                    sb2.append(do0Var.n(R.string.home_gpu_vendor, kt0Var.b));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_renderer, kt0Var.c));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_gl_version, kt0Var.f329a));
                    sb2.append('\n');
                    String str5 = kt0Var.d;
                    if (str5 != null && (!am1.l2(str5))) {
                        sb2.append(do0Var.n(R.string.home_gpu_ext_count, Integer.valueOf(am1.x2(str5, new char[]{' '}).size())));
                        sb2.append('\n');
                    }
                } else {
                    sb2.append(do0Var.m(R.string.home_gpu_gl_loading));
                    sb2.append('\n');
                }
                sb2.append('\n');
                if (ot0Var.m) {
                    sb2.append("■ Vulkan\n");
                    sb2.append(do0Var.n(R.string.home_gpu_device_name, ot0Var.f445a));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_vendor_name, ot0Var.b));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_device_id, ot0Var.c));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_device_type, ot0Var.d));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_instance_api, ot0Var.e));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_device_api, ot0Var.f));
                    sb2.append('\n');
                    sb2.append(do0Var.m(R.string.home_gpu_driver));
                    sb2.append('\n');
                    sb2.append(ot0Var.g);
                    sb2.append('\n');
                    String str6 = ot0Var.h;
                    xk1.z(str6, "vulkanInfo.driverInfo");
                    if (!am1.l2(str6)) {
                        sb2.append(str6);
                        sb2.append('\n');
                    }
                    sb2.append(do0Var.n(R.string.home_gpu_driver_version, ot0Var.i));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_conformance, ot0Var.j));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_device_exts, ot0Var.k));
                    sb2.append('\n');
                    sb2.append(do0Var.n(R.string.home_gpu_instance_exts, ot0Var.l));
                    sb2.append('\n');
                } else {
                    sb2.append("■ Vulkan\n");
                    if (am1.l2(str4)) {
                        str4 = do0Var.m(R.string.home_gpu_no_vulkan);
                    }
                    sb2.append(str4);
                    sb2.append('\n');
                }
                String sb3 = sb2.toString();
                xk1.z(sb3, "StringBuilder().apply(builderAction).toString()");
                String obj5 = am1.E2(sb3).toString();
                int i8 = w80.f674a;
                xm0 L = do0Var.L();
                String m = do0Var.m(R.string.home_gpu_info_title);
                xk1.z(m, "getString(R.string.home_gpu_info_title)");
                nv1.G(L, m, obj5, null);
                break;
            case 10:
                lr0 lr0Var2 = (lr0) obj4;
                ed1 ed1Var2 = (ed1) obj3;
                gi0 gi0Var = (gi0) obj2;
                TextView textView7 = (TextView) obj;
                uh0 uh0Var = gi0.z;
                xk1.A(lr0Var2, "$haptic");
                xk1.A(ed1Var2, "$resetDuration");
                xk1.A(gi0Var, "this$0");
                xk1.A(textView7, "$view");
                lr0Var2.b();
                ((lr0) ed1Var2.c).b();
                gi0Var.f = Integer.parseInt(textView7.getText().toString()) * 60;
                textView7.setAlpha(1.0f);
                break;
            case 11:
                Runnable runnable2 = (Runnable) obj4;
                SceneConfigInfo sceneConfigInfo = (SceneConfigInfo) obj3;
                fv fvVar = (fv) obj2;
                sj0 sj0Var = (sj0) obj;
                WindowManager windowManager = sj0.n;
                xk1.A(runnable2, "$hapticFeedback");
                xk1.A(fvVar, "$store");
                xk1.A(sj0Var, "this$0");
                runnable2.run();
                xk1.y(view, "null cannot be cast to non-null type android.widget.CompoundButton");
                boolean isChecked2 = ((CompoundButton) view).isChecked();
                sceneConfigInfo.gpsOn = isChecked2;
                fvVar.p(sceneConfigInfo);
                if (isChecked2) {
                    if (Build.VERSION.SDK_INT > 28) {
                        f30 f30Var = f30.f142a;
                        f30.l(2000L, "settings put secure location_mode 3");
                    } else {
                        f30 f30Var2 = f30.f142a;
                        f30.l(2000L, "settings put secure location_providers_allowed +gps");
                    }
                } else if (Build.VERSION.SDK_INT > 28) {
                    f30 f30Var3 = f30.f142a;
                    f30.l(2000L, "settings put secure location_mode 0");
                } else {
                    f30 f30Var4 = f30.f142a;
                    f30.l(2000L, "settings put secure location_providers_allowed -gps");
                }
                sj0.d(sj0Var.b());
                break;
            default:
                cd1 cd1Var = (cd1) obj4;
                ListView listView = (ListView) obj3;
                TextView textView8 = (TextView) obj2;
                bk0 bk0Var = (bk0) obj;
                uh0 uh0Var2 = bk0.g;
                xk1.A(cd1Var, "$filterMode");
                xk1.A(listView, "$process_list");
                xk1.A(textView8, "$btnProcessFilter");
                xk1.A(bk0Var, "this$0");
                cd1Var.c = cd1Var.c != 32 ? 32 : 1;
                listView.setSelection(0);
                ListAdapter adapter = listView.getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.procs.AdapterProcessMini");
                uk ukVar = (uk) adapter;
                ukVar.g = cd1Var.c;
                ukVar.c();
                textView8.setText(bk0Var.f50a.getString(cd1Var.c == 32 ? R.string.process_app : R.string.process_all));
                break;
        }
    }
}
