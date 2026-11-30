// sub_317620 at 0x317620, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_317620()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    x27 += 0x6d0;
    x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
    stack_18 = x2;
    stack_28 = x1;
    x3 = *(void*)(x26 + 8);
    stack_30 = x3;
    x0 = xzr;
    while (true) {
        if (x0 >= x2) {
            break;
        } else {
            stack_10 = x0;
            x0 = *(void*)(x1 + (x0 << 3));
            sub_330ac0(x0);
            x1 = stack_20;
            x27 = *(void*)(x1);
            x2 = 0x1258;
            x0 = sub_325ba0(x1 + x2);
            if (((w0 >> 0) & 1) != 0) {
                x4 = stack_10;
                x0 = x4 + 1;
                x1 = stack_28;
                x2 = stack_18;
                x3 = stack_30;
                continue;
            } else {
                goto label_3176a0;
            }
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_3176a0:
    x0 = 1;
    x1 = stack_30;
    *(void*)(x1) = w0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

