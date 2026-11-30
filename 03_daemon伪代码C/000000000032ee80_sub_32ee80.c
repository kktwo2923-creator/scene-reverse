// sub_32ee80 at 0x32ee80, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32ee80()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32efc0:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_32ef14:
    stack_78 = x0;
    stack_50 = x8;
    stack_58 = x9;
    sub_32efe0(x7, x9, *(void*)(x0 + 8), x1, x4, 3, x6);
    x0 = stack_50;
    if (x0 > 0) {
        x6 = &sub_341d00;
        x6 += 4;
        x7 = -1;
        stack_40[0] = x7; stack_40[1] = x6;
        x3 = 2;
        sub_32efe0(x0, stack_58, sp + 0x40, x3, x3, 3);
    }
    x0 = stack_78;
    *(void*)(x0 + 0x31) = wzr;
    x0 = stack_60;
    x1 = *(void*)(x0 + 0x108);
    x2 = x1 - 1;
    *(void*)(x0 + 0x108) = w2;
    if (w1 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    x6 = *(void*)(x28 + 0x30);
    x7 = *(void*)(x6 + 0x108);
    x7 += 1;
    *(void*)(x6 + 0x108) = w7;
    x6 = *(void*)(x28 + 0x30);
    x7 = 1;
    *(void*)(x0 + 0x31) = w7;
    x7 = *(uint64_t*)0x6e6104;
    x1 = xzr;
    while (true) {
        if (x1 >= x7) {
            goto label_32eeec;
        } else {
            x8 = *(void*)(x0 + 8)[0]; x9 = *(void*)(x0 + 8)[1];
            if (x1 >= x9 /* unsigned */) {
                goto label_32efb8;
            } else {
                x8 = *(void*)(x8 + (x1 << 3));
                if (x8 != 0) {
                    x1 += 1;
                    continue;
                } else {
                    goto label_32eee8;
                }
                break;
            }
            break;
        }
        break;
    }
label_32eef0:
    x7 = *(void*)(x0 + 0x20)[0]; x8 = *(void*)(x0 + 0x20)[1];
    *(void*)(x0 + 0x20)[0] = xzr; *(void*)(x0 + 0x20)[1] = xzr;
    *(void*)(x0 + 0x30) = wzr;
    x9 += 0x7d0;
    x9 = *(uint64_t*)0x6e57d0;
    x4 = *(void*)(x0 + 0x18);
    if (x1 > x4 /* unsigned */) {
        sub_36bea0();
label_32efb8:
        sub_36bea0();
        goto label_32efc0;
    }
    goto label_32ef14;
label_32eee8:
    goto label_32eef0;
label_32eeec:
    x1 = x7;
    goto label_32eef0;
}

