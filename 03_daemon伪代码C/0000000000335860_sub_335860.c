// sub_335860 at 0x335860, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_335860()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_335988:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_3358cc:
    stack_40 = x2;
    x1 = xzr;
    while (true) {
        if (x1 >= ((uint64_t)x4 >> 3)) {
            goto label_33594c;
        } else {
            x3 = *(void*)(x5 + (x1 << 3));
            if (x3 == 0) {
                x1 += 1;
                continue;
            } else {
                goto label_3358f8;
            }
            break;
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    x27 = *(void*)(x0);
    x2 = x0 + 0x50;
    x3 = *(void*)(x2);
    if (x3 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        w4 = *(void*)(x0 + 0x32);
        __asm("ubfiz x0, x4, #0x1, #0x10");
        x4 = x0 + 7;
        __asm("lsr x4, x4, #0x3");
        x4 += 7;
        x4 &= -8;
        __asm("lsr x5, x4, #0x3");
        x6 = 8;
        __asm("umulh x5, x6, x5");
        if (x5 != 0) {
label_335980:
            sub_35e990();
            goto label_335988;
        } else {
            x5 = x3;
            x3 = xzr - x3;
            if (x3 < x4 /* unsigned */) {
                goto label_335980;
            } else {
                goto label_3358cc;
            }
        }
    }
label_3358f8:
    x0 = sub_32a310(x0, x1, x2, x3, x4, x5);
    stack_30 = x0;
    x27 = *(void*)(x0);
    sub_36c0b0(x0, stack_38, stack_28);
    w1 = *(uint64_t*)0x6e5aa0;
    if (((w1 >> 0) & 1) != 0) {
        sub_362490(stack_40, stack_30);
    }
    x0 = stack_30;
    x1 = stack_40;
    *(void*)(x1) = x0;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_33594c:
    w3 = *(uint64_t*)0x6e5aa0;
    if (((w3 >> 0) & 1) != 0) {
        sub_362490(x2, xzr);
        x2 = stack_40;
    }
    *(void*)(x2) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

