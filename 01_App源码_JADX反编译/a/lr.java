package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.omarea.vtools.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes.dex */
public final class lr {

    /* renamed from: a, reason: collision with root package name */
    public final kr f355a;
    public final kr b = new kr();
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final int j;
    public final int k;
    public final int l;

    public lr(Context context) {
        AttributeSet attributeSet;
        int i;
        int next;
        kr krVar = new kr();
        int i2 = krVar.c;
        if (i2 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i2);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                i = asAttributeSet.getStyleAttribute();
                attributeSet = asAttributeSet;
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i2));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSet = null;
            i = 0;
        }
        int i3 = i == 0 ? R.style.Widget_MaterialComponents_Badge : i;
        int[] iArr = lb1.c;
        q30.n(context, attributeSet, R.attr.badgeStyle, i3);
        q30.r(context, attributeSet, iArr, R.attr.badgeStyle, i3, new int[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.badgeStyle, i3);
        Resources resources = context.getResources();
        this.c = obtainStyledAttributes.getDimensionPixelSize(3, -1);
        this.i = obtainStyledAttributes.getDimensionPixelSize(8, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding));
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.k = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = obtainStyledAttributes.getDimensionPixelSize(11, -1);
        this.e = obtainStyledAttributes.getDimension(9, resources.getDimension(R.dimen.m3_badge_size));
        this.g = obtainStyledAttributes.getDimension(14, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f = obtainStyledAttributes.getDimension(2, resources.getDimension(R.dimen.m3_badge_size));
        this.h = obtainStyledAttributes.getDimension(10, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.l = obtainStyledAttributes.getInt(19, 1);
        kr krVar2 = this.b;
        int i4 = krVar.k;
        krVar2.k = i4 == -2 ? 255 : i4;
        CharSequence charSequence = krVar.o;
        krVar2.o = charSequence == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : charSequence;
        kr krVar3 = this.b;
        int i5 = krVar.p;
        krVar3.p = i5 == 0 ? R.plurals.mtrl_badge_content_description : i5;
        int i6 = krVar.q;
        krVar3.q = i6 == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : i6;
        Boolean bool = krVar.s;
        krVar3.s = Boolean.valueOf(bool == null || bool.booleanValue());
        kr krVar4 = this.b;
        int i7 = krVar.m;
        krVar4.m = i7 == -2 ? obtainStyledAttributes.getInt(17, 4) : i7;
        int i8 = krVar.l;
        if (i8 != -2) {
            this.b.l = i8;
        } else if (obtainStyledAttributes.hasValue(18)) {
            this.b.l = obtainStyledAttributes.getInt(18, 0);
        } else {
            this.b.l = -1;
        }
        kr krVar5 = this.b;
        Integer num = krVar.g;
        krVar5.g = Integer.valueOf(num == null ? obtainStyledAttributes.getResourceId(4, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num.intValue());
        kr krVar6 = this.b;
        Integer num2 = krVar.h;
        krVar6.h = Integer.valueOf(num2 == null ? obtainStyledAttributes.getResourceId(5, 0) : num2.intValue());
        kr krVar7 = this.b;
        Integer num3 = krVar.i;
        krVar7.i = Integer.valueOf(num3 == null ? obtainStyledAttributes.getResourceId(12, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : num3.intValue());
        kr krVar8 = this.b;
        Integer num4 = krVar.j;
        krVar8.j = Integer.valueOf(num4 == null ? obtainStyledAttributes.getResourceId(13, 0) : num4.intValue());
        kr krVar9 = this.b;
        Integer num5 = krVar.d;
        krVar9.d = Integer.valueOf(num5 == null ? q30.S(context, obtainStyledAttributes, 0).getDefaultColor() : num5.intValue());
        kr krVar10 = this.b;
        Integer num6 = krVar.f;
        krVar10.f = Integer.valueOf(num6 == null ? obtainStyledAttributes.getResourceId(6, R.style.TextAppearance_MaterialComponents_Badge) : num6.intValue());
        Integer num7 = krVar.e;
        if (num7 != null) {
            this.b.e = num7;
        } else if (obtainStyledAttributes.hasValue(7)) {
            this.b.e = Integer.valueOf(q30.S(context, obtainStyledAttributes, 7).getDefaultColor());
        } else {
            int intValue = this.b.f.intValue();
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(intValue, lb1.C);
            obtainStyledAttributes2.getDimension(0, 0.0f);
            ColorStateList S = q30.S(context, obtainStyledAttributes2, 3);
            q30.S(context, obtainStyledAttributes2, 4);
            q30.S(context, obtainStyledAttributes2, 5);
            obtainStyledAttributes2.getInt(2, 0);
            obtainStyledAttributes2.getInt(1, 1);
            int i9 = obtainStyledAttributes2.hasValue(12) ? 12 : 10;
            obtainStyledAttributes2.getResourceId(i9, 0);
            obtainStyledAttributes2.getString(i9);
            obtainStyledAttributes2.getBoolean(14, false);
            q30.S(context, obtainStyledAttributes2, 6);
            obtainStyledAttributes2.getFloat(7, 0.0f);
            obtainStyledAttributes2.getFloat(8, 0.0f);
            obtainStyledAttributes2.getFloat(9, 0.0f);
            obtainStyledAttributes2.recycle();
            TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(intValue, lb1.t);
            obtainStyledAttributes3.hasValue(0);
            obtainStyledAttributes3.getFloat(0, 0.0f);
            obtainStyledAttributes3.recycle();
            this.b.e = Integer.valueOf(S.getDefaultColor());
        }
        kr krVar11 = this.b;
        Integer num8 = krVar.r;
        krVar11.r = Integer.valueOf(num8 == null ? obtainStyledAttributes.getInt(1, 8388661) : num8.intValue());
        kr krVar12 = this.b;
        Integer num9 = krVar.t;
        krVar12.t = Integer.valueOf(num9 == null ? obtainStyledAttributes.getDimensionPixelOffset(15, 0) : num9.intValue());
        kr krVar13 = this.b;
        Integer num10 = krVar.u;
        krVar13.u = Integer.valueOf(num10 == null ? obtainStyledAttributes.getDimensionPixelOffset(20, 0) : num10.intValue());
        kr krVar14 = this.b;
        Integer num11 = krVar.v;
        krVar14.v = Integer.valueOf(num11 == null ? obtainStyledAttributes.getDimensionPixelOffset(16, krVar14.t.intValue()) : num11.intValue());
        kr krVar15 = this.b;
        Integer num12 = krVar.w;
        krVar15.w = Integer.valueOf(num12 == null ? obtainStyledAttributes.getDimensionPixelOffset(21, krVar15.u.intValue()) : num12.intValue());
        kr krVar16 = this.b;
        Integer num13 = krVar.x;
        krVar16.x = Integer.valueOf(num13 == null ? 0 : num13.intValue());
        kr krVar17 = this.b;
        Integer num14 = krVar.y;
        krVar17.y = Integer.valueOf(num14 != null ? num14.intValue() : 0);
        obtainStyledAttributes.recycle();
        Locale locale = krVar.n;
        if (locale == null) {
            this.b.n = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            this.b.n = locale;
        }
        this.f355a = krVar;
    }

    public final boolean a() {
        return this.b.l != -1;
    }
}
