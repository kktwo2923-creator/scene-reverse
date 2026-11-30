package a;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import com.omarea.common.ui.SelectView;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.vtools.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class y2 {

    /* renamed from: a, reason: collision with root package name */
    public final LinearLayout f733a;
    public final xm0 b;
    public final String[] c = {"bool", "checkbox", "switch"};

    public y2(LinearLayout linearLayout, xm0 xm0Var) {
        this.f733a = linearLayout;
        this.b = xm0Var;
    }

    public static String b(ActionParamInfo actionParamInfo) {
        StringBuilder sb = new StringBuilder();
        String title = actionParamInfo.getTitle();
        if (title != null && title.length() != 0) {
            sb.append(actionParamInfo.getTitle());
            sb.append(" ");
        }
        String label = actionParamInfo.getLabel();
        if (label != null && label.length() != 0) {
            sb.append(actionParamInfo.getLabel());
            sb.append(" ");
        }
        sb.append("(");
        sb.append(actionParamInfo.getName());
        sb.append(") ");
        String sb2 = sb.toString();
        xk1.z(sb2, "tips.toString()");
        return sb2;
    }

    public final void a(View view, ActionParamInfo actionParamInfo) {
        View inflate = LayoutInflater.from(this.b).inflate(R.layout.kr_param_row, (ViewGroup) null);
        String title = actionParamInfo.getTitle();
        if (title == null || title.length() == 0) {
            ((TextView) inflate.findViewById(R.id.kr_param_title)).setVisibility(8);
        } else {
            ((TextView) inflate.findViewById(R.id.kr_param_title)).setText(actionParamInfo.getTitle());
        }
        String label = actionParamInfo.getLabel();
        if (label == null || label.length() == 0 || sq.Z1(this.c, actionParamInfo.getType())) {
            ((TextView) inflate.findViewById(R.id.kr_param_label)).setVisibility(8);
        } else {
            ((TextView) inflate.findViewById(R.id.kr_param_label)).setText(actionParamInfo.getLabel());
        }
        String desc = actionParamInfo.getDesc();
        if (desc == null || desc.length() == 0) {
            ((TextView) inflate.findViewById(R.id.kr_param_desc)).setVisibility(8);
        } else {
            ((TextView) inflate.findViewById(R.id.kr_param_desc)).setText(actionParamInfo.getDesc());
        }
        FrameLayout frameLayout = (FrameLayout) inflate.findViewById(R.id.kr_param_input);
        frameLayout.addView(view);
        if (view instanceof SelectView) {
            Object parent = frameLayout.getParent();
            xk1.y(parent, "null cannot be cast to non-null type android.view.View");
            View view2 = (View) parent;
            view2.setPadding(0, 0, 0, 0);
            view2.setMinimumHeight(0);
        }
        this.f733a.addView(inflate);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        xk1.y(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 16;
    }

    public final HashMap c(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ActionParamInfo actionParamInfo = (ActionParamInfo) it.next();
            if (actionParamInfo.getName() != null) {
                View findViewWithTag = this.f733a.findViewWithTag(actionParamInfo.getName());
                boolean z = findViewWithTag instanceof EditText;
                xm0 xm0Var = this.b;
                if (z) {
                    String obj = ((EditText) findViewWithTag).getText().toString();
                    if (obj.length() > 0) {
                        if (xk1.g(actionParamInfo.getType(), "int") || xk1.g(actionParamInfo.getType(), "number")) {
                            try {
                                int parseInt = Integer.parseInt(obj);
                                if (parseInt < actionParamInfo.getMin()) {
                                    throw new Exception(b(actionParamInfo) + " " + parseInt + " < " + actionParamInfo.getMin() + " !!!");
                                }
                                if (parseInt > actionParamInfo.getMax()) {
                                    throw new Exception(b(actionParamInfo) + " " + parseInt + " > " + actionParamInfo.getMax() + " !!!");
                                }
                            } catch (NumberFormatException unused) {
                            }
                        } else if (xk1.g(actionParamInfo.getType(), "color")) {
                            try {
                                Color.parseColor(obj);
                            } catch (Exception unused2) {
                                throw new Exception(wk1.f(b(actionParamInfo), "  \n", xm0Var.getString(R.string.kr_invalid_color)));
                            }
                        }
                    }
                    actionParamInfo.setValue(obj);
                } else {
                    if (findViewWithTag instanceof CheckBox) {
                        actionParamInfo.setValue(((CheckBox) findViewWithTag).isChecked() ? "1" : "0");
                    } else if (findViewWithTag instanceof Switch) {
                        actionParamInfo.setValue(((Switch) findViewWithTag).isChecked() ? "1" : "0");
                    } else if (findViewWithTag instanceof SeekBar) {
                        actionParamInfo.setValue(String.valueOf(actionParamInfo.getMin() + ((SeekBar) findViewWithTag).getProgress()));
                    } else if (findViewWithTag instanceof TextView) {
                        actionParamInfo.setValue(((TextView) findViewWithTag).getText().toString());
                    } else if (findViewWithTag instanceof SelectView) {
                        actionParamInfo.setValue(((SelectView) findViewWithTag).getValue());
                    }
                }
                String value = actionParamInfo.getValue();
                if (value != null && value.length() != 0) {
                    String name = actionParamInfo.getName();
                    xk1.x(name);
                    String value2 = actionParamInfo.getValue();
                    xk1.x(value2);
                    hashMap.put(name, value2);
                } else {
                    if (actionParamInfo.getRequired()) {
                        throw new Exception(wk1.e(b(actionParamInfo), xm0Var.getString(R.string.do_not_empty)));
                    }
                    String name2 = actionParamInfo.getName();
                    xk1.x(name2);
                    hashMap.put(name2, "");
                }
            }
        }
        return hashMap;
    }
}
