// sub_308ef0 at 0x308ef0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_308ef0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_308f64:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    while (true) {
        x0 = sub_2f3b00(x0, x1, 10);
        if (((x0 >> 63) & 1) != 0) {
            break;
        } else {
            x3 = x0 + 1;
            x4 = stack_28;
            if (x4 >= x3 /* unsigned */) {
                x4 -= x0;
                x1 = x4 - 1;
                x4 = xzr - x1;
                x3 &= ((int64_t)x4 >> 63);
                x4 = stack_30;
                x0 = x4 + x3;
                continue;
            } else {
                goto label_308f4c;
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    sub_36bea0();
    goto label_308f64;
}

