// sub_2f9e90 at 0x2f9e90, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2f9e90()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2f9f3c:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_2f9ec8:
    sub_3508e0(sp + 0x28, stack_58, x0);
    sub_2f58b0(x0, x1, 10, 0x40);
    if (x1 == 0) {
        x1 = xzr;
        x2 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x27 += 0xa80;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
    stack_50 = x30;
    stack_8 = x29;
    x0 = sub_2f3af0(x0, x1, x2, 10);
    if (((x0 >> 63) & 1) != 0) {
        x27 += 0xa80;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = stack_68;
        if (x0 > x3 /* unsigned */) {
            sub_36bea0();
            goto label_2f9f3c;
        } else {
            goto label_2f9ec8;
        }
    }
}

