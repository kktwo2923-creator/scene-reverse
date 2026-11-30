// sub_344ea0 at 0x344ea0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_344ea0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_344ff0:
            sub_369b70(w0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_344ee0:
    __asm("sdiv w4, w4, w6");
    x6 = x4 + 1;
    x0 = *(uint64_t*)0x6bd600;
    __asm("csinc x4, x5, x4, le");
    if (x0 != 0) {
        x5 = *(void*)(x0 + 0xa0);
        *(uint64_t*)0x6bd600 = x5;
        if (x5 == 0) {
            *(uint64_t*)0x6bd608 = xzr;
        }
        x5 = *(uint64_t*)0x6bd610;
        x5 -= 1;
        *(uint64_t*)0x6bd610 = w5;
    }
    x4 -= 1;
    while (true) {
        if (w4 <= 0) {
            break;
        } else {
            x5 = *(uint64_t*)0x6bd600;
            if (x5 != 0) {
                x6 = *(void*)(x5 + 0xa0);
                *(uint64_t*)0x6bd600 = x6;
                if (x6 == 0) {
                    *(uint64_t*)0x6bd608 = xzr;
                }
                x6 = *(uint64_t*)0x6bd610;
                x6 -= 1;
                *(uint64_t*)0x6bd610 = w6;
            }
            *(void*)(x5 + 0xa0) = xzr;
            x6 = stack_18;
            if (x6 == 0) {
                x6 = x5;
                stack_10 = x5;
                x7 = x6;
            } else {
                x7 = x5;
                *(void*)(x6 + 0xa0) = x5;
            }
            stack_18 = x7;
            x5 = stack_20;
            x5 += 1;
            stack_20 = w5;
            x4 -= 1;
            continue;
        }
        break;
    }
    x1 = stack_10[0]; x2 = stack_10[1];
    x3 = stack_20;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    stack_10[0] = xzr; stack_10[1] = xzr;
    stack_20 = wzr;
    x4 = *(uint64_t*)0x6bd610;
    if (w4 == 0) {
        x0 = xzr;
        x1 = xzr;
        x2 = xzr;
        x3 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        __asm("csel x5, x4, x0, gt");
        x6 = *(uint64_t*)0x6e5630;
        if (w6 == 0) {
            sub_333200();
            goto label_344ff0;
        } else {
            goto label_344ee0;
        }
    }
}

