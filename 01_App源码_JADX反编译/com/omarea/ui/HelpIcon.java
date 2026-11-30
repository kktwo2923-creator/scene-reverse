package com.omarea.ui;

import a.am1;
import a.fq;
import a.nv1;
import a.xk1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.omarea.Scene;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.HelpIcon;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class HelpIcon extends RelativeLayout {
    public static final /* synthetic */ int c = 0;

    public HelpIcon(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        View inflate = View.inflate(context, R.layout.layout_help_icon, this);
        xk1.y(inflate, "null cannot be cast to non-null type android.view.View");
        fq fqVar = Scene.e;
        final int i = 1;
        if (!nv1.E().getBoolean("show_help_icon", true)) {
            inflate.setVisibility(8);
        }
        if (attributeSet != null) {
            int attributeCount = attributeSet.getAttributeCount();
            final int i2 = 0;
            for (int i3 = 0; i3 < attributeCount; i3++) {
                String attributeName = attributeSet.getAttributeName(i3);
                if (xk1.g(attributeName, "text")) {
                    final String attributeValue = attributeSet.getAttributeValue(i3);
                    xk1.z(attributeValue, "attrValue");
                    if (am1.z2(attributeValue, "@")) {
                        xk1.x(context);
                        attributeValue = context.getString(Integer.parseInt(am1.t2(attributeValue, "@", "")));
                    }
                    ((ImageView) inflate.findViewById(android.R.id.button1)).setOnClickListener(new View.OnClickListener() { // from class: a.eu0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i4 = i2;
                            String str = attributeValue;
                            Context context2 = context;
                            switch (i4) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    int i5 = HelpIcon.c;
                                    int i6 = w80.f674a;
                                    xk1.x(context2);
                                    xk1.z(str, "text");
                                    nv1.H(context2, str, null);
                                    break;
                                default:
                                    int i7 = HelpIcon.c;
                                    int i8 = w80.f674a;
                                    xk1.x(context2);
                                    String string = context2.getString(R.string.help_title);
                                    xk1.z(string, "context.getString(R.string.help_title)");
                                    LayoutInflater from = LayoutInflater.from(context2);
                                    xk1.z(str, "attrValue");
                                    View inflate2 = from.inflate(Integer.parseInt(am1.t2(str, "@", "")), (ViewGroup) null);
                                    xk1.z(inflate2, "from(context).inflate(\n …                        )");
                                    View v = nv1.v(context2, R.layout.dialog_help_info, string, "", inflate2);
                                    v.findViewById(R.id.btn_confirm).setOnClickListener(new n80(nv1.m(context2, v, true), null, 3));
                                    break;
                            }
                        }
                    });
                } else if (xk1.g(attributeName, "layout_res")) {
                    final String attributeValue2 = attributeSet.getAttributeValue(i3);
                    ((ImageView) inflate.findViewById(android.R.id.button1)).setOnClickListener(new View.OnClickListener() { // from class: a.eu0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i4 = i;
                            String str = attributeValue2;
                            Context context2 = context;
                            switch (i4) {
                                case ShellHandlerBase.EVENT_START /* 0 */:
                                    int i5 = HelpIcon.c;
                                    int i6 = w80.f674a;
                                    xk1.x(context2);
                                    xk1.z(str, "text");
                                    nv1.H(context2, str, null);
                                    break;
                                default:
                                    int i7 = HelpIcon.c;
                                    int i8 = w80.f674a;
                                    xk1.x(context2);
                                    String string = context2.getString(R.string.help_title);
                                    xk1.z(string, "context.getString(R.string.help_title)");
                                    LayoutInflater from = LayoutInflater.from(context2);
                                    xk1.z(str, "attrValue");
                                    View inflate2 = from.inflate(Integer.parseInt(am1.t2(str, "@", "")), (ViewGroup) null);
                                    xk1.z(inflate2, "from(context).inflate(\n …                        )");
                                    View v = nv1.v(context2, R.layout.dialog_help_info, string, "", inflate2);
                                    v.findViewById(R.id.btn_confirm).setOnClickListener(new n80(nv1.m(context2, v, true), null, 3));
                                    break;
                            }
                        }
                    });
                }
            }
        }
    }
}
