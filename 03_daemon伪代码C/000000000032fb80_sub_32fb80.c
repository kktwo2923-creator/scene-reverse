// sub_32fb80 at 0x32fb80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32fb80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32fc4c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        }
    }
label_32fbb4:
    x0 = *(void*)(x2);
    x1 = 1;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_20 = x30;
    stack_8 = x29;
    x0 = sub_32fa90(x0, x1);
    if (x0 != 0) {
        x2 = stack_28;
        x2 = *(void*)(x2)[0]; x3 = *(void*)(x2)[1];
        x4 = x0 - 1;
        if (x3 <= x4 /* unsigned */) {
            sub_36bea0();
label_32fc44:
            sub_36bea0();
            goto label_32fc4c;
        } else {
            x4 = x2 + (x4 << 4);
            x4 = *(void*)(x4)[0]; x5 = *(void*)(x4)[1];
            x6 = stack_30;
            if (x6 < x4 /* unsigned */) {
label_32fc0c:
                if (x0 >= x3) {
                    x0 = xzr;
                    x1 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x2 += (x0 << 4);
                    x0 = *(void*)(x2);
                    x1 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                if (x6 >= x5 /* unsigned */) {
                    goto label_32fc0c;
                } else {
                    x0 = x6;
                    x1 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            }
        }
    } else {
        x2 = stack_28;
        x2 = *(void*)(x2)[0]; x3 = *(void*)(x2)[1];
        if (x3 == 0) {
            goto label_32fc44;
        } else {
            goto label_32fbb4;
        }
    }
}

