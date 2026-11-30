// sub_32c430 at 0x32c430, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_32c430()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_32c54c:
            sub_369b70(x0, w1, x2, x30);
            x0 = stack_8;
            w1 = stack_10;
            continue;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    x27 += 0xdc0;
    x4 = *(void*)(x27)[0]; x5 = *(void*)(x27)[1];
    x27 += 0xdd0;
    x6 = *(void*)(x27)[0]; x7 = *(void*)(x27)[1];
    x8 = *(uint64_t*)0x698de0;
    stack_40[0] = x4; stack_40[1] = x5;
    stack_50[0] = x6; stack_50[1] = x7;
    stack_60 = x8;
    x1 = xzr;
    while (true) {
        if (x1 >= 5) {
            break;
        } else {
            stack_30 = x1;
            x4 = sp + 0x40;
            x4 = *(void*)(x4 + (x1 << 3));
            x5 = 0x30;
            x4 = x5 - x4;
            x5 = 1;
            __asm("lsl x5, x5, x4");
            x6 = *(uint64_t*)0x6e6748;
            x7 = xzr - x6;
            __asm("csel x4, x5, xzr, lo");
            stack_38 = x4;
            x4 = x6 + (x4 << 3);
            x4 -= 1;
            x0 = sub_3133d0(xzr, x4 & x7, "", 12);
            if (x0 == 0) {
                goto label_32c538;
            } else {
                x4 = stack_78;
                x27 = *(void*)(x4);
                x5 = stack_30;
                __asm("lsl x6, x5, #0x3");
                x6 += (x6 << 1);
                x7 = x4 + x6;
                x8 = stack_38;
                *(void*)(x7 + 8)[0] = xzr; *(void*)(x7 + 8)[1] = x8;
                w7 = *(uint64_t*)0x6e6aa0;
                if (w7 != 0) {
                    x0 = sub_36bbd0(x0, x1, x2, x3, x4, x5, x6, *(void*)(x4 + x6));
                    *(void*)(x25)[0] = x0; *(void*)(x25)[1] = x7;
                }
                *(void*)(x4 + x6) = x0;
                x1 = x5 + 1;
                x0 = x4;
                continue;
            }
        }
        break;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
label_32c538:
    sub_365130("", 0x25);
    goto label_32c54c;
}

