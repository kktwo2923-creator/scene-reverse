package a;

import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.omarea.common.ui.SelectView;
import com.omarea.sysmbol.PerfOptionsRender;
import com.omarea.vtools.R;
import com.omarea.vtools.activities.ActivityPerfOptions;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class sd extends om1 implements as0 {
    public final /* synthetic */ ActivityPerfOptions g;
    public final /* synthetic */ ed1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(ActivityPerfOptions activityPerfOptions, ed1 ed1Var, kz kzVar) {
        super(2, kzVar);
        this.g = activityPerfOptions;
        this.h = ed1Var;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new sd(this.g, this.h, kzVar);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x00dc. Please report as an issue. */
    @Override // a.nr
    public final Object e(Object obj) {
        Iterator it;
        LinearLayout linearLayout;
        char c;
        View d;
        PerfOptionsRender perfOptionsRender;
        LinearLayout linearLayout2;
        xk1.B1(obj);
        ActivityPerfOptions activityPerfOptions = this.g;
        if (!activityPerfOptions.isDestroyed()) {
            ed1 ed1Var = this.h;
            if (ed1Var.c != null) {
                int i = 0;
                PerfOptionsRender perfOptionsRender2 = (PerfOptionsRender) activityPerfOptions.d.a(ActivityPerfOptions.g[0]);
                ArrayList arrayList = (ArrayList) ed1Var.c;
                String str = activityPerfOptions.e;
                xk1.A(arrayList, "symbolGroups");
                LinearLayout linearLayout3 = (LinearLayout) perfOptionsRender2.getRootView().findViewById(R.id.main_list);
                linearLayout3.removeAllViews();
                if (str != null) {
                    perfOptionsRender2.c = new ql(perfOptionsRender2.getContext(), str);
                } else {
                    perfOptionsRender2.c = null;
                }
                Iterator it2 = ww.T2(arrayList).iterator();
                while (it2.hasNext()) {
                    av0 av0Var = (av0) it2.next();
                    vm1 vm1Var = (vm1) av0Var.b;
                    View d2 = perfOptionsRender2.d(R.layout.layout_perf_group);
                    int i2 = R.id.ItemTitle;
                    TextView textView = (TextView) d2.findViewById(R.id.ItemTitle);
                    int i3 = R.id.ItemDesc;
                    TextView textView2 = (TextView) d2.findViewById(R.id.ItemDesc);
                    String str2 = vm1Var.f652a;
                    if (str2 == null || str2.length() == 0) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(vm1Var.f652a);
                    }
                    String str3 = vm1Var.b;
                    if (str3 == null || str3.length() == 0) {
                        textView2.setVisibility(8);
                    } else {
                        textView2.setVisibility(i);
                        textView2.setText(vm1Var.b);
                    }
                    LinearLayout linearLayout4 = (LinearLayout) d2.findViewById(R.id.perf_group_list);
                    linearLayout4.removeAllViews();
                    Iterator it3 = vm1Var.c.iterator();
                    while (it3.hasNext()) {
                        wm1 wm1Var = (wm1) it3.next();
                        xk1.z(wm1Var, "item");
                        String str4 = wm1Var.f;
                        switch (str4.hashCode()) {
                            case -1034364087:
                                it = it2;
                                linearLayout = linearLayout4;
                                c = '\b';
                                if (str4.equals("number")) {
                                    d = perfOptionsRender2.d(R.layout.layout_perf_number);
                                    TextView textView3 = (TextView) d.findViewById(R.id.ItemTitle);
                                    SeekBar seekBar = (SeekBar) d.findViewById(R.id.ItemSeekBar);
                                    TextView textView4 = (TextView) d.findViewById(R.id.ItemDesc);
                                    TextView textView5 = (TextView) d.findViewById(R.id.ItemValue);
                                    textView3.setText(wm1Var.f682a);
                                    double d3 = wm1Var.i;
                                    if (d3 == 0.0d) {
                                        seekBar.setMax((int) wm1Var.h);
                                        seekBar.setMin((int) wm1Var.g);
                                    } else {
                                        seekBar.setMax((int) (wm1Var.h / d3));
                                        seekBar.setMin((int) (wm1Var.g / wm1Var.i));
                                    }
                                    xk1.z(seekBar, "itemSeekBar");
                                    u71 c2 = perfOptionsRender2.c(wm1Var);
                                    em0 em0Var = new em0(wm1Var, 1);
                                    em0 em0Var2 = new em0(wm1Var, 0);
                                    perfOptionsRender = perfOptionsRender2;
                                    q30.K0(q30.b(za0.b), null, new xl0(c2, textView5, seekBar, wm1Var, null), 3);
                                    seekBar.setOnSeekBarChangeListener(new yl0(textView5, em0Var, c2, em0Var2));
                                    xk1.z(textView4, "itemDesc");
                                    PerfOptionsRender.e(textView4, wm1Var.b);
                                    linearLayout2 = linearLayout;
                                    break;
                                }
                                d = perfOptionsRender2.d(R.layout.layout_perf_string);
                                TextView textView6 = (TextView) d.findViewById(R.id.ItemTitle);
                                EditText editText = (EditText) d.findViewById(R.id.ItemEditText);
                                TextView textView7 = (TextView) d.findViewById(R.id.ItemDesc);
                                textView6.setText(wm1Var.f682a);
                                im0 im0Var = new im0();
                                xk1.z(editText, "itemEditText");
                                im0Var.a(editText, perfOptionsRender2.c(wm1Var));
                                xk1.z(textView7, "itemDesc");
                                PerfOptionsRender.e(textView7, wm1Var.b);
                                editText.setHint(wm1Var.e);
                                perfOptionsRender = perfOptionsRender2;
                                linearLayout2 = linearLayout;
                            case -906021636:
                                it = it2;
                                linearLayout = linearLayout4;
                                c = '\b';
                                if (str4.equals("select")) {
                                    d = perfOptionsRender2.d(R.layout.layout_perf_select);
                                    TextView textView8 = (TextView) d.findViewById(R.id.ItemTitle);
                                    SelectView selectView = (SelectView) d.findViewById(R.id.ItemSpinner);
                                    TextView textView9 = (TextView) d.findViewById(R.id.ItemDesc);
                                    textView8.setText(wm1Var.f682a);
                                    xk1.z(textView9, "itemDesc");
                                    PerfOptionsRender.e(textView9, wm1Var.b);
                                    xm1[] xm1VarArr = wm1Var.l;
                                    ArrayList arrayList2 = new ArrayList(xm1VarArr.length);
                                    for (xm1 xm1Var : xm1VarArr) {
                                        String str5 = xm1Var.f719a;
                                        String str6 = "";
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        String str7 = xm1Var.b;
                                        if (str7 != null) {
                                            str6 = str7;
                                        }
                                        arrayList2.add(new mj1(str5, str6));
                                    }
                                    selectView.setItems(arrayList2);
                                    v71 v71Var = new v71(wm1Var);
                                    q30.K0(q30.b(za0.b), null, new x71(perfOptionsRender2, wm1Var, selectView, null), 3);
                                    selectView.setOnItemSelected(new y71(perfOptionsRender2, wm1Var, v71Var));
                                    perfOptionsRender = perfOptionsRender2;
                                    linearLayout2 = linearLayout;
                                    break;
                                }
                                d = perfOptionsRender2.d(R.layout.layout_perf_string);
                                TextView textView62 = (TextView) d.findViewById(R.id.ItemTitle);
                                EditText editText2 = (EditText) d.findViewById(R.id.ItemEditText);
                                TextView textView72 = (TextView) d.findViewById(R.id.ItemDesc);
                                textView62.setText(wm1Var.f682a);
                                im0 im0Var2 = new im0();
                                xk1.z(editText2, "itemEditText");
                                im0Var2.a(editText2, perfOptionsRender2.c(wm1Var));
                                xk1.z(textView72, "itemDesc");
                                PerfOptionsRender.e(textView72, wm1Var.b);
                                editText2.setHint(wm1Var.e);
                                perfOptionsRender = perfOptionsRender2;
                                linearLayout2 = linearLayout;
                            case 3000946:
                                it = it2;
                                if (str4.equals("apps")) {
                                    View d4 = perfOptionsRender2.d(R.layout.layout_perf_apps);
                                    TextView textView10 = (TextView) d4.findViewById(R.id.ItemTitle);
                                    TextView textView11 = (TextView) d4.findViewById(R.id.ItemApps);
                                    TextView textView12 = (TextView) d4.findViewById(R.id.ItemDesc);
                                    textView10.setText(wm1Var.f682a);
                                    u71 c3 = perfOptionsRender2.c(wm1Var);
                                    xk1.z(textView12, "itemDesc");
                                    PerfOptionsRender.e(textView12, wm1Var.b);
                                    ym1 ym1Var = new ym1(new wf1(8, perfOptionsRender2));
                                    yc0 yc0Var = new yc0(c3, textView11, ym1Var, 4);
                                    q30.K0(q30.b(za0.f763a), null, new t71(yc0Var, null), 3);
                                    linearLayout = linearLayout4;
                                    c = '\b';
                                    textView11.setOnClickListener(new d71(c3, perfOptionsRender2, ym1Var, yc0Var, 2));
                                    d = d4;
                                    perfOptionsRender = perfOptionsRender2;
                                    linearLayout2 = linearLayout;
                                    break;
                                }
                                linearLayout = linearLayout4;
                                c = '\b';
                                d = perfOptionsRender2.d(R.layout.layout_perf_string);
                                TextView textView622 = (TextView) d.findViewById(R.id.ItemTitle);
                                EditText editText22 = (EditText) d.findViewById(R.id.ItemEditText);
                                TextView textView722 = (TextView) d.findViewById(R.id.ItemDesc);
                                textView622.setText(wm1Var.f682a);
                                im0 im0Var22 = new im0();
                                xk1.z(editText22, "itemEditText");
                                im0Var22.a(editText22, perfOptionsRender2.c(wm1Var));
                                xk1.z(textView722, "itemDesc");
                                PerfOptionsRender.e(textView722, wm1Var.b);
                                editText22.setHint(wm1Var.e);
                                perfOptionsRender = perfOptionsRender2;
                                linearLayout2 = linearLayout;
                            case 64711720:
                                it = it2;
                                if (str4.equals("boolean")) {
                                    d = perfOptionsRender2.d(R.layout.layout_perf_boolean);
                                    TextView textView13 = (TextView) d.findViewById(R.id.ItemTitle);
                                    CompoundButton compoundButton = (CompoundButton) d.findViewById(R.id.ItemSwitch);
                                    TextView textView14 = (TextView) d.findViewById(R.id.ItemDesc);
                                    textView13.setText(wm1Var.f682a);
                                    xk1.z(compoundButton, "itemSwitch");
                                    u71 c4 = perfOptionsRender2.c(wm1Var);
                                    q30.K0(q30.b(za0.b), null, new dm0(c4, compoundButton, null), 3);
                                    compoundButton.setOnClickListener(new mw(14, c4));
                                    xk1.z(textView14, "itemDesc");
                                    PerfOptionsRender.e(textView14, wm1Var.b);
                                    perfOptionsRender = perfOptionsRender2;
                                    linearLayout2 = linearLayout4;
                                    c = '\b';
                                    break;
                                }
                                linearLayout = linearLayout4;
                                c = '\b';
                                d = perfOptionsRender2.d(R.layout.layout_perf_string);
                                TextView textView6222 = (TextView) d.findViewById(R.id.ItemTitle);
                                EditText editText222 = (EditText) d.findViewById(R.id.ItemEditText);
                                TextView textView7222 = (TextView) d.findViewById(R.id.ItemDesc);
                                textView6222.setText(wm1Var.f682a);
                                im0 im0Var222 = new im0();
                                xk1.z(editText222, "itemEditText");
                                im0Var222.a(editText222, perfOptionsRender2.c(wm1Var));
                                xk1.z(textView7222, "itemDesc");
                                PerfOptionsRender.e(textView7222, wm1Var.b);
                                editText222.setHint(wm1Var.e);
                                perfOptionsRender = perfOptionsRender2;
                                linearLayout2 = linearLayout;
                                break;
                            case 1542263633:
                                if (str4.equals("decimal")) {
                                    View d5 = perfOptionsRender2.d(R.layout.layout_perf_decimal);
                                    TextView textView15 = (TextView) d5.findViewById(i2);
                                    final EditText editText3 = (EditText) d5.findViewById(R.id.ItemEditText);
                                    TextView textView16 = (TextView) d5.findViewById(i3);
                                    textView15.setText(wm1Var.f682a);
                                    im0 im0Var3 = new im0();
                                    xk1.z(editText3, "itemEditText");
                                    final u71 c5 = perfOptionsRender2.c(wm1Var);
                                    final ad1 ad1Var = new ad1();
                                    it = it2;
                                    q30.K0(q30.b(za0.b), null, new gm0(c5, ad1Var, editText3, null), 3);
                                    editText3.setOnEditorActionListener(new rl0(ad1Var, c5, im0Var3, editText3, 0));
                                    editText3.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: a.sl0
                                        @Override // android.view.View.OnFocusChangeListener
                                        public final void onFocusChange(View view, boolean z) {
                                            String str8;
                                            ad1 ad1Var2 = ad1.this;
                                            xk1.A(ad1Var2, "$currentValue");
                                            vl0 vl0Var = c5;
                                            xk1.A(vl0Var, "$inputHandler");
                                            EditText editText4 = editText3;
                                            xk1.A(editText4, "$editText");
                                            xk1.y(view, "null cannot be cast to non-null type android.widget.TextView");
                                            CharSequence text = ((TextView) view).getText();
                                            if (text == null || (str8 = text.toString()) == null) {
                                                str8 = "";
                                            }
                                            try {
                                                double parseDouble = Double.parseDouble(str8);
                                                ad1Var2.c = parseDouble;
                                                vl0Var.setValue(Double.valueOf(parseDouble));
                                            } catch (Exception unused) {
                                                editText4.setText(String.valueOf(ad1Var2.c));
                                            }
                                        }
                                    });
                                    if (xk1.g(im0Var3.f249a, "change")) {
                                        editText3.addTextChangedListener(new hm0(ad1Var, c5, editText3));
                                    } else {
                                        editText3.getViewTreeObserver().addOnGlobalLayoutListener(new ul0(editText3, im0Var3, new bm0(editText3, ad1Var, c5, 1)));
                                    }
                                    xk1.z(textView16, "itemDesc");
                                    PerfOptionsRender.e(textView16, wm1Var.b);
                                    editText3.setHint(wm1Var.e);
                                    perfOptionsRender = perfOptionsRender2;
                                    linearLayout2 = linearLayout4;
                                    d = d5;
                                    c = '\b';
                                    break;
                                }
                            default:
                                it = it2;
                                linearLayout = linearLayout4;
                                c = '\b';
                                d = perfOptionsRender2.d(R.layout.layout_perf_string);
                                TextView textView62222 = (TextView) d.findViewById(R.id.ItemTitle);
                                EditText editText2222 = (EditText) d.findViewById(R.id.ItemEditText);
                                TextView textView72222 = (TextView) d.findViewById(R.id.ItemDesc);
                                textView62222.setText(wm1Var.f682a);
                                im0 im0Var2222 = new im0();
                                xk1.z(editText2222, "itemEditText");
                                im0Var2222.a(editText2222, perfOptionsRender2.c(wm1Var));
                                xk1.z(textView72222, "itemDesc");
                                PerfOptionsRender.e(textView72222, wm1Var.b);
                                editText2222.setHint(wm1Var.e);
                                perfOptionsRender = perfOptionsRender2;
                                linearLayout2 = linearLayout;
                                break;
                        }
                        linearLayout2.addView(d);
                        linearLayout4 = linearLayout2;
                        perfOptionsRender2 = perfOptionsRender;
                        it2 = it;
                        i2 = R.id.ItemTitle;
                        i3 = R.id.ItemDesc;
                    }
                    Iterator it4 = it2;
                    PerfOptionsRender perfOptionsRender3 = perfOptionsRender2;
                    if (av0Var.f31a == 0) {
                        View findViewById = d2.findViewById(R.id.ItemTop);
                        i = 0;
                        findViewById.setPadding(findViewById.getPaddingLeft(), 0, findViewById.getPaddingRight(), findViewById.getPaddingBottom());
                    } else {
                        i = 0;
                    }
                    linearLayout3.addView(d2);
                    perfOptionsRender2 = perfOptionsRender3;
                    it2 = it4;
                }
            }
        }
        return ur1.f627a;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        sd sdVar = (sd) a((l00) obj, (kz) obj2);
        ur1 ur1Var = ur1.f627a;
        sdVar.e(ur1Var);
        return ur1Var;
    }
}
