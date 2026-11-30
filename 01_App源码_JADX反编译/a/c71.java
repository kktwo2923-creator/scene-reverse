package a;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.omarea.krscript.model.ActionParamInfo;
import com.omarea.krscript.model.ParamInfoFilter;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.util.Locale;

/* loaded from: classes.dex */
public final class c71 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71a;
    public final ActionParamInfo b;
    public final Context c;

    public c71(ActionParamInfo actionParamInfo, xm0 xm0Var, int i) {
        this.f71a = i;
        if (i == 1) {
            xk1.A(xm0Var, "context");
            this.b = actionParamInfo;
            this.c = xm0Var;
            return;
        }
        if (i == 2) {
            xk1.A(xm0Var, "context");
            this.b = actionParamInfo;
            this.c = xm0Var;
        } else if (i == 3) {
            xk1.A(xm0Var, "context");
            this.b = actionParamInfo;
            this.c = xm0Var;
        } else if (i != 4) {
            xk1.A(xm0Var, "context");
            this.b = actionParamInfo;
            this.c = xm0Var;
        } else {
            xk1.A(xm0Var, "context");
            this.b = actionParamInfo;
            this.c = xm0Var;
        }
    }

    public static String b(int i, int i2, int i3, int i4) {
        return dl1.m(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4)}, 4, "#%02x%02x%02x%02x", "format(format, *args)");
    }

    public static boolean d(ImageView imageView, View view, String str) {
        try {
            int parseColor = Color.parseColor(str);
            imageView.setVisibility(8);
            view.setVisibility(0);
            view.setBackground(new ColorDrawable(parseColor));
            return true;
        } catch (Exception unused) {
            imageView.setVisibility(0);
            view.setVisibility(8);
            return false;
        }
    }

    public final boolean a(ActionParamInfo actionParamInfo) {
        switch (this.f71a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                if (actionParamInfo.getValueFromShell() != null) {
                    if (!xk1.g(actionParamInfo.getValueFromShell(), "1")) {
                        String valueFromShell = actionParamInfo.getValueFromShell();
                        xk1.x(valueFromShell);
                        String lowerCase = valueFromShell.toLowerCase(Locale.ROOT);
                        xk1.z(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (!xk1.g(lowerCase, "true")) {
                        }
                    }
                } else if (actionParamInfo.getValue() != null) {
                    if (!xk1.g(actionParamInfo.getValue(), "1")) {
                        String value = actionParamInfo.getValue();
                        xk1.x(value);
                        String lowerCase2 = value.toLowerCase(Locale.ROOT);
                        xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (!xk1.g(lowerCase2, "true")) {
                        }
                    }
                }
                break;
            default:
                if (actionParamInfo.getValueFromShell() != null) {
                    if (!xk1.g(actionParamInfo.getValueFromShell(), "1")) {
                        String valueFromShell2 = actionParamInfo.getValueFromShell();
                        xk1.x(valueFromShell2);
                        String lowerCase3 = valueFromShell2.toLowerCase(Locale.ROOT);
                        xk1.z(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (!xk1.g(lowerCase3, "true")) {
                        }
                    }
                } else if (actionParamInfo.getValue() != null) {
                    if (!xk1.g(actionParamInfo.getValue(), "1")) {
                        String value2 = actionParamInfo.getValue();
                        xk1.x(value2);
                        String lowerCase4 = value2.toLowerCase(Locale.ROOT);
                        xk1.z(lowerCase4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        if (!xk1.g(lowerCase4, "true")) {
                        }
                    }
                }
                break;
        }
        return false;
    }

    public final View c() {
        final int i = 1;
        final int i2 = 0;
        switch (this.f71a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                View inflate = LayoutInflater.from(this.c).inflate(R.layout.kr_param_checkbox, (ViewGroup) null);
                CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.kr_param_checkbox);
                checkBox.setTag(this.b.getName());
                checkBox.setChecked(a(this.b));
                String label = this.b.getLabel();
                if (label != null && label.length() != 0) {
                    checkBox.setText(this.b.getLabel());
                }
                checkBox.setOnClickListener(new b71(i2));
                return inflate;
            case 1:
                View inflate2 = LayoutInflater.from(this.c).inflate(R.layout.kr_param_color, (ViewGroup) null);
                EditText editText = (EditText) inflate2.findViewById(R.id.kr_param_color_text);
                ImageView imageView = (ImageView) inflate2.findViewById(R.id.kr_param_color_invalid);
                View findViewById = inflate2.findViewById(R.id.kr_param_color_preview);
                editText.setTag(this.b.getName());
                editText.addTextChangedListener(new h71(this, editText, imageView, findViewById));
                if (this.b.getValueFromShell() != null) {
                    String valueFromShell = this.b.getValueFromShell();
                    xk1.x(valueFromShell);
                    editText.setText(valueFromShell);
                } else if (this.b.getValue() != null) {
                    String value = this.b.getValue();
                    xk1.x(value);
                    editText.setText(value);
                }
                xk1.z(imageView, "invalidView");
                xk1.z(findViewById, "preview");
                d(imageView, findViewById, editText.getText().toString());
                inflate2.findViewById(R.id.kr_param_color_picker).setOnClickListener(new d71(this, editText, imageView, findViewById, 0));
                return inflate2;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                View inflate3 = LayoutInflater.from(this.c).inflate(R.layout.kr_param_text, (ViewGroup) null);
                EditText editText2 = (EditText) inflate3.findViewById(R.id.kr_param_text);
                editText2.setTag(this.b.getName());
                if (this.b.getValueFromShell() != null) {
                    editText2.setText(this.b.getValueFromShell());
                } else if (this.b.getValue() != null) {
                    editText2.setText(this.b.getValue());
                }
                editText2.setFilters(new ParamInfoFilter[]{new ParamInfoFilter(this.b)});
                editText2.setEnabled(true ^ this.b.getReadonly());
                if (this.b.getPlaceholder().length() > 0) {
                    editText2.setHint(this.b.getPlaceholder());
                } else if ((xk1.g(this.b.getType(), "int") || xk1.g(this.b.getType(), "number")) && (this.b.getMin() != Integer.MIN_VALUE || this.b.getMax() != Integer.MAX_VALUE)) {
                    editText2.setHint(this.b.getMin() + " ~ " + this.b.getMax());
                }
                return inflate3;
            case 3:
                View inflate4 = LayoutInflater.from(this.c).inflate(R.layout.kr_param_seekbar, (ViewGroup) null);
                final SeekBar seekBar = (SeekBar) inflate4.findViewById(R.id.kr_param_seekbar);
                seekBar.setMax(this.b.getMax());
                seekBar.setMax(this.b.getMax() - this.b.getMin());
                try {
                    if (this.b.getValueFromShell() != null) {
                        String valueFromShell2 = this.b.getValueFromShell();
                        xk1.x(valueFromShell2);
                        seekBar.setProgress(Integer.parseInt(valueFromShell2) - this.b.getMin());
                    } else if (this.b.getValue() != null) {
                        String value2 = this.b.getValue();
                        xk1.x(value2);
                        seekBar.setProgress(Integer.parseInt(value2) - this.b.getMin());
                    }
                } catch (Exception unused) {
                }
                seekBar.setTag(this.b.getName());
                ImageButton imageButton = (ImageButton) inflate4.findViewById(R.id.kr_param_seekbar_minus);
                ImageButton imageButton2 = (ImageButton) inflate4.findViewById(R.id.kr_param_seekbar_plus);
                TextView textView = (TextView) inflate4.findViewById(R.id.kr_param_seekbar_value);
                textView.setText(String.valueOf(this.b.getMin() + seekBar.getProgress()));
                seekBar.setOnSeekBarChangeListener(new n71(textView, this, 0));
                imageButton.setOnClickListener(new View.OnClickListener() { // from class: a.m71
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = i2;
                        SeekBar seekBar2 = seekBar;
                        switch (i3) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (seekBar2.getProgress() > 0) {
                                    seekBar2.setProgress(seekBar2.getProgress() - 1);
                                    break;
                                }
                                break;
                            default:
                                if (seekBar2.getProgress() < seekBar2.getMax()) {
                                    seekBar2.setProgress(seekBar2.getProgress() + 1);
                                    break;
                                }
                                break;
                        }
                    }
                });
                imageButton2.setOnClickListener(new View.OnClickListener() { // from class: a.m71
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i3 = i;
                        SeekBar seekBar2 = seekBar;
                        switch (i3) {
                            case ShellHandlerBase.EVENT_START /* 0 */:
                                if (seekBar2.getProgress() > 0) {
                                    seekBar2.setProgress(seekBar2.getProgress() - 1);
                                    break;
                                }
                                break;
                            default:
                                if (seekBar2.getProgress() < seekBar2.getMax()) {
                                    seekBar2.setProgress(seekBar2.getProgress() + 1);
                                    break;
                                }
                                break;
                        }
                    }
                });
                return inflate4;
            default:
                View inflate5 = LayoutInflater.from(this.c).inflate(R.layout.kr_param_switch, (ViewGroup) null);
                CompoundButton compoundButton = (CompoundButton) inflate5.findViewById(R.id.kr_param_switch);
                compoundButton.setTag(this.b.getName());
                compoundButton.setChecked(a(this.b));
                String label2 = this.b.getLabel();
                if (label2 != null && label2.length() != 0) {
                    compoundButton.setText(this.b.getLabel());
                }
                compoundButton.setOnClickListener(new b71(i));
                return inflate5;
        }
    }
}
